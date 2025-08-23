package com.expedia.bookings.androidcommon.travelerselector.ageselector;

import android.view.View;
import android.widget.AdapterView;
import android.widget.SpinnerAdapter;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.databinding.LayoutTravelerAgeInputBinding;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Age;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.AgeInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import java.util.Iterator;
import java.util.List;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AgeGridViewAdapter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0012\u001a\u00020\u00112\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\n0\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0014R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0016R\u0014\u0010\u0017\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "ageInputConfig", "Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerAgeInputBinding;", "binding", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "travelerAgeChangedListener", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerAgeInputBinding;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;)V", "", "travelerAge", "getDropdownSelectionPosition", "(I)I", "", "travelerAges", "adapterPosition", "", "bindData", "(Ljava/util/List;I)V", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerAgeInputBinding;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "spinnerPositionConstant", "I", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AgeSelectorViewHolder extends RecyclerView.AbstractC4667e0 {
    public static final int $stable = 8;

    @NotNull
    private final AgeInputConfig ageInputConfig;

    @NotNull
    private final LayoutTravelerAgeInputBinding binding;
    private final int spinnerPositionConstant;

    @NotNull
    private final TravelerAgeChangedListener travelerAgeChangedListener;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AgeSelectorViewHolder(@NotNull AgeInputConfig ageInputConfig, @NotNull LayoutTravelerAgeInputBinding binding, @NotNull TravelerAgeChangedListener travelerAgeChangedListener) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(ageInputConfig, "ageInputConfig");
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(travelerAgeChangedListener, "travelerAgeChangedListener");
        this.ageInputConfig = ageInputConfig;
        this.binding = binding;
        this.travelerAgeChangedListener = travelerAgeChangedListener;
        this.spinnerPositionConstant = 1;
    }

    private final int getDropdownSelectionPosition(int travelerAge) {
        Object next;
        Iterator<T> it = this.ageInputConfig.getDropDownValues().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Age) next).getValue() == travelerAge) {
                break;
            }
        }
        Age age = (Age) next;
        if (age != null) {
            return this.ageInputConfig.getDropDownValues().indexOf(age);
        }
        return 0;
    }

    public final void bindData(@NotNull final List<Integer> travelerAges, final int adapterPosition) {
        Intrinsics.checkNotNullParameter(travelerAges, "travelerAges");
        int i14 = this.spinnerPositionConstant + adapterPosition;
        this.binding.ageSpinner.setAdapter((SpinnerAdapter) new AgeSpinnerAdapter(this.ageInputConfig, i14));
        this.binding.ageSpinner.setSelection(getDropdownSelectionPosition(travelerAges.get(adapterPosition).intValue()));
        this.binding.ageSpinner.setContentDescription(C37921a.m113651c(this.itemView.getContext(), C10001R.string.search_child_age_drop_down_cont_desc_TEMPLATE).m113661k("childnumber", i14).m113662l("currentselection", this.ageInputConfig.getDropDownValues().get(this.binding.ageSpinner.getSelectedItemPosition()).getLabel()).m113657b().toString());
        this.binding.ageSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.ageselector.AgeSelectorViewHolder.bindData.1
            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id4) {
                travelerAges.set(adapterPosition, Integer.valueOf(this.ageInputConfig.getDropDownValues().get(position).getValue()));
                this.travelerAgeChangedListener.onTravelerAgeChanged();
            }

            @Override // android.widget.AdapterView.OnItemSelectedListener
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });
    }
}
