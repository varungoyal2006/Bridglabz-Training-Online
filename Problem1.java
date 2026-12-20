class Main {
    public static void main(String[] args) {
        int n = 3; 
        int arr[][] = {
            {80, 70, 90}, 
            {60, 80, 70}, 
            {100, 90, 80}
        };
        for(int i = 0; i < n; i++) {
            int student_average = 0;
            for(int j = 0; j < n; j++) {
                student_average += arr[i][j];
            }
            student_average = student_average / n;
            System.out.println("Student " + (i + 1) + " Average is " + student_average);
        }
        
        for(int i = 0; i < n; i++) {
            int subject_average = 0;
            for(int j = 0; j < n; j++) {
                subject_average += arr[j][i];
            }
            subject_average = subject_average / n;
            System.out.println("Subject " + (i + 1) + " Average is " + subject_average);
        }
    }
}