package retrofit2.adapter.rxjava3;

import retrofit2.Response;

/* loaded from: classes11.dex */
public final class Result<T> {
    private final Throwable error;
    private final Response<T> response;

    private Result(Response<T> response, Throwable th4) {
        this.response = response;
        this.error = th4;
    }

    public static <T> Result<T> error(Throwable th4) {
        if (th4 != null) {
            return new Result<>(null, th4);
        }
        throw new NullPointerException("error == null");
    }

    public static <T> Result<T> response(Response<T> response) {
        if (response != null) {
            return new Result<>(response, null);
        }
        throw new NullPointerException("response == null");
    }

    public boolean isError() {
        return this.error != null;
    }

    public Throwable error() {
        return this.error;
    }

    public Response<T> response() {
        return this.response;
    }
}
