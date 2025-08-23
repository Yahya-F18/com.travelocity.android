package com.expedia.legacy.search.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.C14424R;
import com.expedia.flights.search.params.FlightServiceClassType;
import com.expedia.legacy.search.p123vm.FlightCabinClassManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightCabinClassPickerView.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010\"\u001a\u00020#J\u000e\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020#R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\r\u001a\u0004\b\u0017\u0010\u0011R\u001b\u0010\u0019\u001a\u00020\u000f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\r\u001a\u0004\b\u001a\u0010\u0011R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006'"}, m122960d2 = {"Lcom/expedia/legacy/search/view/FlightCabinClassPickerView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "radioGroup", "Landroid/widget/RadioGroup;", "getRadioGroup", "()Landroid/widget/RadioGroup;", "radioGroup$delegate", "Lkotlin/properties/ReadOnlyProperty;", "firstClassRadioButton", "Landroid/widget/RadioButton;", "getFirstClassRadioButton", "()Landroid/widget/RadioButton;", "firstClassRadioButton$delegate", "businessClassRadioButton", "getBusinessClassRadioButton", "businessClassRadioButton$delegate", "premiumEcoClassRadioButton", "getPremiumEcoClassRadioButton", "premiumEcoClassRadioButton$delegate", "economyClassRadioButton", "getEconomyClassRadioButton", "economyClassRadioButton$delegate", "manager", "Lcom/expedia/legacy/search/vm/FlightCabinClassManager;", "getManager", "()Lcom/expedia/legacy/search/vm/FlightCabinClassManager;", "setManager", "(Lcom/expedia/legacy/search/vm/FlightCabinClassManager;)V", "getSelectedClass", "Lcom/expedia/flights/search/params/FlightServiceClassType$CabinCode;", "getIdByClass", "", "cabinCode", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightCabinClassPickerView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlightCabinClassPickerView.class, "radioGroup", "getRadioGroup()Landroid/widget/RadioGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightCabinClassPickerView.class, "firstClassRadioButton", "getFirstClassRadioButton()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightCabinClassPickerView.class, "businessClassRadioButton", "getBusinessClassRadioButton()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightCabinClassPickerView.class, "premiumEcoClassRadioButton", "getPremiumEcoClassRadioButton()Landroid/widget/RadioButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlightCabinClassPickerView.class, "economyClassRadioButton", "getEconomyClassRadioButton()Landroid/widget/RadioButton;", 0))};
    public static final int $stable = 8;

    /* renamed from: businessClassRadioButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty businessClassRadioButton;

    /* renamed from: economyClassRadioButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty economyClassRadioButton;

    /* renamed from: firstClassRadioButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty firstClassRadioButton;

    @NotNull
    private FlightCabinClassManager manager;

    /* renamed from: premiumEcoClassRadioButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty premiumEcoClassRadioButton;

    /* renamed from: radioGroup$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty radioGroup;

    /* compiled from: FlightCabinClassPickerView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FlightServiceClassType.CabinCode.values().length];
            try {
                iArr[FlightServiceClassType.CabinCode.FIRST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FlightServiceClassType.CabinCode.BUSINESS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FlightServiceClassType.CabinCode.PREMIUM_COACH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FlightServiceClassType.CabinCode.COACH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlightCabinClassPickerView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.radioGroup = KotterKnifeKt.bindView(this, C14424R.id.flight_cabin_class_radioGroup);
        this.firstClassRadioButton = KotterKnifeKt.bindView(this, C14424R.id.first_class);
        this.businessClassRadioButton = KotterKnifeKt.bindView(this, C14424R.id.business_class);
        this.premiumEcoClassRadioButton = KotterKnifeKt.bindView(this, C14424R.id.premium_economy);
        this.economyClassRadioButton = KotterKnifeKt.bindView(this, C14424R.id.economy_class);
        this.manager = new FlightCabinClassManager();
        View.inflate(context, C14424R.layout.widget_flight_class_picker, this);
    }

    @NotNull
    public final RadioButton getBusinessClassRadioButton() {
        return (RadioButton) this.businessClassRadioButton.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final RadioButton getEconomyClassRadioButton() {
        return (RadioButton) this.economyClassRadioButton.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final RadioButton getFirstClassRadioButton() {
        return (RadioButton) this.firstClassRadioButton.getValue(this, $$delegatedProperties[1]);
    }

    public final int getIdByClass(@NotNull FlightServiceClassType.CabinCode cabinCode) {
        Intrinsics.checkNotNullParameter(cabinCode, "cabinCode");
        int i14 = WhenMappings.$EnumSwitchMapping$0[cabinCode.ordinal()];
        if (i14 == 1) {
            return getFirstClassRadioButton().getId();
        }
        if (i14 == 2) {
            return getBusinessClassRadioButton().getId();
        }
        if (i14 == 3) {
            return getPremiumEcoClassRadioButton().getId();
        }
        if (i14 == 4) {
            return getEconomyClassRadioButton().getId();
        }
        throw new IllegalStateException("Could not find cabinCode : " + cabinCode);
    }

    @NotNull
    public final FlightCabinClassManager getManager() {
        return this.manager;
    }

    @NotNull
    public final RadioButton getPremiumEcoClassRadioButton() {
        return (RadioButton) this.premiumEcoClassRadioButton.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final RadioGroup getRadioGroup() {
        return (RadioGroup) this.radioGroup.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final FlightServiceClassType.CabinCode getSelectedClass() {
        int checkedRadioButtonId = getRadioGroup().getCheckedRadioButtonId();
        if (checkedRadioButtonId == getFirstClassRadioButton().getId()) {
            return FlightServiceClassType.CabinCode.FIRST;
        }
        if (checkedRadioButtonId == getBusinessClassRadioButton().getId()) {
            return FlightServiceClassType.CabinCode.BUSINESS;
        }
        if (checkedRadioButtonId == getPremiumEcoClassRadioButton().getId()) {
            return FlightServiceClassType.CabinCode.PREMIUM_COACH;
        }
        if (checkedRadioButtonId == getEconomyClassRadioButton().getId()) {
            return FlightServiceClassType.CabinCode.COACH;
        }
        throw new IllegalStateException("Radio button id unknown : " + getRadioGroup().getCheckedRadioButtonId());
    }

    public final void setManager(@NotNull FlightCabinClassManager flightCabinClassManager) {
        Intrinsics.checkNotNullParameter(flightCabinClassManager, "<set-?>");
        this.manager = flightCabinClassManager;
    }
}
