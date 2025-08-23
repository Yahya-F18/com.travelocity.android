package com.expedia.bookings.itin.car.pricingRewards;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.itin.common.PriceSummaryItemView;
import com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsPriceLineItem;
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
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: CarItinPricingSummaryView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u000bR\u001b\u0010\u0016\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u000bR\u001b\u0010\u0019\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u000bR\u001b\u0010\u001c\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\r\u001a\u0004\b\u001d\u0010\u000bR\u001b\u0010\u001f\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\r\u001a\u0004\b \u0010\u0011R\u001b\u0010\"\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\r\u001a\u0004\b$\u0010%R\u001b\u0010'\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\r\u001a\u0004\b(\u0010\u000bR\u001b\u0010*\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\r\u001a\u0004\b+\u0010\u000bR\u001b\u0010-\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b/\u0010\r\u001a\u0004\b.\u0010\u000bR\u001b\u00100\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b2\u0010\r\u001a\u0004\b1\u0010%R\u001b\u00103\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\r\u001a\u0004\b4\u0010\u000bR\u001b\u00106\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\r\u001a\u0004\b8\u00109R\u001b\u0010;\u001a\u0002078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b=\u0010\r\u001a\u0004\b<\u00109R\u001b\u0010>\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b@\u0010\r\u001a\u0004\b?\u0010\u0011R\u001b\u0010A\u001a\u00020B8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bE\u0010\r\u001a\u0004\bC\u0010DR+\u0010H\u001a\u00020G2\u0006\u0010F\u001a\u00020G8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bM\u0010N\u001a\u0004\bI\u0010J\"\u0004\bK\u0010L¨\u0006O"}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryView;", "Landroidx/cardview/widget/CardView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "totalPaidToExpediaView", "Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", "getTotalPaidToExpediaView", "()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", "totalPaidToExpediaView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "expediaCollectBreakdownContainerView", "Landroid/widget/LinearLayout;", "getExpediaCollectBreakdownContainerView", "()Landroid/widget/LinearLayout;", "expediaCollectBreakdownContainerView$delegate", "collisionDamagePlanView", "getCollisionDamagePlanView", "collisionDamagePlanView$delegate", "estimatedTotalDueAtCounterView", "getEstimatedTotalDueAtCounterView", "estimatedTotalDueAtCounterView$delegate", "basePriceCounterView", "getBasePriceCounterView", "basePriceCounterView$delegate", "taxesAndFeesCounterView", "getTaxesAndFeesCounterView", "taxesAndFeesCounterView$delegate", "equipmentBreakdownContainerView", "getEquipmentBreakdownContainerView", "equipmentBreakdownContainerView$delegate", "subTotalDividerView", "Landroid/view/View;", "getSubTotalDividerView", "()Landroid/view/View;", "subTotalDividerView$delegate", "taxesAndFeesSubTotalView", "getTaxesAndFeesSubTotalView", "taxesAndFeesSubTotalView$delegate", "subTotalView", "getSubTotalView", "subTotalView$delegate", "pointsView", "getPointsView", "pointsView$delegate", "totalPriceDividerView", "getTotalPriceDividerView", "totalPriceDividerView$delegate", "totalPriceView", "getTotalPriceView", "totalPriceView$delegate", "localCurrencyDisclaimerView", "Lcom/eg/android/ui/components/TextView;", "getLocalCurrencyDisclaimerView", "()Lcom/eg/android/ui/components/TextView;", "localCurrencyDisclaimerView$delegate", "currencyDisclaimerView", "getCurrencyDisclaimerView", "currencyDisclaimerView$delegate", "additionalPriceInfoButton", "getAdditionalPriceInfoButton", "additionalPriceInfoButton$delegate", "bundleDescriptionView", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", "getBundleDescriptionView", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", "bundleDescriptionView$delegate", "<set-?>", "Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarItinPricingSummaryView extends CardView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "totalPaidToExpediaView", "getTotalPaidToExpediaView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "expediaCollectBreakdownContainerView", "getExpediaCollectBreakdownContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "collisionDamagePlanView", "getCollisionDamagePlanView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "estimatedTotalDueAtCounterView", "getEstimatedTotalDueAtCounterView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "basePriceCounterView", "getBasePriceCounterView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "taxesAndFeesCounterView", "getTaxesAndFeesCounterView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "equipmentBreakdownContainerView", "getEquipmentBreakdownContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "subTotalDividerView", "getSubTotalDividerView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "taxesAndFeesSubTotalView", "getTaxesAndFeesSubTotalView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "subTotalView", "getSubTotalView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "pointsView", "getPointsView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "totalPriceDividerView", "getTotalPriceDividerView()Landroid/view/View;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "totalPriceView", "getTotalPriceView()Lcom/expedia/bookings/itin/common/PriceSummaryItemView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "localCurrencyDisclaimerView", "getLocalCurrencyDisclaimerView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "currencyDisclaimerView", "getCurrencyDisclaimerView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "additionalPriceInfoButton", "getAdditionalPriceInfoButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryView.class, "bundleDescriptionView", "getBundleDescriptionView()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CarItinPricingSummaryView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: additionalPriceInfoButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty additionalPriceInfoButton;

    /* renamed from: basePriceCounterView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty basePriceCounterView;

    /* renamed from: bundleDescriptionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bundleDescriptionView;

    /* renamed from: collisionDamagePlanView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty collisionDamagePlanView;

    /* renamed from: currencyDisclaimerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty currencyDisclaimerView;

    /* renamed from: equipmentBreakdownContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty equipmentBreakdownContainerView;

    /* renamed from: estimatedTotalDueAtCounterView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty estimatedTotalDueAtCounterView;

    /* renamed from: expediaCollectBreakdownContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty expediaCollectBreakdownContainerView;

    /* renamed from: localCurrencyDisclaimerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty localCurrencyDisclaimerView;

    /* renamed from: pointsView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pointsView;

    /* renamed from: subTotalDividerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTotalDividerView;

    /* renamed from: subTotalView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subTotalView;

    /* renamed from: taxesAndFeesCounterView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty taxesAndFeesCounterView;

    /* renamed from: taxesAndFeesSubTotalView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty taxesAndFeesSubTotalView;

    /* renamed from: totalPaidToExpediaView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPaidToExpediaView;

    /* renamed from: totalPriceDividerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceDividerView;

    /* renamed from: totalPriceView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty totalPriceView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarItinPricingSummaryView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.totalPaidToExpediaView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_total_paid_to_expedia);
        this.expediaCollectBreakdownContainerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_expedia_collect_breakdown_container);
        this.collisionDamagePlanView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_collision_damage_plan);
        this.estimatedTotalDueAtCounterView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_estimated_total_due_at_counter);
        this.basePriceCounterView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_base_price_counter);
        this.taxesAndFeesCounterView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_taxes_and_fees_counter);
        this.equipmentBreakdownContainerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_equipment_breakdown_container);
        this.subTotalDividerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_subtotal_w_points_divider);
        this.taxesAndFeesSubTotalView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_taxes_and_fees_subtotal_view);
        this.subTotalView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_subtotal_w_points_view);
        this.pointsView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_points_view);
        this.totalPriceDividerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_total_price_divider);
        this.totalPriceView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_total_price);
        this.localCurrencyDisclaimerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_local_currency_disclaimer);
        this.currencyDisclaimerView = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_currency_disclaimer);
        this.additionalPriceInfoButton = KotterKnifeKt.bindView(this, C9867R.id.car_itin_pricing_summary_additional_pricing_info_button);
        this.bundleDescriptionView = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_bundle_description_view);
        this.viewModel = new NotNullObservableProperty<CarItinPricingSummaryViewModel>() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(CarItinPricingSummaryViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                CarItinPricingSummaryViewModel carItinPricingSummaryViewModel = newValue;
                C78332b<ItinPricingRewardsPriceLineItem> totalPaidToExpediaSubject = carItinPricingSummaryViewModel.getTotalPaidToExpediaSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView = this.this$0;
                totalPaidToExpediaSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPaidToExpediaView = carItinPricingSummaryView.getTotalPaidToExpediaView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPaidToExpediaView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView.getSubTotalDividerView(), true);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> expediaCollectBreakdownSubject = carItinPricingSummaryViewModel.getExpediaCollectBreakdownSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView2 = this.this$0;
                expediaCollectBreakdownSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, carItinPricingSummaryView2.getExpediaCollectBreakdownContainerView(), false);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) viewInflate;
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        carItinPricingSummaryView2.getExpediaCollectBreakdownContainerView().addView(priceSummaryItemView);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> collisionDamagePlanSubject = carItinPricingSummaryViewModel.getCollisionDamagePlanSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView3 = this.this$0;
                collisionDamagePlanSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView collisionDamagePlanView = carItinPricingSummaryView3.getCollisionDamagePlanView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        collisionDamagePlanView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> estimatedTotalDueAtCounterSubject = carItinPricingSummaryViewModel.getEstimatedTotalDueAtCounterSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView4 = this.this$0;
                estimatedTotalDueAtCounterSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$4
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView estimatedTotalDueAtCounterView = carItinPricingSummaryView4.getEstimatedTotalDueAtCounterView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        estimatedTotalDueAtCounterView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView4.getSubTotalDividerView(), true);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> basePriceCounterSubject = carItinPricingSummaryViewModel.getBasePriceCounterSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView5 = this.this$0;
                basePriceCounterSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$5
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView basePriceCounterView = carItinPricingSummaryView5.getBasePriceCounterView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        basePriceCounterView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> taxesAndFeesCounterSubject = carItinPricingSummaryViewModel.getTaxesAndFeesCounterSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView6 = this.this$0;
                taxesAndFeesCounterSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$6
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView taxesAndFeesCounterView = carItinPricingSummaryView6.getTaxesAndFeesCounterView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        taxesAndFeesCounterView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> equipmentBreakdownSubject = carItinPricingSummaryViewModel.getEquipmentBreakdownSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView7 = this.this$0;
                equipmentBreakdownSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$7
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_price_summary_item_view, carItinPricingSummaryView7.getEquipmentBreakdownContainerView(), false);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        PriceSummaryItemView priceSummaryItemView = (PriceSummaryItemView) viewInflate;
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        priceSummaryItemView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        carItinPricingSummaryView7.getEquipmentBreakdownContainerView().addView(priceSummaryItemView);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> subTotalSubject = carItinPricingSummaryViewModel.getSubTotalSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView8 = this.this$0;
                subTotalSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$8
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView subTotalView = carItinPricingSummaryView8.getSubTotalView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        subTotalView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView8.getTotalPriceDividerView(), true);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> taxesAndFeesSubTotalSubject = carItinPricingSummaryViewModel.getTaxesAndFeesSubTotalSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView9 = this.this$0;
                taxesAndFeesSubTotalSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$9
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView taxesAndFeesSubTotalView = carItinPricingSummaryView9.getTaxesAndFeesSubTotalView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        taxesAndFeesSubTotalView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> pointsSubject = carItinPricingSummaryViewModel.getPointsSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView10 = this.this$0;
                pointsSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$10
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView pointsView = carItinPricingSummaryView10.getPointsView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        pointsView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView10.getTotalPriceDividerView(), true);
                    }
                });
                C78332b<String> pointsContDescSubject = carItinPricingSummaryViewModel.getPointsContDescSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView11 = this.this$0;
                pointsContDescSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$11
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        carItinPricingSummaryView11.getPointsView().getPriceTextView().setContentDescription(str);
                    }
                });
                C78332b<ItinPricingRewardsPriceLineItem> totalPriceSubject = carItinPricingSummaryViewModel.getTotalPriceSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView12 = this.this$0;
                totalPriceSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$12
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ItinPricingRewardsPriceLineItem itinPricingRewardsPriceLineItem) {
                        PriceSummaryItemView totalPriceView = carItinPricingSummaryView12.getTotalPriceView();
                        Intrinsics.m123812g(itinPricingRewardsPriceLineItem);
                        totalPriceView.setupPriceLineItem(itinPricingRewardsPriceLineItem);
                    }
                });
                C78332b<String> localCurrencyDisclaimerSubject = carItinPricingSummaryViewModel.getLocalCurrencyDisclaimerSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView13 = this.this$0;
                localCurrencyDisclaimerSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$13
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView13.getLocalCurrencyDisclaimerView(), true);
                        carItinPricingSummaryView13.getLocalCurrencyDisclaimerView().setText(str);
                    }
                });
                C78332b<String> currencyDisclaimerSubject = carItinPricingSummaryViewModel.getCurrencyDisclaimerSubject();
                final CarItinPricingSummaryView carItinPricingSummaryView14 = this.this$0;
                currencyDisclaimerSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryView$viewModel$2$14
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        ViewExtensionsKt.setVisibility(carItinPricingSummaryView14.getCurrencyDisclaimerView(), true);
                        carItinPricingSummaryView14.getCurrencyDisclaimerView().setText(str);
                    }
                });
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getAdditionalPriceInfoButton(), carItinPricingSummaryViewModel.getAdditionalPricingInfoSubject());
                this.this$0.getBundleDescriptionView().setViewModel(carItinPricingSummaryViewModel.getItinPricingBundleDescriptionViewModel());
            }
        };
        View.inflate(context, C9867R.layout.car_itin_pricing_summary_section_view, this);
    }

    @NotNull
    public final LinearLayout getAdditionalPriceInfoButton() {
        return (LinearLayout) this.additionalPriceInfoButton.getValue(this, $$delegatedProperties[15]);
    }

    @NotNull
    public final PriceSummaryItemView getBasePriceCounterView() {
        return (PriceSummaryItemView) this.basePriceCounterView.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final ItinPricingBundleView getBundleDescriptionView() {
        return (ItinPricingBundleView) this.bundleDescriptionView.getValue(this, $$delegatedProperties[16]);
    }

    @NotNull
    public final PriceSummaryItemView getCollisionDamagePlanView() {
        return (PriceSummaryItemView) this.collisionDamagePlanView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getCurrencyDisclaimerView() {
        return (TextView) this.currencyDisclaimerView.getValue(this, $$delegatedProperties[14]);
    }

    @NotNull
    public final LinearLayout getEquipmentBreakdownContainerView() {
        return (LinearLayout) this.equipmentBreakdownContainerView.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final PriceSummaryItemView getEstimatedTotalDueAtCounterView() {
        return (PriceSummaryItemView) this.estimatedTotalDueAtCounterView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final LinearLayout getExpediaCollectBreakdownContainerView() {
        return (LinearLayout) this.expediaCollectBreakdownContainerView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getLocalCurrencyDisclaimerView() {
        return (TextView) this.localCurrencyDisclaimerView.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final PriceSummaryItemView getPointsView() {
        return (PriceSummaryItemView) this.pointsView.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final View getSubTotalDividerView() {
        return (View) this.subTotalDividerView.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final PriceSummaryItemView getSubTotalView() {
        return (PriceSummaryItemView) this.subTotalView.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final PriceSummaryItemView getTaxesAndFeesCounterView() {
        return (PriceSummaryItemView) this.taxesAndFeesCounterView.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final PriceSummaryItemView getTaxesAndFeesSubTotalView() {
        return (PriceSummaryItemView) this.taxesAndFeesSubTotalView.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPaidToExpediaView() {
        return (PriceSummaryItemView) this.totalPaidToExpediaView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final View getTotalPriceDividerView() {
        return (View) this.totalPriceDividerView.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final PriceSummaryItemView getTotalPriceView() {
        return (PriceSummaryItemView) this.totalPriceView.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final CarItinPricingSummaryViewModel getViewModel() {
        return (CarItinPricingSummaryViewModel) this.viewModel.getValue(this, $$delegatedProperties[17]);
    }

    public final void setViewModel(@NotNull CarItinPricingSummaryViewModel carItinPricingSummaryViewModel) {
        Intrinsics.checkNotNullParameter(carItinPricingSummaryViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[17], carItinPricingSummaryViewModel);
    }
}
