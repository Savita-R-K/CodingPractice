package org.dsaSeries.java60days.day3;

public class ThirdLargestElementInArray {
    public static void main(String[] args) {
        int[] arr = {10, 5, 20, 8, 15, 20, 10};
        int temp;
        for(int i=0;i<arr.length-1;i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] < arr[j]){
                    temp=arr[j];
                    arr[j]=arr[i];
                    arr[i]=temp;
                }
            }
        }
        int count=1;
        for(int i=1;i< arr.length;i++){
            if(arr[i]!=arr[i-1]){
                count++;
            }
            if(count==3){
                System.out.println(arr[i]);
                break;
            }
        }
    }
}


//Next SQL problem – Find the department with the highest average salary
//SELECT department, AVG(salary) AS avg_salary
//FROM employee
//GROUP BY department
//HAVING AVG(salary) = (
//    SELECT MAX(avg_salary)
//    FROM (
//        SELECT AVG(salary) AS avg_salary
//        FROM employee
//        GROUP BY department
//    ) AS dept_avg
//);