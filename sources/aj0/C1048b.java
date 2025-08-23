package aj0;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import ti0.C72590a;

/* compiled from: DDDecoratorsFactory.java */
/* renamed from: aj0.b */
/* loaded from: classes17.dex */
public class C1048b {
    /* renamed from: a */
    public static List<AbstractC1047a> m3415a() {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1047a abstractC1047a : Arrays.asList(new C1049c(), new C1050d(), new C1051e(), new C1052f(), new C1052f("service", false))) {
            if (C72590a.m228719b().m228744J(abstractC1047a.getClass().getSimpleName())) {
                arrayList.add(abstractC1047a);
            }
        }
        Iterator<String> it = C72590a.m228719b().m228741G().iterator();
        while (it.hasNext()) {
            arrayList.add(new C1052f(it.next(), true));
        }
        return arrayList;
    }
}
