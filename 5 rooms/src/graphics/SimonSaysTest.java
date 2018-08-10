package graphics;

public class SimonSaysTest implements MiniGame {
	
	private int nButtons;
	private int speed;
	private int sequenceLenght;

	public SimonSaysTest() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public int StartGame(int difficulty) {
		nButtons = difficulty + 3;
		return 0;
	}

}
