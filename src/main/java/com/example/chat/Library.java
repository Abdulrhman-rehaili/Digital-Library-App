package com.example.chat;

import java.util.Scanner;
public class Library <T> {
    Scanner in = new Scanner(System.in);
    private Node head;

    public void Show() {
        boolean NotExit = true;
        do {

            Options();
            System.out.print("\t\t\t Choose an option: ");
            String choose = Input.String();


            if(choose.equals("1"))
                displayAllBooks();
            else if(choose.equals("2"))
                sortBooksByISBN();
            else if(choose.equals("3")) {
                System.out.println("Enter Title");
                String i = in.next();
                deleteBookByTitle((T) i);
            }
            else if(choose.equals("4")) {
                System.out.println("Enter ISBN");
                String i = in.next();
                deleteBookByISBN((T)i);
            }
            else if(choose.equals("5")) {
                System.out.println("Enter ISBN");
                String i = in.next();
                searchBookByISBN((T)i);
            }
            else if(choose.equals("6"))
                NotExit = Exit();

        } while (NotExit);
    }

    // method to add a book to the library
    public void addBook(T data) {
        Node <T> newNode= new Node<>(data);
        newNode.next = head;
        head = newNode;
    }

    // method to delete a book given ISBN
    public void deleteBookByISBN(T i) {
        Node prev = null;
        Node curr = head;
        while(curr != null && !((Book) curr.data).getIsbn().equals(i)) {
            prev = curr;
            curr = curr.next;
        }
        if(curr == null) {
            // book not found
            return;
        }
        if(prev == null) {
            // book to be deleted is the head node
            head = head.next;
        } else {
            prev.next = curr.next;
        }
    }

    // method to delete a book given title
    public void deleteBookByTitle(T i) {
        Node prev = null;
        Node curr = head;
        while(curr != null && !((Book) curr.data).getTitle().equals(i)) {
            prev = curr;
            curr = curr.next;
        }
        if(curr == null) {
            // book not found
            return;
        }
        if(prev == null) {
            // book to be deleted is the head node
            head = head.next;
        } else {
            prev.next = curr.next;
        }
    }

    // method to update a book given ISBN
    public void updateBookByISBN(T isbn, T title, T authorName, boolean isAvailable, T pages, T copies,T Boolean) {
        Node curr = head;
        while(curr != null && !((Book) curr.data).getIsbn().equals(isbn)) {
            curr = curr.next;
        }
        if(curr == null) {
            // book not found
            return;
        }
        ((Book) curr.data).setTitle(title);
        ((Book) curr.data).setAuthorName(authorName);
        ((Book) curr.data).setAvailable(isAvailable);
        ((Book) curr.data).setPages(pages);
        ((Book) curr.data).setCopies(copies);
        ((Book) curr.data).setBoolean(copies);
    }

    // method to sort the linked list by ISBN using bubble sort algorithm
    public void sortBooksByISBN() {
        if(head == null) {
            return;
        }
        boolean swapped = true;
        while(swapped) {
            swapped = false;
            Node curr = head;
            while(curr.next != null) {
                if(((String) ((Book) curr.data).getIsbn()).compareTo((String) ((Book) curr.next.data).getIsbn()) > 0) {
                    swap(curr, curr.next);
                    swapped = true;
                }
                curr = curr.next;
            }
        }
    }

    // helper method to swap the positions of two nodes in the linked list
    private void swap(Node node1, Node node2) {
        Book tempBook = (Book) node1.data;
        node1.data = node2.data;
        node2.data = tempBook;
    }

    // method to search for a book using ISBN
    public Book searchBookByISBN(T i) {

        Node curr = head;
        while(curr != null) {
            if(((String) ((Book) curr.data).getIsbn()).equalsIgnoreCase((String) i)) {
                System.out.println("Found Book>>> "+("[ISBN: "+((Book) curr.data).getIsbn()+ " Title: " + ((Book) curr.data).getTitle() + " Author name: " +((Book) curr.data).getAuthorName() + " pages: " +((Book) curr.data).getPages()
                        + " Copies: " + ((Book) curr.data).getCopies() + " Boolean: " + ((Book) curr.data).getBoolean() + "]"));
                return (Book) curr.data;
            }
            curr = curr.next;
        }
        return null;
    }


    // method to display all books in the linked list
    public void displayAllBooks() {
        Node curr = head;
        while(curr != null) {
            System.out.print(("[ISBN: "+((Book) curr.data).getIsbn()+ " Title: " + ((Book) curr.data).getTitle() + " Author name: " +((Book) curr.data).getAuthorName() + " pages: " +((Book) curr.data).getPages()
                    + " Copies: " + ((Book) curr.data).getCopies() + " Boolean: " + ((Book) curr.data).getBoolean() + "]"+"-->"));
            curr = curr.next;
        }System.out.print("[]");
    }
    public boolean Exit() {
        System.out.println("\n-------------------------------------[Exit]---------------------------------------\n");
        System.out.println("Thank You");
        return false;
    }

    private void Options() {
        System.out.println("\n==================================================================================");
        System.out.println("\t\t\tWelcome to Library");
        System.out.println("==================================================================================");
        System.out.println("(1) Display all book");
        System.out.println("(2) Sort Book");
        System.out.println("(3) Delet Book By Title");
        System.out.println("(4) Delet Book By ISBN");
        System.out.println("(5) Search Book By ISBN");
        System.out.println("(6) Exit ");
    }
}