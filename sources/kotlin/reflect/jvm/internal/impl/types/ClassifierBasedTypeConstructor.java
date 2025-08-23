package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClassifierBasedTypeConstructor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class ClassifierBasedTypeConstructor implements TypeConstructor {

    /* renamed from: a */
    public int f163749a;

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: c */
    public abstract ClassifierDescriptor mo124677c();

    /* renamed from: e */
    public final boolean m129481e(@NotNull ClassifierDescriptor first, @NotNull ClassifierDescriptor second) {
        Intrinsics.checkNotNullParameter(first, "first");
        Intrinsics.checkNotNullParameter(second, "second");
        if (!Intrinsics.m123810e(first.getName(), second.getName())) {
            return false;
        }
        DeclarationDescriptor declarationDescriptorMo124658b = first.mo124658b();
        for (DeclarationDescriptor declarationDescriptorMo124658b2 = second.mo124658b(); declarationDescriptorMo124658b != null && declarationDescriptorMo124658b2 != null; declarationDescriptorMo124658b2 = declarationDescriptorMo124658b2.mo124658b()) {
            if (declarationDescriptorMo124658b instanceof ModuleDescriptor) {
                return declarationDescriptorMo124658b2 instanceof ModuleDescriptor;
            }
            if (declarationDescriptorMo124658b2 instanceof ModuleDescriptor) {
                return false;
            }
            if (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) {
                return (declarationDescriptorMo124658b2 instanceof PackageFragmentDescriptor) && Intrinsics.m123810e(((PackageFragmentDescriptor) declarationDescriptorMo124658b).mo124932e(), ((PackageFragmentDescriptor) declarationDescriptorMo124658b2).mo124932e());
            }
            if ((declarationDescriptorMo124658b2 instanceof PackageFragmentDescriptor) || !Intrinsics.m123810e(declarationDescriptorMo124658b.getName(), declarationDescriptorMo124658b2.getName())) {
                return false;
            }
            declarationDescriptorMo124658b = declarationDescriptorMo124658b.mo124658b();
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TypeConstructor) || obj.hashCode() != hashCode()) {
            return false;
        }
        TypeConstructor typeConstructor = (TypeConstructor) obj;
        if (typeConstructor.getParameters().size() != getParameters().size()) {
            return false;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = mo124677c();
        ClassifierDescriptor classifierDescriptorMo124677c2 = typeConstructor.mo124677c();
        if (classifierDescriptorMo124677c2 != null && m129482g(classifierDescriptorMo124677c) && m129482g(classifierDescriptorMo124677c2)) {
            return mo125063h(classifierDescriptorMo124677c2);
        }
        return false;
    }

    /* renamed from: g */
    public final boolean m129482g(ClassifierDescriptor classifierDescriptor) {
        return (ErrorUtils.m129900m(classifierDescriptor) || DescriptorUtils.m128588E(classifierDescriptor)) ? false : true;
    }

    /* renamed from: h */
    public abstract boolean mo125063h(@NotNull ClassifierDescriptor classifierDescriptor);

    public int hashCode() {
        int i14 = this.f163749a;
        if (i14 != 0) {
            return i14;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = mo124677c();
        int iHashCode = m129482g(classifierDescriptorMo124677c) ? DescriptorUtils.m128609m(classifierDescriptorMo124677c).hashCode() : System.identityHashCode(this);
        this.f163749a = iHashCode;
        return iHashCode;
    }
}
