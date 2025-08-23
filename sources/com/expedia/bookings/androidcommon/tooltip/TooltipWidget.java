package com.expedia.bookings.androidcommon.tooltip;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.tooltip.TooltipViewModel;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: TooltipWidget.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0017\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\b\u0010\u0018\u001a\u00020\u0019H\u0002J\u0006\u0010\u001a\u001a\u00020\u0019J\u0006\u0010\u001b\u001a\u00020\u0019J\u000e\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u001eJ\u0012\u0010\u001f\u001a\u00020\u00192\b\u0010 \u001a\u0004\u0018\u00010!H\u0016J&\u0010\"\u001a\u00020\u00192\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001e2\u0006\u0010'\u001a\u00020(J\b\u0010)\u001a\u00020\u0019H\u0002R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u00108F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/tooltip/TooltipWidget;", "Landroid/widget/PopupWindow;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "mTooltipContainer", "Landroid/view/ViewGroup;", "mTooltipTextContainer", "Landroid/widget/LinearLayout;", "mTooltipHead", "Landroid/widget/ImageView;", "mTopText", "Landroid/widget/TextView;", "mBottomText", "<set-?>", "Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "measureTT", "", "setTopText", "setBottomText", "setTextColor", "color", "", "setBackgroundDrawable", "background", "Landroid/graphics/drawable/Drawable;", "show", "anchor", "Landroid/view/View;", "mPosX", "mPosY", "animateTooltips", "", "dismissPopupAfterTimeOut", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public class TooltipWidget extends PopupWindow {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(TooltipWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/tooltip/TooltipViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private TextView mBottomText;

    @NotNull
    private ViewGroup mTooltipContainer;

    @NotNull
    private ImageView mTooltipHead;
    private LinearLayout mTooltipTextContainer;

    @NotNull
    private TextView mTopText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TooltipWidget(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<TooltipViewModel>() { // from class: com.expedia.bookings.androidcommon.tooltip.TooltipWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TooltipViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<TooltipViewModel.Tooltip> tooltipObserver = newValue.getTooltipObserver();
                final TooltipWidget tooltipWidget = this.this$0;
                tooltipObserver.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.tooltip.TooltipWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(TooltipViewModel.Tooltip tooltip) {
                        tooltipWidget.setTopText();
                        tooltipWidget.setBottomText();
                        tooltipWidget.show(tooltip.getAnchor(), tooltip.getX(), tooltip.getY(), tooltip.getAnimate());
                    }
                });
            }
        };
        View viewInflate = LayoutInflater.from(context).inflate(C10001R.layout.widget_tooltip, (ViewGroup) null);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.mTooltipContainer = viewGroup;
        this.mTooltipTextContainer = (LinearLayout) C10637Ui.findView(viewGroup, C10001R.id.tooltip_text_container);
        this.mTopText = (TextView) C10637Ui.findView(this.mTooltipContainer, C10001R.id.tooltip_line_one);
        this.mBottomText = (TextView) C10637Ui.findView(this.mTooltipContainer, C10001R.id.tooltip_line_two);
        this.mTooltipHead = (ImageView) C10637Ui.findView(this.mTooltipContainer, C10001R.id.tooltip_head);
        setContentView(this.mTooltipContainer);
        measureTT();
    }

    private final void dismissPopupAfterTimeOut() {
        Looper looperMyLooper;
        if (getViewModel().getTooltipTimeOut() == 0 || (looperMyLooper = Looper.myLooper()) == null) {
            return;
        }
        new Handler(looperMyLooper).postDelayed(new Runnable() { // from class: com.expedia.bookings.androidcommon.tooltip.a
            @Override // java.lang.Runnable
            public final void run() {
                TooltipWidget.dismissPopupAfterTimeOut$lambda$2$lambda$1(this.f48058d);
            }
        }, getViewModel().getTooltipTimeOut());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void dismissPopupAfterTimeOut$lambda$2$lambda$1(TooltipWidget tooltipWidget) {
        if (tooltipWidget.isShowing()) {
            tooltipWidget.dismiss();
        }
    }

    private final void measureTT() {
        this.mTooltipContainer.measure(0, 0);
    }

    @NotNull
    public final TooltipViewModel getViewModel() {
        return (TooltipViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setBottomText() {
        this.mBottomText.setText(getViewModel().getTooltipBody());
    }

    public final void setTextColor(int color) {
        this.mTopText.setTextColor(color);
        this.mBottomText.setTextColor(color);
    }

    public final void setTopText() {
        this.mTopText.setText(getViewModel().getTooltipTitle());
    }

    public final void setViewModel(@NotNull TooltipViewModel tooltipViewModel) {
        Intrinsics.checkNotNullParameter(tooltipViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], tooltipViewModel);
    }

    public final void show(@NotNull final View anchor, final int mPosX, final int mPosY, boolean animateTooltips) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.mTooltipContainer.getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.bookings.androidcommon.tooltip.TooltipWidget.show.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                TooltipWidget.this.mTooltipContainer.getViewTreeObserver().removeOnGlobalLayoutListener(this);
                TooltipWidget tooltipWidget = TooltipWidget.this;
                tooltipWidget.showAtLocation(anchor, 0, mPosX - (tooltipWidget.mTooltipContainer.getMeasuredWidth() / 2), mPosY);
                TooltipWidget tooltipWidget2 = TooltipWidget.this;
                tooltipWidget2.update(mPosX - (tooltipWidget2.mTooltipContainer.getMeasuredWidth() / 2), mPosY, -2, -2);
            }
        });
        setAnimationStyle(animateTooltips ? C10001R.style.Widget_CalendarPicker_Animation : 0);
        showAtLocation(anchor, 0, mPosX - this.mTooltipContainer.getMeasuredHeight(), mPosY);
        update(mPosX - this.mTooltipContainer.getMeasuredHeight(), mPosY, -2, -2);
        setOutsideTouchable(true);
        setFocusable(true);
        dismissPopupAfterTimeOut();
    }

    @Override // android.widget.PopupWindow
    public void setBackgroundDrawable(Drawable background) {
    }
}
