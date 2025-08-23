package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.hotels.C15181R;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FavoriteIconBinding implements InterfaceC29070a {

    @NonNull
    private final FavoriteIcon rootView;

    private FavoriteIconBinding(@NonNull FavoriteIcon favoriteIcon) {
        this.rootView = favoriteIcon;
    }

    @NonNull
    public static FavoriteIconBinding bind(@NonNull View view) {
        if (view != null) {
            return new FavoriteIconBinding((FavoriteIcon) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static FavoriteIconBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FavoriteIconBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.favorite_icon, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FavoriteIcon getRoot() {
        return this.rootView;
    }
}
