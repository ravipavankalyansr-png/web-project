@Entity
public class Booking {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String temple;
    private String date;
    private String time;
    // getters & setters
}