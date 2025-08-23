package com.expedia.bookings.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.bookings.C9869R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes4.dex */
public final class LaunchDestinationCardViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView destinationSecondSubtitleTextView;

    @NonNull
    public final TextView destinationSubtitleTextView;

    @NonNull
    public final TextView destinationTitleTextView;

    @NonNull
    public final ImageView leftIcon;

    @NonNull
    public final ImageView rightIcon;

    @NonNull
    private final UDSCardView rootView;

    private LaunchDestinationCardViewBinding(@NonNull UDSCardView uDSCardView, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull ImageView imageView2) {
        this.rootView = uDSCardView;
        this.destinationSecondSubtitleTextView = textView;
        this.destinationSubtitleTextView = textView2;
        this.destinationTitleTextView = textView3;
        this.leftIcon = imageView;
        this.rightIcon = imageView2;
    }

    @NonNull
    public static LaunchDestinationCardViewBinding bind(@NonNull View view) {
        int i14 = C9869R.id.destination_second_subtitle_text_view;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9869R.id.destination_subtitle_text_view;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9869R.id.destination_title_text_view;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    i14 = C9869R.id.left_icon;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        i14 = C9869R.id.right_icon;
                        ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView2 != null) {
                            return new LaunchDestinationCardViewBinding((UDSCardView) view, textView, textView2, textView3, imageView, imageView2);
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LaunchDestinationCardViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LaunchDestinationCardViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9869R.layout.launch_destination_card_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
