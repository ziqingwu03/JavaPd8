class Main{
  public static void main(String[] args) {
    (new Main()).init();
  }

  void print(Object o){ System.out.println(o);}
  void printt(Object o){ System.out.print(o);}

  void init(){
     print(letter(msg));
  }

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
  }


  //Level3
  char[] sub = new char[11];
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


    char[] sub2 = new char[5];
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



    print(indexOf('e',sub));
    print(indexOf('\u2836',sub2));
    
    String file = Input.readFile("Original.txt");
    String encodedMsg = subEncryption(file,sub,sub2);
    Input.writeFile("Encode.txt",encodedMsg);

    String decodedMsg = subEncryption(encodedMsg, sub2, sub);
    Input.writeFile("Decode.txt", decodedMsg);
    
    
  }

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
  int randInt(int lower, int upper){
    int range = upper - lower;
    return (int)(Math.random()*range+lower);
  }

}
