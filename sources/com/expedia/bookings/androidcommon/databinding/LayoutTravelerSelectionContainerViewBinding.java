package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class LayoutTravelerSelectionContainerViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton btnRemoveRoom;

    @NonNull
    public final LinearLayout llTravelerView;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final TextView tvTitle;

    private LayoutTravelerSelectionContainerViewBinding(@NonNull LinearLayout linearLayout, @NonNull UDSButton uDSButton, @NonNull LinearLayout linearLayout2, @NonNull TextView textView) {
        this.rootView = linearLayout;
        this.btnRemoveRoom = uDSButton;
        this.llTravelerView = linearLayout2;
        this.tvTitle = textView;
    }

    @NonNull
    public static LayoutTravelerSelectionContainerViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.btn_remove_room;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C10001R.id.ll_traveler_view;
            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout != null) {
                i14 = C10001R.id.tv_title;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new LayoutTravelerSelectionContainerViewBinding((LinearLayout) view, uDSButton, linearLayout, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LayoutTravelerSelectionContainerViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LayoutTravelerSelectionContainerViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.layout_traveler_selection_container_view, viewGroup, false);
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
