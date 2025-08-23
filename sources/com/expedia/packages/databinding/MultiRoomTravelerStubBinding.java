package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.legacy.search.view.PackageMultiRoomTravelerWidget;
import com.expedia.packages.C16389R;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class MultiRoomTravelerStubBinding implements InterfaceC29070a {

    @NonNull
    private final PackageMultiRoomTravelerWidget rootView;

    private MultiRoomTravelerStubBinding(@NonNull PackageMultiRoomTravelerWidget packageMultiRoomTravelerWidget) {
        this.rootView = packageMultiRoomTravelerWidget;
    }

    @NonNull
    public static MultiRoomTravelerStubBinding bind(@NonNull View view) {
        if (view != null) {
            return new MultiRoomTravelerStubBinding((PackageMultiRoomTravelerWidget) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static MultiRoomTravelerStubBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MultiRoomTravelerStubBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.multi_room_traveler_stub, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public PackageMultiRoomTravelerWidget getRoot() {
        return this.rootView;
    }
}
