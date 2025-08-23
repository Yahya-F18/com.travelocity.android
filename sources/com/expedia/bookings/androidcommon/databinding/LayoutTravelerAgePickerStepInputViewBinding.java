package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSStepInput;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutTravelerAgePickerStepInputViewBinding implements InterfaceC29070a {

    @NonNull
    public final RecyclerView agePickerRv;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSStepInput stepInput;

    private LayoutTravelerAgePickerStepInputViewBinding(@NonNull LinearLayout linearLayout, @NonNull RecyclerView recyclerView, @NonNull UDSStepInput uDSStepInput) {
        this.rootView = linearLayout;
        this.agePickerRv = recyclerView;
        this.stepInput = uDSStepInput;
    }

    @NonNull
    public static LayoutTravelerAgePickerStepInputViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.age_picker_rv;
        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
        if (recyclerView != null) {
            i14 = C10001R.id.step_input;
            UDSStepInput uDSStepInput = (UDSStepInput) C29071b.m86554a(view, i14);
            if (uDSStepInput != null) {
                return new LayoutTravelerAgePickerStepInputViewBinding((LinearLayout) view, recyclerView, uDSStepInput);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutTravelerAgePickerStepInputViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutTravelerAgePickerStepInputViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_traveler_age_picker_step_input_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
