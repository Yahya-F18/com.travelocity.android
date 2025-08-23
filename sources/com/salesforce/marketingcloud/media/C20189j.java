package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import com.salesforce.marketingcloud.media.AbstractC20200u;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.j */
/* loaded from: classes11.dex */
public class C20189j extends AbstractC20180a<Object> {

    /* renamed from: f */
    private InterfaceC20185f f68937f;

    public C20189j(C20194o c20194o, C20198s c20198s, InterfaceC20185f interfaceC20185f) {
        super(c20194o, null, c20198s);
        this.f68937f = interfaceC20185f;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58223a() {
        super.mo58223a();
        this.f68937f = null;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58224a(AbstractC20200u.b bVar) {
        InterfaceC20185f interfaceC20185f = this.f68937f;
        if (interfaceC20185f != null) {
            interfaceC20185f.mo58233a();
        }
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58225a(Exception exc) {
        InterfaceC20185f interfaceC20185f = this.f68937f;
        if (interfaceC20185f != null) {
            interfaceC20185f.mo58235a(exc);
        }
    }
}
