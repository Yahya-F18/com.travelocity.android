package p224f;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.core.app.C3733c;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import androidx.view.result.ActivityResult;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.random.Random;
import p255g.AbstractC28646a;

/* compiled from: ActivityResultRegistry.java */
/* renamed from: f.c */
/* loaded from: classes.dex */
public abstract class AbstractC26145c {

    /* renamed from: a */
    public final Map<Integer, String> f94743a = new HashMap();

    /* renamed from: b */
    public final Map<String, Integer> f94744b = new HashMap();

    /* renamed from: c */
    public final Map<String, e> f94745c = new HashMap();

    /* renamed from: d */
    public ArrayList<String> f94746d = new ArrayList<>();

    /* renamed from: e */
    public final transient Map<String, d<?>> f94747e = new HashMap();

    /* renamed from: f */
    public final Map<String, Object> f94748f = new HashMap();

    /* renamed from: g */
    public final Bundle f94749g = new Bundle();

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: f.c$a */
    public class a implements InterfaceC4139u {

        /* renamed from: d */
        public final /* synthetic */ String f94750d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC26143a f94751e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC28646a f94752f;

        public a(String str, InterfaceC26143a interfaceC26143a, AbstractC28646a abstractC28646a) {
            this.f94750d = str;
            this.f94751e = interfaceC26143a;
            this.f94752f = abstractC28646a;
        }

        @Override // androidx.view.InterfaceC4139u
        public void onStateChanged(@NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC4126q.a aVar) {
            if (!AbstractC4126q.a.ON_START.equals(aVar)) {
                if (AbstractC4126q.a.ON_STOP.equals(aVar)) {
                    AbstractC26145c.this.f94747e.remove(this.f94750d);
                    return;
                } else {
                    if (AbstractC4126q.a.ON_DESTROY.equals(aVar)) {
                        AbstractC26145c.this.m77494l(this.f94750d);
                        return;
                    }
                    return;
                }
            }
            AbstractC26145c.this.f94747e.put(this.f94750d, new d<>(this.f94751e, this.f94752f));
            if (AbstractC26145c.this.f94748f.containsKey(this.f94750d)) {
                Object obj = AbstractC26145c.this.f94748f.get(this.f94750d);
                AbstractC26145c.this.f94748f.remove(this.f94750d);
                this.f94751e.mo18211a(obj);
            }
            ActivityResult activityResult = (ActivityResult) AbstractC26145c.this.f94749g.getParcelable(this.f94750d);
            if (activityResult != null) {
                AbstractC26145c.this.f94749g.remove(this.f94750d);
                this.f94751e.mo18211a(this.f94752f.mo18221c(activityResult.m4785b(), activityResult.m4784a()));
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: f.c$b */
    public class b<I> extends AbstractC26144b<I> {

        /* renamed from: a */
        public final /* synthetic */ String f94754a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC28646a f94755b;

        public b(String str, AbstractC28646a abstractC28646a) {
            this.f94754a = str;
            this.f94755b = abstractC28646a;
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: b */
        public void mo18042b(I i14, C3733c c3733c) throws Exception {
            Integer num = AbstractC26145c.this.f94744b.get(this.f94754a);
            if (num != null) {
                AbstractC26145c.this.f94746d.add(this.f94754a);
                try {
                    AbstractC26145c.this.mo4760f(num.intValue(), this.f94755b, i14, c3733c);
                    return;
                } catch (Exception e14) {
                    AbstractC26145c.this.f94746d.remove(this.f94754a);
                    throw e14;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f94755b + " and input " + i14 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: c */
        public void mo18043c() {
            AbstractC26145c.this.m77494l(this.f94754a);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [I] */
    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: f.c$c */
    public class c<I> extends AbstractC26144b<I> {

        /* renamed from: a */
        public final /* synthetic */ String f94757a;

        /* renamed from: b */
        public final /* synthetic */ AbstractC28646a f94758b;

        public c(String str, AbstractC28646a abstractC28646a) {
            this.f94757a = str;
            this.f94758b = abstractC28646a;
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: b */
        public void mo18042b(I i14, C3733c c3733c) throws Exception {
            Integer num = AbstractC26145c.this.f94744b.get(this.f94757a);
            if (num != null) {
                AbstractC26145c.this.f94746d.add(this.f94757a);
                try {
                    AbstractC26145c.this.mo4760f(num.intValue(), this.f94758b, i14, c3733c);
                    return;
                } catch (Exception e14) {
                    AbstractC26145c.this.f94746d.remove(this.f94757a);
                    throw e14;
                }
            }
            throw new IllegalStateException("Attempting to launch an unregistered ActivityResultLauncher with contract " + this.f94758b + " and input " + i14 + ". You must ensure the ActivityResultLauncher is registered before calling launch().");
        }

        @Override // p224f.AbstractC26144b
        /* renamed from: c */
        public void mo18043c() {
            AbstractC26145c.this.m77494l(this.f94757a);
        }
    }

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: f.c$d */
    public static class d<O> {

        /* renamed from: a */
        public final InterfaceC26143a<O> f94760a;

        /* renamed from: b */
        public final AbstractC28646a<?, O> f94761b;

        public d(InterfaceC26143a<O> interfaceC26143a, AbstractC28646a<?, O> abstractC28646a) {
            this.f94760a = interfaceC26143a;
            this.f94761b = abstractC28646a;
        }
    }

    /* compiled from: ActivityResultRegistry.java */
    /* renamed from: f.c$e */
    public static class e {

        /* renamed from: a */
        public final AbstractC4126q f94762a;

        /* renamed from: b */
        public final ArrayList<InterfaceC4139u> f94763b = new ArrayList<>();

        public e(@NonNull AbstractC4126q abstractC4126q) {
            this.f94762a = abstractC4126q;
        }

        /* renamed from: a */
        public void m77495a(@NonNull InterfaceC4139u interfaceC4139u) {
            this.f94762a.mo18743a(interfaceC4139u);
            this.f94763b.add(interfaceC4139u);
        }

        /* renamed from: b */
        public void m77496b() {
            Iterator<InterfaceC4139u> it = this.f94763b.iterator();
            while (it.hasNext()) {
                this.f94762a.mo18746d(it.next());
            }
            this.f94763b.clear();
        }
    }

    /* renamed from: a */
    public final void m77484a(int i14, String str) {
        this.f94743a.put(Integer.valueOf(i14), str);
        this.f94744b.put(str, Integer.valueOf(i14));
    }

    /* renamed from: b */
    public final boolean m77485b(int i14, int i15, Intent intent) {
        String str = this.f94743a.get(Integer.valueOf(i14));
        if (str == null) {
            return false;
        }
        m77487d(str, i15, intent, this.f94747e.get(str));
        return true;
    }

    /* renamed from: c */
    public final <O> boolean m77486c(int i14, @SuppressLint({"UnknownNullness"}) O o14) {
        InterfaceC26143a<?> interfaceC26143a;
        String str = this.f94743a.get(Integer.valueOf(i14));
        if (str == null) {
            return false;
        }
        d<?> dVar = this.f94747e.get(str);
        if (dVar == null || (interfaceC26143a = dVar.f94760a) == null) {
            this.f94749g.remove(str);
            this.f94748f.put(str, o14);
            return true;
        }
        if (!this.f94746d.remove(str)) {
            return true;
        }
        interfaceC26143a.mo18211a(o14);
        return true;
    }

    /* renamed from: d */
    public final <O> void m77487d(String str, int i14, Intent intent, d<O> dVar) {
        if (dVar == null || dVar.f94760a == null || !this.f94746d.contains(str)) {
            this.f94748f.remove(str);
            this.f94749g.putParcelable(str, new ActivityResult(i14, intent));
        } else {
            dVar.f94760a.mo18211a(dVar.f94761b.mo18221c(i14, intent));
            this.f94746d.remove(str);
        }
    }

    /* renamed from: e */
    public final int m77488e() {
        int iMo123908e = Random.INSTANCE.mo123908e(2147418112);
        while (true) {
            int i14 = iMo123908e + 65536;
            if (!this.f94743a.containsKey(Integer.valueOf(i14))) {
                return i14;
            }
            iMo123908e = Random.INSTANCE.mo123908e(2147418112);
        }
    }

    /* renamed from: f */
    public abstract <I, O> void mo4760f(int i14, @NonNull AbstractC28646a<I, O> abstractC28646a, @SuppressLint({"UnknownNullness"}) I i15, C3733c c3733c);

    /* renamed from: g */
    public final void m77489g(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        ArrayList<Integer> integerArrayList = bundle.getIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS");
        ArrayList<String> stringArrayList = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS");
        if (stringArrayList == null || integerArrayList == null) {
            return;
        }
        this.f94746d = bundle.getStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS");
        this.f94749g.putAll(bundle.getBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT"));
        for (int i14 = 0; i14 < stringArrayList.size(); i14++) {
            String str = stringArrayList.get(i14);
            if (this.f94744b.containsKey(str)) {
                Integer numRemove = this.f94744b.remove(str);
                if (!this.f94749g.containsKey(str)) {
                    this.f94743a.remove(numRemove);
                }
            }
            m77484a(integerArrayList.get(i14).intValue(), stringArrayList.get(i14));
        }
    }

    /* renamed from: h */
    public final void m77490h(@NonNull Bundle bundle) {
        bundle.putIntegerArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_RCS", new ArrayList<>(this.f94744b.values()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_REGISTERED_KEYS", new ArrayList<>(this.f94744b.keySet()));
        bundle.putStringArrayList("KEY_COMPONENT_ACTIVITY_LAUNCHED_KEYS", new ArrayList<>(this.f94746d));
        bundle.putBundle("KEY_COMPONENT_ACTIVITY_PENDING_RESULT", (Bundle) this.f94749g.clone());
    }

    @NonNull
    /* renamed from: i */
    public final <I, O> AbstractC26144b<I> m77491i(@NonNull String str, @NonNull InterfaceC4149x interfaceC4149x, @NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        if (lifecycle.mo18744b().m18755b(AbstractC4126q.b.STARTED)) {
            throw new IllegalStateException("LifecycleOwner " + interfaceC4149x + " is attempting to register while current state is " + lifecycle.mo18744b() + ". LifecycleOwners must call register before they are STARTED.");
        }
        m77493k(str);
        e eVar = this.f94745c.get(str);
        if (eVar == null) {
            eVar = new e(lifecycle);
        }
        eVar.m77495a(new a(str, interfaceC26143a, abstractC28646a));
        this.f94745c.put(str, eVar);
        return new b(str, abstractC28646a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: j */
    public final <I, O> AbstractC26144b<I> m77492j(@NonNull String str, @NonNull AbstractC28646a<I, O> abstractC28646a, @NonNull InterfaceC26143a<O> interfaceC26143a) {
        m77493k(str);
        this.f94747e.put(str, new d<>(interfaceC26143a, abstractC28646a));
        if (this.f94748f.containsKey(str)) {
            Object obj = this.f94748f.get(str);
            this.f94748f.remove(str);
            interfaceC26143a.mo18211a(obj);
        }
        ActivityResult activityResult = (ActivityResult) this.f94749g.getParcelable(str);
        if (activityResult != null) {
            this.f94749g.remove(str);
            interfaceC26143a.mo18211a(abstractC28646a.mo18221c(activityResult.m4785b(), activityResult.m4784a()));
        }
        return new c(str, abstractC28646a);
    }

    /* renamed from: k */
    public final void m77493k(String str) {
        if (this.f94744b.get(str) != null) {
            return;
        }
        m77484a(m77488e(), str);
    }

    /* renamed from: l */
    public final void m77494l(@NonNull String str) {
        Integer numRemove;
        if (!this.f94746d.contains(str) && (numRemove = this.f94744b.remove(str)) != null) {
            this.f94743a.remove(numRemove);
        }
        this.f94747e.remove(str);
        if (this.f94748f.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f94748f.get(str));
            this.f94748f.remove(str);
        }
        if (this.f94749g.containsKey(str)) {
            Log.w("ActivityResultRegistry", "Dropping pending result for request " + str + ": " + this.f94749g.getParcelable(str));
            this.f94749g.remove(str);
        }
        e eVar = this.f94745c.get(str);
        if (eVar != null) {
            eVar.m77496b();
            this.f94745c.remove(str);
        }
    }
}
