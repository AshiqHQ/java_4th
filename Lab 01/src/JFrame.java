public class JFrame{
    private String title;
    private int width;
    private int height;
    private boolean visible;

    public JFrame(){
        title = "Dell";
        width = 25;
        height = 45;
        visible = true;
    }

    public JFrame(String title){
        this.title = title;
    }

    public void setTitle(String title){
        this.title = title;
    }
    public void setSize(int width, int height){
        this.width = width;
        this.height = height;
    }
    public void setVisible(boolean visible){
        this.visible = visible;
    }

    public String toString(){
        return("JFrame[Title = " +title+ ", Width = "+width+", Height = "+height+", Visible = "+visible+"]");
    }
}
