public class faktorRekursif06 {
    static int faktorRekursif(int n){
        if (n == 0){
            return (1);
        } else {
            return (n * faktorRekursif(n -1));
        }
    }

    static int faktorInteratif(int n){
        int faktor = 1;
        for (int i = n; i >= 1; i--){
            faktor = faktor * i;
        }
        return faktor;
    }

    public static void main(String[] args) {
        System.out.println(faktorRekursif(5));
        System.out.println(faktorInteratif(5));
    }
}