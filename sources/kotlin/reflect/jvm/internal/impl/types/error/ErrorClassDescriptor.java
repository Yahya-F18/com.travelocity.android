package kotlin.reflect.jvm.internal.impl.types.error;

import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41080w;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorClassDescriptor.kt */
/* loaded from: classes11.dex */
public final class ErrorClassDescriptor extends ClassDescriptorImpl {
    /* JADX WARN: Illegal instructions before constructor call */
    public ErrorClassDescriptor(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ErrorUtils errorUtils = ErrorUtils.f164040a;
        ModuleDescriptor moduleDescriptorM129907i = errorUtils.m129907i();
        Modality modality = Modality.f161006g;
        ClassKind classKind = ClassKind.f160970e;
        List listM123527n = C41063f.m123527n();
        SourceElement sourceElement = SourceElement.f161032a;
        super(moduleDescriptorM129907i, name, modality, classKind, listM123527n, sourceElement, false, LockBasedStorageManager.f163697e);
        ClassConstructorDescriptorImpl classConstructorDescriptorImplM125067n1 = ClassConstructorDescriptorImpl.m125067n1(this, Annotations.f161070o0.m125012b(), true, sourceElement);
        classConstructorDescriptorImplM125067n1.m125075q1(C41063f.m123527n(), DescriptorVisibilities.f160984d);
        Intrinsics.checkNotNullExpressionValue(classConstructorDescriptorImplM125067n1, "apply(...)");
        MemberScope memberScopeM129898b = ErrorUtils.m129898b(ErrorScopeKind.f163937m, classConstructorDescriptorImplM125067n1.getName().toString(), "");
        ErrorTypeKind errorTypeKind = ErrorTypeKind.f163985Q0;
        classConstructorDescriptorImplM125067n1.m125131g1(new ErrorType(errorUtils.m129903e(errorTypeKind, new String[0]), memberScopeM129898b, errorTypeKind, null, false, new String[0], 24, null));
        m125079K0(memberScopeM129898b, C41080w.m123628d(classConstructorDescriptorImplM125067n1), classConstructorDescriptorImplM125067n1);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @NotNull
    /* renamed from: J0 */
    public ClassDescriptor mo124820c(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        return this;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: r0 */
    public MemberScope mo125030r0(@NotNull TypeSubstitution typeSubstitution, @NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(typeSubstitution, "typeSubstitution");
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return ErrorUtils.m129898b(ErrorScopeKind.f163937m, getName().toString(), typeSubstitution.toString());
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl
    @NotNull
    public String toString() {
        String strM127888b = getName().m127888b();
        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
        return strM127888b;
    }
}
