package hh0;

import android.app.Activity;
import android.os.Bundle;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import ih0.InterfaceC34612f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import qh0.InterfaceC62363j;
import xh0.AbstractC82975e;

/* compiled from: UserActionTrackingStrategyApi29.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0096\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0004\u001a\u00020\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\b¨\u0006\u001e"}, m122960d2 = {"Lhh0/b;", "Lxh0/e;", "Lqh0/j;", "Lih0/f;", "gesturesTracker", "<init>", "(Lih0/f;)V", "d", "()Lih0/f;", "Landroid/app/Activity;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "", "onActivityPreCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", PhoneLaunchActivity.TAG, "Lih0/f;", "i", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: hh0.b, reason: from toString */
/* loaded from: classes17.dex */
public final class UserActionTrackingStrategyApi29 extends AbstractC82975e implements InterfaceC62363j {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34612f gesturesTracker;

    /* compiled from: UserActionTrackingStrategyApi29.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ldf0/e;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ldf0/e;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: hh0.b$a */
    public static final class a extends Lambda implements Function1<InterfaceC21725e, Unit> {

        /* renamed from: e */
        public final /* synthetic */ Activity f120711e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity) {
            super(1);
            this.f120711e = activity;
        }

        /* renamed from: a */
        public final void m95033a(@NotNull InterfaceC21725e it) {
            Intrinsics.checkNotNullParameter(it, "it");
            UserActionTrackingStrategyApi29.this.m95032i().mo103106a(this.f120711e.getWindow(), this.f120711e, it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC21725e interfaceC21725e) {
            m95033a(interfaceC21725e);
            return Unit.f159932a;
        }
    }

    public UserActionTrackingStrategyApi29(@NotNull InterfaceC34612f gesturesTracker) {
        Intrinsics.checkNotNullParameter(gesturesTracker, "gesturesTracker");
        this.gesturesTracker = gesturesTracker;
    }

    @Override // qh0.InterfaceC62363j
    @NotNull
    /* renamed from: d, reason: from getter */
    public InterfaceC34612f getGesturesTracker() {
        return this.gesturesTracker;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!Intrinsics.m123810e(UserActionTrackingStrategyApi29.class, other != null ? other.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(other, "null cannot be cast to non-null type com.datadog.android.rum.internal.instrumentation.UserActionTrackingStrategyApi29");
        return Intrinsics.m123810e(this.gesturesTracker, ((UserActionTrackingStrategyApi29) other).gesturesTracker);
    }

    public int hashCode() {
        return this.gesturesTracker.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final InterfaceC34612f m95032i() {
        return this.gesturesTracker;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPreCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m261939h(new a(activity));
        super.onActivityPreCreated(activity, savedInstanceState);
    }

    @NotNull
    public String toString() {
        return "UserActionTrackingStrategyApi29(" + this.gesturesTracker + ")";
    }
}
