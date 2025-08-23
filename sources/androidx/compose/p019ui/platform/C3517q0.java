package androidx.compose.p019ui.platform;

import android.os.Build;
import android.view.ViewConfiguration;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidViewConfiguration.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0007R\u0014\u0010\u000b\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u0014\u0010\r\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\nR\u0014\u0010\u0012\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0011R\u0014\u0010\u0018\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0011¨\u0006\u0019"}, m122960d2 = {"Landroidx/compose/ui/platform/q0;", "Landroidx/compose/ui/platform/c3;", "Landroid/view/ViewConfiguration;", "viewConfiguration", "<init>", "(Landroid/view/ViewConfiguration;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/ViewConfiguration;", "", PhoneLaunchActivity.TAG, "()J", "longPressTimeoutMillis", "e", "doubleTapTimeoutMillis", "doubleTapMinTimeMillis", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "touchSlop", "b", "handwritingSlop", "h", "maximumFlingVelocity", "d", "handwritingGestureLineMargin", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.q0 */
/* loaded from: classes.dex */
public final class C3517q0 implements InterfaceC3450c3 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final ViewConfiguration viewConfiguration;

    public C3517q0(@NotNull ViewConfiguration viewConfiguration) {
        this.viewConfiguration = viewConfiguration;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: a */
    public long mo14330a() {
        return 40L;
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: b */
    public float mo14961b() {
        return Build.VERSION.SDK_INT >= 34 ? C3530t0.f19745a.m15220b(this.viewConfiguration) : super.mo14961b();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: c */
    public float mo14331c() {
        return this.viewConfiguration.getScaledTouchSlop();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: d */
    public float mo14962d() {
        return Build.VERSION.SDK_INT >= 34 ? C3530t0.f19745a.m15219a(this.viewConfiguration) : super.mo14962d();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: e */
    public long mo14332e() {
        return ViewConfiguration.getDoubleTapTimeout();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: f */
    public long mo14333f() {
        return ViewConfiguration.getLongPressTimeout();
    }

    @Override // androidx.compose.p019ui.platform.InterfaceC3450c3
    /* renamed from: h */
    public float mo14963h() {
        return this.viewConfiguration.getScaledMaximumFlingVelocity();
    }
}
