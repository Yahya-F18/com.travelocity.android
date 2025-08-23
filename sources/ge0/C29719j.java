package ge0;

import androidx.annotation.NonNull;
import ce0.InterfaceC8013e;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import p397l3.InterfaceC42823f;
import xe0.C82584h;
import xe0.C82587k;
import xe0.C82588l;
import ye0.AbstractC85320c;
import ye0.C85318a;

/* compiled from: SafeKeyGenerator.java */
/* renamed from: ge0.j */
/* loaded from: classes17.dex */
public class C29719j {

    /* renamed from: a */
    public final C82584h<InterfaceC8013e, String> f110878a = new C82584h<>(1000);

    /* renamed from: b */
    public final InterfaceC42823f<b> f110879b = C85318a.m268107d(10, new a());

    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: ge0.j$a */
    public class a implements C85318a.d<b> {
        public a() {
        }

        @Override // ye0.C85318a.d
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e14) {
                throw new RuntimeException(e14);
            }
        }
    }

    /* compiled from: SafeKeyGenerator.java */
    /* renamed from: ge0.j$b */
    public static final class b implements C85318a.f {

        /* renamed from: d */
        public final MessageDigest f110881d;

        /* renamed from: e */
        public final AbstractC85320c f110882e = AbstractC85320c.m268118a();

        public b(MessageDigest messageDigest) {
            this.f110881d = messageDigest;
        }

        @Override // ye0.C85318a.f
        @NonNull
        /* renamed from: i */
        public AbstractC85320c mo72756i() {
            return this.f110882e;
        }
    }

    /* renamed from: a */
    public final String m88618a(InterfaceC8013e interfaceC8013e) {
        b bVar = (b) C82587k.m260876d(this.f110879b.mo135051a());
        try {
            interfaceC8013e.mo33010a(bVar.f110881d);
            return C82588l.m260899v(bVar.f110881d.digest());
        } finally {
            this.f110879b.mo135052b(bVar);
        }
    }

    /* renamed from: b */
    public String m88619b(InterfaceC8013e interfaceC8013e) {
        String strM260865g;
        synchronized (this.f110878a) {
            strM260865g = this.f110878a.m260865g(interfaceC8013e);
        }
        if (strM260865g == null) {
            strM260865g = m88618a(interfaceC8013e);
        }
        synchronized (this.f110878a) {
            this.f110878a.m260867k(interfaceC8013e, strM260865g);
        }
        return strM260865g;
    }
}
