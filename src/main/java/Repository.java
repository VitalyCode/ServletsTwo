import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

// Хранение данных
public class Repository {


    private List<Post> posts = new ArrayList<>();
    private AtomicLong idCounter = new AtomicLong(0);

    public List<Post> all(){

        return Collections.emptyList();
    }

    public Optional<Post> getById(long id){

        return posts.stream().filter(post -> post.getId()==id).findFirst();
    }

    public Post save(Post post){

        if(post.getId()==0){

            post.setId(idCounter.incrementAndGet());
            posts.add(post);
            return post;
        }
        return null;
    }

    public void removeById(long id){
        posts.removeIf(post -> post.getId() == id);
    }
}
