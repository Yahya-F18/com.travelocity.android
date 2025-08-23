package p769y9;

import android.view.animation.Interpolator;
import androidx.annotation.NonNull;
import com.airbnb.lottie.C8608c;
import java.util.ArrayList;
import java.util.List;
import p341ja.C36308a;
import p341ja.C36310c;

/* compiled from: BaseKeyframeAnimation.java */
/* renamed from: y9.a */
/* loaded from: classes12.dex */
public abstract class AbstractC85093a<K, A> {

    /* renamed from: c */
    public final d<K> f350325c;

    /* renamed from: e */
    public C36310c<A> f350327e;

    /* renamed from: a */
    public final List<b> f350323a = new ArrayList(1);

    /* renamed from: b */
    public boolean f350324b = false;

    /* renamed from: d */
    public float f350326d = 0.0f;

    /* renamed from: f */
    public A f350328f = null;

    /* renamed from: g */
    public float f350329g = -1.0f;

    /* renamed from: h */
    public float f350330h = -1.0f;

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: y9.a$b */
    public interface b {
        /* renamed from: f */
        void mo71954f();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: y9.a$c */
    public static final class c<T> implements d<T> {
        public c() {
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: a */
        public C36308a<T> mo267559a() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: b */
        public float mo267560b() {
            return 0.0f;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: c */
        public boolean mo267561c(float f14) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: d */
        public boolean mo267562d(float f14) {
            return false;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: e */
        public float mo267563e() {
            return 1.0f;
        }

        @Override // p769y9.AbstractC85093a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: y9.a$d */
    public interface d<T> {
        /* renamed from: a */
        C36308a<T> mo267559a();

        /* renamed from: b */
        float mo267560b();

        /* renamed from: c */
        boolean mo267561c(float f14);

        /* renamed from: d */
        boolean mo267562d(float f14);

        /* renamed from: e */
        float mo267563e();

        boolean isEmpty();
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: y9.a$e */
    public static final class e<T> implements d<T> {

        /* renamed from: a */
        public final List<? extends C36308a<T>> f350331a;

        /* renamed from: c */
        public C36308a<T> f350333c = null;

        /* renamed from: d */
        public float f350334d = -1.0f;

        /* renamed from: b */
        @NonNull
        public C36308a<T> f350332b = m267564f(0.0f);

        public e(List<? extends C36308a<T>> list) {
            this.f350331a = list;
        }

        @Override // p769y9.AbstractC85093a.d
        @NonNull
        /* renamed from: a */
        public C36308a<T> mo267559a() {
            return this.f350332b;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: b */
        public float mo267560b() {
            return this.f350331a.get(0).m108589f();
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: c */
        public boolean mo267561c(float f14) {
            C36308a<T> c36308a = this.f350333c;
            C36308a<T> c36308a2 = this.f350332b;
            if (c36308a == c36308a2 && this.f350334d == f14) {
                return true;
            }
            this.f350333c = c36308a2;
            this.f350334d = f14;
            return false;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: d */
        public boolean mo267562d(float f14) {
            if (this.f350332b.m108584a(f14)) {
                return !this.f350332b.m108592i();
            }
            this.f350332b = m267564f(f14);
            return true;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: e */
        public float mo267563e() {
            return this.f350331a.get(r1.size() - 1).m108586c();
        }

        /* renamed from: f */
        public final C36308a<T> m267564f(float f14) {
            List<? extends C36308a<T>> list = this.f350331a;
            C36308a<T> c36308a = list.get(list.size() - 1);
            if (f14 >= c36308a.m108589f()) {
                return c36308a;
            }
            for (int size = this.f350331a.size() - 2; size >= 1; size--) {
                C36308a<T> c36308a2 = this.f350331a.get(size);
                if (this.f350332b != c36308a2 && c36308a2.m108584a(f14)) {
                    return c36308a2;
                }
            }
            return this.f350331a.get(0);
        }

        @Override // p769y9.AbstractC85093a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* compiled from: BaseKeyframeAnimation.java */
    /* renamed from: y9.a$f */
    public static final class f<T> implements d<T> {

        /* renamed from: a */
        @NonNull
        public final C36308a<T> f350335a;

        /* renamed from: b */
        public float f350336b = -1.0f;

        public f(List<? extends C36308a<T>> list) {
            this.f350335a = list.get(0);
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: a */
        public C36308a<T> mo267559a() {
            return this.f350335a;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: b */
        public float mo267560b() {
            return this.f350335a.m108589f();
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: c */
        public boolean mo267561c(float f14) {
            if (this.f350336b == f14) {
                return true;
            }
            this.f350336b = f14;
            return false;
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: d */
        public boolean mo267562d(float f14) {
            return !this.f350335a.m108592i();
        }

        @Override // p769y9.AbstractC85093a.d
        /* renamed from: e */
        public float mo267563e() {
            return this.f350335a.m108586c();
        }

        @Override // p769y9.AbstractC85093a.d
        public boolean isEmpty() {
            return false;
        }
    }

    public AbstractC85093a(List<? extends C36308a<K>> list) {
        this.f350325c = m267544o(list);
    }

    /* renamed from: o */
    public static <T> d<T> m267544o(List<? extends C36308a<T>> list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    /* renamed from: a */
    public void m267545a(b bVar) {
        this.f350323a.add(bVar);
    }

    /* renamed from: b */
    public C36308a<K> m267546b() {
        C8608c.m34835a("BaseKeyframeAnimation#getCurrentKeyframe");
        C36308a<K> c36308aMo267559a = this.f350325c.mo267559a();
        C8608c.m34836b("BaseKeyframeAnimation#getCurrentKeyframe");
        return c36308aMo267559a;
    }

    /* renamed from: c */
    public float mo267547c() {
        if (this.f350330h == -1.0f) {
            this.f350330h = this.f350325c.mo267563e();
        }
        return this.f350330h;
    }

    /* renamed from: d */
    public float m267548d() {
        C36308a<K> c36308aM267546b = m267546b();
        if (c36308aM267546b == null || c36308aM267546b.m108592i()) {
            return 0.0f;
        }
        return c36308aM267546b.f139358d.getInterpolation(m267549e());
    }

    /* renamed from: e */
    public float m267549e() {
        if (this.f350324b) {
            return 0.0f;
        }
        C36308a<K> c36308aM267546b = m267546b();
        if (c36308aM267546b.m108592i()) {
            return 0.0f;
        }
        return (this.f350326d - c36308aM267546b.m108589f()) / (c36308aM267546b.m108586c() - c36308aM267546b.m108589f());
    }

    /* renamed from: f */
    public float m267550f() {
        return this.f350326d;
    }

    /* renamed from: g */
    public final float m267551g() {
        if (this.f350329g == -1.0f) {
            this.f350329g = this.f350325c.mo267560b();
        }
        return this.f350329g;
    }

    /* renamed from: h */
    public A mo267552h() {
        float fM267549e = m267549e();
        if (this.f350327e == null && this.f350325c.mo267561c(fM267549e)) {
            return this.f350328f;
        }
        C36308a<K> c36308aM267546b = m267546b();
        Interpolator interpolator = c36308aM267546b.f139359e;
        A aMo267553i = (interpolator == null || c36308aM267546b.f139360f == null) ? mo267553i(c36308aM267546b, m267548d()) : mo267554j(c36308aM267546b, fM267549e, interpolator.getInterpolation(fM267549e), c36308aM267546b.f139360f.getInterpolation(fM267549e));
        this.f350328f = aMo267553i;
        return aMo267553i;
    }

    /* renamed from: i */
    public abstract A mo267553i(C36308a<K> c36308a, float f14);

    /* renamed from: j */
    public A mo267554j(C36308a<K> c36308a, float f14, float f15, float f16) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* renamed from: k */
    public void mo267555k() {
        for (int i14 = 0; i14 < this.f350323a.size(); i14++) {
            this.f350323a.get(i14).mo71954f();
        }
    }

    /* renamed from: l */
    public void m267556l() {
        this.f350324b = true;
    }

    /* renamed from: m */
    public void mo267557m(float f14) {
        if (this.f350325c.isEmpty()) {
            return;
        }
        if (f14 < m267551g()) {
            f14 = m267551g();
        } else if (f14 > mo267547c()) {
            f14 = mo267547c();
        }
        if (f14 == this.f350326d) {
            return;
        }
        this.f350326d = f14;
        if (this.f350325c.mo267562d(f14)) {
            mo267555k();
        }
    }

    /* renamed from: n */
    public void m267558n(C36310c<A> c36310c) {
        C36310c<A> c36310c2 = this.f350327e;
        if (c36310c2 != null) {
            c36310c2.m108603c(null);
        }
        this.f350327e = c36310c;
        if (c36310c != null) {
            c36310c.m108603c(this);
        }
    }
}
