package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSLink;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class GenericSlimCardBinding implements InterfaceC29070a {

    @NonNull
    private final FrameLayout rootView;

    @NonNull
    public final LinearLayout slimCard;

    @NonNull
    public final FrameLayout slimCardBackground;

    @NonNull
    public final ImageView slimCardIcon;

    @NonNull
    public final ImageView slimCardIconWithBackground;

    @NonNull
    public final ImageView slimCardMark;

    @NonNull
    public final UDSLink slimCardPrimaryButton;

    @NonNull
    public final UDSLink slimCardSecondaryButton;

    @NonNull
    public final TextView slimCardSubtitle;

    @NonNull
    public final TextView slimCardTitle;

    private GenericSlimCardBinding(@NonNull FrameLayout frameLayout, @NonNull LinearLayout linearLayout, @NonNull FrameLayout frameLayout2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull ImageView imageView3, @NonNull UDSLink uDSLink, @NonNull UDSLink uDSLink2, @NonNull TextView textView, @NonNull TextView textView2) {
        this.rootView = frameLayout;
        this.slimCard = linearLayout;
        this.slimCardBackground = frameLayout2;
        this.slimCardIcon = imageView;
        this.slimCardIconWithBackground = imageView2;
        this.slimCardMark = imageView3;
        this.slimCardPrimaryButton = uDSLink;
        this.slimCardSecondaryButton = uDSLink2;
        this.slimCardSubtitle = textView;
        this.slimCardTitle = textView2;
    }

    @NonNull
    public static GenericSlimCardBinding bind(@NonNull View view) {
        int i14 = C15181R.id.slim_card;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            FrameLayout frameLayout = (FrameLayout) view;
            i14 = C15181R.id.slim_card_icon;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C15181R.id.slim_card_icon_with_background;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C15181R.id.slim_card_mark;
                    ImageView imageView3 = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView3 != null) {
                        i14 = C15181R.id.slim_card_primary_button;
                        UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                        if (uDSLink != null) {
                            i14 = C15181R.id.slim_card_secondary_button;
                            UDSLink uDSLink2 = (UDSLink) C29071b.m86554a(view, i14);
                            if (uDSLink2 != null) {
                                i14 = C15181R.id.slim_card_subtitle;
                                TextView textView = (TextView) C29071b.m86554a(view, i14);
                                if (textView != null) {
                                    i14 = C15181R.id.slim_card_title;
                                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView2 != null) {
                                        return new GenericSlimCardBinding(frameLayout, linearLayout, frameLayout, imageView, imageView2, imageView3, uDSLink, uDSLink2, textView, textView2);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static GenericSlimCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static GenericSlimCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.generic_slim_card, viewGroup, false);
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
