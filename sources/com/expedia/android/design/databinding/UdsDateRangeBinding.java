package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSScrim;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsDateRangeBinding implements InterfaceC29070a {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSScrim udsDateRangeLeftScrim;

    @NonNull
    public final RecyclerView udsDateRangeRecyclerView;

    @NonNull
    public final UDSScrim udsDateRangeRightScrim;

    private UdsDateRangeBinding(@NonNull FrameLayout frameLayout, @NonNull UDSScrim uDSScrim, @NonNull RecyclerView recyclerView, @NonNull UDSScrim uDSScrim2) {
        this.rootView = frameLayout;
        this.udsDateRangeLeftScrim = uDSScrim;
        this.udsDateRangeRecyclerView = recyclerView;
        this.udsDateRangeRightScrim = uDSScrim2;
    }

    @NonNull
    public static UdsDateRangeBinding bind(@NonNull View view) {
        int i14 = C9671R.id.uds_date_range_left_scrim;
        UDSScrim uDSScrim = (UDSScrim) C29071b.m86554a(view, i14);
        if (uDSScrim != null) {
            i14 = C9671R.id.uds_date_range_recycler_view;
            RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
            if (recyclerView != null) {
                i14 = C9671R.id.uds_date_range_right_scrim;
                UDSScrim uDSScrim2 = (UDSScrim) C29071b.m86554a(view, i14);
                if (uDSScrim2 != null) {
                    return new UdsDateRangeBinding((FrameLayout) view, uDSScrim, recyclerView, uDSScrim2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsDateRangeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsDateRangeBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_date_range, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FrameLayout getRoot() {
        return this.rootView;
    }
}
