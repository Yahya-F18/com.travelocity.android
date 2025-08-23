package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.c */
/* loaded from: classes11.dex */
public final class C19838c implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final CoordinatorLayout f66399a;

    /* renamed from: b */
    @NonNull
    public final C19843h f66400b;

    public C19838c(@NonNull CoordinatorLayout coordinatorLayout, @NonNull C19843h c19843h) {
        this.f66399a = coordinatorLayout;
        this.f66400b = c19843h;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66399a;
    }
}
