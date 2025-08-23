package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TableLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ButtonMultiSelectFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    public final TextView buttonMultiSelectGroupTitle;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TableLayout tableLayout;

    private ButtonMultiSelectFilterSectionBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TableLayout tableLayout) {
        this.rootView = linearLayout;
        this.buttonMultiSelectGroupTitle = textView;
        this.tableLayout = tableLayout;
    }

    @NonNull
    public static ButtonMultiSelectFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.button_multi_select_group_title;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.table_layout;
            TableLayout tableLayout = (TableLayout) C29071b.m86554a(view, i14);
            if (tableLayout != null) {
                return new ButtonMultiSelectFilterSectionBinding((LinearLayout) view, textView, tableLayout);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ButtonMultiSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ButtonMultiSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.button_multi_select_filter_section, viewGroup, false);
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
