package vq3;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wq3.C80253a;
import wq3.C80255c;

/* compiled from: AndroidClockFactory.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J[\u0010\u0014\u001a\u00020\u00132\u0006\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0012\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvq3/a;", "", "<init>", "()V", "Lvq3/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvq3/b;", "Landroid/content/Context;", "context", "Lvq3/g;", "syncListener", "", "", "ntpHosts", "", "requestTimeoutMs", "minWaitTimeBetweenSyncMs", "cacheExpirationMs", "maxNtpResponseTimeMs", "Lvq3/e;", "b", "(Landroid/content/Context;Lvq3/g;Ljava/util/List;JJJJ)Lvq3/e;", "kronos-android_release"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: vq3.a */
/* loaded from: classes11.dex */
public final class C78251a {

    /* renamed from: a */
    public static final C78251a f320553a = new C78251a();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final InterfaceC78252b m245799a() {
        return new C80253a();
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    /* renamed from: b */
    public static final InterfaceC78255e m245800b(@NotNull Context context, InterfaceC78257g syncListener, @NotNull List<String> ntpHosts, long requestTimeoutMs, long minWaitTimeBetweenSyncMs, long cacheExpirationMs, long maxNtpResponseTimeMs) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ntpHosts, "ntpHosts");
        InterfaceC78252b interfaceC78252bM245799a = m245799a();
        SharedPreferences sharedPreferences = context.getSharedPreferences("com.lyft.kronos.shared_preferences", 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…ME, Context.MODE_PRIVATE)");
        return C78253c.m245804a(interfaceC78252bM245799a, new C80255c(sharedPreferences), syncListener, ntpHosts, requestTimeoutMs, minWaitTimeBetweenSyncMs, cacheExpirationMs, maxNtpResponseTimeMs);
    }

    /* renamed from: c */
    public static /* synthetic */ InterfaceC78255e m245801c(Context context, InterfaceC78257g interfaceC78257g, List list, long j14, long j15, long j16, long j17, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            interfaceC78257g = null;
        }
        if ((i14 & 4) != 0) {
            list = C78254d.f320560f.m245808d();
        }
        if ((i14 & 8) != 0) {
            j14 = C78254d.f320560f.m245809e();
        }
        if ((i14 & 16) != 0) {
            j15 = C78254d.f320560f.m245807c();
        }
        if ((i14 & 32) != 0) {
            j16 = C78254d.f320560f.m245805a();
        }
        if ((i14 & 64) != 0) {
            j17 = C78254d.f320560f.m245806b();
        }
        long j18 = j17;
        long j19 = j16;
        long j24 = j15;
        return m245800b(context, interfaceC78257g, list, j14, j24, j19, j18);
    }
}
