package p615t9;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.BranchConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p265g9.C29142h;
import p444n9.C53866c;
import p444n9.C53868e;
import p444n9.InterfaceC53867d;

/* compiled from: SystemCallbacks.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000 02\u00020\u00012\u00020\u0002:\u0001\u0018B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u0016\u0010\rJ\u0017\u0010\u0018\u001a\u00020\u000b2\u0006\u0010\u0017\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u000b¢\u0006\u0004\b\u001a\u0010\rR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR.\u0010\u0004\u001a\u0010\u0012\f\u0012\n \u001d*\u0004\u0018\u00010\u00030\u00030\u001c8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u001e\u0010\u001f\u0012\u0004\b\"\u0010\r\u001a\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0016\u0010)\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0011\u0010\u0017\u001a\u00020\u00078F¢\u0006\u0006\u001a\u0004\b.\u0010/¨\u00061"}, m122960d2 = {"Lt9/u;", "Landroid/content/ComponentCallbacks2;", "Ln9/d$a;", "Lg9/h;", "imageLoader", "Landroid/content/Context;", "context", "", "isNetworkObserverEnabled", "<init>", "(Lg9/h;Landroid/content/Context;Z)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "", BranchConstants.BRANCH_EVENT_LEVEL, "onTrimMemory", "(I)V", "onLowMemory", "isOnline", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Z)V", "d", "Landroid/content/Context;", "Ljava/lang/ref/WeakReference;", "kotlin.jvm.PlatformType", "e", "Ljava/lang/ref/WeakReference;", "getImageLoader$coil_base_release", "()Ljava/lang/ref/WeakReference;", "getImageLoader$coil_base_release$annotations", "Ln9/d;", PhoneLaunchActivity.TAG, "Ln9/d;", "networkObserver", "g", "Z", "_isOnline", "Ljava/util/concurrent/atomic/AtomicBoolean;", "h", "Ljava/util/concurrent/atomic/AtomicBoolean;", "_isShutdown", "b", "()Z", "i", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t9.u */
/* loaded from: classes12.dex */
public final class ComponentCallbacks2C71923u implements ComponentCallbacks2, InterfaceC53867d.a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Context context;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final WeakReference<C29142h> imageLoader;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53867d networkObserver;

    /* renamed from: g, reason: from kotlin metadata */
    public volatile boolean _isOnline;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final AtomicBoolean _isShutdown;

    public ComponentCallbacks2C71923u(@NotNull C29142h c29142h, @NotNull Context context, boolean z14) {
        InterfaceC53867d c53866c;
        this.context = context;
        this.imageLoader = new WeakReference<>(c29142h);
        if (z14) {
            c29142h.m86777n();
            c53866c = C53868e.m168794a(context, this, null);
        } else {
            c53866c = new C53866c();
        }
        this.networkObserver = c53866c;
        this._isOnline = c53866c.isOnline();
        this._isShutdown = new AtomicBoolean(false);
    }

    @Override // p444n9.InterfaceC53867d.a
    /* renamed from: a */
    public void mo168793a(boolean isOnline) {
        Unit unit;
        C29142h c29142h = this.imageLoader.get();
        if (c29142h != null) {
            c29142h.m86777n();
            this._isOnline = isOnline;
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m224500d();
        }
    }

    /* renamed from: b, reason: from getter */
    public final boolean get_isOnline() {
        return this._isOnline;
    }

    /* renamed from: c */
    public final void m224499c() {
        this.context.registerComponentCallbacks(this);
    }

    /* renamed from: d */
    public final void m224500d() {
        if (this._isShutdown.getAndSet(true)) {
            return;
        }
        this.context.unregisterComponentCallbacks(this);
        this.networkObserver.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(@NotNull Configuration newConfig) {
        if (this.imageLoader.get() == null) {
            m224500d();
            Unit unit = Unit.f159932a;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int level) {
        Unit unit;
        C29142h c29142h = this.imageLoader.get();
        if (c29142h != null) {
            c29142h.m86777n();
            c29142h.m86783t(level);
            unit = Unit.f159932a;
        } else {
            unit = null;
        }
        if (unit == null) {
            m224500d();
        }
    }
}
