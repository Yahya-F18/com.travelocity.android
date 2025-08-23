package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsEmptyStateBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub buttonStub;

    @NonNull
    public final TextView emptyStateBody;

    @NonNull
    public final TextView emptyStateHeading;

    @NonNull
    public final ImageView emptyStateIcon;

    @NonNull
    private final View rootView;

    private UdsEmptyStateBinding(@NonNull View view, @NonNull ViewStub viewStub, @NonNull TextView textView, @NonNull TextView textView2, @NonNull ImageView imageView) {
        this.rootView = view;
        this.buttonStub = viewStub;
        this.emptyStateBody = textView;
        this.emptyStateHeading = textView2;
        this.emptyStateIcon = imageView;
    }

    @NonNull
    public static UdsEmptyStateBinding bind(@NonNull View view) {
        int i14 = C9671R.id.button_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C9671R.id.empty_state_body;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C9671R.id.empty_state_heading;
                TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                if (textView2 != null) {
                    i14 = C9671R.id.empty_state_icon;
                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                    if (imageView != null) {
                        return new UdsEmptyStateBinding(view, viewStub, textView, textView2, imageView);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsEmptyStateBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_empty_state, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
