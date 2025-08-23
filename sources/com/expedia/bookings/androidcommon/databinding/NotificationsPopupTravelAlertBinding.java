package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class NotificationsPopupTravelAlertBinding implements InterfaceC29070a {

    @NonNull
    public final TextView description;

    @NonNull
    public final TextView heading;

    @NonNull
    public final UDSLink link;

    @NonNull
    private final LinearLayout rootView;

    private NotificationsPopupTravelAlertBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull UDSLink uDSLink) {
        this.rootView = linearLayout;
        this.description = textView;
        this.heading = textView2;
        this.link = uDSLink;
    }

    @NonNull
    public static NotificationsPopupTravelAlertBinding bind(@NonNull View view) {
        int i14 = C10001R.id.description;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C10001R.id.heading;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C10001R.id.link;
                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                if (uDSLink != null) {
                    return new NotificationsPopupTravelAlertBinding((LinearLayout) view, textView, textView2, uDSLink);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static NotificationsPopupTravelAlertBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static NotificationsPopupTravelAlertBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.notifications_popup_travel_alert, viewGroup, false);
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
