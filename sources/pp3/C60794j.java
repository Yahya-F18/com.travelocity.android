package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.EnumC19442t;
import com.google.gson.InterfaceC19443u;
import com.google.gson.InterfaceC19445w;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import op3.C58191h;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: ObjectTypeAdapter.java */
/* renamed from: pp3.j */
/* loaded from: classes10.dex */
public final class C60794j extends AbstractC19444v<Object> {

    /* renamed from: c */
    public static final InterfaceC19445w f241915c = m189894b(EnumC19442t.f64302d);

    /* renamed from: a */
    public final C19427e f241916a;

    /* renamed from: b */
    public final InterfaceC19443u f241917b;

    /* compiled from: ObjectTypeAdapter.java */
    /* renamed from: pp3.j$a */
    public class a implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC19443u f241918d;

        public a(InterfaceC19443u interfaceC19443u) {
            this.f241918d = interfaceC19443u;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            a aVar = null;
            if (c73923a.getRawType() == Object.class) {
                return new C60794j(c19427e, this.f241918d, aVar);
            }
            return null;
        }
    }

    /* compiled from: ObjectTypeAdapter.java */
    /* renamed from: pp3.j$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f241919a;

        static {
            int[] iArr = new int[EnumC76132b.values().length];
            f241919a = iArr;
            try {
                iArr[EnumC76132b.BEGIN_ARRAY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f241919a[EnumC76132b.BEGIN_OBJECT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f241919a[EnumC76132b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f241919a[EnumC76132b.NUMBER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f241919a[EnumC76132b.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f241919a[EnumC76132b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public /* synthetic */ C60794j(C19427e c19427e, InterfaceC19443u interfaceC19443u, a aVar) {
        this(c19427e, interfaceC19443u);
    }

    /* renamed from: a */
    public static InterfaceC19445w m189893a(InterfaceC19443u interfaceC19443u) {
        return interfaceC19443u == EnumC19442t.f64302d ? f241915c : m189894b(interfaceC19443u);
    }

    /* renamed from: b */
    private static InterfaceC19445w m189894b(InterfaceC19443u interfaceC19443u) {
        return new a(interfaceC19443u);
    }

    /* renamed from: c */
    public final Object m189895c(C76131a c76131a, EnumC76132b enumC76132b) throws IOException {
        int i14 = b.f241919a[enumC76132b.ordinal()];
        if (i14 == 3) {
            return c76131a.nextString();
        }
        if (i14 == 4) {
            return this.f241917b.mo53986a(c76131a);
        }
        if (i14 == 5) {
            return Boolean.valueOf(c76131a.nextBoolean());
        }
        if (i14 == 6) {
            c76131a.mo189867y();
            return null;
        }
        throw new IllegalStateException("Unexpected token: " + enumC76132b);
    }

    /* renamed from: d */
    public final Object m189896d(C76131a c76131a, EnumC76132b enumC76132b) throws IOException {
        int i14 = b.f241919a[enumC76132b.ordinal()];
        if (i14 == 1) {
            c76131a.mo189856a();
            return new ArrayList();
        }
        if (i14 != 2) {
            return null;
        }
        c76131a.mo189857b();
        return new C58191h();
    }

    @Override // com.google.gson.AbstractC19444v
    public Object read(C76131a c76131a) throws IOException {
        EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
        Object objM189896d = m189896d(c76131a, enumC76132bMo189855I);
        if (objM189896d == null) {
            return m189895c(c76131a, enumC76132bMo189855I);
        }
        ArrayDeque arrayDeque = new ArrayDeque();
        while (true) {
            if (c76131a.hasNext()) {
                String strNextName = objM189896d instanceof Map ? c76131a.nextName() : null;
                EnumC76132b enumC76132bMo189855I2 = c76131a.mo189855I();
                Object objM189896d2 = m189896d(c76131a, enumC76132bMo189855I2);
                boolean z14 = objM189896d2 != null;
                if (objM189896d2 == null) {
                    objM189896d2 = m189895c(c76131a, enumC76132bMo189855I2);
                }
                if (objM189896d instanceof List) {
                    ((List) objM189896d).add(objM189896d2);
                } else {
                    ((Map) objM189896d).put(strNextName, objM189896d2);
                }
                if (z14) {
                    arrayDeque.addLast(objM189896d);
                    objM189896d = objM189896d2;
                }
            } else {
                if (objM189896d instanceof List) {
                    c76131a.mo189858f();
                } else {
                    c76131a.mo189859g();
                }
                if (arrayDeque.isEmpty()) {
                    return objM189896d;
                }
                objM189896d = arrayDeque.removeLast();
            }
        }
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(C76133c c76133c, Object obj) throws IOException {
        if (obj == null) {
            c76133c.mo189884x();
            return;
        }
        AbstractC19444v abstractC19444vM53911q = this.f241916a.m53911q(obj.getClass());
        if (!(abstractC19444vM53911q instanceof C60794j)) {
            abstractC19444vM53911q.write(c76133c, obj);
        } else {
            c76133c.mo189872d();
            c76133c.mo189874g();
        }
    }

    public C60794j(C19427e c19427e, InterfaceC19443u interfaceC19443u) {
        this.f241916a = c19427e;
        this.f241917b = interfaceC19443u;
    }
}
