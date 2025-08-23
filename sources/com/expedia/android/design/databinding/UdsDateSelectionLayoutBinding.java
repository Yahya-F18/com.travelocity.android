package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.C9671R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsDateSelectionLayoutBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView arrowIcon;

    @NonNull
    public final TextView datePickerEndDateTitle;

    @NonNull
    public final TextView datePickerStartDateTitle;

    @NonNull
    public final View endDateSelectionIndicator;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final View startDateSelectionIndicator;

    private UdsDateSelectionLayoutBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull View view2) {
        this.rootView = constraintLayout;
        this.arrowIcon = imageView;
        this.datePickerEndDateTitle = textView;
        this.datePickerStartDateTitle = textView2;
        this.endDateSelectionIndicator = view;
        this.startDateSelectionIndicator = view2;
    }

    @NonNull
    public static UdsDateSelectionLayoutBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        int i14 = C9671R.id.arrowIcon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9671R.id.date_picker_end_date_title;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.date_picker_start_date_title;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C9671R.id.endDateSelectionIndicator))) != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C9671R.id.startDateSelectionIndicator))) != null) {
                    return new UdsDateSelectionLayoutBinding((ConstraintLayout) view, imageView, textView, textView2, viewM86554a, viewM86554a2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsDateSelectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsDateSelectionLayoutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_date_selection_layout, viewGroup, false);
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
