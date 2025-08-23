package com.expedia.bookings.itin.flight.pricingRewards.summary;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainer;
import com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainerViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPriceSummaryWidget.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPriceSummaryWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(FlightItinPriceSummaryWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightItinPriceSummaryWidget(@NotNull final Context context, final AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<FlightItinPriceSummaryWidgetViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightItinPriceSummaryWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                FlightItinPriceSummaryWidgetViewModel flightItinPriceSummaryWidgetViewModel = newValue;
                ObservableViewExtensionsKt.subscribeVisibility(flightItinPriceSummaryWidgetViewModel.getPriceSummaryWidgetVisibilitySubject(), this.this$0);
                C78332b<FlightItinPricingContainerViewModel> createFlightPricingContainerSubject = flightItinPriceSummaryWidgetViewModel.getCreateFlightPricingContainerSubject();
                final Context context2 = context;
                final AttributeSet attributeSet2 = attributeSet;
                final FlightItinPriceSummaryWidget flightItinPriceSummaryWidget = this.this$0;
                createFlightPricingContainerSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(FlightItinPricingContainerViewModel flightItinPricingContainerViewModel) {
                        FlightItinPricingContainer flightItinPricingContainer = new FlightItinPricingContainer(context2, attributeSet2);
                        flightItinPricingContainer.setViewModel(flightItinPricingContainerViewModel);
                        flightItinPriceSummaryWidget.addView(flightItinPricingContainer);
                    }
                });
                final FlightItinPriceSummaryWidget flightItinPriceSummaryWidget2 = this.this$0;
                flightItinPriceSummaryWidgetViewModel.setClearFlightPricingContainerCompletion(new Function0<Unit>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidget$viewModel$2$2
                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        flightItinPriceSummaryWidget2.removeAllViews();
                    }
                });
            }
        };
    }

    @NotNull
    public final FlightItinPriceSummaryWidgetViewModel getViewModel() {
        return (FlightItinPriceSummaryWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull FlightItinPriceSummaryWidgetViewModel flightItinPriceSummaryWidgetViewModel) {
        Intrinsics.checkNotNullParameter(flightItinPriceSummaryWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], flightItinPriceSummaryWidgetViewModel);
    }
}
