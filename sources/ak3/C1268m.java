package ak3;

import java.io.Serializable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* compiled from: IgnorePropertiesUtil.java */
/* renamed from: ak3.m */
/* loaded from: classes10.dex */
public class C1268m {

    /* compiled from: IgnorePropertiesUtil.java */
    /* renamed from: ak3.m$a */
    public static final class a implements Serializable {
        private static final long serialVersionUID = 1;

        /* renamed from: d */
        public final Set<String> f6436d;

        /* renamed from: e */
        public final Set<String> f6437e;

        public a(Set<String> set, Set<String> set2) {
            this.f6436d = set == null ? Collections.EMPTY_SET : set;
            this.f6437e = set2;
        }

        /* renamed from: a */
        public static a m3963a(Set<String> set, Set<String> set2) {
            return new a(set, set2);
        }

        /* renamed from: b */
        public boolean m3964b(Object obj) {
            Set<String> set = this.f6437e;
            return !(set == null || set.contains(obj)) || this.f6436d.contains(obj);
        }
    }

    /* renamed from: a */
    public static a m3960a(Set<String> set, Set<String> set2) {
        if (set2 == null && (set == null || set.isEmpty())) {
            return null;
        }
        return a.m3963a(set, set2);
    }

    /* renamed from: b */
    public static Set<String> m3961b(Set<String> set, Set<String> set2) {
        if (set == null) {
            return set2;
        }
        if (set2 == null) {
            return set;
        }
        HashSet hashSet = new HashSet();
        for (String str : set2) {
            if (set.contains(str)) {
                hashSet.add(str);
            }
        }
        return hashSet;
    }

    /* renamed from: c */
    public static boolean m3962c(Object obj, Collection<String> collection, Collection<String> collection2) {
        if (collection == null && collection2 == null) {
            return false;
        }
        return collection2 == null ? collection.contains(obj) : collection == null ? !collection2.contains(obj) : !collection2.contains(obj) || collection.contains(obj);
    }
}
