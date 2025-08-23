package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {

    /* renamed from: I */
    public Boolean f161697I;

    /* renamed from: J */
    public Boolean f161698J;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaClassConstructorDescriptor(@NotNull ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement) {
        super(classDescriptor, javaClassConstructorDescriptor, annotations, z14, kind, sourceElement);
        if (classDescriptor == null) {
            m125723r0(0);
        }
        if (annotations == null) {
            m125723r0(1);
        }
        if (kind == null) {
            m125723r0(2);
        }
        if (sourceElement == null) {
            m125723r0(3);
        }
        this.f161697I = null;
        this.f161698J = null;
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125723r0(int i14) {
        String str = (i14 == 11 || i14 == 18) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 11 || i14 == 18) ? 2 : 3];
        switch (i14) {
            case 1:
            case 5:
            case 9:
            case 15:
                objArr[0] = "annotations";
                break;
            case 2:
            case 8:
            case 13:
                objArr[0] = "kind";
                break;
            case 3:
            case 6:
            case 10:
                objArr[0] = "source";
                break;
            case 4:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 7:
            case 12:
                objArr[0] = "newOwner";
                break;
            case 11:
            case 18:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
                break;
            case 14:
                objArr[0] = "sourceElement";
                break;
            case 16:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 17:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i14 == 11) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i14 != 18) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaClassConstructorDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i14) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "createJavaConstructor";
                break;
            case 7:
            case 8:
            case 9:
            case 10:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 11:
            case 18:
                break;
            case 12:
            case 13:
            case 14:
            case 15:
                objArr[2] = "createDescriptor";
                break;
            case 16:
            case 17:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 11 && i14 != 18) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @NotNull
    /* renamed from: t1 */
    public static JavaClassConstructorDescriptor m125724t1(@NotNull ClassDescriptor classDescriptor, @NotNull Annotations annotations, boolean z14, @NotNull SourceElement sourceElement) {
        if (classDescriptor == null) {
            m125723r0(4);
        }
        if (annotations == null) {
            m125723r0(5);
        }
        if (sourceElement == null) {
            m125723r0(6);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, null, annotations, z14, CallableMemberDescriptor.Kind.DECLARATION, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* renamed from: Q0 */
    public boolean mo125116Q0() {
        return this.f161697I.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* renamed from: Y0 */
    public void mo125124Y0(boolean z14) {
        this.f161697I = Boolean.valueOf(z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* renamed from: Z0 */
    public void mo125125Z0(boolean z14) {
        this.f161698J = Boolean.valueOf(z14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: q0 */
    public boolean mo124815q0() {
        return this.f161698J.booleanValue();
    }

    @NotNull
    /* renamed from: s1 */
    public JavaClassConstructorDescriptor m125725s1(@NotNull ClassDescriptor classDescriptor, JavaClassConstructorDescriptor javaClassConstructorDescriptor, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement, @NotNull Annotations annotations) {
        if (classDescriptor == null) {
            m125723r0(12);
        }
        if (kind == null) {
            m125723r0(13);
        }
        if (sourceElement == null) {
            m125723r0(14);
        }
        if (annotations == null) {
            m125723r0(15);
        }
        return new JavaClassConstructorDescriptor(classDescriptor, javaClassConstructorDescriptor, annotations, this.f161185H, kind, sourceElement);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl
    @NotNull
    /* renamed from: u1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo124683L0(@NotNull DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m125723r0(7);
        }
        if (kind == null) {
            m125723r0(8);
        }
        if (annotations == null) {
            m125723r0(9);
        }
        if (sourceElement == null) {
            m125723r0(10);
        }
        if (kind == CallableMemberDescriptor.Kind.DECLARATION || kind == CallableMemberDescriptor.Kind.SYNTHESIZED) {
            JavaClassConstructorDescriptor javaClassConstructorDescriptorM125725s1 = m125725s1((ClassDescriptor) declarationDescriptor, (JavaClassConstructorDescriptor) functionDescriptor, kind, sourceElement, annotations);
            javaClassConstructorDescriptorM125725s1.mo125124Y0(mo125116Q0());
            javaClassConstructorDescriptorM125725s1.mo125125Z0(mo124815q0());
            return javaClassConstructorDescriptorM125725s1;
        }
        throw new IllegalStateException("Attempt at creating a constructor that is not a declaration: \ncopy from: " + this + "\nnewOwner: " + declarationDescriptor + "\nkind: " + kind);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    @NotNull
    /* renamed from: v1, reason: merged with bridge method [inline-methods] */
    public JavaClassConstructorDescriptor mo125722m0(KotlinType kotlinType, @NotNull List<KotlinType> list, @NotNull KotlinType kotlinType2, Pair<CallableDescriptor.UserDataKey<?>, ?> pair) {
        if (list == null) {
            m125723r0(16);
        }
        if (kotlinType2 == null) {
            m125723r0(17);
        }
        JavaClassConstructorDescriptor javaClassConstructorDescriptorMo124683L0 = mo124683L0(mo124658b(), null, mo124818h(), null, getAnnotations(), mo124660i());
        javaClassConstructorDescriptorMo124683L0.mo125117R0(kotlinType == null ? null : DescriptorFactory.m128574i(javaClassConstructorDescriptorMo124683L0, kotlinType, Annotations.f161070o0.m125012b()), mo124811e0(), C41063f.m123527n(), getTypeParameters(), UtilKt.m125737a(list, mo124814j(), javaClassConstructorDescriptorMo124683L0), kotlinType2, mo124663l(), getVisibility());
        if (pair != null) {
            javaClassConstructorDescriptorMo124683L0.m125120U0(pair.m122970e(), pair.m122971f());
        }
        return javaClassConstructorDescriptorMo124683L0;
    }
}
