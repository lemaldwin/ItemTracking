package rslack.tracker.dto.response;

import lombok.*;
import lombok.experimental.SuperBuilder;
import rslack.tracker.dto.ItemDTO;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@SuperBuilder
public class GetItemResponse extends BaseResponse {
    private ItemDTO item;
}
