class student {
    String name;
    int age;
    static String college;

    student(String n, int a, String c){
        name = n;
        age = a;
        college = c;

    }
    void display(){
        System.out.println("Name: " + name + " Age: " + age + "College: " + college);

    }
    public static void main(String[] args) {
        student s1 = new student("jai" , 20 , "GLA university" );
        student s2 = new student("palak", 18, "GLA university");
        s1.display();
        s2.display();

    }

    
}
