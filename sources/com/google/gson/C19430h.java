package com.google.gson;

import java.util.ArrayList;
import java.util.Iterator;

/* compiled from: JsonArray.java */
/* renamed from: com.google.gson.h */
/* loaded from: classes10.dex */
public final class C19430h extends AbstractC19433k implements Iterable<AbstractC19433k> {

    /* renamed from: d */
    public final ArrayList<AbstractC19433k> f64290d;

    public C19430h() {
        this.f64290d = new ArrayList<>();
    }

    /* renamed from: A */
    public final AbstractC19433k m53943A() {
        int size = this.f64290d.size();
        if (size == 1) {
            return this.f64290d.get(0);
        }
        throw new IllegalStateException("Array must have size 1, but has size " + size);
    }

    /* renamed from: B */
    public AbstractC19433k m53944B(int i14) {
        return this.f64290d.remove(i14);
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: b */
    public boolean mo53945b() {
        return m53943A().mo53945b();
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof C19430h) && ((C19430h) obj).f64290d.equals(this.f64290d);
        }
        return true;
    }

    public int hashCode() {
        return this.f64290d.hashCode();
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: i */
    public int mo53946i() {
        return m53943A().mo53946i();
    }

    @Override // java.lang.Iterable
    public Iterator<AbstractC19433k> iterator() {
        return this.f64290d.iterator();
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: m */
    public long mo53947m() {
        return m53943A().mo53947m();
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: n */
    public Number mo53948n() {
        return m53943A().mo53948n();
    }

    @Override // com.google.gson.AbstractC19433k
    /* renamed from: o */
    public String mo53949o() {
        return m53943A().mo53949o();
    }

    public int size() {
        return this.f64290d.size();
    }

    /* renamed from: u */
    public void m53950u(AbstractC19433k abstractC19433k) {
        if (abstractC19433k == null) {
            abstractC19433k = C19434l.f64291d;
        }
        this.f64290d.add(abstractC19433k);
    }

    /* renamed from: v */
    public void m53951v(Number number) {
        this.f64290d.add(number == null ? C19434l.f64291d : new C19437o(number));
    }

    /* renamed from: w */
    public void m53952w(String str) {
        this.f64290d.add(str == null ? C19434l.f64291d : new C19437o(str));
    }

    /* renamed from: y */
    public AbstractC19433k m53953y(int i14) {
        return this.f64290d.get(i14);
    }

    public C19430h(int i14) {
        this.f64290d = new ArrayList<>(i14);
    }
}
