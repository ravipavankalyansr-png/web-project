@RestController
@RequestMapping("/api/bookings")
@CrossOrigin(origins = "*")
public class BookingController {
    @Autowired private BookingRepository repo;

    @PostMapping
    public Booking create(@RequestBody Booking b) { return repo.save(b); }

    @GetMapping
    public List<Booking> all() { return repo.findAll(); }
}