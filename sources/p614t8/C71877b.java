package p614t8;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.PersistableBundle;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.C4898e;
import androidx.work.EnumC4890a;
import androidx.work.EnumC4958w;
import androidx.work.InterfaceC4892b;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import p731x8.C81815u;

/* compiled from: SystemJobInfoConverter.java */
@SuppressLint({"ClassVerificationFailure"})
/* renamed from: t8.b */
/* loaded from: classes12.dex */
public class C71877b {

    /* renamed from: c */
    public static final String f288153c = AbstractC4957v.m23600i("SystemJobInfoConverter");

    /* renamed from: a */
    public final ComponentName f288154a;

    /* renamed from: b */
    public final InterfaceC4892b f288155b;

    /* compiled from: SystemJobInfoConverter.java */
    /* renamed from: t8.b$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f288156a;

        static {
            int[] iArr = new int[EnumC4958w.values().length];
            f288156a = iArr;
            try {
                iArr[EnumC4958w.NOT_REQUIRED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f288156a[EnumC4958w.CONNECTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f288156a[EnumC4958w.UNMETERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f288156a[EnumC4958w.NOT_ROAMING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f288156a[EnumC4958w.METERED.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C71877b(@NonNull Context context, InterfaceC4892b interfaceC4892b) {
        this.f288155b = interfaceC4892b;
        this.f288154a = new ComponentName(context.getApplicationContext(), (Class<?>) SystemJobService.class);
    }

    /* renamed from: b */
    public static JobInfo.TriggerContentUri m224297b(C4898e.c cVar) {
        return new JobInfo.TriggerContentUri(cVar.getUri(), cVar.getIsTriggeredForDescendants() ? 1 : 0);
    }

    /* renamed from: c */
    public static int m224298c(EnumC4958w enumC4958w) {
        int i14 = a.f288156a[enumC4958w.ordinal()];
        if (i14 == 1) {
            return 0;
        }
        if (i14 == 2) {
            return 1;
        }
        if (i14 == 3) {
            return 2;
        }
        if (i14 == 4) {
            return 3;
        }
        if (i14 == 5) {
            return 4;
        }
        AbstractC4957v.m23598e().mo23601a(f288153c, "API version too low. Cannot convert network type value " + enumC4958w);
        return 1;
    }

    /* renamed from: d */
    public static void m224299d(@NonNull JobInfo.Builder builder, @NonNull EnumC4958w enumC4958w) {
        if (Build.VERSION.SDK_INT < 30 || enumC4958w != EnumC4958w.TEMPORARILY_UNMETERED) {
            builder.setRequiredNetworkType(m224298c(enumC4958w));
        } else {
            builder.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
    }

    /* renamed from: a */
    public JobInfo m224300a(C81815u c81815u, int i14) {
        C4898e c4898e = c81815u.constraints;
        PersistableBundle persistableBundle = new PersistableBundle();
        persistableBundle.putString("EXTRA_WORK_SPEC_ID", c81815u.id);
        persistableBundle.putInt("EXTRA_WORK_SPEC_GENERATION", c81815u.getGeneration());
        persistableBundle.putBoolean("EXTRA_IS_PERIODIC", c81815u.m259149m());
        JobInfo.Builder extras = new JobInfo.Builder(i14, this.f288154a).setRequiresCharging(c4898e.getRequiresCharging()).setRequiresDeviceIdle(c4898e.getRequiresDeviceIdle()).setExtras(persistableBundle);
        m224299d(extras, c4898e.getRequiredNetworkType());
        if (!c4898e.getRequiresDeviceIdle()) {
            extras.setBackoffCriteria(c81815u.backoffDelayDuration, c81815u.backoffPolicy == EnumC4890a.LINEAR ? 0 : 1);
        }
        long jMax = Math.max(c81815u.m259140c() - this.f288155b.currentTimeMillis(), 0L);
        if (jMax > 0) {
            extras.setMinimumLatency(jMax);
        } else if (!c81815u.expedited) {
            extras.setImportantWhileForeground(true);
        }
        if (c4898e.m23372e()) {
            Iterator<C4898e.c> it = c4898e.m23370c().iterator();
            while (it.hasNext()) {
                extras.addTriggerContentUri(m224297b(it.next()));
            }
            extras.setTriggerContentUpdateDelay(c4898e.getContentTriggerUpdateDelayMillis());
            extras.setTriggerContentMaxDelay(c4898e.getContentTriggerMaxDelayMillis());
        }
        extras.setPersisted(false);
        int i15 = Build.VERSION.SDK_INT;
        extras.setRequiresBatteryNotLow(c4898e.getRequiresBatteryNotLow());
        extras.setRequiresStorageNotLow(c4898e.getRequiresStorageNotLow());
        boolean z14 = c81815u.runAttemptCount > 0;
        boolean z15 = jMax > 0;
        if (i15 >= 31 && c81815u.expedited && !z14 && !z15) {
            extras.setExpedited(true);
        }
        return extras.build();
    }
}
