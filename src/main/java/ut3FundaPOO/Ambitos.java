package ut3FundaPOO;

class Ambitos {
    int total = 10;

    void procesar() {
        for (int i = 0; i < 2; i++) {
            int total = 5;
            total += i;
        }
        for (int i = 0; i < 2; i++) {
            total += i;
        }
        System.out.println(total);
    }
}

