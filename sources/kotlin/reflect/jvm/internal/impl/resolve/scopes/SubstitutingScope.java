package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Substitutable;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import kv3.C42219f;
import kv3.C42220g;
import org.jetbrains.annotations.NotNull;

/* compiled from: SubstitutingScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SubstitutingScope implements MemberScope {

    /* renamed from: b */
    @NotNull
    public final MemberScope f163434b;

    /* renamed from: c */
    @NotNull
    public final Lazy f163435c;

    /* renamed from: d */
    @NotNull
    public final TypeSubstitutor f163436d;

    /* renamed from: e */
    public Map<DeclarationDescriptor, DeclarationDescriptor> f163437e;

    /* renamed from: f */
    @NotNull
    public final Lazy f163438f;

    public SubstitutingScope(@NotNull MemberScope workerScope, @NotNull TypeSubstitutor givenSubstitutor) {
        Intrinsics.checkNotNullParameter(workerScope, "workerScope");
        Intrinsics.checkNotNullParameter(givenSubstitutor, "givenSubstitutor");
        this.f163434b = workerScope;
        this.f163435c = LazyKt__LazyJVMKt.m122956b(new C42219f(givenSubstitutor));
        TypeSubstitution typeSubstitutionM129686j = givenSubstitutor.m129686j();
        Intrinsics.checkNotNullExpressionValue(typeSubstitutionM129686j, "getSubstitution(...)");
        this.f163436d = CapturedTypeConstructorKt.m128807h(typeSubstitutionM129686j, false, 1, null).m129666c();
        this.f163438f = LazyKt__LazyJVMKt.m122956b(new C42220g(this));
    }

    /* renamed from: h */
    public static final Collection m128988h(SubstitutingScope substitutingScope) {
        return substitutingScope.m128993l(ResolutionScope.DefaultImpls.m128978a(substitutingScope.f163434b, null, null, 3, null));
    }

    /* renamed from: n */
    public static final TypeSubstitutor m128991n(TypeSubstitutor typeSubstitutor) {
        return typeSubstitutor.m129686j().m129666c();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125093a() {
        return this.f163434b.mo125093a();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<? extends SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m128993l(this.f163434b.mo125094b(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<? extends PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return m128993l(this.f163434b.mo125095c(name, location));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125096d() {
        return this.f163434b.mo125096d();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* renamed from: e */
    public Set<Name> mo125097e() {
        return this.f163434b.mo125097e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        ClassifierDescriptor classifierDescriptorMo125812f = this.f163434b.mo125812f(name, location);
        if (classifierDescriptorMo125812f != null) {
            return (ClassifierDescriptor) m128994m(classifierDescriptorMo125812f);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return m128992k();
    }

    /* renamed from: k */
    public final Collection<DeclarationDescriptor> m128992k() {
        return (Collection) this.f163438f.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: l */
    public final <D extends DeclarationDescriptor> Collection<D> m128993l(Collection<? extends D> collection) {
        if (this.f163436d.m129687k() || collection.isEmpty()) {
            return collection;
        }
        LinkedHashSet linkedHashSetM130029g = CollectionsKt.m130029g(collection.size());
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            linkedHashSetM130029g.add(m128994m((DeclarationDescriptor) it.next()));
        }
        return linkedHashSetM130029g;
    }

    /* renamed from: m */
    public final <D extends DeclarationDescriptor> D m128994m(D d14) {
        if (this.f163436d.m129687k()) {
            return d14;
        }
        if (this.f163437e == null) {
            this.f163437e = new HashMap();
        }
        Map<DeclarationDescriptor, DeclarationDescriptor> map = this.f163437e;
        Intrinsics.m123812g(map);
        DeclarationDescriptor declarationDescriptorMo124820c = map.get(d14);
        if (declarationDescriptorMo124820c == null) {
            if (!(d14 instanceof Substitutable)) {
                throw new IllegalStateException(("Unknown descriptor in scope: " + d14).toString());
            }
            declarationDescriptorMo124820c = ((Substitutable) d14).mo124820c(this.f163436d);
            if (declarationDescriptorMo124820c == null) {
                throw new AssertionError("We expect that no conflict should happen while substitution is guaranteed to generate invariant projection, but " + d14 + " substitution fails");
            }
            map.put(d14, declarationDescriptorMo124820c);
        }
        D d15 = (D) declarationDescriptorMo124820c;
        Intrinsics.m123813h(d15, "null cannot be cast to non-null type D of org.jetbrains.kotlin.resolve.scopes.SubstitutingScope.substitute");
        return d15;
    }
}
