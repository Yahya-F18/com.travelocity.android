package com.salesforce.marketingcloud.events.predicates;

import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;

/* renamed from: com.salesforce.marketingcloud.events.predicates.f */
/* loaded from: classes11.dex */
public abstract class AbstractC20137f {

    /* renamed from: b */
    @NonNull
    public static final AbstractC20137f f68652b = new a();

    /* renamed from: c */
    @NonNull
    public static final AbstractC20137f f68653c = new b();

    /* renamed from: d */
    private static final String f68654d = C20144g.m57918a("Predicate");

    /* renamed from: a */
    private Boolean f68655a;

    /* renamed from: com.salesforce.marketingcloud.events.predicates.f$a */
    public class a extends AbstractC20137f {
        @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
        /* renamed from: a */
        public boolean mo57907a() {
            return true;
        }

        @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
        @NonNull
        /* renamed from: c */
        public String mo57908c() {
            return InterfaceC20301b.a.f69438p;
        }
    }

    /* renamed from: com.salesforce.marketingcloud.events.predicates.f$b */
    public class b extends AbstractC20137f {
        @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
        /* renamed from: a */
        public boolean mo57907a() {
            return false;
        }

        @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
        @NonNull
        /* renamed from: c */
        public String mo57908c() {
            return "false";
        }
    }

    /* renamed from: a */
    public abstract boolean mo57907a();

    /* renamed from: b */
    public final boolean m57914b() {
        if (this.f68655a == null) {
            this.f68655a = Boolean.valueOf(mo57907a());
        }
        C20144g.m57934d(f68654d, "%s %s", mo57908c(), this.f68655a.booleanValue() ? "passed" : "failed");
        return this.f68655a.booleanValue();
    }

    @NonNull
    /* renamed from: c */
    public abstract String mo57908c();
}
