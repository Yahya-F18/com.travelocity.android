package ce0;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import xe0.C82587k;

/* compiled from: Option.java */
/* renamed from: ce0.f */
/* loaded from: classes17.dex */
public final class C8014f<T> {

    /* renamed from: e */
    public static final b<Object> f41268e = new a();

    /* renamed from: a */
    public final T f41269a;

    /* renamed from: b */
    public final b<T> f41270b;

    /* renamed from: c */
    public final String f41271c;

    /* renamed from: d */
    public volatile byte[] f41272d;

    /* compiled from: Option.java */
    /* renamed from: ce0.f$b */
    public interface b<T> {
        /* renamed from: a */
        void mo33018a(@NonNull byte[] bArr, @NonNull T t14, @NonNull MessageDigest messageDigest);
    }

    public C8014f(@NonNull String str, T t14, @NonNull b<T> bVar) {
        this.f41271c = C82587k.m260874b(str);
        this.f41269a = t14;
        this.f41270b = (b) C82587k.m260876d(bVar);
    }

    @NonNull
    /* renamed from: a */
    public static <T> C8014f<T> m33011a(@NonNull String str, T t14, @NonNull b<T> bVar) {
        return new C8014f<>(str, t14, bVar);
    }

    @NonNull
    /* renamed from: b */
    public static <T> b<T> m33012b() {
        return (b<T>) f41268e;
    }

    @NonNull
    /* renamed from: e */
    public static <T> C8014f<T> m33013e(@NonNull String str) {
        return new C8014f<>(str, null, m33012b());
    }

    @NonNull
    /* renamed from: f */
    public static <T> C8014f<T> m33014f(@NonNull String str, @NonNull T t14) {
        return new C8014f<>(str, t14, m33012b());
    }

    /* renamed from: c */
    public T m33015c() {
        return this.f41269a;
    }

    @NonNull
    /* renamed from: d */
    public final byte[] m33016d() {
        if (this.f41272d == null) {
            this.f41272d = this.f41271c.getBytes(InterfaceC8013e.f41267a);
        }
        return this.f41272d;
    }

    public boolean equals(Object obj) {
        if (obj instanceof C8014f) {
            return this.f41271c.equals(((C8014f) obj).f41271c);
        }
        return false;
    }

    /* renamed from: g */
    public void m33017g(@NonNull T t14, @NonNull MessageDigest messageDigest) {
        this.f41270b.mo33018a(m33016d(), t14, messageDigest);
    }

    public int hashCode() {
        return this.f41271c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.f41271c + "'}";
    }

    /* compiled from: Option.java */
    /* renamed from: ce0.f$a */
    public class a implements b<Object> {
        @Override // ce0.C8014f.b
        /* renamed from: a */
        public void mo33018a(@NonNull byte[] bArr, @NonNull Object obj, @NonNull MessageDigest messageDigest) {
        }
    }
}
