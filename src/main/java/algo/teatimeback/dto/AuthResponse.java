package algo.teatimeback.dto;

import algo.teatimeback.eums.Roles;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuthResponse {
    private String accessToken;
    private String type = "Bearer";
    private String username;
    private String email;
    private Roles role;
    private Integer userLevel;
    private Integer currentRating;
}
