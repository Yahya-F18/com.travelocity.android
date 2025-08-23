package ok3;

import androidx.annotation.NonNull;
import java.util.List;
import ok3.C57851k;

/* compiled from: LogRequest.java */
/* renamed from: ok3.u */
/* loaded from: classes10.dex */
public abstract class AbstractC57861u {

    /* compiled from: LogRequest.java */
    /* renamed from: ok3.u$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC57861u mo181039a();

        @NonNull
        /* renamed from: b */
        public abstract a mo181040b(AbstractC57855o abstractC57855o);

        @NonNull
        /* renamed from: c */
        public abstract a mo181041c(List<AbstractC57860t> list);

        @NonNull
        /* renamed from: d */
        public abstract a mo181042d(Integer num);

        @NonNull
        /* renamed from: e */
        public abstract a mo181043e(String str);

        @NonNull
        /* renamed from: f */
        public abstract a mo181044f(EnumC57864x enumC57864x);

        @NonNull
        /* renamed from: g */
        public abstract a mo181045g(long j14);

        @NonNull
        /* renamed from: h */
        public abstract a mo181046h(long j14);

        @NonNull
        /* renamed from: i */
        public a m181064i(int i14) {
            return mo181042d(Integer.valueOf(i14));
        }

        @NonNull
        /* renamed from: j */
        public a m181065j(@NonNull String str) {
            return mo181043e(str);
        }
    }

    @NonNull
    /* renamed from: a */
    public static a m181063a() {
        return new C57851k.b();
    }

    /* renamed from: b */
    public abstract AbstractC57855o mo181032b();

    /* renamed from: c */
    public abstract List<AbstractC57860t> mo181033c();

    /* renamed from: d */
    public abstract Integer mo181034d();

    /* renamed from: e */
    public abstract String mo181035e();

    /* renamed from: f */
    public abstract EnumC57864x mo181036f();

    /* renamed from: g */
    public abstract long mo181037g();

    /* renamed from: h */
    public abstract long mo181038h();
}
