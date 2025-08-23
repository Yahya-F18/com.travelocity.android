package p376ka;

import com.android.volley.VolleyError;
import p376ka.InterfaceC38980a;

/* compiled from: Response.java */
/* renamed from: ka.k */
/* loaded from: classes12.dex */
public class C38990k<T> {

    /* renamed from: a */
    public final T f151108a;

    /* renamed from: b */
    public final InterfaceC38980a.a f151109b;

    /* renamed from: c */
    public final VolleyError f151110c;

    /* renamed from: d */
    public boolean f151111d;

    /* compiled from: Response.java */
    /* renamed from: ka.k$a */
    public interface a {
        void onErrorResponse(VolleyError volleyError);
    }

    /* compiled from: Response.java */
    /* renamed from: ka.k$b */
    public interface b<T> {
        void onResponse(T t14);
    }

    public C38990k(T t14, InterfaceC38980a.a aVar) {
        this.f151111d = false;
        this.f151108a = t14;
        this.f151109b = aVar;
        this.f151110c = null;
    }

    /* renamed from: a */
    public static <T> C38990k<T> m116487a(VolleyError volleyError) {
        return new C38990k<>(volleyError);
    }

    /* renamed from: c */
    public static <T> C38990k<T> m116488c(T t14, InterfaceC38980a.a aVar) {
        return new C38990k<>(t14, aVar);
    }

    /* renamed from: b */
    public boolean m116489b() {
        return this.f151110c == null;
    }

    public C38990k(VolleyError volleyError) {
        this.f151111d = false;
        this.f151108a = null;
        this.f151109b = null;
        this.f151110c = volleyError;
    }
}
