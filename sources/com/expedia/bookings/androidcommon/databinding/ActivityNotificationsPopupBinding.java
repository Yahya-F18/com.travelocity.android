package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.widget.ScrollView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ActivityNotificationsPopupBinding implements InterfaceC29070a {

    @NonNull
    private final ScrollView rootView;

    @NonNull
    public final LinearLayout travelAlertsContainer;

    private ActivityNotificationsPopupBinding(@NonNull ScrollView scrollView, @NonNull LinearLayout linearLayout) {
        this.rootView = scrollView;
        this.travelAlertsContainer = linearLayout;
    }

    @NonNull
    public static ActivityNotificationsPopupBinding bind(@NonNull View view) {
        int i14 = C10001R.id.travel_alerts_container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            return new ActivityNotificationsPopupBinding((ScrollView) view, linearLayout);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityNotificationsPopupBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityNotificationsPopupBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.activity_notifications_popup, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ScrollView getRoot() {
        return this.rootView;
    }
}
