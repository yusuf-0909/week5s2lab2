public class Aviation {
    public static class Flight {
        private int flightID;
        private String destination;
        private BoardingPass pass;
        public Flight(int ID, String place, String seat, String gate) {
            this.flightID = ID;
            this.destination = place;
            this.pass = new BoardingPass(seat, gate);
        }
        public String toString() {
            return "Flight: " + flightID + " | Destination: " + destination + " | " + pass;
        }
    }

    public static class BoardingPass {
        private String seatNumber, gate;
        public BoardingPass(String seat, String gate) {
            this.seatNumber = seat;
            this.gate = gate;
        }
        public String toString() {
            return "Seat number: " + seatNumber + " | Gate: " + gate;
        }
    }
}
