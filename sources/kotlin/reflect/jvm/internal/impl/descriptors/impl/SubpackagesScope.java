package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindExclude;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: SubpackagesScope.kt */
/* loaded from: classes11.dex */
public class SubpackagesScope extends MemberScopeImpl {

    /* renamed from: b */
    @NotNull
    public final ModuleDescriptor f161363b;

    /* renamed from: c */
    @NotNull
    public final FqName f161364c;

    public SubpackagesScope(@NotNull ModuleDescriptor moduleDescriptor, @NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        this.f161363b = moduleDescriptor;
        this.f161364c = fqName;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: e */
    public Set<Name> mo125097e() {
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        if (!kindFilter.m128950a(DescriptorKindFilter.f163390c.m128959f())) {
            return C41063f.m123527n();
        }
        if (this.f161364c.m127855d() && kindFilter.m128951l().contains(DescriptorKindExclude.TopLevelPackages.f163389a)) {
            return C41063f.m123527n();
        }
        Collection<FqName> collectionMo124918r = this.f161363b.mo124918r(this.f161364c, nameFilter);
        ArrayList arrayList = new ArrayList(collectionMo124918r.size());
        Iterator<FqName> it = collectionMo124918r.iterator();
        while (it.hasNext()) {
            Name nameM127858g = it.next().m127858g();
            Intrinsics.checkNotNullExpressionValue(nameM127858g, "shortName(...)");
            if (nameFilter.invoke(nameM127858g).booleanValue()) {
                CollectionsKt.m130023a(arrayList, m125277h(nameM127858g));
            }
        }
        return arrayList;
    }

    /* renamed from: h */
    public final PackageViewDescriptor m125277h(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (name.m127891p()) {
            return null;
        }
        ModuleDescriptor moduleDescriptor = this.f161363b;
        FqName fqNameM127854c = this.f161364c.m127854c(name);
        Intrinsics.checkNotNullExpressionValue(fqNameM127854c, "child(...)");
        PackageViewDescriptor packageViewDescriptorMo124914O = moduleDescriptor.mo124914O(fqNameM127854c);
        if (packageViewDescriptorMo124914O.isEmpty()) {
            return null;
        }
        return packageViewDescriptorMo124914O;
    }

    @NotNull
    public String toString() {
        return "subpackages of " + this.f161364c + " from " + this.f161363b;
    }
}
