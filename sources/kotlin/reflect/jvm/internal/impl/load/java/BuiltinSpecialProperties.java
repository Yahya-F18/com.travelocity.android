package kotlin.reflect.jvm.internal.impl.load.java;

import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.FqNameUnsafe;
import kotlin.reflect.jvm.internal.impl.name.Name;
import org.jetbrains.annotations.NotNull;

/* compiled from: BuiltinSpecialProperties.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class BuiltinSpecialProperties {

    /* renamed from: a */
    @NotNull
    public static final BuiltinSpecialProperties f161511a = new BuiltinSpecialProperties();

    /* renamed from: b */
    @NotNull
    public static final Map<FqName, Name> f161512b;

    /* renamed from: c */
    @NotNull
    public static final Map<Name, List<Name>> f161513c;

    /* renamed from: d */
    @NotNull
    public static final Set<FqName> f161514d;

    /* renamed from: e */
    @NotNull
    public static final Set<FqName> f161515e;

    /* renamed from: f */
    @NotNull
    public static final Set<Name> f161516f;

    static {
        FqNameUnsafe fqNameUnsafe = StandardNames.FqNames.f160812s;
        Pair pairM122991a = TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125522d(fqNameUnsafe, "name"), StandardNames.f160721m);
        Pair pairM122991a2 = TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125522d(fqNameUnsafe, "ordinal"), Name.m127885m("ordinal"));
        Pair pairM122991a3 = TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125521c(StandardNames.FqNames.f160773X, "size"), Name.m127885m("size"));
        FqName fqName = StandardNames.FqNames.f160779b0;
        Map<FqName, Name> mapM123594n = C41077t.m123594n(pairM122991a, pairM122991a2, pairM122991a3, TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125521c(fqName, "size"), Name.m127885m("size")), TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125522d(StandardNames.FqNames.f160788g, "length"), Name.m127885m("length")), TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125521c(fqName, C20312i.a.f69511n), Name.m127885m("keySet")), TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125521c(fqName, "values"), Name.m127885m("values")), TuplesKt.m122991a(BuiltinSpecialPropertiesKt.m125521c(fqName, "entries"), Name.m127885m("entrySet")));
        f161512b = mapM123594n;
        Set<Map.Entry<FqName, Name>> setEntrySet = mapM123594n.entrySet();
        ArrayList<Pair> arrayList = new ArrayList(C41064g.m123540y(setEntrySet, 10));
        Iterator<T> it = setEntrySet.iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            arrayList.add(new Pair(((FqName) entry.getKey()).m127858g(), entry.getValue()));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Pair pair : arrayList) {
            Name name = (Name) pair.m122971f();
            Object arrayList2 = linkedHashMap.get(name);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(name, arrayList2);
            }
            ((List) arrayList2).add((Name) pair.m122970e());
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap(C41076s.m123583e(linkedHashMap.size()));
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            linkedHashMap2.put(entry2.getKey(), CollectionsKt.m123341l0((Iterable) entry2.getValue()));
        }
        f161513c = linkedHashMap2;
        Map<FqName, Name> map = f161512b;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (Map.Entry<FqName, Name> entry3 : map.entrySet()) {
            JavaToKotlinClassMap javaToKotlinClassMap = JavaToKotlinClassMap.f160894a;
            FqNameUnsafe fqNameUnsafeM127861j = entry3.getKey().m127856e().m127861j();
            Intrinsics.checkNotNullExpressionValue(fqNameUnsafeM127861j, "toUnsafe(...)");
            ClassId classIdM124718n = javaToKotlinClassMap.m124718n(fqNameUnsafeM127861j);
            Intrinsics.m123812g(classIdM124718n);
            linkedHashSet.add(classIdM124718n.m127839a().m127854c(entry3.getValue()));
        }
        f161514d = linkedHashSet;
        Set<FqName> setKeySet = f161512b.keySet();
        f161515e = setKeySet;
        Set<FqName> set = setKeySet;
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(set, 10));
        Iterator<T> it4 = set.iterator();
        while (it4.hasNext()) {
            arrayList3.add(((FqName) it4.next()).m127858g());
        }
        f161516f = CollectionsKt.m123362v1(arrayList3);
    }

    private BuiltinSpecialProperties() {
    }

    @NotNull
    /* renamed from: a */
    public final Map<FqName, Name> m125515a() {
        return f161512b;
    }

    @NotNull
    /* renamed from: b */
    public final List<Name> m125516b(@NotNull Name name1) {
        Intrinsics.checkNotNullParameter(name1, "name1");
        List<Name> list = f161513c.get(name1);
        return list == null ? C41063f.m123527n() : list;
    }

    @NotNull
    /* renamed from: c */
    public final Set<FqName> m125517c() {
        return f161515e;
    }

    @NotNull
    /* renamed from: d */
    public final Set<Name> m125518d() {
        return f161516f;
    }
}
