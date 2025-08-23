package com.onetrust.otpublishers.headless.p157UI.Helper;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19760j1;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.d */
/* loaded from: classes11.dex */
public class C19632d implements InterfaceC4139u {

    /* renamed from: d */
    public final /* synthetic */ ViewOnClickListenerC19760j1 f65222d;

    /* renamed from: e */
    public final /* synthetic */ FragmentActivity f65223e;

    public C19632d(ViewOnClickListenerC19760j1 viewOnClickListenerC19760j1, FragmentActivity fragmentActivity) {
        this.f65222d = viewOnClickListenerC19760j1;
        this.f65223e = fragmentActivity;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f65222d.show(this.f65223e.getSupportFragmentManager(), OTFragmentTags.OT_UC_PURPOSES_FRAGMENT_TAG);
            this.f65223e.getLifecycle().mo18746d(this);
        }
    }
}
