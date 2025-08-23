package p260g4;

import androidx.datastore.preferences.protobuf.AbstractC3865a;
import androidx.datastore.preferences.protobuf.AbstractC3929x;
import androidx.datastore.preferences.protobuf.C3933z;
import androidx.datastore.preferences.protobuf.InterfaceC3914q0;
import androidx.datastore.preferences.protobuf.InterfaceC3930x0;
import java.util.List;

/* compiled from: PreferencesProto.java */
/* renamed from: g4.g */
/* loaded from: classes.dex */
public final class C28863g extends AbstractC3929x<C28863g, a> implements InterfaceC3914q0 {
    private static final C28863g DEFAULT_INSTANCE;
    private static volatile InterfaceC3930x0<C28863g> PARSER = null;
    public static final int STRINGS_FIELD_NUMBER = 1;
    private C3933z.i<String> strings_ = AbstractC3929x.m17832p();

    /* compiled from: PreferencesProto.java */
    /* renamed from: g4.g$a */
    public static final class a extends AbstractC3929x.a<C28863g, a> implements InterfaceC3914q0 {
        public /* synthetic */ a(C28861e c28861e) {
            this();
        }

        /* renamed from: p */
        public a m85957p(Iterable<String> iterable) {
            m17852k();
            ((C28863g) this.f21807e).m85954E(iterable);
            return this;
        }

        public a() {
            super(C28863g.DEFAULT_INSTANCE);
        }
    }

    static {
        C28863g c28863g = new C28863g();
        DEFAULT_INSTANCE = c28863g;
        AbstractC3929x.m17830A(C28863g.class, c28863g);
    }

    /* renamed from: G */
    public static C28863g m85952G() {
        return DEFAULT_INSTANCE;
    }

    /* renamed from: I */
    public static a m85953I() {
        return DEFAULT_INSTANCE.m17842l();
    }

    /* renamed from: E */
    public final void m85954E(Iterable<String> iterable) {
        m85955F();
        AbstractC3865a.m17067c(iterable, this.strings_);
    }

    /* renamed from: F */
    public final void m85955F() {
        if (this.strings_.mo17102g()) {
            return;
        }
        this.strings_ = AbstractC3929x.m17836v(this.strings_);
    }

    /* renamed from: H */
    public List<String> m85956H() {
        return this.strings_;
    }

    @Override // androidx.datastore.preferences.protobuf.AbstractC3929x
    /* renamed from: o */
    public final Object mo17845o(AbstractC3929x.f fVar, Object obj, Object obj2) {
        InterfaceC3930x0 bVar;
        int i14 = C28861e.f107038a[fVar.ordinal()];
        C28861e c28861e = null;
        switch (i14) {
            case 1:
                return new C28863g();
            case 2:
                return new a(c28861e);
            case 3:
                return AbstractC3929x.m17837x(DEFAULT_INSTANCE, "\u0001\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001a", new Object[]{"strings_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                InterfaceC3930x0<C28863g> interfaceC3930x0 = PARSER;
                if (interfaceC3930x0 != null) {
                    return interfaceC3930x0;
                }
                synchronized (C28863g.class) {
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
