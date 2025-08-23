package com.bumptech.glide.manager;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.view.AbstractC4126q;
import com.bumptech.glide.ComponentCallbacks2C8780b;
import com.bumptech.glide.ComponentCallbacks2C8789j;
import com.bumptech.glide.manager.C8836r;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import xe0.C82588l;

/* compiled from: LifecycleRequestManagerRetriever.java */
/* renamed from: com.bumptech.glide.manager.o */
/* loaded from: classes17.dex */
public final class C8833o {

    /* renamed from: a */
    public final Map<AbstractC4126q, ComponentCallbacks2C8789j> f44179a = new HashMap();

    /* renamed from: b */
    @NonNull
    public final C8836r.b f44180b;

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.o$b */
    public final class b implements InterfaceC8837s {

        /* renamed from: a */
        public final FragmentManager f44183a;

        public b(FragmentManager fragmentManager) {
            this.f44183a = fragmentManager;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8837s
        @NonNull
        /* renamed from: a */
        public Set<ComponentCallbacks2C8789j> mo35387a() {
            HashSet hashSet = new HashSet();
            m35390b(this.f44183a, hashSet);
            return hashSet;
        }

        /* renamed from: b */
        public final void m35390b(FragmentManager fragmentManager, Set<ComponentCallbacks2C8789j> set) {
            List<Fragment> listM18090D0 = fragmentManager.m18090D0();
            int size = listM18090D0.size();
            for (int i14 = 0; i14 < size; i14++) {
                Fragment fragment = listM18090D0.get(i14);
                m35390b(fragment.getChildFragmentManager(), set);
                ComponentCallbacks2C8789j componentCallbacks2C8789jM35388a = C8833o.this.m35388a(fragment.getLifecycle());
                if (componentCallbacks2C8789jM35388a != null) {
                    set.add(componentCallbacks2C8789jM35388a);
                }
            }
        }
    }

    public C8833o(@NonNull C8836r.b bVar) {
        this.f44180b = bVar;
    }

    /* renamed from: a */
    public ComponentCallbacks2C8789j m35388a(AbstractC4126q abstractC4126q) {
        C82588l.m260878a();
        return this.f44179a.get(abstractC4126q);
    }

    /* renamed from: b */
    public ComponentCallbacks2C8789j m35389b(Context context, ComponentCallbacks2C8780b componentCallbacks2C8780b, AbstractC4126q abstractC4126q, FragmentManager fragmentManager, boolean z14) {
        C82588l.m260878a();
        ComponentCallbacks2C8789j componentCallbacks2C8789jM35388a = m35388a(abstractC4126q);
        if (componentCallbacks2C8789jM35388a != null) {
            return componentCallbacks2C8789jM35388a;
        }
        C8831m c8831m = new C8831m(abstractC4126q);
        ComponentCallbacks2C8789j componentCallbacks2C8789jMo35425a = this.f44180b.mo35425a(componentCallbacks2C8780b, c8831m, new b(fragmentManager), context);
        this.f44179a.put(abstractC4126q, componentCallbacks2C8789jMo35425a);
        c8831m.mo35379b(new a(abstractC4126q));
        if (z14) {
            componentCallbacks2C8789jMo35425a.onStart();
        }
        return componentCallbacks2C8789jMo35425a;
    }

    /* compiled from: LifecycleRequestManagerRetriever.java */
    /* renamed from: com.bumptech.glide.manager.o$a */
    public class a implements InterfaceC8832n {

        /* renamed from: d */
        public final /* synthetic */ AbstractC4126q f44181d;

        public a(AbstractC4126q abstractC4126q) {
            this.f44181d = abstractC4126q;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8832n
        public void onDestroy() {
            C8833o.this.f44179a.remove(this.f44181d);
        }

        @Override // com.bumptech.glide.manager.InterfaceC8832n
        public void onStart() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8832n
        public void onStop() {
        }
    }
}
