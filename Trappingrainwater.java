// // public class Trappingrainwater {
       
// //  public static int Trapwater(int height[]){

// //     int n = height.length;
    
// // // to calculate left max boundry
// //    int leftMax[] = new int[height.length];  
// //               leftMax[0] = height[0];
               
// //                  for( int i =1; i<height.length; i++){
// //                       leftMax[i] = Math.max(height[i] ,leftMax[i-1]);
// //                  }

// // // to calculate right max boundry
// //    int rightMax[] = new int[n];
// //        rightMax[n-1] = height[n-1];
        
// //                 for(int i= n-2; i>=0; i--){
                   
// //                     rightMax[i] = Math.max(height[i], rightMax[i+1]);
// //                 }
// //             //loop

// //         int trapWater = 0;
// //              for( int i =0; i<n; i++){
// //                      // waterlevel  = min(leftmax bound , rightmax bound);
// //                     int waterLevel = Math.min(leftMax[i], rightMax[i]);
// //                             // trapwater = waterlevel - height[i]
// //                     trapWater += waterLevel-height[i];
// //              }
// //              return trapWater;
// //  }

// //         public static void main(String[] args) { // this is our main function           
// //               int height[] ={ 4 , 2 , 0, 6, 3 , 2, 5};
// //               System.out.println(Trapwater(height)); // here we call the function 
// //         }
// // }



//

//  public class Trappingrainwater {
 
//    public static int TrapRainWater(int height[]){   // here we pass the array
   
//     int n = height.length; // we used mostly in right side 
   
//     // here we have to calculate the left side
//           int leftMax[] = new int [n];  // height array ki length tak         
//               leftMax[0] = height[0];
//                      for( int i = 1; i<n; i++){  // ye pura left calculate karega 
//                           leftMax[i] = Math.max(height[i], leftMax[i-1]);
//                      }

//     // Here we have to calculate the right side 
//          int rightMax[] = new int[n];
//               // we have to calculate from right side
//                 rightMax[n-1] = height[n-1];
//           for( int i = n-2; i>=0; i--){
//                       rightMax[i] = Math.max(height[i], rightMax[i+1]);
//           }         
 
//     int Trapwater = 0;
//   // here we have loop for running 
//       for(int i = 0; i<n; i++){
//              int waterLevel = Math.min(leftMax[i], rightMax[i]);
//              Trapwater += waterLevel - height[i];
//       }
//  return Trapwater; 
//    }

//           public static void main(String[] args) {   // here is our main array
             
//                int height[] = {4 , 2 , 0 , 6 , 3 ,2 ,5};  // here we defined our height array
                
//           }
//  }



public class Trappingrainwater {

  public static int TarpwaterProblem(int height[]){  // take as a input
     int n = height.length;

         // here we have to write it for left hand side
               int LeftMax[] = new int [n];    // we create the LeftMax array as a length 
                   LeftMax[0] = height[0];   //assign the top left value 

                           for( int i = 1; i<n; i++){   //loop tak gaya 
                                 LeftMax[i] = Math.max(height[i], LeftMax[i-1]); // compared karenge array[0] se 
                           }

        // here we have to write it for right hand side
            int RightMax[] = new int[n];
            
                RightMax[n-1] = height[n-1];  // rightmax ko initialized kiya 

                  for( int i = n-2; i>=0; i--){
                          RightMax[i] = Math.max(height[i], RightMax[i+1]);
                  }
// Here we are done with right and left hand side 

  int Trapwater =0;
     for( int i =0; i<n; i++){
           int Waterlevel = Math.min(LeftMax[i], RightMax[i]);

                Trapwater += Waterlevel - height[i];
     }
              
     return Trapwater;

  }

         public static void main(String[] args) {  // here we main function over here
    
               int height[] = {4 , 2 , 0 , 6 , 3 ,2 ,5};  // here we have the height array
         System.out.println(TarpwaterProblem(height));
         }
}