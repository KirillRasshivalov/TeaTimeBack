package algo.teatimeback.entity;


import algo.teatimeback.eums.Roles;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.ColumnDefault;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.Collections;

@Entity
@Table(name="Users")
@Getter
@Setter
public class UserTable implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String username;

    @Column
    private String password;

    @Column
    private String email;

    @Column(name = "user_level")
    @ColumnDefault("0")
    private Integer userLevel;

    @Column(name = "total_rating")
    @ColumnDefault("0")
    private Integer totalRating;

    @Column(name = "current_rating")
    @ColumnDefault("0")
    private Integer currentRating;

    @Column(name = "streak_days")
    private Integer streakDays = 0;

    @Column(name = "role")
    @Enumerated(EnumType.STRING)
    @ColumnDefault("USER")
    private Roles role;

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + role.name()));
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }
}
