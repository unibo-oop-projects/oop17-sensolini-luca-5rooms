package view;

import java.awt.Canvas;

public interface ViewInterface {

	public void render();
	
	public void hide();
	
	public void show();

	public Canvas getMainCanvas();
	
	public void menuHide();
	
	public void menuShow();
	
	public void WinScreen();

}
