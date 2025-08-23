package p260g4;

import androidx.datastore.preferences.protobuf.AbstractC3929x;
import androidx.datastore.preferences.protobuf.C3890i0;
import androidx.datastore.preferences.protobuf.C3893j0;
import androidx.datastore.preferences.protobuf.C3915q1;
import androidx.datastore.preferences.protobuf.InterfaceC3914q0;
import androidx.datastore.preferences.protobuf.InterfaceC3930x0;
import java.io.IOException;
import java.io.InputStream;
import java.util.Collections;
import java.util.Map;

/* compiled from: PreferencesProto.java */
/* renamed from: g4.f */
/* loaded from: classes.dex */
public final class C28862f extends AbstractC3929x<C28862f, a> implements InterfaceC3914q0 {
    private static final C28862f DEFAULT_INSTANCE;
    private static volatile InterfaceC3930x0<C28862f> PARSER = null;
    public static final int PREFERENCES_FIELD_NUMBER = 1;
    private C3893j0<String, C28864h> preferences_ = C3893j0.m17439e();

    /* compiled from: PreferencesProto.java */
    /* renamed from: g4.f$a */
    public static final class a extends AbstractC3929x.a<C28862f, a> implements InterfaceC3914q0 {
        public /* synthetic */ a(C28861e c28861e) {
            this();
        }

        /* renamed from: p */
        public a m85949p(String str, C28864h c28864h) {
            str.getClass();
            c28864h.getClass();
            m17852k();
            ((C28862f) this.f21807e).m85945E().put(str, c28864h);
            return this;
        }

        public a() {
            super(C28862f.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: PreferencesProto.java */
    /* renamed from: g4.f$b */
    public static final class b {

        /* renamed from: a */
        public static final C3890i0<String, C28864h> f107039a = C3890i0.m17421d(C3915q1.b.f21675n, "", C3915q1.b.f21677p, C28864h.m85966L());
    }

    static {
        C28862f c28862f = new C28862f();
        DEFAULT_INSTANCE = c28862f;
        AbstractC3929x.m17830A(C28862f.class, c28862f);
    }

    /* renamed from: I */
    public static a m85943I() {
        return DEFAULT_INSTANCE.m17842l();
    }

    /* renamed from: J */
    public static C28862f m85944J(InputStream inputStream) throws IOException {
        return (C28862f) AbstractC3929x.m17838y(DEFAULT_INSTANCE, inputStream);
    }

    /* renamed from: E */
    public final Map<String, C28864h> m85945E() {
        return m85947G();
    }

    /* renamed from: F */
    public Map<String, C28864h> m85946F() {
        return Collections.unmodifiableMap(m85948H());
    }

    /* renamed from: G */
    public final C3893j0<String, C28864h> m85947G() {
        if (!this.preferences_.m17443j()) {
            this.preferences_ = this.preferences_.m17446p();
        }
        return this.preferences_;
    }

    /* renamed from: H */
    public final C3893j0<String, C28864h> m85948H() {
        return this.preferences_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3929x
    /* renamed from: o */
    public final Object mo17845o(AbstractC3929x.f fVar, Object obj, Object obj2) {
        InterfaceC3930x0 bVar;
        int i14 = C28861e.f107038a[fVar.ordinal()];
        C28861e c28861e = null;
        switch (i14) {
            case 1:
                return new C28862f();
            case 2:
                return new a(c28861e);
            case 3:
                return AbstractC3929x.m17837x(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"preferences_", b.f107039a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3930x0<C28862f> interfaceC3930x0 = PARSER;
                if (interfaceC3930x0 != null) {
                    return interfaceC3930x0;
                }
                synchronized (C28862f.class) {
                    try {
                        bVar = PARSER;
                        if (bVar == null) {
                            bVar = new AbstractC3929x.b(DEFAULT_INSTANCE);
                            PARSER = bVar;
                        }
                    } catch (Throwable th4) {
                        throw th4;
                    }
                }
                return bVar;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
