package cz.cvut.fel.omo.smarthome.model;

import cz.cvut.fel.omo.smarthome.model.visitor.ReportVisitor;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static java.util.Optional.empty;

public class House {
    private String name;
    private String location;
    private List<Room> rooms = new ArrayList<>();

    public House(String name, String location) {
        this.name = name;
        this.location = location;
    }

    /**
     * Collect data for report using Visitor pattern
     **/
    public void collectData(ReportVisitor visitor) {
        for(Room room : rooms){
            for(HouseHoldMember member : room.getMembers()){
                member.accept(visitor);
            }
            for(Appliance appliance : room.getAppliances()){
                appliance.accept(visitor);
            }
        }
    }

    public Optional<Room> getGarden() {
        for (Room room : rooms) {
            if (room.getName().equals("Garden")) {
                return Optional.of(room);
            }
        }
        return Optional.empty();

    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }
}
