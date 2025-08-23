package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSFlexPillRecycler;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsFlexPillListBinding implements InterfaceC29070a {

    @NonNull
    public final UDSFlexPillRecycler flexPillList;

    @NonNull
    private final View rootView;

    private UdsFlexPillListBinding(@NonNull View view, @NonNull UDSFlexPillRecycler uDSFlexPillRecycler) {
        this.rootView = view;
        this.flexPillList = uDSFlexPillRecycler;
    }

    @NonNull
    public static UdsFlexPillListBinding bind(@NonNull View view) {
        int i14 = C9671R.id.flex_pill_list;
        UDSFlexPillRecycler uDSFlexPillRecycler = (UDSFlexPillRecycler) C29071b.m86554a(view, i14);
        if (uDSFlexPillRecycler != null) {
            return new UdsFlexPillListBinding(view, uDSFlexPillRecycler);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsFlexPillListBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_flex_pill_list, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
