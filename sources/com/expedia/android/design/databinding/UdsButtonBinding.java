package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsButtonBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final ImageView udsButtonIcon;

    @NonNull
    public final TextView udsButtonLabel;

    @NonNull
    public final UDSBadge udsButtonLabelBadgeText;

    @NonNull
    public final TextView udsButtonLabelSubtext;

    private UdsButtonBinding(@NonNull View view, @NonNull ImageView imageView, @NonNull TextView textView, @NonNull UDSBadge uDSBadge, @NonNull TextView textView2) {
        this.rootView = view;
        this.udsButtonIcon = imageView;
        this.udsButtonLabel = textView;
        this.udsButtonLabelBadgeText = uDSBadge;
        this.udsButtonLabelSubtext = textView2;
    }

    @NonNull
    public static UdsButtonBinding bind(@NonNull View view) {
        int i14 = C9671R.id.uds_button_icon;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9671R.id.uds_button_label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.uds_button_label_badge_text;
                UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
                if (uDSBadge != null) {
                    i14 = C9671R.id.uds_button_label_subtext;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new UdsButtonBinding(view, imageView, textView, uDSBadge, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsButtonBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_button, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
