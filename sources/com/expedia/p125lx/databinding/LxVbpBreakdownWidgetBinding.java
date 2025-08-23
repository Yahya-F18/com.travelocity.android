package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.vbp.view.LXVbpBreakdownWidget;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxVbpBreakdownWidgetBinding implements InterfaceC29070a {

    @NonNull
    private final LXVbpBreakdownWidget rootView;

    @NonNull
    public final LinearLayout vbpBreakdownContainer;

    @NonNull
    public final TextView vbpBreakdownDate;

    @NonNull
    public final TextView vbpBreakdownTitle;

    private LxVbpBreakdownWidgetBinding(@NonNull LXVbpBreakdownWidget lXVbpBreakdownWidget, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = lXVbpBreakdownWidget;
        this.vbpBreakdownContainer = linearLayout;
        this.vbpBreakdownDate = textView;
        this.vbpBreakdownTitle = textView2;
    }

    @NonNull
    public static LxVbpBreakdownWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.vbp_breakdown_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C16007R.id.vbp_breakdown_date;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16007R.id.vbp_breakdown_title;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    return new LxVbpBreakdownWidgetBinding((LXVbpBreakdownWidget) view, linearLayout, textView, textView2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxVbpBreakdownWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxVbpBreakdownWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_vbp_breakdown_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LXVbpBreakdownWidget getRoot() {
        return this.rootView;
    }
}
