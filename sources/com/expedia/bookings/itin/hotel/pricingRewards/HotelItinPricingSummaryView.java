package com.expedia.bookings.itin.hotel.pricingRewards;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.PriceSummaryItemView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: HotelItinPricingSummaryView.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010_\u001a\u00020`H\u0014R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0016\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0014R\u001b\u0010\u0019\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u0014R\u001b\u0010\u001c\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001d\u0010\u0014R\u001b\u0010\u001f\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b \u0010\u0014R\u001b\u0010\"\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b#\u0010\u0014R\u001b\u0010%\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\r\u001a\u0004\b&\u0010\u0014R\u001b\u0010(\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\r\u001a\u0004\b)\u0010\u0014R\u001b\u0010+\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\r\u001a\u0004\b,\u0010\u0014R\u001b\u0010.\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\r\u001a\u0004\b/\u0010\u0014R\u001b\u00101\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b3\u0010\r\u001a\u0004\b2\u0010\u0014R\u001b\u00104\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b8\u0010\r\u001a\u0004\b6\u00107R\u001b\u00109\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\r\u001a\u0004\b:\u0010\u0014R\u001b\u0010<\u001a\u0002058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\r\u001a\u0004\b=\u00107R\u001b\u0010?\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\r\u001a\u0004\b@\u0010\u0014R\u001b\u0010B\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\r\u001a\u0004\bC\u0010\u0014R\u001b\u0010E\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bI\u0010\r\u001a\u0004\bG\u0010HR\u001b\u0010J\u001a\u00020F8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\r\u001a\u0004\bK\u0010HR\u001b\u0010M\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\r\u001a\u0004\bN\u0010\u000bR\u001b\u0010P\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\r\u001a\u0004\bQ\u0010\u000bR\u001b\u0010S\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\r\u001a\u0004\bT\u0010\u000bR+\u0010X\u001a\u00020W2\u0006\u0010V\u001a\u00020W8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b]\u0010^\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\¨\u0006a"}, m122960d2 = {"Lcom/expedia/bookings/itin/hotel/pricingRewards/HotelItinPricingSummaryView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "priceBreakdownContainerView", "Landroid/widget/LinearLayout;", "getPriceBreakdownContainerView", "()Landroid/widget/LinearLayout;", "priceBreakdownContainerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "payNowFeeContainerView", "getPayNowFeeContainerView", "payNowFeeContainerView$delegate", "multipleGuestView", "Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", "getMultipleGuestView", "()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", "multipleGuestView$delegate", "taxesView", "getTaxesView", "taxesView$delegate", "couponsView", "getCouponsView", "couponsView$delegate", "pointsView", "getPointsView", "pointsView$delegate", "insurancePayNowView", "getInsurancePayNowView", "insurancePayNowView$delegate", "totalPaidToBrandView", "getTotalPaidToBrandView", "totalPaidToBrandView$delegate", "payNowSubTotalView", "getPayNowSubTotalView", "payNowSubTotalView$delegate", "payNowTotalPaidToBrandView", "getPayNowTotalPaidToBrandView", "payNowTotalPaidToBrandView$delegate", "payNowTotalPaidToHotelView", "getPayNowTotalPaidToHotelView", "payNowTotalPaidToHotelView$delegate", "insurancePayLaterView", "getInsurancePayLaterView", "insurancePayLaterView$delegate", "totalPaidToHotelView", "getTotalPaidToHotelView", "totalPaidToHotelView$delegate", "priceSummaryDivider", "Landroid/view/View;", "getPriceSummaryDivider", "()Landroid/view/View;", "priceSummaryDivider$delegate", "subTotalView", "getSubTotalView", "subTotalView$delegate", "subTotalDividerView", "getSubTotalDividerView", "subTotalDividerView$delegate", "totalPriceView", "getTotalPriceView", "totalPriceView$delegate", "totalPricePosCurrencyView", "getTotalPricePosCurrencyView", "totalPricePosCurrencyView$delegate", "agencyDisclaimerText", "Lcom/eg/android/ui/components/TextView;", "getAgencyDisclaimerText", "()Lcom/eg/android/ui/components/TextView;", "agencyDisclaimerText$delegate", "currencyDisclaimerView", "getCurrencyDisclaimerView", "currencyDisclaimerView$delegate", "additionalPriceInfoButton", "getAdditionalPriceInfoButton", "additionalPriceInfoButton$delegate", "feesContainerView", "getFeesContainerView", "feesContainerView$delegate", "payNowFeesContainerView", "getPayNowFeesContainerView", "payNowFeesContainerView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "onFinishInflate", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelItinPricingSummaryView extends CardView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "priceBreakdownContainerView", "getPriceBreakdownContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "payNowFeeContainerView", "getPayNowFeeContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "multipleGuestView", "getMultipleGuestView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "taxesView", "getTaxesView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "couponsView", "getCouponsView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "pointsView", "getPointsView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "insurancePayNowView", "getInsurancePayNowView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "totalPaidToBrandView", "getTotalPaidToBrandView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "payNowSubTotalView", "getPayNowSubTotalView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "payNowTotalPaidToBrandView", "getPayNowTotalPaidToBrandView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "payNowTotalPaidToHotelView", "getPayNowTotalPaidToHotelView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "insurancePayLaterView", "getInsurancePayLaterView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "totalPaidToHotelView", "getTotalPaidToHotelView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "priceSummaryDivider", "getPriceSummaryDivider()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "subTotalView", "getSubTotalView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "subTotalDividerView", "getSubTotalDividerView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "totalPriceView", "getTotalPriceView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "totalPricePosCurrencyView", "getTotalPricePosCurrencyView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "agencyDisclaimerText", "getAgencyDisclaimerText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "currencyDisclaimerView", "getCurrencyDisclaimerView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "additionalPriceInfoButton", "getAdditionalPriceInfoButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "feesContainerView", "getFeesContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelItinPricingSummaryView.class, "payNowFeesContainerView", "getPayNowFeesContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelItinPricingSummaryView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/hotel/pricingRewards/IHotelItinPricingSummaryViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: additionalPriceInfoButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalPriceInfoButton;

    /* renamed from: agencyDisclaimerText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty agencyDisclaimerText;

    /* renamed from: couponsView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty couponsView;

    /* renamed from: currencyDisclaimerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty currencyDisclaimerView;

    /* renamed from: feesContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty feesContainerView;

    /* renamed from: insurancePayLaterView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty insurancePayLaterView;

    /* renamed from: insurancePayNowView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty insurancePayNowView;

    /* renamed from: multipleGuestView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty multipleGuestView;

    /* renamed from: payNowFeeContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowFeeContainerView;

    /* renamed from: payNowFeesContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowFeesContainerView;

    /* renamed from: payNowSubTotalView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowSubTotalView;

    /* renamed from: payNowTotalPaidToBrandView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowTotalPaidToBrandView;

    /* renamed from: payNowTotalPaidToHotelView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowTotalPaidToHotelView;

    /* renamed from: pointsView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pointsView;

    /* renamed from: priceBreakdownContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceBreakdownContainerView;

    /* renamed from: priceSummaryDivider$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceSummaryDivider;

    /* renamed from: subTotalDividerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTotalDividerView;

    /* renamed from: subTotalView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTotalView;

    /* renamed from: taxesView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty taxesView;

    /* renamed from: totalPaidToBrandView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPaidToBrandView;

    /* renamed from: totalPaidToHotelView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPaidToHotelView;

    /* renamed from: totalPricePosCurrencyView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPricePosCurrencyView;

    /* renamed from: totalPriceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelItinPricingSummaryView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.priceBreakdownContainerView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_price_breakdown_container);
        this.payNowFeeContainerView = KotterKnifeKt.bindView(this, C9869R.id.pay_now_fee_container);
        this.multipleGuestView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_multiple_guest_view);
        this.taxesView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_taxes_fees_view);
        this.couponsView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_coupons_view);
        this.pointsView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_points_view);
        this.insurancePayNowView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_insurance_view);
        this.totalPaidToBrandView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_total_paid_to_brand);
        this.payNowSubTotalView = KotterKnifeKt.bindView(this, C9869R.id.pay_now_hotel_itin_pricing_summary_subtotal_w_points_view);
        this.payNowTotalPaidToBrandView = KotterKnifeKt.bindView(this, C9869R.id.pay_now_hotel_itin_pricing_summary_total_paid_to_brand);
        this.payNowTotalPaidToHotelView = KotterKnifeKt.bindView(this, C9869R.id.pay_now_hotel_itin_pricing_summary_total_paid_to_hotel);
        this.insurancePayLaterView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_insurance_pay_later_view);
        this.totalPaidToHotelView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_total_paid_to_hotel);
        this.priceSummaryDivider = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_divider);
        this.subTotalView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_subtotal_w_points_view);
        this.subTotalDividerView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_subtotal_w_points_divider);
        this.totalPriceView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_total_price);
        this.totalPricePosCurrencyView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_total_price_pos_currency);
        this.agencyDisclaimerText = KotterKnifeKt.bindView(this, C9869R.id.agency_disclaimer_text);
        this.currencyDisclaimerView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_currency_disclaimer);
        this.additionalPriceInfoButton = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_pricing_summary_additional_pricing_info_button);
        this.feesContainerView = KotterKnifeKt.bindView(this, C9869R.id.hotel_itin_fees_container);
        this.payNowFeesContainerView = KotterKnifeKt.bindView(this, C9869R.id.pay_now_hotel_itin_fees_container);
        this.viewModel = new NotNullObservableProperty<IHotelItinPricingSummaryViewModel>() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(IHotelItinPricingSummaryViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                IHotelItinPricingSummaryViewModel iHotelItinPricingSummaryViewModel = newValue;
                C78332b<ItinPricingRewardsPriceLineItem> totalPaidToBrandSubject = iHotelItinPricingSummaryViewModel.getTotalPaidToBrandSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView = this.this$0;
                totalPaidToBrandSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPaidToBrandView = hotelItinPricingSummaryView.getTotalPaidToBrandView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPaidToBrandView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        ViewExtensionsKt.setVisibility(hotelItinPricingSummaryView.getPriceSummaryDivider(), true);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> insurancePayLaterItemSubject = iHotelItinPricingSummaryViewModel.getInsurancePayLaterItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView2 = this.this$0;
                insurancePayLaterItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView insurancePayLaterView = hotelItinPricingSummaryView2.getInsurancePayLaterView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        insurancePayLaterView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> totalPaidToHotelSubject = iHotelItinPricingSummaryViewModel.getTotalPaidToHotelSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView3 = this.this$0;
                totalPaidToHotelSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPaidToHotelView = hotelItinPricingSummaryView3.getTotalPaidToHotelView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPaidToHotelView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<Unit> priceBreakdownResetSubject = iHotelItinPricingSummaryViewModel.getPriceBreakdownResetSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView4 = this.this$0;
                priceBreakdownResetSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        hotelItinPricingSummaryView4.getPriceBreakdownContainerView().removeAllViews();
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> priceBreakdownItemSubject = iHotelItinPricingSummaryViewModel.getPriceBreakdownItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView5 = this.this$0;
                priceBreakdownItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, hotelItinPricingSummaryView5.getPriceBreakdownContainerView(), false);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) viewInflate;
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        hotelItinPricingSummaryView5.getPriceBreakdownContainerView().addView(priceSummaryItemView);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> multipleGuestItemSubject = iHotelItinPricingSummaryViewModel.getMultipleGuestItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView6 = this.this$0;
                multipleGuestItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView multipleGuestView = hotelItinPricingSummaryView6.getMultipleGuestView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        multipleGuestView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<Unit> showFeePayNowContainer = iHotelItinPricingSummaryViewModel.getShowFeePayNowContainer();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView7 = this.this$0;
                showFeePayNowContainer.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        hotelItinPricingSummaryView7.getPayNowFeeContainerView().setVisibility(0);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> nowSubTotalItemItemSubject = iHotelItinPricingSummaryViewModel.getNowSubTotalItemItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView8 = this.this$0;
                nowSubTotalItemItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView payNowSubTotalView = hotelItinPricingSummaryView8.getPayNowSubTotalView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        payNowSubTotalView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> nowTotalPaidToBrandItemItemSubject = iHotelItinPricingSummaryViewModel.getNowTotalPaidToBrandItemItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView9 = this.this$0;
                nowTotalPaidToBrandItemItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView payNowTotalPaidToBrandView = hotelItinPricingSummaryView9.getPayNowTotalPaidToBrandView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        payNowTotalPaidToBrandView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> nowtotalDueToHotelItemSubject = iHotelItinPricingSummaryViewModel.getNowtotalDueToHotelItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView10 = this.this$0;
                nowtotalDueToHotelItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView payNowTotalPaidToHotelView = hotelItinPricingSummaryView10.getPayNowTotalPaidToHotelView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        payNowTotalPaidToHotelView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<List<ItinPricingRewardsPriceLineItem>> nowFeeItemsSubject = iHotelItinPricingSummaryViewModel.getNowFeeItemsSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView11 = this.this$0;
                nowFeeItemsSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<ItinPricingRewardsPriceLineItem> list) {
                        hotelItinPricingSummaryView11.getPayNowFeesContainerView().removeAllViews();
                        hotelItinPricingSummaryView11.getPayNowFeesContainerView().setVisibility(0);
                        Intrinsics.m123812g(list);
                        List<ItinPricingRewardsPriceLineItem> list2 = list;
                        HotelItinPricingSummaryView hotelItinPricingSummaryView12 = hotelItinPricingSummaryView11;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                        for (ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem : list2) {
                            PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, hotelItinPricingSummaryView12.getPriceBreakdownContainerView(), false);
                            priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                            arrayList.add(priceSummaryItemView);
                        }
                        HotelItinPricingSummaryView hotelItinPricingSummaryView13 = hotelItinPricingSummaryView11;
                        Iterator<T> it = arrayList.iterator();
                        while (it.hasNext()) {
                            hotelItinPricingSummaryView13.getPayNowFeesContainerView().addView((PriceSummaryItemView) it.next());
                        }
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> taxesItemSubject = iHotelItinPricingSummaryViewModel.getTaxesItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView12 = this.this$0;
                taxesItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView taxesView = hotelItinPricingSummaryView12.getTaxesView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        taxesView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<List<ItinPricingRewardsPriceLineItem>> feeItemsSubject = iHotelItinPricingSummaryViewModel.getFeeItemsSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView13 = this.this$0;
                feeItemsSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<ItinPricingRewardsPriceLineItem> list) {
                        hotelItinPricingSummaryView13.getFeesContainerView().removeAllViews();
                        hotelItinPricingSummaryView13.getFeesContainerView().setVisibility(0);
                        Intrinsics.m123812g(list);
                        List<ItinPricingRewardsPriceLineItem> list2 = list;
                        HotelItinPricingSummaryView hotelItinPricingSummaryView14 = hotelItinPricingSummaryView13;
                        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                        for (ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem : list2) {
                            PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, hotelItinPricingSummaryView14.getPriceBreakdownContainerView(), false);
                            priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                            arrayList.add(priceSummaryItemView);
                        }
                        HotelItinPricingSummaryView hotelItinPricingSummaryView15 = hotelItinPricingSummaryView13;
                        Iterator<T> it = arrayList.iterator();
                        while (it.hasNext()) {
                            hotelItinPricingSummaryView15.getFeesContainerView().addView((PriceSummaryItemView) it.next());
                        }
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> couponsItemSubject = iHotelItinPricingSummaryViewModel.getCouponsItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView14 = this.this$0;
                final Context context2 = context;
                couponsItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView couponsView = hotelItinPricingSummaryView14.getCouponsView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        couponsView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(context2.getString(C9867R.string.itin_minus_price_cont_desc));
                        sb4.append(StringsKt.m130280D0(itinPricingRewardsPriceLineItem.getPriceString(), FlightsConstants.MINUS_OPERATOR));
                        hotelItinPricingSummaryView14.getCouponsView().getPriceTextView().setContentDescription(sb4);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> pointsItemSubject = iHotelItinPricingSummaryViewModel.getPointsItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView15 = this.this$0;
                final Context context3 = context;
                pointsItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$15
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView pointsView = hotelItinPricingSummaryView15.getPointsView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        pointsView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(context3.getString(C9867R.string.itin_minus_price_cont_desc));
                        sb4.append(StringsKt.m130280D0(itinPricingRewardsPriceLineItem.getPriceString(), FlightsConstants.MINUS_OPERATOR));
                        hotelItinPricingSummaryView15.getPointsView().getPriceTextView().setContentDescription(sb4);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> insurancePayNowItemSubject = iHotelItinPricingSummaryViewModel.getInsurancePayNowItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView16 = this.this$0;
                insurancePayNowItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$16
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView insurancePayNowView = hotelItinPricingSummaryView16.getInsurancePayNowView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        insurancePayNowView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> subTotalItemSubject = iHotelItinPricingSummaryViewModel.getSubTotalItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView17 = this.this$0;
                subTotalItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$17
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView subTotalView = hotelItinPricingSummaryView17.getSubTotalView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        subTotalView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        hotelItinPricingSummaryView17.getSubTotalDividerView().setVisibility(0);
                    }
                });
                C78332b<String> currencyDisclaimerSubject = iHotelItinPricingSummaryViewModel.getCurrencyDisclaimerSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView18 = this.this$0;
                currencyDisclaimerSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$18
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        hotelItinPricingSummaryView18.getCurrencyDisclaimerView().setVisibility(0);
                        hotelItinPricingSummaryView18.getCurrencyDisclaimerView().setText(str);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> totalPriceItemSubject = iHotelItinPricingSummaryViewModel.getTotalPriceItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView19 = this.this$0;
                totalPriceItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$19
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPriceView = hotelItinPricingSummaryView19.getTotalPriceView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPriceView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> totalPriceInPosCurrencyItemSubject = iHotelItinPricingSummaryViewModel.getTotalPriceInPosCurrencyItemSubject();
                final HotelItinPricingSummaryView hotelItinPricingSummaryView20 = this.this$0;
                totalPriceInPosCurrencyItemSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.hotel.pricingRewards.HotelItinPricingSummaryView$viewModel$2$20
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPricePosCurrencyView = hotelItinPricingSummaryView20.getTotalPricePosCurrencyView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPricePosCurrencyView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                ObservableViewExtensionsKt.subscribeTextAndVisibility(iHotelItinPricingSummaryViewModel.getAgencyDisclaimerSubject(), this.this$0.getAgencyDisclaimerText());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getAdditionalPriceInfoButton(), iHotelItinPricingSummaryViewModel.getAdditionalPricingInfoSubject());
            }
        };
    }

    @NotNull
    public final LinearLayout getAdditionalPriceInfoButton() {
        return (LinearLayout) this.additionalPriceInfoButton.getValue(this, $$delegatedProperties[20]);
    }

    @NotNull
    public final TextView getAgencyDisclaimerText() {
        return (TextView) this.agencyDisclaimerText.getValue(this, $$delegatedProperties[18]);
    }

    @NotNull
    public final PriceSummaryItemView getCouponsView() {
        return (PriceSummaryItemView) this.couponsView.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getCurrencyDisclaimerView() {
        return (TextView) this.currencyDisclaimerView.getValue(this, $$delegatedProperties[19]);
    }

    @NotNull
    public final LinearLayout getFeesContainerView() {
        return (LinearLayout) this.feesContainerView.getValue(this, $$delegatedProperties[21]);
    }

    @NotNull
    public final PriceSummaryItemView getInsurancePayLaterView() {
        return (PriceSummaryItemView) this.insurancePayLaterView.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final PriceSummaryItemView getInsurancePayNowView() {
        return (PriceSummaryItemView) this.insurancePayNowView.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final PriceSummaryItemView getMultipleGuestView() {
        return (PriceSummaryItemView) this.multipleGuestView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LinearLayout getPayNowFeeContainerView() {
        return (LinearLayout) this.payNowFeeContainerView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LinearLayout getPayNowFeesContainerView() {
        return (LinearLayout) this.payNowFeesContainerView.getValue(this, $$delegatedProperties[22]);
    }

    @NotNull
    public final PriceSummaryItemView getPayNowSubTotalView() {
        return (PriceSummaryItemView) this.payNowSubTotalView.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final PriceSummaryItemView getPayNowTotalPaidToBrandView() {
        return (PriceSummaryItemView) this.payNowTotalPaidToBrandView.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final PriceSummaryItemView getPayNowTotalPaidToHotelView() {
        return (PriceSummaryItemView) this.payNowTotalPaidToHotelView.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final PriceSummaryItemView getPointsView() {
        return (PriceSummaryItemView) this.pointsView.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final LinearLayout getPriceBreakdownContainerView() {
        return (LinearLayout) this.priceBreakdownContainerView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final View getPriceSummaryDivider() {
        return (View) this.priceSummaryDivider.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final View getSubTotalDividerView() {
        return (View) this.subTotalDividerView.getValue(this, $$delegatedProperties[15]);
    }

    @NotNull
    public final PriceSummaryItemView getSubTotalView() {
        return (PriceSummaryItemView) this.subTotalView.getValue(this, $$delegatedProperties[14]);
    }

    @NotNull
    public final PriceSummaryItemView getTaxesView() {
        return (PriceSummaryItemView) this.taxesView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPaidToBrandView() {
        return (PriceSummaryItemView) this.totalPaidToBrandView.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPaidToHotelView() {
        return (PriceSummaryItemView) this.totalPaidToHotelView.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPricePosCurrencyView() {
        return (PriceSummaryItemView) this.totalPricePosCurrencyView.getValue(this, $$delegatedProperties[17]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPriceView() {
        return (PriceSummaryItemView) this.totalPriceView.getValue(this, $$delegatedProperties[16]);
    }

    @NotNull
    public final IHotelItinPricingSummaryViewModel getViewModel() {
        return (IHotelItinPricingSummaryViewModel) this.viewModel.getValue(this, $$delegatedProperties[23]);
    }

    @Override // android.view.View
    public void onFinishInflate() {
        AccessibilityUtil.appendRoleContDesc(getAdditionalPriceInfoButton(), getAdditionalPriceInfoButton().getContentDescription().toString(), C10001R.string.accessibility_cont_desc_role_button);
        super.onFinishInflate();
    }

    public final void setViewModel(@NotNull IHotelItinPricingSummaryViewModel iHotelItinPricingSummaryViewModel) {
        Intrinsics.checkNotNullParameter(iHotelItinPricingSummaryViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[23], iHotelItinPricingSummaryViewModel);
    }
}
