package com.onetrust.otpublishers.headless.databinding;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import p264g8.InterfaceC29070a;

/* renamed from: com.onetrust.otpublishers.headless.databinding.b */
/* loaded from: classes11.dex */
public final class C19837b implements InterfaceC29070a {

    /* renamed from: a */
    @NonNull
    public final CoordinatorLayout f66396a;

    /* renamed from: b */
    @NonNull
    public final C19841f f66397b;

    /* renamed from: c */
    @NonNull
    public final CoordinatorLayout f66398c;

    public C19837b(@NonNull CoordinatorLayout coordinatorLayout, @NonNull C19841f c19841f, @NonNull CoordinatorLayout coordinatorLayout2) {
        this.f66396a = coordinatorLayout;
        this.f66397b = c19841f;
        this.f66398c = coordinatorLayout2;
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.f66396a;
    }
}
