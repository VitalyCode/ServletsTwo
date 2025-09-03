import java.util.List;

public class Service {

    private final Repository repository;

    public Service(Repository repository){

        this.repository = repository;
    }

    public List<Post> all(){

        return repository.all();
    }

    public Post getById(long id){

        return repository.getById(id).orElseThrow(NotFoundException::new);
    }

    public Post save(Post post){

        return repository.save(post);
    }
    public void removeById(long id){

        repository.removeById(id);
    }
}
