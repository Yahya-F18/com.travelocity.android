package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsMapPinSoldOutBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout defaultStateContainer;

    @NonNull
    public final ImageView iconImageViewDefault;

    @NonNull
    public final ImageView iconImageViewSelected;

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final FrameLayout savedSelectedStateContainer;

    @NonNull
    public final FrameLayout savedStateContainer;

    @NonNull
    public final FrameLayout selectedStateContainer;

    private UdsMapPinSoldOutBinding(@NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull FrameLayout frameLayout3, @NonNull FrameLayout frameLayout4, @NonNull FrameLayout frameLayout5) {
        this.rootView = frameLayout;
        this.defaultStateContainer = frameLayout2;
        this.iconImageViewDefault = imageView;
        this.iconImageViewSelected = imageView2;
        this.savedSelectedStateContainer = frameLayout3;
        this.savedStateContainer = frameLayout4;
        this.selectedStateContainer = frameLayout5;
    }

    @NonNull
    public static UdsMapPinSoldOutBinding bind(@NonNull View view) {
        int i14 = C9671R.id.default_state_container;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C9671R.id.icon_image_view_default;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C9671R.id.icon_image_view_selected;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C9671R.id.saved_selected_state_container;
                    FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout2 != null) {
                        i14 = C9671R.id.saved_state_container;
                        FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                        if (frameLayout3 != null) {
                            i14 = C9671R.id.selected_state_container;
                            FrameLayout frameLayout4 = (FrameLayout) C29071b.m86554a(view, i14);
                            if (frameLayout4 != null) {
                                return new UdsMapPinSoldOutBinding((FrameLayout) view, frameLayout, imageView, imageView2, frameLayout2, frameLayout3, frameLayout4);
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsMapPinSoldOutBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsMapPinSoldOutBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_map_pin_sold_out, viewGroup, false);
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
