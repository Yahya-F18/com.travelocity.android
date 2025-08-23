package com.salesforce.marketingcloud.analytics;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.storage.InterfaceC20300a;
import com.salesforce.marketingcloud.util.Crypto;

/* renamed from: com.salesforce.marketingcloud.analytics.a */
/* loaded from: classes11.dex */
public class C20074a extends AbstractRunnableC20158g {

    /* renamed from: b */
    private final InterfaceC20300a f68230b;

    /* renamed from: c */
    private final Crypto f68231c;

    /* renamed from: d */
    private final C20075b f68232d;

    public C20074a(@NonNull InterfaceC20300a interfaceC20300a, @NonNull Crypto crypto, @NonNull C20075b c20075b) {
        super("add_analytic", new Object[0]);
        this.f68230b = interfaceC20300a;
        this.f68231c = crypto;
        this.f68232d = c20075b;
    }

    @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
    /* renamed from: a */
    public void mo57602a() {
        try {
            this.f68230b.mo58720a(this.f68232d, this.f68231c);
        } catch (Exception e14) {
            C20144g.m57928b(AnalyticsManager.TAG, e14, "Unable to record analytic [%d].", Integer.valueOf(this.f68232d.m57608a()));
        }
    }
}
