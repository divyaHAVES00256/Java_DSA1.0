public class StringSort {
    //practoce question 1
    public static void print(String [] str) {
        for (String i : str) {
            System.out.print(i + " ");
        }
    }
    public static void stringMergeSort(String [] str, int si, int ei) {
        if(si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;
        stringMergeSort(str, si, mid); // left sort
        stringMergeSort(str, mid+1, ei); //right sort

        stringMerge(str, si, mid, ei); // merge
    } 

    public static void stringMerge(String[] str, int si, int mid, int ei) {
        String [] tempStr = new String[ei-si+1];
        int i = si;
        int j = mid+1;
        int k = 0;

        while(i<=mid && j<=ei) {
            if(str[i].compareToIgnoreCase(str[j])>0) {
                tempStr[k] = str[i];
                i++;
            }  else {
                tempStr[k] = str[j];
                j++;
            }
            k++;
        }

        while (i <= mid ) {
            tempStr[k++] = str[i++];
            
        }

        while (j <= ei) {
            tempStr[k++] = str[j++];
        }

        for(k = 0, i=si; k < tempStr.length; k++, i++) {
            str[i] = tempStr[k];
        }


    }
    public static void main(String[] args) {
        String [] str = { "sun", "arth","zupiter", "bars", "mercury"};
        stringMergeSort(str, 0, str.length-1);
        print(str);

    }
}
