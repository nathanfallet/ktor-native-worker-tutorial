package me.nathanfallet.ktornativeworkertutorial.messaging

import dev.kourier.amqp.BuiltinExchangeType
import dev.kourier.amqp.channel.AMQPChannel
import dev.kourier.amqp.channel.exchangeDeclare
import dev.kourier.amqp.channel.queueBind
import dev.kourier.amqp.channel.queueDeclare
import dev.kourier.amqp.properties
import dev.kourier.amqp.robust.createRobustAMQPConnection
import io.ktor.utils.io.core.*
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.runBlocking
import me.nathanfallet.ktornativeworkertutorial.Constants

class RabbitMqMessageBroker(
    private val coroutineScope: CoroutineScope,
    private val host: String,
    private val port: Int,
    private val user: String,
    private val password: String,
) : MessageBroker {
    private val amqpConnection by lazy {
        runBlocking { // TODO: See if we can avoid runBlocking here
            createRobustAMQPConnection(coroutineScope) {
                server {
                    host = this@RabbitMqMessageBroker.host
                    port = this@RabbitMqMessageBroker.port
                    user = this@RabbitMqMessageBroker.user
                    password = this@RabbitMqMessageBroker.password
                }
            }
        }
    }

    private val amqpChannel by lazy {
        runBlocking { // TODO: See if we can avoid runBlocking here
            amqpConnection.openChannel().also {
                it.exchangeDeclare {
                    name = Constants.RABBITMQ_EXCHANGE
                    type = BuiltinExchangeType.TOPIC
                }
                it.queueDeclare {
                    name = Constants.RABBITMQ_QUEUE
                    durable = true
                }
                it.queueBind {
                    queue = Constants.RABBITMQ_QUEUE
                    exchange = Constants.RABBITMQ_EXCHANGE
                    routingKey = Constants.RABBITMQ_ROUTING_KEY
                }
            }
        }
    }

    fun getChannel(): AMQPChannel = amqpChannel

    override suspend fun publish(exchange: String, routingKey: String, message: String) {
        getChannel().basicPublish(
            body = message.toByteArray(),
            exchange = exchange,
            routingKey = routingKey,
            properties = properties {
                deliveryMode = 2u // Make message persistent
            }
        )
    }

    override suspend fun startConsuming(queue: String, handler: MessageHandler) {
        getChannel().basicConsume(
            queue = queue,
            noAck = false,
            onDelivery = { delivery ->
                // Error management?
                handler(delivery.message.routingKey, delivery.message.body.decodeToString())
            }
        )
    }
}
