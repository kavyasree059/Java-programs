package oops;

public class Interface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Audiocalls a= new Audiocalls();
		a.mute();
		a.calls();
		a.disconnect();
		Videocalls v=new Videocalls();
		v.mute();
		v.calls();
		v.disconnect();
		Whatsapp w=new Audiocalls();
		w.calls();
		w=new Videocalls();
		w.calls();

	}

}

interface Whatsapp
{
	void mute();
	void calls();
	void disconnect();
}
class Audiocalls implements Whatsapp
{

	@Override
	public void mute() {
	System.out.println("Audio calls Muted");
		
	}

	@Override
	public void calls() {
		System.out.println("Audio Calls");
		
	}

	@Override
	public void disconnect() {
		System.out.println("Audio Calls Disconnected");
		
	}
}
class Videocalls implements Whatsapp
{

	@Override
	public void mute() {
		System.out.println("Video Calls Muted");
		
	}

	@Override
	public void calls() {
		System.out.println("Video Calls");
		
	}

	@Override
	public void disconnect() {
		System.out.println("Video Calls Disconnected");
		
	}
}