package androidx.versionedparcelable;

import android.os.Parcelable;
import androidx.collection.C1737a;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p233f8.InterfaceC26513c;

/* loaded from: classes12.dex */
public abstract class VersionedParcel {

    /* renamed from: a */
    public final C1737a<String, Method> f26633a;

    /* renamed from: b */
    public final C1737a<String, Method> f26634b;

    /* renamed from: c */
    public final C1737a<String, Class> f26635c;

    public static class ParcelException extends RuntimeException {
    }

    public VersionedParcel(C1737a<String, Method> c1737a, C1737a<String, Method> c1737a2, C1737a<String, Class> c1737a3) {
        this.f26633a = c1737a;
        this.f26634b = c1737a2;
        this.f26635c = c1737a3;
    }

    /* renamed from: A */
    public abstract void mo23115A(byte[] bArr);

    /* renamed from: B */
    public void m23116B(byte[] bArr, int i14) {
        mo23151w(i14);
        mo23115A(bArr);
    }

    /* renamed from: C */
    public abstract void mo23117C(CharSequence charSequence);

    /* renamed from: D */
    public void m23118D(CharSequence charSequence, int i14) {
        mo23151w(i14);
        mo23117C(charSequence);
    }

    /* renamed from: E */
    public abstract void mo23119E(int i14);

    /* renamed from: F */
    public void m23120F(int i14, int i15) {
        mo23151w(i15);
        mo23119E(i14);
    }

    /* renamed from: G */
    public abstract void mo23121G(Parcelable parcelable);

    /* renamed from: H */
    public void m23122H(Parcelable parcelable, int i14) {
        mo23151w(i14);
        mo23121G(parcelable);
    }

    /* renamed from: I */
    public abstract void mo23123I(String str);

    /* renamed from: J */
    public void m23124J(String str, int i14) {
        mo23151w(i14);
        mo23123I(str);
    }

    /* renamed from: K */
    public <T extends InterfaceC26513c> void m23125K(T t14, VersionedParcel versionedParcel) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            m23133e(t14.getClass()).invoke(null, t14, versionedParcel);
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e14);
        } catch (IllegalAccessException e15) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e15);
        } catch (NoSuchMethodException e16) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e16);
        } catch (InvocationTargetException e17) {
            if (!(e17.getCause() instanceof RuntimeException)) {
                throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e17);
            }
            throw ((RuntimeException) e17.getCause());
        }
    }

    /* renamed from: L */
    public void m23126L(InterfaceC26513c interfaceC26513c) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (interfaceC26513c == null) {
            mo23123I(null);
            return;
        }
        m23128N(interfaceC26513c);
        VersionedParcel versionedParcelMo23130b = mo23130b();
        m23125K(interfaceC26513c, versionedParcelMo23130b);
        versionedParcelMo23130b.mo23129a();
    }

    /* renamed from: M */
    public void m23127M(InterfaceC26513c interfaceC26513c, int i14) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        mo23151w(i14);
        m23126L(interfaceC26513c);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: N */
    public final void m23128N(InterfaceC26513c interfaceC26513c) {
        try {
            mo23123I(m23131c(interfaceC26513c.getClass()).getName());
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException(interfaceC26513c.getClass().getSimpleName() + " does not have a Parcelizer", e14);
        }
    }

    /* renamed from: a */
    public abstract void mo23129a();

    /* renamed from: b */
    public abstract VersionedParcel mo23130b();

    /* renamed from: c */
    public final Class m23131c(Class<? extends InterfaceC26513c> cls) throws ClassNotFoundException {
        Class cls2 = this.f26635c.get(cls.getName());
        if (cls2 != null) {
            return cls2;
        }
        Class<?> cls3 = Class.forName(String.format("%s.%sParcelizer", cls.getPackage().getName(), cls.getSimpleName()), false, cls.getClassLoader());
        this.f26635c.put(cls.getName(), cls3);
        return cls3;
    }

    /* renamed from: d */
    public final Method m23132d(String str) throws IllegalAccessException, NoSuchMethodException, SecurityException, ClassNotFoundException {
        Method method = this.f26633a.get(str);
        if (method != null) {
            return method;
        }
        System.currentTimeMillis();
        Method declaredMethod = Class.forName(str, true, VersionedParcel.class.getClassLoader()).getDeclaredMethod("read", VersionedParcel.class);
        this.f26633a.put(str, declaredMethod);
        return declaredMethod;
    }

    /* renamed from: e */
    public final Method m23133e(Class cls) throws IllegalAccessException, NoSuchMethodException, ClassNotFoundException, SecurityException {
        Method method = this.f26634b.get(cls.getName());
        if (method != null) {
            return method;
        }
        Class clsM23131c = m23131c(cls);
        System.currentTimeMillis();
        Method declaredMethod = clsM23131c.getDeclaredMethod("write", cls, VersionedParcel.class);
        this.f26634b.put(cls.getName(), declaredMethod);
        return declaredMethod;
    }

    /* renamed from: f */
    public boolean m23134f() {
        return false;
    }

    /* renamed from: g */
    public abstract boolean mo23135g();

    /* renamed from: h */
    public boolean m23136h(boolean z14, int i14) {
        return !mo23141m(i14) ? z14 : mo23135g();
    }

    /* renamed from: i */
    public abstract byte[] mo23137i();

    /* renamed from: j */
    public byte[] m23138j(byte[] bArr, int i14) {
        return !mo23141m(i14) ? bArr : mo23137i();
    }

    /* renamed from: k */
    public abstract CharSequence mo23139k();

    /* renamed from: l */
    public CharSequence m23140l(CharSequence charSequence, int i14) {
        return !mo23141m(i14) ? charSequence : mo23139k();
    }

    /* renamed from: m */
    public abstract boolean mo23141m(int i14);

    /* renamed from: n */
    public <T extends InterfaceC26513c> T m23142n(String str, VersionedParcel versionedParcel) {
        try {
            return (T) m23132d(str).invoke(null, versionedParcel);
        } catch (ClassNotFoundException e14) {
            throw new RuntimeException("VersionedParcel encountered ClassNotFoundException", e14);
        } catch (IllegalAccessException e15) {
            throw new RuntimeException("VersionedParcel encountered IllegalAccessException", e15);
        } catch (NoSuchMethodException e16) {
            throw new RuntimeException("VersionedParcel encountered NoSuchMethodException", e16);
        } catch (InvocationTargetException e17) {
            if (e17.getCause() instanceof RuntimeException) {
                throw ((RuntimeException) e17.getCause());
            }
            throw new RuntimeException("VersionedParcel encountered InvocationTargetException", e17);
        }
    }

    /* renamed from: o */
    public abstract int mo23143o();

    /* renamed from: p */
    public int m23144p(int i14, int i15) {
        return !mo23141m(i15) ? i14 : mo23143o();
    }

    /* renamed from: q */
    public abstract <T extends Parcelable> T mo23145q();

    /* renamed from: r */
    public <T extends Parcelable> T m23146r(T t14, int i14) {
        return !mo23141m(i14) ? t14 : (T) mo23145q();
    }

    /* renamed from: s */
    public abstract String mo23147s();

    /* renamed from: t */
    public String m23148t(String str, int i14) {
        return !mo23141m(i14) ? str : mo23147s();
    }

    /* renamed from: u */
    public <T extends InterfaceC26513c> T m23149u() {
        String strMo23147s = mo23147s();
        if (strMo23147s == null) {
            return null;
        }
        return (T) m23142n(strMo23147s, mo23130b());
    }

    /* renamed from: v */
    public <T extends InterfaceC26513c> T m23150v(T t14, int i14) {
        return !mo23141m(i14) ? t14 : (T) m23149u();
    }

    /* renamed from: w */
    public abstract void mo23151w(int i14);

    /* renamed from: y */
    public abstract void mo23153y(boolean z14);

    /* renamed from: z */
    public void m23154z(boolean z14, int i14) {
        mo23151w(i14);
        mo23153y(z14);
    }

    /* renamed from: x */
    public void m23152x(boolean z14, boolean z15) {
    }
}
