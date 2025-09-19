package Room;

import java.util.Scanner;

public class Processor {
    public static void main(String[] args) {
        RoomList roomList = new RoomList();
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.println("1.Add Room");
            System.out.println("2.Update room by Id");
            System.out.println("3.Delete room by Id");
            System.out.println("4.Find room by Id");
            System.out.println("5.Display all Room");
            System.out.println("6.Find the most expensive Room");
            System.out.println("7.▪ Count the number of MeetingRoom and BedRoom");
            System.out.println("Nhap khac cac lua chon -> Stop");
            System.out.println("Enter choice: ");
            n = sc.nextInt();
            if (n == 1) {
                System.out.println("Nhap loai Book: (1.MeetingRoom, 2.BedRoom)");
                int chon = sc.nextInt();
                if (chon == 1) {
                    MeetingRoom meetingRoom = new MeetingRoom("", "", 0.0, 0);
                    meetingRoom.addRoom();
                    roomList.addRoom(meetingRoom);
                } else if (chon == 2) {
                    BedRoom bedRoom = new BedRoom("", "", 0.0, 0);
                    bedRoom.addRoom();
                    roomList.addRoom(bedRoom);
                }
            } else if (n == 2) {
                roomList.updataRoomById();
            } else if (n == 3) {
                roomList.deleteById();
            } else if (n == 4) {
                roomList.findById();
            } else if (n == 5) {
                roomList.displayAllRoom();
            } else if (n == 6) {
                roomList.findMostExpensiveRoom();
            } else if (n == 7) {
                roomList.countRoom();
            } else {
                System.out.println("Stop!!!");
                break;
            }
        } while (n != 0);
    }
}
