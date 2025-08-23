package com.quantummetric.instrument.internal;

import android.view.View;
import com.quantummetric.instrument.EventListener;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;

/* renamed from: com.quantummetric.instrument.internal.k */
/* loaded from: classes11.dex */
public final class C20031k {

    /* renamed from: a */
    private final Set<EventListener<View>> f67906a = new CopyOnWriteArraySet();

    /* renamed from: b */
    private final Set<EventListener<?>> f67907b = new CopyOnWriteArraySet();

    /* renamed from: a */
    public final void m57362a() {
        try {
            Iterator<EventListener<?>> it = this.f67907b.iterator();
            while (it.hasNext()) {
                it.next().onEvent(null);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m57365b() {
        this.f67906a.clear();
        this.f67907b.clear();
    }

    /* renamed from: a */
    public final void m57363a(View view) {
        try {
            Iterator<EventListener<View>> it = this.f67906a.iterator();
            while (it.hasNext()) {
                it.next().onEvent(view);
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    public final void m57366b(EventListener<?> eventListener) {
        this.f67907b.add(eventListener);
    }

    /* renamed from: a */
    public final void m57364a(EventListener<View> eventListener) {
        this.f67906a.add(eventListener);
    }
}
