package org.example;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static Scanner s = new Scanner(System.in);
    static List<Member> mList = new ArrayList<>();
    static List<Book> bList = new ArrayList<>();
    public static void main(String[] args) {
        while(true) {
            System.out.println("Enter role(Member/Admin/Exit): ");
            String role = s.nextLine().toLowerCase();
            if (role.equals("member")) memberFunctions();
            else if(role.equals("admin")) adminFunctions();
            else if(role.equals("exit")){
                System.out.println("Exiting..");
                System.exit(0);
            }
            else System.out.println("Invalid choice!!");
        }
    }
    public static void memberFunctions(){
        outer: while(true){
            System.out.println("1. Create Member\n2. Issue Book\n3. Return Book\n4. Exit\nEnter your choice: ");
            int ch = s.nextInt();
            s.nextLine();
            switch(ch){
                case 1:
                    System.out.println("Enter name: ");
                    String name = s.nextLine();
                    mList.add(new Member(name));
                    System.out.println("Member added successfully!!");
                    break;
                case 2:
                    System.out.println("Enter member id: ");
                    int id = s.nextInt();
                    for(Member m : mList) {
                        if (m.getMemberId() == id) {
                            if (m.getIssuedBook() != null) {
                                System.out.println("Already book issued");
                                continue outer;
                            }
                            System.out.println("Enter book title: ");
                            s.nextLine();
                            String bName = s.nextLine().toLowerCase();
                            for(Book b : bList){
                                if(b.getTitle().equals(bName)){
                                    if(b.getIssuedStatus().equals("Not Available")){
                                        System.out.println("Book currently unavailable!!");
                                        continue outer;
                                    }
                                    m.setIssuedBook(b);
                                    m.setIssuedDate(LocalDate.now());
                                    m.setDueDate(LocalDate.now().plusDays(7));
                                    b.setIssuedStatus("Not Available");
                                    System.out.println("Book issued successfully!!");
                                    continue outer;
                                }
                            }
                            System.out.println("Book title not available!!");
                            continue outer;
                        }
                    }
                    System.out.println("Member not found!!");
                    break;
                case 3:
                    System.out.println("Enter member id: ");
                    id = s.nextInt();
                    for(Member m : mList) {
                        if (m.getMemberId() == id) {
                            m.getIssuedBook().setIssuedStatus("Available");
                            long diff = ChronoUnit.DAYS.between(m.getDueDate(), LocalDate.now());
                            if(diff > 0)
                                System.out.println("Due date exceeded 7 days\nFine amount: " + 10 * diff);
                            else
                                System.out.println("No delay");
                            m.setIssuedBook(null);
                            m.setIssuedDate(null);
                            m.setDueDate(null);
                            System.out.println("Book returned successfully!!");
                            continue outer;
                        }
                    }
                    System.out.println("Member not found!!");
                    break;
                case 4:
                    System.out.println("Exiting..");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
    public static void adminFunctions(){
        outer: while(true){
            System.out.println("1. Add Book\n2. Remove Book\n3. Update Book"
                    + "\n4. Show All Books\n5. Remove Member\n6. Exit\nEnter your choice: ");
            int ch = s.nextInt();
            switch(ch){
                case 1:
                    System.out.println("Enter book title: ");
                    s.nextLine();
                    String name = s.nextLine();
                    System.out.println("Enter book author: ");
                    String author = s.nextLine();
                    bList.add(new Book(name, author, "Available"));
                    System.out.println("Book added successfully!!");
                    break;
                case 2:
                    System.out.println("Enter book id: ");
                    int id = s.nextInt();
                    Iterator<Book> bIt = bList.iterator();
                    while(bIt.hasNext()){
                        Book b = bIt.next();
                        if(b.getBookId() == id){
                            bIt.remove();
                            System.out.println("Book removed successfully!!");
                            continue outer;
                        }
                    }
                    System.out.println("Book not found!!");
                    break;
                case 3:
                    System.out.println("Enter book id: ");
                    id = s.nextInt();
                    for(Book b : bList){
                        if(b.getBookId() == id){
                            s.nextLine();
                            name = s.nextLine();
                            author = s.nextLine();
                            b.setTitle(name);
                            b.setAuthor(author);
                            System.out.println("Book updated successfully!!");
                            continue outer;
                        }
                    }
                    System.out.println("Book not found!!");
                    break;
                case 4:
                    if(bList.isEmpty()) System.out.println("No book available!!");
                    else
                        for(Book b : bList)
                            System.out.println(b);
                    break;
                case 5:
                    System.out.println("Enter member id: ");
                    id = s.nextInt();
                    Iterator<Member> it = mList.iterator();
                    while(it.hasNext()){
                        Member m = it.next();
                        if(m.getMemberId() == id){
                            if(m.getIssuedBook() != null)
                                m.getIssuedBook().setIssuedStatus("Available");
                            it.remove();
                            System.out.println("Member removed successfully!!");
                            continue outer;
                        }
                    }
                    System.out.println("Member not found!!");
                    break;
                case 6:
                    System.out.println("Exiting..");
                    return;
                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}