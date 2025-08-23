package bo3;

import android.util.Base64;
import android.util.JsonWriter;
import androidx.annotation.NonNull;
import com.google.firebase.encoders.EncodingException;
import java.io.IOException;
import java.io.Writer;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import zn3.C88077c;
import zn3.InterfaceC88078d;
import zn3.InterfaceC88079e;
import zn3.InterfaceC88080f;
import zn3.InterfaceC88081g;

/* compiled from: JsonValueObjectEncoderContext.java */
/* renamed from: bo3.e */
/* loaded from: classes10.dex */
public final class C6799e implements InterfaceC88079e, InterfaceC88081g {

    /* renamed from: a */
    public C6799e f35569a = null;

    /* renamed from: b */
    public boolean f35570b = true;

    /* renamed from: c */
    public final JsonWriter f35571c;

    /* renamed from: d */
    public final Map<Class<?>, InterfaceC88078d<?>> f35572d;

    /* renamed from: e */
    public final Map<Class<?>, InterfaceC88080f<?>> f35573e;

    /* renamed from: f */
    public final InterfaceC88078d<Object> f35574f;

    /* renamed from: g */
    public final boolean f35575g;

    public C6799e(@NonNull Writer writer, @NonNull Map<Class<?>, InterfaceC88078d<?>> map, @NonNull Map<Class<?>, InterfaceC88080f<?>> map2, InterfaceC88078d<Object> interfaceC88078d, boolean z14) {
        this.f35571c = new JsonWriter(writer);
        this.f35572d = map;
        this.f35573e = map2;
        this.f35574f = interfaceC88078d;
        this.f35575g = z14;
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: a */
    public InterfaceC88079e mo29344a(@NonNull C88077c c88077c, Object obj) throws IOException {
        return m29359p(c88077c.m277195b(), obj);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: b */
    public InterfaceC88079e mo29345b(@NonNull C88077c c88077c, double d14) throws IOException {
        return m29356m(c88077c.m277195b(), d14);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: c */
    public InterfaceC88079e mo29346c(@NonNull C88077c c88077c, int i14) throws IOException {
        return m29357n(c88077c.m277195b(), i14);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: d */
    public InterfaceC88079e mo29347d(@NonNull C88077c c88077c, long j14) throws IOException {
        return m29358o(c88077c.m277195b(), j14);
    }

    @Override // zn3.InterfaceC88079e
    @NonNull
    /* renamed from: e */
    public InterfaceC88079e mo29348e(@NonNull C88077c c88077c, boolean z14) throws IOException {
        return m29360q(c88077c.m277195b(), z14);
    }

    @NonNull
    /* renamed from: h */
    public C6799e m29351h(double d14) throws IOException {
        m29368y();
        this.f35571c.value(d14);
        return this;
    }

    @NonNull
    /* renamed from: i */
    public C6799e m29352i(int i14) throws IOException {
        m29368y();
        this.f35571c.value(i14);
        return this;
    }

    @NonNull
    /* renamed from: j */
    public C6799e m29353j(long j14) throws IOException {
        m29368y();
        this.f35571c.value(j14);
        return this;
    }

    @NonNull
    /* renamed from: k */
    public C6799e m29354k(Object obj, boolean z14) throws IOException {
        if (z14 && m29363t(obj)) {
            throw new EncodingException(String.format("%s cannot be encoded inline", obj == null ? null : obj.getClass()));
        }
        if (obj == null) {
            this.f35571c.nullValue();
            return this;
        }
        if (obj instanceof Number) {
            this.f35571c.value((Number) obj);
            return this;
        }
        int i14 = 0;
        if (!obj.getClass().isArray()) {
            if (obj instanceof Collection) {
                this.f35571c.beginArray();
                Iterator it = ((Collection) obj).iterator();
                while (it.hasNext()) {
                    m29354k(it.next(), false);
                }
                this.f35571c.endArray();
                return this;
            }
            if (obj instanceof Map) {
                this.f35571c.beginObject();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    Object key = entry.getKey();
                    try {
                        m29359p((String) key, entry.getValue());
                    } catch (ClassCastException e14) {
                        throw new EncodingException(String.format("Only String keys are currently supported in maps, got %s of type %s instead.", key, key.getClass()), e14);
                    }
                }
                this.f35571c.endObject();
                return this;
            }
            InterfaceC88078d<?> interfaceC88078d = this.f35572d.get(obj.getClass());
            if (interfaceC88078d != null) {
                return m29365v(interfaceC88078d, obj, z14);
            }
            InterfaceC88080f<?> interfaceC88080f = this.f35573e.get(obj.getClass());
            if (interfaceC88080f != null) {
                interfaceC88080f.mo29328a(obj, this);
                return this;
            }
            if (!(obj instanceof Enum)) {
                return m29365v(this.f35574f, obj, z14);
            }
            if (obj instanceof InterfaceC6800f) {
                m29352i(((InterfaceC6800f) obj).getNumber());
                return this;
            }
            mo29349f(((Enum) obj).name());
            return this;
        }
        if (obj instanceof byte[]) {
            return m29362s((byte[]) obj);
        }
        this.f35571c.beginArray();
        if (obj instanceof int[]) {
            int length = ((int[]) obj).length;
            while (i14 < length) {
                this.f35571c.value(r6[i14]);
                i14++;
            }
        } else if (obj instanceof long[]) {
            long[] jArr = (long[]) obj;
            int length2 = jArr.length;
            while (i14 < length2) {
                m29353j(jArr[i14]);
                i14++;
            }
        } else if (obj instanceof double[]) {
            double[] dArr = (double[]) obj;
            int length3 = dArr.length;
            while (i14 < length3) {
                this.f35571c.value(dArr[i14]);
                i14++;
            }
        } else if (obj instanceof boolean[]) {
            boolean[] zArr = (boolean[]) obj;
            int length4 = zArr.length;
            while (i14 < length4) {
                this.f35571c.value(zArr[i14]);
                i14++;
            }
        } else if (obj instanceof Number[]) {
            for (Number number : (Number[]) obj) {
                m29354k(number, false);
            }
        } else {
            for (Object obj2 : (Object[]) obj) {
                m29354k(obj2, false);
            }
        }
        this.f35571c.endArray();
        return this;
    }

    @Override // zn3.InterfaceC88081g
    @NonNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C6799e mo29349f(String str) throws IOException {
        m29368y();
        this.f35571c.value(str);
        return this;
    }

    @NonNull
    /* renamed from: m */
    public C6799e m29356m(@NonNull String str, double d14) throws IOException {
        m29368y();
        this.f35571c.name(str);
        return m29351h(d14);
    }

    @NonNull
    /* renamed from: n */
    public C6799e m29357n(@NonNull String str, int i14) throws IOException {
        m29368y();
        this.f35571c.name(str);
        return m29352i(i14);
    }

    @NonNull
    /* renamed from: o */
    public C6799e m29358o(@NonNull String str, long j14) throws IOException {
        m29368y();
        this.f35571c.name(str);
        return m29353j(j14);
    }

    @NonNull
    /* renamed from: p */
    public C6799e m29359p(@NonNull String str, Object obj) throws IOException {
        return this.f35575g ? m29367x(str, obj) : m29366w(str, obj);
    }

    @NonNull
    /* renamed from: q */
    public C6799e m29360q(@NonNull String str, boolean z14) throws IOException {
        m29368y();
        this.f35571c.name(str);
        return mo29350g(z14);
    }

    @Override // zn3.InterfaceC88081g
    @NonNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public C6799e mo29350g(boolean z14) throws IOException {
        m29368y();
        this.f35571c.value(z14);
        return this;
    }

    @NonNull
    /* renamed from: s */
    public C6799e m29362s(byte[] bArr) throws IOException {
        m29368y();
        if (bArr == null) {
            this.f35571c.nullValue();
            return this;
        }
        this.f35571c.value(Base64.encodeToString(bArr, 2));
        return this;
    }

    /* renamed from: t */
    public final boolean m29363t(Object obj) {
        return obj == null || obj.getClass().isArray() || (obj instanceof Collection) || (obj instanceof Date) || (obj instanceof Enum) || (obj instanceof Number);
    }

    /* renamed from: u */
    public void m29364u() throws IOException {
        m29368y();
        this.f35571c.flush();
    }

    /* renamed from: v */
    public C6799e m29365v(InterfaceC88078d<Object> interfaceC88078d, Object obj, boolean z14) throws IOException {
        if (!z14) {
            this.f35571c.beginObject();
        }
        interfaceC88078d.mo29328a(obj, this);
        if (!z14) {
            this.f35571c.endObject();
        }
        return this;
    }

    /* renamed from: w */
    public final C6799e m29366w(@NonNull String str, Object obj) throws EncodingException, IOException {
        m29368y();
        this.f35571c.name(str);
        if (obj != null) {
            return m29354k(obj, false);
        }
        this.f35571c.nullValue();
        return this;
    }

    /* renamed from: x */
    public final C6799e m29367x(@NonNull String str, Object obj) throws EncodingException, IOException {
        if (obj == null) {
            return this;
        }
        m29368y();
        this.f35571c.name(str);
        return m29354k(obj, false);
    }

    /* renamed from: y */
    public final void m29368y() throws IOException {
        if (!this.f35570b) {
            throw new IllegalStateException("Parent context used since this context was created. Cannot use this context anymore.");
        }
        C6799e c6799e = this.f35569a;
        if (c6799e != null) {
            c6799e.m29368y();
            this.f35569a.f35570b = false;
            this.f35569a = null;
            this.f35571c.endObject();
        }
    }
}
