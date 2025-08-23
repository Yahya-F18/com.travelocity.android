package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import androidx.annotation.NonNull;
import androidx.appcompat.app.C1575q;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.a */
/* loaded from: classes11.dex */
public class C19825a implements InterfaceC4139u {

    /* renamed from: d */
    public final /* synthetic */ C1575q f66249d;

    /* renamed from: e */
    public final /* synthetic */ FragmentActivity f66250e;

    /* renamed from: f */
    public final /* synthetic */ String f66251f;

    public C19825a(C1575q c1575q, FragmentActivity fragmentActivity, String str) {
        this.f66249d = c1575q;
        this.f66250e = fragmentActivity;
        this.f66251f = str;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f66249d.show(this.f66250e.getSupportFragmentManager(), this.f66251f);
            this.f66250e.getLifecycle().mo18746d(this);
        }
    }
}
