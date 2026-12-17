class Main{
  public static void main(String[] args) {
    (new Main()).init();
  }

  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
    //printout level 1
      print(" Level 1 Original message : " + msg);
      print(" Level 2 converted message:" + letter(msg));
//print out level 2
    print("Level 2 orginal message :" + msg3);
    print("Level 2 converted message :" + level2(msg3));
      
//print out level 3
    char[] sub = new char[12];
    sub[0] = 'H';
    sub[1] = 'a';
    sub[2] = 'v';
    sub[3] = 'e';
    sub[4] = 'a';
    sub[5] = 'n';
    sub[6] = 'i';
    sub[7] = 'c';
    sub[8] = 'e';
    sub[9] = 'd';
    sub[10]= 'a';
    sub[11]= 'y';


    char[] sub2 = new char[12];
    sub2[0] = '\u2708';  // H
    sub2[1] = '\u2726';  // a
    sub2[2] = '\u2719';  // v
    sub2[3] = '\u270E';  // e
    sub2[4] = '\u2726';  // a
    sub2[5] = '\u2709';  // n
    sub2[6] = '\u270c';  // i
    sub2[7] = '\u2756';  // c
    sub2[8] = '\u270E';  // e
    sub2[9] = '\u27B3';  // d
    sub2[10] = '\u2726';  // a
    sub2[11] = '\u2761';  // y

    String msg2 = "Have a nice day ";
    String encodedMsg = subEncryption(msg2,sub,sub2);
    System.out.println("Encoded: " + encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    System.out.println("Decoded: " + decodedMsg);
  }

String Orginalmsg = "HAPPY";
String msg = "HAPPY";
 String letter (String txt){
  String bld = "";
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
  
//level2

String msg3 = "watermelon";

      String level2(String txt){
        String bld = "";
        char[] letters = txt.toCharArray();
        for (int i = letters.length - 2; i >= 0; i -= 2) {
          bld += letters[i];
          bld += letters[i + 1];
        }
        return bld;
      }
  //Level3


  String subEncryption(String s, char[] sub, char[] sub2){
    String bld="";
    char ch ='\0';
    int index=0;
    for(int x=0; x<=s.length()-1; x++){
      ch=s.charAt(x);
      index=indexOf(ch,sub);
      if(index!=-1){
        bld+=sub2[index];
      }
      else{
        bld+=ch;
      }
    }
    return bld;
  }
  
  int indexOf(char ch, char[] arry){
    for(int x=0; x<=arry.length-1; x++){
      if(arry[x]==ch){
        return x;
      }
    }
    return -1;
  }
}
 

