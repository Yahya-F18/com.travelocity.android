package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ScreenshotAlertDialogViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSButton notNowButton;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final ImageView screenshotView;

    @NonNull
    public final UDSButton shareButton;

    private ScreenshotAlertDialogViewBinding(@NonNull LinearLayout linearLayout, @NonNull UDSButton uDSButton, @NonNull ImageView imageView, @NonNull UDSButton uDSButton2) {
        this.rootView = linearLayout;
        this.notNowButton = uDSButton;
        this.screenshotView = imageView;
        this.shareButton = uDSButton2;
    }

    @NonNull
    public static ScreenshotAlertDialogViewBinding bind(@NonNull View view) {
        int i14 = C10001R.id.not_now_button;
        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
        if (uDSButton != null) {
            i14 = C10001R.id.screenshot_view;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C10001R.id.share_button;
                UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                if (uDSButton2 != null) {
                    return new ScreenshotAlertDialogViewBinding((LinearLayout) view, uDSButton, imageView, uDSButton2);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ScreenshotAlertDialogViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ScreenshotAlertDialogViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.screenshot_alert_dialog_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
