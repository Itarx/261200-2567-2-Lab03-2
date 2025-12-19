public class Patient {

    private int id;
    private String Name;
    private int birthYear;
    private double height, weight;
    private String bloodGroup , phoneNumber ;


    public Patient(int id, String Name, int birthYear, double height, double weight , String bloodGroup , String phoneNumber) {
        this.id = id;
        this.Name = Name;
//        this.birthYear = birthYear;

        if (birthYear <= 0) {
            System.out.println("Error ! ! 1");
            this.birthYear =  2005;
        } else {
            this.birthYear = birthYear;
        }

        if (height < 0) {
            System.out.println("Error ! ! 2");
            this.height = 160;
        } else {
            this.height = height;
        }



        if (weight < 0 || weight > 250) {
            System.out.println("Error ! ! 3");
            this.weight = 50;
        } else this.weight = weight ;

        if (bloodGroup != "A" && bloodGroup != "B" && bloodGroup != "AB" && bloodGroup != "O" ) {
            System.out.println("Error");
            this.bloodGroup = "O" ;
        } else
            this.bloodGroup = bloodGroup ;

        this.phoneNumber = phoneNumber ;
        }



        public int getId () {
                 return id;
        }
        public String getName () {
                 return Name;
        }
        public int getBirthYear () {
                return birthYear;
        }
        public double getHeight () {
                return height;
        }
        public double getWeight () {
                return weight;
        }
        public String getBloodGroup() {
                return this.bloodGroup ;
        }
        public String getPhoneNumber () {
                return this.phoneNumber ;
        }
        public int getAge(int currentYear) {
            if (birthYear <= 0 || currentYear < birthYear) {
                return 0;
            }
            return currentYear - birthYear;
        }
        public double getBMI() {
            this.height = height/100 ;
            return this.weight/(this.height*this.height) ;
        }

    public void displayDetails(int currentYear) {
        System.out.println("Patient Name: " + Name);
        System.out.println("Patient Age: " + getAge(currentYear));
        System.out.println("Patient Height (cm): " + height);
        System.out.println("Patient Weight (kg): " + weight);
        System.out.println("BMI = "+getBMI());
        System.out.println("BloodGroup = "+ getBloodGroup());
        System.out.println("PhoneNumber = "+ getPhoneNumber());
    }

}



