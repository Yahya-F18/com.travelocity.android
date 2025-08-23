package com.salesforce.marketingcloud.events.predicates;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20144g;
import com.salesforce.marketingcloud.events.C20129g;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.events.predicates.h */
/* loaded from: classes11.dex */
public abstract class AbstractC20139h<T> extends AbstractC20137f {

    /* renamed from: i */
    private static final String f68657i = C20144g.m57918a("ValuePredicate");

    /* renamed from: e */
    private final Object f68658e;

    /* renamed from: f */
    private final C20129g.a f68659f;

    /* renamed from: g */
    private final Object f68660g;

    /* renamed from: h */
    private final String f68661h;

    public AbstractC20139h(Object obj, @NonNull C20129g.a aVar, Object obj2) {
        this.f68658e = obj;
        this.f68659f = aVar;
        this.f68660g = obj2;
        this.f68661h = String.format("%s %s %s", obj, aVar, obj2);
    }

    /* renamed from: a */
    public abstract T mo57909a(Object obj);

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    /* renamed from: a */
    public final boolean mo57907a() {
        try {
            return mo57910a(mo57909a(this.f68658e), this.f68659f, mo57909a(this.f68660g));
        } catch (Exception e14) {
            C20144g.m57928b(f68657i, e14, "Unable to evaluate predicate.  Returning default value of 'false'", new Object[0]);
            return false;
        }
    }

    /* renamed from: a */
    public abstract boolean mo57910a(T t14, @NonNull C20129g.a aVar, T t15) throws UnsupportedOperationException;

    @Override // com.salesforce.marketingcloud.events.predicates.AbstractC20137f
    @NonNull
    /* renamed from: c */
    public String mo57908c() {
        return this.f68661h;
    }
}
