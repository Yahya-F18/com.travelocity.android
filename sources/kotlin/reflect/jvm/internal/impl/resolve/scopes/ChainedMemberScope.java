package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.util.collectionUtils.ScopeUtilsKt;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import org.jetbrains.annotations.NotNull;

/* compiled from: ChainedMemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ChainedMemberScope implements MemberScope {

    /* renamed from: d */
    @NotNull
    public static final Companion f163384d = new Companion(null);

    /* renamed from: b */
    @NotNull
    public final String f163385b;

    /* renamed from: c */
    @NotNull
    public final MemberScope[] f163386c;

    /* compiled from: ChainedMemberScope.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final MemberScope m128937a(@NotNull String debugName, @NotNull Iterable<? extends MemberScope> scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            SmartList smartList = new SmartList();
            for (MemberScope memberScope : scopes) {
                if (memberScope != MemberScope.Empty.f163428b) {
                    if (memberScope instanceof ChainedMemberScope) {
                        C41068k.m123545F(smartList, ((ChainedMemberScope) memberScope).f163386c);
                    } else {
                        smartList.add(memberScope);
                    }
                }
            }
            return m128938b(debugName, smartList);
        }

        @NotNull
        /* renamed from: b */
        public final MemberScope m128938b(@NotNull String debugName, @NotNull List<? extends MemberScope> scopes) {
            Intrinsics.checkNotNullParameter(debugName, "debugName");
            Intrinsics.checkNotNullParameter(scopes, "scopes");
            int size = scopes.size();
            return size != 0 ? size != 1 ? new ChainedMemberScope(debugName, (MemberScope[]) scopes.toArray(new MemberScope[0]), null) : scopes.get(0) : MemberScope.Empty.f163428b;
        }

        private Companion() {
        }
    }

    public /* synthetic */ ChainedMemberScope(String str, MemberScope[] memberScopeArr, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, memberScopeArr);
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: a */
    public Set<Name> mo125093a() {
        MemberScope[] memberScopeArr = this.f163386c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C41068k.m123544E(linkedHashSet, memberScope.mo125093a());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        MemberScope[] memberScopeArr = this.f163386c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C41063f.m123527n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo125094b(name, location);
        }
        Collection<SimpleFunctionDescriptor> collectionM130021a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM130021a = ScopeUtilsKt.m130021a(collectionM130021a, memberScope.mo125094b(name, location));
        }
        return collectionM130021a == null ? C41081x.m123629e() : collectionM130021a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        MemberScope[] memberScopeArr = this.f163386c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C41063f.m123527n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo125095c(name, location);
        }
        Collection<PropertyDescriptor> collectionM130021a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM130021a = ScopeUtilsKt.m130021a(collectionM130021a, memberScope.mo125095c(name, location));
        }
        return collectionM130021a == null ? C41081x.m123629e() : collectionM130021a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: d */
    public Set<Name> mo125096d() {
        MemberScope[] memberScopeArr = this.f163386c;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (MemberScope memberScope : memberScopeArr) {
            C41068k.m123544E(linkedHashSet, memberScope.mo125096d());
        }
        return linkedHashSet;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    /* renamed from: e */
    public Set<Name> mo125097e() {
        return MemberScopeKt.m128977a(ArraysKt___ArraysKt.m123209I(this.f163386c));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        ClassifierDescriptor classifierDescriptor = null;
        for (MemberScope memberScope : this.f163386c) {
            ClassifierDescriptor classifierDescriptorMo125812f = memberScope.mo125812f(name, location);
            if (classifierDescriptorMo125812f != null) {
                if (!(classifierDescriptorMo125812f instanceof ClassifierDescriptorWithTypeParameters) || !((MemberDescriptor) classifierDescriptorMo125812f).mo124669t0()) {
                    return classifierDescriptorMo125812f;
                }
                if (classifierDescriptor == null) {
                    classifierDescriptor = classifierDescriptorMo125812f;
                }
            }
        }
        return classifierDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        MemberScope[] memberScopeArr = this.f163386c;
        int length = memberScopeArr.length;
        if (length == 0) {
            return C41063f.m123527n();
        }
        if (length == 1) {
            return memberScopeArr[0].mo125098g(kindFilter, nameFilter);
        }
        Collection<DeclarationDescriptor> collectionM130021a = null;
        for (MemberScope memberScope : memberScopeArr) {
            collectionM130021a = ScopeUtilsKt.m130021a(collectionM130021a, memberScope.mo125098g(kindFilter, nameFilter));
        }
        return collectionM130021a == null ? C41081x.m123629e() : collectionM130021a;
    }

    @NotNull
    public String toString() {
        return this.f163385b;
    }

    public ChainedMemberScope(String str, MemberScope[] memberScopeArr) {
        this.f163385b = str;
        this.f163386c = memberScopeArr;
    }
}
