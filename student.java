class student{
    String name;
    int age;

    student(String n, int a) {
        name = n;
        age = a;
    }

    void study(){
        System.out.println(name + " Finally start studying");
    }

    public static void main(String args[]){
        student s1 = new student("Lucky",23);
        s1.study();
    }
}