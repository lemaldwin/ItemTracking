package rslack.tracker.exception;

import lombok.Getter;
import rslack.tracker.enums.ResultCodes;

@Getter
public class ItemNotFoundException extends GenericException {
    public ItemNotFoundException(String message) {
        super(ResultCodes.ITEM_NOT_FOUND, message);
    }

}
