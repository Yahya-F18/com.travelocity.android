package kn3;

import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.os.Process;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qn3.AbstractC62696f0;

/* compiled from: ProcessDetailsProvider.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\n\u0010\u000bJ5\u0010\u0013\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lkn3/j;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", "Lqn3/f0$e$d$a$c;", "d", "(Landroid/content/Context;)Ljava/util/List;", "e", "(Landroid/content/Context;)Lqn3/f0$e$d$a$c;", "", "processName", "", "pid", "importance", "", "isDefaultProcess", "b", "(Ljava/lang/String;IIZ)Lqn3/f0$e$d$a$c;", PhoneLaunchActivity.TAG, "()Ljava/lang/String;", "com.google.firebase-firebase-crashlytics"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kn3.j */
/* loaded from: classes10.dex */
public final class C40951j {

    /* renamed from: a */
    @NotNull
    public static final C40951j f159476a = new C40951j();

    /* renamed from: c */
    public static /* synthetic */ AbstractC62696f0.e.d.a.c m122801c(C40951j c40951j, String str, int i14, int i15, boolean z14, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            i14 = 0;
        }
        if ((i16 & 4) != 0) {
            i15 = 0;
        }
        if ((i16 & 8) != 0) {
            z14 = false;
        }
        return c40951j.m122803b(str, i14, i15, z14);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: a */
    public final AbstractC62696f0.e.d.a.c m122802a(@NotNull String processName, int i14, int i15) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        return m122801c(this, processName, i14, i15, false, 8, null);
    }

    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public final AbstractC62696f0.e.d.a.c m122803b(@NotNull String processName, int pid, int importance, boolean isDefaultProcess) {
        Intrinsics.checkNotNullParameter(processName, "processName");
        AbstractC62696f0.e.d.a.c cVarMo195348a = AbstractC62696f0.e.d.a.c.m195343a().mo195352e(processName).mo195351d(pid).mo195350c(importance).mo195349b(isDefaultProcess).mo195348a();
        Intrinsics.checkNotNullExpressionValue(cVarMo195348a, "builder()\n      .setProc…ltProcess)\n      .build()");
        return cVarMo195348a;
    }

    @NotNull
    /* renamed from: d */
    public final List<AbstractC62696f0.e.d.a.c> m122804d(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i14 = context.getApplicationInfo().uid;
        String str = context.getApplicationInfo().processName;
        Object systemService = context.getSystemService("activity");
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = activityManager != null ? activityManager.getRunningAppProcesses() : null;
        if (runningAppProcesses == null) {
            runningAppProcesses = C41063f.m123527n();
        }
        List listS0 = CollectionsKt.m123355s0(runningAppProcesses);
        ArrayList<ActivityManager.RunningAppProcessInfo> arrayList = new ArrayList();
        for (Object obj : listS0) {
            if (((ActivityManager.RunningAppProcessInfo) obj).uid == i14) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : arrayList) {
            arrayList2.add(AbstractC62696f0.e.d.a.c.m195343a().mo195352e(runningAppProcessInfo.processName).mo195351d(runningAppProcessInfo.pid).mo195350c(runningAppProcessInfo.importance).mo195349b(Intrinsics.m123810e(runningAppProcessInfo.processName, str)).mo195348a());
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC62696f0.e.d.a.c m122805e(@NotNull Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        int iMyPid = Process.myPid();
        Iterator<T> it = m122804d(context).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((AbstractC62696f0.e.d.a.c) next).mo195345c() == iMyPid) {
                break;
            }
        }
        AbstractC62696f0.e.d.a.c cVar = (AbstractC62696f0.e.d.a.c) next;
        return cVar == null ? m122801c(this, m122806f(), iMyPid, 0, false, 12, null) : cVar;
    }

    /* renamed from: f */
    public final String m122806f() {
        if (Build.VERSION.SDK_INT < 33) {
            String processName = Application.getProcessName();
            return processName == null ? "" : processName;
        }
        String strMyProcessName = Process.myProcessName();
        Intrinsics.checkNotNullExpressionValue(strMyProcessName, "{\n      Process.myProcessName()\n    }");
        return strMyProcessName;
    }
}
