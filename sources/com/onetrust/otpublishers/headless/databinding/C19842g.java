package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.g */
/* loaded from: classes11.dex */
public final class C19842g implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final RelativeLayout f66426a;

    /* renamed from: b */
    @NonNull
    public final SwitchCompat f66427b;

    /* renamed from: c */
    @NonNull
    public final ImageView f66428c;

    /* renamed from: d */
    @NonNull
    public final SwitchCompat f66429d;

    /* renamed from: e */
    @NonNull
    public final TextView f66430e;

    /* renamed from: f */
    @NonNull
    public final View f66431f;

    /* renamed from: g */
    @NonNull
    public final TextView f66432g;

    /* renamed from: h */
    @NonNull
    public final RelativeLayout f66433h;

    public C19842g(@NonNull RelativeLayout relativeLayout, @NonNull SwitchCompat switchCompat, @NonNull ImageView imageView, @NonNull SwitchCompat switchCompat2, @NonNull TextView textView, @NonNull TextView textView2, @NonNull View view, @NonNull TextView textView3, @NonNull RelativeLayout relativeLayout2) {
        this.f66426a = relativeLayout;
        this.f66427b = switchCompat;
        this.f66428c = imageView;
        this.f66429d = switchCompat2;
        this.f66430e = textView;
        this.f66431f = view;
        this.f66432g = textView3;
        this.f66433h = relativeLayout2;
    }

    @NonNull
    /* renamed from: a */
    public RelativeLayout m56108a() {
        return this.f66426a;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66426a;
    }
}
