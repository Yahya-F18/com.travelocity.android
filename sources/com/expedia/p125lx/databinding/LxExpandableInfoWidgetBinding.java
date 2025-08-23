package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.view.LXEnlistedInfoWidget;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxExpandableInfoWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final LXEnlistedInfoWidget enlistedInfoWidget;

    @NonNull
    public final TextView infoTitleText;

    @NonNull
    public final ImageButton readMoreIcon;

    @NonNull
    private final LinearLayout rootView;

    private LxExpandableInfoWidgetBinding(@NonNull LinearLayout linearLayout, @NonNull LXEnlistedInfoWidget lXEnlistedInfoWidget, @NonNull TextView textView, @NonNull ImageButton imageButton) {
        this.rootView = linearLayout;
        this.enlistedInfoWidget = lXEnlistedInfoWidget;
        this.infoTitleText = textView;
        this.readMoreIcon = imageButton;
    }

    @NonNull
    public static LxExpandableInfoWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.enlisted_info_widget;
        LXEnlistedInfoWidget lXEnlistedInfoWidget = (LXEnlistedInfoWidget) C29071b.m86554a(view, i14);
        if (lXEnlistedInfoWidget != null) {
            i14 = C16007R.id.info_title_text;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C16007R.id.read_more_icon;
                ImageButton imageButton = (ImageButton) C29071b.m86554a(view, i14);
                if (imageButton != null) {
                    return new LxExpandableInfoWidgetBinding((LinearLayout) view, lXEnlistedInfoWidget, textView, imageButton);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxExpandableInfoWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxExpandableInfoWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_expandable_info_widget, viewGroup, false);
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
