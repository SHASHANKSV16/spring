package com.xworkz.thingsapp;

import com.xworkz.thingsapp.config.ThingsConfiguration;
import com.xworkz.thingsapp.things.*;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import java.util.List;

public class Runner {
    public static void main(String[] args) {
        ApplicationContext applicationContext = new AnnotationConfigApplicationContext(ThingsConfiguration.class);

        List<Bag> bags = applicationContext.getBean("a1", List.class);
        bags.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Bed> beds = applicationContext.getBean("a2", List.class);
        beds.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<BedSheet> bedSheets = applicationContext.getBean("a3", List.class);
        bedSheets.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Book> books = applicationContext.getBean("a4", List.class);
        books.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Calender> calenders = applicationContext.getBean("a5", List.class);
        calenders.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Camera> cameras = applicationContext.getBean("a6", List.class);
        cameras.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Chair> chairs = applicationContext.getBean("a7", List.class);
        chairs.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Charger> chargers = applicationContext.getBean("a8", List.class);
        chargers.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Door> doors = applicationContext.getBean("a9", List.class);
        doors.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Drone> drones = applicationContext.getBean("a10", List.class);
        drones.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Fan> fans = applicationContext.getBean("getFans", List.class);
        fans.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Games> games = applicationContext.getBean("a12", List.class);
        games.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<GasStove> gasStoves = applicationContext.getBean("a13", List.class);
        gasStoves.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Gate> gates = applicationContext.getBean("a14", List.class);
        gates.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Headphone> headphones = applicationContext.getBean("a15", List.class);
        headphones.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Iron> irons = applicationContext.getBean("a16", List.class);
        irons.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Keyboard> keyboards = applicationContext.getBean("a17", List.class);
        keyboards.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Laptop> laptops = applicationContext.getBean("a18", List.class);
        laptops.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<MobileApps> mobileApps = applicationContext.getBean("a19", List.class);
        mobileApps.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Mouse> mice = applicationContext.getBean("a20", List.class);
        mice.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Pant> pants = applicationContext.getBean("a21", List.class);
        pants.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Pen> pens = applicationContext.getBean("a22", List.class);
        pens.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Phone> phones = applicationContext.getBean("a23", List.class);
        phones.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Photo> photos = applicationContext.getBean("a24", List.class);
        photos.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Places> places = applicationContext.getBean("a25", List.class);
        places.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<PowerBank> powerBanks = applicationContext.getBean("a26", List.class);
        powerBanks.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Printer> printers = applicationContext.getBean("a27", List.class);
        printers.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Refrigerator> refrigerators = applicationContext.getBean("a28", List.class);
        refrigerators.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Shirt> shirts = applicationContext.getBean("a29", List.class);
        shirts.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<SoftwareCompanies> softwareCompanies = applicationContext.getBean("a30", List.class);
        softwareCompanies.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Speaker> speakers = applicationContext.getBean("a31", List.class);
        speakers.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<TV> tvs = applicationContext.getBean("a33", List.class);
        tvs.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<WashingMachine> washingMachines = applicationContext.getBean("a34", List.class);
        washingMachines.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

        List<Watch> watches = applicationContext.getBean("a35", List.class);
        watches.stream().forEach(System.out::println);
        System.out.println("----------------------------------------------------------------------------------");

    }
}
