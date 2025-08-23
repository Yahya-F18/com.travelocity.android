package vj3;

import ij3.AbstractC34823l;
import ij3.C34831t;
import ij3.C34832u;
import java.io.IOException;
import rj3.C65643a;

/* compiled from: InternalNodeMapper.java */
/* renamed from: vj3.k */
/* loaded from: classes10.dex */
public final class C77873k {

    /* renamed from: a */
    public static final C65643a f319001a;

    /* renamed from: b */
    public static final C34832u f319002b;

    /* renamed from: c */
    public static final C34832u f319003c;

    /* renamed from: d */
    public static final C34831t f319004d;

    static {
        C65643a c65643a = new C65643a();
        f319001a = c65643a;
        f319002b = c65643a.m104119S();
        f319003c = c65643a.m104119S().m104168i();
        f319004d = c65643a.m104110J(AbstractC34823l.class);
    }

    /* renamed from: a */
    public static AbstractC34823l m244820a(byte[] bArr) throws IOException {
        return (AbstractC34823l) f319004d.m104158q(bArr);
    }

    /* renamed from: b */
    public static String m244821b(AbstractC34823l abstractC34823l) {
        try {
            return f319002b.m104169j(abstractC34823l);
        } catch (IOException e14) {
            throw new RuntimeException(e14);
        }
    }

    /* renamed from: c */
    public static byte[] m244822c(Object obj) throws IOException {
        return f319001a.m104118R(obj);
    }
}
