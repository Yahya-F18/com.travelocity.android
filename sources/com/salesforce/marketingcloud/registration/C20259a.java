package com.salesforce.marketingcloud.registration;

import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.storage.InterfaceC20338k;
import com.salesforce.marketingcloud.util.Crypto;

/* renamed from: com.salesforce.marketingcloud.registration.a */
/* loaded from: classes11.dex */
public class C20259a extends AbstractRunnableC20158g {

    /* renamed from: b */
    private final InterfaceC20338k f69336b;

    /* renamed from: c */
    private final Crypto f69337c;

    /* renamed from: d */
    private final Registration f69338d;

    /* renamed from: e */
    private final boolean f69339e;

    public C20259a(InterfaceC20338k interfaceC20338k, Crypto crypto, Registration registration, boolean z14) {
        super(z14 ? "update_registration" : "add_registration", new Object[0]);
        this.f69336b = interfaceC20338k;
        this.f69337c = crypto;
        this.f69338d = registration;
        this.f69339e = z14;
    }

    @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
    /* renamed from: a */
    public void mo57602a() {
        try {
            if (this.f69339e) {
                this.f69336b.mo58893b(this.f69338d, this.f69337c);
            } else {
                this.f69336b.mo58892a(this.f69338d, this.f69337c);
            }
        } catch (Exception e14) {
            C20144g.m57928b(RegistrationManager.f69333a, e14, "Unable to %s registration", this.f69339e ? "update" : "add");
        }
    }
}
