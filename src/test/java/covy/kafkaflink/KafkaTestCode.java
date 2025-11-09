package covy.kafkaflink;

import java.util.Properties;
import org.apache.kafka.clients.producer.KafkaProducer;
import org.apache.kafka.clients.producer.ProducerConfig;
import org.apache.kafka.clients.producer.ProducerRecord;
import org.apache.kafka.common.serialization.StringSerializer;
import org.junit.jupiter.params.shadow.com.univocity.parsers.annotations.Copy;

public class KafkaTestCode {

  private static void produceTestMessages() {
    Properties properties = new Properties();
    properties.put(ProducerConfig.BOOTSTRAP_SERVERS_CONFIG, "localhost:9092");
    properties.put(ProducerConfig.KEY_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
    properties.put(ProducerConfig.VALUE_SERIALIZER_CLASS_CONFIG, StringSerializer.class.getName());
    String topic = "cart-events1";
    KafkaProducer producer = new KafkaProducer(properties);
    int counter = 0;
    while (counter < 1000000) {
      counter++;
      ProducerRecord<String, String> record = new ProducerRecord(topic, null, "" + counter);
      producer.send(record);
    }
    producer.flush();
    producer.close();
  }

}
