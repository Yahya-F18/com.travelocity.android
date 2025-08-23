package com.expedia.bookings.androidcommon.util;

import android.annotation.TargetApi;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Point;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenDimensionProvider.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0013\b\u0017\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0019\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\t\u001a\u00020\nH\u0016J\u0010\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0010\u0010\r\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\b\u0010\u000e\u001a\u00020\nH\u0016J\b\u0010\u000f\u001a\u00020\nH\u0016J\u0010\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003J\u0010\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/util/ScreenDimensionProvider;", "Lcom/expedia/bookings/androidcommon/util/ScreenDimensionSource;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "useBackwardsCompatibility", "", "(Landroid/content/Context;Z)V", "getHeight", "", "windowManager", "Landroid/view/WindowManager;", "getLegacyHeight", "getDeviceMaxWidth", "getWidth", "getLegacyWidth", "getScreenWidth", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ScreenDimensionProvider implements ScreenDimensionSource {
    public static final int APP_SHELL_EXPANDED_WIDTH_BREAKPOINT = 840;
    public static final int APP_SHELL_MEDIUM_WIDTH_BREAKPOINT = 600;

    @NotNull
    private final Context context;
    private final boolean useBackwardsCompatibility;
    public static final int $stable = 8;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ScreenDimensionProvider(@NotNull Context context) {
        this(context, Build.VERSION.SDK_INT <= 29);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @TargetApi(29)
    private final int getLegacyHeight(WindowManager windowManager) {
        Display defaultDisplay = windowManager.getDefaultDisplay();
        Point point = new Point();
        defaultDisplay.getSize(point);
        return point.y;
    }

    @TargetApi(29)
    private final int getLegacyWidth(WindowManager windowManager) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        return displayMetrics.widthPixels;
    }

    @TargetApi(30)
    private final int getScreenWidth(WindowManager windowManager) {
        return windowManager.getCurrentWindowMetrics().getBounds().width();
    }

    @Override // com.expedia.bookings.androidcommon.util.ScreenDimensionSource
    public int getDeviceMaxWidth() {
        return Math.max(getWidth(), (int) (getHeight() / this.context.getResources().getDisplayMetrics().density));
    }

    @Override // com.expedia.bookings.androidcommon.util.ScreenDimensionSource
    public int getHeight() {
        Object systemService = this.context.getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        return this.useBackwardsCompatibility ? getLegacyHeight(windowManager) : getHeight(windowManager);
    }

    @Override // com.expedia.bookings.androidcommon.util.ScreenDimensionSource
    public int getWidth() {
        Object systemService = this.context.getSystemService("window");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.view.WindowManager");
        WindowManager windowManager = (WindowManager) systemService;
        return (int) ((this.useBackwardsCompatibility ? getLegacyWidth(windowManager) : getScreenWidth(windowManager)) / this.context.getResources().getDisplayMetrics().density);
    }

    public ScreenDimensionProvider(@NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.useBackwardsCompatibility = z14;
    }

    @TargetApi(30)
    private final int getHeight(WindowManager windowManager) {
        WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
        Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
        WindowInsets windowInsets = currentWindowMetrics.getWindowInsets();
        Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
        Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
        Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
        return currentWindowMetrics.getBounds().height() - (insetsIgnoringVisibility.top + insetsIgnoringVisibility.bottom);
    }
}
