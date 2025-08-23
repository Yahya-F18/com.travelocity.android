package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.p125lx.C16007R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxActivityInfoWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub enlistedInfoWidgetViewStub;

    @NonNull
    public final TextView infoDescriptionText;

    @NonNull
    public final TextView infoTitleText;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final UDSLink seeMoreText;

    private LxActivityInfoWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSLink uDSLink) {
        this.rootView = linearLayout;
        this.enlistedInfoWidgetViewStub = viewStub;
        this.infoDescriptionText = textView;
        this.infoTitleText = textView2;
        this.seeMoreText = uDSLink;
    }

    @NonNull
    public static LxActivityInfoWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.enlisted_info_widget_view_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C16007R.id.info_description_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16007R.id.info_title_text;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C16007R.id.see_more_text;
                    UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                    if (uDSLink != null) {
                        return new LxActivityInfoWidgetBinding((LinearLayout) view, viewStub, textView, textView2, uDSLink);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxActivityInfoWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxActivityInfoWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_activity_info_widget, viewGroup, false);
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
