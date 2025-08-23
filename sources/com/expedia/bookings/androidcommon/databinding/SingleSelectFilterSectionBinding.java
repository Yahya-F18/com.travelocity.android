package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RadioGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSExpandoPeek;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class SingleSelectFilterSectionBinding implements InterfaceC29070a {

    @NonNull
    public final RadioGroup radioGroup;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSExpandoPeek singleSelectExpandoPeek;

    @NonNull
    public final TextView singleSelectGroupTitle;

    private SingleSelectFilterSectionBinding(@NonNull LinearLayout linearLayout, @NonNull RadioGroup radioGroup, @NonNull UDSExpandoPeek uDSExpandoPeek, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.radioGroup = radioGroup;
        this.singleSelectExpandoPeek = uDSExpandoPeek;
        this.singleSelectGroupTitle = textView;
    }

    @NonNull
    public static SingleSelectFilterSectionBinding bind(@NonNull View view) {
        int i14 = C10001R.id.radio_group;
        RadioGroup radioGroup = (RadioGroup) C29071b.m86554a(view, i14);
        if (radioGroup != null) {
            i14 = C10001R.id.single_select_expando_peek;
            UDSExpandoPeek uDSExpandoPeek = (UDSExpandoPeek) C29071b.m86554a(view, i14);
            if (uDSExpandoPeek != null) {
                i14 = C10001R.id.single_select_group_title;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new SingleSelectFilterSectionBinding((LinearLayout) view, radioGroup, uDSExpandoPeek, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static SingleSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static SingleSelectFilterSectionBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.single_select_filter_section, viewGroup, false);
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
