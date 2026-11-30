package cse.bubt.edu.vehicle_parts;

    import java.util.*;

    public class VehicleParts {

        private static final Map<String, Integer> SERVICE_CHARGES = new LinkedHashMap<>();
        private static final Map<String, Map<String, int[]>> VEHICLE_PARTS_DATA = new LinkedHashMap<>();

        static {
            // Bicycle
            SERVICE_CHARGES.put("Bicycle", 300);
            Map<String, int[]> bicycle = new LinkedHashMap<>();
            bicycle.put("Handlebar ", new int[]{450, 1200});
            bicycle.put("Grips ", new int[]{150, 450});
            bicycle.put("Brake Cable ", new int[]{120, 350});
            bicycle.put("Chain ", new int[]{350, 950});
            bicycle.put("Sprocket ", new int[]{500, 1500});
            bicycle.put("Rims ", new int[]{800, 2500});
            bicycle.put("Tyres ", new int[]{650, 1800});
            bicycle.put("Saddle Seat ", new int[]{400, 1300});
            VEHICLE_PARTS_DATA.put("Bicycle", bicycle);

            // Standard Motorcycle
            SERVICE_CHARGES.put("Standard Motorcycle", 800);
            Map<String, int[]> stdBike = new LinkedHashMap<>();
            stdBike.put("Side Mirrors ", new int[]{400, 1100});
            stdBike.put("Front Visor ", new int[]{600, 1500});
            stdBike.put("Fuel Tank Paint ", new int[]{2500, 5500});
            stdBike.put("Handlebar ", new int[]{750, 1800});
            stdBike.put("Clutch Cable ", new int[]{250, 650});
            stdBike.put("Brake Disc ", new int[]{1400, 3200});
            stdBike.put("Brake Pads ", new int[]{450, 1200});
            stdBike.put("Headlight Assembly ", new int[]{1800, 4200});
            stdBike.put("Indicators ", new int[]{350, 900});
            stdBike.put("12V Battery ", new int[]{1600, 3200});
            stdBike.put("Bike Seat & Cover ", new int[]{900, 2200});
            stdBike.put("Engine Repair & Service ", new int[]{3000, 7000});
            VEHICLE_PARTS_DATA.put("Standard Motorcycle", stdBike);

            // Sports Bike
            SERVICE_CHARGES.put("Sports Bike", 1500);
            Map<String, int[]> sportsBike = new LinkedHashMap<>();
            sportsBike.put("Racing Visor ", new int[]{1800, 4500});
            sportsBike.put("Fairing Body Paint ", new int[]{6500, 15000});
            sportsBike.put("Clip-on Handlebar ", new int[]{2200, 5500});
            sportsBike.put("ABS Controller ", new int[]{8500, 18000});
            sportsBike.put("Brake Caliper ", new int[]{3500, 8500});
            sportsBike.put("Mono Shock Absorber ", new int[]{5500, 14000});
            sportsBike.put("Sports Tyres ", new int[]{4800, 11500});
            sportsBike.put("Alloy Rims ", new int[]{7500, 18500});
            sportsBike.put("Exhaust Pipe ", new int[]{4500, 13500});
            sportsBike.put("Bike Seat & Cover ", new int[]{1500, 3800});
            sportsBike.put("Engine Repair & Service ", new int[]{6000, 15000});
            VEHICLE_PARTS_DATA.put("Sports Bike", sportsBike);

            // Sedan Car
            SERVICE_CHARGES.put("Sedan Car", 2500);
            Map<String, int[]> sedan = new LinkedHashMap<>();
            sedan.put("Front Windshield Glass ", new int[]{8500, 18000});
            sedan.put("Rear Glass ", new int[]{6500, 14000});
            sedan.put("Body Paint ", new int[]{18000, 40000});
            sedan.put("Steering Wheel ", new int[]{4500, 11000});
            sedan.put("Brake Pads ", new int[]{2500, 6000});
            sedan.put("Brake Rotors ", new int[]{4800, 11500});
            sedan.put("Suspension Struts ", new int[]{7500, 17500});
            sedan.put("Headlight Pair ", new int[]{6500, 16000});
            sedan.put("Horn Unit ", new int[]{800, 2200});
            sedan.put("Car Battery )", new int[]{6500, 12500});
            sedan.put("Car Seat & Cover ", new int[]{7000, 18000});
            sedan.put("Engine Repair & Service ", new int[]{12000, 28000});
            VEHICLE_PARTS_DATA.put("Sedan Car", sedan);

            // Sports Car / Race Car
            SERVICE_CHARGES.put("Sports Car / Race Car", 5000);
            Map<String, int[]> raceCar = new LinkedHashMap<>();
            raceCar.put("Racing Windshield ", new int[]{18000, 42000});
            raceCar.put("Carbon Fiber Paint ", new int[]{45000, 110000});
            raceCar.put("Racing Steering Wheel ", new int[]{15000, 38000});
            raceCar.put("Carbon Ceramic Brakes ", new int[]{35000, 85000});
            raceCar.put("Sports Suspension ", new int[]{28000, 68000});
            raceCar.put("High Decibel Horn ", new int[]{2500, 6500});
            raceCar.put("Spoilers ", new int[]{14000, 35000});
            raceCar.put("NOS Kit ", new int[]{32000, 75000});
            raceCar.put("Racing Tyres ", new int[]{24000, 58000});
            VEHICLE_PARTS_DATA.put("Sports Car / Race Car", raceCar);

            //  Microbus / Van
            SERVICE_CHARGES.put("Microbus / Van", 3000);
            Map<String, int[]> van = new LinkedHashMap<>();
            van.put("Front Windshield ", new int[]{11000, 22000});
            van.put("Sliding Door Glass ", new int[]{5500, 12000});
            van.put("Exterior Paint ", new int[]{24000, 50000});
            van.put("Power Steering Wheel ", new int[]{8500, 19000});
            van.put("AC Compressor ", new int[]{14000, 30000});
            van.put("Brake Shoes ", new int[]{3200, 7500});
            van.put("Suspension Springs ", new int[]{8000, 18000});
            van.put("Van Tyres ", new int[]{9500, 20000});
            VEHICLE_PARTS_DATA.put("Microbus / Van", van);

            //  Passenger Bus
            SERVICE_CHARGES.put("Passenger Bus", 5500);
            Map<String, int[]> bus = new LinkedHashMap<>();
            bus.put("Front Shield Glass ", new int[]{22000, 45000});
            bus.put("Passenger Windows ", new int[]{6500, 14000});
            bus.put("Coach Paint ", new int[]{45000, 95000});
            bus.put("Large Steering Wheel ", new int[]{12000, 26000});
            bus.put("Air Brake Valve ", new int[]{9500, 21000});
            bus.put("Air Horn Unit ", new int[]{3500, 8500});
            bus.put("Air Suspension Bellows ", new int[]{16000, 35000});
            bus.put("Heavy Bus Tyres ", new int[]{25000, 52000});
            VEHICLE_PARTS_DATA.put("Passenger Bus", bus);

            // Truck / Cargo Vehicle
            SERVICE_CHARGES.put("Truck / Cargo Vehicle", 6000);
            Map<String, int[]> truck = new LinkedHashMap<>();
            truck.put("Cabin Windshield ", new int[]{16000, 34000});
            truck.put("Cabin Paint ", new int[]{35000, 75000});
            truck.put("Truck Steering Wheel ", new int[]{11000, 24000});
            truck.put("Drum Brakes ", new int[]{12500, 27000});
            truck.put("Leaf Springs ", new int[]{18000, 38000});
            truck.put("Heavy Towing Hook ", new int[]{5500, 13000});
            truck.put("Truck Tyres ", new int[]{28000, 58000});
            VEHICLE_PARTS_DATA.put("Truck / Cargo Vehicle", truck);
        }

        // return car list
        public static List<String> getAllVehicles() {
            return new ArrayList<>(VEHICLE_PARTS_DATA.keySet());
        }

        // parts
        public static List<String> getVehicleParts(String vehicleName) {
            Map<String, int[]> parts = VEHICLE_PARTS_DATA.get(vehicleName);
            if (parts != null) {
                return new ArrayList<>(parts.keySet());
            }
            return new ArrayList<>();
        }

        // parts quality
        public static int getPartPrice(String vehicleName, String partName, String tier) {
            Map<String, int[]> parts = VEHICLE_PARTS_DATA.get(vehicleName);
            if (parts != null && parts.containsKey(partName)) {
                int[] prices = parts.get(partName);
                return "Premium".equalsIgnoreCase(tier) ? prices[1] : prices[0];
            }
            return 0;
        }

        // charge
        public static int getServiceCharge(String vehicleName) {
            return SERVICE_CHARGES.getOrDefault(vehicleName, 0);
        }
    }
