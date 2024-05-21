package unit14.Microwave;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JLabel;
import javax.swing.Timer;

public class ClockTimer 
{
	
	private int seconds, minutes; 
	  
	//Timer to count down seconds
	 private Timer clockTimer;
	
	//Label to display time
	public static JLabel timeLabel;
		 
	 
	 //1. non default constructor
	public ClockTimer(int mins, int secs)
	{
		this.seconds = secs;
		this.minutes = mins;
		setUpClockTimer();
	}
	
       //2. Write the getters and setters below this comment
	
	public int getSecs()
	{
		return this.seconds;
	}
	
	public void setSecs(int secs)
	{
		this.seconds = secs;
	}
	
	public int getMins()
	{
		return this.minutes;
	}
	
	public void setMins(int mins)
	{
		this.minutes = mins;
	}
	
	public JLabel getTimeLabel()
	{
		return ClockTimer.timeLabel;
	}
	
	public void setTimeLabel(JLabel timeLabel)
	{
		ClockTimer.timeLabel = timeLabel;
	}
	
	
	
	
	
	public String toString()
	{
		return this.formatTime(minutes + ":" + seconds);
	}
	
	
	private String formatTime(String actualTime)
	{
		String secondsString = actualTime.substring(actualTime.indexOf(":") + 1);
		String minutesString  = actualTime.substring(0, actualTime.indexOf(":"));
		if(secondsString.length() == 1)
			secondsString = "0"+secondsString;
		if(minutesString.length() == 1)
			minutesString = "0" + minutesString;
		
		return minutesString + ":" + secondsString;
	}
	
	
	
	   private void setUpClockTimer()
	   {
	 	  ActionListener timeActionListener = 
	 			  new ActionListener()
	 			  {
	 		  			public void actionPerformed(ActionEvent event)
	 		  			{
	 		  					tickDown(event);
	 		  			}
	 			  };
	 			  
	 			 clockTimer = new Timer(1000, timeActionListener);
	   }
	 	  
	  public void start()
	  {
		  clockTimer.start();
	  }
	  
	  public void stop()
	  {
		  clockTimer.stop();
	  }
	  
	  
	  private void tickDown(ActionEvent event)
	  {
		  if(seconds > 0)
		  {
			  seconds -= 1;
		  }
		  else if(seconds == 0 && minutes > 0)
		  {
			  minutes -= 1;
			  seconds = 59;
		  }
		  else
		  {
			  clockTimer.stop();
		  }
		  this.timeLabel.setText(this.toString());
	  }
	  
	  public boolean isRunning()
	  {
		  return minutes > 0 || seconds > 0;
	  }
	  
	  public boolean isDone()
	  {
		  return minutes == 0 && seconds == 0;
	    }  
}
