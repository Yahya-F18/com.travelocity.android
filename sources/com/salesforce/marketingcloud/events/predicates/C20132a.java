package com.salesforce.marketingcloud.events.predicates;

import androidx.annotation.NonNull;

/* renamed from: com.salesforce.marketingcloud.events.predicates.a */
/* loaded from: classes11.dex */
public class C20132a extends AbstractC20137f {

    /* renamed from: e */
    private final AbstractC20137f[] f68647e;

    public C20132a(@NonNull AbstractC20137f... abstractC20137fArr) {
        this.f68647e = abstractC20137fArr;
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    /* renamed from: a */
    public boolean mo57907a() {
        for (AbstractC20137f abstractC20137f : this.f68647e) {
            if (!abstractC20137f.m57914b()) {
                return false;
            }
        }
        return true;
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    @NonNull
    /* renamed from: c */
    public String mo57908c() {
        return "And";
    }
}
