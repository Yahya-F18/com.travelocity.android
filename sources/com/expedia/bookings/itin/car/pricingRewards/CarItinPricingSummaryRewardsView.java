package com.expedia.bookings.itin.car.pricingRewards;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.itin.common.pricing.rewards.ItinPricingRewardsViewModel;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.views.EGDSButton;
import com.p063eg.android.p064ui.components.TextView;
import com.squareup.picasso.C20383s;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.Unit;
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

/* compiled from: CarItinPricingSummaryRewardsView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001a\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\r\u001a\u0004\b\u001b\u0010\u0018R\u001b\u0010\u001d\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001e\u0010\u0011R\u001b\u0010 \u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\r\u001a\u0004\b\"\u0010#R+\u0010'\u001a\u00020&2\u0006\u0010%\u001a\u00020&8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/itin/car/pricingRewards/CarItinPricingSummaryRewardsView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "rewardsLogoView", "Landroid/widget/ImageView;", "getRewardsLogoView", "()Landroid/widget/ImageView;", "rewardsLogoView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "earnedPointsText", "Lcom/eg/android/ui/components/TextView;", "getEarnedPointsText", "()Lcom/eg/android/ui/components/TextView;", "earnedPointsText$delegate", "basePointsText", "getBasePointsText", "basePointsText$delegate", "bonusPointsContainer", "getBonusPointsContainer", "()Landroid/widget/LinearLayout;", "bonusPointsContainer$delegate", "pendingPointsButton", "getPendingPointsButton", "pendingPointsButton$delegate", "pendingPointsButtonText", "getPendingPointsButtonText", "pendingPointsButtonText$delegate", "rewardsButton", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "getRewardsButton", "()Lcom/expediagroup/egds/components/core/views/EGDSButton;", "rewardsButton$delegate", "<set-?>", "Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarItinPricingSummaryRewardsView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "rewardsLogoView", "getRewardsLogoView()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "earnedPointsText", "getEarnedPointsText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "basePointsText", "getBasePointsText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "bonusPointsContainer", "getBonusPointsContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "pendingPointsButton", "getPendingPointsButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "pendingPointsButtonText", "getPendingPointsButtonText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "rewardsButton", "getRewardsButton()Lcom/expediagroup/egds/components/core/views/EGDSButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CarItinPricingSummaryRewardsView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/pricing/rewards/ItinPricingRewardsViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: basePointsText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty basePointsText;

    /* renamed from: bonusPointsContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bonusPointsContainer;

    /* renamed from: earnedPointsText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnedPointsText;

    /* renamed from: pendingPointsButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pendingPointsButton;

    /* renamed from: pendingPointsButtonText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty pendingPointsButtonText;

    /* renamed from: rewardsButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rewardsButton;

    /* renamed from: rewardsLogoView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rewardsLogoView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarItinPricingSummaryRewardsView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.rewardsLogoView = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_logo);
        this.earnedPointsText = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_points_earned);
        this.basePointsText = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_points_base);
        this.bonusPointsContainer = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_points_bonus_container);
        this.pendingPointsButton = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_pending_points_button);
        this.pendingPointsButtonText = KotterKnifeKt.bindView(this, C9867R.id.pending_points_button_text);
        this.rewardsButton = KotterKnifeKt.bindView(this, C9867R.id.itin_pricing_rewards_view_rewards_button);
        this.viewModel = new NotNullObservableProperty<ItinPricingRewardsViewModel>() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryRewardsView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinPricingRewardsViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinPricingRewardsViewModel itinPricingRewardsViewModel = newValue;
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsViewModel.getShowWidgetSubject(), this.this$0);
                C78332b<String> logoSubject = itinPricingRewardsViewModel.getLogoSubject();
                final Context context2 = context;
                final CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView = this.this$0;
                logoSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryRewardsView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        try {
                            C20383s.m59227y(context2).m59242p(str).m59274d().m59272b().m59277g(carItinPricingSummaryRewardsView.getRewardsLogoView());
                        } catch (Exception e14) {
                            e14.printStackTrace();
                            System.out.println((Object) ("CAR ITIN PRICING AND REWARDS - Error loading logo: " + Unit.f159932a));
                        }
                    }
                });
                ObservableViewExtensionsKt.subscribeTextAndVisibility(itinPricingRewardsViewModel.getEarnedPointsTextSubject(), this.this$0.getEarnedPointsText());
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsViewModel.getBasePointsTextVisibilitySubject(), this.this$0.getBasePointsText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(itinPricingRewardsViewModel.getBasePointsTextSubject(), this.this$0.getBasePointsText());
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsViewModel.getPendingPointsVisibilitySubject(), this.this$0.getPendingPointsButton());
                C78332b<List<String>> bonusPointsTextSubject = itinPricingRewardsViewModel.getBonusPointsTextSubject();
                final CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView2 = this.this$0;
                final Context context3 = context;
                bonusPointsTextSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.car.pricingRewards.CarItinPricingSummaryRewardsView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        carItinPricingSummaryRewardsView2.getBonusPointsContainer().removeAllViews();
                        Intrinsics.m123812g(list);
                        Context context4 = context3;
                        CarItinPricingSummaryRewardsView carItinPricingSummaryRewardsView3 = carItinPricingSummaryRewardsView2;
                        for (String str : list) {
                            BonusPointsView bonusPointsView = new BonusPointsView(context4, null);
                            bonusPointsView.setText(str);
                            carItinPricingSummaryRewardsView3.getBonusPointsContainer().addView(bonusPointsView);
                        }
                    }
                });
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getPendingPointsButton(), itinPricingRewardsViewModel.getPendingPointsButtonClickSubject());
                ViewExtensionsKt.appendRoleContDesc(this.this$0.getPendingPointsButton(), this.this$0.getPendingPointsButtonText().getText().toString(), C10001R.string.accessibility_cont_desc_role_button);
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getRewardsButton(), itinPricingRewardsViewModel.getRewardsButtonClickSubject());
            }
        };
        View.inflate(context, C9867R.layout.car_itin_pricing_rewards_section_view, this);
    }

    @NotNull
    public final TextView getBasePointsText() {
        return (TextView) this.basePointsText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LinearLayout getBonusPointsContainer() {
        return (LinearLayout) this.bonusPointsContainer.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getEarnedPointsText() {
        return (TextView) this.earnedPointsText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LinearLayout getPendingPointsButton() {
        return (LinearLayout) this.pendingPointsButton.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getPendingPointsButtonText() {
        return (TextView) this.pendingPointsButtonText.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final EGDSButton getRewardsButton() {
        return (EGDSButton) this.rewardsButton.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final ImageView getRewardsLogoView() {
        return (ImageView) this.rewardsLogoView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItinPricingRewardsViewModel getViewModel() {
        return (ItinPricingRewardsViewModel) this.viewModel.getValue(this, $$delegatedProperties[7]);
    }

    public final void setViewModel(@NotNull ItinPricingRewardsViewModel itinPricingRewardsViewModel) {
        Intrinsics.checkNotNullParameter(itinPricingRewardsViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[7], itinPricingRewardsViewModel);
    }
}
