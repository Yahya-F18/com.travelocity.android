package com.salesforce.marketingcloud.analytics;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.internal.AbstractRunnableC20158g;
import com.salesforce.marketingcloud.storage.InterfaceC20300a;

/* renamed from: com.salesforce.marketingcloud.analytics.d */
/* loaded from: classes11.dex */
public class C20077d extends AbstractRunnableC20158g {

    /* renamed from: b */
    private final InterfaceC20300a f68266b;

    /* renamed from: c */
    private final String[] f68267c;

    public C20077d(@NonNull InterfaceC20300a interfaceC20300a, @NonNull String[] strArr) {
        super("delete_analytics", new Object[0]);
        this.f68266b = interfaceC20300a;
        this.f68267c = strArr;
    }

    @Override // com.salesforce.marketingcloud.internal.AbstractRunnableC20158g
    /* renamed from: a */
    public void mo57602a() {
        this.f68266b.mo58719a(this.f68267c);
    }
}
