package p768y8;

import android.annotation.SuppressLint;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4945l;
import androidx.work.InterfaceC4946m;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.C4940a;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.UUID;
import p011a9.InterfaceC0345b;
import p696w8.InterfaceC78976a;
import p731x8.C81815u;
import p731x8.C81818x;
import p731x8.InterfaceC81816v;
import p803z8.C86922c;

/* compiled from: WorkForegroundUpdater.java */
/* renamed from: y8.d0 */
/* loaded from: classes12.dex */
public class C84953d0 implements InterfaceC4946m {

    /* renamed from: d */
    public static final String f349882d = AbstractC4957v.m23600i("WMFgUpdater");

    /* renamed from: a */
    public final InterfaceC0345b f349883a;

    /* renamed from: b */
    public final InterfaceC78976a f349884b;

    /* renamed from: c */
    public final InterfaceC81816v f349885c;

    /* compiled from: WorkForegroundUpdater.java */
    /* renamed from: y8.d0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ C86922c f349886d;

        /* renamed from: e */
        public final /* synthetic */ UUID f349887e;

        /* renamed from: f */
        public final /* synthetic */ C4945l f349888f;

        /* renamed from: g */
        public final /* synthetic */ Context f349889g;

        public a(C86922c c86922c, UUID uuid, C4945l c4945l, Context context) {
            this.f349886d = c86922c;
            this.f349887e = uuid;
            this.f349888f = c4945l;
            this.f349889g = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.f349886d.isCancelled()) {
                    String string = this.f349887e.toString();
                    C81815u c81815uMo259184u = C84953d0.this.f349885c.mo259184u(string);
                    if (c81815uMo259184u == null || c81815uMo259184u.state.m23404b()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    C84953d0.this.f349884b.mo198631a(string, this.f349888f);
                    this.f349889g.startService(C4940a.m23554d(this.f349889g, C81818x.m259199a(c81815uMo259184u), this.f349888f));
                }
                this.f349886d.mo272755o(null);
            } catch (Throwable th4) {
                this.f349886d.mo272756p(th4);
            }
        }
    }

    @SuppressLint({"LambdaLast"})
    public C84953d0(@NonNull WorkDatabase workDatabase, @NonNull InterfaceC78976a interfaceC78976a, @NonNull InterfaceC0345b interfaceC0345b) {
        this.f349884b = interfaceC78976a;
        this.f349883a = interfaceC0345b;
        this.f349885c = workDatabase.mo23441f();
    }

    @Override // androidx.work.InterfaceC4946m
    @NonNull
    /* renamed from: a */
    public InterfaceFutureC19207o<Void> mo23585a(@NonNull Context context, @NonNull UUID uuid, @NonNull C4945l c4945l) {
        C86922c c86922cM272766s = C86922c.m272766s();
        this.f349883a.m953b(new a(c86922cM272766s, uuid, c4945l, context));
        return c86922cM272766s;
    }
}
