package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.hotels.C15181R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class EtpBulletTextBinding implements InterfaceC29070a {

    @NonNull
    public final TextView bullet;

    @NonNull
    public final ImageView icon;

    @NonNull
    public final ImageView mark;

    @NonNull
    public final TextView policyText;

    @NonNull
    private final LinearLayout rootView;

    private EtpBulletTextBinding(@NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull TextView textView2) {
        this.rootView = linearLayout;
        this.bullet = textView;
        this.icon = imageView;
        this.mark = imageView2;
        this.policyText = textView2;
    }

    @NonNull
    public static EtpBulletTextBinding bind(@NonNull View view) {
        int i14 = C15181R.id.bullet;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C15181R.id.icon;
            ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
            if (imageView != null) {
                i14 = C15181R.id.mark;
                ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                if (imageView2 != null) {
                    i14 = C15181R.id.policy_text;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        return new EtpBulletTextBinding((LinearLayout) view, textView, imageView, imageView2, textView2);
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static EtpBulletTextBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EtpBulletTextBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.etp_bullet_text, viewGroup, false);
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
