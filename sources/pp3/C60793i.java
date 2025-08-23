package pp3;

import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.EnumC19442t;
import com.google.gson.InterfaceC19443u;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: NumberTypeAdapter.java */
/* renamed from: pp3.i */
/* loaded from: classes10.dex */
public final class C60793i extends AbstractC19444v<Number> {

    /* renamed from: b */
    public static final InterfaceC19445w f241911b = m189890b(EnumC19442t.f64303e);

    /* renamed from: a */
    public final InterfaceC19443u f241912a;

    /* compiled from: NumberTypeAdapter.java */
    /* renamed from: pp3.i$a */
    public class a implements InterfaceC19445w {
        public a() {
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            if (c73923a.getRawType() == Number.class) {
                return C60793i.this;
            }
            return null;
        }
    }

    /* compiled from: NumberTypeAdapter.java */
    /* renamed from: pp3.i$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f241914a;

        static {
            int[] iArr = new int[EnumC76132b.values().length];
            f241914a = iArr;
            try {
                iArr[EnumC76132b.NULL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f241914a[EnumC76132b.NUMBER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f241914a[EnumC76132b.STRING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C60793i(InterfaceC19443u interfaceC19443u) {
        this.f241912a = interfaceC19443u;
    }

    /* renamed from: a */
    public static InterfaceC19445w m189889a(InterfaceC19443u interfaceC19443u) {
        return interfaceC19443u == EnumC19442t.f64303e ? f241911b : m189890b(interfaceC19443u);
    }

    /* renamed from: b */
    public static InterfaceC19445w m189890b(InterfaceC19443u interfaceC19443u) {
        return new C60793i(interfaceC19443u).new a();
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public Number read(C76131a c76131a) throws IOException {
        EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
        int i14 = b.f241914a[enumC76132bMo189855I.ordinal()];
        if (i14 == 1) {
            c76131a.mo189867y();
            return null;
        }
        if (i14 == 2 || i14 == 3) {
            return this.f241912a.mo53986a(c76131a);
        }
        throw new JsonSyntaxException("Expecting number, got: " + enumC76132bMo189855I + "; at path " + c76131a.getPath());
    }

    @Override // com.google.gson.AbstractC19444v
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public void write(C76133c c76133c, Number number) throws IOException {
        c76133c.mo189877l0(number);
    }
}
