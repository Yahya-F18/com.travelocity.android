package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.C9869R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class ActivityMerchandisingBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView merchandisingComposeView;

    @NonNull
    public final RecyclerView merchandisingRecyclerview;

    @NonNull
    public final UDSToolbar merchandisingToolbar;

    @NonNull
    private final LinearLayout rootView;

    private ActivityMerchandisingBinding(@NonNull LinearLayout linearLayout, @NonNull ComposeView composeView, @NonNull RecyclerView recyclerView, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = linearLayout;
        this.merchandisingComposeView = composeView;
        this.merchandisingRecyclerview = recyclerView;
        this.merchandisingToolbar = uDSToolbar;
    }

    @NonNull
    public static ActivityMerchandisingBinding bind(@NonNull View view) {
        int i14 = C9869R.id.merchandising_compose_view;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C9869R.id.merchandising_recyclerview;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C9869R.id.merchandising_toolbar;
                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                if (uDSToolbar != null) {
                    return new ActivityMerchandisingBinding((LinearLayout) view, composeView, recyclerView, uDSToolbar);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ActivityMerchandisingBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ActivityMerchandisingBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.activity_merchandising, viewGroup, false);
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
