# Delicious Delights 

console pos application for building customized sandwiches
and placing deli orders.


## Description of the Project
application for taking customized sandwich orders.
Customers choose a sandwich’s bread and size, add toppings, 
and can add drinks or chips. The application puts the selected items into an order,
displays the order details and total cost, and saves a receipt when the customer confirms 
the order.

## Features

- Create sandwiches with a selected bread and size.
- Add toppings to sandwiches.
- Add completed sandwiches, drinks, and chips to an order.
- Calculate and display the order total.
- Display the order details at checkout.
- Save a receipt when the customer confirms the order.



## User Stories



* As a customer, I want to see the menu so that I can choose what to order.
* As a customer, I want to choose a sandwich size and bread so that I can customize my sandwich.
* As a customer, I want to add toppings to my sandwich so that it is made the way I like.
* As a customer, I want to choose extra portions of meat or cheese so that I can customize those toppings.
* As a customer, I want to choose whether my sandwich is toasted so that it is prepared the way I prefer.
* As a customer, I want to add multiple sandwiches to my order so that I can order for myself or others.
* As a customer, I want to add drinks or chips so that I can complete my meal.
* As a customer, I want to review my order and its total cost before checkout so that I can confirm it is correct.
* ## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>

### Running the application

1. Clone this repository, or download it as a zip and unzip it.
2. In IntelliJ: File > Open, pick the project folder (the one that holds `../Account-Ledger/pom.xml`), press Open.
3. Wait for IntelliJ to finish indexing (progress bar at the bottom).
4. Open `src/main/java/com/pluralsight/YourMainClassName.java`. <!-- replace YourMainClassName with the class that has main -->
5. Right-click inside the file and choose Run 'YourMainClassName.main()'.





## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo




<!-- Pictures of the app running: the console for a console app, Insomnia or Swagger for an API.
     Screenshots are enough; a GIF is a bonus.
     1. Create a folder named `images` at the project root, next to `pom.xml`.
     2. Take screenshots of the app in the IntelliJ console (the menu, one feature, one error message):
          Windows: Win + Shift + S, drag a rectangle, then paste into Paint and save as PNG, or open the
                   notification and save. Save into the `images` folder.
          Mac:     Shift + Cmd + 4, drag a rectangle. The file lands on the Desktop; move it into `images`.
     3. Name the files by what they show: `images/menu.png`, `images/search.png`.
     4. Reference each one below with a relative path. No spaces in file names.
     5. Commit the images with the rest of your work (Git > Commit shows them as unversioned files: tick them).
     Optional GIF: LICEcap (free, Windows and Mac, <https://www.cockos.com/licecap/>) records a region of the
     screen straight to a .gif. Keep it under 10 seconds and under 10 MB, save it into `images`. -->

![Main menu](ScreenRecording2026-12-04025439-ezgif.com-video-to-gif-converter.gif)

![One feature in action](ScreenRecording2026-12-04025509-ezgif.com-video-to-gif-converter.gif)

## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->
```java
LocalDate today = LocalDate.now();

// calculate the date range for the previous calendar year
LocalDate start = today.withDayOfYear(1).minusYears(1);
LocalDate end = today.withDayOfYear(1).minusDays(1);


```

## Future Work



-work more on the design 


## Resources



- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>
- orace: <https://docs.oracle.com/en/java//>

## Author



**Nahom Hagos**

## Thanks


Thank you to Raymound ! for teaching me how to code !!!