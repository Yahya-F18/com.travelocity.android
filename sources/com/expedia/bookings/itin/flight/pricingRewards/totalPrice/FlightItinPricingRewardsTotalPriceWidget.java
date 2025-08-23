package com.expedia.bookings.itin.flight.pricingRewards.totalPrice;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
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

/* compiled from: FlightItinPricingRewardsTotalPriceWidget.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR+\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00128F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "totalPriceText", "Lcom/eg/android/ui/components/TextView;", "getTotalPriceText", "()Lcom/eg/android/ui/components/TextView;", "totalPriceText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "currencyDisclaimerText", "getCurrencyDisclaimerText", "currencyDisclaimerText$delegate", "<set-?>", "Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsTotalPriceWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsTotalPriceWidget.class, "totalPriceText", "getTotalPriceText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsTotalPriceWidget.class, "currencyDisclaimerText", "getCurrencyDisclaimerText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FlightItinPricingRewardsTotalPriceWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: currencyDisclaimerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty currencyDisclaimerText;

    /* renamed from: totalPriceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightItinPricingRewardsTotalPriceWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.totalPriceText = KotterKnifeKt.bindView(this, C9867R.id.total_price_text);
        this.currencyDisclaimerText = KotterKnifeKt.bindView(this, C9867R.id.currency_disclaimer_text);
        this.viewModel = new NotNullObservableProperty<FlightItinPricingRewardsTotalPriceWidgetViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(FlightItinPricingRewardsTotalPriceWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                FlightItinPricingRewardsTotalPriceWidgetViewModel flightItinPricingRewardsTotalPriceWidgetViewModel = newValue;
                ObservableViewExtensionsKt.subscribeText(flightItinPricingRewardsTotalPriceWidgetViewModel.getTotalPriceTextSubject(), this.this$0.getTotalPriceText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(flightItinPricingRewardsTotalPriceWidgetViewModel.getCurrencyDisclaimerTextSubject(), this.this$0.getCurrencyDisclaimerText());
            }
        };
        View.inflate(context, C9867R.layout.flight_itin_pricing_rewards_total_price_widget, this);
    }

    @NotNull
    public final TextView getCurrencyDisclaimerText() {
        return (TextView) this.currencyDisclaimerText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getTotalPriceText() {
        return (TextView) this.totalPriceText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final FlightItinPricingRewardsTotalPriceWidgetViewModel getViewModel() {
        return (FlightItinPricingRewardsTotalPriceWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull FlightItinPricingRewardsTotalPriceWidgetViewModel flightItinPricingRewardsTotalPriceWidgetViewModel) {
        Intrinsics.checkNotNullParameter(flightItinPricingRewardsTotalPriceWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], flightItinPricingRewardsTotalPriceWidgetViewModel);
    }
}
