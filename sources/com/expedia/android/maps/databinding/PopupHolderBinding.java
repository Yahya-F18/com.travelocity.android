package com.expedia.android.maps.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import com.expedia.android.maps.C9764R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class PopupHolderBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout popupHost;

    @NonNull
    public final FrameLayout popupWrapper;

    @NonNull
    private final FrameLayout rootView;

    private PopupHolderBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull FrameLayout frameLayout3) {
        this.rootView = frameLayout;
        this.popupHost = frameLayout2;
        this.popupWrapper = frameLayout3;
    }

    @NonNull
    public static PopupHolderBinding bind(@NonNull View view) {
        int i14 = C9764R.id.popupHost;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout == null) {
            throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
        }
        FrameLayout frameLayout2 = (FrameLayout) view;
        return new PopupHolderBinding(frameLayout2, frameLayout, frameLayout2);
    }

    @NonNull
    public static PopupHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PopupHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9764R.layout.popup_holder, viewGroup, false);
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
