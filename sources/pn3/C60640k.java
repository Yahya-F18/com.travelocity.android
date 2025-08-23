package pn3;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import kn3.C40948g;
import qn3.AbstractC62696f0;

/* compiled from: RolloutAssignmentList.java */
/* renamed from: pn3.k */
/* loaded from: classes10.dex */
public class C60640k {

    /* renamed from: a */
    public final List<AbstractC60639j> f241076a = new ArrayList();

    /* renamed from: b */
    public final int f241077b;

    public C60640k(int i14) {
        this.f241077b = i14;
    }

    /* renamed from: a */
    public List<AbstractC62696f0.e.d.AbstractC90083e> m189396a() {
        List<AbstractC60639j> listM189397b = m189397b();
        ArrayList arrayList = new ArrayList();
        for (int i14 = 0; i14 < listM189397b.size(); i14++) {
            arrayList.add(listM189397b.get(i14).m189395h());
        }
        return arrayList;
    }

    /* renamed from: b */
    public synchronized List<AbstractC60639j> m189397b() {
        return Collections.unmodifiableList(new ArrayList(this.f241076a));
    }

    /* renamed from: c */
    public synchronized boolean m189398c(List<AbstractC60639j> list) {
        this.f241076a.clear();
        if (list.size() <= this.f241077b) {
            return this.f241076a.addAll(list);
        }
        C40948g.m122788f().m122798k("Ignored 0 entries when adding rollout assignments. Maximum allowable: " + this.f241077b);
        return this.f241076a.addAll(list.subList(0, this.f241077b));
    }
}
