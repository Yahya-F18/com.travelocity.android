package com.salesforce.marketingcloud.analytics.stats;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.analytics.AnalyticsManager;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.storage.InterfaceC20302c;
import com.salesforce.marketingcloud.util.Crypto;

/* renamed from: com.salesforce.marketingcloud.analytics.stats.a */
/* loaded from: classes11.dex */
public class C20104a extends AbstractRunnableC20158g {

    /* renamed from: b */
    private final InterfaceC20302c f68375b;

    /* renamed from: c */
    private final Crypto f68376c;

    /* renamed from: d */
    private final C20105b f68377d;

    public C20104a(@NonNull InterfaceC20302c interfaceC20302c, @NonNull Crypto crypto, @NonNull C20105b c20105b) {
        super("add_device_stat", new Object[0]);
        this.f68375b = interfaceC20302c;
        this.f68376c = crypto;
        this.f68377d = c20105b;
    }

    @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
    /* renamed from: a */
    public void mo57602a() {
        try {
            this.f68375b.mo58741a(this.f68377d, this.f68376c);
        } catch (Exception e14) {
            C20144g.m57928b(AnalyticsManager.TAG, e14, "Unable to record device stat [%d].", Integer.valueOf(this.f68377d.m57710d()));
        }
    }
}
