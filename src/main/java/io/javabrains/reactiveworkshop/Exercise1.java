package io.javabrains.reactiveworkshop;

public class Exercise1 {

    public static void main(String[] args) {

        // Use StreamSources.intNumbersStream() and StreamSources.userStream()

        // Print all numbers in the intNumbersStream stream
        // TODO: Write code here
    	System.out.println("Print all numbers ");
    	StreamSources.intNumbersStream().forEach(n -> System.out.println(n));

        // Print numbers from intNumbersStream that are less than 5
        // TODO: Write code here
    	System.out.println("Print all numbers less than 5");
    	StreamSources.intNumbersStream().filter(e -> e < 5).forEach(System.out::println);

        // Skip first in intNumbersStream that's greater than 5
        // TODO: Write code here
    	System.out.println("Skip first number and print all others greater than 5");
    	StreamSources.intNumbersStream().filter(e -> e > 5).skip(1).forEach(System.out::println);
    	
    	// Print the second and third numbers in intNumbersStream that's greater than 5
        // TODO: Write code here
    	System.out.println("Print the second and third numbers greater than 5");
    	StreamSources.intNumbersStream().filter(e -> e > 5).skip(1).limit(2).forEach(System.out::println);
    	
        //  Print the first number in intNumbersStream that's greater than 5.
        //  If nothing is found, print -1
        // TODO: Write code here
    	System.out.println("Print first number greater than 5 else -1");
    	Integer integer = StreamSources.intNumbersStream().filter(e -> e > 5).findFirst().orElse(-1);
    	System.out.println(integer);

        // Print first names of all users in userStream
        // TODO: Write code here
    	System.out.println("Print first names of all users");
    	StreamSources.userStream().map(user -> user.getFirstName()).forEach(System.out::println);

        // Print first names in userStream for users that have IDs from number stream
        // TODO: Write code here
    	System.out.println("Print first names for users that have IDs from number stream");
    	StreamSources.userStream().filter(u -> StreamSources.intNumbersStream().anyMatch(n -> n == u.getId())).forEach(System.out::println);

    }

}
