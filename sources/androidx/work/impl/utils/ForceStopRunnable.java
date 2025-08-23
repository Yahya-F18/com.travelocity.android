package androidx.work.impl.utils;

import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4894c;
import androidx.work.C4903g0;
import androidx.work.impl.WorkDatabase;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p308i3.C33559q;
import p397l3.InterfaceC42819b;
import p567r8.C63828f0;
import p567r8.C63848p0;
import p567r8.C63864z;
import p614t8.C71878c;
import p731x8.C81815u;
import p731x8.InterfaceC81812r;
import p731x8.InterfaceC81816v;
import p768y8.C84958g;
import p768y8.C84970s;
import p768y8.C84971t;

/* loaded from: classes12.dex */
public class ForceStopRunnable implements Runnable {

    /* renamed from: h */
    public static final String f27019h = AbstractC4957v.m23600i("ForceStopRunnable");

    /* renamed from: i */
    public static final long f27020i = TimeUnit.DAYS.toMillis(3650);

    /* renamed from: d */
    public final Context f27021d;

    /* renamed from: e */
    public final C63848p0 f27022e;

    /* renamed from: f */
    public final C84970s f27023f;

    /* renamed from: g */
    public int f27024g = 0;

    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        private static final String TAG = AbstractC4957v.m23600i("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(@NonNull Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            AbstractC4957v.m23598e().mo23607j(TAG, "Rescheduling alarm that keeps track of force-stops.");
            ForceStopRunnable.m23566g(context);
        }
    }

    public ForceStopRunnable(@NonNull Context context, @NonNull C63848p0 c63848p0) {
        this.f27021d = context.getApplicationContext();
        this.f27022e = c63848p0;
        this.f27023f = c63848p0.m198610u();
    }

    /* renamed from: c */
    public static Intent m23564c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    /* renamed from: d */
    public static PendingIntent m23565d(Context context, int i14) {
        return PendingIntent.getBroadcast(context, -1, m23564c(context), i14);
    }

    @SuppressLint({"ClassVerificationFailure"})
    /* renamed from: g */
    public static void m23566g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentM23565d = m23565d(context, Build.VERSION.SDK_INT >= 31 ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + f27020i;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentM23565d);
        }
    }

    /* renamed from: a */
    public boolean m23567a() {
        boolean zM224306i = C71878c.m224306i(this.f27021d, this.f27022e.m198614y());
        WorkDatabase workDatabaseM198614y = this.f27022e.m198614y();
        InterfaceC81816v interfaceC81816vMo23441f = workDatabaseM198614y.mo23441f();
        InterfaceC81812r interfaceC81812rMo23440e = workDatabaseM198614y.mo23440e();
        workDatabaseM198614y.beginTransaction();
        try {
            List<C81815u> listMo259161A = interfaceC81816vMo23441f.mo259161A();
            boolean z14 = (listMo259161A == null || listMo259161A.isEmpty()) ? false : true;
            if (z14) {
                for (C81815u c81815u : listMo259161A) {
                    interfaceC81816vMo23441f.mo259172i(C4903g0.c.ENQUEUED, c81815u.id);
                    interfaceC81816vMo23441f.mo259164a(c81815u.id, -512);
                    interfaceC81816vMo23441f.mo259186w(c81815u.id, -1L);
                }
            }
            interfaceC81812rMo23440e.mo259133a();
            workDatabaseM198614y.setTransactionSuccessful();
            workDatabaseM198614y.endTransaction();
            return z14 || zM224306i;
        } catch (Throwable th4) {
            workDatabaseM198614y.endTransaction();
            throw th4;
        }
    }

    /* renamed from: b */
    public void m23568b() {
        boolean zM23567a = m23567a();
        if (m23571h()) {
            AbstractC4957v.m23598e().mo23601a(f27019h, "Rescheduling Workers.");
            this.f27022e.m198603B();
            this.f27022e.m198610u().m267241e(false);
        } else if (m23569e()) {
            AbstractC4957v.m23598e().mo23601a(f27019h, "Application was force-stopped, rescheduling.");
            this.f27022e.m198603B();
            this.f27023f.m267240d(this.f27022e.m198609r().getClock().currentTimeMillis());
        } else if (zM23567a) {
            AbstractC4957v.m23598e().mo23601a(f27019h, "Found unfinished work, scheduling it.");
            C63864z.m198676f(this.f27022e.m198609r(), this.f27022e.m198614y(), this.f27022e.m198612w());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    /* renamed from: e */
    public boolean m23569e() {
        try {
            int i14 = Build.VERSION.SDK_INT;
            PendingIntent pendingIntentM23565d = m23565d(this.f27021d, i14 >= 31 ? 570425344 : 536870912);
            if (i14 >= 30) {
                if (pendingIntentM23565d != null) {
                    pendingIntentM23565d.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.f27021d.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    long jM267238a = this.f27023f.m267238a();
                    for (int i15 = 0; i15 < historicalProcessExitReasons.size(); i15++) {
                        ApplicationExitInfo applicationExitInfoM267214a = C84958g.m267214a(historicalProcessExitReasons.get(i15));
                        if (applicationExitInfoM267214a.getReason() == 10 && applicationExitInfoM267214a.getTimestamp() >= jM267238a) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentM23565d == null) {
                m23566g(this.f27021d);
                return true;
            }
            return false;
        } catch (IllegalArgumentException | SecurityException e14) {
            AbstractC4957v.m23598e().mo23609l(f27019h, "Ignoring exception", e14);
            return true;
        }
    }

    /* renamed from: f */
    public boolean m23570f() {
        C4894c c4894cM198609r = this.f27022e.m198609r();
        if (TextUtils.isEmpty(c4894cM198609r.getDefaultProcessName())) {
            AbstractC4957v.m23598e().mo23601a(f27019h, "The default process name was not specified.");
            return true;
        }
        boolean zM267243b = C84971t.m267243b(this.f27021d, c4894cM198609r);
        AbstractC4957v.m23598e().mo23601a(f27019h, "Is default app process = " + zM267243b);
        return zM267243b;
    }

    /* renamed from: h */
    public boolean m23571h() {
        return this.f27022e.m198610u().m267239b();
    }

    /* renamed from: i */
    public void m23572i(long j14) throws InterruptedException {
        try {
            Thread.sleep(j14);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (m23570f()) {
                while (true) {
                    try {
                        C63828f0.m198586d(this.f27021d);
                        AbstractC4957v.m23598e().mo23601a(f27019h, "Performing cleanup operations.");
                        try {
                            m23568b();
                            break;
                        } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteDiskIOException | SQLiteTableLockedException e14) {
                            int i14 = this.f27024g + 1;
                            this.f27024g = i14;
                            if (i14 >= 3) {
                                String str = C33559q.m99684a(this.f27021d) ? "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store." : "WorkManager can't be accessed from direct boot, because credential encrypted storage isn't accessible.\nDon't access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                                AbstractC4957v abstractC4957vM23598e = AbstractC4957v.m23598e();
                                String str2 = f27019h;
                                abstractC4957vM23598e.mo23604d(str2, str, e14);
                                IllegalStateException illegalStateException = new IllegalStateException(str, e14);
                                InterfaceC42819b<Throwable> interfaceC42819bM23336e = this.f27022e.m198609r().m23336e();
                                if (interfaceC42819bM23336e == null) {
                                    throw illegalStateException;
                                }
                                AbstractC4957v.m23598e().mo23602b(str2, "Routing exception to the specified exception handler", illegalStateException);
                                interfaceC42819bM23336e.accept(illegalStateException);
                            } else {
                                AbstractC4957v.m23598e().mo23602b(f27019h, "Retrying after " + (i14 * 300), e14);
                                m23572i(((long) this.f27024g) * 300);
                            }
                        }
                    } catch (SQLiteException e15) {
                        AbstractC4957v.m23598e().mo23603c(f27019h, "Unexpected SQLite exception during migrations");
                        IllegalStateException illegalStateException2 = new IllegalStateException("Unexpected SQLite exception during migrations", e15);
                        InterfaceC42819b<Throwable> interfaceC42819bM23336e2 = this.f27022e.m198609r().m23336e();
                        if (interfaceC42819bM23336e2 == null) {
                            throw illegalStateException2;
                        }
                        interfaceC42819bM23336e2.accept(illegalStateException2);
                    }
                }
            }
        } finally {
            this.f27022e.m198602A();
        }
    }
}
