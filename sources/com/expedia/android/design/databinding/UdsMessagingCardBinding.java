package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLink;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsMessagingCardBinding implements InterfaceC29070a {

    @NonNull
    public final TextView messagingCardBody;

    @NonNull
    public final TextView messagingCardHeader;

    @NonNull
    public final ImageView messagingCardIcon;

    @NonNull
    public final ImageView messagingCardIconWithBackground;

    @NonNull
    public final LinearLayout messagingCardLayout;

    @NonNull
    public final ImageView messagingCardMark;

    @NonNull
    public final UDSLink messagingCardPrimaryButton;

    @NonNull
    public final UDSLink messagingCardSecondaryButton;

    @NonNull
    private final LinearLayout rootView;

    private UdsMessagingCardBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout2, @NonNull ImageView imageView3, @NonNull UDSLink uDSLink, @NonNull UDSLink uDSLink2) {
        this.rootView = linearLayout;
        this.messagingCardBody = textView;
        this.messagingCardHeader = textView2;
        this.messagingCardIcon = imageView;
        this.messagingCardIconWithBackground = imageView2;
        this.messagingCardLayout = linearLayout2;
        this.messagingCardMark = imageView3;
        this.messagingCardPrimaryButton = uDSLink;
        this.messagingCardSecondaryButton = uDSLink2;
    }

    @NonNull
    public static UdsMessagingCardBinding bind(@NonNull View view) {
        int i14 = C9671R.id.messaging_card_body;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9671R.id.messaging_card_header;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9671R.id.messaging_card_icon;
                ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                if (imageView != null) {
                    i14 = C9671R.id.messaging_card_icon_with_background;
                    ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView2 != null) {
                        LinearLayout linearLayout = (LinearLayout) view;
                        i14 = C9671R.id.messaging_card_mark;
                        ImageView imageView3 = (ImageView) C29071b.m86554a(view, i14);
                        if (imageView3 != null) {
                            i14 = C9671R.id.messaging_card_primary_button;
                            UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                            if (uDSLink != null) {
                                i14 = C9671R.id.messaging_card_secondary_button;
                                UDSLink uDSLink2 = (UDSLink) C29071b.m86554a(view, i14);
                                if (uDSLink2 != null) {
                                    return new UdsMessagingCardBinding(linearLayout, textView, textView2, imageView, imageView2, linearLayout, imageView3, uDSLink, uDSLink2);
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
    public static UdsMessagingCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsMessagingCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_messaging_card, viewGroup, false);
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
