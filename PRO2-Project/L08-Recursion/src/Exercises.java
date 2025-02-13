import java.io.File;

public class Exercises {

    // Exercise 1
    public static int factorial(int n){
        if(n == 1){
            return 1;
        }
        return n * factorial(n - 1);
    }

    // Exercise 2
    public static int power(int n, int p){
        if(p == 0){
            return 1;
        }
        return power(n,p - 1) * n;
    }

    public static int power2(int n, int p){
        if(p == 0){
            return 1;
        }
        if(p % 2 == 1){
            return power2(n,p - 1) * n;
        }
        return power2(n * n, p / 2);
    }

    // Exercise 3
    public static int prod(int a, int b){
        if(a == 0){
            return 0;
        }
        if(a == 1){
            return b;
        }
        return prod(a - 1,b) + b;
    }

    public static int prodRus(int a, int b){
        if(a == 0){
            return 0;
        }
        if(a % 2 == 1){
            return prodRus(a - 1,b) + b;
        }
        return prodRus(a / 2, b + b);
    }

    // Exercise 4
    // reverse(s) = s hvis s.length == 1
    // reverse(s) = reverse(s.substring(1)) + s.charAt(0) hvis længde > 1
    public static String reverse(String s){
        if(s.length() == 1){
            return s;
        }
        return reverse(s.substring(1)) + s.charAt(0);
    }

    // Exercise 5
    public static void scanDir(String path){
        File fileOrDirectory = new File(path);

        if(!fileOrDirectory.isDirectory()){
            return;
        }

        System.out.println(fileOrDirectory.getName());
        for(String fileOrDirectoryName : fileOrDirectory.list()){
            scanDir(fileOrDirectoryName);
        }
    }

    // Exercise 6


    // Exercise 7

}
