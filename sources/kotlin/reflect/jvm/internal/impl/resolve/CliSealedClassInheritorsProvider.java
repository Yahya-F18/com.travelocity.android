package kotlin.reflect.jvm.internal.impl.resolve;

import cu3.C20691b;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import org.jetbrains.annotations.NotNull;

/* compiled from: SealedClassInheritorsProvider.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CliSealedClassInheritorsProvider extends SealedClassInheritorsProvider {

    /* renamed from: a */
    @NotNull
    public static final CliSealedClassInheritorsProvider f163267a = new CliSealedClassInheritorsProvider();

    private CliSealedClassInheritorsProvider() {
    }

    /* renamed from: b */
    public static final void m128546b(ClassDescriptor classDescriptor, LinkedHashSet<ClassDescriptor> linkedHashSet, MemberScope memberScope, boolean z14) {
        for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.m128978a(memberScope, DescriptorKindFilter.f163407t, null, 2, null)) {
            if (declarationDescriptor instanceof ClassDescriptor) {
                ClassDescriptor classDescriptorMo124970m = (ClassDescriptor) declarationDescriptor;
                if (classDescriptorMo124970m.mo124669t0()) {
                    Name name = classDescriptorMo124970m.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    ClassifierDescriptor classifierDescriptorMo125812f = memberScope.mo125812f(name, NoLookupLocation.f161477p);
                    classDescriptorMo124970m = classifierDescriptorMo125812f instanceof ClassDescriptor ? (ClassDescriptor) classifierDescriptorMo125812f : classifierDescriptorMo125812f instanceof TypeAliasDescriptor ? ((TypeAliasDescriptor) classifierDescriptorMo125812f).mo124970m() : null;
                }
                if (classDescriptorMo124970m != null) {
                    if (DescriptorUtils.m128622z(classDescriptorMo124970m, classDescriptor)) {
                        linkedHashSet.add(classDescriptorMo124970m);
                    }
                    if (z14) {
                        MemberScope memberScopeMo124821H = classDescriptorMo124970m.mo124821H();
                        Intrinsics.checkNotNullExpressionValue(memberScopeMo124821H, "getUnsubstitutedInnerClassesScope(...)");
                        m128546b(classDescriptor, linkedHashSet, memberScopeMo124821H, z14);
                    }
                }
            }
        }
    }

    @NotNull
    /* renamed from: a */
    public Collection<ClassDescriptor> m128547a(@NotNull ClassDescriptor sealedClass, boolean z14) {
        DeclarationDescriptor next;
        DeclarationDescriptor declarationDescriptorMo124658b;
        Intrinsics.checkNotNullParameter(sealedClass, "sealedClass");
        if (sealedClass.mo124663l() != Modality.f161005f) {
            return C41063f.m123527n();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (z14) {
            Iterator<DeclarationDescriptor> it = DescriptorUtilsKt.m128891u(sealedClass).iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (next instanceof PackageFragmentDescriptor) {
                    break;
                }
            }
            declarationDescriptorMo124658b = next;
        } else {
            declarationDescriptorMo124658b = sealedClass.mo124658b();
        }
        if (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) {
            m128546b(sealedClass, linkedHashSet, ((PackageFragmentDescriptor) declarationDescriptorMo124658b).mo124789s(), z14);
        }
        MemberScope memberScopeMo124821H = sealedClass.mo124821H();
        Intrinsics.checkNotNullExpressionValue(memberScopeMo124821H, "getUnsubstitutedInnerClassesScope(...)");
        m128546b(sealedClass, linkedHashSet, memberScopeMo124821H, true);
        return CollectionsKt.m123330f1(linkedHashSet, new Comparator() { // from class: kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider$computeSealedSubclasses$$inlined$sortedBy$1
            @Override // java.util.Comparator
            public final int compare(T t14, T t15) {
                return C20691b.m60631d(DescriptorUtilsKt.m128885o((ClassDescriptor) t14).m127853b(), DescriptorUtilsKt.m128885o((ClassDescriptor) t15).m127853b());
            }
        });
    }
}
