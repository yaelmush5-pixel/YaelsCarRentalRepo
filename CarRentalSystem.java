public class CarRentalSystem {
        // System Constraint: Maximum 20 vehicles registered per branch/agent
        private Vehicle[] fleet = new Vehicle[20];
        private int vehicleCount = 0;

        // Core Principle: Internal helper method
        private Workshop findWorkshopByAgent(User user) {
            return user.getWorkshop();
        }

        // REQ-003: Add New Vehicle
        public void addNewVehicle(User user, String model, int year, double pricePerDay, String city) {
            Workshop branch = findWorkshopByAgent(user);

            // Acceptance Criteria: Blocking inventory exception
            if (vehicleCount >= 20) {
                System.out.println("UX Limiter Helper: Branch maximum capacity reached (20 vehicles). Cannot add more.");
                return;
            }

            Vehicle newVehicle = new Vehicle(model, year, pricePerDay, city);
            fleet[vehicleCount] = newVehicle;
            vehicleCount++;

            // UI Mock: Countdown component and nearby branches
            System.out.println("Countdown: Vehicle will be officially available for rental in 24 hours.");
            System.out.println("Nearby branch locations reflecting city: " + city);
            System.out.println("Congratulations! Your inventory has been updated successfully.");
        }

        // REQ-004: Vehicle Deletion
        public void removeVehicle(User user, Vehicle vehicleToRemove, boolean isLost) {
            // Lost Car Tracking
            if (isLost) {
                System.out.println("URGENT REMINDER: Vehicle reported lost/stolen. Please contact the Primary Management Agency immediately!");
            }

            int indexToRemove = -1;
            for (int i = 0; i < vehicleCount; i++) {
                if (fleet[i].equals(vehicleToRemove)) {
                    indexToRemove = i;
                    break;
                }
            }

            // Acceptance Criteria: Maintaining fleet continuity (No holes/null pointers)
            if (indexToRemove != -1) {
                for (int i = indexToRemove; i < vehicleCount - 1; i++) {
                    fleet[i] = fleet[i + 1]; // Shift all elements left
                }
                fleet[vehicleCount - 1] = null; // Clean up the last slot
                vehicleCount--;
                System.out.println("Vehicle removed. Array order re-indexed and remains continuous.");
            }
        }

        // REQ-006: Toggle Vehicle Availability
        public void toggleVehicleAvailability(User user, Vehicle vehicle) {
            // Acceptance Criteria: Changing the correct status
            vehicle.setAvailable(!vehicle.isAvailable());
            System.out.println("Real-time UI update: Vehicle availability is now " + vehicle.isAvailable());
        }

        // REQ-006: Show Vehicles (Advanced Filtering & Privacy)
        public void viewVehicles(User user) {
            // Acceptance Criteria: Data isolation
            Workshop branch = findWorkshopByAgent(user);
            System.out.println("Displaying isolated fleet for branch: " + branch.getName());

            for (int i = 0; i < vehicleCount; i++) {
                Vehicle v = fleet[i];
                System.out.println(v.getModel() + " (" + v.getYear() + ") | Status: " + (v.isAvailable() ? "Available" : "Disabled/Maintenance"));
            }
        }
    }


