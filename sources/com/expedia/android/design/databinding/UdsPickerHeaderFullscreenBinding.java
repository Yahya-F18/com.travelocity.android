package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSToolbar;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsPickerHeaderFullscreenBinding implements InterfaceC29070a {

    @NonNull
    public final UdsDateSelectionLayoutBinding dateSelectionHeader;

    @NonNull
    public final UDSToolbar pickerToolbar;

    @NonNull
    private final ConstraintLayout rootView;

    private UdsPickerHeaderFullscreenBinding(@NonNull ConstraintLayout constraintLayout, @NonNull UdsDateSelectionLayoutBinding udsDateSelectionLayoutBinding, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.dateSelectionHeader = udsDateSelectionLayoutBinding;
        this.pickerToolbar = uDSToolbar;
    }

    @NonNull
    public static UdsPickerHeaderFullscreenBinding bind(@NonNull View view) {
        int i14 = C9671R.id.date_selection_header;
        View viewM86554a = C29071b.m86554a(view, i14);
        if (viewM86554a != null) {
            UdsDateSelectionLayoutBinding udsDateSelectionLayoutBindingBind = UdsDateSelectionLayoutBinding.bind(viewM86554a);
            int i15 = C9671R.id.picker_toolbar;
            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i15);
            if (uDSToolbar != null) {
                return new UdsPickerHeaderFullscreenBinding((ConstraintLayout) view, udsDateSelectionLayoutBindingBind, uDSToolbar);
            }
            i14 = i15;
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsPickerHeaderFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsPickerHeaderFullscreenBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_picker_header_fullscreen, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
