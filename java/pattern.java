// public class pattern {
//  public static void main(String[] args) {
// //     System.out.println("*");
// //     System.out.println("**");
// //     System.out.println("***");
// //     System.out.println("****");
//  System.out.println("*\n**\n***\n****");

//  }
    
// }

// ----------------------------------------------------------

//  public class pattern {
//      public static void main(String[] args) {
//        int a =5;
        
//  for ( int i= 1; i<=a; i++){
//     for ( int j=1; j<=i; j++ ){
//         System.out.print(j+" ");
//          }
//          System.out.println();
//         }
//     }
//  }


//  -----------------------------------------------
//  public class nestedloop {

//     public static void main(String[] args) {
//        int a =5;
        
//  for ( int i= 1; i<=a; i++){
//     for ( int j=1; j<=a-i+1; j++ ){
//         System.out.print(j+" ");
//          }
//          System.out.println();
//         }
//     }
// }
// ------------------------------------------------

// public class pattern {

//     public static void main(String[] args) {
//         int a = 5;
//         int number = 1;
//         for(int i =1; i<=a; i++){
//              for ( int j=1; j<=i; j++ ){
//          System.out.print(number +" " );
//          number++;
//           }
//            System.out.println( );
//         }
         
         
//      }
// }
// --------------------------------------------------------------------
//  (1,0 ) triangle

// public class pattern {

//     public static void main(String[] args) {
//         int a =5;
//         // outerloop
//          for(int i =1; i<=a; i++){
//             // innerloop
//             for (int j=1; j<=i; j++){
//                 int sum =i+j;
//                 if (sum % 2==0) {
//                     System.out.print("1 ");
//                 } else{
//                     System.out.print("0 ");
//                 }
//             }
//                 System.out.println( );
            
//          }

    
//     }
// }

// --------------------butterfly pattern------

// public class pattern {

//     public static void main(String[] args) {
        // int n= 5;

//         //upper half
//         for (int i=1; i<=n; i++) {
// //  1st part
// for( int j=1; j<=i;j++ ){
//     System.out.print("*");
// }
// // spaces
// int spaces =2*(n-i);
// for(int j=1; j<=spaces;j++){
//     System.out.print(" ");
// }
// // 2nd part
// for( int j=1; j<=i;j++){
//     System.out.print("*");
// }
// System.out.println();
//         }
//         // ----------------------
//         // lower half
               
//         for (int i=n; i>=1; i--) {
// //  1st part
// for( int j=1; j<=i;j++ ){
//     System.out.print("*");
// }
// // spaces
// int spaces =2*(n-i);
// for(int j=1; j<=spaces;j++){
//     System.out.print(" ");
// }
// // 2nd part
// for( int j=1; j<=i;j++){
//     System.out.print("*");
// }
// System.out.println();
//         }

//     }

// }

// ------------------------------------

// public class pattern {

//     public static void main(String[] args) {
//         int n = 5;

//         for( int i=1; i<=n; i++){
//             // spaces
//             for (int j=1; j<=n-i; j++){
//                 System.out.print( " ");
//             }
//             for(int j=1; j<=5; j++){
//                 System.out.print("*");
//             }
//             System.out.println();
//         }

//     }
// }

public class pattern {
    public static void main(String[] args) {
        int n=5;
        for(int i=1; i<=n; i++){
            // spaces
            for(int j=1; j<=n-i; j++){
                System.out.print(" ");
            }
            for (int j=1; j<=i; j++){
                System.out.print(i+" ");
            }
            System.out.println();
        }
    }
}