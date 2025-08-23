package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSEmptyState;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class EmptyStateViewHolderBinding implements InterfaceC29070a {

    @NonNull
    public final UDSEmptyState emptyState;

    @NonNull
    private final UDSEmptyState rootView;

    private EmptyStateViewHolderBinding(@NonNull UDSEmptyState uDSEmptyState, @NonNull UDSEmptyState uDSEmptyState2) {
        this.rootView = uDSEmptyState;
        this.emptyState = uDSEmptyState2;
    }

    @NonNull
    public static EmptyStateViewHolderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        UDSEmptyState uDSEmptyState = (UDSEmptyState) view;
        return new EmptyStateViewHolderBinding(uDSEmptyState, uDSEmptyState);
    }

    @NonNull
    public static EmptyStateViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EmptyStateViewHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.empty_state_view_holder, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSEmptyState getRoot() {
        return this.rootView;
    }
}
