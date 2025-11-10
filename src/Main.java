//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    int[] number = new int[10];
    int min = 100;
    int max = 0;

    for (int i = 0; i < 10; i++) {
        int rand = (int)(Math.random() * 101);
        number[i] = rand;
    }

    for (int i= 0; i < 10; i++) {



        if (min > number[i]){
            min = number[i];
        }

        if(max < number[i]){
            max = number[i];
        }

        System.out.print(number[i] + " ");
    }

    System.out.println("\n");
    System.out.println("The smallest number is " + min);
    System.out.println("THe largest number is " + max);
}
