package p768y8;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.InterfaceC4961z;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.List;
import p567r8.C63822c0;
import p567r8.C63848p0;
import p567r8.C63849q;
import p567r8.C63864z;

/* compiled from: EnqueueRunnable.java */
/* renamed from: y8.d */
/* loaded from: classes12.dex */
public class RunnableC84952d implements Runnable {

    /* renamed from: f */
    public static final String f349879f = AbstractC4957v.m23600i("EnqueueRunnable");

    /* renamed from: d */
    public final C63822c0 f349880d;

    /* renamed from: e */
    public final C63849q f349881e;

    public RunnableC84952d(@NonNull C63822c0 c63822c0) {
        this(c63822c0, new C63849q());
    }

    /* renamed from: b */
    public static boolean m267203b(@NonNull C63822c0 c63822c0) {
        boolean zM267204c = m267204c(c63822c0.m198580g(), c63822c0.m198579f(), (String[]) C63822c0.m198574l(c63822c0).toArray(new String[0]), c63822c0.m198577d(), c63822c0.m198575b());
        c63822c0.m198583k();
        return zM267204c;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x0158  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean m267204c(p567r8.C63848p0 r18, @androidx.annotation.NonNull java.util.List<? extends androidx.work.AbstractC4907i0> r19, java.lang.String[] r20, java.lang.String r21, androidx.work.EnumC4943k r22) {
        /*
            Method dump skipped, instructions count: 495
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p768y8.RunnableC84952d.m267204c(r8.p0, java.util.List, java.lang.String[], java.lang.String, androidx.work.k):boolean");
    }

    /* renamed from: e */
    public static boolean m267205e(@NonNull C63822c0 c63822c0) {
        List<C63822c0> listM198578e = c63822c0.m198578e();
        boolean zM267205e = false;
        if (listM198578e != null) {
            for (C63822c0 c63822c02 : listM198578e) {
                if (c63822c02.m198582j()) {
                    AbstractC4957v.m23598e().mo23608k(f349879f, "Already enqueued work ids (" + TextUtils.join(", ", c63822c02.m198576c()) + ")");
                } else {
                    zM267205e |= m267205e(c63822c02);
                }
            }
        }
        return m267203b(c63822c0) | zM267205e;
    }

    /* renamed from: a */
    public boolean m267206a() {
        C63848p0 c63848p0M198580g = this.f349880d.m198580g();
        WorkDatabase workDatabaseM198614y = c63848p0M198580g.m198614y();
        workDatabaseM198614y.beginTransaction();
        try {
            C84954e.m267209a(workDatabaseM198614y, c63848p0M198580g.m198609r(), this.f349880d);
            boolean zM267205e = m267205e(this.f349880d);
            workDatabaseM198614y.setTransactionSuccessful();
            return zM267205e;
        } finally {
            workDatabaseM198614y.endTransaction();
        }
    }

    @NonNull
    /* renamed from: d */
    public InterfaceC4961z m267207d() {
        return this.f349881e;
    }

    /* renamed from: f */
    public void m267208f() {
        C63848p0 c63848p0M198580g = this.f349880d.m198580g();
        C63864z.m198676f(c63848p0M198580g.m198609r(), c63848p0M198580g.m198614y(), c63848p0M198580g.m198612w());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f349880d.m198581h()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + this.f349880d + ")");
            }
            if (m267206a()) {
                C84969r.m267236c(this.f349880d.m198580g().m198608q(), RescheduleReceiver.class, true);
                m267208f();
            }
            this.f349881e.m198618a(InterfaceC4961z.f27067a);
        } catch (Throwable th4) {
            this.f349881e.m198618a(new InterfaceC4961z.b.a(th4));
        }
    }

    public RunnableC84952d(@NonNull C63822c0 c63822c0, @NonNull C63849q c63849q) {
        this.f349880d = c63822c0;
        this.f349881e = c63849q;
    }
}
