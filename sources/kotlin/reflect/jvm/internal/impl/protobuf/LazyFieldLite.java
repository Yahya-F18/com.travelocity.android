package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;

/* loaded from: classes11.dex */
public class LazyFieldLite {

    /* renamed from: a */
    public ByteString f163047a;

    /* renamed from: b */
    public ExtensionRegistryLite f163048b;

    /* renamed from: c */
    public volatile boolean f163049c;

    /* renamed from: d */
    public volatile MessageLite f163050d;

    /* renamed from: a */
    public void m128184a(MessageLite messageLite) {
        if (this.f163050d != null) {
            return;
        }
        synchronized (this) {
            if (this.f163050d != null) {
                return;
            }
            try {
                if (this.f163047a != null) {
                    this.f163050d = messageLite.getParserForType().mo127941c(this.f163047a, this.f163048b);
                } else {
                    this.f163050d = messageLite;
                }
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: b */
    public int m128185b() {
        return this.f163049c ? this.f163050d.getSerializedSize() : this.f163047a.size();
    }

    /* renamed from: c */
    public MessageLite m128186c(MessageLite messageLite) {
        m128184a(messageLite);
        return this.f163050d;
    }

    /* renamed from: d */
    public MessageLite m128187d(MessageLite messageLite) {
        MessageLite messageLite2 = this.f163050d;
        this.f163050d = messageLite;
        this.f163047a = null;
        this.f163049c = true;
        return messageLite2;
    }
}
