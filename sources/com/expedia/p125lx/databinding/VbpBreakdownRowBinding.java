package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class VbpBreakdownRowBinding implements InterfaceC29070a {

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView vbpTicketCount;

    @NonNull
    public final TextView vbpTicketPrice;

    private VbpBreakdownRowBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.vbpTicketCount = textView;
        this.vbpTicketPrice = textView2;
    }

    @NonNull
    public static VbpBreakdownRowBinding bind(@NonNull View view) {
        int i14 = C16007R.id.vbp_ticket_count;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C16007R.id.vbp_ticket_price;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                return new VbpBreakdownRowBinding((LinearLayout) view, textView, textView2);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static VbpBreakdownRowBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static VbpBreakdownRowBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.vbp_breakdown_row, viewGroup, false);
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
