package com.expedia.bookings.androidcommon.travelerselector.infantseatselector;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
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

/* compiled from: InfantSeatSelectionView.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionView;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "infantPreferenceRadioGroup", "Landroid/widget/RadioGroup;", "getInfantPreferenceRadioGroup", "()Landroid/widget/RadioGroup;", "infantPreferenceRadioGroup$delegate", "Lkotlin/properties/ReadOnlyProperty;", "infantInLap", "Landroid/widget/RadioButton;", "getInfantInLap", "()Landroid/widget/RadioButton;", "infantInLap$delegate", "infantInSeat", "getInfantInSeat", "infantInSeat$delegate", "airlineAgeRulesLink", "Lcom/expedia/android/design/component/UDSLink;", "getAirlineAgeRulesLink", "()Lcom/expedia/android/design/component/UDSLink;", "airlineAgeRulesLink$delegate", "<set-?>", "Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "viewmodel", "getViewmodel", "()Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", "setViewmodel", "(Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class InfantSeatSelectionView extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(InfantSeatSelectionView.class, "infantPreferenceRadioGroup", "getInfantPreferenceRadioGroup()Landroid/widget/RadioGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(InfantSeatSelectionView.class, "infantInLap", "getInfantInLap()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(InfantSeatSelectionView.class, "infantInSeat", "getInfantInSeat()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(InfantSeatSelectionView.class, "airlineAgeRulesLink", "getAirlineAgeRulesLink()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(InfantSeatSelectionView.class, "viewmodel", "getViewmodel()Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: airlineAgeRulesLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty airlineAgeRulesLink;

    /* renamed from: infantInLap$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantInLap;

    /* renamed from: infantInSeat$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantInSeat;

    /* renamed from: infantPreferenceRadioGroup$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantPreferenceRadioGroup;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfantSeatSelectionView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.infantPreferenceRadioGroup = KotterKnifeKt.bindView(this, C10001R.id.infant_preference_radio_group);
        this.infantInLap = KotterKnifeKt.bindView(this, C10001R.id.radio_on_lap);
        this.infantInSeat = KotterKnifeKt.bindView(this, C10001R.id.radio_in_seat);
        this.airlineAgeRulesLink = KotterKnifeKt.bindView(this, C10001R.id.airline_age_rules_link);
        this.viewmodel = new NotNullObservableProperty<InfantSeatSelectionViewModel>() { // from class: com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(InfantSeatSelectionViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final InfantSeatSelectionViewModel infantSeatSelectionViewModel = newValue;
                if (infantSeatSelectionViewModel.getIsInfantInSeat()) {
                    this.this$0.getInfantInSeat().setChecked(true);
                } else {
                    this.this$0.getInfantInLap().setChecked(true);
                }
                RadioGroup infantPreferenceRadioGroup = this.this$0.getInfantPreferenceRadioGroup();
                final InfantSeatSelectionView infantSeatSelectionView = this.this$0;
                infantPreferenceRadioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionView$viewmodel$2$1
                    @Override // android.widget.RadioGroup.OnCheckedChangeListener
                    public final void onCheckedChanged(RadioGroup radioGroup, int i14) {
                        if (i14 == infantSeatSelectionView.getInfantInLap().getId()) {
                            infantSeatSelectionViewModel.onInfantSeatPreferenceChange(false);
                        } else if (i14 == infantSeatSelectionView.getInfantInSeat().getId()) {
                            infantSeatSelectionViewModel.onInfantSeatPreferenceChange(true);
                        }
                    }
                });
                ViewExtensionsKt.setVisibility(this.this$0.getAirlineAgeRulesLink(), infantSeatSelectionViewModel.getShowAirlineLink());
                UDSLink airlineAgeRulesLink = this.this$0.getAirlineAgeRulesLink();
                final Context context2 = context;
                airlineAgeRulesLink.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionView$viewmodel$2$2
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        infantSeatSelectionViewModel.onAirlineRuleClick(context2);
                    }
                });
            }
        };
        View.inflate(context, C10001R.layout.layout_infant_selection_view, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSLink getAirlineAgeRulesLink() {
        return (UDSLink) this.airlineAgeRulesLink.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RadioButton getInfantInLap() {
        return (RadioButton) this.infantInLap.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RadioButton getInfantInSeat() {
        return (RadioButton) this.infantInSeat.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RadioGroup getInfantPreferenceRadioGroup() {
        return (RadioGroup) this.infantPreferenceRadioGroup.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final InfantSeatSelectionViewModel getViewmodel() {
        return (InfantSeatSelectionViewModel) this.viewmodel.getValue(this, $$delegatedProperties[4]);
    }

    public final void setViewmodel(@NotNull InfantSeatSelectionViewModel infantSeatSelectionViewModel) {
        Intrinsics.checkNotNullParameter(infantSeatSelectionViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[4], infantSeatSelectionViewModel);
    }

    public /* synthetic */ InfantSeatSelectionView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }
}
