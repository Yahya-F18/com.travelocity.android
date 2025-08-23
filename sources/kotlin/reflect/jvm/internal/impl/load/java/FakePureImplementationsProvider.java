package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import org.jetbrains.annotations.NotNull;

/* compiled from: FakePureImplementationsProvider.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class FakePureImplementationsProvider {

    /* renamed from: a */
    @NotNull
    public static final FakePureImplementationsProvider f161520a;

    /* renamed from: b */
    @NotNull
    public static final Map<ClassId, ClassId> f161521b;

    /* renamed from: c */
    @NotNull
    public static final Map<FqName, FqName> f161522c;

    static {
        FakePureImplementationsProvider fakePureImplementationsProvider = new FakePureImplementationsProvider();
        f161520a = fakePureImplementationsProvider;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        f161521b = linkedHashMap;
        StandardClassIds standardClassIds = StandardClassIds.f162928a;
        fakePureImplementationsProvider.m125540c(standardClassIds.m127907l(), fakePureImplementationsProvider.m125538a("java.util.ArrayList", "java.util.LinkedList"));
        fakePureImplementationsProvider.m125540c(standardClassIds.m127909n(), fakePureImplementationsProvider.m125538a("java.util.HashSet", "java.util.TreeSet", "java.util.LinkedHashSet"));
        fakePureImplementationsProvider.m125540c(standardClassIds.m127908m(), fakePureImplementationsProvider.m125538a("java.util.HashMap", "java.util.TreeMap", "java.util.LinkedHashMap", "java.util.concurrent.ConcurrentHashMap", "java.util.concurrent.ConcurrentSkipListMap"));
        ClassId.Companion companion = ClassId.f162852d;
        fakePureImplementationsProvider.m125540c(companion.m127850c(new FqName("java.util.function.Function")), fakePureImplementationsProvider.m125538a("java.util.function.UnaryOperator"));
        fakePureImplementationsProvider.m125540c(companion.m127850c(new FqName("java.util.function.BiFunction")), fakePureImplementationsProvider.m125538a("java.util.function.BinaryOperator"));
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(TuplesKt.m122991a(((ClassId) entry.getKey()).m127839a(), ((ClassId) entry.getValue()).m127839a()));
        }
        f161522c = C41077t.m123602v(arrayList);
    }

    private FakePureImplementationsProvider() {
    }

    /* renamed from: a */
    public final List<ClassId> m125538a(String... strArr) {
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(ClassId.f162852d.m127850c(new FqName(str)));
        }
        return arrayList;
    }

    /* renamed from: b */
    public final FqName m125539b(@NotNull FqName classFqName) {
        Intrinsics.checkNotNullParameter(classFqName, "classFqName");
        return f161522c.get(classFqName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: c */
    public final void m125540c(ClassId classId, List<ClassId> list) {
        Map<ClassId, ClassId> map = f161521b;
        for (Object obj : list) {
            map.put(obj, classId);
        }
    }
}
