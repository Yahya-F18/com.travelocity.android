package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.OperatorChecks;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {

    /* renamed from: J */
    public static final CallableDescriptor.UserDataKey<ValueParameterDescriptor> f161702J = new C41185a();

    /* renamed from: K */
    public static final CallableDescriptor.UserDataKey<Boolean> f161703K = new C41186b();

    /* renamed from: H */
    public EnumC41187c f161704H;

    /* renamed from: I */
    public final boolean f161705I;

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor$a */
    public static class C41185a implements CallableDescriptor.UserDataKey<ValueParameterDescriptor> {
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor$b */
    public static class C41186b implements CallableDescriptor.UserDataKey<Boolean> {
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor$c */
    public enum EnumC41187c {
        NON_STABLE_DECLARED(false, false),
        STABLE_DECLARED(true, false),
        NON_STABLE_SYNTHESIZED(false, true),
        STABLE_SYNTHESIZED(true, true);


        /* renamed from: d */
        public final boolean f161711d;

        /* renamed from: e */
        public final boolean f161712e;

        EnumC41187c(boolean z14, boolean z15) {
            this.f161711d = z14;
            this.f161712e = z15;
        }

        /* renamed from: a */
        public static /* synthetic */ void m125733a(int i14) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor$ParameterNamesStatus", "get"));
        }

        @NotNull
        /* renamed from: b */
        public static EnumC41187c m125734b(boolean z14, boolean z15) {
            EnumC41187c enumC41187c = z14 ? z15 ? STABLE_SYNTHESIZED : STABLE_DECLARED : z15 ? NON_STABLE_SYNTHESIZED : NON_STABLE_DECLARED;
            if (enumC41187c == null) {
                m125733a(0);
            }
            return enumC41187c;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaMethodDescriptor(@NotNull DeclarationDescriptor declarationDescriptor, SimpleFunctionDescriptor simpleFunctionDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement, boolean z14) {
        super(declarationDescriptor, simpleFunctionDescriptor, annotations, name, kind, sourceElement);
        if (declarationDescriptor == null) {
            m125729r0(0);
        }
        if (annotations == null) {
            m125729r0(1);
        }
        if (name == null) {
            m125729r0(2);
        }
        if (kind == null) {
            m125729r0(3);
        }
        if (sourceElement == null) {
            m125729r0(4);
        }
        this.f161704H = null;
        this.f161705I = z14;
    }

    @NotNull
    /* renamed from: p1 */
    public static JavaMethodDescriptor m125728p1(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Name name, @NotNull SourceElement sourceElement, boolean z14) {
        if (declarationDescriptor == null) {
            m125729r0(5);
        }
        if (annotations == null) {
            m125729r0(6);
        }
        if (name == null) {
            m125729r0(7);
        }
        if (sourceElement == null) {
            m125729r0(8);
        }
        return new JavaMethodDescriptor(declarationDescriptor, null, annotations, name, CallableMemberDescriptor.Kind.DECLARATION, sourceElement, z14);
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125729r0(int i14) {
        String str = (i14 == 13 || i14 == 18 || i14 == 21) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i14 == 13 || i14 == 18 || i14 == 21) ? 2 : 3];
        switch (i14) {
            case 1:
            case 6:
            case 16:
                objArr[0] = "annotations";
                break;
            case 2:
            case 7:
                objArr[0] = "name";
                break;
            case 3:
            case 15:
                objArr[0] = "kind";
                break;
            case 4:
            case 8:
            case 17:
                objArr[0] = "source";
                break;
            case 5:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 9:
                objArr[0] = "contextReceiverParameters";
                break;
            case 10:
                objArr[0] = "typeParameters";
                break;
            case 11:
                objArr[0] = "unsubstitutedValueParameters";
                break;
            case 12:
                objArr[0] = "visibility";
                break;
            case 13:
            case 18:
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
                break;
            case 14:
                objArr[0] = "newOwner";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
        }
        if (i14 == 13) {
            objArr[1] = "initialize";
        } else if (i14 == 18) {
            objArr[1] = "createSubstitutedCopy";
        } else if (i14 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaMethodDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i14) {
            case 5:
            case 6:
            case 7:
            case 8:
                objArr[2] = "createJavaMethod";
                break;
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "initialize";
                break;
            case 13:
            case 18:
            case 21:
                break;
            case 14:
            case 15:
            case 16:
            case 17:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 != 13 && i14 != 18 && i14 != 21) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    /* renamed from: Q0 */
    public boolean mo125116Q0() {
        return this.f161704H.f161711d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl
    @NotNull
    /* renamed from: o1 */
    public SimpleFunctionDescriptorImpl mo125276o1(ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, @NotNull List<ReceiverParameterDescriptor> list, @NotNull List<? extends TypeParameterDescriptor> list2, @NotNull List<ValueParameterDescriptor> list3, KotlinType kotlinType, Modality modality, @NotNull DescriptorVisibility descriptorVisibility, Map<? extends CallableDescriptor.UserDataKey<?>, ?> map) {
        if (list == null) {
            m125729r0(9);
        }
        if (list2 == null) {
            m125729r0(10);
        }
        if (list3 == null) {
            m125729r0(11);
        }
        if (descriptorVisibility == null) {
            m125729r0(12);
        }
        SimpleFunctionDescriptorImpl simpleFunctionDescriptorImplMo125276o1 = super.mo125276o1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType, modality, descriptorVisibility, map);
        m125130f1(OperatorChecks.f164091a.m129973a(simpleFunctionDescriptorImplMo125276o1).m129982a());
        if (simpleFunctionDescriptorImplMo125276o1 == null) {
            m125729r0(13);
        }
        return simpleFunctionDescriptorImplMo125276o1;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: q0 */
    public boolean mo124815q0() {
        return this.f161704H.f161712e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    @NotNull
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo124683L0(@NotNull DeclarationDescriptor declarationDescriptor, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m125729r0(14);
        }
        if (kind == null) {
            m125729r0(15);
        }
        if (annotations == null) {
            m125729r0(16);
        }
        if (sourceElement == null) {
            m125729r0(17);
        }
        SimpleFunctionDescriptor simpleFunctionDescriptor = (SimpleFunctionDescriptor) functionDescriptor;
        if (name == null) {
            name = getName();
        }
        JavaMethodDescriptor javaMethodDescriptor = new JavaMethodDescriptor(declarationDescriptor, simpleFunctionDescriptor, annotations, name, kind, sourceElement, this.f161705I);
        javaMethodDescriptor.m125732s1(mo125116Q0(), mo124815q0());
        return javaMethodDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    @NotNull
    /* renamed from: r1, reason: merged with bridge method [inline-methods] */
    public JavaMethodDescriptor mo125722m0(KotlinType kotlinType, @NotNull List<KotlinType> list, @NotNull KotlinType kotlinType2, Pair<CallableDescriptor.UserDataKey<?>, ?> pair) {
        if (list == null) {
            m125729r0(19);
        }
        if (kotlinType2 == null) {
            m125729r0(20);
        }
        JavaMethodDescriptor javaMethodDescriptor = (JavaMethodDescriptor) mo124884n().mo124898n(UtilKt.m125737a(list, mo124814j(), this)).mo124892h(kotlinType2).mo124886b(kotlinType == null ? null : DescriptorFactory.m128574i(this, kotlinType, Annotations.f161070o0.m125012b())).mo124897m().mo124891g().build();
        if (pair != null) {
            javaMethodDescriptor.m125120U0(pair.m122970e(), pair.m122971f());
        }
        if (javaMethodDescriptor == null) {
            m125729r0(21);
        }
        return javaMethodDescriptor;
    }

    /* renamed from: s1 */
    public void m125732s1(boolean z14, boolean z15) {
        this.f161704H = EnumC41187c.m125734b(z14, z15);
    }
}
