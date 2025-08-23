package com.onetrust.otpublishers.headless.p157UI.Helper;

import androidx.annotation.NonNull;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import com.onetrust.otpublishers.headless.Public.Keys.OTFragmentTags;
import com.onetrust.otpublishers.headless.p157UI.fragment.ViewOnClickListenerC19730c;

/* renamed from: com.onetrust.otpublishers.headless.UI.Helper.c */
/* loaded from: classes11.dex */
public class C19631c implements InterfaceC4139u {

    /* renamed from: d */
    public final /* synthetic */ ViewOnClickListenerC19730c f65220d;

    /* renamed from: e */
    public final /* synthetic */ FragmentActivity f65221e;

    public C19631c(ViewOnClickListenerC19730c viewOnClickListenerC19730c, FragmentActivity fragmentActivity) {
        this.f65220d = viewOnClickListenerC19730c;
        this.f65221e = fragmentActivity;
    }

    @Override // androidx.view.InterfaceC4139u
    public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
        if (aVar.compareTo(AbstractC4126q.a.ON_RESUME) == 0) {
            this.f65220d.show(this.f65221e.getSupportFragmentManager(), OTFragmentTags.OT_AGE_GATE_FRAGMENT_TAG);
            this.f65221e.getLifecycle().mo18746d(this);
        }
    }
}
