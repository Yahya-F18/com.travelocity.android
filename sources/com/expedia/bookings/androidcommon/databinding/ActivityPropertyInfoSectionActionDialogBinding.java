package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ActivityPropertyInfoSectionActionDialogBinding implements InterfaceC29070a {

    @NonNull
    public final TextView propertyInfoSectionActionDialogContent;

    @NonNull
    private final ConstraintLayout rootView;

    private ActivityPropertyInfoSectionActionDialogBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView) {
        this.rootView = constraintLayout;
        this.propertyInfoSectionActionDialogContent = textView;
    }

    @NonNull
    public static ActivityPropertyInfoSectionActionDialogBinding bind(@NonNull View view) {
        int i14 = C10001R.id.propertyInfoSectionActionDialogContent;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            return new ActivityPropertyInfoSectionActionDialogBinding((ConstraintLayout) view, textView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityPropertyInfoSectionActionDialogBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityPropertyInfoSectionActionDialogBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.activity_property_info_section_action_dialog, viewGroup, false);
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
