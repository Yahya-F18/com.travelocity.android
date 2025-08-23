package com.expedia.bookings.itin.flight.pricingRewards.summary.container;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.PriceSummaryItemView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: FlightItinPricingContainer.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u000f\u0010\u0010R+\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainer;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "flightTitle", "Landroid/widget/TextView;", "getFlightTitle", "()Landroid/widget/TextView;", "flightTitle$delegate", "Lkotlin/properties/ReadOnlyProperty;", "priceBreakdownContainer", "getPriceBreakdownContainer", "()Landroid/widget/LinearLayout;", "priceBreakdownContainer$delegate", "<set-?>", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPricingContainer extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingContainer.class, "flightTitle", "getFlightTitle()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingContainer.class, "priceBreakdownContainer", "getPriceBreakdownContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FlightItinPricingContainer.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/container/FlightItinPricingContainerViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: flightTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flightTitle;

    /* renamed from: priceBreakdownContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceBreakdownContainer;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightItinPricingContainer(@NotNull final Context context, final AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.flightTitle = KotterKnifeKt.bindView(this, C9867R.id.flight_title);
        this.priceBreakdownContainer = KotterKnifeKt.bindView(this, C9867R.id.price_breakdown_container);
        this.viewModel = new NotNullObservableProperty<FlightItinPricingContainerViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainer$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightItinPricingContainerViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                FlightItinPricingContainerViewModel flightItinPricingContainerViewModel = newValue;
                ObservableViewExtensionsKt.subscribeTextAndVisibility(flightItinPricingContainerViewModel.getTitleSubject(), this.this$0.getFlightTitle());
                C78332b<ItinPricingRewardsPriceLineItem> createPricingLabelSubject = flightItinPricingContainerViewModel.getCreatePricingLabelSubject();
                final Context context2 = context;
                final AttributeSet attributeSet2 = attributeSet;
                final FlightItinPricingContainer flightItinPricingContainer = this.this$0;
                createPricingLabelSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.flight.pricingRewards.summary.container.FlightItinPricingContainer$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, new PriceSummaryItemView(context2, attributeSet2), false);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) viewInflate;
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        flightItinPricingContainer.getPriceBreakdownContainer().addView(priceSummaryItemView);
                    }
                });
                flightItinPricingContainerViewModel.createLabels();
            }
        };
        View.inflate(context, C9867R.layout.flight_itin_pricing_container, this);
    }

    @NotNull
    public final TextView getFlightTitle() {
        return (TextView) this.flightTitle.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final LinearLayout getPriceBreakdownContainer() {
        return (LinearLayout) this.priceBreakdownContainer.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final FlightItinPricingContainerViewModel getViewModel() {
        return (FlightItinPricingContainerViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull FlightItinPricingContainerViewModel flightItinPricingContainerViewModel) {
        Intrinsics.checkNotNullParameter(flightItinPricingContainerViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], flightItinPricingContainerViewModel);
    }
}
