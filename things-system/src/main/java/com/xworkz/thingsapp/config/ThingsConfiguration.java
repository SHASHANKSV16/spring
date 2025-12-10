package com.xworkz.thingsapp.config;

import com.xworkz.thingsapp.things.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import java.util.ArrayList;
import java.util.List;

@Configuration
@ComponentScan(basePackages = "com.xworkz.thingsapp")
public class ThingsConfiguration {

    @Bean("a1")
    public List<Bag> getBags() {
        List<Bag> bags = new ArrayList<>();
        bags.add(new Bag(1, "Skybags", "Backpack", "Polyester", 1800, 25, true, "Black"));
        bags.add(new Bag(2, "American Tourister", "Travel", "Nylon", 3200, 45, true, "Blue"));
        bags.add(new Bag(3, "Puma", "Gym", "Canvas", 1500, 20, false, "Red"));
        bags.add(new Bag(4, "Adidas", "School", "Polyester", 2200, 30, true, "Grey"));
        bags.add(new Bag(5, "Wildcraft", "Trekking", "Nylon", 4500, 60, true, "Olive"));
        bags.add(new Bag(6, "HP", "Laptop", "Leather", 2800, 35, false, "Brown"));
        bags.add(new Bag(7, "Dell", "Office", "Polyester", 2500, 28, true, "Black"));
        bags.add(new Bag(8, "F Gear", "College", "Canvas", 2000, 32, true, "Navy Blue"));
        bags.add(new Bag(9, "Safari", "Travel", "Polyester", 3800, 55, true, "Maroon"));
        bags.add(new Bag(10, "Reebok", "Sports", "Nylon", 1900, 25, false, "Green"));
        bags.add(new Bag(11, "Nike", "Kit Bag", "Polyester", 2600, 40, true, "Black"));
        bags.add(new Bag(12, "Lavie", "Hand Bag", "Leather", 4200, 18, false, "Pink"));
        bags.add(new Bag(13, "Tommy Hilfiger", "Office", "Leather", 5200, 30, false, "Tan"));
        bags.add(new Bag(14, "Puma", "Sling", "Canvas", 1400, 10, false, "Yellow"));
        bags.add(new Bag(15, "VIP", "Trolley", "Hard Plastic", 6500, 70, true, "Silver"));
        return bags;
    }

    @Bean("a2")
    public List<Bed> getBeds() {
        List<Bed> beds = new ArrayList<>();
        beds.add(new Bed(1, "Wakefit", "Wood", "Single", "Brown", 12000, true, false));
        beds.add(new Bed(2, "Sleepyhead", "Engineered Wood", "Queen", "Walnut", 18000, true, false));
        beds.add(new Bed(3, "Durian", "Teak Wood", "King", "Dark Brown", 35000, true, false));
        beds.add(new Bed(4, "IKEA", "Metal", "Single", "Black", 9000, false, true));
        beds.add(new Bed(5, "Urban Ladder", "Plywood", "Queen", "White", 22000, true, false));
        beds.add(new Bed(6, "Godrej", "Steel", "Single", "Grey", 11000, false, true));
        beds.add(new Bed(7, "Home Centre", "Solid Wood", "King", "Mahogany", 28000, true, false));
        beds.add(new Bed(8, "Nilkamal", "Plastic", "Single", "Cream", 7500, false, true));
        beds.add(new Bed(9, "Pepperfry", "Engineered Wood", "Queen", "Oak", 24000, true, false));
        beds.add(new Bed(10, "RoyalOak", "Sheesham Wood", "King", "Natural", 40000, true, false));
        beds.add(new Bed(11, "IKEA", "Particle Board", "Double", "White", 14000, false, true));
        beds.add(new Bed(12, "Durian", "Metal", "Double", "Black", 16000, false, true));
        beds.add(new Bed(13, "Godrej Interio", "Solid Wood", "Queen", "Walnut", 29000, true, false));
        beds.add(new Bed(14, "Urban Ladder", "Fabric Upholstered", "King", "Beige", 45000, true, false));
        beds.add(new Bed(15, "Sleepyhead", "Engineered Wood", "Double", "Teak", 17000, true, false));
        return beds;
    }

    @Bean("a3")
    public List<BedSheet> getBedSheets() {
        List<BedSheet> bedSheets = new ArrayList<>();
        bedSheets.add(new BedSheet(1, "Bombay Dyeing", "Cotton", "Single", "Blue", 1200, false, true));
        bedSheets.add(new BedSheet(2, "Portico", "Cotton", "Double", "Grey", 1800, true, true));
        bedSheets.add(new BedSheet(3, "Trident", "Polycotton", "Queen", "White", 1500, true, true));
        bedSheets.add(new BedSheet(4, "Raymond Home", "Cotton", "King", "Maroon", 2200, true, true));
        bedSheets.add(new BedSheet(5, "Story@Home", "Microfiber", "Double", "Purple", 1400, true, true));
        bedSheets.add(new BedSheet(6, "Amazon Basics", "Cotton", "Single", "Green", 999, false, true));
        bedSheets.add(new BedSheet(7, "Spaces", "Cotton", "Queen", "Peach", 1700, true, true));
        bedSheets.add(new BedSheet(8, "SWAYAM", "Silk Blend", "King", "Golden", 2600, true, false));
        bedSheets.add(new BedSheet(9, "Flipkart SmartBuy", "Polycotton", "Double", "Teal", 1300, true, true));
        bedSheets.add(new BedSheet(10, "Casa Copenhagen", "Cotton", "King", "Navy Blue", 2400, true, true));
        bedSheets.add(new BedSheet(11, "D'Decor", "Satin", "Queen", "Silver", 3200, true, false));
        bedSheets.add(new BedSheet(12, "Maspar", "Cotton", "Double", "Cream", 2100, true, true));
        bedSheets.add(new BedSheet(13, "Urban Ladder", "Linen", "King", "Beige", 3500, true, false));
        bedSheets.add(new BedSheet(14, "Home Sizzler", "Microfiber", "Single", "Red", 1100, false, true));
        bedSheets.add(new BedSheet(15, "Wakefit", "Cotton", "Queen", "Brown", 1900, true, true));
        return bedSheets;
    }

    @Bean("a4")
    public List<Book> getBooks() {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Clean Code", "Robert C. Martin", "Programming", "English", 650, 464, true));
        books.add(new Book(2, "Java: The Complete Reference", "Herbert Schildt", "Programming", "English", 850, 1248, false));
        books.add(new Book(3, "Atomic Habits", "James Clear", "Self Help", "English", 499, 320, false));
        books.add(new Book(4, "Wings of Fire", "A. P. J. Abdul Kalam", "Autobiography", "English", 399, 180, false));
        books.add(new Book(5, "The Alchemist", "Paulo Coelho", "Fiction", "English", 350, 208, false));
        books.add(new Book(6, "Think and Grow Rich", "Napoleon Hill", "Motivation", "English", 450, 238, false));
        books.add(new Book(7, "Rich Dad Poor Dad", "Robert Kiyosaki", "Finance", "English", 499, 336, false));
        books.add(new Book(8, "Ikigai", "Héctor García", "Self Help", "English", 399, 208, false));
        books.add(new Book(9, "You Can Win", "Shiv Khera", "Motivation", "English", 299, 220, false));
        books.add(new Book(10, "The Power of Your Subconscious Mind", "Joseph Murphy", "Spiritual", "English", 375, 312, false));
        books.add(new Book(11, "Ramayana", "Valmiki", "Mythology", "Sanskrit", 900, 900, true));
        books.add(new Book(12, "Mahabharata", "Vyasa", "Mythology", "Sanskrit", 1200, 1200, true));
        books.add(new Book(13, "Harry Potter", "J.K. Rowling", "Fantasy", "English", 599, 450, true));
        books.add(new Book(14, "Sherlock Holmes", "Arthur Conan Doyle", "Mystery", "English", 550, 350, true));
        books.add(new Book(15, "Bhagavad Gita", "Vyasa", "Spiritual", "Sanskrit", 299, 180, false));
        return books;
    }

    @Bean("a5")
    public List<Calender> getCalenders() {
        List<Calender> calenders = new ArrayList<>();
        calenders.add(new Calender(1, "2024", "Wall", "English", 12, "A3", true, 199));
        calenders.add(new Calender(2, "2025", "Desk", "English", 12, "A5", false, 149));
        calenders.add(new Calender(3, "2024", "Wall", "Kannada", 12, "A3", true, 179));
        calenders.add(new Calender(4, "2025", "Wall", "Hindi", 12, "A4", true, 189));
        calenders.add(new Calender(5, "2024", "Pocket", "English", 12, "Small", false, 99));
        calenders.add(new Calender(6, "2025", "Desk", "Kannada", 12, "A5", false, 159));
        calenders.add(new Calender(7, "2024", "Wall", "Telugu", 12, "A3", true, 169));
        calenders.add(new Calender(8, "2025", "Table", "English", 12, "A4", false, 199));
        calenders.add(new Calender(9, "2024", "Religious", "Sanskrit", 12, "A3", true, 249));
        calenders.add(new Calender(10, "2025", "Office", "English", 12, "A4", true, 299));
        calenders.add(new Calender(11, "2024", "Kids", "English", 12, "A4", true, 179));
        calenders.add(new Calender(12, "2025", "Nature", "English", 12, "A3", true, 229));
        calenders.add(new Calender(13, "2024", "Festival", "Hindi", 12, "A3", true, 209));
        calenders.add(new Calender(14, "2025", "Motivation", "English", 12, "A4", true, 199));
        calenders.add(new Calender(15, "2024", "Spiritual", "Sanskrit", 12, "A3", true, 259));
        return calenders;
    }

    @Bean("a6")
    public List<Camera> getCameras() {
        List<Camera> cameras = new ArrayList<>();
        cameras.add(new Camera(1, "Canon", "EOS 1500D", 38000, 24, "18-55mm", true, true));
        cameras.add(new Camera(2, "Nikon", "D3500", 42000, 24, "18-55mm", true, false));
        cameras.add(new Camera(3, "Sony", "Alpha A6000", 52000, 24, "16-50mm", true, true));
        cameras.add(new Camera(4, "Fujifilm", "X-T200", 56000, 24, "15-45mm", true, true));
        cameras.add(new Camera(5, "Panasonic", "Lumix G7", 48000, 16, "14-42mm", true, true));
        cameras.add(new Camera(6, "Canon", "EOS 200D", 51000, 24, "18-55mm", true, true));
        cameras.add(new Camera(7, "Nikon", "D5600", 65000, 24, "18-55mm", true, true));
        cameras.add(new Camera(8, "Sony", "Alpha A6400", 78000, 24, "16-50mm", true, true));
        cameras.add(new Camera(9, "GoPro", "Hero 9", 36000, 20, "Wide Angle", true, true));
        cameras.add(new Camera(10, "GoPro", "Hero 11", 52000, 27, "Ultra Wide", true, true));
        cameras.add(new Camera(11, "DJI", "Osmo Action 3", 41000, 12, "Ultra Wide", true, true));
        cameras.add(new Camera(12, "Insta360", "One X2", 44000, 18, "360 Lens", true, true));
        cameras.add(new Camera(13, "Canon", "EOS R10", 89000, 24, "18-150mm", true, true));
        cameras.add(new Camera(14, "Sony", "ZV-E10", 76000, 24, "16-50mm", true, true));
        cameras.add(new Camera(15, "Nikon", "Z50", 82000, 21, "16-50mm", true, true));
        return cameras;
    }

    @Bean("a7")
    public List<Chair> getChairs() {
        List<Chair> chairs = new ArrayList<>();
        chairs.add(new Chair(1, "Nilkamal", "Plastic", "Office", "Black", 2200, true, true));
        chairs.add(new Chair(2, "Godrej", "Metal", "Office", "Grey", 4500, true, true));
        chairs.add(new Chair(3, "IKEA", "Wood", "Dining", "Brown", 3500, false, false));
        chairs.add(new Chair(4, "Durian", "Leather", "Executive", "Black", 12500, true, true));
        chairs.add(new Chair(5, "RoyalOak", "Wood", "Dining", "Teak", 4800, false, false));
        chairs.add(new Chair(6, "Home Centre", "Fabric", "Living Room", "Blue", 6200, true, false));
        chairs.add(new Chair(7, "Nilkamal", "Plastic", "Outdoor", "White", 1800, false, false));
        chairs.add(new Chair(8, "Urban Ladder", "Wood", "Study", "Walnut", 5100, false, false));
        chairs.add(new Chair(9, "Godrej Interio", "Leather", "Office", "Brown", 9800, true, true));
        chairs.add(new Chair(10, "Pepperfry", "Metal", "Visitor", "Black", 4200, false, false));
        chairs.add(new Chair(11, "IKEA", "Plastic", "Cafeteria", "Red", 2400, false, false));
        chairs.add(new Chair(12, "Durian", "Fabric", "Recliner", "Grey", 18500, true, false));
        chairs.add(new Chair(13, "RoyalOak", "Wood", "Rocking", "Natural", 7600, false, false));
        chairs.add(new Chair(14, "HomeTown", "Leather", "Office", "Tan", 11200, true, true));
        chairs.add(new Chair(15, "Nilkamal", "Plastic", "Study", "Green", 2100, false, false));
        return chairs;
    }

    @Bean("a8")
    public List<Charger> getChargers() {
        List<Charger> chargers = new ArrayList<>();
        chargers.add(new Charger(1, "Samsung", "Type-C", 1200, 25, true, true, "White"));
        chargers.add(new Charger(2, "Apple", "Lightning", 3200, 20, true, false, "White"));
        chargers.add(new Charger(3, "Mi", "Type-C", 899, 33, true, true, "Black"));
        chargers.add(new Charger(4, "Realme", "Type-C", 999, 30, true, true, "Yellow"));
        chargers.add(new Charger(5, "OnePlus", "Type-C", 1599, 65, true, true, "Red"));
        chargers.add(new Charger(6, "Boat", "Micro USB", 699, 15, false, false, "Black"));
        chargers.add(new Charger(7, "Ambrane", "Type-C", 849, 20, true, true, "White"));
        chargers.add(new Charger(8, "Portronics", "Type-C", 1099, 45, true, true, "Grey"));
        chargers.add(new Charger(9, "Syska", "Micro USB", 599, 12, false, false, "Blue"));
        chargers.add(new Charger(10, "Nothing", "Type-C", 1999, 45, true, true, "White"));
        chargers.add(new Charger(11, "Lenovo", "Type-C", 1299, 65, true, true, "Black"));
        chargers.add(new Charger(12, "Dell", "Type-C", 2499, 90, true, false, "Black"));
        chargers.add(new Charger(13, "HP", "Type-C", 2299, 65, true, false, "Grey"));
        chargers.add(new Charger(14, "Zebronics", "USB-A", 499, 10, false, false, "White"));
        chargers.add(new Charger(15, "Stuffcool", "Type-C", 1799, 100, true, true, "Black"));
        return chargers;
    }

    @Bean("a9")
    public List<Door> getDoors() {
        List<Door> doors = new ArrayList<>();
        doors.add(new Door(1, "Wood", "Main", "Brown", 210, 90, false, 12000));
        doors.add(new Door(2, "Steel", "Safety", "Grey", 205, 85, false, 18000));
        doors.add(new Door(3, "Glass", "Sliding", "Transparent", 200, 100, true, 25000));
        doors.add(new Door(4, "Wood", "Bedroom", "Teak", 205, 80, false, 9000));
        doors.add(new Door(5, "PVC", "Bathroom", "White", 195, 75, false, 6500));
        doors.add(new Door(6, "Aluminium", "Office", "Silver", 210, 95, true, 17000));
        doors.add(new Door(7, "Wood", "Kitchen", "Brown", 200, 85, false, 8000));
        doors.add(new Door(8, "Steel", "Factory", "Blue", 220, 110, false, 30000));
        doors.add(new Door(9, "Glass", "Showroom", "Black", 215, 105, true, 28000));
        doors.add(new Door(10, "Wood", "Pooja Room", "Sandal", 190, 70, false, 11000));
        doors.add(new Door(11, "PVC", "Bedroom", "Cream", 200, 80, false, 7000));
        doors.add(new Door(12, "Steel", "Garage", "Dark Grey", 230, 120, false, 35000));
        doors.add(new Door(13, "Glass", "Office", "Frosted", 210, 100, true, 26000));
        doors.add(new Door(14, "Wood", "Store Room", "Brown", 195, 75, false, 7500));
        doors.add(new Door(15, "Aluminium", "Balcony", "Black", 200, 90, true, 16000));
        return doors;
    }

    @Bean("a10")
    public List<Drone> getDrones() {
        List<Drone> drones = new ArrayList<>();
        drones.add(new Drone(1, "DJI", "Mini 2", 42000, 31, 10000, true, true));
        drones.add(new Drone(2, "DJI", "Air 2S", 95000, 30, 18000, true, true));
        drones.add(new Drone(3, "DJI", "Mavic 3", 185000, 46, 25000, true, true));
        drones.add(new Drone(4, "Parrot", "Anafi", 72000, 25, 15000, true, true));
        drones.add(new Drone(5, "Autel", "Evo Nano+", 88000, 28, 16000, true, true));
        drones.add(new Drone(6, "Holy Stone", "HS720", 35000, 26, 12000, true, true));
        drones.add(new Drone(7, "Snaptain", "SP500", 28000, 20, 8000, true, true));
        drones.add(new Drone(8, "Eachine", "EX5", 32000, 30, 10000, true, true));
        drones.add(new Drone(9, "Skydio", "2+", 165000, 27, 14000, true, true));
        drones.add(new Drone(10, "Ryze", "Tello", 12000, 13, 5000, true, false));
        drones.add(new Drone(11, "Potensic", "Dreamer 4K", 45000, 28, 12000, true, true));
        drones.add(new Drone(12, "Hubsan", "Zino Mini Pro", 52000, 40, 18000, true, true));
        drones.add(new Drone(13, "DJI", "FPV", 155000, 20, 16000, true, true));
        drones.add(new Drone(14, "Editor’s Pick", "E88 Pro", 6500, 15, 3000, false, true));
        drones.add(new Drone(15, "ToySky", "Kids Drone", 3500, 10, 2000, false, false));
        return drones;
    }

    public List<Fan> getFans() {
        List<Fan> fans = new ArrayList<>();
        fans.add(new Fan(1, "Usha", "Striker", 3200, "Brown", 5, 75.5, false));
        fans.add(new Fan(2, "Crompton", "Aura", 3500, "White", 5, 70.0, false));
        fans.add(new Fan(3, "Havells", "Andria", 4200, "Beige", 5, 80.0, true));
        fans.add(new Fan(4, "Bajaj", "Regal", 2900, "Black", 3, 65.0, false));
        fans.add(new Fan(5, "Orient", "Electric", 3800, "Ivory", 5, 78.0, true));
        fans.add(new Fan(6, "Atomberg", "Renesa", 6200, "White", 6, 35.0, true));
        fans.add(new Fan(7, "V-Guard", "Windsor", 4100, "Brown", 5, 72.0, false));
        fans.add(new Fan(8, "Syska", "Blaze", 3600, "Grey", 4, 68.0, true));
        fans.add(new Fan(9, "Polycab", "Aery", 4500, "White", 5, 74.0, false));
        fans.add(new Fan(10, "Khaitan", "Fairy", 3400, "Cream", 4, 70.0, false));
        fans.add(new Fan(11, "Luminous", "Rapido", 4800, "Black", 5, 76.0, true));
        fans.add(new Fan(12, "Candes", "Star", 3100, "Blue", 4, 69.0, false));
        fans.add(new Fan(13, "Anchor", "Roma", 3700, "White", 5, 73.0, false));
        fans.add(new Fan(14, "IBELL", "Prime", 5200, "Silver", 6, 60.0, true));
        fans.add(new Fan(15, "Eveready", "Swift", 2900, "Maroon", 3, 64.0, false));
        return fans;
    }

    @Bean("a12")
    public List<Games> getGames() {
        List<Games> games = new ArrayList<>();
        games.add(new Games(1, "GTA V", "Rockstar Games", "Action", "PC", 72.5, 4.8, true));
        games.add(new Games(2, "PUBG", "Krafton", "Battle Royale", "Mobile", 1.9, 4.5, true));
        games.add(new Games(3, "Minecraft", "Mojang", "Sandbox", "PC", 0.3, 4.9, true));
        games.add(new Games(4, "Call of Duty", "Activision", "Shooter", "PC", 120.0, 4.7, true));
        games.add(new Games(5, "FIFA 23", "EA Sports", "Sports", "PC", 50.0, 4.6, true));
        games.add(new Games(6, "Free Fire", "Garena", "Battle Royale", "Mobile", 1.8, 4.3, true));
        games.add(new Games(7, "God of War", "Santa Monica", "Action", "PlayStation", 70.0, 4.9, false));
        games.add(new Games(8, "Red Dead Redemption 2", "Rockstar Games", "Adventure", "PC", 150.0, 4.9, true));
        games.add(new Games(9, "Among Us", "Innersloth", "Party", "Mobile", 0.2, 4.4, true));
        games.add(new Games(10, "Forza Horizon 5", "Playground Games", "Racing", "PC", 110.0, 4.8, true));
        games.add(new Games(11, "Clash of Clans", "Supercell", "Strategy", "Mobile", 0.35, 4.6, true));
        games.add(new Games(12, "Assassin's Creed Valhalla", "Ubisoft", "Action", "PC", 130.0, 4.7, true));
        games.add(new Games(13, "Need for Speed Heat", "EA", "Racing", "PC", 45.0, 4.5, true));
        games.add(new Games(14, "Temple Run", "Imangi Studios", "Endless Runner", "Mobile", 0.1, 4.3, false));
        games.add(new Games(15, "Valorant", "Riot Games", "Shooter", "PC", 25.0, 4.8, true));
        return games;
    }

    @Bean("a13")
    public List<GasStove> getGasStoves() {
        List<GasStove> gasStoves = new ArrayList<>();
        gasStoves.add(new GasStove(1, "Prestige", "Marvel", 6500, 2, "Glass", true, "Black"));
        gasStoves.add(new GasStove(2, "Butterfly", "Rapid", 7200, 3, "Glass", true, "Black"));
        gasStoves.add(new GasStove(3, "Sunflame", "Crystal", 5800, 2, "Steel", false, "Silver"));
        gasStoves.add(new GasStove(4, "Pigeon", "Brio", 6900, 3, "Glass", true, "Black"));
        gasStoves.add(new GasStove(5, "Glen", "AutoSpark", 8900, 4, "Glass", true, "Black"));
        gasStoves.add(new GasStove(6, "Milton", "Smart Cook", 5400, 2, "Steel", false, "Grey"));
        gasStoves.add(new GasStove(7, "Lifelong", "Neo", 4800, 2, "Steel", false, "Black"));
        gasStoves.add(new GasStove(8, "Faber", "Hobtop", 12500, 4, "Glass", true, "Black"));
        gasStoves.add(new GasStove(9, "Elica", "Flexi", 13800, 4, "Glass", true, "Black"));
        gasStoves.add(new GasStove(10, "Prestige", "Royale", 7600, 3, "Glass", true, "Brown"));
        gasStoves.add(new GasStove(11, "Butterfly", "Smart", 6100, 2, "Steel", false, "Silver"));
        gasStoves.add(new GasStove(12, "Sunflame", "Style", 8300, 3, "Glass", true, "Red"));
        gasStoves.add(new GasStove(13, "Pigeon", "Ultra", 9200, 4, "Glass", true, "Black"));
        gasStoves.add(new GasStove(14, "Glen", "Prime", 7100, 3, "Steel", false, "Grey"));
        gasStoves.add(new GasStove(15, "Milton", "ProCook", 5600, 2, "Steel", false, "Black"));
        return gasStoves;
    }

    @Bean("a14")
    public List<Gate> getGates() {
        List<Gate> gates = new ArrayList<>();
        gates.add(new Gate(1, "Iron", "Main", "Black", 210, 120, true, 45000));
        gates.add(new Gate(2, "Steel", "Safety", "Grey", 200, 110, false, 38000));
        gates.add(new Gate(3, "Wood", "Villa", "Brown", 220, 140, false, 52000));
        gates.add(new Gate(4, "Aluminium", "Sliding", "Silver", 205, 125, true, 34000));
        gates.add(new Gate(5, "Iron", "Garden", "Green", 180, 100, false, 25000));
        gates.add(new Gate(6, "Steel", "Factory", "Blue", 230, 150, true, 60000));
        gates.add(new Gate(7, "Wood", "Farm", "Natural", 215, 135, false, 48000));
        gates.add(new Gate(8, "Aluminium", "Parking", "Black", 200, 130, true, 37000));
        gates.add(new Gate(9, "Iron", "Society", "Maroon", 220, 145, true, 55000));
        gates.add(new Gate(10, "Steel", "Warehouse", "Dark Grey", 240, 160, false, 65000));
        gates.add(new Gate(11, "Wood", "Resort", "Teak", 225, 140, false, 58000));
        gates.add(new Gate(12, "Aluminium", "Balcony", "White", 190, 105, true, 30000));
        gates.add(new Gate(13, "Iron", "School", "Blue", 210, 130, false, 42000));
        gates.add(new Gate(14, "Steel", "Hospital", "Silver", 215, 135, true, 50000));
        gates.add(new Gate(15, "Wood", "Temple", "Brown", 200, 120, false, 47000));
        return gates;
    }

    @Bean("a15")
    public List<Headphone> getHeadphones() {
        List<Headphone> headphones = new ArrayList<>();
        headphones.add(new Headphone(1, "Boat", "Rockerz 450", 1999, true, true, 15, "Over-Ear"));
        headphones.add(new Headphone(2, "Sony", "WH-1000XM4", 24999, true, true, 30, "Over-Ear"));
        headphones.add(new Headphone(3, "JBL", "Tune 510BT", 2999, true, false, 40, "On-Ear"));
        headphones.add(new Headphone(4, "Sennheiser", "HD 450BT", 17999, true, true, 30, "Over-Ear"));
        headphones.add(new Headphone(5, "Noise", "Two Wireless", 3499, true, false, 50, "On-Ear"));
        headphones.add(new Headphone(6, "Realme", "Buds Wireless 2", 2499, true, true, 22, "Neckband"));
        headphones.add(new Headphone(7, "OnePlus", "Bullets Z2", 1999, true, false, 30, "Neckband"));
        headphones.add(new Headphone(8, "Apple", "AirPods Max", 59999, true, true, 20, "Over-Ear"));
        headphones.add(new Headphone(9, "Skullcandy", "Crusher Evo", 18999, true, true, 40, "Over-Ear"));
        headphones.add(new Headphone(10, "Zebronics", "Zeb Rush", 1499, false, false, 0, "Wired"));
        headphones.add(new Headphone(11, "Philips", "SHP9500", 10999, false, false, 0, "Wired"));
        headphones.add(new Headphone(12, "AKG", "K92", 6999, false, false, 0, "Studio"));
        headphones.add(new Headphone(13, "Boult", "Audio ProBass", 1299, true, false, 24, "Neckband"));
        headphones.add(new Headphone(14, "pTron", "Bassbuds Duo", 999, true, false, 18, "TWS"));
        headphones.add(new Headphone(15, "Samsung", "Level U", 1599, true, false, 22, "Neckband"));
        return headphones;
    }

    @Bean("a16")
    public List<Iron> getIrons() {
        List<Iron> irons = new ArrayList<>();
        irons.add(new Iron(1, "Philips", "GC1905", 2499, 1440, true, true, "Blue"));
        irons.add(new Iron(2, "Bajaj", "Majesty MX 3", 1799, 1250, false, false, "White"));
        irons.add(new Iron(3, "Havells", "Fabio", 2899, 1800, true, true, "Red"));
        irons.add(new Iron(4, "Usha", "EI 1602", 1599, 1100, false, false, "Grey"));
        irons.add(new Iron(5, "Morphy Richards", "Steam Iron", 3299, 2000, true, true, "Purple"));
        irons.add(new Iron(6, "Prestige", "PRSI 4.0", 2199, 1600, true, true, "Black"));
        irons.add(new Iron(7, "Crompton", "ACGI", 1999, 1400, false, false, "White"));
        irons.add(new Iron(8, "Inalsa", "Steam Pro", 2699, 1800, true, true, "Blue"));
        irons.add(new Iron(9, "Syska", "Dry Iron", 1299, 1000, false, false, "Black"));
        irons.add(new Iron(10, "Orient", "Electric Iron", 1899, 1500, true, false, "Brown"));
        irons.add(new Iron(11, "Singer", "GI-200", 2399, 1600, true, true, "Silver"));
        irons.add(new Iron(12, "Kent", "Steam Force", 3599, 2200, true, true, "Black"));
        irons.add(new Iron(13, "Black+Decker", "BXIR2201", 2799, 2200, true, true, "Orange"));
        irons.add(new Iron(14, "Panasonic", "NI-E410T", 3099, 2100, true, true, "Green"));
        irons.add(new Iron(15, "Eveready", "Steam Iron", 1699, 1200, true, false, "Blue"));
        return irons;
    }

    @Bean("a17")
    public List<Keyboard> getKeyboards() {
        List<Keyboard> keyboards = new ArrayList<>();
        keyboards.add(new Keyboard(1, "Logitech", "K120", 699, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(2, "Dell", "KB216", 899, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(3, "HP", "C2500", 799, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(4, "Redragon", "K552", 3499, false, true, "QWERTY", "Black"));
        keyboards.add(new Keyboard(5, "Cosmic Byte", "CB-GK-16", 2899, false, true, "QWERTY", "Black"));
        keyboards.add(new Keyboard(6, "Zebronics", "Zeb-Transformer", 999, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(7, "Ant Esports", "MK1200", 1999, false, true, "QWERTY", "Black"));
        keyboards.add(new Keyboard(8, "Portronics", "Hydra 10", 1299, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(9, "Boat", "Airdopes Keys", 2499, true, false, "QWERTY", "White"));
        keyboards.add(new Keyboard(10, "Lenovo", "300 USB", 749, false, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(11, "Asus", "TUF K1", 3499, false, true, "QWERTY", "Black"));
        keyboards.add(new Keyboard(12, "Microsoft", "All-in-One", 2199, true, false, "QWERTY", "Black"));
        keyboards.add(new Keyboard(13, "Razer", "BlackWidow", 8999, false, true, "QWERTY", "Green"));
        keyboards.add(new Keyboard(14, "Cooler Master", "CK530", 7499, false, true, "QWERTY", "White"));
        keyboards.add(new Keyboard(15, "Apple", "Magic Keyboard", 11999, true, false, "QWERTY", "Silver"));
        return keyboards;
    }

    @Bean("a18")
    public List<Laptop> getLaptops() {
        List<Laptop> laptops = new ArrayList<>();
        laptops.add(new Laptop(1, "HP", "Pavilion 15", 65000, "Intel i5", 16, 512, true));
        laptops.add(new Laptop(2, "Dell", "Inspiron 3511", 58000, "Intel i5", 8, 512, false));
        laptops.add(new Laptop(3, "Lenovo", "IdeaPad 3", 52000, "Intel i3", 8, 256, false));
        laptops.add(new Laptop(4, "Asus", "VivoBook 14", 62000, "Intel i5", 16, 512, true));
        laptops.add(new Laptop(5, "Acer", "Aspire 7", 75000, "Ryzen 5", 16, 512, true));
        laptops.add(new Laptop(6, "Apple", "MacBook Air M1", 92000, "Apple M1", 8, 256, false));
        laptops.add(new Laptop(7, "Apple", "MacBook Pro M2", 142000, "Apple M2", 16, 512, true));
        laptops.add(new Laptop(8, "MSI", "GF63 Thin", 88000, "Intel i7", 16, 512, true));
        laptops.add(new Laptop(9, "HP", "Victus", 82000, "Ryzen 5", 16, 512, true));
        laptops.add(new Laptop(10, "Dell", "XPS 13", 135000, "Intel i7", 16, 512, true));
        laptops.add(new Laptop(11, "Lenovo", "Legion 5", 98000, "Ryzen 7", 16, 1024, true));
        laptops.add(new Laptop(12, "Asus", "ROG Strix G15", 112000, "Ryzen 9", 32, 1024, true));
        laptops.add(new Laptop(13, "Samsung", "Galaxy Book 2", 72000, "Intel i5", 16, 512, false));
        laptops.add(new Laptop(14, "Realme", "Book Slim", 58000, "Intel i5", 16, 512, false));
        laptops.add(new Laptop(15, "Infinix", "X1 Neo", 43000, "Intel i3", 8, 256, false));
        return laptops;
    }

    @Bean("a19")
    public List<MobileApps> getMobileApps() {
        List<MobileApps> apps = new ArrayList<>();
        apps.add(new MobileApps(1, "WhatsApp", "Meta", "Messaging", 75.5, 5000000000L, 4.5, false));
        apps.add(new MobileApps(2, "Instagram", "Meta", "Social Media", 85.2, 4000000000L, 4.4, false));
        apps.add(new MobileApps(3, "Facebook", "Meta", "Social Media", 90.0, 3000000000L, 4.1, false));
        apps.add(new MobileApps(4, "YouTube", "Google", "Entertainment", 120.0, 10000000000L, 4.6, false));
        apps.add(new MobileApps(5, "Gmail", "Google", "Email", 35.0, 8000000000L, 4.5, false));
        apps.add(new MobileApps(6, "Google Maps", "Google", "Navigation", 110.0, 6000000000L, 4.7, false));
        apps.add(new MobileApps(7, "Spotify", "Spotify AB", "Music", 65.3, 1000000000L, 4.4, true));
        apps.add(new MobileApps(8, "Netflix", "Netflix Inc.", "OTT", 95.6, 1000000000L, 4.3, true));
        apps.add(new MobileApps(9, "Amazon", "Amazon Inc.", "Shopping", 140.0, 3000000000L, 4.5, false));
        apps.add(new MobileApps(10, "Flipkart", "Flipkart Pvt Ltd", "Shopping", 130.0, 2000000000L, 4.4, false));
        apps.add(new MobileApps(11, "Paytm", "One97 Communications", "Finance", 85.0, 2000000000L, 4.2, false));
        apps.add(new MobileApps(12, "PhonePe", "PhonePe Pvt Ltd", "Finance", 78.0, 2500000000L, 4.3, false));
        apps.add(new MobileApps(13, "Zoom", "Zoom Video", "Communication", 95.0, 1000000000L, 4.2, true));
        apps.add(new MobileApps(14, "Swiggy", "Bundl Technologies", "Food Delivery", 70.0, 500000000L, 4.4, false));
        apps.add(new MobileApps(15, "Zomato", "Zomato Ltd", "Food Delivery", 75.0, 500000000L, 4.3, false));
        return apps;
    }

    @Bean("a20")
    public List<Mouse> getMice() {
        List<Mouse> mice = new ArrayList<>();
        mice.add(new Mouse(1, "Logitech", "B100", 499, false, 800, false, "Black"));
        mice.add(new Mouse(2, "Dell", "MS116", 599, false, 1000, false, "Black"));
        mice.add(new Mouse(3, "HP", "X1000", 549, false, 1200, false, "Black"));
        mice.add(new Mouse(4, "Redragon", "M601", 1499, false, 3200, true, "Black"));
        mice.add(new Mouse(5, "Cosmic Byte", "Firestorm", 1299, false, 2400, true, "Black"));
        mice.add(new Mouse(6, "Zebronics", "Zeb-Transformer", 899, false, 1600, true, "Black"));
        mice.add(new Mouse(7, "Ant Esports", "GM320", 1199, false, 2400, true, "Black"));
        mice.add(new Mouse(8, "Portronics", "Toad 13", 999, true, 1600, false, "Grey"));
        mice.add(new Mouse(9, "Boat", "Airdopes Mouse", 1599, true, 1600, false, "White"));
        mice.add(new Mouse(10, "Lenovo", "300 USB", 649, false, 1000, false, "Black"));
        mice.add(new Mouse(11, "Asus", "TUF M3", 1799, false, 7000, true, "Black"));
        mice.add(new Mouse(12, "Microsoft", "Basic Optical", 799, false, 1200, false, "Black"));
        mice.add(new Mouse(13, "Razer", "DeathAdder Essential", 2499, false, 6400, true, "Green"));
        mice.add(new Mouse(14, "Cooler Master", "MM710", 3299, false, 16000, true, "White"));
        mice.add(new Mouse(15, "Apple", "Magic Mouse 2", 7999, true, 1300, false, "Silver"));
        return mice;
    }

    @Bean("a21")
    public List<Pant> getPants() {
        List<Pant> pants = new ArrayList<>();
        pants.add(new Pant(1, "Levi's", "Jeans", "32", "Blue", 2999, true, "Slim"));
        pants.add(new Pant(2, "Wrangler", "Jeans", "34", "Black", 2799, true, "Regular"));
        pants.add(new Pant(3, "Pepe Jeans", "Jeans", "30", "Dark Blue", 2599, true, "Slim"));
        pants.add(new Pant(4, "Allen Solly", "Formal", "32", "Grey", 3199, false, "Regular"));
        pants.add(new Pant(5, "Van Heusen", "Formal", "34", "Navy Blue", 3499, false, "Slim"));
        pants.add(new Pant(6, "Peter England", "Formal", "30", "Black", 2899, false, "Regular"));
        pants.add(new Pant(7, "Roadster", "Casual", "32", "Brown", 2199, true, "Slim"));
        pants.add(new Pant(8, "U.S. Polo", "Chinos", "34", "Beige", 3299, false, "Regular"));
        pants.add(new Pant(9, "H&M", "Casual", "30", "Olive", 1999, true, "Slim"));
        pants.add(new Pant(10, "ZARA", "Formal", "32", "Charcoal", 3999, false, "Slim"));
        pants.add(new Pant(11, "Spykar", "Jeans", "34", "Light Blue", 2499, true, "Regular"));
        pants.add(new Pant(12, "Flying Machine", "Jeans", "30", "Black", 2299, true, "Slim"));
        pants.add(new Pant(13, "Mufti", "Casual", "32", "Khaki", 2799, true, "Regular"));
        pants.add(new Pant(14, "Denim Club", "Jeans", "36", "Dark Grey", 2699, true, "Regular"));
        pants.add(new Pant(15, "Celio", "Chinos", "34", "Cream", 3199, false, "Slim"));
        return pants;
    }

    @Bean("a22")
    public List<Pen> getPens() {
        List<Pen> pens = new ArrayList<>();
        pens.add(new Pen(1, "Reynolds", "Ball", "Blue", "Plastic", 10, true, true));
        pens.add(new Pen(2, "Cello", "Gel", "Black", "Plastic", 15, true, true));
        pens.add(new Pen(3, "Parker", "Fountain", "Blue", "Metal", 450, true, true));
        pens.add(new Pen(4, "Pilot", "Ink", "Black", "Plastic", 50, true, true));
        pens.add(new Pen(5, "Classmate", "Ball", "Red", "Plastic", 10, true, true));
        pens.add(new Pen(6, "Hauser", "Gel", "Blue", "Plastic", 20, true, true));
        pens.add(new Pen(7, "Add Gel", "Gel", "Green", "Plastic", 25, true, true));
        pens.add(new Pen(8, "Luxor", "Ball", "Black", "Plastic", 12, true, true));
        pens.add(new Pen(9, "Uni-Ball", "Roller", "Blue", "Metal", 120, true, true));
        pens.add(new Pen(10, "Linc", "Ball", "Blue", "Plastic", 10, true, true));
        pens.add(new Pen(11, "Rorito", "Gel", "Purple", "Plastic", 15, true, true));
        pens.add(new Pen(12, "Flair", "Ball", "Black", "Plastic", 12, true, true));
        pens.add(new Pen(13, "Montex", "Ball", "Red", "Plastic", 10, true, true));
        pens.add(new Pen(14, "Camlin", "Sketch", "Multi", "Plastic", 30, true, true));
        pens.add(new Pen(15, "Waterman", "Fountain", "Blue", "Metal", 850, true, true));
        return pens;
    }

    @Bean("a23")
    public List<Phone> getPhones() {
        List<Phone> phones = new ArrayList<>();
        phones.add(new Phone(1, "Samsung", "Galaxy S21", 69999, 8, 128, 4000, true));
        phones.add(new Phone(2, "Apple", "iPhone 13", 74999, 6, 128, 3227, true));
        phones.add(new Phone(3, "OnePlus", "9R", 42999, 8, 128, 4500, true));
        phones.add(new Phone(4, "Realme", "GT Neo 3", 36999, 12, 256, 5000, true));
        phones.add(new Phone(5, "Xiaomi", "Redmi Note 12 Pro", 25999, 8, 128, 5000, true));
        phones.add(new Phone(6, "Vivo", "V25 Pro", 38999, 12, 256, 4830, true));
        phones.add(new Phone(7, "Oppo", "Reno 8", 29999, 8, 128, 4500, true));
        phones.add(new Phone(8, "Google", "Pixel 7", 59999, 8, 128, 4355, true));
        phones.add(new Phone(9, "Samsung", "Galaxy M34", 18999, 6, 128, 6000, true));
        phones.add(new Phone(10, "Motorola", "Edge 40", 29999, 8, 256, 4400, true));
        phones.add(new Phone(11, "Nothing", "Phone 1", 32999, 8, 128, 4500, true));
        phones.add(new Phone(12, "Infinix", "Zero 5G", 18999, 8, 128, 5000, true));
        phones.add(new Phone(13, "iQOO", "Neo 7", 31999, 12, 256, 5000, true));
        phones.add(new Phone(14, "Asus", "ROG Phone 6", 89999, 16, 512, 6000, true));
        phones.add(new Phone(15, "Lava", "Agni 2", 21999, 8, 256, 4700, true));
        return phones;
    }

    @Bean("a24")
    public List<Photo> getPhotos() {
        List<Photo> photos = new ArrayList<>();
        photos.add(new Photo(1, "Sunrise", "Rahul", "Mysuru", "4K", 3.2, "JPG", true));
        photos.add(new Photo(2, "Beach View", "Ananya", "Goa", "4K", 4.8, "PNG", true));
        photos.add(new Photo(3, "Mountain Trek", "Arjun", "Manali", "HD", 5.5, "JPG", true));
        photos.add(new Photo(4, "Wildlife", "Suresh", "Bandipur", "4K", 6.1, "JPG", true));
        photos.add(new Photo(5, "Temple", "Kiran", "Hampi", "HD", 3.9, "PNG", true));
        photos.add(new Photo(6, "Street Life", "Megha", "Bengaluru", "HD", 2.8, "JPG", true));
        photos.add(new Photo(7, "Rainy Day", "Rohit", "Chikmagalur", "4K", 4.2, "JPG", true));
        photos.add(new Photo(8, "River Side", "Asha", "Shivamogga", "HD", 3.5, "PNG", true));
        photos.add(new Photo(9, "Festival", "Naveen", "Udupi", "4K", 5.9, "JPG", true));
        photos.add(new Photo(10, "Night Sky", "Varun", "Ladakh", "4K", 6.5, "RAW", true));
        photos.add(new Photo(11, "Bird", "Sneha", "Bannerghatta", "HD", 2.1, "JPG", true));
        photos.add(new Photo(12, "Flower", "Neha", "Ooty", "HD", 1.9, "PNG", true));
        photos.add(new Photo(13, "City Lights", "Amit", "Mumbai", "4K", 4.6, "JPG", true));
        photos.add(new Photo(14, "Waterfall", "Pooja", "Jog Falls", "4K", 5.2, "PNG", true));
        photos.add(new Photo(15, "Heritage", "Ramesh", "Bidar", "HD", 3.7, "JPG", true));
        return photos;
    }

    @Bean("a25")
    public List<Places> getPlaces() {
        List<Places> places = new ArrayList<>();
        places.add(new Places(1, "Bengaluru", "Karnataka", "India", "IT Hub", 12000000, true, "Mild"));
        places.add(new Places(2, "Mysuru", "Karnataka", "India", "Palace", 350000, true, "Moderate"));
        places.add(new Places(3, "Mangaluru", "Karnataka", "India", "Beach", 620000, true, "Humid"));
        places.add(new Places(4, "Shivamogga", "Karnataka", "India", "Jog Falls", 450000, true, "Cool"));
        places.add(new Places(5, "Chikkamagaluru", "Karnataka", "India", "Coffee Estates", 180000, true, "Cool"));
        places.add(new Places(6, "Hubli", "Karnataka", "India", "Commercial City", 950000, false, "Hot"));
        places.add(new Places(7, "Belagavi", "Karnataka", "India", "Fort", 750000, true, "Warm"));
        places.add(new Places(8, "Hampi", "Karnataka", "India", "Heritage Site", 28000, true, "Hot"));
        places.add(new Places(9, "Badami", "Karnataka", "India", "Cave Temples", 35000, true, "Hot"));
        places.add(new Places(10, "Udupi", "Karnataka", "India", "Krishna Temple", 165000, true, "Humid"));
        places.add(new Places(11, "Kolar", "Karnataka", "India", "Gold Mines", 140000, false, "Warm"));
        places.add(new Places(12, "Tumakuru", "Karnataka", "India", "Educational Hub", 260000, false, "Warm"));
        places.add(new Places(13, "Bidar", "Karnataka", "India", "Bidar Fort", 210000, true, "Warm"));
        places.add(new Places(14, "Gokarna", "Karnataka", "India", "Temple & Beach", 32000, true, "Humid"));
        places.add(new Places(15, "Coorg", "Karnataka", "India", "Hill Station", 110000, true, "Cool"));
        return places;
    }

    @Bean("a26")
    public List<PowerBank> getPowerBanks() {
        List<PowerBank> powerBanks = new ArrayList<>();
        powerBanks.add(new PowerBank(1, "Mi", "Power Bank 3i", 1499, 10000, true, 2, true));
        powerBanks.add(new PowerBank(2, "Realme", "Dart Power Bank", 1999, 10000, true, 2, true));
        powerBanks.add(new PowerBank(3, "Samsung", "EB-P3300", 2599, 10000, true, 2, true));
        powerBanks.add(new PowerBank(4, "OnePlus", "Warp Power Bank", 2999, 10000, true, 2, true));
        powerBanks.add(new PowerBank(5, "Ambrane", "Stylo Pro", 1899, 20000, true, 2, true));
        powerBanks.add(new PowerBank(6, "Syska", "Power Slice", 1299, 10000, false, 2, true));
        powerBanks.add(new PowerBank(7, "Portronics", "Luxcell B", 1699, 20000, true, 2, true));
        powerBanks.add(new PowerBank(8, "Redmi", "PB200LZM", 2299, 20000, true, 2, true));
        powerBanks.add(new PowerBank(9, "Boat", "EnergyShroom", 1799, 10000, true, 2, true));
        powerBanks.add(new PowerBank(10, "Stuffcool", "Mega 20000", 2499, 20000, true, 3, true));
        powerBanks.add(new PowerBank(11, "URBN", "Ultra Compact", 999, 10000, false, 2, true));
        powerBanks.add(new PowerBank(12, "pTron", "Dynamo Pro", 1499, 20000, true, 2, true));
        powerBanks.add(new PowerBank(13, "Zebronics", "Zeb-MP20K", 1999, 20000, true, 2, true));
        powerBanks.add(new PowerBank(14, "Intex", "IT-PB13K", 1399, 13000, false, 2, true));
        powerBanks.add(new PowerBank(15, "Philips", "DLP6006", 3199, 20000, true, 3, true));
        return powerBanks;
    }

    @Bean("a27")
    public List<Printer> getPrinters() {
        List<Printer> printers = new ArrayList<>();
        printers.add(new Printer(1, "HP", "LaserJet P1108", 12500, "Laser", false, false, 18));
        printers.add(new Printer(2, "Canon", "PIXMA G2010", 14500, "Ink Tank", true, false, 8));
        printers.add(new Printer(3, "Epson", "L3210", 15500, "Ink Tank", true, false, 10));
        printers.add(new Printer(4, "Brother", "HL-L2321D", 13500, "Laser", false, false, 30));
        printers.add(new Printer(5, "HP", "DeskJet 2331", 6500, "Inkjet", true, false, 7));
        printers.add(new Printer(6, "Canon", "LBP6030B", 11500, "Laser", false, false, 18));
        printers.add(new Printer(7, "Epson", "EcoTank L805", 26500, "Ink Tank", true, false, 12));
        printers.add(new Printer(8, "Brother", "DCP-T420W", 17500, "Ink Tank", true, true, 16));
        printers.add(new Printer(9, "HP", "LaserJet Pro M126nw", 18999, "Laser", false, true, 21));
        printers.add(new Printer(10, "Canon", "PIXMA TS207", 4200, "Inkjet", true, false, 7));
        printers.add(new Printer(11, "Epson", "WorkForce WF-2830", 22000, "Inkjet", true, true, 14));
        printers.add(new Printer(12, "HP", "Smart Tank 529", 18900, "Ink Tank", true, true, 12));
        printers.add(new Printer(13, "Brother", "MFC-J3540DW", 28900, "Inkjet", true, true, 22));
        printers.add(new Printer(14, "Canon", "imageCLASS MF3010", 19800, "Laser", false, false, 19));
        printers.add(new Printer(15, "Ricoh", "SP 210SU", 21500, "Laser", false, false, 22));
        return printers;
    }
    @Bean("a28")
    public List<Refrigerator> getRefrigerators() {
        List<Refrigerator> refrigerators = new ArrayList<>();
        refrigerators.add(new Refrigerator(1,"LG","GL-I292RPZL",32000,260,3,true,true));
        refrigerators.add(new Refrigerator(2,"Samsung","RT28T3922S8",28500,253,3,true,true));
        refrigerators.add(new Refrigerator(3,"Whirlpool","IF INV CNV 278",29900,265,3,true,true));
        refrigerators.add(new Refrigerator(4,"Haier","HRF-2784BS",31000,258,3,true,true));
        refrigerators.add(new Refrigerator(5,"Godrej","Eon 288B",27000,260,3,true,true));
        refrigerators.add(new Refrigerator(6,"Panasonic","NR-TH292CVHN",35000,276,4,true,true));
        refrigerators.add(new Refrigerator(7,"Bosch","KGN33VW30I",42000,324,4,true,true));
        refrigerators.add(new Refrigerator(8,"Siemens","KG49NVW30I",55000,415,4,true,true));
        refrigerators.add(new Refrigerator(9,"Voltas","Beko RFF2553S",24500,250,3	,true,true));
        refrigerators.add(new Refrigerator(10,"Kelvinator","KW253",22000,245,3,false,true));
        refrigerators.add(new Refrigerator(11,"LG","GL-D201ABUX",18000,190,3,false,true));
        refrigerators.add(new Refrigerator(12,"Samsung","RR20A241YS8",19500,192,3,false,true));
        refrigerators.add(new Refrigerator(13,"Whirlpool","205 WDE CLS",20500,190,3,false,true));
        refrigerators.add(new Refrigerator(14,"Haier","HRD-1954PKG",21000,190,3,false,true));
        refrigerators.add(new Refrigerator(15,"Croma","CRLR250L",23000,240,3	,true,true));
        return refrigerators;
    }
    @Bean("a29")
    public List<Shirt> getShirts() {
        List<Shirt> shirts = new ArrayList<>();
        shirts.add(new Shirt(1,"Allen Solly","M","White","Cotton",1999,true,"Slim"));
        shirts.add(new Shirt(2,"Van Heusen","L","Blue","Cotton",2199,true,"Regular"));
        shirts.add(new Shirt(3,"Peter England","M","Black","Cotton",1899,false,"Regular"));
        shirts.add(new Shirt(4,"US Polo","L","Navy Blue","Denim",2499,true,"Slim"));
        shirts.add(new Shirt(5,"Roadster","S","Red","Cotton",1499,false,"Slim"));
        shirts.add(new Shirt(6,"ZARA","M","Grey","Linen",2999,true,"Slim"));
        shirts.add(new Shirt(7,"H&M","L","Green","Cotton",1799,false,"Regular"));
        shirts.add(new Shirt(8,"Levi's","M","Light Blue","Denim",2699,true,"Slim"));
        shirts.add(new Shirt(9,"Mufti","XL","Maroon","Cotton",2299,true,"Regular"));
        shirts.add(new Shirt(10,"FabIndia","L","Cream","Khadi",2599,true,"Regular"));
        shirts.add(new Shirt(11,"Spykar","M","Brown","Cotton",1899,false,"Slim"));
        shirts.add(new Shirt(12,"Wrangler","XL","Dark Blue","Denim",2799,true,"Regular"));
        shirts.add(new Shirt(13,"Celio","L","Olive","Cotton",2099	,false,"Slim"));
        shirts.add(new Shirt(14,"Flying Machine","M","Yellow","Cotton",1699,false,"Regular"));
        shirts.add(new Shirt(15,"Raymond","XL","Purple","Cotton",3199,true,"Regular"));
        return shirts;
    }
    @Bean("a30")
    public List<SoftwareCompanies> getSoftwareCompanies() {
        List<SoftwareCompanies> companies = new ArrayList<>();
        companies.add(new SoftwareCompanies(1,"TCS","J.R.D Tata",1968,"Mumbai",600000,"IT Services",true));
        companies.add(new SoftwareCompanies(2,"Infosys","Narayana Murthy",1981,"Bengaluru",350000,"IT Services",true));
        companies.add(new SoftwareCompanies(3,"Wipro","M.H. Hasham Premji",1945,"Bengaluru",250000,"IT Services",true));
        companies.add(new SoftwareCompanies(4,"HCL","Shiv Nadar",1976,"Noida",225000,"IT Services",true));
        companies.add(new SoftwareCompanies(5,"Tech Mahindra","Anand Mahindra",1986,"Pune",190000,"IT Services",true));
        companies.add(new SoftwareCompanies(6,"Accenture","Arthur Andersen",1989,"Dublin",700000,"Consulting",true));
        companies.add(new SoftwareCompanies(7,"IBM","Charles Ranlett Flint",1911,"New York",300000,"Technology",true));
        companies.add(new SoftwareCompanies(8,"Microsoft","Bill Gates",1975,"Redmond",220000,"Product",true));
        companies.add(new SoftwareCompanies(9,"Google","Larry Page",1998,"Mountain View",190000,"Product",true));
        companies.add(new SoftwareCompanies(10,"Amazon","Jeff Bezos",1994,"Seattle",1500000,"E-Commerce & Cloud",true));
        companies.add(new SoftwareCompanies(11,"Meta","Mark Zuckerberg",2004,"Menlo Park",86000,"Social Media",true));
        companies.add(new SoftwareCompanies(12,"Oracle","Larry Ellison",1977,"Austin",143000,"Database & Cloud",true));
        companies.add(new SoftwareCompanies(13,"SAP","Dietmar Hopp",1972,"Walldorf",107000,"Enterprise Software",true));
        companies.add(new SoftwareCompanies(14,"Zoho","Sridhar Vembu",1996,"Chennai",12000,"Product",false));
        companies.add(new SoftwareCompanies(15,"Flipkart","Sachin Bansal",2007,"Bengaluru",30000,"E-Commerce",false));
        return companies;
    }
    @Bean("a31")
    public List<Speaker> getSpeakers() {
        List<Speaker> speakers = new ArrayList<>();
        speakers.add(new Speaker(1,"JBL","Flip 5",8999,20,true,true,12));
        speakers.add(new Speaker(2,"Boat","Stone 1200",3999,14,true,true,9));
        speakers.add(new Speaker(3,"Sony","SRS-XB13",4499,5,true,true,16));
        speakers.add(new Speaker(4,"Marshall","Emberton",15999,20,true,true,20));
        speakers.add(new Speaker(5,"Bose","SoundLink Flex",14999,20,true,true,12));
        speakers.add(new Speaker(6,"Anker","Soundcore 2",4999,12,true,true,24));
        speakers.add(new Speaker(7,"Zebronics","Zeb-Rocker",2999,10,true,false,6));
        speakers.add(new Speaker(8,"Portronics","SoundDrum",3499,10,true,true,8));
        speakers.add(new Speaker(9,"Mi","Portable Bluetooth Speaker",2499,5,true,false,7));
        speakers.add(new Speaker(10,"Philips","BT64",3799,10,true,true,10));
        speakers.add(new Speaker(11,"Infinity","Glide 510",6999,18,true,true,20));
        speakers.add(new Speaker(12,"Blaupunkt","Atomik OMG",12999,40,true,true,7));
        speakers.add(new Speaker(13,"Tribit","StormBox",5999,16,true,true,20));
        speakers.add(new Speaker(14,"Ultimate Ears","Boom 3",17999,30,true,true,15));
        speakers.add(new Speaker(15,"Harman Kardon","Onyx Studio 7",24999,50,true,false,8));
        return speakers;
    }

    @Bean("a33")
    public List<TV> getTVs() {
        List<TV> tvs = new ArrayList<>();
        tvs.add(new TV(1,"Samsung","Crystal 4K",42000,43,"LED",true,60));
        tvs.add(new TV(2,"LG","UQ7500",38000,43,"LED",true,60));
        tvs.add(new TV(3,"Sony","Bravia X75K",62000,50,"LED",true,60));
        tvs.add(new TV(4,"Mi","5A",32000,43,"LED",true,60));
        tvs.add(new TV(5,"OnePlus","Y1S Pro",55000,55,"QLED",true,60));
        tvs.add(new TV(6,"TCL","P635",29000,43,"LED",true,60));
        tvs.add(new TV(7,"Realme","Smart TV SLED",35000,50,"SLED",true,60));
        tvs.add(new TV(8,"Panasonic","TH-43LX650DX",37000,43,"LED",true,60));
        tvs.add(new TV(9,"Vu","Premium 4K",36000,50,"LED",true,60));
        tvs.add(new TV(10,"Hisense","A6H",34000,43,"LED",true,60));
        tvs.add(new TV(11,"Samsung","Frame Series",125000,55,"QLED",true,120));
        tvs.add(new TV(12,"LG","OLED C2",155000,55,"OLED",true,120));
        tvs.add(new TV(13,"Sony","Bravia XR A80L",165000,55,"OLED",true,120));
        tvs.add(new TV(14,"Acer","Advanced I Series",31000,43,"LED",true,60));
        tvs.add(new TV(15,"iFFALCON","iFF55U62",48000,55,"LED",true,60));
        return tvs;
    }
    @Bean("a34")
    public List<WashingMachine> getWashingMachines() {
        List<WashingMachine> machines = new ArrayList<>();
        machines.add(new WashingMachine(1,"LG","T70SNSF1Z",18500,7,"Top Load",5,true));
        machines.add(new WashingMachine(2,"Samsung","WA70A4002GS",17900,7,"Top Load",5,true));
        machines.add(new WashingMachine(3,"Whirlpool","360 Bloomwash",16800,6,"Top Load",5	,false));
        machines.add(new WashingMachine(4,"Bosch","WAK24268IN",26500,7,"Front Load",5	,true));
        machines.add(new WashingMachine(5,"IFB","Senorita Aqua",28500,6,"Front Load",5,	true));
        machines.add(new WashingMachine(6,"Panasonic","NA-F70B3HRB",15800,7,"Top Load",4,	false));
        machines.add(new WashingMachine(7,"Godrej","WT Eon 600",14200,6,"Top Load",4	,false));
        machines.add(new WashingMachine(8,"Haier","HWM70-AE",15500,7,"Top Load",4	,false));
        machines.add(new WashingMachine(9,"Onida","T70CGN",13500,7,"Top Load",3	,false));
        machines.add(new WashingMachine(10,"Voltas Beko","WTT70DB",14800,7,"Top Load",4	,false));
        machines.add(new WashingMachine(11,"Realme","RMFA60A5S",13900,6,"Top Load",4,	false));
        machines.add(new WashingMachine(12,"Croma","CRAWM60",12000,6,"Top Load",3	,false));
        machines.add(new WashingMachine(13,"Samsung","WW70T502DAX",32500,7,"Front Load",5	,true));
        machines.add(new WashingMachine(14,"LG","FHM1207SDW",34500,7,"Front Load",5,	true));
        machines.add(new WashingMachine(15,"Bosch","WAJ2426SIN",35500,7,"Front Load",5,	true));
        return machines;
    }
    @Bean("a35")
    public List<Watch> getWatches() {
        List<Watch> watches = new ArrayList<>();
        watches.add(new Watch(1,"Apple","Series 8",45999,"Digital",true,true,18));
        watches.add(new Watch(2,"Samsung","Galaxy Watch 4",28999,"Digital",true,true,20));
        watches.add(new Watch(3,"Noise","ColorFit Pro 4",3999,"Digital",true,true,10));
        watches.add(new Watch(4,"Boat","Storm Call",2499,"Digital",true,true,7));
        watches.add(new Watch(5,"Fastrack","Reflex Vox",4999,"Digital",true,true,12));
        watches.add(new Watch(6,"Titan","Neo Analog",6999,"Analog",false,false,0));
        watches.add(new Watch(7,"Rolex","Submariner",850000,"Analog",false,true,0));
        watches.add(new Watch(8,"Casio","G-Shock",8999,"Digital",true,true,24));
        watches.add(new Watch(9,"Fossil","Gen 6",27999,"Digital",true,true,20));
        watches.add(new Watch(10,"Michael Kors","Bradshaw",22999,"Analog",false,false,0));
        watches.add(new Watch(11,"Sonata","Everyday",1999,"Analog",false,false,0));
        watches.add(new Watch(12,"Fire-Boltt","Visionary",3499,"Digital",true,true,8));
        watches.add(new Watch(13,"Timex","Men Analog",4999,"Analog",false,false,0));
        watches.add(new Watch(14,"Garmin","Forerunner 255",36999,"Digital",true,true,14));
        watches.add(new Watch(15,"Realme","Watch 3 Pro",7999,"Digital",true,true,10));
        return watches;
    }





}
