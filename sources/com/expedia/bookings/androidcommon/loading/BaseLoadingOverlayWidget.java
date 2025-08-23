package com.expedia.bookings.androidcommon.loading;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.utils.AnimUtils;
import com.expedia.bookings.utils.KotterKnifeKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseLoadingOverlayWidget.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u0010\u0010\"\u001a\u00020\u001f2\b\b\u0001\u0010#\u001a\u00020$J\u0010\u0010%\u001a\u00020\u001f2\b\b\u0001\u0010#\u001a\u00020$J\u000e\u0010&\u001a\u00020\u001f2\u0006\u0010'\u001a\u00020\u000fR\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u001a8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\r\u001a\u0004\b\u001b\u0010\u001c¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/loading/BaseLoadingOverlayWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "loadingText", "Landroid/widget/TextView;", "getLoadingText", "()Landroid/widget/TextView;", "loadingText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "overlayTitleContainer", "Landroid/view/View;", "getOverlayTitleContainer", "()Landroid/view/View;", "overlayTitleContainer$delegate", "loadingOverlay", "getLoadingOverlay", "loadingOverlay$delegate", "progressIndicatorLayout", "getProgressIndicatorLayout", "progressIndicatorLayout$delegate", "loaderBackgroundFrame", "Landroid/widget/FrameLayout;", "getLoaderBackgroundFrame", "()Landroid/widget/FrameLayout;", "loaderBackgroundFrame$delegate", "animate", "", "forward", "", "setProgressBarBackground", "color", "", "setLoadingOverlayBackground", "updateLoaderBackground", "view", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class BaseLoadingOverlayWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(BaseLoadingOverlayWidget.class, "loadingText", "getLoadingText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseLoadingOverlayWidget.class, "overlayTitleContainer", "getOverlayTitleContainer()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseLoadingOverlayWidget.class, "loadingOverlay", "getLoadingOverlay()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseLoadingOverlayWidget.class, "progressIndicatorLayout", "getProgressIndicatorLayout()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(BaseLoadingOverlayWidget.class, "loaderBackgroundFrame", "getLoaderBackgroundFrame()Landroid/widget/FrameLayout;", 0))};
    public static final int $stable = 8;

    /* renamed from: loaderBackgroundFrame$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loaderBackgroundFrame;

    /* renamed from: loadingOverlay$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingOverlay;

    /* renamed from: loadingText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loadingText;

    /* renamed from: overlayTitleContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty overlayTitleContainer;

    /* renamed from: progressIndicatorLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty progressIndicatorLayout;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseLoadingOverlayWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.loadingText = KotterKnifeKt.bindView(this, C10001R.id.overlay_loading_text);
        this.overlayTitleContainer = KotterKnifeKt.bindView(this, C10001R.id.overlay_title_container);
        this.loadingOverlay = KotterKnifeKt.bindView(this, C10001R.id.loading_overlay);
        this.progressIndicatorLayout = KotterKnifeKt.bindView(this, C10001R.id.webview_loading_screen);
        this.loaderBackgroundFrame = KotterKnifeKt.bindView(this, C10001R.id.loader_background_frame);
        View.inflate(context, C10001R.layout.loading_overlay, this);
    }

    private final FrameLayout getLoaderBackgroundFrame() {
        return (FrameLayout) this.loaderBackgroundFrame.getValue(this, $$delegatedProperties[4]);
    }

    public final void animate(boolean forward) throws Resources.NotFoundException {
        if (!forward) {
            AnimUtils.INSTANCE.slideDown(getLoadingText());
            return;
        }
        AnimUtils animUtils = AnimUtils.INSTANCE;
        animUtils.slideUp(getLoadingText());
        animUtils.fadeIn(getLoadingOverlay());
    }

    @NotNull
    public final View getLoadingOverlay() {
        return (View) this.loadingOverlay.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getLoadingText() {
        return (TextView) this.loadingText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final View getOverlayTitleContainer() {
        return (View) this.overlayTitleContainer.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final View getProgressIndicatorLayout() {
        return (View) this.progressIndicatorLayout.getValue(this, $$delegatedProperties[3]);
    }

    public final void setLoadingOverlayBackground(int color) {
        getLoaderBackgroundFrame().setBackgroundColor(color);
        getLoadingOverlay().setBackgroundColor(color);
    }

    public final void setProgressBarBackground(int color) {
        getLoaderBackgroundFrame().setBackgroundColor(color);
    }

    public final void updateLoaderBackground(@NotNull View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ViewParent parent = getLoaderBackgroundFrame().getParent();
        Intrinsics.m123813h(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) parent;
        int iIndexOfChild = viewGroup.indexOfChild(getLoaderBackgroundFrame());
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        viewGroup.removeView(getLoaderBackgroundFrame());
        viewGroup.addView(view, iIndexOfChild);
    }
}
