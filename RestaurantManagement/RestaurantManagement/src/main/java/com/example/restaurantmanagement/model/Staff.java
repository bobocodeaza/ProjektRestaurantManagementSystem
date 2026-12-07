@Entity
@jakarta.persistence.Table(name = "staff")
@Inheritance(strategy = InheritanceType.JOINED)
@JsonTypeInfo(use = JsonTypeInfo.Id.NAME, include = JsonTypeInfo.As.PROPERTY, property = "staffType")
@JsonSubTypes({
        @JsonSubTypes.Type(value = Chef.class, name = "CHEF"),
        @JsonSubTypes.Type(value = Server.class, name = "SERVER")
})
public abstract class Staff {
    @Id
    @Column(length = 64)
    private String id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 60, message = "Name must be between 2 and 60 characters")
    @Column(nullable = false, length = 60)
    private String name;
    // constructori, getteri, setteri
}