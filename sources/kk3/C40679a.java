package kk3;

import android.view.View;
import android.view.Window;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46079q1;
import p423m3.C46084r2;

/* compiled from: SystemUiController.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u000f\u0010\u0010JA\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\b0\fH\u0016ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0019R$\u0010 \u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010#\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001fR$\u0010$\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\n8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006&"}, m122960d2 = {"Lkk3/a;", "Lkk3/b;", "Landroid/view/View;", "view", "Landroid/view/Window;", "window", "<init>", "(Landroid/view/View;Landroid/view/Window;)V", "Landroidx/compose/ui/graphics/Color;", "color", "", "darkIcons", "Lkotlin/Function1;", "transformColorForLightContent", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(JZLkotlin/jvm/functions/Function1;)V", "navigationBarContrastEnforced", "e", "(JZZLkotlin/jvm/functions/Function1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Landroid/view/View;", "b", "Landroid/view/Window;", "Lm3/r2;", "Lm3/r2;", "windowInsetsController", "value", "getStatusBarDarkContentEnabled", "()Z", PhoneLaunchActivity.TAG, "(Z)V", "statusBarDarkContentEnabled", "getNavigationBarDarkContentEnabled", "h", "navigationBarDarkContentEnabled", "isNavigationBarContrastEnforced", "g", "systemuicontroller_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: kk3.a */
/* loaded from: classes10.dex */
public final class C40679a implements InterfaceC40680b {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final View view;

    /* renamed from: b, reason: from kotlin metadata */
    public final Window window;

    /* renamed from: c, reason: from kotlin metadata */
    public final C46084r2 windowInsetsController;

    public C40679a(@NotNull View view, Window window) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.view = view;
        this.window = window;
        this.windowInsetsController = window != null ? C46079q1.m145379a(window, view) : null;
    }

    @Override // kk3.InterfaceC40680b
    /* renamed from: c */
    public void mo122213c(long color, boolean darkIcons, @NotNull Function1<? super Color, Color> transformColorForLightContent) {
        C46084r2 c46084r2;
        Intrinsics.checkNotNullParameter(transformColorForLightContent, "transformColorForLightContent");
        mo122215f(darkIcons);
        Window window = this.window;
        if (window == null) {
            return;
        }
        if (darkIcons && ((c46084r2 = this.windowInsetsController) == null || !c46084r2.m145423c())) {
            color = transformColorForLightContent.invoke(Color.m13116j(color)).getValue();
        }
        window.setStatusBarColor(ColorKt.m279789toArgb8_81llA(color));
    }

    @Override // kk3.InterfaceC40680b
    /* renamed from: e */
    public void mo122214e(long color, boolean darkIcons, boolean navigationBarContrastEnforced, @NotNull Function1<? super Color, Color> transformColorForLightContent) {
        C46084r2 c46084r2;
        Intrinsics.checkNotNullParameter(transformColorForLightContent, "transformColorForLightContent");
        m122217h(darkIcons);
        m122216g(navigationBarContrastEnforced);
        Window window = this.window;
        if (window == null) {
            return;
        }
        if (darkIcons && ((c46084r2 = this.windowInsetsController) == null || !c46084r2.m145422b())) {
            color = transformColorForLightContent.invoke(Color.m13116j(color)).getValue();
        }
        window.setNavigationBarColor(ColorKt.m279789toArgb8_81llA(color));
    }

    @Override // kk3.InterfaceC40680b
    /* renamed from: f */
    public void mo122215f(boolean z14) {
        C46084r2 c46084r2 = this.windowInsetsController;
        if (c46084r2 == null) {
            return;
        }
        c46084r2.m145425e(z14);
    }

    /* renamed from: g */
    public void m122216g(boolean z14) {
        Window window = this.window;
        if (window == null) {
            return;
        }
        window.setNavigationBarContrastEnforced(z14);
    }

    /* renamed from: h */
    public void m122217h(boolean z14) {
        C46084r2 c46084r2 = this.windowInsetsController;
        if (c46084r2 == null) {
            return;
        }
        c46084r2.m145424d(z14);
    }
}
