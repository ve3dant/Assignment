public class Stars {


    // ``````````````````Hollow Square ``````````````````````````````````
}
//    public static void main() {
//        for (int i = 0; i < 10; i++) {
//            for (int j = 0; j < 10; j++) {
//                if (i == 0 || i == 9 || j == 0 || j == 9) {
//                    System.out.print("* ");
//                } else {
//                    System.out.print("  ");
//                }
//            }
//            System.out.println("");
//        }
//    }
//}



// ~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~SOLID SQUARE~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//static void main() {
//            for (int i = 0; i < 4; i++) {
//            for (int j = 0; j < 4; j++) {
//                System.out.print("* ");
//            }
//            System.out.print("\n");
//        }
//
//}
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~RIGHT ANGLED TRIANGLE~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//static void main() {
//    for (int i = 0; i < 4; i++) {
//        for (int j = 0; j < 4; j++) {
//            if (i>=j)
//            System.out.print("*");
//        }
//        System.out.println("");
//
//        }
//    }
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~INVERTED TRIANGLE~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
//static void main() {
//    for (int i = 0; i < 4; i++) {
//        for (int j = 0; j < 4; j++) {
//            if(i<=j)
//                System.out.print("*");
//        }
//        System.out.println();
//    }
//}
//~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~PYRAMID~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~
static void main(){
    for (int i = 0; i < 5; i++) {
        for (int j = 0; j < 5; j++) {
            if(i>=j ||i<=j ){
            System.out.print("*");
        }
        }
        System.out.println();
        
    }
}