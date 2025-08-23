package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.car.CollisionProtectionView;
import com.expediagroup.egds.components.core.views.EGDSLink;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationCollisionProtectionViewBinding implements InterfaceC29070a {

    @NonNull
    public final EGDSLink addCollisionProtectionLink;

    @NonNull
    private final CollisionProtectionView rootView;

    private ItinConfirmationCollisionProtectionViewBinding(@NonNull CollisionProtectionView collisionProtectionView, @NonNull EGDSLink eGDSLink) {
        this.rootView = collisionProtectionView;
        this.addCollisionProtectionLink = eGDSLink;
    }

    @NonNull
    public static ItinConfirmationCollisionProtectionViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.add_collision_protection_link;
        EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
        if (eGDSLink != null) {
            return new ItinConfirmationCollisionProtectionViewBinding((CollisionProtectionView) view, eGDSLink);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationCollisionProtectionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationCollisionProtectionViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_collision_protection_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CollisionProtectionView getRoot() {
        return this.rootView;
    }
}
