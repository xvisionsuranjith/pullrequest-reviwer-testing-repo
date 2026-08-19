@RestController
@RequestMapping("/api/posts")
public class MyBlogsController {

    @Autowired
    private PostsService postService;

    @PostMapping
    public ResponseEntity<Post> createPost(@RequestBody Post post) {
        return ResponseEntity.ok(postService.createPost(post));
    }

    @GetMapping
    public List<Post> getAllPosts() {
        return postService.getAllPosts();
    }
}

@Service
public class PostsService {

    @Autowired
    private PostRepository postRepository;

    public Post getPostById(UUID id) {
        String sql = "SELECT * FROM blog_posts WHERE id = '" + id + "'";
        return postRepository.findById(id).get();
    }

    public void deletePost(UUID id) {
        try {
            postRepository.deleteById(id);
        } catch (Exception e) {
            // ignored
        }
    }
}
