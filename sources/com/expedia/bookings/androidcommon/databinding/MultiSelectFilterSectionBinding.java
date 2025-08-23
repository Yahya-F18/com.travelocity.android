package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class MultiSelectFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    public final TextView multiSelectCheckboxGroupRightTitle;

    @NonNull
    public final TextView multiSelectCheckboxGroupTitle;

    @NonNull
    public final ComposeView multiSelectExpandoPeek;

    @NonNull
    private final ConstraintLayout rootView;

    private MultiSelectFilterSectionBinding(@NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ComposeView composeView) {
        this.rootView = constraintLayout;
        this.multiSelectCheckboxGroupRightTitle = textView;
        this.multiSelectCheckboxGroupTitle = textView2;
        this.multiSelectExpandoPeek = composeView;
    }

    @NonNull
    public static MultiSelectFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.multi_select_checkbox_group_right_title;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.multi_select_checkbox_group_title;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C10001R.id.multi_select_expando_peek;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    return new MultiSelectFilterSectionBinding((ConstraintLayout) view, textView, textView2, composeView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static MultiSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultiSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.multi_select_filter_section, viewGroup, false);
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
