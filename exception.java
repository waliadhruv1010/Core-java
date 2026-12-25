class exception{
    public static void main(String[] args) {
        try {
            int sum = 10/0;
            System.out.println(sum);
        } catch (Exception e) {
            System.out.println(e);
        }finally{
            System.out.println("Finally exception handelling worked");
        }
    }
}