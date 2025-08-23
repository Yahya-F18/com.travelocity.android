package com.salesforce.marketingcloud.events.predicates;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@SourceDebugExtension
/* renamed from: com.salesforce.marketingcloud.events.predicates.e */
/* loaded from: classes11.dex */
public final class C20136e extends AbstractC20137f {

    /* renamed from: e */
    @NotNull
    private AbstractC20137f[] f68651e;

    public C20136e(@NotNull AbstractC20137f... predicates) {
        Intrinsics.checkNotNullParameter(predicates, "predicates");
        this.f68651e = predicates;
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    /* renamed from: a */
    public boolean mo57907a() {
        for (AbstractC20137f abstractC20137f : this.f68651e) {
            if (abstractC20137f.m57914b()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    @NotNull
    /* renamed from: c */
    public String mo57908c() {
        return "Or";
    }
}
