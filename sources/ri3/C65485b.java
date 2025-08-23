package ri3;

import android.app.ActivityManager;
import android.os.Looper;
import android.os.Process;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.facebook.C18749v;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qi3.C62454c;
import qi3.C62462k;
import ti3.C72602a;

/* compiled from: ANRDetector.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\u0003R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u001c\u0010\u0011\u001a\n \u000f*\u0004\u0018\u00010\u000e0\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lri3/b;", "", "<init>", "()V", "Landroid/app/ActivityManager;", "am", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/app/ActivityManager;)V", "d", "", "b", "I", "myUid", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlin.jvm.PlatformType", "Ljava/util/concurrent/ScheduledExecutorService;", "scheduledExecutorService", "", "Ljava/lang/String;", "previousStackTrace", "Ljava/lang/Runnable;", "e", "Ljava/lang/Runnable;", "anrDetectorRunnable", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ri3.b */
/* loaded from: classes8.dex */
public final class C65485b {

    /* renamed from: a */
    @NotNull
    public static final C65485b f262434a = new C65485b();

    /* renamed from: b, reason: from kotlin metadata */
    public static final int myUid = Process.myUid();

    /* renamed from: c, reason: from kotlin metadata */
    public static final ScheduledExecutorService scheduledExecutorService = Executors.newSingleThreadScheduledExecutor();

    /* renamed from: d, reason: from kotlin metadata */
    public static String previousStackTrace = "";

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Runnable anrDetectorRunnable = new Runnable() { // from class: ri3.a
        @Override // java.lang.Runnable
        public final void run() {
            C65485b.m204834b();
        }
    };

    /* renamed from: b */
    public static final void m204834b() {
        if (C72602a.m228783d(C65485b.class)) {
            return;
        }
        try {
            Object systemService = C18749v.m49442l().getSystemService("activity");
            if (systemService == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            m204835c((ActivityManager) systemService);
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65485b.class);
        }
    }

    @JvmStatic
    /* renamed from: c */
    public static final void m204835c(ActivityManager am4) {
        if (C72602a.m228783d(C65485b.class) || am4 == null) {
            return;
        }
        try {
            List<ActivityManager.ProcessErrorStateInfo> processesInErrorState = am4.getProcessesInErrorState();
            if (processesInErrorState == null) {
                return;
            }
            for (ActivityManager.ProcessErrorStateInfo processErrorStateInfo : processesInErrorState) {
                if (processErrorStateInfo.condition == 2 && processErrorStateInfo.uid == myUid) {
                    Thread thread = Looper.getMainLooper().getThread();
                    Intrinsics.checkNotNullExpressionValue(thread, "getMainLooper().thread");
                    String strM194573g = C62462k.m194573g(thread);
                    if (!Intrinsics.m123810e(strM194573g, previousStackTrace) && C62462k.m194576j(thread)) {
                        previousStackTrace = strM194573g;
                        C62454c.a aVar = C62454c.a.f248844a;
                        C62454c.a.m194552a(processErrorStateInfo.shortMsg, strM194573g).m194551g();
                    }
                }
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65485b.class);
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m204836d() {
        if (C72602a.m228783d(C65485b.class)) {
            return;
        }
        try {
            scheduledExecutorService.scheduleAtFixedRate(anrDetectorRunnable, 0L, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, TimeUnit.MILLISECONDS);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C65485b.class);
        }
    }
}
