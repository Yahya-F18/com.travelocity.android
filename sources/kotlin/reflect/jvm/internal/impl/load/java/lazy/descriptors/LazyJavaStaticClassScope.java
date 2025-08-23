package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.DescriptorResolverUtils;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.UtilKt;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.LazyJavaResolverContext;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaMember;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.DFS;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.jetbrains.annotations.NotNull;
import zu3.C88608k0;
import zu3.C88610l0;
import zu3.C88612m0;
import zu3.C88614n0;
import zu3.C88616o0;

/* compiled from: LazyJavaStaticClassScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class LazyJavaStaticClassScope extends LazyJavaStaticScope {

    /* renamed from: n */
    @NotNull
    public final JavaClass f161848n;

    /* renamed from: o */
    @NotNull
    public final JavaClassDescriptor f161849o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyJavaStaticClassScope(@NotNull LazyJavaResolverContext c14, @NotNull JavaClass jClass, @NotNull JavaClassDescriptor ownerDescriptor) {
        super(c14);
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f161848n = jClass;
        this.f161849o = ownerDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: m0 */
    public static final boolean m126003m0(JavaMember it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo125412h();
    }

    /* renamed from: n0 */
    public static final Collection m126004n0(Name name, MemberScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo125095c(name, NoLookupLocation.f161479r);
    }

    /* renamed from: o0 */
    public static final Collection m126005o0(MemberScope it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo125096d();
    }

    /* renamed from: q0 */
    public static final Iterable m126006q0(ClassDescriptor classDescriptor) {
        Collection<KotlinType> collectionMo125053f = classDescriptor.mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        return SequencesKt___SequencesKt.m130133m(SequencesKt___SequencesKt.m130122B(CollectionsKt.m123333h0(collectionMo125053f), C88616o0.f366625d));
    }

    /* renamed from: r0 */
    public static final ClassDescriptor m126007r0(KotlinType kotlinType) {
        ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo124677c;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: B */
    public void mo125872B(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        Collection<? extends SimpleFunctionDescriptor> collectionM125678e = DescriptorResolverUtils.m125678e(name, m126012u0(name, mo125889R()), result, mo125889R(), m125977L().m125787a().m125754c(), m125977L().m125787a().m125762k().mo129843b());
        Intrinsics.checkNotNullExpressionValue(collectionM125678e, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionM125678e);
        if (this.f161848n.mo125399H()) {
            if (Intrinsics.m123810e(name, StandardNames.f160714f)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM128572g = DescriptorFactory.m128572g(mo125889R());
                Intrinsics.checkNotNullExpressionValue(simpleFunctionDescriptorM128572g, "createEnumValueOfMethod(...)");
                result.add(simpleFunctionDescriptorM128572g);
            } else if (Intrinsics.m123810e(name, StandardNames.f160712d)) {
                SimpleFunctionDescriptor simpleFunctionDescriptorM128573h = DescriptorFactory.m128573h(mo125889R());
                Intrinsics.checkNotNullExpressionValue(simpleFunctionDescriptorM128573h, "createEnumValuesMethod(...)");
                result.add(simpleFunctionDescriptorM128573h);
            }
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticScope, kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: C */
    public void mo125873C(@NotNull Name name, @NotNull Collection<PropertyDescriptor> result) {
        Name name2;
        Collection<PropertyDescriptor> collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Set setM126009p0 = m126009p0(mo125889R(), new LinkedHashSet(), new C88612m0(name));
        if (result.isEmpty()) {
            name2 = name;
            collection = result;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM126009p0) {
                PropertyDescriptor propertyDescriptorM126011t0 = m126011t0((PropertyDescriptor) obj);
                Object arrayList = linkedHashMap.get(propertyDescriptorM126011t0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(propertyDescriptorM126011t0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM125678e = DescriptorResolverUtils.m125678e(name2, (Collection) ((Map.Entry) it.next()).getValue(), collection, mo125889R(), m125977L().m125787a().m125754c(), m125977L().m125787a().m125762k().mo129843b());
                Intrinsics.checkNotNullExpressionValue(collectionM125678e, "resolveOverridesForStaticMembers(...)");
                C41068k.m123544E(arrayList2, collectionM125678e);
            }
            collection.addAll(arrayList2);
        } else {
            name2 = name;
            collection = result;
            Collection<? extends PropertyDescriptor> collectionM125678e2 = DescriptorResolverUtils.m125678e(name2, setM126009p0, collection, mo125889R(), m125977L().m125787a().m125754c(), m125977L().m125787a().m125762k().mo129843b());
            Intrinsics.checkNotNullExpressionValue(collectionM125678e2, "resolveOverridesForStaticMembers(...)");
            collection.addAll(collectionM125678e2);
        }
        if (this.f161848n.mo125399H() && Intrinsics.m123810e(name2, StandardNames.f160713e)) {
            kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130023a(collection, DescriptorFactory.m128571f(mo125889R()));
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: D */
    public Set<Name> mo125875D(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set<Name> setU1 = CollectionsKt.m123360u1(m125979N().invoke().mo125805d());
        m126009p0(mo125889R(), setU1, C88610l0.f366618d);
        if (this.f161848n.mo125399H()) {
            setU1.add(StandardNames.f160713e);
        }
        return setU1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: l0, reason: merged with bridge method [inline-methods] */
    public ClassDeclaredMemberIndex mo125924z() {
        return new ClassDeclaredMemberIndex(this.f161848n, C88608k0.f366615d);
    }

    /* renamed from: p0 */
    public final <R> Set<R> m126009p0(final ClassDescriptor classDescriptor, final Set<R> set, final Function1<? super MemberScope, ? extends Collection<? extends R>> function1) {
        DFS.m130031b(C41062e.m123518e(classDescriptor), C88614n0.f366623a, new DFS.AbstractNodeHandler<ClassDescriptor, Unit>() { // from class: kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope$flatMapJavaStaticSupertypesScopes$2
            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: a */
            public /* bridge */ /* synthetic */ Object mo124790a() {
                m126014e();
                return Unit.f159932a;
            }

            @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.AbstractNodeHandler, kotlin.reflect.jvm.internal.impl.utils.DFS.NodeHandler
            /* renamed from: d, reason: merged with bridge method [inline-methods] */
            public boolean mo124019b(ClassDescriptor current) {
                Intrinsics.checkNotNullParameter(current, "current");
                if (current == classDescriptor) {
                    return true;
                }
                MemberScope memberScopeMo124671u0 = current.mo124671u0();
                Intrinsics.checkNotNullExpressionValue(memberScopeMo124671u0, "getStaticScope(...)");
                if (!(memberScopeMo124671u0 instanceof LazyJavaStaticScope)) {
                    return true;
                }
                set.addAll((Collection) function1.invoke(memberScopeMo124671u0));
                return false;
            }

            /* renamed from: e */
            public void m126014e() {
            }
        });
        return set;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public JavaClassDescriptor mo125889R() {
        return this.f161849o;
    }

    /* renamed from: t0 */
    public final PropertyDescriptor m126011t0(PropertyDescriptor propertyDescriptor) {
        if (propertyDescriptor.mo124818h().m124819a()) {
            return propertyDescriptor;
        }
        Collection<? extends PropertyDescriptor> collectionMo124812g = propertyDescriptor.mo124812g();
        Intrinsics.checkNotNullExpressionValue(collectionMo124812g, "getOverriddenDescriptors(...)");
        Collection<? extends PropertyDescriptor> collection = collectionMo124812g;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collection, 10));
        for (PropertyDescriptor propertyDescriptor2 : collection) {
            Intrinsics.m123812g(propertyDescriptor2);
            arrayList.add(m126011t0(propertyDescriptor2));
        }
        return (PropertyDescriptor) CollectionsKt.m123324a1(CollectionsKt.m123341l0(arrayList));
    }

    /* renamed from: u0 */
    public final Set<SimpleFunctionDescriptor> m126012u0(Name name, ClassDescriptor classDescriptor) {
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM125738b = UtilKt.m125738b(classDescriptor);
        return lazyJavaStaticClassScopeM125738b == null ? C41081x.m123629e() : CollectionsKt.m123362v1(lazyJavaStaticClassScopeM125738b.mo125094b(name, NoLookupLocation.f161479r));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: v */
    public Set<Name> mo125917v(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    @NotNull
    /* renamed from: x */
    public Set<Name> mo125920x(@NotNull DescriptorKindFilter kindFilter, Function1<? super Name, Boolean> function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set<Name> setU1 = CollectionsKt.m123360u1(m125979N().invoke().mo125802a());
        LazyJavaStaticClassScope lazyJavaStaticClassScopeM125738b = UtilKt.m125738b(mo125889R());
        Set<Name> setMo125093a = lazyJavaStaticClassScopeM125738b != null ? lazyJavaStaticClassScopeM125738b.mo125093a() : null;
        if (setMo125093a == null) {
            setMo125093a = C41081x.m123629e();
        }
        setU1.addAll(setMo125093a);
        if (this.f161848n.mo125399H()) {
            setU1.addAll(C41063f.m123530q(StandardNames.f160714f, StandardNames.f160712d));
        }
        setU1.addAll(m125977L().m125787a().m125774w().mo128908g(mo125889R(), m125977L()));
        return setU1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaScope
    /* renamed from: y */
    public void mo125922y(@NotNull Collection<SimpleFunctionDescriptor> result, @NotNull Name name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        m125977L().m125787a().m125774w().mo128906e(mo125889R(), name, result, m125977L());
    }
}
