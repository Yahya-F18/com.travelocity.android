package p423m3;

import android.annotation.SuppressLint;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: MenuHostHelper.java */
/* renamed from: m3.a0 */
/* loaded from: classes.dex */
public class C46014a0 {

    /* renamed from: a */
    public final Runnable f184934a;

    /* renamed from: b */
    public final CopyOnWriteArrayList<InterfaceC46022c0> f184935b = new CopyOnWriteArrayList<>();

    /* renamed from: c */
    public final Map<InterfaceC46022c0, a> f184936c = new HashMap();

    /* compiled from: MenuHostHelper.java */
    /* renamed from: m3.a0$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC4126q f184937a;

        /* renamed from: b */
        public InterfaceC4139u f184938b;

        public a(@NonNull AbstractC4126q abstractC4126q, @NonNull InterfaceC4139u interfaceC4139u) {
            this.f184937a = abstractC4126q;
            this.f184938b = interfaceC4139u;
            abstractC4126q.mo18743a(interfaceC4139u);
        }

        /* renamed from: a */
        public void m144923a() {
            this.f184937a.mo18746d(this.f184938b);
            this.f184938b = null;
        }
    }

    public C46014a0(@NonNull Runnable runnable) {
        this.f184934a = runnable;
    }

    /* renamed from: a */
    public static /* synthetic */ void m144913a(C46014a0 c46014a0, AbstractC4126q.b bVar, InterfaceC46022c0 interfaceC46022c0, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        c46014a0.getClass();
        if (aVar == AbstractC4126q.a.m18749l(bVar)) {
            c46014a0.m144915c(interfaceC46022c0);
            return;
        }
        if (aVar == AbstractC4126q.a.ON_DESTROY) {
            c46014a0.m144922j(interfaceC46022c0);
        } else if (aVar == AbstractC4126q.a.m18748b(bVar)) {
            c46014a0.f184935b.remove(interfaceC46022c0);
            c46014a0.f184934a.run();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ void m144914b(C46014a0 c46014a0, InterfaceC46022c0 interfaceC46022c0, InterfaceC4149x interfaceC4149x, AbstractC4126q.a aVar) {
        c46014a0.getClass();
        if (aVar == AbstractC4126q.a.ON_DESTROY) {
            c46014a0.m144922j(interfaceC46022c0);
        }
    }

    /* renamed from: c */
    public void m144915c(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.f184935b.add(interfaceC46022c0);
        this.f184934a.run();
    }

    /* renamed from: d */
    public void m144916d(@NonNull final InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x) {
        m144915c(interfaceC46022c0);
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        a aVarRemove = this.f184936c.remove(interfaceC46022c0);
        if (aVarRemove != null) {
            aVarRemove.m144923a();
        }
        this.f184936c.put(interfaceC46022c0, new a(lifecycle, new InterfaceC4139u() { // from class: m3.z
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C46014a0.m144914b(this.f185096d, interfaceC46022c0, interfaceC4149x2, aVar);
            }
        }));
    }

    @SuppressLint({"LambdaLast"})
    /* renamed from: e */
    public void m144917e(@NonNull final InterfaceC46022c0 interfaceC46022c0, @NonNull InterfaceC4149x interfaceC4149x, @NonNull final AbstractC4126q.b bVar) {
        AbstractC4126q lifecycle = interfaceC4149x.getLifecycle();
        a aVarRemove = this.f184936c.remove(interfaceC46022c0);
        if (aVarRemove != null) {
            aVarRemove.m144923a();
        }
        this.f184936c.put(interfaceC46022c0, new a(lifecycle, new InterfaceC4139u() { // from class: m3.y
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C46014a0.m144913a(this.f185090d, bVar, interfaceC46022c0, interfaceC4149x2, aVar);
            }
        }));
    }

    /* renamed from: f */
    public void m144918f(@NonNull Menu menu, @NonNull MenuInflater menuInflater) {
        Iterator<InterfaceC46022c0> it = this.f184935b.iterator();
        while (it.hasNext()) {
            it.next().mo18213a(menu, menuInflater);
        }
    }

    /* renamed from: g */
    public void m144919g(@NonNull Menu menu) {
        Iterator<InterfaceC46022c0> it = this.f184935b.iterator();
        while (it.hasNext()) {
            it.next().mo18214b(menu);
        }
    }

    /* renamed from: h */
    public boolean m144920h(@NonNull MenuItem menuItem) {
        Iterator<InterfaceC46022c0> it = this.f184935b.iterator();
        while (it.hasNext()) {
            if (it.next().mo18216d(menuItem)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: i */
    public void m144921i(@NonNull Menu menu) {
        Iterator<InterfaceC46022c0> it = this.f184935b.iterator();
        while (it.hasNext()) {
            it.next().mo18215c(menu);
        }
    }

    /* renamed from: j */
    public void m144922j(@NonNull InterfaceC46022c0 interfaceC46022c0) {
        this.f184935b.remove(interfaceC46022c0);
        a aVarRemove = this.f184936c.remove(interfaceC46022c0);
        if (aVarRemove != null) {
            aVarRemove.m144923a();
        }
        this.f184934a.run();
    }
}
