package sp3;

import com.google.gson.InterfaceC19445w;
import java.sql.Timestamp;
import java.util.Date;
import pp3.C60788d;

/* compiled from: SqlTypesSupport.java */
/* renamed from: sp3.d */
/* loaded from: classes10.dex */
public final class C69547d {

    /* renamed from: a */
    public static final boolean f278728a;

    /* renamed from: b */
    public static final C60788d.b<? extends Date> f278729b;

    /* renamed from: c */
    public static final C60788d.b<? extends Date> f278730c;

    /* renamed from: d */
    public static final InterfaceC19445w f278731d;

    /* renamed from: e */
    public static final InterfaceC19445w f278732e;

    /* renamed from: f */
    public static final InterfaceC19445w f278733f;

    /* compiled from: SqlTypesSupport.java */
    /* renamed from: sp3.d$a */
    public class a extends C60788d.b<java.sql.Date> {
        public a(Class cls) {
            super(cls);
        }

        @Override // pp3.C60788d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public java.sql.Date mo189852d(Date date) {
            return new java.sql.Date(date.getTime());
        }
    }

    /* compiled from: SqlTypesSupport.java */
    /* renamed from: sp3.d$b */
    public class b extends C60788d.b<Timestamp> {
        public b(Class cls) {
            super(cls);
        }

        @Override // pp3.C60788d.b
        /* renamed from: e, reason: merged with bridge method [inline-methods] */
        public Timestamp mo189852d(Date date) {
            return new Timestamp(date.getTime());
        }
    }

    static {
        boolean z14;
        try {
            Class.forName("java.sql.Date");
            z14 = true;
        } catch (ClassNotFoundException unused) {
            z14 = false;
        }
        f278728a = z14;
        if (z14) {
            f278729b = new a(java.sql.Date.class);
            f278730c = new b(Timestamp.class);
            f278731d = C69544a.f278722b;
            f278732e = C69545b.f278724b;
            f278733f = C69546c.f278726b;
            return;
        }
        f278729b = null;
        f278730c = null;
        f278731d = null;
        f278732e = null;
        f278733f = null;
    }
}
