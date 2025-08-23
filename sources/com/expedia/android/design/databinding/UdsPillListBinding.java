package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSPillRecycler;
import com.expedia.android.design.component.UDSScrim;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsPillListBinding implements InterfaceC29070a {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final UDSPillRecycler udsPillList;

    @NonNull
    public final UDSScrim udsPillListLeftScrim;

    @NonNull
    public final UDSScrim udsPillListRightScrim;

    private UdsPillListBinding(@NonNull FrameLayout frameLayout, @NonNull UDSPillRecycler uDSPillRecycler, @NonNull UDSScrim uDSScrim, @NonNull UDSScrim uDSScrim2) {
        this.rootView = frameLayout;
        this.udsPillList = uDSPillRecycler;
        this.udsPillListLeftScrim = uDSScrim;
        this.udsPillListRightScrim = uDSScrim2;
    }

    @NonNull
    public static UdsPillListBinding bind(@NonNull View view) {
        int i14 = C9671R.id.uds_pill_list;
        UDSPillRecycler uDSPillRecycler = (UDSPillRecycler) C29071b.m86554a(view, i14);
        if (uDSPillRecycler != null) {
            i14 = C9671R.id.uds_pill_list_left_scrim;
            UDSScrim uDSScrim = (UDSScrim) C29071b.m86554a(view, i14);
            if (uDSScrim != null) {
                i14 = C9671R.id.uds_pill_list_right_scrim;
                UDSScrim uDSScrim2 = (UDSScrim) C29071b.m86554a(view, i14);
                if (uDSScrim2 != null) {
                    return new UdsPillListBinding((FrameLayout) view, uDSPillRecycler, uDSScrim, uDSScrim2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsPillListBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsPillListBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_pill_list, viewGroup, false);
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
