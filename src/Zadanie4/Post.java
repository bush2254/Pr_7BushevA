package Zadanie4;
import java.util.ArrayList;
import java.util.Arrays;

public class Post {
    private String title; // заголовок
    private String content; // содержание
    private String[] tags; // теги
    private ArrayList<PostComment> comments; //комментарии

    public void setTitle(String title){
        this.title = title;
    }

    public void setContent(String content){
        this.content = content;
    }

    public void setTags(String[] tags){
        this.tags = tags;
    }

    public void setComments(ArrayList<PostComment> comments){
        this.comments = comments;
    }


    @Override
    public String toString(){
        int intContent;
        if (content == null ) {
            intContent=0;
        }
        else{
            intContent=content.length();
        }

        String tagsString;
        if(tags == null){
            tagsString = null;
        }
        else {
            tagsString = Arrays.toString(tags);
        }

        String commentsString;
        if (comments == null){
            commentsString = null;
        }
        else {
            commentsString = comments.toString();
        }

        return "Post{title='" +title +"', content.length='" + intContent + "', tags=" + tagsString + ", comments=" + commentsString + "}";
    }


/* Вывод должен получиться таким:
Post{title='xxx', content.length='x', tags=[x,x],
comments=[PostComment{text='x!', whoLiked=[x, x]},
PostComment{text='x', whoLiked=[x,x]},
PostComment{text='x', whoLiked=null}]} */

}
