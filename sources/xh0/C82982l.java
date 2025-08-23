package xh0;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.Fragment;
import bf0.InterfaceC6449b;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MixedViewTrackingStrategy.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u000b\u0018\u00002\u00020\u00012\u00020\u0002B\u0019\b\u0000\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bBA\b\u0017\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u000b\u0012\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000b¢\u0006\u0004\b\u0007\u0010\u0012J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001a\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001e\u001a\u00020\t2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0096\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001a\u0010\u0006\u001a\u00020\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lxh0/l;", "Lxh0/e;", "Lxh0/t;", "Lxh0/g;", "activityViewTrackingStrategy", "Lxh0/j;", "fragmentViewTrackingStrategy", "<init>", "(Lxh0/g;Lxh0/j;)V", "", "trackExtras", "Lxh0/i;", "Landroid/app/Activity;", "componentPredicate", "Landroidx/fragment/app/Fragment;", "supportFragmentComponentPredicate", "Landroid/app/Fragment;", "defaultFragmentComponentPredicate", "(ZLxh0/i;Lxh0/i;Lxh0/i;)V", "Lbf0/b;", "sdkCore", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lbf0/b;Landroid/content/Context;)V", "unregister", "(Landroid/content/Context;)V", "", "other", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", PhoneLaunchActivity.TAG, "Lxh0/g;", "getActivityViewTrackingStrategy$dd_sdk_android_rum_release", "()Lxh0/g;", "g", "Lxh0/j;", "getFragmentViewTrackingStrategy$dd_sdk_android_rum_release", "()Lxh0/j;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xh0.l */
/* loaded from: classes17.dex */
public final class C82982l extends AbstractC82975e implements InterfaceC82990t {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final C82977g activityViewTrackingStrategy;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C82980j fragmentViewTrackingStrategy;

    public C82982l(@NotNull C82977g activityViewTrackingStrategy, @NotNull C82980j fragmentViewTrackingStrategy) {
        Intrinsics.checkNotNullParameter(activityViewTrackingStrategy, "activityViewTrackingStrategy");
        Intrinsics.checkNotNullParameter(fragmentViewTrackingStrategy, "fragmentViewTrackingStrategy");
        this.activityViewTrackingStrategy = activityViewTrackingStrategy;
        this.fragmentViewTrackingStrategy = fragmentViewTrackingStrategy;
    }

    @Override // xh0.AbstractC82975e, xh0.InterfaceC82987q
    /* renamed from: c */
    public void mo95029c(@NotNull InterfaceC6449b sdkCore, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(sdkCore, "sdkCore");
        Intrinsics.checkNotNullParameter(context, "context");
        super.mo95029c(sdkCore, context);
        this.activityViewTrackingStrategy.mo95029c(sdkCore, context);
        this.fragmentViewTrackingStrategy.mo95029c(sdkCore, context);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(C82982l.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.tracking.MixedViewTrackingStrategy");
        C82982l c82982l = (C82982l) other;
        return Intrinsics.m123810e(this.activityViewTrackingStrategy, c82982l.activityViewTrackingStrategy) && Intrinsics.m123810e(this.fragmentViewTrackingStrategy, c82982l.fragmentViewTrackingStrategy);
    }

    public int hashCode() {
        return (this.activityViewTrackingStrategy.hashCode() * 31) + this.fragmentViewTrackingStrategy.hashCode();
    }

    @Override // xh0.AbstractC82975e, xh0.InterfaceC82987q
    public void unregister(Context context) {
        this.activityViewTrackingStrategy.unregister(context);
        this.fragmentViewTrackingStrategy.unregister(context);
        super.unregister(context);
    }

    public /* synthetic */ C82982l(boolean z14, InterfaceC82979i interfaceC82979i, InterfaceC82979i interfaceC82979i2, InterfaceC82979i interfaceC82979i3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(z14, (i14 & 2) != 0 ? new C82971a() : interfaceC82979i, (i14 & 4) != 0 ? new C82973c() : interfaceC82979i2, (i14 & 8) != 0 ? new C82972b() : interfaceC82979i3);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public C82982l(boolean z14, @NotNull InterfaceC82979i<Activity> componentPredicate, @NotNull InterfaceC82979i<Fragment> supportFragmentComponentPredicate, @NotNull InterfaceC82979i<android.app.Fragment> defaultFragmentComponentPredicate) {
        this(new C82977g(z14, componentPredicate), new C82980j(z14, supportFragmentComponentPredicate, defaultFragmentComponentPredicate));
        Intrinsics.checkNotNullParameter(componentPredicate, "componentPredicate");
        Intrinsics.checkNotNullParameter(supportFragmentComponentPredicate, "supportFragmentComponentPredicate");
        Intrinsics.checkNotNullParameter(defaultFragmentComponentPredicate, "defaultFragmentComponentPredicate");
    }
}
