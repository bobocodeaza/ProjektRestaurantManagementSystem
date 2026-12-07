@Entity
@jakarta.persistence.Table(name = "customers")
public class Customer {
    @Id
    @Column(length = 64)
    private String id;

    @NotBlank(message = "Customer name is required")
    @Size(min = 2, max = 60, message = "Name must be between 2 and 60 characters")
    @Column(nullable = false, length = 60)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please enter a valid email address")
    @Column(nullable = false, unique = true, length = 100)
    private String email;

    @NotBlank(message = "Phone number is required")
    @Size(min = 6, max = 20, message = "Phone number must be between 6 and 20 characters")
    @Column(name = "phone_number", nullable = false, length = 20)
    private String phoneNumber;

    @Past(message = "Birth date must be in the past")
    @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
    @Column(name = "birth_date")
    private LocalDate birthDate;

    @OneToMany(mappedBy = "customer", fetch = FetchType.EAGER)
    @JsonIgnoreProperties({"customer", "table", "orderLines"})
    private List<Order> orders = new ArrayList<>();
    // constructori, getteri, setteri
}