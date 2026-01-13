public class Main {
  public static void main(String[] args) {
    for (int i = 0; i < 5; i++) {
      if (i < 3) {
        continue;
      }
      System.out.println("LOOP");
    }
  }
  // continueは以降のコードは処理されない
  // for文は反復式、while文は条件式に移る
}