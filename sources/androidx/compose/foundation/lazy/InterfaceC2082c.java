package androidx.compose.foundation.lazy;

import androidx.compose.p019ui.Modifier;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C76914j;
import kotlin.C76945q2;
import kotlin.Deprecated;
import kotlin.InterfaceC76931n0;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;

/* compiled from: LazyItemScope.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u001d\u0010\u0005\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0005\u0010\u0006J\u001d\u0010\u0007\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0007\u0010\u0006J\u001d\u0010\b\u001a\u00020\u0002*\u00020\u00022\b\b\u0003\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\b\u0010\u0006JI\u0010\u000e\u001a\u00020\u0002*\u00020\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t2\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ#\u0010\u0011\u001a\u00020\u0002*\u00020\u00022\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000b0\tH\u0017¢\u0006\u0004\b\u0011\u0010\u0012ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0013À\u0006\u0003"}, m122960d2 = {"Landroidx/compose/foundation/lazy/c;", "", "Landroidx/compose/ui/Modifier;", "", "fraction", "j", "(Landroidx/compose/ui/Modifier;F)Landroidx/compose/ui/Modifier;", "h", PhoneLaunchActivity.TAG, "Lv/n0;", "fadeInSpec", "Ll2/n;", "placementSpec", "fadeOutSpec", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/Modifier;Lv/n0;Lv/n0;Lv/n0;)Landroidx/compose/ui/Modifier;", "animationSpec", "b", "(Landroidx/compose/ui/Modifier;Lv/n0;)Landroidx/compose/ui/Modifier;", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.lazy.c */
/* loaded from: classes.dex */
public interface InterfaceC2082c {
    /* renamed from: c */
    static /* synthetic */ Modifier m7745c(InterfaceC2082c interfaceC2082c, Modifier modifier, float f14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxHeight");
        }
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return interfaceC2082c.mo7752f(modifier, f14);
    }

    /* renamed from: d */
    static /* synthetic */ Modifier m7746d(InterfaceC2082c interfaceC2082c, Modifier modifier, float f14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxWidth");
        }
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return interfaceC2082c.mo7753h(modifier, f14);
    }

    /* renamed from: e */
    static /* synthetic */ Modifier m7747e(InterfaceC2082c interfaceC2082c, Modifier modifier, float f14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fillParentMaxSize");
        }
        if ((i14 & 1) != 0) {
            f14 = 1.0f;
        }
        return interfaceC2082c.mo7754j(modifier, f14);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: g */
    static /* synthetic */ Modifier m7748g(InterfaceC2082c interfaceC2082c, Modifier modifier, InterfaceC76931n0 interfaceC76931n0, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItemPlacement");
        }
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        return interfaceC2082c.m7751b(modifier, interfaceC76931n0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: i */
    static /* synthetic */ Modifier m7749i(InterfaceC2082c interfaceC2082c, Modifier modifier, InterfaceC76931n0 interfaceC76931n0, InterfaceC76931n0 interfaceC76931n02, InterfaceC76931n0 interfaceC76931n03, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: animateItem");
        }
        if ((i14 & 1) != 0) {
            interfaceC76931n0 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        if ((i14 & 2) != 0) {
            interfaceC76931n02 = C76914j.m240972l(0.0f, 400.0f, C42765n.m134802b(C76945q2.m241077e(C42765n.INSTANCE)), 1, null);
        }
        if ((i14 & 4) != 0) {
            interfaceC76931n03 = C76914j.m240972l(0.0f, 400.0f, null, 5, null);
        }
        return interfaceC2082c.mo7750a(modifier, interfaceC76931n0, interfaceC76931n02, interfaceC76931n03);
    }

    @Deprecated
    @NotNull
    /* renamed from: b */
    default Modifier m7751b(@NotNull Modifier modifier, @NotNull InterfaceC76931n0<C42765n> interfaceC76931n0) {
        return mo7750a(modifier, null, interfaceC76931n0, null);
    }

    @NotNull
    /* renamed from: f */
    Modifier mo7752f(@NotNull Modifier modifier, float f14);

    @NotNull
    /* renamed from: h */
    Modifier mo7753h(@NotNull Modifier modifier, float f14);

    @NotNull
    /* renamed from: j */
    Modifier mo7754j(@NotNull Modifier modifier, float f14);

    @NotNull
    /* renamed from: a */
    default Modifier mo7750a(@NotNull Modifier modifier, InterfaceC76931n0<Float> interfaceC76931n0, InterfaceC76931n0<C42765n> interfaceC76931n02, InterfaceC76931n0<Float> interfaceC76931n03) {
        return modifier;
    }
}
