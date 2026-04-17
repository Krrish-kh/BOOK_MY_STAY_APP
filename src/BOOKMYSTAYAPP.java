import java.util.HashMap;
import java.util.Map;

class RoomInventory {
    private Map<String, Integer> roomAvailability;

    public RoomInventory() {
        roomAvailability = new HashMap<>();
        initializeInventory();
    }

    private void initializeInventory() {
        roomAvailability.put("Single", 5);
        roomAvailability.put("Double", 3);
        roomAvailability.put("Suite", 2);
    }

    public Map<String, Integer> getRoomAvailability() {
        return roomAvailability;
    }

    public void updateAvailability(String roomType, int count) {
        roomAvailability.put(roomType, count);
    }
}

public class BOOKMYSTAYAPP {
    public static void main(String[] args) {

        Room single = new SingleRoom();
        Room dbl = new DoubleRoom();
        Room suite = new SuiteRoom();

        RoomInventory inventory = new RoomInventory();

        System.out.println("Hotel Room Inventory Status\n");


        Room single = new SingleRoomImpl();
        Room dbl = new DoubleRoomImpl();
        Room suite = new SuiteRoomImpl();

        RoomInventory inventory = new RoomInventory();

        RoomSearchService searchService = new RoomSearchService();


        searchService.searchAvailableRooms(
                inventory,
                single,
                dbl,
                suite
        );
    }
}

