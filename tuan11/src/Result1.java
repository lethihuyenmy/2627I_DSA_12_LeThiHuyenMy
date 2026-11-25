import java.io.*;
import java.util.*;
import java.util.stream.*;
import static java.util.stream.Collectors.joining;
import static java.util.stream.Collectors.toList;

public class Result1 {

//Cach 1
//    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr) {
//     Map<Integer, Integer> br = new HashMap<>();
//     for (int n: brr){
//         br.put(n, br.getOrDefault(n, 0) + 1);
//     }
//     for (int n : arr){
//         br.put(n, br.get(n) - 1);
//     }
//     List<Integer> lst = new ArrayList<>();
//     for (Map.Entry<Integer, Integer> entry : br.entrySet()){
//         if (entry.getValue()>0){
//             lst.add(entry.getKey());
//         }
//     }
//     Collections.sort(lst);
//     return lst;
//    }
// / Cach 2: Dung sort
//    public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr){
//        Collections.sort(arr);
//        Collections.sort(brr);
//        int n = arr.size(), m = brr.size();
//        int i=0, j= 0;
//        List<Integer> miss = new ArrayList<>();
//        while (j<m){
//            if (i<n && arr.get(i).equals(brr.get(j))){
//                i++;
//                j++;
//            }
//            else{
//                int value = brr.get(j);
//                if (miss.isEmpty()||miss.get(miss.size()-1)!=value){
//                    miss.add(value);
//                }
//                j++;
//            }
//        }
//        return miss;
//    }
//Cach 3: counting sort
public static List<Integer> missingNumbers(List<Integer> arr, List<Integer> brr){
    int min = 200000;
    for (int n: brr ){
        if(n<min){
            min= n;
        }
    }
    int[] count = new int[101];
    for (int n : brr){
        count[n-min] ++;
    }
    for (int n:arr){
        count[n-min]--;
    }
    List<Integer> miss = new ArrayList<>();
    for (int i = 0 ; i<101; i++){
        if(count[i] > 0 ){
            miss.add(i + min);
        }
    }
    return miss;
}

}


class Solution1 {
    public static void main(String[] args) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bufferedWriter = new BufferedWriter(new FileWriter(System.getenv("OUTPUT_PATH")));

        int n = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> arr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        int m = Integer.parseInt(bufferedReader.readLine().trim());

        List<Integer> brr = Stream.of(bufferedReader.readLine().replaceAll("\\s+$", "").split(" "))
                .map(Integer::parseInt)
                .collect(toList());

        List<Integer> result = Result1.missingNumbers(arr, brr);

        bufferedWriter.write(
                result.stream()
                        .map(Object::toString)
                        .collect(joining(" "))
                        + "\n"
        );

        bufferedReader.close();
        bufferedWriter.close();
    }
}
