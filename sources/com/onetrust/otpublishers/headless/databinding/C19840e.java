package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SwitchCompat;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.e */
/* loaded from: classes11.dex */
public final class C19840e implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final FrameLayout f66408a;

    /* renamed from: b */
    @NonNull
    public final TextView f66409b;

    /* renamed from: c */
    @NonNull
    public final RelativeLayout f66410c;

    /* renamed from: d */
    @NonNull
    public final TextView f66411d;

    /* renamed from: e */
    @NonNull
    public final TextView f66412e;

    /* renamed from: f */
    @NonNull
    public final SwitchCompat f66413f;

    /* renamed from: g */
    @NonNull
    public final View f66414g;

    /* renamed from: h */
    @NonNull
    public final TextView f66415h;

    public C19840e(@NonNull FrameLayout frameLayout, @NonNull TextView textView, @NonNull RelativeLayout relativeLayout, @NonNull TextView textView2, @NonNull FrameLayout frameLayout2, @NonNull TextView textView3, @NonNull SwitchCompat switchCompat, @NonNull View view, @NonNull TextView textView4) {
        this.f66408a = frameLayout;
        this.f66409b = textView;
        this.f66410c = relativeLayout;
        this.f66411d = textView2;
        this.f66412e = textView3;
        this.f66413f = switchCompat;
        this.f66414g = view;
        this.f66415h = textView4;
    }

    @NonNull
    /* renamed from: a */
    public FrameLayout m56107a() {
        return this.f66408a;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66408a;
    }
}
