package com.pluralsight;

import com.pluralsight.order.Order;

import java.io.FileWriter;
import java.io.IOException;

public class ReceiptWriter {
    public void printAndSaveReceipt(Order order) {
        try ( FileWriter writer = new FileWriter("receipt.txt")) {
            String receipt= order.getReceiptText();

             writer.write(receipt);
            System.out.println(receipt);

        } catch (IOException e) {
            System.out.println("Could not save receipt ");
        }

    }

}
