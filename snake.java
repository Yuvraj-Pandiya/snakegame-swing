//SNAKE GAME 
//Code for
//
//1.self touch out 
//2.wall touch out
//3.enter to start 
//4.enter to restart after out
//5.food generate randomly and name also
//6.score always increased if out score start from 0
//7.snake is colorful in two colors
//8.Emoji displayed after out (sad) 
import javax.swing.*;
import java.awt.event.*;
import java.awt.*;
class FDemo extends JFrame
{
	JPDemo jp;
	FDemo()
	{
		setTitle("SNAKE GAME");
		jp=new JPDemo();
		add(jp);
	}
}
class JPDemo extends JPanel implements ActionListener,KeyListener
{
	ImageIcon img11,img12,img2,img31,img32,img33,img34,img35,img36,img37,img38,img39,img40,img4,img41,img51,img52;
	ImageIcon gif1,gif2,gif3;
	Image dot,dotg,dotp,head,food1,food2,food3,food4,food5,food6,food7,food8,food9,food10,
	border,borderout,bgsnake1,bgsnake2;
	Image out1,out2,out3;
	
	int x[]=new int[100];
	int y[]=new int[100];
	int dots=5;
	int score=0;
	boolean start_game=false,check=true;
	boolean start1=true,snake_out=false;
	boolean end1=false,end2=false;
	boolean left=false,right=true,up=false,down=false;
	int r1=0,r2=0,r3=1;
	int time_speed=120;
	boolean restart=false;
	JPDemo()
	{
		
		x[0]=120; y[0]=100;
		x[1]=100; y[1]=100;
		x[2]=80;  y[2]=100;
		x[3]=60;  y[3]=100;
		x[4]=40;  y[4]=100;
		setBackground(Color.black);
		
		dotg = loadImage("dotg.png");
		dotp = loadImage("dotp.png");
		head = loadImage("head.jpg");
		food1 = loadImage("food1.jpg");
		food2 = loadImage("food2.jpg");
		food3 = loadImage("food3.jpg");
		food4 = loadImage("food4.jpg");
		food5 = loadImage("food5.jpg");
		food6 = loadImage("food6.jpg");
		food7 = loadImage("food7.jpg");
		food8 = loadImage("food8.jpg");
		food9 = loadImage("food9.jpg");
		food10 = loadImage("food10.jpg");
		border = loadImage("border2.png");
		borderout = loadImage("border.png");
		bgsnake1 = loadImage("bgsnake2.jpg");
		bgsnake2 = loadImage("bgsnake6.jpg");
		out1 = loadImage("out1.gif");
		out2 = loadImage("out2.gif");
		out3 = loadImage("out3.gif");
		
		Timer t=new Timer(time_speed,this);
		t.start();
		setFocusable(true);
		addKeyListener(this);
		randomDemo();
		
	}
	void randomDemo()
	{
		r1=(int)Math.round(Math.random()*31+1);
		r1=r1*20;
		r2=(int)Math.round(Math.random()*31+1);
		r2=r2*20;
		r3=(int)Math.round(Math.random()*9+1);
		
	}
	public void paintComponent(Graphics g)
	{
		super.paintComponent(g);
		g.drawImage(bgsnake1,0,0,this);
		g.drawImage(bgsnake2,980,0,this);
		
		if(start1)
		{
		Font f= new Font("Showcard Gothic",Font.ITALIC,40);
		g.setFont(f);
		Color c1=new Color(1,216,254);
		g.setColor(c1);
		g.drawString("--Snake Game--",300,100);
		Font f1= new Font("Showcard Gothic",Font.ITALIC,30);
		g.setFont(f1);
		Color c2=new Color(29,226,197);
		g.setColor(c2);
		g.drawString("*Player Press Enter to Start the game*",160,350);
		}
		for(int i=0;i<980;i+=20)
		{
			g.drawImage(border,i,0,this);
		}
		for(int i=0;i<680;i+=20)
		{
			g.drawImage(border,0,i,this);
		}
		for(int i=0;i<980;i+=20)
		{
			g.drawImage(border,i,660,this);
		}
		for(int i=0;i<680;i+=20)
		{
			g.drawImage(border,960,i,this);
		}
		if(r3==1)g.drawImage(food1,r1,r2,this);
		if(r3==2)g.drawImage(food2,r1,r2,this);
		if(r3==3)g.drawImage(food3,r1,r2,this);
		if(r3==4)g.drawImage(food4,r1,r2,this);
		if(r3==5)g.drawImage(food5,r1,r2,this);
		if(r3==6)g.drawImage(food6,r1,r2,this);
		if(r3==7)g.drawImage(food7,r1,r2,this);
		if(r3==8)g.drawImage(food8,r1,r2,this);
		if(r3==9)g.drawImage(food9,r1,r2,this);
		if(r3==10)g.drawImage(food10,r1,r2,this);
		for(int i=0;i<dots;i++)
		{
			if(i==0)
			{
				g.drawImage(head,x[i],y[i],this);
			}
			if(i%2==0 && i!=0)
			{
				g.drawImage(dotg,x[i],y[i],this);
			}
			if(i%2==1 && i!=0)
			{
				g.drawImage(dotp,x[i],y[i],this);
			}
		}
		
		if(end1)
		{
		Font f1= new Font("Showcard Gothic",Font.ITALIC,30);
		g.setFont(f1);
		Color c2=new Color(29,226,197);
		g.setColor(c2);
		g.drawString("Game over! Snake went off the edge..",200,180);
		g.drawString("Score="+score,380,220);
		g.drawString("Press Enter to Restart !!!",250,450);
		}
		if(end2)
		{
		Font f1= new Font("Showcard Gothic",Font.ITALIC,30);
		g.setFont(f1);
		Color c2=new Color(29,226,197);
		g.setColor(c2);
		g.drawString("Oops, snake ate itself!",250,180);
		g.drawString("Score="+score,380,230);
		g.drawString("Press Enter to Restart !!!",250,450);
		}
		
		if(snake_out)
		{
			for(int i=0;i<980;i+=20)
		{
			g.drawImage(borderout,i,0,this);
		}
		for(int i=0;i<680;i+=20)
		{
			g.drawImage(borderout,0,i,this);
		}
		for(int i=0;i<980;i+=20)
		{
			g.drawImage(borderout,i,660,this);
		}
		for(int i=0;i<680;i+=20)
		{
			g.drawImage(borderout,960,i,this);
		}
			g.drawImage(out3,350,220,this);				
		}
		



		Font f111= new Font("Showcard Gothic",Font.ITALIC,30);
		g.setFont(f111);
		Color c222=new Color(29,227,107);
		g.setColor(c222);
		g.drawString("-:Snake Game:-",1050,40);


		Font f1= new Font("Showcard Gothic",Font.ITALIC,50);
		g.setFont(f1);
		Color c22=new Color(80,226,150);
		g.setColor(c22);
		g.drawString("Stats:",1050,100);
		Color c2=new Color(29,226,197);
		g.setColor(c2);
		g.drawString("Score="+score,1020,200);
		g.drawString("Food Tpye:",1020,400);
		
		Font f11= new Font("Showcard Gothic",Font.ITALIC,36);
		g.setFont(f11);
		Color c12=new Color(223,190,197);
		g.setColor(c12);
		if(r3==1)g.drawString("FastFood",1020,450);		
		if(r3==2)g.drawString("Tasty Burger",1020,450);		
		if(r3==3)g.drawString("Strawberry",1020,450);		
		if(r3==4)g.drawString("Oh Kiwis.",1020,450);		
		if(r3==5)g.drawString("Apple delicious",1020,450);		
		if(r3==6)g.drawString("Tomato motato.",1020,450);		
		if(r3==7)g.drawString("Brinjal",1020,450);		
		if(r3==8)g.drawString("Mushrooms ",1020,450);		
		if(r3==9)g.drawString("Spicy Spicy",1020,450);		
		if(r3==10)g.drawString("Mango masti.",1020,450);		
	}
	public void actionPerformed (ActionEvent e)
	{
		if(score%10==0)
		{
			time_speed+=10;
		}
		for(int i=0;i<=660;i+=20)
		{
		if(x[0]==0 && y[0]==i)
		{
			check =false;
			snake_out=true;
			end1=true;
		}
		}
		for(int i=0;i<=660;i+=20)
		{
		if(x[0]==960 && y[0]==i)
		{
			check=false;
			snake_out=true;
			end1=true;
		}
		}
		for(int i=0;i<=960;i+=20)
		{
		if(x[0]==i && y[0]==0)
		{
			end1=true;
			check=false;
			snake_out=true;
		}
		}
		for(int i=0;i<=960;i+=20)
		{
		if(x[0]==i && y[0]==660)
		{
			end1=true;
			check=false;
			snake_out=true;
		
		}
		}
		for(int i=1;i<dots;i++)
		{
		if(x[0]==x[i] && y[0]==y[i])
		{
			end2=true;
			check=false;
			snake_out=true;
		}
		}
		if(x[0]==r1 && y[0]==r2)
		{
			score++;
			dots++;
			randomDemo();
		}
		if(restart)
		{
		x[0]=120; y[0]=100;
		x[1]=100; y[1]=100;
		x[2]=80;  y[2]=100;
		x[3]=60;  y[3]=100;
		x[4]=40;  y[4]=100;
		score=0;
		dots=5;
		}
		if((start_game && check) || restart)
		{
			restart=false;
			end1=false;
			end2=false;
			check =true;
			snake_out=false;
			for(int i=dots;i>0;i--)
			{
				x[i]=x[i-1];
				y[i]=y[i-1];
			}
			if(left)
			{
				x[0]=x[0]-20;
			}
			if(right)
			{
				x[0]=x[0]+20;
			}
			if(up)
			{
				y[0]=y[0]-20;
			}
			if(down)
			{
				y[0]=y[0]+20;
			}
		repaint();	
		}
		repaint();
	}
	public void keyReleased(KeyEvent e)
	{}
	public void keyPressed(KeyEvent e)
	{
		if(e.getKeyCode()==KeyEvent.VK_ENTER)
		{
		start_game=true;
		start1=false;
		restart=true;
		left=false;
		right=true;
		up=false;
		down=false;
		}
		if(e.getKeyCode()==KeyEvent.VK_LEFT)
		{
			left=true;
			right=false;
			up=false;
			down=false;
		}
		if(e.getKeyCode()==KeyEvent.VK_RIGHT)
		{
			left=false;
			right=true;
			up=false;
			down=false;
		}
		if(e.getKeyCode()==KeyEvent.VK_UP)
		{
			left=false;
			right=false;
			up=true;
			down=false;
		}
		if(e.getKeyCode()==KeyEvent.VK_DOWN)
		{
			left=false;
			right=false;
			up=false;
			down=true;
		}
	}
	public void keyTyped(KeyEvent e)
	{}
	
	private Image loadImage(String filename)
	{
		try
		{
			java.net.URL url = getClass().getResource("/" + filename);
			if(url != null)
			{
				return new ImageIcon(url).getImage();
			}
		}
		catch(Exception e)
		{
			System.err.println("Error loading resource via classloader: " + filename);
		}
		try
		{
			java.io.File file = new java.io.File(filename);
			if(file.exists())
			{
				return new ImageIcon(filename).getImage();
			}
		}
		catch(Exception e)
		{
			System.err.println("Error loading resource via file: " + filename);
		}
		return null;
	}
}
class snake
{
	public static void main(String []args)
	{
		FDemo f=new FDemo();
		f.setVisible(true);
		f.setLocation(10,10);
		f.setSize(1340,720);
		f.setDefaultCloseOperation(f.EXIT_ON_CLOSE);
		f.setResizable(false);
	}
}