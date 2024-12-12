package streams.task5.hm;

import oop.streams.InputStream;

public class WordReader {
	CharReader reader;
  
  public WordReader(InputStream is) {
	  reader = new CharReader(is);
  }
  
 /*
  * Parse the given input stream into 
  * an array of lines, one line per word.
  */
  public String[] parse() {
	  String nb = reader.readLine();
	  int nb_mot = (int) nb.toCharArray()[nb.length()-1];
	  nb_mot = nb_mot-48;
	  String[] res = new String[nb_mot];
	  //res[0] = nb;
	  int i=0;
	  String temp = reader.readLine();
	  while(!temp.equals("done")) {
		  res[i] = temp;
		  i++;
		  if(i>=nb_mot) {
			  break;
		  }
		  temp = reader.readLine();
		  if(temp.equals("loss")) {
			  String[] res2=new String[res.length+1];
			  for(int j=0;j<res.length;j++) {
				  res2[j]=res[j];
			  }
			  res=res2;
			  res[res.length-1]=temp;
		  }
	  }
	  return res;
  }
  
  public String[] parseScript() {
	  String nb = reader.readLine();
	  int nb_mot = (int) nb.toCharArray()[nb.length()-1];
	  nb_mot = nb_mot-48;
	  String[] res = new String[nb_mot+1];
	  res[0] = nb;
	  int i=1;
	  String temp = reader.readLine();
	  while(!temp.equals("done")) {
		  res[i] = temp;
		  i++;
		  temp = reader.readLine();
		  if(temp.equals("loss")) {
			  String[] res2=new String[res.length+1];
			  for(int j=0;j<res.length;j++) {
				  res2[j]=res[j];
			  }
			  res=res2;
			  res[res.length-1]=temp;
		  }
	  }
	  return res;
  }
}