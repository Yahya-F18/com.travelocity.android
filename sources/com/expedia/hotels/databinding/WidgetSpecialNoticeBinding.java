package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetSpecialNoticeBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout container;

    @NonNull
    public final TextView contentDescription;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ScrollView specialNoticeScrollView;

    @NonNull
    public final UDSToolbar toolbar;

    private WidgetSpecialNoticeBinding(@NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull ScrollView scrollView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.container = linearLayout2;
        this.contentDescription = textView;
        this.specialNoticeScrollView = scrollView;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static WidgetSpecialNoticeBinding bind(@NonNull View view) {
        LinearLayout linearLayout = (LinearLayout) view;
        int i14 = C15181R.id.content_description;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.special_notice_scroll_view;
            ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
            if (scrollView != null) {
                i14 = C15181R.id.toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new WidgetSpecialNoticeBinding(linearLayout, linearLayout, textView, scrollView, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static WidgetSpecialNoticeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static WidgetSpecialNoticeBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.widget_special_notice, viewGroup, false);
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
