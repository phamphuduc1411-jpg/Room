package Room;

import BaiTap5.Book;
import BaiTap5.ReferenceBook;
import BaiTap5.TextBook;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class RoomList {
        ArrayList<Room> roomList = new ArrayList<>();


        public void addRoom(Room room){ // thêm sách
            roomList.add(room);
        }

        public void updataRoomById(){
            Scanner sc = new Scanner(System.in);
            System.out.println("Nhap id:");
            String newID = sc.nextLine();
            for (Room room : roomList){
                String id = room.getId();
                if (id.equals(newID)){
                    room.update();
                }
            }
        }

        public void deleteById (){
            Scanner sc = new Scanner(System.in);
            System.out.println("Nhap id: ");
            String newID = sc.nextLine();
            for (Room room : roomList){
                String id = room.getId();
                if (id.equals(newID)){
                    roomList.remove(room);
                    break;
                }
            }
        }

        public void findById (){
            Scanner sc = new Scanner(System.in);
            System.out.println("Nhap id: ");
            String newID = sc.nextLine();
            for (Room room : roomList){
                String id = room.getId();
                if (id.equals(newID)){
                    room.displayDetails();
                    break;
                }
            }
        }

        public void findMostExpensiveRoom(){
            Collections.sort(roomList, new Comparator<Room>() {
                @Override
                public int compare(Room o1, Room o2) {
                    return (int) (o2.calculateCost() - o1.calculateCost());
                }
            });

            System.out.println(roomList.get(0));
        }

        public void countRoom(){
            int countMeetingRoom = 0;
            int countBedRoom = 0;

            for (Room room : roomList) {
                if (room instanceof MeetingRoom) {
                    countMeetingRoom++;
                } else if (room instanceof BedRoom) {
                    countBedRoom++;
                }
            }
            System.out.println("Total MeetingRoom: " + countMeetingRoom);
            System.out.println("Total BedRoom: " + countBedRoom);
        }

        public void displayAllRoom(){
            for (Room room : roomList){
                room.displayDetails();
                System.out.println("------------------");
            }
        }


    }

