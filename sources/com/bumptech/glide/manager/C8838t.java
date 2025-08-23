package com.bumptech.glide.manager;

import android.util.Log;
import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;
import te0.InterfaceC72485d;
import xe0.C82588l;

/* compiled from: RequestTracker.java */
/* renamed from: com.bumptech.glide.manager.t */
/* loaded from: classes17.dex */
public class C8838t {

    /* renamed from: a */
    public final Set<InterfaceC72485d> f44203a = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: b */
    public final Set<InterfaceC72485d> f44204b = new HashSet();

    /* renamed from: c */
    public boolean f44205c;

    /* renamed from: a */
    public boolean m35426a(InterfaceC72485d interfaceC72485d) {
        boolean z14 = true;
        if (interfaceC72485d == null) {
            return true;
        }
        boolean zRemove = this.f44203a.remove(interfaceC72485d);
        if (!this.f44204b.remove(interfaceC72485d) && !zRemove) {
            z14 = false;
        }
        if (z14) {
            interfaceC72485d.clear();
        }
        return z14;
    }

    /* renamed from: b */
    public void m35427b() {
        Iterator it = C82588l.m260886i(this.f44203a).iterator();
        while (it.hasNext()) {
            m35426a((InterfaceC72485d) it.next());
        }
        this.f44204b.clear();
    }

    /* renamed from: c */
    public void m35428c() {
        this.f44205c = true;
        for (InterfaceC72485d interfaceC72485d : C82588l.m260886i(this.f44203a)) {
            if (interfaceC72485d.isRunning() || interfaceC72485d.mo35459g()) {
                interfaceC72485d.clear();
                this.f44204b.add(interfaceC72485d);
            }
        }
    }

    /* renamed from: d */
    public void m35429d() {
        this.f44205c = true;
        for (InterfaceC72485d interfaceC72485d : C82588l.m260886i(this.f44203a)) {
            if (interfaceC72485d.isRunning()) {
                interfaceC72485d.mo35455c();
                this.f44204b.add(interfaceC72485d);
            }
        }
    }

    /* renamed from: e */
    public void m35430e() {
        for (InterfaceC72485d interfaceC72485d : C82588l.m260886i(this.f44203a)) {
            if (!interfaceC72485d.mo35459g() && !interfaceC72485d.mo35458f()) {
                interfaceC72485d.clear();
                if (this.f44205c) {
                    this.f44204b.add(interfaceC72485d);
                } else {
                    interfaceC72485d.mo35463k();
                }
            }
        }
    }

    /* renamed from: f */
    public void m35431f() {
        this.f44205c = false;
        for (InterfaceC72485d interfaceC72485d : C82588l.m260886i(this.f44203a)) {
            if (!interfaceC72485d.mo35459g() && !interfaceC72485d.isRunning()) {
                interfaceC72485d.mo35463k();
            }
        }
        this.f44204b.clear();
    }

    /* renamed from: g */
    public void m35432g(@NonNull InterfaceC72485d interfaceC72485d) {
        this.f44203a.add(interfaceC72485d);
        if (!this.f44205c) {
            interfaceC72485d.mo35463k();
            return;
        }
        interfaceC72485d.clear();
        if (Log.isLoggable("RequestTracker", 2)) {
            Log.v("RequestTracker", "Paused, delaying request");
        }
        this.f44204b.add(interfaceC72485d);
    }

    public String toString() {
        return super.toString() + "{numRequests=" + this.f44203a.size() + ", isPaused=" + this.f44205c + "}";
    }
}
