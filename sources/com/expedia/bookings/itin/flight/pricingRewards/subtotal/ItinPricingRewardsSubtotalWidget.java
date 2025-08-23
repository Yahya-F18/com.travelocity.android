package com.expedia.bookings.itin.flight.pricingRewards.subtotal;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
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

/* compiled from: ItinPricingRewardsSubtotalWidget.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u000f\u0010\u000bR\u001b\u0010\u0011\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\r\u001a\u0004\b\u0012\u0010\u000bR\u001b\u0010\u0014\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0015\u0010\u000bR\u001b\u0010\u0017\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\r\u001a\u0004\b\u0018\u0010\u000bR+\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u001b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 ¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "subtotalPriceText", "Landroid/widget/TextView;", "getSubtotalPriceText", "()Landroid/widget/TextView;", "subtotalPriceText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "taxesAndFeesLabel", "getTaxesAndFeesLabel", "taxesAndFeesLabel$delegate", "taxesAndFeesPriceText", "getTaxesAndFeesPriceText", "taxesAndFeesPriceText$delegate", "rewardPointsUsedText", "getRewardPointsUsedText", "rewardPointsUsedText$delegate", "subtotalDeductionText", "getSubtotalDeductionText", "subtotalDeductionText$delegate", "<set-?>", "Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingRewardsSubtotalWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "subtotalPriceText", "getSubtotalPriceText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "taxesAndFeesLabel", "getTaxesAndFeesLabel()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "taxesAndFeesPriceText", "getTaxesAndFeesPriceText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "rewardPointsUsedText", "getRewardPointsUsedText()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "subtotalDeductionText", "getSubtotalDeductionText()Landroid/widget/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinPricingRewardsSubtotalWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/subtotal/ItinPricingRewardsSubtotalWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: rewardPointsUsedText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty rewardPointsUsedText;

    /* renamed from: subtotalDeductionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtotalDeductionText;

    /* renamed from: subtotalPriceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty subtotalPriceText;

    /* renamed from: taxesAndFeesLabel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty taxesAndFeesLabel;

    /* renamed from: taxesAndFeesPriceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty taxesAndFeesPriceText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinPricingRewardsSubtotalWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.subtotalPriceText = KotterKnifeKt.bindView(this, C9867R.id.subtotal_price);
        this.taxesAndFeesLabel = KotterKnifeKt.bindView(this, C9867R.id.taxes_and_fees_label);
        this.taxesAndFeesPriceText = KotterKnifeKt.bindView(this, C9867R.id.taxes_and_fees_price);
        this.rewardPointsUsedText = KotterKnifeKt.bindView(this, C9867R.id.reward_points_used_text);
        this.subtotalDeductionText = KotterKnifeKt.bindView(this, C9867R.id.subtotal_deduction_text);
        this.viewModel = new NotNullObservableProperty<ItinPricingRewardsSubtotalWidgetViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.subtotal.ItinPricingRewardsSubtotalWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinPricingRewardsSubtotalWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinPricingRewardsSubtotalWidgetViewModel itinPricingRewardsSubtotalWidgetViewModel = newValue;
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsSubtotalWidgetViewModel.getWidgetVisibilitySubject(), this.this$0);
                ObservableViewExtensionsKt.subscribeText(itinPricingRewardsSubtotalWidgetViewModel.getSubtotalPriceTextSubject(), this.this$0.getSubtotalPriceText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(itinPricingRewardsSubtotalWidgetViewModel.getPointsUsedTextSubject(), this.this$0.getRewardPointsUsedText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(itinPricingRewardsSubtotalWidgetViewModel.getSubtotalDeductionTextSubject(), this.this$0.getSubtotalDeductionText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(itinPricingRewardsSubtotalWidgetViewModel.getTaxesAndFeesPriceTextSubject(), this.this$0.getTaxesAndFeesPriceText());
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsSubtotalWidgetViewModel.getTaxesAndFeesLabelVisibilitySubject(), this.this$0.getTaxesAndFeesLabel());
                ObservableViewExtensionsKt.subscribeText(itinPricingRewardsSubtotalWidgetViewModel.getTaxesAndFeesLabelTextSubject(), this.this$0.getTaxesAndFeesLabel());
            }
        };
        View.inflate(context, C9867R.layout.itin_pricing_rewards_subtotal_widget, this);
    }

    @NotNull
    public final TextView getRewardPointsUsedText() {
        return (TextView) this.rewardPointsUsedText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getSubtotalDeductionText() {
        return (TextView) this.subtotalDeductionText.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getSubtotalPriceText() {
        return (TextView) this.subtotalPriceText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final TextView getTaxesAndFeesLabel() {
        return (TextView) this.taxesAndFeesLabel.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getTaxesAndFeesPriceText() {
        return (TextView) this.taxesAndFeesPriceText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final ItinPricingRewardsSubtotalWidgetViewModel getViewModel() {
        return (ItinPricingRewardsSubtotalWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[5]);
    }

    public final void setViewModel(@NotNull ItinPricingRewardsSubtotalWidgetViewModel itinPricingRewardsSubtotalWidgetViewModel) {
        Intrinsics.checkNotNullParameter(itinPricingRewardsSubtotalWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[5], itinPricingRewardsSubtotalWidgetViewModel);
    }
}
