package vs3;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Callable;
import us3.C76431a;
import vs3.C78305b;
import ws3.AbstractC80857y;

/* compiled from: AndroidSchedulers.java */
/* renamed from: vs3.b */
/* loaded from: classes11.dex */
public final class C78305b {

    /* renamed from: a */
    public static final AbstractC80857y f320762a = C76431a.m239475d(new Callable() { // from class: vs3.a
        @Override // java.util.concurrent.Callable
        public final Object call() {
            return C78305b.a.f320763a;
        }
    });

    /* compiled from: AndroidSchedulers.java */
    /* renamed from: vs3.b$a */
    public static final class a {

        /* renamed from: a */
        public static final AbstractC80857y f320763a = new C78306c(new Handler(Looper.getMainLooper()), true);
    }

    /* renamed from: b */
    public static AbstractC80857y m245982b() {
        return C76431a.m239476e(f320762a);
    }
}
