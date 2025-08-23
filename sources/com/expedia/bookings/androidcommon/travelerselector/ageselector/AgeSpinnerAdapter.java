package com.expedia.bookings.androidcommon.travelerselector.ageselector;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckedTextView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Age;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.AgeInputConfig;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AgeSpinnerAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH\u0016J\b\u0010\u000e\u001a\u00020\u0005H\u0016J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\n\u001a\u00020\u0005H\u0016J\u0018\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\tH\u0002J\"\u0010\u0018\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeSpinnerAdapter;", "Landroid/widget/BaseAdapter;", "ageInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "spinnerPosition", "", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;I)V", "getView", "Landroid/view/View;", "position", "convertView", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "getCount", "getItem", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Age;", "getItemId", "", "setFormFieldContainerClickListener", "", "formField", "Lcom/eg/android/ui/components/input/UDSFormField;", "spinner", "getDropDownView", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AgeSpinnerAdapter extends BaseAdapter {
    public static final int $stable = 8;

    @NotNull
    private final AgeInputConfig ageInputConfig;
    private final int spinnerPosition;

    public AgeSpinnerAdapter(@NotNull AgeInputConfig ageInputConfig, int i14) {
        Intrinsics.checkNotNullParameter(ageInputConfig, "ageInputConfig");
        this.ageInputConfig = ageInputConfig;
        this.spinnerPosition = i14;
    }

    private final void setFormFieldContainerClickListener(UDSFormField formField, final View spinner) {
        formField.setFormFieldClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.ageselector.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                spinner.performClick();
            }
        });
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.ageInputConfig.getDropDownValues().size();
    }

    @Override // android.widget.BaseAdapter, android.widget.SpinnerAdapter
    @NotNull
    public View getDropDownView(int position, View convertView, @NotNull ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        CheckedTextView checkedTextView = (CheckedTextView) convertView;
        if (checkedTextView == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C10001R.layout.traveler_spinner_dropdown, parent, false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type android.widget.CheckedTextView");
            checkedTextView = (CheckedTextView) viewInflate;
        }
        checkedTextView.setText(getItem(position).getLabel());
        return checkedTextView;
    }

    @Override // android.widget.Adapter
    public long getItemId(int position) {
        return position;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.widget.Adapter
    @NotNull
    public View getView(int position, View convertView, @NotNull ViewGroup parent) {
        String string;
        Intrinsics.checkNotNullParameter(parent, "parent");
        UDSFormField uDSFormField = (UDSFormField) convertView;
        UDSFormField uDSFormField2 = uDSFormField;
        if (uDSFormField == null) {
            View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C10001R.layout.layout_age_spinner_item, parent, false);
            Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.eg.android.ui.components.input.UDSFormField");
            uDSFormField2 = (UDSFormField) viewInflate;
        }
        if (this.ageInputConfig.getShouldShowSDUISearchFormNewDesign()) {
            String str = ((Object) C37921a.m113653e(this.ageInputConfig.getLabel()).m113663m("number", this.spinnerPosition).m113657b()) + " *";
            SpannableString spannableString = new SpannableString(str);
            spannableString.setSpan(new ForegroundColorSpan(-65536), str.length() - 1, str.length(), 33);
            Unit.f159932a.toString();
            string = spannableString;
        } else {
            string = C37921a.m113653e(this.ageInputConfig.getLabel()).m113663m("number", this.spinnerPosition).m113657b().toString();
        }
        uDSFormField2.setFieldLabel(string);
        uDSFormField2.setEnabled(true);
        uDSFormField2.setText(getItem(position).getLabel());
        setFormFieldContainerClickListener(uDSFormField2, parent);
        return uDSFormField2;
    }

    @Override // android.widget.Adapter
    @NotNull
    public Age getItem(int position) {
        return this.ageInputConfig.getDropDownValues().get(position);
    }
}
