package com.bumptech.glide.manager;

import androidx.annotation.NonNull;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import ue0.InterfaceC75551h;
import xe0.C82588l;

/* compiled from: TargetTracker.java */
/* renamed from: com.bumptech.glide.manager.v */
/* loaded from: classes17.dex */
public final class C8840v implements InterfaceC8832n {

    /* renamed from: d */
    public final Set<InterfaceC75551h<?>> f44213d = Collections.newSetFromMap(new WeakHashMap());

    /* renamed from: i */
    public void m35444i() {
        this.f44213d.clear();
    }

    @NonNull
    /* renamed from: j */
    public List<InterfaceC75551h<?>> m35445j() {
        return C82588l.m260886i(this.f44213d);
    }

    /* renamed from: k */
    public void m35446k(@NonNull InterfaceC75551h<?> interfaceC75551h) {
        this.f44213d.add(interfaceC75551h);
    }

    /* renamed from: l */
    public void m35447l(@NonNull InterfaceC75551h<?> interfaceC75551h) {
        this.f44213d.remove(interfaceC75551h);
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onDestroy() {
        Iterator it = C82588l.m260886i(this.f44213d).iterator();
        while (it.hasNext()) {
            ((InterfaceC75551h) it.next()).onDestroy();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStart() {
        Iterator it = C82588l.m260886i(this.f44213d).iterator();
        while (it.hasNext()) {
            ((InterfaceC75551h) it.next()).onStart();
        }
    }

    @Override // com.bumptech.glide.manager.InterfaceC8832n
    public void onStop() {
        Iterator it = C82588l.m260886i(this.f44213d).iterator();
        while (it.hasNext()) {
            ((InterfaceC75551h) it.next()).onStop();
        }
    }
}
