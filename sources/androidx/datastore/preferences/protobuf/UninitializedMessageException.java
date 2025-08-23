package androidx.datastore.preferences.protobuf;

import java.util.List;

/* loaded from: classes.dex */
public class UninitializedMessageException extends RuntimeException {
    private static final long serialVersionUID = -7466929953374883507L;

    /* renamed from: d */
    public final List<String> f21470d;

    public UninitializedMessageException(InterfaceC3911p0 interfaceC3911p0) {
        super("Message was missing required fields.  (Lite runtime could not determine which fields were missing).");
        this.f21470d = null;
    }

    /* renamed from: a */
    public InvalidProtocolBufferException m17066a() {
        return new InvalidProtocolBufferException(getMessage());
    }
}
