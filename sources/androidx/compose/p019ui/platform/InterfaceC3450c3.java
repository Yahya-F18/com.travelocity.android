package androidx.compose.p019ui.platform;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import p396l2.C42759h;
import p396l2.C42760i;

/* compiled from: ViewConfiguration.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004R\u0014\u0010\u0007\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0004R\u0014\u0010\t\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\u0004R\u0014\u0010\r\u001a\u00020\n8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\fR\u001a\u0010\u0012\u001a\u00020\u00108VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0004R\u0014\u0010\u0014\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\fR\u0014\u0010\u0016\u001a\u00020\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\fø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0017À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/c3;", "", "", PhoneLaunchActivity.TAG, "()J", "longPressTimeoutMillis", "e", "doubleTapTimeoutMillis", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "doubleTapMinTimeMillis", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()F", "touchSlop", "b", "handwritingSlop", "Ll2/k;", "g", "minimumTouchTargetSize", "h", "maximumFlingVelocity", "d", "handwritingGestureLineMargin", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.platform.c3 */
/* loaded from: classes.dex */
public interface InterfaceC3450c3 {
    /* renamed from: a */
    long mo14330a();

    /* renamed from: b */
    default float mo14961b() {
        return 2.0f;
    }

    /* renamed from: c */
    float mo14331c();

    /* renamed from: d */
    default float mo14962d() {
        return 16.0f;
    }

    /* renamed from: e */
    long mo14332e();

    /* renamed from: f */
    long mo14333f();

    /* renamed from: g */
    default long mo14334g() {
        float f14 = 48;
        return C42760i.m134774b(C42759h.m134762p(f14), C42759h.m134762p(f14));
    }

    /* renamed from: h */
    default float mo14963h() {
        return Float.MAX_VALUE;
    }
}
