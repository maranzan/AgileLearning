package streams.task4;

public class ByteBufferOutputStream extends ByteArrayOutputStream{
	Chunk head;
	Chunk tail;
	byte[] local_buff;
	int position=0;
	
	public ByteBufferOutputStream(int capacity) {
		super(new byte[capacity]);
		head = new Chunk();
		head.value = new byte[4];
		local_buff = super.buff;
		tail = head;
		
	}
	
	@Override
	public void write(byte value) {
		if(position%4==0 && position!=0) {
			Chunk temp = new Chunk();
			temp.value = new byte[4];
			tail.next = temp;
			tail = temp;
		}
		tail.value[position%4] = value;
		position++;
	}
	
	@Override
	public int available() {
		return 4-position%4;
	}
	
	@Override
	public int getSize() {
		return this.position;
	}
	
	@Override
	public byte[] getBytes() {
		Chunk cpt_Chunk = head;
		byte[] buff2 = new byte[position];
		for(int i=0;i<position;i++) {
			if(i%4==0 && i!=0) {
				cpt_Chunk = cpt_Chunk.next;
			}
			buff2[i]=cpt_Chunk.value[i%4];
			
		}
		return buff2;
	}
}
