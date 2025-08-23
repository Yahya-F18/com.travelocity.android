package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.SearchView;
import androidx.appcompat.widget.SwitchCompat;
import androidx.recyclerview.widget.RecyclerView;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.f */
/* loaded from: classes11.dex */
public final class C19841f implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final RelativeLayout f66416a;

    /* renamed from: b */
    @NonNull
    public final ImageView f66417b;

    /* renamed from: c */
    @NonNull
    public final ImageView f66418c;

    /* renamed from: d */
    @NonNull
    public final RecyclerView f66419d;

    /* renamed from: e */
    @NonNull
    public final TextView f66420e;

    /* renamed from: f */
    @NonNull
    public final SwitchCompat f66421f;

    /* renamed from: g */
    @NonNull
    public final TextView f66422g;

    /* renamed from: h */
    @NonNull
    public final RelativeLayout f66423h;

    /* renamed from: i */
    @NonNull
    public final TextView f66424i;

    /* renamed from: j */
    @NonNull
    public final SearchView f66425j;

    public C19841f(@NonNull RelativeLayout relativeLayout, @NonNull ImageView imageView, @NonNull ImageView imageView2, @NonNull RecyclerView recyclerView, @NonNull TextView textView, @NonNull SwitchCompat switchCompat, @NonNull TextView textView2, @NonNull RelativeLayout relativeLayout2, @NonNull TextView textView3, @NonNull SearchView searchView, @NonNull View view, @NonNull View view2) {
        this.f66416a = relativeLayout;
        this.f66417b = imageView;
        this.f66418c = imageView2;
        this.f66419d = recyclerView;
        this.f66420e = textView;
        this.f66421f = switchCompat;
        this.f66422g = textView2;
        this.f66423h = relativeLayout2;
        this.f66424i = textView3;
        this.f66425j = searchView;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66416a;
    }
}
