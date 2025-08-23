package kotlin.reflect.jvm.internal.impl.types;

import cu3.C20691b;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.TypeIntersectionScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import kotlin.reflect.jvm.internal.impl.types.model.IntersectionTypeConstructorMarker;
import org.jetbrains.annotations.NotNull;
import ov3.C58428k;
import ov3.C58429l;
import ov3.C58430m;

/* compiled from: IntersectionTypeConstructor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class IntersectionTypeConstructor implements TypeConstructor, IntersectionTypeConstructorMarker {

    /* renamed from: a */
    public KotlinType f163773a;

    /* renamed from: b */
    @NotNull
    public final LinkedHashSet<KotlinType> f163774b;

    /* renamed from: c */
    public final int f163775c;

    public IntersectionTypeConstructor(@NotNull Collection<? extends KotlinType> typesToIntersect) {
        Intrinsics.checkNotNullParameter(typesToIntersect, "typesToIntersect");
        typesToIntersect.isEmpty();
        LinkedHashSet<KotlinType> linkedHashSet = new LinkedHashSet<>(typesToIntersect);
        this.f163774b = linkedHashSet;
        this.f163775c = linkedHashSet.hashCode();
    }

    /* renamed from: k */
    public static final SimpleType m129521k(IntersectionTypeConstructor intersectionTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return intersectionTypeConstructor.mo125051a(kotlinTypeRefiner).m129526j();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public static /* synthetic */ String m129522n(IntersectionTypeConstructor intersectionTypeConstructor, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = C58429l.f232430d;
        }
        return intersectionTypeConstructor.m129528m(function1);
    }

    /* renamed from: o */
    public static final String m129523o(KotlinType it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.toString();
    }

    /* renamed from: p */
    public static final CharSequence m129524p(Function1 function1, KotlinType kotlinType) {
        Intrinsics.m123812g(kotlinType);
        return function1.invoke(kotlinType).toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: c */
    public ClassifierDescriptor mo124677c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof IntersectionTypeConstructor) {
            return Intrinsics.m123810e(this.f163774b, ((IntersectionTypeConstructor) obj).f163774b);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: f */
    public Collection<KotlinType> mo125053f() {
        return this.f163774b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return C41063f.m123527n();
    }

    public int hashCode() {
        return this.f163775c;
    }

    @NotNull
    /* renamed from: i */
    public final MemberScope m129525i() {
        return TypeIntersectionScope.f163439d.m129002a("member scope for intersection type", this.f163774b);
    }

    @NotNull
    /* renamed from: j */
    public final SimpleType m129526j() {
        return KotlinTypeFactory.m129546p(TypeAttributes.f163804e.m129618j(), this, C41063f.m123527n(), false, m129525i(), new C58430m(this));
    }

    /* renamed from: l */
    public final KotlinType m129527l() {
        return this.f163773a;
    }

    @NotNull
    /* renamed from: m */
    public final String m129528m(@NotNull final Function1<? super KotlinType, ? extends Object> getProperTypeRelatedToStringify) {
        Intrinsics.checkNotNullParameter(getProperTypeRelatedToStringify, "getProperTypeRelatedToStringify");
        return CollectionsKt.m123302E0(CollectionsKt.m123330f1(this.f163774b, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.types.IntersectionTypeConstructor$makeDebugNameForIntersectionType$$inlined$sortedBy$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                KotlinType kotlinType = (KotlinType) t14;
                Function1 function1 = getProperTypeRelatedToStringify;
                Intrinsics.m123812g(kotlinType);
                String string = function1.invoke(kotlinType).toString();
                KotlinType kotlinType2 = (KotlinType) t15;
                Function1 function12 = getProperTypeRelatedToStringify;
                Intrinsics.m123812g(kotlinType2);
                return C20691b.m60631d(string, function12.invoke(kotlinType2).toString());
            }
        }), " & ", "{", "}", 0, null, new C58428k(getProperTypeRelatedToStringify), 24, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo125054q() {
        KotlinBuiltIns kotlinBuiltInsMo125054q = this.f163774b.iterator().next().mo128792M0().mo125054q();
        Intrinsics.checkNotNullExpressionValue(kotlinBuiltInsMo125054q, "getBuiltIns(...)");
        return kotlinBuiltInsMo125054q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: r, reason: merged with bridge method [inline-methods] */
    public IntersectionTypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        Collection<KotlinType> collectionMo125053f = mo125053f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo125053f, 10));
        Iterator<T> it = collectionMo125053f.iterator();
        boolean z14 = false;
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).mo129399W0(kotlinTypeRefiner));
            z14 = true;
        }
        IntersectionTypeConstructor intersectionTypeConstructorM129530s = null;
        if (z14) {
            KotlinType kotlinTypeM129527l = m129527l();
            intersectionTypeConstructorM129530s = new IntersectionTypeConstructor(arrayList).m129530s(kotlinTypeM129527l != null ? kotlinTypeM129527l.mo129399W0(kotlinTypeRefiner) : null);
        }
        return intersectionTypeConstructorM129530s == null ? this : intersectionTypeConstructorM129530s;
    }

    @NotNull
    /* renamed from: s */
    public final IntersectionTypeConstructor m129530s(KotlinType kotlinType) {
        return new IntersectionTypeConstructor(this.f163774b, kotlinType);
    }

    @NotNull
    public String toString() {
        return m129522n(this, null, 1, null);
    }

    public IntersectionTypeConstructor(Collection<? extends KotlinType> collection, KotlinType kotlinType) {
        this(collection);
        this.f163773a = kotlinType;
    }
}
