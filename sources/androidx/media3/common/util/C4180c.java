package androidx.media3.common.util;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import mm3.InterfaceC52600h;
import nm3.AbstractC55507l0;

/* compiled from: BundleCollectionUtil.java */
/* renamed from: androidx.media3.common.util.c */
/* loaded from: classes.dex */
public final class C4180c {
    /* renamed from: a */
    public static <T> AbstractC55507l0<T> m19090a(InterfaceC52600h<Bundle, T> interfaceC52600h, List<Bundle> list) {
        AbstractC55507l0.a aVarM172898s = AbstractC55507l0.m172898s();
        for (int i14 = 0; i14 < list.size(); i14++) {
            aVarM172898s.mo172869a(interfaceC52600h.apply((Bundle) C4176a.m19074e(list.get(i14))));
        }
        return aVarM172898s.m172910k();
    }

    /* renamed from: b */
    public static <T> ArrayList<Bundle> m19091b(Collection<T> collection, InterfaceC52600h<T, Bundle> interfaceC52600h) {
        ArrayList<Bundle> arrayList = new ArrayList<>(collection.size());
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            arrayList.add(interfaceC52600h.apply(it.next()));
        }
        return arrayList;
    }
}
