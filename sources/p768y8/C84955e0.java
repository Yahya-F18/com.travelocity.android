package p768y8;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.InterfaceC4895c0;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.InterfaceFutureC19207o;
import java.util.UUID;
import p011a9.InterfaceC0345b;
import p731x8.C81811q;
import p731x8.C81815u;
import p803z8.C86922c;

/* compiled from: WorkProgressUpdater.java */
/* renamed from: y8.e0 */
/* loaded from: classes12.dex */
public class C84955e0 implements InterfaceC4895c0 {

    /* renamed from: c */
    public static final String f349891c = AbstractC4957v.m23600i("WorkProgressUpdater");

    /* renamed from: a */
    public final WorkDatabase f349892a;

    /* renamed from: b */
    public final InterfaceC0345b f349893b;

    /* compiled from: WorkProgressUpdater.java */
    /* renamed from: y8.e0$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ UUID f349894d;

        /* renamed from: e */
        public final /* synthetic */ C4902g f349895e;

        /* renamed from: f */
        public final /* synthetic */ C86922c f349896f;

        public a(UUID uuid, C4902g c4902g, C86922c c86922c) {
            this.f349894d = uuid;
            this.f349895e = c4902g;
            this.f349896f = c86922c;
        }

        @Override // java.lang.Runnable
        public void run() {
            C81815u c81815uMo259184u;
            String string = this.f349894d.toString();
            AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
            String str = C84955e0.f349891c;
            abstractC4957vM23598e.mo23601a(str, "Updating progress for " + this.f349894d + " (" + this.f349895e + ")");
            C84955e0.this.f349892a.beginTransaction();
            try {
                c81815uMo259184u = C84955e0.this.f349892a.mo23441f().mo259184u(string);
            } finally {
                try {
                } finally {
                }
            }
            if (c81815uMo259184u == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (c81815uMo259184u.state == C4903g0.c.RUNNING) {
                C84955e0.this.f349892a.mo23440e().mo259134b(new C81811q(string, this.f349895e));
            } else {
                AbstractC4957v.m23598e().mo23608k(str, "Ignoring setProgressAsync(...). WorkSpec (" + string + ") is not in a RUNNING state.");
            }
            this.f349896f.mo272755o(null);
            C84955e0.this.f349892a.setTransactionSuccessful();
        }
    }

    public C84955e0(@NonNull WorkDatabase workDatabase, @NonNull InterfaceC0345b interfaceC0345b) {
        this.f349892a = workDatabase;
        this.f349893b = interfaceC0345b;
    }

    @Override // androidx.work.InterfaceC4895c0
    @NonNull
    /* renamed from: a */
    public InterfaceFutureC19207o<Void> mo23362a(@NonNull Context context, @NonNull UUID uuid, @NonNull C4902g c4902g) {
        C86922c c86922cM272766s = C86922c.m272766s();
        this.f349893b.m953b(new a(uuid, c4902g, c86922cM272766s));
        return c86922cM272766s;
    }
}
