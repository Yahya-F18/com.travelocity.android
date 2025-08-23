package bn3;

import android.content.Context;
import com.google.firebase.abt.AbtException;
import en3.InterfaceC25292a;
import go3.InterfaceC30523b;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: FirebaseABTesting.java */
/* renamed from: bn3.b */
/* loaded from: classes10.dex */
public class C6755b {

    /* renamed from: a */
    public final InterfaceC30523b<InterfaceC25292a> f35350a;

    /* renamed from: b */
    public final String f35351b;

    /* renamed from: c */
    public Integer f35352c = null;

    public C6755b(Context context, InterfaceC30523b<InterfaceC25292a> interfaceC30523b, String str) {
        this.f35350a = interfaceC30523b;
        this.f35351b = str;
    }

    /* renamed from: c */
    public static List<C6754a> m29161c(List<Map<String, String>> list) throws AbtException {
        ArrayList arrayList = new ArrayList();
        Iterator<Map<String, String>> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(C6754a.m29155b(it.next()));
        }
        return arrayList;
    }

    /* renamed from: a */
    public final void m29162a(InterfaceC25292a.c cVar) {
        this.f35350a.get().mo75063e(cVar);
    }

    /* renamed from: b */
    public final void m29163b(List<C6754a> list) {
        ArrayDeque arrayDeque = new ArrayDeque(m29166f());
        int iM29169i = m29169i();
        for (C6754a c6754a : list) {
            while (arrayDeque.size() >= iM29169i) {
                m29171k(((InterfaceC25292a.c) arrayDeque.pollFirst()).f91181b);
            }
            InterfaceC25292a.c cVarM29160f = c6754a.m29160f(this.f35351b);
            m29162a(cVarM29160f);
            arrayDeque.offer(cVarM29160f);
        }
    }

    /* renamed from: d */
    public final boolean m29164d(List<C6754a> list, C6754a c6754a) {
        String strM29157c = c6754a.m29157c();
        String strM29159e = c6754a.m29159e();
        for (C6754a c6754a2 : list) {
            if (c6754a2.m29157c().equals(strM29157c) && c6754a2.m29159e().equals(strM29159e)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public List<C6754a> m29165e() throws AbtException {
        m29175o();
        List<InterfaceC25292a.c> listM29166f = m29166f();
        ArrayList arrayList = new ArrayList();
        Iterator<InterfaceC25292a.c> it = listM29166f.iterator();
        while (it.hasNext()) {
            arrayList.add(C6754a.m29154a(it.next()));
        }
        return arrayList;
    }

    /* renamed from: f */
    public final List<InterfaceC25292a.c> m29166f() {
        return this.f35350a.get().mo75062d(this.f35351b, "");
    }

    /* renamed from: g */
    public final ArrayList<C6754a> m29167g(List<C6754a> list, List<C6754a> list2) {
        ArrayList<C6754a> arrayList = new ArrayList<>();
        for (C6754a c6754a : list) {
            if (!m29164d(list2, c6754a)) {
                arrayList.add(c6754a);
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final ArrayList<InterfaceC25292a.c> m29168h(List<C6754a> list, List<C6754a> list2) {
        ArrayList<InterfaceC25292a.c> arrayList = new ArrayList<>();
        for (C6754a c6754a : list) {
            if (!m29164d(list2, c6754a)) {
                arrayList.add(c6754a.m29160f(this.f35351b));
            }
        }
        return arrayList;
    }

    /* renamed from: i */
    public final int m29169i() {
        if (this.f35352c == null) {
            this.f35352c = Integer.valueOf(this.f35350a.get().mo75061c(this.f35351b));
        }
        return this.f35352c.intValue();
    }

    /* renamed from: j */
    public void m29170j() throws AbtException {
        m29175o();
        m29172l(m29166f());
    }

    /* renamed from: k */
    public final void m29171k(String str) {
        this.f35350a.get().clearConditionalUserProperty(str, null, null);
    }

    /* renamed from: l */
    public final void m29172l(Collection<InterfaceC25292a.c> collection) {
        Iterator<InterfaceC25292a.c> it = collection.iterator();
        while (it.hasNext()) {
            m29171k(it.next().f91181b);
        }
    }

    /* renamed from: m */
    public void m29173m(List<Map<String, String>> list) throws AbtException {
        m29175o();
        if (list == null) {
            throw new IllegalArgumentException("The replacementExperiments list is null.");
        }
        m29174n(m29161c(list));
    }

    /* renamed from: n */
    public final void m29174n(List<C6754a> list) throws AbtException {
        if (list.isEmpty()) {
            m29170j();
            return;
        }
        List<C6754a> listM29165e = m29165e();
        m29172l(m29168h(listM29165e, list));
        m29163b(m29167g(list, listM29165e));
    }

    /* renamed from: o */
    public final void m29175o() throws AbtException {
        if (this.f35350a.get() == null) {
            throw new AbtException("The Analytics SDK is not available. Please check that the Analytics SDK is included in your app dependencies.");
        }
    }
}
