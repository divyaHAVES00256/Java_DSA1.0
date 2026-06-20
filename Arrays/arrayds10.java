// public class arrayds10{
    
//     public static int trap(int[] height) {
//         if (height == null || height.length == 0) {
//             return 0;
//         }

//         int left = 0, right = height.length - 1;
//         int leftMax = 0, rightMax = 0;
//         int waterTrapped = 0;

//         while (left < right) {
//             System.err.println(" left:" + left + " right:" + right);
//             if (height[left] < height[right]) {
//                 if (height[left] >= leftMax) {
//                     leftMax = height[left];
//                     System.out.println("leftmax " + leftMax);
//                 } else {
//                     waterTrapped += leftMax - height[left];
//                     System.out.println("water " + waterTrapped);

//                 }
//                 left++;
//             } else {
//                 if (height[right] >= rightMax) {
//                     rightMax = height[right];
//                     System.out.println("rightmax " + rightMax);
//                 } else {
//                     waterTrapped += rightMax - height[right];
//                     System.out.println("water " + waterTrapped);
//                 }
//                 right--;
//             }
//         }

//         return waterTrapped;
//     }


//     public static void trappingWATER(int arr[]){
//         //boundry cases..
//         // if (arr == null || arr.length < 3) {
//         //     System.out.println("Total water trapped : 0");
//         //     return;
//         // }

//         //Auxiliary arrays..

//         //left..
//         int left_max[] = new int[arr.length];
        
//         left_max[0] = arr[0]; 
//         for (int i = 1; i < arr.length; i++) {
//             int l_max = Integer.MIN_VALUE;
//             for (int j = 0; j < i; j++){
                
//                 if (l_max < arr[j]){
//                    l_max =arr[j];
//                 }   
//             }
//             left_max[i] = l_max;
//         }
        
//         //right..
//         int right_max[] = new int[arr.length];

//         right_max[arr.length-1] = arr[arr.length-1]; 
//         for (int i = arr.length-2; i >= 0; i--) {
//             int r_max = Integer.MIN_VALUE;
//             for (int j = i+1; j < arr.length ; j++){
                
//                 if (r_max < arr[j]){
//                    r_max =arr[j];
//                 }   
//             }
//             right_max[i] = r_max;
//         }

//          //total trapped water..
//         int trapped_water = 0; 
//         for (int i = 0; i < arr.length; i++) {
//             int water_level = Math.min(left_max[i], right_max[i]) - arr[i];
//             // System.out.println("water level : " + water_level);

//             if(water_level < 0) {
//                 water_level = 0;
//             } else {
//                 trapped_water += water_level;
//             }
//         // System.out.println("water trapped : " + trapped_water);

//         }
//         System.out.println("Total water trapped : " + trapped_water);
//     }
   

    



//     public static void main(String[] args) {
//         // int array[] = {4,2,0,6,3,2,5};
        
//         int array[] = {3,2,1};
//         trappingWATER(array);
        
//         // System.out.println(trap(array));

//         // MAXsum(array);
        
//         // int array[] = {2,5,-7,10,-12,-14,2,8,-4,9,1,-20};
//         // int array[] = {-2,-3,4,-1,-2,1,5,-3};
        

//         // kadaneSUMsubarray(array);
//         // System.out.println(special_case(array));

//     }

// }
