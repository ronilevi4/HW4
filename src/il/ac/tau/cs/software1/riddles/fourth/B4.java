package il.ac.tau.cs.software1.riddles.fourth;
import java.util.Iterator;


public class B4 implements Iterator<String> {
    private String[] strings;
    private int index;
    private int k;
    
    public B4(String[] strings, int k) {
        this.strings = strings;
        this.index = 0;
        this.k = k;
    }
    @Override
    public boolean hasNext() {
        return index < strings.length * k;
    }
    @Override
    public String next() {
        String result = strings[index % strings.length];
        index++;
        return result;
    }
	
}
