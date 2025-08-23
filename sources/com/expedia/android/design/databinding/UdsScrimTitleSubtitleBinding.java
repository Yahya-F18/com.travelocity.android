package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsScrimTitleSubtitleBinding implements InterfaceC29070a {

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView scrimSecondSubtitle;

    @NonNull
    public final TextView scrimSubtitle;

    @NonNull
    public final TextView scrimTitle;

    private UdsScrimTitleSubtitleBinding(@NonNull View view, @NonNull TextView textView, @NonNull TextView textView2, @NonNull TextView textView3) {
        this.rootView = view;
        this.scrimSecondSubtitle = textView;
        this.scrimSubtitle = textView2;
        this.scrimTitle = textView3;
    }

    @NonNull
    public static UdsScrimTitleSubtitleBinding bind(@NonNull View view) {
        int i14 = C9671R.id.scrim_second_subtitle;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9671R.id.scrim_subtitle;
            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
            if (textView2 != null) {
                i14 = C9671R.id.scrim_title;
                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                if (textView3 != null) {
                    return new UdsScrimTitleSubtitleBinding(view, textView, textView2, textView3);
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static UdsScrimTitleSubtitleBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C9671R.layout.uds_scrim_title_subtitle, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
