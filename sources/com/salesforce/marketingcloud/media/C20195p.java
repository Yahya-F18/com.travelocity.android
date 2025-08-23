package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.widget.ImageView;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import java.lang.ref.Reference;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.p */
/* loaded from: classes11.dex */
public class C20195p extends AbstractC20180a<ImageView> {

    /* renamed from: f */
    InterfaceC20185f f68979f;

    public C20195p(C20194o c20194o, C20201v<ImageView> c20201v, C20198s c20198s, InterfaceC20185f interfaceC20185f) {
        super(c20194o, c20201v, c20198s);
        this.f68979f = interfaceC20185f;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58223a() {
        super.mo58223a();
        this.f68979f = null;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58224a(AbstractC20200u.b bVar) {
        Reference reference = this.f68892b;
        ImageView imageView = reference != null ? (ImageView) reference.get() : null;
        if (imageView == null) {
            return;
        }
        C20191l.m58265a(imageView, m58226b().f68963a, bVar);
        InterfaceC20185f interfaceC20185f = this.f68979f;
        if (interfaceC20185f != null) {
            interfaceC20185f.mo58233a();
        }
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20180a
    /* renamed from: a */
    public void mo58225a(Exception exc) {
        InterfaceC20185f interfaceC20185f = this.f68979f;
        if (interfaceC20185f != null) {
            interfaceC20185f.mo58235a(exc);
        }
    }
}
