package com.lld;

import com.lld.models.NotificationType;
import com.lld.models.Publisher;
import com.lld.models.PublisherType;
import com.lld.models.Subscriber;
import com.lld.models.SubscriberType;
import com.lld.models.Topic;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args ) throws InterruptedException
    {
        PubSub broker = PubSub.getInstance();

        // 2. Create Publishers
        Publisher sportsPublisher = broker.createPublisher("ESPN", PublisherType.SIMPLE);
        Publisher weatherPublisher = broker.createPublisher("WeatherChannel", PublisherType.SIMPLE);

        // 3. Create Topics
        Topic sportsTopic = broker.createTopic(sportsPublisher, "Sports News");
        Topic weatherTopic = broker.createTopic(weatherPublisher, "Severe Weather Alerts");

        // 4. Create Subscribers 
        // Alice prefers standard news, Bob prefers high-priority alerts, Charlie wants both
        Subscriber alice = broker.createSubscriber("Alice", "alice@email.com", SubscriberType.NOTIFICATION, NotificationType.NEWS);
        Subscriber bob = broker.createSubscriber("Bob", "bob@email.com", SubscriberType.ALERT, NotificationType.ALERT);
        Subscriber charlie = broker.createSubscriber("Charlie", "charlie@email.com", SubscriberType.NOTIFICATION, NotificationType.NEWS);

        // 5. Subscribe users to topics
        broker.subscribe(alice, sportsTopic);
        broker.subscribe(charlie, sportsTopic);

        broker.subscribe(bob, weatherTopic);
        broker.subscribe(charlie, weatherTopic);

        // 6. Publish Messages
        System.out.println("==== Publishing Initial Messages ====");
        broker.publish("Manchester United wins the derby 2-1!", sportsTopic);
        broker.publish("TORNADO WARNING: Seek shelter immediately!", weatherTopic);

        // We sleep the main thread briefly because our broker uses an ExecutorService.
        // This gives the async background threads time to print to the console.
        Thread.sleep(100);

        // 7. Demonstrate Unsubscribe
        System.out.println("\n==== Charlie unsubscribes from Sports ====");
        broker.unsubscribe(charlie, sportsTopic);

        // 8. Publish again to verify unsubscription
        broker.publish("Lakers secure a spot in the playoffs.", sportsTopic);

        // Sleep briefly again to catch async output
        Thread.sleep(100);
        
        System.out.println("\n==== Execution Finished ====");
        
        // Note: In a real Java app, you'd want to expose a shutdown method on your PubSub 
        // class to cleanly terminate the ExecutorService (e.g., executorService.shutdown()), 
        // otherwise the JVM will keep running waiting for new tasks.
        System.exit(0);
    }
}
