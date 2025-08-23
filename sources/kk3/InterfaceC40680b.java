package kk3;

import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SystemUiController.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J=\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\nJG\u0010\f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000b\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H&ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\f\u0010\rJG\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u000e\u001a\u00020\u00042\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006H\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\rR\u001c\u0010\u0014\u001a\u00020\u00048&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019\n\u0004\b!0\u0001¨\u0006\u0015À\u0006\u0001"}, m122960d2 = {"Lkk3/b;", "", "Landroidx/compose/ui/graphics/Color;", "color", "", "darkIcons", "Lkotlin/Function1;", "transformColorForLightContent", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JZLkotlin/jvm/functions/Function1;)V", "navigationBarContrastEnforced", "e", "(JZZLkotlin/jvm/functions/Function1;)V", "isNavigationBarContrastEnforced", "b", "getStatusBarDarkContentEnabled", "()Z", PhoneLaunchActivity.TAG, "(Z)V", "statusBarDarkContentEnabled", "systemuicontroller_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kk3.b */
/* loaded from: classes10.dex */
public interface InterfaceC40680b {
    /* renamed from: a */
    static /* synthetic */ void m122218a(InterfaceC40680b interfaceC40680b, long j14, boolean z14, boolean z15, Function1 function1, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setSystemBarsColor-Iv8Zu3U");
        }
        if ((i14 & 2) != 0) {
            z14 = ColorKt.m279787luminance8_81llA(j14) > 0.5f;
        }
        boolean z16 = z14;
        boolean z17 = (i14 & 4) != 0 ? true : z15;
        if ((i14 & 8) != 0) {
            function1 = C40681c.f158312b;
        }
        interfaceC40680b.m122220b(j14, z16, z17, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: d */
    static /* synthetic */ void m122219d(InterfaceC40680b interfaceC40680b, long j14, boolean z14, Function1 function1, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setStatusBarColor-ek8zF_U");
        }
        if ((i14 & 2) != 0) {
            z14 = ColorKt.m279787luminance8_81llA(j14) > 0.5f;
        }
        if ((i14 & 4) != 0) {
            function1 = C40681c.f158312b;
        }
        interfaceC40680b.mo122213c(j14, z14, function1);
    }

    /* renamed from: b */
    default void m122220b(long color, boolean darkIcons, boolean isNavigationBarContrastEnforced, @NotNull Function1<? super Color, Color> transformColorForLightContent) {
        Intrinsics.checkNotNullParameter(transformColorForLightContent, "transformColorForLightContent");
        mo122213c(color, darkIcons, transformColorForLightContent);
        mo122214e(color, darkIcons, isNavigationBarContrastEnforced, transformColorForLightContent);
    }

    /* renamed from: c */
    void mo122213c(long color, boolean darkIcons, @NotNull Function1<? super Color, Color> transformColorForLightContent);

    /* renamed from: e */
    void mo122214e(long color, boolean darkIcons, boolean navigationBarContrastEnforced, @NotNull Function1<? super Color, Color> transformColorForLightContent);

    /* renamed from: f */
    void mo122215f(boolean z14);
}
