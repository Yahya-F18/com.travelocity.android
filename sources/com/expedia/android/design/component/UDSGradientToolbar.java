package com.expedia.android.design.component;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.SizeUtils;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: UDSGradientToolbar.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 J\u0010\u0010!\u001a\u00020\u001e2\b\b\u0002\u0010\"\u001a\u00020 J\u000e\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020 R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0011R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001aX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m122960d2 = {"Lcom/expedia/android/design/component/UDSGradientToolbar;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "statusBar", "Landroid/view/View;", "getStatusBar", "()Landroid/view/View;", "statusBar$delegate", "gradient", "getGradient", "gradient$delegate", "statusBarGradient", "getStatusBarGradient", "statusBarGradient$delegate", "transparentColor", "", "backgroundColor", "statusBarColor", "setTransparentStyle", "", "showGradient", "", "setDefaultStyle", "scrolled", "updateElevationOnScroll", "scrolledDown", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class UDSGradientToolbar extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(UDSGradientToolbar.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSGradientToolbar.class, "statusBar", "getStatusBar()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSGradientToolbar.class, "gradient", "getGradient()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(UDSGradientToolbar.class, "statusBarGradient", "getStatusBarGradient()Landroid/view/View;", 0))};
    private final int backgroundColor;

    /* renamed from: gradient$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty gradient;

    /* renamed from: statusBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty statusBar;
    private final int statusBarColor;

    /* renamed from: statusBarGradient$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty statusBarGradient;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;
    private final int transparentColor;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UDSGradientToolbar(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C9671R.id.toolbar);
        this.statusBar = KotterKnifeKt.bindView(this, C9671R.id.uds_status_bar);
        this.gradient = KotterKnifeKt.bindView(this, C9671R.id.uds_toolbar_gradient);
        this.statusBarGradient = KotterKnifeKt.bindView(this, C9671R.id.uds_status_bar_gradient);
        this.transparentColor = C0149a.getColor(context, C9671R.color.transparent);
        this.backgroundColor = C0149a.getColor(context, C18515R.color.toolbar__background_color);
        this.statusBarColor = C0149a.getColor(context, C9671R.color.statusBarBackground);
        View.inflate(context, C9671R.layout.uds_toolbar_with_status_bar, this);
        getStatusBar().getLayoutParams().height = SizeUtils.INSTANCE.getStatusBarHeight(context);
    }

    private final View getGradient() {
        return (View) this.gradient.getValue(this, $$delegatedProperties[2]);
    }

    private final View getStatusBar() {
        return (View) this.statusBar.getValue(this, $$delegatedProperties[1]);
    }

    private final View getStatusBarGradient() {
        return (View) this.statusBarGradient.getValue(this, $$delegatedProperties[3]);
    }

    public static /* synthetic */ void setDefaultStyle$default(UDSGradientToolbar uDSGradientToolbar, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setDefaultStyle");
        }
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        uDSGradientToolbar.setDefaultStyle(z14);
    }

    public static /* synthetic */ void setTransparentStyle$default(UDSGradientToolbar uDSGradientToolbar, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: setTransparentStyle");
        }
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        uDSGradientToolbar.setTransparentStyle(z14);
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    public final void setDefaultStyle(boolean scrolled) {
        updateElevationOnScroll(scrolled);
        getToolbar().setDefaultStyle();
        getStatusBar().setBackgroundColor(this.statusBarColor);
        setBackgroundColor(this.backgroundColor);
        getGradient().setVisibility(8);
        getStatusBarGradient().setVisibility(8);
    }

    public final void setTransparentStyle(boolean showGradient) {
        setElevation(0.0f);
        setBackgroundColor(this.transparentColor);
        getToolbar().setTransparentStyle();
        getStatusBar().setBackgroundColor(this.transparentColor);
        ViewExtensionsKt.setVisibility(getGradient(), showGradient);
        ViewExtensionsKt.setVisibility(getStatusBarGradient(), showGradient);
    }

    public final void updateElevationOnScroll(boolean scrolledDown) {
        getToolbar().setElevation(0.0f);
        setElevation(scrolledDown ? getContext().getResources().getDimension(C18515R.dimen.toolbar__sticky__elevated__elevation_elevation) : getContext().getResources().getDimension(C18515R.dimen.toolbar__default__shadow_elevation));
    }
}
