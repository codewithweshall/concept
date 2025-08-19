package strings;

public  class CustomThread extends Thread {
     String input;
    public CustomThread(String input) {
        this.input = input;
    }

    @Override
    public  void  run() {

        System.out.println(Thread.currentThread().getName());
            for (int i = 0; i < input.length(); i++) {
                StringBuilder strBuilder = new StringBuilder();
                for (int j = i; j < input.length(); j++) {
                    strBuilder.append(input.charAt(j));
                    System.out.print(strBuilder+"\t");
                }
            }
        System.out.println();

    }
    
}
