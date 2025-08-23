package co3;

import androidx.annotation.NonNull;
import co3.InterfaceC8478d;
import com.expedia.p125lx.common.MapConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;
import zn3.InterfaceC88080f;

/* compiled from: ProtobufDataEncoderContext.java */
/* renamed from: co3.f */
/* loaded from: classes10.dex */
public final class C8480f implements InterfaceC88079e {

    /* renamed from: f */
    public static final Charset f43186f = Charset.forName("UTF-8");

    /* renamed from: g */
    public static final C88077c f43187g = C88077c.m277193a(Element.JSON_PROPERTY_KEY).m277198b(C8475a.m34467b().m34469c(1).m34468a()).m277197a();

    /* renamed from: h */
    public static final C88077c f43188h = C88077c.m277193a("value").m277198b(C8475a.m34467b().m34469c(2).m34468a()).m277197a();

    /* renamed from: i */
    public static final InterfaceC88078d<Map.Entry<Object, Object>> f43189i = new InterfaceC88078d() { // from class: co3.e
        @Override // zn3.InterfaceC88076b
        /* renamed from: a */
        public final void mo29328a(Object obj, InterfaceC88079e interfaceC88079e) throws IOException {
            C8480f.m34471f((Map.Entry) obj, interfaceC88079e);
        }
    };

    /* renamed from: a */
    public OutputStream f43190a;

    /* renamed from: b */
    public final Map<Class<?>, InterfaceC88078d<?>> f43191b;

    /* renamed from: c */
    public final Map<Class<?>, InterfaceC88080f<?>> f43192c;

    /* renamed from: d */
    public final InterfaceC88078d<Object> f43193d;

    /* renamed from: e */
    public final C8483i f43194e = new C8483i(this);

    /* compiled from: ProtobufDataEncoderContext.java */
    /* renamed from: co3.f$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f43195a;

        static {
            int[] iArr = new int[InterfaceC8478d.a.values().length];
            f43195a = iArr;
            try {
                iArr[InterfaceC8478d.a.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43195a[InterfaceC8478d.a.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43195a[InterfaceC8478d.a.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public C8480f(OutputStream outputStream, Map<Class<?>, InterfaceC88078d<?>> map, Map<Class<?>, InterfaceC88080f<?>> map2, InterfaceC88078d<Object> interfaceC88078d) {
        this.f43190a = outputStream;
        this.f43191b = map;
        this.f43192c = map2;
        this.f43193d = interfaceC88078d;
    }

    /* renamed from: f */
    public static /* synthetic */ void m34471f(Map.Entry entry, InterfaceC88079e interfaceC88079e) throws IOException {
        interfaceC88079e.mo29344a(f43187g, entry.getKey());
        interfaceC88079e.mo29344a(f43188h, entry.getValue());
    }

    /* renamed from: p */
    public static ByteBuffer m34472p(int i14) {
        return ByteBuffer.allocate(i14).order(ByteOrder.LITTLE_ENDIAN);
    }

    /* renamed from: u */
    public static InterfaceC8478d m34473u(C88077c c88077c) {
        InterfaceC8478d interfaceC8478d = (InterfaceC8478d) c88077c.m277196c(InterfaceC8478d.class);
        if (interfaceC8478d != null) {
            return interfaceC8478d;
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    /* renamed from: v */
    public static int m34474v(C88077c c88077c) {
        InterfaceC8478d interfaceC8478d = (InterfaceC8478d) c88077c.m277196c(InterfaceC8478d.class);
        if (interfaceC8478d != null) {
            return interfaceC8478d.tag();
        }
        throw new EncodingException("Field has no @Protobuf config");
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: a */
    public InterfaceC88079e mo29344a(@NonNull C88077c c88077c, Object obj) throws IOException {
        return m34483o(c88077c, obj, true);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: b */
    public InterfaceC88079e mo29345b(@NonNull C88077c c88077c, double d14) throws IOException {
        return m34481m(c88077c, d14, true);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public C8480f mo29346c(@NonNull C88077c c88077c, int i14) throws IOException {
        return m34476h(c88077c, i14, true);
    }

    /* renamed from: h */
    public C8480f m34476h(@NonNull C88077c c88077c, int i14, boolean z14) throws IOException {
        if (!z14 || i14 != 0) {
            InterfaceC8478d interfaceC8478dM34473u = m34473u(c88077c);
            int i15 = a.f43195a[interfaceC8478dM34473u.intEncoding().ordinal()];
            if (i15 == 1) {
                m34488w(interfaceC8478dM34473u.tag() << 3);
                m34488w(i14);
                return this;
            }
            if (i15 == 2) {
                m34488w(interfaceC8478dM34473u.tag() << 3);
                m34488w((i14 << 1) ^ (i14 >> 31));
                return this;
            }
            if (i15 == 3) {
                m34488w((interfaceC8478dM34473u.tag() << 3) | 5);
                this.f43190a.write(m34472p(4).putInt(i14).array());
                return this;
            }
        }
        return this;
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public C8480f mo29347d(@NonNull C88077c c88077c, long j14) throws IOException {
        return m34478j(c88077c, j14, true);
    }

    /* renamed from: j */
    public C8480f m34478j(@NonNull C88077c c88077c, long j14, boolean z14) throws IOException {
        if (!z14 || j14 != 0) {
            InterfaceC8478d interfaceC8478dM34473u = m34473u(c88077c);
            int i14 = a.f43195a[interfaceC8478dM34473u.intEncoding().ordinal()];
            if (i14 == 1) {
                m34488w(interfaceC8478dM34473u.tag() << 3);
                m34489x(j14);
                return this;
            }
            if (i14 == 2) {
                m34488w(interfaceC8478dM34473u.tag() << 3);
                m34489x((j14 >> 63) ^ (j14 << 1));
                return this;
            }
            if (i14 == 3) {
                m34488w((interfaceC8478dM34473u.tag() << 3) | 1);
                this.f43190a.write(m34472p(8).putLong(j14).array());
                return this;
            }
        }
        return this;
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public C8480f mo29348e(@NonNull C88077c c88077c, boolean z14) throws IOException {
        return m34480l(c88077c, z14, true);
    }

    /* renamed from: l */
    public C8480f m34480l(@NonNull C88077c c88077c, boolean z14, boolean z15) throws IOException {
        return m34476h(c88077c, z14 ? 1 : 0, z15);
    }

    /* renamed from: m */
    public InterfaceC88079e m34481m(@NonNull C88077c c88077c, double d14, boolean z14) throws IOException {
        if (z14 && d14 == MapConstants.DEFAULT_COORDINATE) {
            return this;
        }
        m34488w((m34474v(c88077c) << 3) | 1);
        this.f43190a.write(m34472p(8).putDouble(d14).array());
        return this;
    }

    /* renamed from: n */
    public InterfaceC88079e m34482n(@NonNull C88077c c88077c, float f14, boolean z14) throws IOException {
        if (z14 && f14 == 0.0f) {
            return this;
        }
        m34488w((m34474v(c88077c) << 3) | 5);
        this.f43190a.write(m34472p(4).putFloat(f14).array());
        return this;
    }

    /* renamed from: o */
    public InterfaceC88079e m34483o(@NonNull C88077c c88077c, Object obj, boolean z14) throws IOException {
        if (obj != null) {
            if (obj instanceof CharSequence) {
                CharSequence charSequence = (CharSequence) obj;
                if (!z14 || charSequence.length() != 0) {
                    m34488w((m34474v(c88077c) << 3) | 2);
                    byte[] bytes = charSequence.toString().getBytes(f43186f);
                    m34488w(bytes.length);
                    this.f43190a.write(bytes);
                    return this;
                }
            } else if (obj instanceof Collection) {
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m34483o(c88077c, it.next(), false);
                }
            } else if (obj instanceof Map) {
                Iterator it4 = ((Map) obj).entrySet().iterator();
                while (it4.hasNext()) {
                    m34485r(f43189i, c88077c, (Map.Entry) it4.next(), false);
                }
            } else {
                if (obj instanceof Double) {
                    return m34481m(c88077c, ((Double) obj).doubleValue(), z14);
                }
                if (obj instanceof Float) {
                    return m34482n(c88077c, ((Float) obj).floatValue(), z14);
                }
                if (obj instanceof Number) {
                    return m34478j(c88077c, ((Number) obj).longValue(), z14);
                }
                if (obj instanceof Boolean) {
                    return m34480l(c88077c, ((Boolean) obj).booleanValue(), z14);
                }
                if (!(obj instanceof byte[])) {
                    InterfaceC88078d<?> interfaceC88078d = this.f43191b.get(obj.getClass());
                    if (interfaceC88078d != null) {
                        return m34485r(interfaceC88078d, c88077c, obj, z14);
                    }
                    InterfaceC88080f<?> interfaceC88080f = this.f43192c.get(obj.getClass());
                    return interfaceC88080f != null ? m34486s(interfaceC88080f, c88077c, obj, z14) : obj instanceof InterfaceC8477c ? mo29346c(c88077c, ((InterfaceC8477c) obj).getNumber()) : obj instanceof Enum ? mo29346c(c88077c, ((Enum) obj).ordinal()) : m34485r(this.f43193d, c88077c, obj, z14);
                }
                byte[] bArr = (byte[]) obj;
                if (!z14 || bArr.length != 0) {
                    m34488w((m34474v(c88077c) << 3) | 2);
                    m34488w(bArr.length);
                    this.f43190a.write(bArr);
                    return this;
                }
            }
        }
        return this;
    }

    /* renamed from: q */
    public final <T> long m34484q(InterfaceC88078d<T> interfaceC88078d, T t14) throws IOException {
        C8476b c8476b = new C8476b();
        try {
            OutputStream outputStream = this.f43190a;
            this.f43190a = c8476b;
            try {
                interfaceC88078d.mo29328a(t14, this);
                this.f43190a = outputStream;
                long jM34470a = c8476b.m34470a();
                c8476b.close();
                return jM34470a;
            } catch (Throwable th4) {
                this.f43190a = outputStream;
                throw th4;
            }
        } catch (Throwable th5) {
            try {
                c8476b.close();
            } catch (Throwable th6) {
                th5.addSuppressed(th6);
            }
            throw th5;
        }
    }

    /* renamed from: r */
    public final <T> C8480f m34485r(InterfaceC88078d<T> interfaceC88078d, C88077c c88077c, T t14, boolean z14) throws IOException {
        long jM34484q = m34484q(interfaceC88078d, t14);
        if (z14 && jM34484q == 0) {
            return this;
        }
        m34488w((m34474v(c88077c) << 3) | 2);
        m34489x(jM34484q);
        interfaceC88078d.mo29328a(t14, this);
        return this;
    }

    /* renamed from: s */
    public final <T> C8480f m34486s(InterfaceC88080f<T> interfaceC88080f, C88077c c88077c, T t14, boolean z14) throws IOException {
        this.f43194e.m34498b(c88077c, z14);
        interfaceC88080f.mo29328a(t14, this.f43194e);
        return this;
    }

    /* renamed from: t */
    public C8480f m34487t(Object obj) throws IOException {
        if (obj == null) {
            return this;
        }
        InterfaceC88078d<?> interfaceC88078d = this.f43191b.get(obj.getClass());
        if (interfaceC88078d != null) {
            interfaceC88078d.mo29328a(obj, this);
            return this;
        }
        throw new EncodingException("No encoder for " + obj.getClass());
    }

    /* renamed from: w */
    public final void m34488w(int i14) throws IOException {
        while ((i14 & (-128)) != 0) {
            this.f43190a.write((i14 & 127) | 128);
            i14 >>>= 7;
        }
        this.f43190a.write(i14 & 127);
    }

    /* renamed from: x */
    public final void m34489x(long j14) throws IOException {
        while (((-128) & j14) != 0) {
            this.f43190a.write((((int) j14) & 127) | 128);
            j14 >>>= 7;
        }
        this.f43190a.write(((int) j14) & 127);
    }
}
