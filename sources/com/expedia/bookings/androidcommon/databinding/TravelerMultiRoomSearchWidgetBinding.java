package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.C10001R;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class TravelerMultiRoomSearchWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final UDSFormField multiRoomSelectionCardTextView;

    @NonNull
    private final UDSFormField rootView;

    private TravelerMultiRoomSearchWidgetBinding(@NonNull UDSFormField uDSFormField, @NonNull UDSFormField uDSFormField2) {
        this.rootView = uDSFormField;
        this.multiRoomSelectionCardTextView = uDSFormField2;
    }

    @NonNull
    public static TravelerMultiRoomSearchWidgetBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        UDSFormField uDSFormField = (UDSFormField) view;
        return new TravelerMultiRoomSearchWidgetBinding(uDSFormField, uDSFormField);
    }

    @NonNull
    public static TravelerMultiRoomSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TravelerMultiRoomSearchWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.traveler_multi_room_search_widget, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSFormField getRoot() {
        return this.rootView;
    }
}
