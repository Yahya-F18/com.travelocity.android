package io.reactivex.rxjava3.exceptions;

/* loaded from: classes11.dex */
public final class OnErrorNotImplementedException extends RuntimeException {
    private static final long serialVersionUID = -6298857009889503852L;

    public OnErrorNotImplementedException(String str, Throwable th4) {
        super(str, th4 == null ? new NullPointerException() : th4);
    }

    public OnErrorNotImplementedException(Throwable th4) {
        this("The exception was not handled due to missing onError handler in the subscribe() method call. Further reading: https://github.com/ReactiveX/RxJava/wiki/Error-Handling | " + th4, th4);
    }
}
