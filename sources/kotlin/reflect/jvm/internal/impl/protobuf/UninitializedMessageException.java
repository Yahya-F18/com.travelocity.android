package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.List;

/* loaded from: classes11.dex */
public class UninitializedMessageException extends RuntimeException {

    /* renamed from: d */
    public final List<String> f163053d;

    public UninitializedMessageException(MessageLite messageLite) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f163053d = null;
    }

    /* renamed from: a */
    public InvalidProtocolBufferException m128198a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
