    import java.util.ArrayList;
    import java.util.List;
    import java.util.Scanner;


    class Passenger {
        private String name;
        private int age;
        private String passportNumber;

        public Passenger(String name, int age, String passportNumber) {
            this.name = name;
            this.age = age;
            this.passportNumber = passportNumber;
        }


        public String getName() {
            return name;
        }

        @Override
        public String toString() {
            return "Name: " + name + ", Age: " + age + ", Passport Number: " + passportNumber;
        }
    }

    class Flight {
        private String flightNumber;
        private String destination;
        private int availableSeats;
        private List<Passenger> passengers;

        public Flight(String flightNumber, String destination, int availableSeats) {
            this.flightNumber = flightNumber;
            this.destination = destination;
            this.availableSeats = availableSeats;
            this.passengers = new ArrayList<>();
        }

        public String getFlightNumber() {
            return flightNumber;
        }

        public String getDestination() {
            return destination;
        }

        public int getAvailableSeats() {
            return availableSeats;
        }

        public List<Passenger> getPassengers() {
            return passengers;
        }

        public boolean bookSeat(Passenger passenger) {
            if (availableSeats > 0) {
                passengers.add(passenger);
                availableSeats--;
                return true;
            }
            return false;
        }

        @Override
        public String toString() {
            return "Flight Number: " + flightNumber + ", Destination: " + destination + ", Available Seats: " + availableSeats;
        }
    }

    public class AirlineReservationSystem {
        private static List<Flight> flights = new ArrayList<>();

        public static void main(String[] args) {
            initializeFlights();
            Scanner scanner = new Scanner(System.in);

            while (true) {
                System.out.println("Airline Reservation System Menu:");
                System.out.println("1. List Available Flights");
                System.out.println("2. Book a Flight");
                System.out.println("3. Exit");
                System.out.print("Enter your choice: ");

                int choice = scanner.nextInt();
                scanner.nextLine(); // Consume the newline character

                switch (choice) {
                    case 1:
                        listAvailableFlights();
                        break;
                    case 2:
                        bookAFlight(scanner);
                        break;
                    case 3:
                        System.out.println("Exiting the program. Thank you!");
                        scanner.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice. Please enter a valid option.");
                }
            }
        }

        private static void initializeFlights() {
            flights.add(new Flight("F101", "New York", 100));
            flights.add(new Flight("F102", "Los Angeles", 120));
            flights.add(new Flight("F103", "Chicago", 90));
        }

        private static void listAvailableFlights() {
            System.out.println("Available Flights:");
            for (Flight flight : flights) {
                System.out.println(flight);
            }
        }

        private static void bookAFlight(Scanner scanner) {
            System.out.print("Enter your name: ");
            String name = scanner.nextLine();
            System.out.print("Enter your age: ");
            int age = scanner.nextInt();
            scanner.nextLine(); // Consume the newline character
            System.out.print("Enter your passport number: ");
            String passportNumber = scanner.nextLine();
            System.out.print("Enter the flight number you want to book: ");
            String flightNumber = scanner.nextLine();

            Flight selectedFlight = null;
            for (Flight flight : flights) {
                if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
                    selectedFlight = flight;
                    break;
                }
            }

            if (selectedFlight != null) {
                Passenger passenger = new Passenger(name, age, passportNumber);
                if (selectedFlight.bookSeat(passenger)) {
                    System.out.println("Seat booked successfully!");
                } else {
                    System.out.println("Sorry, the flight is fully booked.");
                }
            } else {
                System.out.println("Invalid flight number. Please enter a valid flight number.");
            }
        }
    }
//-----------------------------------------------------------------------------------------------------
// import java.util.ArrayList;
// import java.util.List;
// import java.util.Scanner;

// class Passenger {
//     private String name;
//     private int age;
//     private String passportNumber;

//     public Passenger(String name, int age, String passportNumber) {
//         this.name = name;
//         this.age = age;
//         this.passportNumber = passportNumber;
//     }

//     public String getName() {
//         return name;
//     }

//     public String getPassportNumber() {
//         return passportNumber;
//     }

//     @Override
//     public String toString() {
//         return "Name: " + name + ", Age: " + age + ", Passport Number: " + passportNumber;
//     }
// }

// class Flight {
//     private String flightNumber;
//     private String companyName;
//     private String source;
//     private String destination;
//     private String date;
//     private String day;
//     private String boardingTime;
//     int availableSeats;
//     private List<Passenger> passengers;

//     public Flight(String flightNumber, String companyName, String source, String destination, String date, String day, String boardingTime, int availableSeats) {
//         this.flightNumber = flightNumber;
//         this.companyName = companyName;
//         this.source = source;
//         this.destination = destination;
//         this.date = date;
//         this.day = day;
//         this.boardingTime = boardingTime;
//         this.availableSeats = availableSeats;
//         this.passengers = new ArrayList<>();
//     }

//     public String getFlightNumber() {
//         return flightNumber;
//     }

//     public String getCompanyName() {
//         return companyName;
//     }

//     public String getSource() {
//         return source;
//     }

//     public String getDestination() {
//         return destination;
//     }

//     public String getDate() {
//         return date;
//     }

//     public String getDay() {
//         return day;
//     }

//     public String getBoardingTime() {
//         return boardingTime;
//     }

//     public int getAvailableSeats() {
//         return availableSeats;
//     }

//     public List<Passenger> getPassengers() {
//         return passengers;
//     }

//     public boolean bookSeat(Passenger passenger) {
//         if (availableSeats > 0 && passenger != null) {
//             passengers.add(passenger);
//             availableSeats--;
//             return true;
//         }
//         return false;
//     }

//     @Override
//     public String toString() {
//         return "Flight Company: " + companyName +
//                ", Flight Number: " + flightNumber +
//                ", Route: " + source + " to " + destination +
//                ", Date: " + date +
//                ", Day: " + day +
//                ", Boarding Time: " + boardingTime +
//                ", Available Seats: " + availableSeats;
//     }
// }

// public class AirlineReservationSystem {
//     private static List<Flight> flights = new ArrayList<>();

//     public static void main(String[] args) {
//         initializeFlights();
//         Scanner scanner = new Scanner(System.in);
//         boolean running = true;

//         while (running) {
//             System.out.println("\nAirline Reservation System Menu:");
//             System.out.println("1. List Available Flights");
//             System.out.println("2. Book a Flight");
//             System.out.println("3. Show Booked Tickets");
//             System.out.println("4. Cancel a Ticket");
//             System.out.println("5. Exit");
//             System.out.print("Enter your choice: ");

//             int choice = scanner.nextInt();
//             scanner.nextLine();

//             switch (choice) {
//                 case 1:
//                     listAvailableFlights();
//                     break;
//                 case 2:
//                     bookAFlight(scanner);
//                     break;
//                 case 3:
//                     showBookedTickets();
//                     break;
//                 case 4:
//                     cancelTicket(scanner);
//                     break;
//                 case 5:
//                     running = false;
//                     System.out.println("Exiting the program. Thank you!");
//                     break;
//                 default:
//                     System.out.println("Invalid choice. Please enter a valid option.");
//             }
//         }
//         scanner.close();
//     }

//     private static void initializeFlights() {
//         flights.add(new Flight("F101", "SkyJet Airlines", "New York", "Los Angeles", "2025-06-15", "Sunday", "14:30", 100));
//         flights.add(new Flight("F102", "AirNova", "Los Angeles", "Chicago", "2025-06-16", "Monday", "10:00", 120));
//         flights.add(new Flight("F103", "FlyFast Airways", "Chicago", "New York", "2025-06-17", "Tuesday", "16:45", 90));
//     }

//     private static void listAvailableFlights() {
//         System.out.println("\nAvailable Flights:");
//         for (Flight flight : flights) {
//             System.out.println(flight);
//         }
//     }

//     private static void bookAFlight(Scanner scanner) {
//         System.out.print("Enter your name: ");
//         String name = scanner.nextLine();
//         System.out.print("Enter your age: ");
//         int age = scanner.nextInt();
//         scanner.nextLine();
//         System.out.print("Enter your passport number: ");
//         String passportNumber = scanner.nextLine();
//         System.out.print("Enter the flight number you want to book: ");
//         String flightNumber = scanner.nextLine();

//         Flight selectedFlight = null;
//         for (Flight flight : flights) {
//             if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
//                 selectedFlight = flight;
//                 break;
//             }
//         }

//         if (selectedFlight != null) {
//             Passenger passenger = new Passenger(name, age, passportNumber);
//             if (selectedFlight.bookSeat(passenger)) {
//                 System.out.println("Seat booked successfully!");
//             } else {
//                 System.out.println("Sorry, the flight is fully booked.");
//             }
//         } else {
//             System.out.println("Invalid flight number. Please enter a valid flight number.");
//         }
//     }

//     private static void showBookedTickets() {
//         boolean ticketsFound = false;
//         System.out.println("\nBooked Tickets:");
//         for (Flight flight : flights) {
//             List<Passenger> passengers = flight.getPassengers();
//             if (!passengers.isEmpty()) {
//                 ticketsFound = true;
//                 System.out.println("=========================================");
//                 System.out.println("Flight Company: " + flight.getCompanyName());
//                 System.out.println("Flight Number: " + flight.getFlightNumber());
//                 System.out.println("Journey: " + flight.getSource() + " to " + flight.getDestination());
//                 System.out.println("Date: " + flight.getDate());
//                 System.out.println("Day: " + flight.getDay());
//                 System.out.println("Boarding Time: " + flight.getBoardingTime());
//                 System.out.println("Passengers:");
//                 for (Passenger p : passengers) {
//                     System.out.println(" - " + p);
//                 }
//             }
//         }

//         if (!ticketsFound) {
//             System.out.println("No tickets have been booked yet.");
//         }
//     }

//     private static void cancelTicket(Scanner scanner) {
//         System.out.print("Enter your passport number: ");
//         String passportNumber = scanner.nextLine();
//         System.out.print("Enter the flight number: ");
//         String flightNumber = scanner.nextLine();

//         Flight selectedFlight = null;
//         for (Flight flight : flights) {
//             if (flight.getFlightNumber().equalsIgnoreCase(flightNumber)) {
//                 selectedFlight = flight;
//                 break;
//             }
//         }

//         if (selectedFlight == null) {
//             System.out.println("Flight not found.");
//             return;
//         }

//         List<Passenger> passengers = selectedFlight.getPassengers();
//         Passenger toRemove = null;

//         for (Passenger p : passengers) {
//             if (p.getPassportNumber().equalsIgnoreCase(passportNumber)) {
//                 toRemove = p;
//                 break;
//             }
//         }
        

//         if (toRemove != null) {
//             passengers.remove(toRemove);
//             selectedFlight.availableSeats++;
//             System.out.println("Ticket cancelled successfully.");
//         } else {
//             System.out.println("No ticket found with the given passport number on this flight.");
//         }
//     }
// }
