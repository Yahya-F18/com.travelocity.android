package androidx.work.impl.constraints.trackers;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkCapabilities;
import androidx.work.AbstractC4957v;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p011a9.InterfaceC0345b;
import p635u8.NetworkState;
import p768y8.C84966o;
import p768y8.C84968q;

/* compiled from: NetworkStateTracker.kt */
@Metadata(m122959d1 = {"\u00001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0013\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Landroidx/work/impl/constraints/trackers/i;", "Landroidx/work/impl/constraints/trackers/g;", "Lu8/c;", "Landroid/content/Context;", "context", "La9/b;", "taskExecutor", "<init>", "(Landroid/content/Context;La9/b;)V", "k", "()Lu8/c;", "", "h", "()V", "i", "Landroid/net/ConnectivityManager;", PhoneLaunchActivity.TAG, "Landroid/net/ConnectivityManager;", "connectivityManager", "androidx/work/impl/constraints/trackers/i$a", "g", "Landroidx/work/impl/constraints/trackers/i$a;", "networkCallback", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.impl.constraints.trackers.i */
/* loaded from: classes12.dex */
public final class C4930i extends AbstractC4928g<NetworkState> {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final ConnectivityManager connectivityManager;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final a networkCallback;

    /* compiled from: NetworkStateTracker.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"androidx/work/impl/constraints/trackers/i$a", "Landroid/net/ConnectivityManager$NetworkCallback;", "Landroid/net/Network;", "network", "Landroid/net/NetworkCapabilities;", "capabilities", "", "onCapabilitiesChanged", "(Landroid/net/Network;Landroid/net/NetworkCapabilities;)V", "onLost", "(Landroid/net/Network;)V", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.work.impl.constraints.trackers.i$a */
    public static final class a extends ConnectivityManager.NetworkCallback {
        public a() {
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onCapabilitiesChanged(@NotNull Network network, @NotNull NetworkCapabilities capabilities) {
            Intrinsics.checkNotNullParameter(network, "network");
            Intrinsics.checkNotNullParameter(capabilities, "capabilities");
            AbstractC4957v.m23598e().mo23601a(C4931j.f26985a, "Network capabilities changed: " + capabilities);
            C4930i c4930i = C4930i.this;
            c4930i.m23531g(C4931j.m23537c(c4930i.connectivityManager));
        }

        @Override // android.net.ConnectivityManager.NetworkCallback
        public void onLost(@NotNull Network network) {
            Intrinsics.checkNotNullParameter(network, "network");
            AbstractC4957v.m23598e().mo23601a(C4931j.f26985a, "Network connection lost");
            C4930i c4930i = C4930i.this;
            c4930i.m23531g(C4931j.m23537c(c4930i.connectivityManager));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4930i(@NotNull Context context, @NotNull InterfaceC0345b taskExecutor) {
        super(context, taskExecutor);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(taskExecutor, "taskExecutor");
        Object systemService = getAppContext().getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        this.connectivityManager = (ConnectivityManager) systemService;
        this.networkCallback = new a();
    }

    @Override // androidx.work.impl.constraints.trackers.AbstractC4928g
    /* renamed from: h */
    public void mo23515h() {
        try {
            AbstractC4957v.m23598e().mo23601a(C4931j.f26985a, "Registering network callback");
            C84968q.m267233a(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e14) {
            AbstractC4957v.m23598e().mo23604d(C4931j.f26985a, "Received exception while registering network callback", e14);
        } catch (SecurityException e15) {
            AbstractC4957v.m23598e().mo23604d(C4931j.f26985a, "Received exception while registering network callback", e15);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.AbstractC4928g
    /* renamed from: i */
    public void mo23516i() {
        try {
            AbstractC4957v.m23598e().mo23601a(C4931j.f26985a, "Unregistering network callback");
            C84966o.m267231c(this.connectivityManager, this.networkCallback);
        } catch (IllegalArgumentException e14) {
            AbstractC4957v.m23598e().mo23604d(C4931j.f26985a, "Received exception while unregistering network callback", e14);
        } catch (SecurityException e15) {
            AbstractC4957v.m23598e().mo23604d(C4931j.f26985a, "Received exception while unregistering network callback", e15);
        }
    }

    @Override // androidx.work.impl.constraints.trackers.AbstractC4928g
    @NotNull
    /* renamed from: k, reason: merged with bridge method [inline-methods] */
    public NetworkState mo23519e() {
        return C4931j.m23537c(this.connectivityManager);
    }
}
