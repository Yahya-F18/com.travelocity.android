package com.expedia.bookings.itin.flight.pricingRewards.additionalInfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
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

/* compiled from: ItinPricingRewardsAdditionalInfoWidget.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "button", "getButton", "()Landroid/widget/LinearLayout;", "button$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingRewardsAdditionalInfoWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinPricingRewardsAdditionalInfoWidget.class, "button", "getButton()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinPricingRewardsAdditionalInfoWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/flight/pricingRewards/additionalInfo/ItinPricingRewardsAdditionalInfoWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: button$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty button;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinPricingRewardsAdditionalInfoWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.button = KotterKnifeKt.bindView(this, C9867R.id.button);
        this.viewModel = new NotNullObservableProperty<ItinPricingRewardsAdditionalInfoWidgetViewModel>() { // from class: com.expedia.bookings.itin.flight.pricingRewards.additionalInfo.ItinPricingRewardsAdditionalInfoWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinPricingRewardsAdditionalInfoWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinPricingRewardsAdditionalInfoWidgetViewModel itinPricingRewardsAdditionalInfoWidgetViewModel = newValue;
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getButton(), itinPricingRewardsAdditionalInfoWidgetViewModel.getButtonClickSubject());
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingRewardsAdditionalInfoWidgetViewModel.getWidgetVisibilitySubject(), this.this$0);
            }
        };
        View.inflate(context, C9867R.layout.pricing_reward_additional_info_button, this);
        ViewExtensionsKt.appendRoleContDesc(getButton(), getButton().getContentDescription().toString(), C10001R.string.accessibility_cont_desc_role_button);
    }

    @NotNull
    public final LinearLayout getButton() {
        return (LinearLayout) this.button.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItinPricingRewardsAdditionalInfoWidgetViewModel getViewModel() {
        return (ItinPricingRewardsAdditionalInfoWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull ItinPricingRewardsAdditionalInfoWidgetViewModel itinPricingRewardsAdditionalInfoWidgetViewModel) {
        Intrinsics.checkNotNullParameter(itinPricingRewardsAdditionalInfoWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], itinPricingRewardsAdditionalInfoWidgetViewModel);
    }
}
