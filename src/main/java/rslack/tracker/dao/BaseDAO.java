package rslack.tracker.dao;

import rslack.tracker.enums.ResultCodes;
import rslack.tracker.exception.GenericException;

import java.util.function.Function;
import java.util.function.Supplier;

public abstract class BaseDAO {
    protected <T,R> R invoke(T req, Function<T, R> functional) throws GenericException {
        try {
            return functional.apply(req);
        } catch (Exception ex) {
            throw new GenericException(ResultCodes.DB_CONNECTION_ISSUE, ex.getMessage(), ex);
        }
    }

    protected <R> R invoke(Supplier<R> functional) throws GenericException {
        try {
            return functional.get();
        } catch (Exception ex) {
            throw new GenericException(ResultCodes.DB_CONNECTION_ISSUE, ex.getMessage(), ex);
        }
    }

}
