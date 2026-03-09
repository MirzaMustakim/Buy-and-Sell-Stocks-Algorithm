public class Trappingrainwater {
       
 public static int Trapwater(int height[]){

    int n = height.length;
    
// to calculate left max boundry
   int leftMax[] = new int[height.length];  
              leftMax[0] = height[0];
               
                 for( int i =1; i<height.length; i++){
                      leftMax[i] = Math.max(height[i] ,leftMax[i-1]);
                 }

// to calculate right max boundry
   int rightMax[] = new int[n];
       rightMax[n-1] = height[n-1];
        
                for(int i= n-2; i>=0; i--){
                   
                    rightMax[i] = Math.max(height[i], rightMax[i+1]);
                }
            //loop

        int trapWater = 0;
             for( int i =0; i<n; i++){
                     // waterlevel  = min(leftmax bound , rightmax bound);
                    int waterLevel = Math.min(leftMax[i], rightMax[i]);
                            // trapwater = waterlevel - height[i]
                    trapWater += waterLevel-height[i];
             }
             return trapWater;
 }

        public static void main(String[] args) { // this is our main function           
              int height[] ={ 4 , 2 , 0, 6, 3 , 2, 5};
              System.out.println(Trapwater(height)); // here we call the function 
        }
}
