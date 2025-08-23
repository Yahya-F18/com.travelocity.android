package com.quantummetric.instrument.internal;

import java.util.ArrayList;

/* renamed from: com.quantummetric.instrument.internal.d */
/* loaded from: classes11.dex */
final class C19987d<T> extends ArrayList<T> {

    /* renamed from: a */
    private a<T> f67345a;

    /* renamed from: com.quantummetric.instrument.internal.d$a */
    public interface a<T> {
        /* renamed from: a */
        void mo56466a();

        /* renamed from: a */
        void mo56467a(T t14);
    }

    public C19987d(a<T> aVar) {
        this.f67345a = aVar;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(T t14) {
        boolean zAdd = super.add(t14);
        a<T> aVar = this.f67345a;
        if (aVar != null) {
            aVar.mo56467a(t14);
        }
        return zAdd;
    }

    @Override // java.util.ArrayList, java.util.AbstractList, java.util.List
    public final T remove(int i14) {
        T t14 = (T) super.remove(i14);
        a<T> aVar = this.f67345a;
        if (aVar != null && t14 != null) {
            aVar.mo56466a();
        }
        return t14;
    }

    @Override // java.util.ArrayList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        boolean zRemove = super.remove(obj);
        try {
            a<T> aVar = this.f67345a;
            if (aVar != null && zRemove) {
                aVar.mo56466a();
            }
        } catch (Throwable unused) {
        }
        return zRemove;
    }
}
