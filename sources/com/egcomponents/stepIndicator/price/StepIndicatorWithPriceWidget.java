package com.egcomponents.stepIndicator.price;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.egcomponents.C9494R;
import com.egcomponents.stepIndicator.StepIndicatorWidget;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p43.PriceLockUp;
import s43.InterfaceC67911a;

/* compiled from: StepIndicatorWithPriceWidget.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fR+\u0010\u0013\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\fR\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lcom/egcomponents/stepIndicator/price/StepIndicatorWithPriceWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Ls43/a;", "viewModel", "", "e", "(Ls43/a;)V", "<set-?>", "d", "Lkotlin/properties/ReadWriteProperty;", "getStepIndicatorWidgetVM", "()Ls43/a;", "setStepIndicatorWidgetVM", "stepIndicatorWidgetVM", "Lcom/egcomponents/stepIndicator/StepIndicatorWidget;", "Lkotlin/Lazy;", "getStepIndicator", "()Lcom/egcomponents/stepIndicator/StepIndicatorWidget;", "stepIndicator", "Lcom/egcomponents/stepIndicator/price/StepIndicatorPriceItem;", PhoneLaunchActivity.TAG, "getPriceItem", "()Lcom/egcomponents/stepIndicator/price/StepIndicatorPriceItem;", "priceItem", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class StepIndicatorWithPriceWidget extends ConstraintLayout {

    /* renamed from: g */
    public static final /* synthetic */ KProperty<Object>[] f46534g = {Reflection.m123844h(new MutablePropertyReference1Impl(StepIndicatorWithPriceWidget.class, "stepIndicatorWidgetVM", "getStepIndicatorWidgetVM()Lcom/egcomponents/stepIndicator/viewModel/EGStepIndicatorViewModel;", 0))};

    /* renamed from: h */
    public static final int f46535h = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ReadWriteProperty stepIndicatorWidgetVM;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Lazy stepIndicator;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Lazy priceItem;

    /* compiled from: delegates.kt */
    @Metadata(m122959d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00028\u0000H\u0014¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006¸\u0006\u0000"}, m122960d2 = {"com/expedia/bookings/util/DelegatesKt$notNullAndObservable$1", "Lcom/expedia/bookings/util/NotNullObservableProperty;", "newValue", "", "afterChange", "(Ljava/lang/Object;)V", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget$a */
    public static final class C9505a extends NotNullObservableProperty<InterfaceC67911a> {
        public C9505a() {
        }

        @Override // com.expedia.bookings.util.NotNullObservableProperty
        public void afterChange(InterfaceC67911a newValue) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget = StepIndicatorWithPriceWidget.this;
            stepIndicatorWithPriceWidget.m37176e(stepIndicatorWithPriceWidget.getStepIndicatorWidgetVM());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StepIndicatorWithPriceWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.stepIndicatorWidgetVM = new C9505a();
        this.stepIndicator = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorWithPriceWidget.m37175g(this.f246296d);
            }
        });
        this.priceItem = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: q43.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return StepIndicatorWithPriceWidget.m37174f(this.f246297d);
            }
        });
        View.inflate(context, C9494R.layout.step_indicator_widget_with_price, this);
    }

    /* renamed from: f */
    public static final StepIndicatorPriceItem m37174f(StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget) {
        return (StepIndicatorPriceItem) stepIndicatorWithPriceWidget.findViewById(C9494R.id.priceItem);
    }

    /* renamed from: g */
    public static final StepIndicatorWidget m37175g(StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget) {
        return (StepIndicatorWidget) stepIndicatorWithPriceWidget.findViewById(C9494R.id.stepIndicatorWidgetWithPrice);
    }

    private final StepIndicatorPriceItem getPriceItem() {
        Object value = this.priceItem.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StepIndicatorPriceItem) value;
    }

    private final StepIndicatorWidget getStepIndicator() {
        Object value = this.stepIndicator.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (StepIndicatorWidget) value;
    }

    /* renamed from: e */
    public final void m37176e(InterfaceC67911a viewModel) throws Resources.NotFoundException {
        PriceLockUp priceLockUp = viewModel.getPriceLockUp();
        if (priceLockUp != null) {
            getPriceItem().m37169i(priceLockUp, viewModel.getStepIndicatorWidgetVM().getBadgeIconId());
            getPriceItem().setContentDescription(priceLockUp.getA11yPrice());
            getPriceItem().setVisibility(0);
        }
        getPriceItem().measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        viewModel.getStepIndicatorWidgetVM().m168362f(getContext().getResources().getDimensionPixelSize(C18515R.dimen.spacing__2x));
        getStepIndicator().setStepIndicatorWidgetVM(viewModel.getStepIndicatorWidgetVM());
    }

    @NotNull
    public final InterfaceC67911a getStepIndicatorWidgetVM() {
        return (InterfaceC67911a) this.stepIndicatorWidgetVM.getValue(this, f46534g[0]);
    }

    public final void setStepIndicatorWidgetVM(@NotNull InterfaceC67911a interfaceC67911a) {
        Intrinsics.checkNotNullParameter(interfaceC67911a, "<set-?>");
        this.stepIndicatorWidgetVM.setValue(this, f46534g[0], interfaceC67911a);
    }
}
