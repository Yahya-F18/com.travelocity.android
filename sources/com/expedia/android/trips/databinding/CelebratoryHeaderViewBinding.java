package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.celebratoryheader.CelebratoryHeaderView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class CelebratoryHeaderViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView confirmationAlternateHeaderIllustration;

    @NonNull
    public final ImageView confirmationCelebratoryHeaderIllustration;

    @NonNull
    public final TextView confirmationCelebratoryText;

    @NonNull
    private final CelebratoryHeaderView rootView;

    private CelebratoryHeaderViewBinding(@NonNull CelebratoryHeaderView celebratoryHeaderView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView) {
        this.rootView = celebratoryHeaderView;
        this.confirmationAlternateHeaderIllustration = imageView;
        this.confirmationCelebratoryHeaderIllustration = imageView2;
        this.confirmationCelebratoryText = textView;
    }

    @NonNull
    public static CelebratoryHeaderViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.confirmation_alternate_header_illustration;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.confirmation_celebratory_header_illustration;
            ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
            if (imageView2 != null) {
                i14 = C9867R.id.confirmation_celebratory_text;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    return new CelebratoryHeaderViewBinding((CelebratoryHeaderView) view, imageView, imageView2, textView);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static CelebratoryHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static CelebratoryHeaderViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.celebratory_header_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public CelebratoryHeaderView getRoot() {
        return this.rootView;
    }
}
