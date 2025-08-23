package androidx.work.impl.background.systemalarm;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.annotation.NonNull;
import androidx.work.AbstractC4957v;
import androidx.work.impl.WorkDatabase;
import p731x8.C81806l;
import p731x8.InterfaceC81804j;
import p731x8.SystemIdInfo;
import p731x8.WorkGenerationalId;
import p768y8.C84963l;

/* compiled from: Alarms.java */
/* renamed from: androidx.work.impl.background.systemalarm.a */
/* loaded from: classes12.dex */
public class C4912a {

    /* renamed from: a */
    public static final String f26918a = AbstractC4957v.m23600i("Alarms");

    /* compiled from: Alarms.java */
    /* renamed from: androidx.work.impl.background.systemalarm.a$a */
    public static class a {
        /* renamed from: a */
        public static void m23469a(AlarmManager alarmManager, int i14, long j14, PendingIntent pendingIntent) {
            alarmManager.setExact(i14, j14, pendingIntent);
        }
    }

    /* renamed from: a */
    public static void m23465a(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull WorkGenerationalId workGenerationalId) {
        InterfaceC81804j interfaceC81804jMo23438c = workDatabase.mo23438c();
        SystemIdInfo systemIdInfoMo259113e = interfaceC81804jMo23438c.mo259113e(workGenerationalId);
        if (systemIdInfoMo259113e != null) {
            m23466b(context, workGenerationalId, systemIdInfoMo259113e.systemId);
            AbstractC4957v.m23598e().mo23601a(f26918a, "Removing SystemIdInfo for workSpecId (" + workGenerationalId + ")");
            interfaceC81804jMo23438c.mo259112d(workGenerationalId);
        }
    }

    /* renamed from: b */
    public static void m23466b(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId, int i14) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i14, C4913b.m23471b(context, workGenerationalId), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        AbstractC4957v.m23598e().mo23601a(f26918a, "Cancelling existing alarm with (workSpecId, systemId) (" + workGenerationalId + ", " + i14 + ")");
        alarmManager.cancel(service);
    }

    /* renamed from: c */
    public static void m23467c(@NonNull Context context, @NonNull WorkDatabase workDatabase, @NonNull WorkGenerationalId workGenerationalId, long j14) {
        InterfaceC81804j interfaceC81804jMo23438c = workDatabase.mo23438c();
        SystemIdInfo systemIdInfoMo259113e = interfaceC81804jMo23438c.mo259113e(workGenerationalId);
        if (systemIdInfoMo259113e != null) {
            m23466b(context, workGenerationalId, systemIdInfoMo259113e.systemId);
            m23468d(context, workGenerationalId, systemIdInfoMo259113e.systemId, j14);
        } else {
            int iM267221c = new C84963l(workDatabase).m267221c();
            interfaceC81804jMo23438c.mo259116h(C81806l.m259122a(workGenerationalId, iM267221c));
            m23468d(context, workGenerationalId, iM267221c, j14);
        }
    }

    /* renamed from: d */
    public static void m23468d(@NonNull Context context, @NonNull WorkGenerationalId workGenerationalId, int i14, long j14) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i14, C4913b.m23471b(context, workGenerationalId), 201326592);
        if (alarmManager != null) {
            a.m23469a(alarmManager, 0, j14, service);
        }
    }
}
