package p768y8;

import androidx.annotation.NonNull;
import androidx.work.C4903g0;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.List;
import p567r8.C63848p0;
import p731x8.C81815u;
import p803z8.C86922c;

/* compiled from: StatusRunnable.java */
/* renamed from: y8.w */
/* loaded from: classes12.dex */
public abstract class AbstractRunnableC84974w<T> implements Runnable {

    /* renamed from: d */
    public final C86922c<T> f349929d = C86922c.m272766s();

    /* compiled from: StatusRunnable.java */
    /* renamed from: y8.w$a */
    public class a extends AbstractRunnableC84974w<List<C4903g0>> {

        /* renamed from: e */
        public final /* synthetic */ C63848p0 f349930e;

        /* renamed from: f */
        public final /* synthetic */ String f349931f;

        public a(C63848p0 c63848p0, String str) {
            this.f349930e = c63848p0;
            this.f349931f = str;
        }

        @Override // p768y8.AbstractRunnableC84974w
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public List<C4903g0> mo267247c() {
            return C81815u.f338296z.apply(this.f349930e.m198614y().mo23441f().mo259170g(this.f349931f));
        }
    }

    @NonNull
    /* renamed from: a */
    public static AbstractRunnableC84974w<List<C4903g0>> m267245a(@NonNull C63848p0 c63848p0, @NonNull String str) {
        return new a(c63848p0, str);
    }

    @NonNull
    /* renamed from: b */
    public InterfaceFutureC19207o<T> m267246b() {
        return this.f349929d;
    }

    /* renamed from: c */
    public abstract T mo267247c();

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.f349929d.mo272755o(mo267247c());
        } catch (Throwable th4) {
            this.f349929d.mo272756p(th4);
        }
    }
}
