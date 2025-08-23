package ce0;

import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import androidx.collection.C1739a1;
import java.security.MessageDigest;
import xe0.C82578b;

/* compiled from: Options.java */
/* renamed from: ce0.g */
/* loaded from: classes17.dex */
public final class C8015g implements InterfaceC8013e {

    /* renamed from: b */
    public final C1737a<C8014f<?>, Object> f41273b = new C82578b();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    public static <T> void m33019g(@NonNull C8014f<T> c8014f, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        c8014f.m33017g(obj, messageDigest);
    }

    @Override // ce0.InterfaceC8013e
    /* renamed from: a */
    public void mo33010a(@NonNull MessageDigest messageDigest) {
        for (int i14 = 0; i14 < this.f41273b.getSize(); i14++) {
            m33019g(this.f41273b.keyAt(i14), this.f41273b.valueAt(i14), messageDigest);
        }
    }

    /* renamed from: c */
    public <T> T m33020c(@NonNull C8014f<T> c8014f) {
        return this.f41273b.containsKey(c8014f) ? (T) this.f41273b.get(c8014f) : c8014f.m33015c();
    }

    /* renamed from: d */
    public void m33021d(@NonNull C8015g c8015g) {
        this.f41273b.putAll((C1739a1<? extends C8014f<?>, ? extends Object>) c8015g.f41273b);
    }

    /* renamed from: e */
    public C8015g m33022e(@NonNull C8014f<?> c8014f) {
        this.f41273b.remove(c8014f);
        return this;
    }

    @Override // ce0.InterfaceC8013e
    public boolean equals(Object obj) {
        if (obj instanceof C8015g) {
            return this.f41273b.equals(((C8015g) obj).f41273b);
        }
        return false;
    }

    @NonNull
    /* renamed from: f */
    public <T> C8015g m33023f(@NonNull C8014f<T> c8014f, @NonNull T t14) {
        this.f41273b.put(c8014f, t14);
        return this;
    }

    @Override // ce0.InterfaceC8013e
    public int hashCode() {
        return this.f41273b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f41273b + '}';
    }
}
