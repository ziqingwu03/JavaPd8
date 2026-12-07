class Main{
  public static void main(String[] args) {
    (new Main()).init();
  }

  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
Print("letter(msg)")
  }

String msg = "HAPPY";
 String letter (String txt){
  String bld = " ";
  char ch= ' ';
  int ascii = 0;
  for(int x=0; x<= txt.length()-1; x++){
    ch = txt.charAt(x);
    ascii = (int)ch;
    ascii -=2;
    ch = (char)ascii;
    bld+=ch;
  }
  return bld;

  }
  }
