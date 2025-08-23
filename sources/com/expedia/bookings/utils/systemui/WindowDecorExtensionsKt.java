package com.expedia.bookings.utils.systemui;

import android.graphics.Color;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p423m3.C46032e2;
import p423m3.C46079q1;
import p423m3.C46084r2;

/* compiled from: WindowDecorExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0004\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0005\u001a\u00020\u0001*\u00020\u0002\u001a\n\u0010\u0006\u001a\u00020\u0001*\u00020\u0002\u001a\u0012\u0010\u0007\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\b\u001a\u00020\t\u001a\n\u0010\n\u001a\u00020\u0001*\u00020\u0002\u001a\u0014\u0010\u000b\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\f\u001a\u00020\rH\u0003¨\u0006\u000e"}, m122960d2 = {"setLightStatusBar", "", "Landroid/view/Window;", "setDarkStatusBar", "setDecorWindowedMode", "setDecorFullScreenMode", "showStatusBar", "statusBarContrastEnforced", "isEnforced", "", "setOpaqueStatusBar", "updateTransparencyValue", "fl", "", "design_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class WindowDecorExtensionsKt {
    public static final void setDarkStatusBar(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        new C46084r2(window, window.getDecorView()).m145425e(false);
    }

    public static final void setDecorFullScreenMode(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        C46079q1.m145380b(window, false);
    }

    public static final void setDecorWindowedMode(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        C46079q1.m145380b(window, true);
    }

    public static final void setLightStatusBar(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        new C46084r2(window, window.getDecorView()).m145425e(true);
    }

    public static final void setOpaqueStatusBar(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        updateTransparencyValue(window, 1.0f);
        window.addFlags(Integer.MIN_VALUE);
    }

    public static final void showStatusBar(@NotNull Window window) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        new C46084r2(window, window.getDecorView()).m145426f(C46032e2.l.m145241h());
    }

    public static final void statusBarContrastEnforced(@NotNull Window window, boolean z14) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        window.setStatusBarContrastEnforced(z14);
    }

    private static final void updateTransparencyValue(Window window, float f14) {
        Color colorValueOf = Color.valueOf(window.getStatusBarColor());
        Intrinsics.checkNotNullExpressionValue(colorValueOf, "valueOf(...)");
        window.setStatusBarColor((int) Color.pack(colorValueOf.red(), colorValueOf.green(), colorValueOf.blue(), f14));
    }
}
