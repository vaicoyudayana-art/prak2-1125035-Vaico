abstract class Hewan {
        protected String name;
        protected int age;
        protected String food;

        public Hewan (String name, int age, String food){
            this.name = name;
            this.age = age;
            this.food = food;
        }

        String getName(){
            return name;
        }

        int getAge (){
            return age;
        }

        String getFood (){
            return food;
        }

        void setName (String newName){
            this.name = newName;
        }

        void setAge (int newAge){
            this.age = newAge;
        }

        void setFood (String newFood){
            this.food = newFood;
        }

        abstract String printSound ();

        public String printData (){
            return " Jenis Hewan = " + getClass().getName() + "\n"
                 + " name = " +  getName()+ "\n" 
                 + " age = " +  getAge() + "\n"
                 + " food = " +  getFood (); 
           
        }
    }



    
    abstract class HewanDarat extends Hewan {
        int numberOfLegs;

        protected HewanDarat (String name, int age, String food, int numberOfLegs){
            super (name, age, food);
            this.numberOfLegs = numberOfLegs;
        }

        public void Move (){
            System.out.println("Berjalan kaki");
        }
        
        @Override
        public String printData (){
            return super.printData () + "jumlah kaki" + numberOfLegs;
        }
    }
    class Anjing extends HewanDarat {

            public Anjing (String name, int age, String food, int numberOfLegs){
                super (name, age, food, numberOfLegs);
            }
        @Override
         String printSound(){
            return "GUK GUK";
        }
    }

    class Kucing extends HewanDarat {

            public Kucing (String name, int age, String food, int numberOfLegs){
                super (name, age, food, numberOfLegs);
            }
        @Override
         String printSound(){
            return "Meow Meow";
        }
    }

    class Tikus extends HewanDarat {

            public Tikus (String name, int age, String food, int numberOfLegs){
                super (name, age, food, numberOfLegs);
            }
        @Override
         String printSound(){
            return "Cit Cit";
        }
    }




    abstract class HewanLaut extends Hewan {
        double kedalamanHabitat;

        public HewanLaut (String name, int age, String food, double kedalamanHabitat) {
            super(name,age,food);
            this.kedalamanHabitat = kedalamanHabitat;
        }

        @Override
        public String printData() {
            return super.printData() + ", Kedalaman = " + kedalamanHabitat + "m";
    }

    }

    class Ikan extends HewanLaut {

            public Ikan (String name, int age, String food, double kedalamanHabitat){
                super (name, age, food, kedalamanHabitat);
            }
        @Override
         String printSound(){
            return "Blub Blub";
        }
    }

    class Hiu extends HewanLaut {

            public Hiu (String name, int age, String food, double kedalamanHabitat){
                super (name, age, food, kedalamanHabitat);
            }
        @Override
         String printSound(){
            return "Splash";
        }
    }

    class Paus extends HewanLaut {

            public Paus (String name, int age, String food, double kedalamanHabitat){
                super (name, age, food, kedalamanHabitat);
            }
        @Override
         String printSound(){
            return "Whistle";
        }
    }




    abstract class HewanUdara extends Hewan {
        double wingSpan;

        public HewanUdara (String name, int age, String food, double wingSpan) {
            super(name,age,food);
            this.wingSpan = wingSpan;
    }

    @Override
    public String printData() {
        return super.printData() + " Lebar Sayap = " + wingSpan + "m";
    }

}

    class Burung extends HewanUdara {

            public Burung (String name, int age, String food, double wingSpan) {
            super(name, age, food, wingSpan);
    }
        @Override
         String printSound(){
            return "Cuit Cuit";
        }
    }

    class Elang extends HewanUdara {

            public Elang (String name, int age, String food, double wingSpan) {
            super(name, age, food, wingSpan);
    }
        @Override
         String printSound(){
            return "Kree";
        }
    }

    class Bebek extends HewanUdara {

            public Bebek (String name, int age, String food, double wingSpan) {
            super(name,age,food, wingSpan);
    }
        @Override
         String printSound(){
            return "Kwek Kwek";
        }
    }



public class Main {
    public static void main(String[] args){
        Hewan[] daftarHewan = new Hewan[] {
            new Anjing("Doggy", 3, "Tulang", 4),
            new Kucing("Milo", 2, "Ikan", 4),
            new Tikus("Jerry", 1, "Keju", 4),
            new Ikan("Nemo", 1, "Plankton", 15.0),
            new Hiu("Megalo", 10, "Daging", 500.0),
            new Paus("Bluey", 20, "Krill", 1000.0),
            new Burung("Pipit", 1, "Biji-bijian", 0.2),
            new Elang("Garuda", 5, "Daging", 2.1),
            new Bebek("Donald", 2, "Dedak", 0.8)
        };
        
        for (Hewan h : daftarHewan) {
            System.out.println(h.printData());
            System.out.println(" Suara : " + h.printSound());
            System.out.println("----------------------------------------");
        }
    }

}
