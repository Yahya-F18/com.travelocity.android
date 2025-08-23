package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkCapabilities;
import android.net.NetworkInfo;
import androidx.work.AbstractC4957v;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p011a9.InterfaceC0345b;
import p277h3.C31269a;
import p635u8.NetworkState;
import p768y8.C84966o;
import p768y8.C84967p;

/* compiled from: NetworkStateTracker.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u001a%\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\"\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\t\"\u0018\u0010\u000f\u001a\u00020\f*\u00020\u000b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\"\u001e\u0010\u0014\u001a\u00020\u0005*\u00020\u000b8@X\u0080\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m122960d2 = {"Landroid/content/Context;", "context", "La9/b;", "taskExecutor", "Landroidx/work/impl/constraints/trackers/g;", "Lu8/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;La9/b;)Landroidx/work/impl/constraints/trackers/g;", "", "Ljava/lang/String;", "TAG", "Landroid/net/ConnectivityManager;", "", "d", "(Landroid/net/ConnectivityManager;)Z", "isActiveNetworkValidated", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/ConnectivityManager;)Lu8/c;", "getActiveNetworkState$annotations", "(Landroid/net/ConnectivityManager;)V", "activeNetworkState", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.impl.constraints.trackers.j */
/* loaded from: classes12.dex */
public final class C4931j {

    /* renamed from: a */
    @NotNull
    public static final String f26985a;

    static {
        String strM23600i = AbstractC4957v.m23600i("NetworkStateTracker");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"NetworkStateTracker\")");
        f26985a = strM23600i;
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC4928g<NetworkState> m23535a(@NotNull Context context, @NotNull InterfaceC0345b taskExecutor) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        return new C4930i(context, taskExecutor);
    }

    @NotNull
    /* renamed from: c */
    public static final NetworkState m23537c(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
        boolean z14 = false;
        boolean z15 = activeNetworkInfo != null && activeNetworkInfo.isConnected();
        boolean zM23538d = m23538d(connectivityManager);
        boolean zM93208a = C31269a.m93208a(connectivityManager);
        if (activeNetworkInfo != null && !activeNetworkInfo.isRoaming()) {
            z14 = true;
        }
        return new NetworkState(z15, zM23538d, zM93208a, z14);
    }

    /* renamed from: d */
    public static final boolean m23538d(@NotNull ConnectivityManager connectivityManager) {
        Intrinsics.checkNotNullParameter(connectivityManager, "<this>");
        try {
            NetworkCapabilities networkCapabilitiesM267229a = C84966o.m267229a(connectivityManager, C84967p.m267232a(connectivityManager));
            if (networkCapabilitiesM267229a != null) {
                return C84966o.m267230b(networkCapabilitiesM267229a, 16);
            }
            return false;
        } catch (SecurityException e14) {
            AbstractC4957v.m23598e().mo23604d(f26985a, "Unable to validate active network", e14);
            return false;
        }
    }
}
