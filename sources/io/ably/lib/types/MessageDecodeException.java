package io.ably.lib.types;

/* loaded from: classes11.dex */
public class MessageDecodeException extends AblyException {
    private static final long serialVersionUID = 1;

    private MessageDecodeException(Throwable th4, ErrorInfo errorInfo) {
        super(th4, errorInfo);
    }

    public static MessageDecodeException fromDescription(String str) {
        return new MessageDecodeException(new Exception(str), new ErrorInfo(str, 40013));
    }

    public static MessageDecodeException fromThrowableAndErrorInfo(Throwable th4, ErrorInfo errorInfo) {
        return new MessageDecodeException(th4, errorInfo);
    }
}
