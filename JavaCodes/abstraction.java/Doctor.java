abstract class Doctor{
    abstract void treatPatient();
    void hospitalInfo(){
        System.out.println("Max hospital");
        
    }
    String name;
    Doctor(String name){
        this.name = name;
    }
    class Dentist extends Doctor{
        Dentist(String name){
            super(name);
        }
        void treatPatient(){
            System.out.println(name + "is treating dental cases");
        }

    }
    class cardiologist extends Doctor{
        cardiologist(String name){
            super(name);
        }
        void treatPatient(){
            System.out.println(name + "is treating heart cases");
        }

    }
    public class main{
        public static void main(String[] args) 
        {

            Doctor d = new Dentist ("dr. jhatka");
            Doctor c = new cardiologist("Dr. doom");
            d.hospitalInfo();
            d.treatPatient();
            c.hospitalInfo();
            c.treatPatient();
        }
    }
    
}
