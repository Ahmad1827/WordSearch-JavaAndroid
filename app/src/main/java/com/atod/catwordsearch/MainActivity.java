package com.atod.catwordsearch;

import static java.lang.Math.abs;
import static java.lang.Math.min;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;

import android.content.res.Resources;
import android.media.MediaPlayer;
import android.os.Bundle;
import android.os.Handler;
import android.provider.MediaStore;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AnimationSet;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    int curri=-1,soundonce=0;
    int playonce=0;
    LinearLayout pauzalayout;
    int[] pauseT={0,0,0,0,0,0,0,0,0,0,0,0,0,0};
    RelativeLayout muzica2,x;
    LinearLayout infolayout;
    int start_period=1;
    RelativeLayout sageata1,sageata2,sageata3,muzica,pauza;
    int animatescris=0;
    int soundturn=0;
    int muzicaon=1;
    int variablestart=0;
    RelativeLayout info,settings;
    int win=0;
    int org_scrisHeight,org_scrisWidth;
    String response="";
    TextView comingsoon;
    RelativeLayout rockcat;
    RelativeLayout continuebutton;
    LinearLayout winlayout;
    RelativeLayout playbutton;
    MediaPlayer soundtrack,startsound,startsound2,start2,start3,start4,winsound;
    int good=0;
    RelativeLayout scris;
    int height_screen = Resources.getSystem().getDisplayMetrics().heightPixels;
    int width_screen = Resources.getSystem().getDisplayMetrics().widthPixels;
    String[] solutions={"ABYSSINIAN","MANX","CALICO","TUXEDO","BENGAL","SPHYNX","SIAMESE","RAGDOLL","PERSIAN"};
    int st,dr,leap;
    TextView[] answers=new TextView[12];
    int variable=0;
    int coloruse=1;
    int originalwidth,originalheight;
    LinearLayout chooselevel;
    int levelchoose_period=0;
    int fingeronscreen=0;
    RelativeLayout t,t1,t2,t3,t4,t5,t6,t7,t8,t9,t10;
    int ingame_period=0;
    TextView[] letters=new TextView[130];
    int[][] location=new int[125][2];
    int[][] locationline=new int[13][2];
    LinearLayout[] line=new LinearLayout[15];
    int[] level={0,0,0,0,0,0,0,0,0,0,0,0,0,0,0};
    ConstraintLayout screen;
    RelativeLayout[] lvl=new RelativeLayout[10];
    RelativeLayout start;
    LinearLayout startlayout;
    LinearLayout levellayout;
    public int Valid(float x_rock,float x_hole,float y_rock,float y_hole,float rockWidth,float rockHeight,float holeWidth,float holeHeight)
    {
        if((x_rock<x_hole && x_rock+rockWidth>x_hole+holeWidth) || (x_rock<x_hole+holeWidth && x_rock+rockWidth>x_hole+holeWidth) || (x_rock<x_hole && x_rock+rockWidth>x_hole) || (x_rock>x_hole && x_rock+rockWidth<x_hole+holeWidth))
        {
            if((y_rock<y_hole && y_rock+rockHeight>y_hole+holeHeight) || (y_rock<y_hole+holeHeight && y_rock+rockHeight>y_hole+holeHeight) || (y_rock<y_hole && y_rock+rockHeight>y_hole) || (y_rock>y_hole && y_rock+rockHeight<y_hole+holeHeight))
            {
                return 1;
            }
        }
        return 0;
    }
    int rockcatright=0;
    public void animaterockcat()
    {
        if(rockcat.getX()>width_screen)
        {
            rockcat.setRotation(270);
            rockcatright=2;
        }
        if(rockcat.getX()<-rockcat.getWidth())
        {
            rockcat.setRotation(90);
            rockcatright=0;
        }
        if(rockcatright==0)
        {
            rockcat.animate().x(width_screen+rockcat.getWidth()).setDuration(3000);
            rockcatright=1;
        }
        else if(rockcatright==2)
        {
            rockcat.animate().x(-2*rockcat.getWidth()).setDuration(3000);
            rockcatright=3;
        }
    }
    public void coloranswer()
    {
        //1 24 41 54 65 83 94 51 62 60
        if(st==1 && dr==7)
        {
            t1.setAlpha(0.5f);
            pauseT[1]=1;
            answers[1].animate().alpha(0.5f);
        }
        else if(st==50 && dr==41)
        {
            t3.setAlpha(0.5f);
            pauseT[3]=1;
            answers[3].animate().alpha(0.5f);
        }
        else if(st==59 && dr==54)
        {
            pauseT[4]=1;
            t4.setAlpha(0.5f);
            answers[4].animate().alpha(0.5f);
        }
        else if(st==68 && dr==65)
        {
            pauseT[5]=1;
            t5.setAlpha(0.5f);
            answers[5].animate().alpha(0.5f);
        }
        else if(st==88 && dr==83)
        {
            pauseT[6]=1;
            t6.setAlpha(0.5f);
            answers[6].animate().alpha(0.5f);
        }
        else if(st==100 && dr==94)
        {
            pauseT[7]=1;
            t7.setAlpha(0.5f);
            answers[7].animate().alpha(0.5f);
        }
        else if(st==101 && dr==51)
        {
            pauseT[8]=1;
            t8.setAlpha(0.5f);
            answers[8].animate().alpha(0.5f);
        }
        else if(dr==112 && st==62)
        {
            pauseT[9]=1;
            t9.setAlpha(0.5f);
            answers[9].animate().alpha(0.5f);
        }
        else if(st==120 && dr==60)
        {
            pauseT[10]=1;
            t10.setAlpha(0.5f);
            answers[10].animate().alpha(0.5f);
        }
        if(t1.getAlpha()>0 && t3.getAlpha()>0 && t4.getAlpha()>0 && t5.getAlpha()>0 && t6.getAlpha()>0 && t7.getAlpha()>0 && t8.getAlpha()>0 && t9.getAlpha()>0 && t10.getAlpha()>0)
        {
            win=1;
        }
    }
    public int testingresponse()
    {
        response="";
        if(dr>=1 && dr<=120 && st>=1 && st<=120) {
            if (dr > st) {
                for (int i = st; i <= dr; i += leap) {
                    response += letters[i].getText();
                }
            } else {
                for (int i = st; i >= dr; i -= leap) {
                    response += letters[i].getText();
                }
            }
            System.out.println(response);
            for (int i = 0; i < 9; ++i) {
                if (response.equals(solutions[i])) {
                    solutions[i]="";
                    return 1;
                }
            }
        }
        return 0;
    }
    public void Inititalize()
    {
        letters[1]=findViewById(R.id.letter1);
        letters[2]=findViewById(R.id.letter2);
        letters[3]=findViewById(R.id.letter3);
        letters[4]=findViewById(R.id.letter4);
        letters[5]=findViewById(R.id.letter5);
        letters[6]=findViewById(R.id.letter6);
        letters[7]=findViewById(R.id.letter7);
        letters[8]=findViewById(R.id.letter8);
        letters[9]=findViewById(R.id.letter9);
        letters[10]=findViewById(R.id.letter10);
        letters[11]=findViewById(R.id.letter11);
        letters[12]=findViewById(R.id.letter12);
        letters[13]=findViewById(R.id.letter13);
        letters[14]=findViewById(R.id.letter14);
        letters[15]=findViewById(R.id.letter15);
        letters[16]=findViewById(R.id.letter16);
        letters[17]=findViewById(R.id.letter17);
        letters[18]=findViewById(R.id.letter18);
        letters[19]=findViewById(R.id.letter19);
        letters[20]=findViewById(R.id.letter20);
        letters[21]=findViewById(R.id.letter21);
        letters[22]=findViewById(R.id.letter22);
        letters[23]=findViewById(R.id.letter23);
        letters[24]=findViewById(R.id.letter24);
        letters[25]=findViewById(R.id.letter25);
        letters[26]=findViewById(R.id.letter26);
        letters[27]=findViewById(R.id.letter27);
        letters[28]=findViewById(R.id.letter28);
        letters[29]=findViewById(R.id.letter29);
        letters[30]=findViewById(R.id.letter30);
        letters[31]=findViewById(R.id.letter31);
        letters[32]=findViewById(R.id.letter32);
        letters[33]=findViewById(R.id.letter33);
        letters[34]=findViewById(R.id.letter34);
        letters[35]=findViewById(R.id.letter35);
        letters[36]=findViewById(R.id.letter36);
        letters[37]=findViewById(R.id.letter37);
        letters[38]=findViewById(R.id.letter38);
        letters[39]=findViewById(R.id.letter39);
        letters[40]=findViewById(R.id.letter40);
        letters[41]=findViewById(R.id.letter41);
        letters[42]=findViewById(R.id.letter42);
        letters[43]=findViewById(R.id.letter43);
        letters[44]=findViewById(R.id.letter44);
        letters[45]=findViewById(R.id.letter45);
        letters[46]=findViewById(R.id.letter46);
        letters[47]=findViewById(R.id.letter47);
        letters[48]=findViewById(R.id.letter48);
        letters[49]=findViewById(R.id.letter49);
        letters[50]=findViewById(R.id.letter50);
        letters[51]=findViewById(R.id.letter51);
        letters[52]=findViewById(R.id.letter52);
        letters[53]=findViewById(R.id.letter53);
        letters[54]=findViewById(R.id.letter54);
        letters[55]=findViewById(R.id.letter55);
        letters[56]=findViewById(R.id.letter56);
        letters[57]=findViewById(R.id.letter57);
        letters[58]=findViewById(R.id.letter58);
        letters[59]=findViewById(R.id.letter59);
        letters[60]=findViewById(R.id.letter60);
        letters[61]=findViewById(R.id.letter61);
        letters[62]=findViewById(R.id.letter62);
        letters[63]=findViewById(R.id.letter63);
        letters[64]=findViewById(R.id.letter64);
        letters[65]=findViewById(R.id.letter65);
        letters[66]=findViewById(R.id.letter66);
        letters[67]=findViewById(R.id.letter67);
        letters[68]=findViewById(R.id.letter68);
        letters[69]=findViewById(R.id.letter69);
        letters[70]=findViewById(R.id.letter70);
        letters[71]=findViewById(R.id.letter71);
        letters[72]=findViewById(R.id.letter72);
        letters[73]=findViewById(R.id.letter73);
        letters[74]=findViewById(R.id.letter74);
        letters[75]=findViewById(R.id.letter75);
        letters[76]=findViewById(R.id.letter76);
        letters[77]=findViewById(R.id.letter77);
        letters[78]=findViewById(R.id.letter78);
        letters[79]=findViewById(R.id.letter79);
        letters[80]=findViewById(R.id.letter80);
        letters[81]=findViewById(R.id.letter81);
        letters[82]=findViewById(R.id.letter82);
        letters[83]=findViewById(R.id.letter83);
        letters[84]=findViewById(R.id.letter84);
        letters[85]=findViewById(R.id.letter85);
        letters[86]=findViewById(R.id.letter86);
        letters[87]=findViewById(R.id.letter87);
        letters[88]=findViewById(R.id.letter88);
        letters[89]=findViewById(R.id.letter89);
        letters[90]=findViewById(R.id.letter90);
        letters[91]=findViewById(R.id.letter91);
        letters[92]=findViewById(R.id.letter92);
        letters[93]=findViewById(R.id.letter93);
        letters[94]=findViewById(R.id.letter94);
        letters[95]=findViewById(R.id.letter95);
        letters[96]=findViewById(R.id.letter96);
        letters[97]=findViewById(R.id.letter97);
        letters[98]=findViewById(R.id.letter98);
        letters[99]=findViewById(R.id.letter99);
        letters[100]=findViewById(R.id.letter100);
        letters[101]=findViewById(R.id.letter101);
        letters[102]=findViewById(R.id.letter102);
        letters[103]=findViewById(R.id.letter103);
        letters[104]=findViewById(R.id.letter104);
        letters[105]=findViewById(R.id.letter105);
        letters[106]=findViewById(R.id.letter106);
        letters[107]=findViewById(R.id.letter107);
        letters[108]=findViewById(R.id.letter108);
        letters[109]=findViewById(R.id.letter109);
        letters[110]=findViewById(R.id.letter110);
        letters[111]=findViewById(R.id.letter111);
        letters[112]=findViewById(R.id.letter112);
        letters[113]=findViewById(R.id.letter113);
        letters[114]=findViewById(R.id.letter114);
        letters[115]=findViewById(R.id.letter115);
        letters[116]=findViewById(R.id.letter116);
        letters[117]=findViewById(R.id.letter117);
        letters[118]=findViewById(R.id.letter118);
        letters[119]=findViewById(R.id.letter119);
        letters[120]=findViewById(R.id.letter120);
        line[1]=findViewById(R.id.line1);
        line[2]=findViewById(R.id.line2);
        line[3]=findViewById(R.id.line3);
        line[4]=findViewById(R.id.line4);
        line[5]=findViewById(R.id.line5);
        line[6]=findViewById(R.id.line6);
        line[7]=findViewById(R.id.line7);
        line[8]=findViewById(R.id.line8);
        line[9]=findViewById(R.id.line9);
        line[10]=findViewById(R.id.line10);
        line[11]=findViewById(R.id.line11);
        line[12]=findViewById(R.id.line12);
        rockcat=findViewById(R.id.rockcat);
    }
    public void Initializelocations()
    {
        for(int i=1;i<=120;++i)
        {
            letters[i].getLocationInWindow(location[i]);
        }
        for(int i=1;i<=12;++i)
        {
            line[i].getLocationInWindow(locationline[i]);
        }
    }
    int nr;
    void definetouch()
    {
        screen.setOnTouchListener(new View.OnTouchListener() {
            @Override
            public boolean onTouch(View view, MotionEvent motionEvent) {
                if(winlayout.getAlpha()==0f && ingame_period==1 && levellayout.getAlpha()==1f) {
                    float X = motionEvent.getX();
                    float Y = motionEvent.getY();
                    System.out.println(location[25][0]);
                    System.out.println(location[25][1]);
                    System.out.println(location[25][0]+letters[1].getWidth());
                    System.out.println(location[25][1]+letters[1].getHeight());
                    System.out.println(X);
                    System.out.println(Y);
                    if (motionEvent.getActionMasked() == MotionEvent.ACTION_UP) {
                        st = 0;
                        dr = 0;
                        response = "";
                        fingeronscreen = 0;
                        t.setAlpha(0);
                        t.getLayoutParams().height = originalheight;
                        t.getLayoutParams().width = originalwidth;
                        t.requestLayout();
                    } else if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN || motionEvent.getActionMasked() == MotionEvent.ACTION_MOVE) {
                        if (fingeronscreen == 0) {
                            for (int i = 1; i <= 120; ++i) {
                                if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                    if(!startsound.isPlaying())
                                    {
                                        startsound.start();
                                    }
                                    else if(!start2.isPlaying())
                                    {
                                        start2.start();
                                    }
                                    else if(!start3.isPlaying())
                                    {
                                        start3.start();
                                    }
                                    else if(!start4.isPlaying())
                                    {
                                        start4.start();
                                    }
                                    st = i;
                                    t.setAlpha(0.5f);
                                    t.setX(location[i][0]);
                                    t.setY(location[i][1] + letters[i].getHeight() / 2 - t.getHeight() / 2);
                                    nr = i;
                                    fingeronscreen = 1;

                                }
                            }

                        } else {
                            for (int i = nr + 1; i <= min(10 * (nr / 10) + 10, 120); ++i) {
                                if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                    if (curri != i)
                                    {
                                        if (!startsound.isPlaying()) {
                                            startsound.start();
                                        } else if (!start2.isPlaying()) {
                                            start2.start();
                                        } else if (!start3.isPlaying()) {
                                            start3.start();
                                        } else if (!start4.isPlaying()) {
                                            start4.start();
                                        }
                                        curri=i;
                                    }
                                    if (abs(st - dr) >= 10) {
                                        leap = 10;
                                    } else {
                                        leap = 1;
                                    }
                                    dr = i;
                                    if (testingresponse() == 1) {
                                        coloranswer();
                                    }
                                    t.setRotation(0);
                                    System.out.println(location[nr][0]);
                                    //t.setX(locationline[(nr/10)+1][0] + ((i-1)%10)*letters[1].getWidth() - t.getWidth() / 2);
                                    t.getLayoutParams().width = letters[1].getWidth() * (i - nr + 1);
                                    t.getLayoutParams().height = originalheight;
                                    t.requestLayout();
                                    t.setX(location[nr][0]);
                                    t.setY(location[nr][1] + letters[i].getHeight() / 2 - t.getHeight() / 2);
                                }
                            }
                            if (nr % 10 == 0) {
                                for (int i = nr - 1; i >= nr - 9; --i) {
                                    if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                        if (curri != i)
                                        {
                                            if (!startsound.isPlaying()) {
                                                startsound.start();
                                            } else if (!start2.isPlaying()) {
                                                start2.start();
                                            } else if (!start3.isPlaying()) {
                                                start3.start();
                                            } else if (!start4.isPlaying()) {
                                                start4.start();
                                            }
                                            curri=i;
                                        }
                                        if (abs(st - dr) >= 10) {
                                            leap = 10;
                                        } else {
                                            leap = 1;
                                        }
                                        dr = i;
                                        if (testingresponse() == 1) {
                                            coloranswer();
                                        }
                                        System.out.println("ahmad");
                                        t.setRotation(0);
                                        // t.setX(locationline[(nr/10)+1][0] + ((i-1)%10)*letters[1].getWidth() - t.getWidth() / 2);
                                        t.setX(location[nr][0] - letters[1].getWidth() * (nr - i + 1) + letters[i].getWidth());
                                        t.setY(location[nr][1] + letters[i].getHeight() / 2 - t.getHeight() / 2);
                                        t.getLayoutParams().width = letters[1].getWidth() * (nr - i + 1);
                                        t.getLayoutParams().height = originalheight;
                                        t.requestLayout();
                                    }
                                }
                            } else {
                                for (int i = nr - 1; i >= (nr - nr % 10) + 1; --i) {
                                    if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                        if (curri != i)
                                        {
                                            if (!startsound.isPlaying()) {
                                                startsound.start();
                                            } else if (!start2.isPlaying()) {
                                                start2.start();
                                            } else if (!start3.isPlaying()) {
                                                start3.start();
                                            } else if (!start4.isPlaying()) {
                                                start4.start();
                                            }
                                            curri=i;
                                        }
                                        if (abs(st - dr) >= 10) {
                                            leap = 10;
                                        } else {
                                            leap = 1;
                                        }
                                        dr = i;
                                        if (testingresponse() == 1) {
                                            coloranswer();
                                        }
                                        t.setRotation(0);
                                        // t.setX(locationline[(nr/10)+1][0] + ((i-1)%10)*letters[1].getWidth() - t.getWidth() / 2);
                                        t.getLayoutParams().width = letters[1].getWidth() * (nr - i + 1);
                                        t.getLayoutParams().height = originalheight;
                                        t.setX(location[nr][0] - letters[1].getWidth() * (nr - i + 1) + letters[i].getWidth());
                                        t.setY(location[nr][1] + letters[i].getHeight() / 2 - t.getHeight() / 2);
                                        t.requestLayout();
                                    }
                                }
                            }
                            for (int i = nr + 10; i <= 120; i += 10) {
                                if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                    if (curri != i)
                                    {
                                        if (!startsound.isPlaying()) {
                                            startsound.start();
                                        } else if (!start2.isPlaying()) {
                                            start2.start();
                                        } else if (!start3.isPlaying()) {
                                            start3.start();
                                        } else if (!start4.isPlaying()) {
                                            start4.start();
                                        }
                                        curri=i;
                                    }
                                    if (abs(st - dr) >= 10) {
                                        leap = 10;
                                    } else {
                                        leap = 1;
                                    }
                                    dr = i;
                                    if (testingresponse() == 1) {
                                        coloranswer();
                                    }
                                    //t.setY(locationline[1][1] + (i-10*i/10)*letters[1].getHeight() - t.getHeight() / 2);
                                    t.getLayoutParams().height = letters[1].getHeight() * ((i - nr) / 10 + 1);
                                    t.getLayoutParams().width = originalwidth;
                                    t.setX(location[nr][0]);
                                    t.setY(location[nr][1]);
                                    t.requestLayout();
                                }
                            }
                            for (int i = nr - 10; i >= 1; i -= 10) {
                                if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                                    if (curri != i)
                                    {
                                        if (!startsound.isPlaying()) {
                                            startsound.start();
                                        } else if (!start2.isPlaying()) {
                                            start2.start();
                                        } else if (!start3.isPlaying()) {
                                            start3.start();
                                        } else if (!start4.isPlaying()) {
                                            start4.start();
                                        }
                                        curri=i;
                                    }
                                    if (abs(st - dr) >= 10) {
                                        leap = 10;
                                    } else {
                                        leap = 1;
                                    }
                                    dr = i;
                                    if (testingresponse() == 1) {
                                        coloranswer();
                                    }
                                    //t.setY(locationline[1][1] + (i-10*i/10)*letters[1].getHeight() - t.getHeight() / 2);
                                    t.getLayoutParams().height = letters[1].getHeight() * ((nr - i) / 10 + 1);
                                    t.getLayoutParams().width = originalwidth;
                                    t.setX(location[nr][0]);
                                    t.setY(location[nr][1] - letters[1].getHeight() * ((nr - i) / 10 + 1) + letters[1].getHeight());
                                    t.requestLayout();
                                }
                            }
                        }
                    /*
                    for(int i=1;i<=34;i+=11)
                    {
                        if (Valid(X, location[i][0], Y, location[i][1], 0, 0, letters[i].getWidth(), letters[i].getHeight()) == 1) {
                            t.setRotation(45);
                            t.setX(line[1].getX() + (i-1)*letters[1].getWidth() - t.getWidth() / 2);
                            t.getLayoutParams().width = (int)Math.sqrt(2)*letters[1].getWidth()*(i-10*(i/10));
                            t.setX(line[1].getX());
                            t.setY(line[1].getY()+letters[1].getHeight()*(i-10*(i/10))/2);
                            t.requestLayout();
                        }
                    }

                     for the moment
                     */


                    }
                }
                return true;
            }
        });
    }
    boolean movinginApp=true;
    @Override
    public void onPause()
    {
        super.onPause();
        movinginApp=false;
        soundtrack.setVolume(0f,0f);
    }
    @Override
    public void onStop()
    {
        super.onStop();
        movinginApp=false;
        soundtrack.setVolume(0f,0f);
    }
    @Override
    public void onResume()
    {
        super.onResume();
        movinginApp=true;
        if(muzicaon==1) {
            soundtrack.setVolume(0.5f, 0.5f);
        }
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        final Handler handler = new Handler();
        final int delay = 100;
        WindowInsetsControllerCompat windowInsetsController =
                WindowCompat.getInsetsController(getWindow(), getWindow().getDecorView());
        windowInsetsController.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
        );
        getWindow().getDecorView().setOnApplyWindowInsetsListener((view, windowInsets) -> {
            windowInsetsController.hide(WindowInsetsCompat.Type.systemBars());
            return view.onApplyWindowInsets(windowInsets);
        });
        infolayout=findViewById(R.id.infolayout);
        winsound=MediaPlayer.create(this,R.raw.win);
        soundtrack= MediaPlayer.create(this,R.raw.soundtrack);
        startsound=MediaPlayer.create(this,R.raw.start);
        startsound2=MediaPlayer.create(this,R.raw.startsound2);
        start2=MediaPlayer.create(this,R.raw.start2);
        start3=MediaPlayer.create(this,R.raw.start3);
        start4=MediaPlayer.create(this,R.raw.start4);
        chooselevel=findViewById(R.id.chooselevellayout);
        comingsoon=findViewById(R.id.comingsoon);
        t=findViewById(R.id.touchingstuff);
        winlayout=findViewById(R.id.winlayout);
        continuebutton=findViewById(R.id.continuebutt);
        scris=findViewById(R.id.scris);
        t1=findViewById(R.id.touchingstuff1);
        t2=findViewById(R.id.touchingstuff2);
        t3=findViewById(R.id.touchingstuff3);
        t4=findViewById(R.id.touchingstuff4);
        t5=findViewById(R.id.touchingstuff5);
        t6=findViewById(R.id.touchingstuff6);
        t7=findViewById(R.id.touchingstuff7);
        t8=findViewById(R.id.touchingstuff8);
        t9=findViewById(R.id.touchingstuff9);
        t10=findViewById(R.id.touchingstuff10);
        /*
        t1.getLayoutParams().width=letters[1].getWidth()*7;
        t1.setX(location[1][0]);
        t1.setY(location[1][1]);
        t2.getLayoutParams().width=letters[1].getWidth()*7;
        t2.setX(location[24][0]);
        t2.setY(location[24][1]);
        t3.getLayoutParams().width=letters[1].getWidth()*10;
        t3.setX(location[41][0]);
        t3.setY(location[41][1]);
        t4.getLayoutParams().width=letters[1].getWidth()*6;
        t4.setX(location[54][0]);
        t4.setY(location[54][1]);
        t5.getLayoutParams().width=letters[1].getWidth()*4;
        t5.setX(location[65][0]);
        t5.setY(location[65][1]);
        t6.getLayoutParams().width=letters[1].getWidth()*6;
        t6.setX(location[83][0]);
        t6.setY(location[83][1]);
        t7.getLayoutParams().width=letters[1].getWidth()*7;
        t7.setX(location[94][0]);
        t7.setY(location[94][1]);
        t8.getLayoutParams().height=letters[1].getHeight()*6;
        t8.setY(location[51][1]);
        t8.setX(location[51][0]);
        t9.getLayoutParams().height=letters[1].getHeight()*6;
        t9.setY(location[62][1]);
        t9.setX(location[62][0]);
        t10.getLayoutParams().height=letters[1].getHeight()*7;
        t10.setY(location[60][1]);
        t10.setX(location[60][0]);

         */
        muzica2=findViewById(R.id.muzica2);
        x=findViewById(R.id.x);
        lvl[1]=findViewById(R.id.lvl1);
        lvl[2]=findViewById(R.id.lvl2);
        lvl[3]=findViewById(R.id.lvl3);
        lvl[4]=findViewById(R.id.lvl4);
        lvl[5]=findViewById(R.id.lvl5);
        muzica=findViewById(R.id.muzica);
        answers[1]=findViewById(R.id.siamese);
        answers[3]=findViewById(R.id.abysinnian);
        answers[4]=findViewById(R.id.tuxedo);
        answers[5]=findViewById(R.id.manx);
        answers[6]=findViewById(R.id.sphynx);
        answers[7]=findViewById(R.id.ragdoll);
        answers[8]=findViewById(R.id.calico);
        answers[9]=findViewById(R.id.bengal);
        answers[10]=findViewById(R.id.persian);
        pauzalayout=findViewById(R.id.pauzalayout);
        info=findViewById(R.id.info);
        settings=findViewById(R.id.setari);
        start=findViewById(R.id.start);
        startlayout=findViewById(R.id.startlayout);
        levellayout=findViewById(R.id.levellayout);
        pauza=findViewById(R.id.pauza);
        sageata1=findViewById(R.id.sageata1);
        screen=findViewById(R.id.screen);
        handler.postDelayed(new Runnable() {
            public void run() {
                handler.postDelayed(this, delay);
                if (movinginApp == false) {
                    soundtrack.setVolume(0,0);
                } else {
                    muzica2.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (pauzalayout.getAlpha() == 1f) {
                                    if (muzicaon == 1) {
                                        muzicaon = 0;
                                        soundtrack.setVolume(0, 0);
                                        muzica2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nomusic));
                                    } else {
                                        muzica2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.music));
                                        soundtrack.setVolume(0.5f, 0.5f);
                                        muzicaon = 1;
                                    }
                                }
                            }
                            return true;
                        }
                    });
                    x.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (pauzalayout.getAlpha() == 1f) {
                                    for (int i = 1; i <= 10; ++i) {
                                        pauseT[i] = 0;
                                    }
                                    pauzalayout.setAlpha(0);
                                    pauza.setAlpha(0);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                    for (int i = 1; i <= 10; ++i) {
                                        if(i!=2) {
                                            answers[i].setAlpha(1);
                                        }
                                    }
                                    t1.setAlpha(0f);
                                    t3.setAlpha(0f);
                                    t4.setAlpha(0f);
                                    t5.setAlpha(0f);
                                    t6.setAlpha(0f);
                                    t7.setAlpha(0f);
                                    t8.setAlpha(0f);
                                    t9.setAlpha(0f);
                                    t10.setAlpha(0f);
                                    rockcat.setX(-rockcat.getWidth());
                                    winlayout.setAlpha(0);
                                    win = 0;
                                    ingame_period = 0;
                                    levelchoose_period = 1;
                                    for (int i = 1; i <= 120; ++i) {
                                        letters[i].setBackgroundResource(0);
                                    }
                                    response = "";
                                    for (int i = 1; i <= 5; ++i) {
                                        lvl[i].setAlpha(1);
                                        level[i] = 0;
                                    }
                                    comingsoon.setAlpha(1);
                                    levellayout.setAlpha(0);
                                    solutions = new String[]{"ABYSSINIAN", "MANX", "CALICO", "TUXEDO", "BENGAL", "SPHYNX", "SIAMESE", "RAGDOLL", "PERSIAN"};
                                }
                            }
                            return true;
                        }
                    });
                    pauza.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (pauza.getAlpha() == 1f && win == 0) {
                                    t1.setAlpha(0);
                                    t2.setAlpha(0);
                                    t3.setAlpha(0);
                                    t4.setAlpha(0);
                                    t5.setAlpha(0);
                                    t6.setAlpha(0);
                                    t7.setAlpha(0);
                                    t8.setAlpha(0);
                                    t9.setAlpha(0);
                                    t10.setAlpha(0);
                                    if (muzicaon == 1) {
                                        muzica2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.music));
                                    } else {
                                        muzica2.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nomusic));
                                    }
                                    sageata1.setAlpha(1);
                                    pauzalayout.setAlpha(1);
                                    pauza.setAlpha(0);
                                    levellayout.setAlpha(0);
                                }
                            }
                            return true;
                        }
                    });
                    sageata1.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (pauzalayout.getAlpha() == 0f && infolayout.getAlpha() == 1f) {
                                    startlayout.setAlpha(1);
                                    infolayout.setAlpha(0);
                                    muzica.setAlpha(0);
                                    sageata1.setAlpha(0);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                } else if (pauzalayout.getAlpha() == 0f) {
                                    startlayout.setAlpha(1);
                                    infolayout.setAlpha(0);
                                    muzica.setAlpha(0);
                                    sageata1.setAlpha(0);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                    start.setAlpha(1);
                                    chooselevel.setAlpha(0);
                                    start_period = 1;
                                    levelchoose_period = 0;
                                    comingsoon.setAlpha(0);
                                } else if (pauzalayout.getAlpha() == 1f) {
                                    infolayout.setAlpha(0);
                                    muzica.setAlpha(0);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                    if (pauseT[1] == 1) {
                                        t1.setAlpha(0.5f);
                                    }
                                    if (pauseT[2] == 1) {
                                        t2.setAlpha(0.5f);
                                    }
                                    if (pauseT[3] == 1) {
                                        t3.setAlpha(0.5f);
                                    }
                                    if (pauseT[4] == 1) {
                                        t4.setAlpha(0.5f);
                                    }
                                    if (pauseT[5] == 1) {
                                        t5.setAlpha(0.5f);
                                    }
                                    if (pauseT[6] == 1) {
                                        t6.setAlpha(0.5f);
                                    }
                                    if (pauseT[7] == 1) {
                                        t7.setAlpha(0.5f);
                                    }
                                    if (pauseT[8] == 1) {
                                        t8.setAlpha(0.5f);
                                    }
                                    if (pauseT[9] == 1) {
                                        t9.setAlpha(0.5f);
                                    }
                                    if (pauseT[10] == 1) {
                                        t10.setAlpha(0.5f);
                                    }
                                    sageata1.setAlpha(0);
                                    pauzalayout.setAlpha(0);
                                    pauza.setAlpha(1);
                                    levellayout.setAlpha(1);
                                }
                            }
                            return true;
                        }
                    });
                    info.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (startlayout.getAlpha() == 1f) {
                                    startlayout.setAlpha(0);
                                    infolayout.setAlpha(1);
                                    sageata1.setAlpha(1);
                                }
                            }
                            return true;
                        }
                    });
                    settings.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (startlayout.getAlpha() == 1f) {
                                    startlayout.setAlpha(0);
                                    sageata1.setAlpha(1);
                                    if (muzicaon == 1) {
                                        muzica.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.music));
                                    } else {
                                        muzica.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nomusic));
                                    }
                                    muzica.setAlpha(1);
                                }
                            }
                            return true;
                        }
                    });
                    muzica.setOnTouchListener(new View.OnTouchListener() {
                        @Override
                        public boolean onTouch(View view, MotionEvent motionEvent) {
                            if (motionEvent.getActionMasked() == MotionEvent.ACTION_DOWN) {
                                if (muzica.getAlpha() == 1f) {
                                    if (muzicaon == 1) {
                                        muzicaon = 0;
                                        soundtrack.setVolume(0, 0);
                                        muzica.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.nomusic));
                                    } else {
                                        muzica.setBackground(ContextCompat.getDrawable(getApplicationContext(), R.drawable.music));
                                        soundtrack.setVolume(0.5f, 0.5f);
                                        muzicaon = 1;
                                    }
                                }
                            }
                            return true;
                        }
                    });
                    if (!soundtrack.isPlaying()) {
                        soundtrack.start();
                        soundtrack.setVolume(0.5f, 0.5f);
                    }
                    if (start_period == 1) {
                        if (variablestart == 0) {
                            org_scrisHeight = scris.getHeight();
                            org_scrisWidth = scris.getWidth();
                            variablestart = 1;
                        }
                    /*
                    if(animatescris==0 && scris.getWidth()>=(int) org_scrisWidth-1) {
                        int mWidth = (int) org_scrisWidth - org_scrisWidth/10;
                        AnimationSet s = new AnimationSet(false);
                        int mHeight = (int) org_scrisHeight - org_scrisHeight/10;
                        ResizeHeight anim2 = new ResizeHeight(scris, mHeight);
                        anim2.setDuration(10000);
                        s.addAnimation(anim2);
                        ResizeWidth anim = new ResizeWidth(scris, mWidth);
                        anim.setDuration(10000);
                        s.addAnimation(anim);
                        scris.startAnimation(s);
                        animatescris=1;
                    }
                    if(animatescris==1 && scris.getWidth()<=(int)org_scrisWidth-org_scrisWidth/15)
                    {
                        int mWidth = (int) org_scrisWidth;
                        AnimationSet s = new AnimationSet(false);
                        int mHeight = (int) org_scrisHeight;
                        ResizeHeight anim2 = new ResizeHeight(scris, mHeight);
                        anim2.setDuration(10000);
                        s.addAnimation(anim2);
                        ResizeWidth anim = new ResizeWidth(scris, mWidth);
                        anim.setDuration(10000);
                        s.addAnimation(anim);
                        scris.startAnimation(s);
                        animatescris=0;
                    }

                     */
                        start.setOnTouchListener(new View.OnTouchListener() {
                            @Override
                            public boolean onTouch(View view, MotionEvent motionEvent) {
                                if (startlayout.getAlpha() == 1f) {
                                    sageata1.setAlpha(1);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                    start.setAlpha(0);
                                    startlayout.setAlpha(0);
                                    chooselevel.setAlpha(1);
                                    start_period = 0;
                                    levelchoose_period = 1;
                                    comingsoon.setAlpha(1);
                                }
                                return true;
                            }
                        });
                    } else if (levelchoose_period == 1) {
                        lvl[1].setOnTouchListener(new View.OnTouchListener() {
                            @Override
                            public boolean onTouch(View view, MotionEvent motionEvent) {
                                if (lvl[1].getAlpha() == 1f) {
                                    pauza.setAlpha(1);
                                    sageata1.setAlpha(0);
                                    if (soundturn == 0) {
                                        startsound.start();
                                        soundturn = 1;
                                    } else {
                                        soundturn = 0;
                                        startsound2.start();
                                    }
                                    for (int i = 1; i <= 5; ++i) {
                                        lvl[i].setAlpha(0);
                                    }
                                    comingsoon.setAlpha(0);
                                    levelchoose_period = 0;
                                    ingame_period = 1;
                                    level[1] = 1;
                                    levellayout.setAlpha(1);
                                }
                                return true;
                            }
                        });
                    } else if (ingame_period == 1) {
                        if (win == 1) {
                            if (playonce == 0) {
                                winsound.start();
                                playonce = 1;
                                levellayout.animate().alpha(0.4f);
                            }
                            t.setAlpha(0);
                            winlayout.setAlpha(1);
                            continuebutton.setOnTouchListener(new View.OnTouchListener() {
                                @Override
                                public boolean onTouch(View view, MotionEvent motionEvent) {
                                    if (winlayout.getAlpha() == 1f) {
                                        playonce = 0;
                                        for (int i = 1; i <= 10; ++i) {
                                            pauseT[i] = 0;
                                        }
                                        pauza.setAlpha(0);
                                        if (soundturn == 0) {
                                            startsound.start();
                                            soundturn = 1;
                                        } else {
                                            soundturn = 0;
                                            startsound2.start();
                                        }
                                        for (int i = 1; i <= 10; ++i) {
                                            if(i!=2) {
                                                answers[i].setAlpha(1);
                                            }
                                        }
                                        t1.setAlpha(0f);
                                        t2.setAlpha(0f);
                                        t3.setAlpha(0f);
                                        t4.setAlpha(0f);
                                        t5.setAlpha(0f);
                                        t6.setAlpha(0f);
                                        t7.setAlpha(0f);
                                        t8.setAlpha(0f);
                                        t9.setAlpha(0f);
                                        t10.setAlpha(0f);
                                        rockcat.setX(-rockcat.getWidth());
                                        winlayout.setAlpha(0);
                                        win = 0;
                                        ingame_period = 0;
                                        levelchoose_period = 1;
                                        for (int i = 1; i <= 120; ++i) {
                                            letters[i].setBackgroundResource(0);
                                        }
                                        response = "";
                                        for (int i = 1; i <= 5; ++i) {
                                            lvl[i].setAlpha(1);
                                            level[i] = 0;
                                        }
                                        comingsoon.setAlpha(1);
                                        levellayout.setAlpha(0);
                                        sageata1.setAlpha(1);
                                        solutions = new String[]{"ABYSSINIAN", "MANX", "CALICO", "TUXEDO", "BENGAL", "SPHYNX", "SIAMESE", "RAGDOLL", "PERSIAN"};
                                    }
                                    return true;
                                }
                            });
                        }
                        if (variable == 1) {
                            animaterockcat();
                        }
                        if (variable == 0) {
                            Inititalize();
                            Initializelocations();
                            t1.getLayoutParams().width = letters[1].getWidth() * 7;
                            t1.setX(location[1][0]);
                            t1.setY(location[1][1] + letters[1].getHeight() / 2 - t1.getHeight() / 2);
                            t2.getLayoutParams().width = letters[1].getWidth() * 7;
                            t2.setX(location[24][0]);
                            t2.setY(location[24][1] + letters[1].getHeight() / 2 - t2.getHeight() / 2);
                            t3.getLayoutParams().width = letters[1].getWidth() * 10;
                            t3.setX(location[41][0]);
                            t3.setY(location[41][1] + letters[1].getHeight() / 2 - t3.getHeight() / 2);
                            t4.getLayoutParams().width = letters[1].getWidth() * 6;
                            t4.setX(location[54][0]);
                            t4.setY(location[54][1] + letters[1].getHeight() / 2 - t4.getHeight() / 2);
                            t5.getLayoutParams().width = letters[1].getWidth() * 4;
                            t5.setX(location[65][0]);
                            t5.setY(location[65][1] + letters[1].getHeight() / 2 - t5.getHeight() / 2);
                            t6.getLayoutParams().width = letters[1].getWidth() * 6;
                            t6.setX(location[83][0]);
                            t6.setY(location[83][1] + letters[1].getHeight() / 2 - t6.getHeight() / 2);
                            t7.getLayoutParams().width = letters[1].getWidth() * 7;
                            t7.setX(location[94][0]);
                            t7.setY(location[94][1] + letters[1].getHeight() / 2 - t7.getHeight() / 2);
                            t8.getLayoutParams().height = letters[1].getHeight() * 6;
                            t8.setY(location[51][1]);
                            t8.setX(location[51][0]);
                            t9.getLayoutParams().height = letters[1].getHeight() * 6;
                            t9.setY(location[62][1]);
                            t9.setX(location[62][0]);
                            t10.getLayoutParams().height = letters[1].getHeight() * 7;
                            t10.setY(location[60][1]);
                            t10.setX(location[60][0]);

                            t1.requestLayout();
                            t2.requestLayout();
                            t3.requestLayout();
                            t4.requestLayout();
                            t5.requestLayout();
                            t6.requestLayout();
                            t7.requestLayout();
                            t8.requestLayout();
                            t9.requestLayout();
                            t10.requestLayout();

                            originalheight = t.getHeight();
                            originalwidth = t.getWidth();
                            variable = 1;
                        }
                        definetouch();
                    }
                }
            }
        }, delay);
    }
}