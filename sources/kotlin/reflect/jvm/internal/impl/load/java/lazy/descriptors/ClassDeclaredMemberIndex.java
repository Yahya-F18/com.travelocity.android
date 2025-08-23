package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaField;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaLoadingKt;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMethod;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import zu3.C88587a;

/* compiled from: DeclaredMemberIndex.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class ClassDeclaredMemberIndex implements DeclaredMemberIndex {

    /* renamed from: a */
    @NotNull
    public final JavaClass f161760a;

    /* renamed from: b */
    @NotNull
    public final Function1<JavaMember, Boolean> f161761b;

    /* renamed from: c */
    @NotNull
    public final Function1<JavaMethod, Boolean> f161762c;

    /* renamed from: d */
    @NotNull
    public final Map<Name, List<JavaMethod>> f161763d;

    /* renamed from: e */
    @NotNull
    public final Map<Name, JavaField> f161764e;

    /* renamed from: f */
    @NotNull
    public final Map<Name, JavaRecordComponent> f161765f;

    /* JADX WARN: Multi-variable type inference failed */
    public ClassDeclaredMemberIndex(@NotNull JavaClass jClass, @NotNull Function1<? super JavaMember, Boolean> memberFilter) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(memberFilter, "memberFilter");
        this.f161760a = jClass;
        this.f161761b = memberFilter;
        C88587a c88587a = new C88587a(this);
        this.f161762c = c88587a;
        Sequence sequenceM130138r = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(jClass.mo125417t()), c88587a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequenceM130138r) {
            Name name = ((JavaMethod) obj).getName();
            Object arrayList = linkedHashMap.get(name);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(name, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        this.f161763d = linkedHashMap;
        Sequence sequenceM130138r2 = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(this.f161760a.mo125409d()), this.f161761b);
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : sequenceM130138r2) {
            linkedHashMap2.put(((JavaField) obj2).getName(), obj2);
        }
        this.f161764e = linkedHashMap2;
        Collection<JavaRecordComponent> collectionMo125396C = this.f161760a.mo125396C();
        Function1<JavaMember, Boolean> function1 = this.f161761b;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj3 : collectionMo125396C) {
            if (((Boolean) function1.invoke(obj3)).booleanValue()) {
                arrayList2.add(obj3);
            }
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(arrayList2, 10)), 16));
        for (Object obj4 : arrayList2) {
            linkedHashMap3.put(((JavaRecordComponent) obj4).getName(), obj4);
        }
        this.f161765f = linkedHashMap3;
    }

    /* renamed from: h */
    public static final boolean m125801h(ClassDeclaredMemberIndex classDeclaredMemberIndex, JavaMethod m14) {
        Intrinsics.checkNotNullParameter(m14, "m");
        return classDeclaredMemberIndex.f161761b.invoke(m14).booleanValue() && !JavaLoadingKt.m126076c(m14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125802a() {
        Sequence sequenceM130138r = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(this.f161760a.mo125417t()), this.f161762c);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequenceM130138r.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((JavaMethod) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    @NotNull
    /* renamed from: b */
    public Set<Name> mo125803b() {
        return this.f161765f.keySet();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* renamed from: c */
    public JavaField mo125804c(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f161764e.get(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125805d() {
        Sequence sequenceM130138r = SequencesKt___SequencesKt.m130138r(CollectionsKt.m123333h0(this.f161760a.mo125409d()), this.f161761b);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = sequenceM130138r.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(((JavaField) it.next()).getName());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    @NotNull
    /* renamed from: e */
    public Collection<JavaMethod> mo125806e(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        List<JavaMethod> list = this.f161763d.get(name);
        return list != null ? list : C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.DeclaredMemberIndex
    /* renamed from: f */
    public JavaRecordComponent mo125807f(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return this.f161765f.get(name);
    }
}
