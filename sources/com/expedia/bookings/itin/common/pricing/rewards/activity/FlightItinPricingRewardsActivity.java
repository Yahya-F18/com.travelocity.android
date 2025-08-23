package com.expedia.bookings.itin.common.pricing.rewards.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.itin.common.ItinToolbar;
import com.expedia.bookings.itin.common.cancelledmessage.CancelledMessageWidget;
import com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceView;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingSummaryRewardsView;
import com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptWidget;
import com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidget;
import com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidget;
import com.expedia.bookings.itin.flight.pricingRewards.summary.FlightItinPriceSummaryWidget;
import com.expedia.bookings.itin.flight.pricingRewards.totalPrice.FlightItinPricingRewardsTotalPriceWidget;
import com.expedia.bookings.itin.triplist.TripProductItemView;
import com.expedia.bookings.itin.utils.navigation.Intentable;
import com.expedia.bookings.itin.utils.navigation.ItinActivity;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expedia.bookings.itin.utils.navigation.ItinIdentifierGsonParserInterface;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* compiled from: FlightItinPricingRewardsActivity.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 L2\u00020\u00012\u00020\u0002:\u0001LB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010F\u001a\u00020G2\b\u0010H\u001a\u0004\u0018\u00010IH\u0014J\b\u0010J\u001a\u00020GH\u0017J\b\u0010K\u001a\u00020GH\u0002R\u001b\u0010\u0005\u001a\u00020\u00068FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u0007\u0010\bR\u001b\u0010\u000b\u001a\u00020\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0010\u001a\u00020\u00118FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\n\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0015\u001a\u00020\u00168FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\n\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u001b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\n\u001a\u0004\b\u001c\u0010\u001dR\u001b\u0010\u001f\u001a\u00020 8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\n\u001a\u0004\b!\u0010\"R\u001b\u0010$\u001a\u00020%8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b(\u0010\n\u001a\u0004\b&\u0010'R\u001b\u0010)\u001a\u00020*8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\n\u001a\u0004\b+\u0010,R\u001b\u0010.\u001a\u00020/8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\n\u001a\u0004\b0\u00101R\u001b\u00103\u001a\u0002048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\n\u001a\u0004\b5\u00106R\u001b\u00108\u001a\u0002098FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b<\u0010\n\u001a\u0004\b:\u0010;R+\u0010?\u001a\u00020>2\u0006\u0010=\u001a\u00020>8F@GX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bD\u0010E\u001a\u0004\b@\u0010A\"\u0004\bB\u0010C¨\u0006M"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "Lcom/expedia/bookings/itin/utils/navigation/ItinActivity;", "<init>", "()V", "toolbar", "Lcom/expedia/bookings/itin/common/ItinToolbar;", "getToolbar", "()Lcom/expedia/bookings/itin/common/ItinToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "cancelledTripWidget", "Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidget;", "getCancelledTripWidget", "()Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidget;", "cancelledTripWidget$delegate", "pastTripWidget", "Lcom/expedia/bookings/itin/triplist/TripProductItemView;", "getPastTripWidget", "()Lcom/expedia/bookings/itin/triplist/TripProductItemView;", "pastTripWidget$delegate", "flightItinPriceSummaryWidget", "Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidget;", "getFlightItinPriceSummaryWidget", "()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidget;", "flightItinPriceSummaryWidget$delegate", "viewReceiptButton", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptWidget;", "getViewReceiptButton", "()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptWidget;", "viewReceiptButton$delegate", "bundleDescriptionView", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", "getBundleDescriptionView", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", "bundleDescriptionView$delegate", "subtotalWidget", "Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidget;", "getSubtotalWidget", "()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidget;", "subtotalWidget$delegate", "rewardsView", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingSummaryRewardsView;", "getRewardsView", "()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingSummaryRewardsView;", "rewardsView$delegate", "totalPriceWidget", "Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidget;", "getTotalPriceWidget", "()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidget;", "totalPriceWidget$delegate", "additionalInfoWidget", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidget;", "getAdditionalInfoWidget", "()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidget;", "additionalInfoWidget$delegate", "activeInsuranceView", "Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceView;", "getActiveInsuranceView", "()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceView;", "activeInsuranceView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "finishActivity", "Companion", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class FlightItinPricingRewardsActivity extends AbstractAppCompatActivity implements ItinActivity {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "toolbar", "getToolbar()Lcom/expedia/bookings/itin/common/ItinToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "cancelledTripWidget", "getCancelledTripWidget()Lcom/expedia/bookings/itin/common/cancelledmessage/CancelledMessageWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "pastTripWidget", "getPastTripWidget()Lcom/expedia/bookings/itin/triplist/TripProductItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "flightItinPriceSummaryWidget", "getFlightItinPriceSummaryWidget()Lcom/expedia/bookings/itin/flight/pricingRewards/summary/FlightItinPriceSummaryWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "viewReceiptButton", "getViewReceiptButton()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "bundleDescriptionView", "getBundleDescriptionView()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "subtotalWidget", "getSubtotalWidget()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "rewardsView", "getRewardsView()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingSummaryRewardsView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "totalPriceWidget", "getTotalPriceWidget()Lcom/expedia/bookings/itin/flight/pricingRewards/totalPrice/FlightItinPricingRewardsTotalPriceWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "additionalInfoWidget", "getAdditionalInfoWidget()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightItinPricingRewardsActivity.class, "activeInsuranceView", "getActiveInsuranceView()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(FlightItinPricingRewardsActivity.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivityViewModel;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar = KotterKnifeKt.bindView(this, C9867R.id.widget_itin_toolbar);

    /* renamed from: cancelledTripWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty cancelledTripWidget = KotterKnifeKt.bindView(this, C9867R.id.trip_folder_cancelled_reservation_message);

    /* renamed from: pastTripWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pastTripWidget = KotterKnifeKt.bindView(this, C9867R.id.trip_folder_past_product_widget);

    /* renamed from: flightItinPriceSummaryWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty flightItinPriceSummaryWidget = KotterKnifeKt.bindView(this, C9867R.id.flight_itin_price_summary_widget);

    /* renamed from: viewReceiptButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewReceiptButton = KotterKnifeKt.bindView(this, C9867R.id.widget_itin_view_receipt);

    /* renamed from: bundleDescriptionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bundleDescriptionView = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_bundle_description_view);

    /* renamed from: subtotalWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtotalWidget = KotterKnifeKt.bindView(this, C9867R.id.pricing_rewards_pay_with_points_widget);

    /* renamed from: rewardsView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rewardsView = KotterKnifeKt.bindView(this, C9867R.id.flight_itin_pricing_summary_rewards_view);

    /* renamed from: totalPriceWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceWidget = KotterKnifeKt.bindView(this, C9867R.id.pricing_rewards_total_widget);

    /* renamed from: additionalInfoWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalInfoWidget = KotterKnifeKt.bindView(this, C9867R.id.additional_info_button);

    /* renamed from: activeInsuranceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activeInsuranceView = KotterKnifeKt.bindView(this, C9867R.id.flight_itin_active_insurance_widget);

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel = new NotNullObservableProperty<FlightItinPricingRewardsActivityViewModel>() { // from class: com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivity$special$$inlined$notNullAndObservable$1
        @Override // com.expedia.util.NotNullObservableProperty
        public void afterChange(FlightItinPricingRewardsActivityViewModel newValue) {
            Intrinsics.checkNotNullParameter(newValue, "newValue");
            C78332b<Unit> finishActivitySubject = newValue.getFinishActivitySubject();
            final FlightItinPricingRewardsActivity flightItinPricingRewardsActivity = this.this$0;
            finishActivitySubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.rewards.activity.FlightItinPricingRewardsActivity$viewModel$2$1
                @Override // zs3.InterfaceC88517g
                public final void accept(Unit unit) {
                    flightItinPricingRewardsActivity.finishActivity();
                }
            });
        }
    };

    /* compiled from: FlightItinPricingRewardsActivity.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J(\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/rewards/activity/FlightItinPricingRewardsActivity$Companion;", "Lcom/expedia/bookings/itin/utils/navigation/Intentable;", "<init>", "()V", "createIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinIdentifierGsonParser", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "shouldFetchLatest", "", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion implements Intentable {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.expedia.bookings.itin.utils.navigation.Intentable
        @NotNull
        public Intent createIntent(@NotNull Context context, @NotNull ItinIdentifier itinIdentifier, @NotNull ItinIdentifierGsonParserInterface itinIdentifierGsonParser, boolean shouldFetchLatest) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
            Intrinsics.checkNotNullParameter(itinIdentifierGsonParser, "itinIdentifierGsonParser");
            Intent intent = new Intent(context, (Class<?>) FlightItinPricingRewardsActivity.class);
            intent.putExtra("ITIN_IDENTIFIER", itinIdentifierGsonParser.toJson(itinIdentifier));
            return intent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void finishActivity() {
        finish();
        overridePendingTransition(C10001R.anim.slide_in_left_complete, C10001R.anim.slide_out_right_no_fill_after);
    }

    @NotNull
    public final ItinActiveInsuranceView getActiveInsuranceView() {
        return (ItinActiveInsuranceView) this.activeInsuranceView.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final ItinPricingRewardsAdditionalInfoWidget getAdditionalInfoWidget() {
        return (ItinPricingRewardsAdditionalInfoWidget) this.additionalInfoWidget.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final ItinPricingBundleView getBundleDescriptionView() {
        return (ItinPricingBundleView) this.bundleDescriptionView.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final CancelledMessageWidget getCancelledTripWidget() {
        return (CancelledMessageWidget) this.cancelledTripWidget.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final FlightItinPriceSummaryWidget getFlightItinPriceSummaryWidget() {
        return (FlightItinPriceSummaryWidget) this.flightItinPriceSummaryWidget.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TripProductItemView getPastTripWidget() {
        return (TripProductItemView) this.pastTripWidget.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ItinPricingSummaryRewardsView getRewardsView() {
        return (ItinPricingSummaryRewardsView) this.rewardsView.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final ItinPricingRewardsSubtotalWidget getSubtotalWidget() {
        return (ItinPricingRewardsSubtotalWidget) this.subtotalWidget.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final ItinToolbar getToolbar() {
        return (ItinToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final FlightItinPricingRewardsTotalPriceWidget getTotalPriceWidget() {
        return (FlightItinPricingRewardsTotalPriceWidget) this.totalPriceWidget.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final FlightItinPricingRewardsActivityViewModel getViewModel() {
        return (FlightItinPricingRewardsActivityViewModel) this.viewModel.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final ItinViewReceiptWidget getViewReceiptButton() {
        return (ItinViewReceiptWidget) this.viewReceiptButton.getValue(this, $$delegatedProperties[4]);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        finishActivity();
    }

    @Override // com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9867R.layout.flight_itin_pricing_reward);
        getToolbar().setViewModel(getViewModel().getToolbarViewModel());
        getCancelledTripWidget().setViewModel(getViewModel().getCancelledMessageWidgetViewModel());
        getPastTripWidget().setViewModel(getViewModel().getPastWidgetViewModel());
        getFlightItinPriceSummaryWidget().setViewModel(getViewModel().getFlightItinPriceSummaryWidgetViewModel());
        getViewReceiptButton().setViewModel(getViewModel().getViewReceiptViewModel());
        getSubtotalWidget().setViewModel(getViewModel().getSubtotalWidgetViewModel());
        getRewardsView().setViewModel(getViewModel().getRewardsViewModel());
        getBundleDescriptionView().setViewModel(getViewModel().getPricingBundleDescriptionViewModel());
        getTotalPriceWidget().setViewModel(getViewModel().getTotalPriceWidgetViewModel());
        getAdditionalInfoWidget().setViewModel(getViewModel().getAdditionalInfoWidgetViewModel());
        getActiveInsuranceView().setViewModel(getViewModel().getItinActiveInsuranceViewModel());
    }

    public final void setViewModel(@NotNull FlightItinPricingRewardsActivityViewModel flightItinPricingRewardsActivityViewModel) {
        Intrinsics.checkNotNullParameter(flightItinPricingRewardsActivityViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[11], flightItinPricingRewardsActivityViewModel);
    }
}
