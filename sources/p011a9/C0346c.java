package p011a9;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import java.util.concurrent.Executor;
import p768y8.C84972u;
import xv3.AbstractC84087k0;
import xv3.C84124t1;

/* compiled from: WorkManagerTaskExecutor.java */
/* renamed from: a9.c */
/* loaded from: classes12.dex */
public class C0346c implements InterfaceC0345b {

    /* renamed from: a */
    public final C84972u f1604a;

    /* renamed from: b */
    public final AbstractC84087k0 f1605b;

    /* renamed from: c */
    public final Handler f1606c = new Handler(Looper.getMainLooper());

    /* renamed from: d */
    public final Executor f1607d = new a();

    /* compiled from: WorkManagerTaskExecutor.java */
    /* renamed from: a9.c$a */
    public class a implements Executor {
        public a() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            C0346c.this.f1606c.post(runnable);
        }
    }

    public C0346c(@NonNull Executor executor) {
        C84972u c84972u = new C84972u(executor);
        this.f1604a = c84972u;
        this.f1605b = C84124t1.m264745a(c84972u);
    }

    @Override // p011a9.InterfaceC0345b
    @NonNull
    /* renamed from: a */
    public AbstractC84087k0 mo952a() {
        return this.f1605b;
    }

    @Override // p011a9.InterfaceC0345b
    @NonNull
    /* renamed from: c */
    public Executor mo954c() {
        return this.f1607d;
    }

    @Override // p011a9.InterfaceC0345b
    @NonNull
    /* renamed from: e, reason: merged with bridge method [inline-methods] */
    public C84972u mo955d() {
        return this.f1604a;
    }
}
