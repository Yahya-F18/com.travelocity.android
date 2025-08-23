package com.google.gson;

import java.util.Map;
import java.util.Set;
import op3.C58191h;

/* compiled from: JsonObject.java */
/* renamed from: com.google.gson.m */
/* loaded from: classes10.dex */
public final class C19435m extends AbstractC19433k {

    /* renamed from: d */
    public final C58191h<String, AbstractC19433k> f64292d = new C58191h<>(false);

    /* renamed from: A */
    public void m53962A(String str, String str2) {
        m53972u(str, str2 == null ? C19434l.f64291d : new C19437o(str2));
    }

    /* renamed from: B */
    public Map<String, AbstractC19433k> m53963B() {
        return this.f64292d;
    }

    /* renamed from: C */
    public Set<Map.Entry<String, AbstractC19433k>> m53964C() {
        return this.f64292d.entrySet();
    }

    /* renamed from: D */
    public AbstractC19433k m53965D(String str) {
        return this.f64292d.get(str);
    }

    /* renamed from: E */
    public C19430h m53966E(String str) {
        return (C19430h) this.f64292d.get(str);
    }

    /* renamed from: F */
    public C19435m m53967F(String str) {
        return (C19435m) this.f64292d.get(str);
    }

    /* renamed from: G */
    public C19437o m53968G(String str) {
        return (C19437o) this.f64292d.get(str);
    }

    /* renamed from: H */
    public boolean m53969H(String str) {
        return this.f64292d.containsKey(str);
    }

    /* renamed from: J */
    public Set<String> m53970J() {
        return this.f64292d.keySet();
    }

    /* renamed from: K */
    public AbstractC19433k m53971K(String str) {
        return this.f64292d.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C19435m) && ((C19435m) obj).f64292d.equals(this.f64292d);
        }
        return true;
    }

    public int hashCode() {
        return this.f64292d.hashCode();
    }

    public int size() {
        return this.f64292d.size();
    }

    /* renamed from: u */
    public void m53972u(String str, AbstractC19433k abstractC19433k) {
        C58191h<String, AbstractC19433k> c58191h = this.f64292d;
        if (abstractC19433k == null) {
            abstractC19433k = C19434l.f64291d;
        }
        c58191h.put(str, abstractC19433k);
    }

    /* renamed from: v */
    public void m53973v(String str, Boolean bool) {
        m53972u(str, bool == null ? C19434l.f64291d : new C19437o(bool));
    }

    /* renamed from: w */
    public void m53974w(String str, Character ch4) {
        m53972u(str, ch4 == null ? C19434l.f64291d : new C19437o(ch4));
    }

    /* renamed from: y */
    public void m53975y(String str, Number number) {
        m53972u(str, number == null ? C19434l.f64291d : new C19437o(number));
    }
}
