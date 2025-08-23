package com.quantummetric.instrument.internal;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.bk */
/* loaded from: classes11.dex */
public final class C19943bk {

    /* renamed from: a */
    private final List<InterfaceC19942bj> f66976a = new ArrayList();

    /* renamed from: a */
    public final void m56497a() {
        this.f66976a.clear();
    }

    /* renamed from: a */
    public final void m56498a(AbstractC19923as abstractC19923as) {
        Iterator<InterfaceC19942bj> it = this.f66976a.iterator();
        while (it.hasNext()) {
            if (it.next().mo56496a(abstractC19923as)) {
                it.remove();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m56499a(AbstractC19924at abstractC19924at) {
        if (abstractC19924at instanceof InterfaceC19942bj) {
            this.f66976a.add((InterfaceC19942bj) abstractC19924at);
        }
    }
}
