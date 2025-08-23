package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellUrgencyBadge;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class TestUrgencyBadgeBinding implements InterfaceC29070a {

    @NonNull
    private final HotelCellUrgencyBadge rootView;

    @NonNull
    public final HotelCellUrgencyBadge urgencyBadge;

    private TestUrgencyBadgeBinding(@NonNull HotelCellUrgencyBadge hotelCellUrgencyBadge, @NonNull HotelCellUrgencyBadge hotelCellUrgencyBadge2) {
        this.rootView = hotelCellUrgencyBadge;
        this.urgencyBadge = hotelCellUrgencyBadge2;
    }

    @NonNull
    public static TestUrgencyBadgeBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        HotelCellUrgencyBadge hotelCellUrgencyBadge = (HotelCellUrgencyBadge) view;
        return new TestUrgencyBadgeBinding(hotelCellUrgencyBadge, hotelCellUrgencyBadge);
    }

    @NonNull
    public static TestUrgencyBadgeBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static TestUrgencyBadgeBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.test_urgency_badge, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public HotelCellUrgencyBadge getRoot() {
        return this.rootView;
    }
}
