package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {

    /* renamed from: F */
    public final boolean f161713F;

    /* renamed from: G */
    public final Pair<CallableDescriptor.UserDataKey<?>, ?> f161714G;

    /* renamed from: H */
    public KotlinType f161715H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JavaPropertyDescriptor(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, boolean z14, @NotNull Name name, @NotNull SourceElement sourceElement, PropertyDescriptor propertyDescriptor, @NotNull CallableMemberDescriptor.Kind kind, boolean z15, Pair<CallableDescriptor.UserDataKey<?>, ?> pair) {
        super(declarationDescriptor, propertyDescriptor, annotations, modality, descriptorVisibility, z14, name, kind, sourceElement, false, false, false, false, false, false);
        if (declarationDescriptor == null) {
            m125736r0(0);
        }
        if (annotations == null) {
            m125736r0(1);
        }
        if (modality == null) {
            m125736r0(2);
        }
        if (descriptorVisibility == null) {
            m125736r0(3);
        }
        if (name == null) {
            m125736r0(4);
        }
        if (sourceElement == null) {
            m125736r0(5);
        }
        if (kind == null) {
            m125736r0(6);
        }
        this.f161715H = null;
        this.f161713F = z15;
        this.f161714G = pair;
    }

    @NotNull
    /* renamed from: g1 */
    public static JavaPropertyDescriptor m125735g1(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, boolean z14, @NotNull Name name, @NotNull SourceElement sourceElement, boolean z15) {
        if (declarationDescriptor == null) {
            m125736r0(7);
        }
        if (annotations == null) {
            m125736r0(8);
        }
        if (modality == null) {
            m125736r0(9);
        }
        if (descriptorVisibility == null) {
            m125736r0(10);
        }
        if (name == null) {
            m125736r0(11);
        }
        if (sourceElement == null) {
            m125736r0(12);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, annotations, modality, descriptorVisibility, z14, name, sourceElement, null, CallableMemberDescriptor.Kind.DECLARATION, z15, null);
    }

    /* renamed from: r0 */
    private static /* synthetic */ void m125736r0(int i14) {
        String str = i14 != 21 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
        Object[] objArr = new Object[i14 != 21 ? 3 : 2];
        switch (i14) {
            case 1:
            case 8:
                objArr[0] = "annotations";
                break;
            case 2:
            case 9:
                objArr[0] = "modality";
                break;
            case 3:
            case 10:
                objArr[0] = "visibility";
                break;
            case 4:
            case 11:
                objArr[0] = "name";
                break;
            case 5:
            case 12:
            case 18:
                objArr[0] = "source";
                break;
            case 6:
            case 16:
                objArr[0] = "kind";
                break;
            case 7:
            default:
                objArr[0] = "containingDeclaration";
                break;
            case 13:
                objArr[0] = "newOwner";
                break;
            case 14:
                objArr[0] = "newModality";
                break;
            case 15:
                objArr[0] = "newVisibility";
                break;
            case 17:
                objArr[0] = "newName";
                break;
            case 19:
                objArr[0] = "enhancedValueParameterTypes";
                break;
            case 20:
                objArr[0] = "enhancedReturnType";
                break;
            case 21:
                objArr[0] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
                break;
            case 22:
                objArr[0] = "inType";
                break;
        }
        if (i14 != 21) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/load/java/descriptors/JavaPropertyDescriptor";
        } else {
            objArr[1] = "enhance";
        }
        switch (i14) {
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
                objArr[2] = "create";
                break;
            case 13:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
                objArr[2] = "createSubstitutedCopy";
                break;
            case 19:
            case 20:
                objArr[2] = "enhance";
                break;
            case 21:
                break;
            case 22:
                objArr[2] = "setInType";
                break;
            default:
                objArr[2] = "<init>";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i14 == 21) {
            throw new IllegalStateException(str2);
        }
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: K */
    public boolean mo124993K() {
        KotlinType type = getType();
        if (this.f161713F && ConstUtil.m124829a(type)) {
            return !TypeEnhancementKt.m126252i(type) || KotlinBuiltIns.m124543v0(type);
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: P */
    public <V> V mo124809P(CallableDescriptor.UserDataKey<V> userDataKey) {
        Pair<CallableDescriptor.UserDataKey<?>, ?> pair = this.f161714G;
        if (pair == null || !pair.m122970e().equals(userDataKey)) {
            return null;
        }
        return (V) this.f161714G.m122971f();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    @NotNull
    /* renamed from: Q0 */
    public PropertyDescriptorImpl mo125228Q0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, @NotNull CallableMemberDescriptor.Kind kind, @NotNull Name name, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m125736r0(13);
        }
        if (modality == null) {
            m125736r0(14);
        }
        if (descriptorVisibility == null) {
            m125736r0(15);
        }
        if (kind == null) {
            m125736r0(16);
        }
        if (name == null) {
            m125736r0(17);
        }
        if (sourceElement == null) {
            m125736r0(18);
        }
        return new JavaPropertyDescriptor(declarationDescriptor, getAnnotations(), modality, descriptorVisibility, mo124991D(), name, sourceElement, propertyDescriptor, kind, this.f161713F, this.f161714G);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl
    /* renamed from: a1 */
    public void mo125236a1(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m125736r0(22);
        }
        this.f161715H = kotlinType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaCallableMemberDescriptor
    @NotNull
    /* renamed from: m0 */
    public JavaCallableMemberDescriptor mo125722m0(KotlinType kotlinType, @NotNull List<KotlinType> list, @NotNull KotlinType kotlinType2, Pair<CallableDescriptor.UserDataKey<?>, ?> pair) {
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        if (list == null) {
            m125736r0(19);
        }
        if (kotlinType2 == null) {
            m125736r0(20);
        }
        PropertyDescriptor propertyDescriptorMo125214K0 = mo124810a() == this ? null : mo124810a();
        JavaPropertyDescriptor javaPropertyDescriptor = new JavaPropertyDescriptor(mo124658b(), getAnnotations(), mo124663l(), getVisibility(), mo124991D(), getName(), mo124660i(), propertyDescriptorMo125214K0, mo124818h(), this.f161713F, pair);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplMo124956f = mo124956f();
        if (propertyGetterDescriptorImplMo124956f != null) {
            PropertyGetterDescriptorImpl propertyGetterDescriptorImpl2 = new PropertyGetterDescriptorImpl(javaPropertyDescriptor, propertyGetterDescriptorImplMo124956f.getAnnotations(), propertyGetterDescriptorImplMo124956f.mo124663l(), propertyGetterDescriptorImplMo124956f.getVisibility(), propertyGetterDescriptorImplMo124956f.mo124951a0(), propertyGetterDescriptorImplMo124956f.isExternal(), propertyGetterDescriptorImplMo124956f.isInline(), mo124818h(), propertyDescriptorMo125214K0 == null ? null : propertyDescriptorMo125214K0.mo124956f(), propertyGetterDescriptorImplMo124956f.mo124660i());
            propertyGetterDescriptorImpl2.m125217N0(propertyGetterDescriptorImplMo124956f.mo124881A0());
            propertyGetterDescriptorImpl2.m125265Q0(kotlinType2);
            propertyGetterDescriptorImpl = propertyGetterDescriptorImpl2;
        } else {
            propertyGetterDescriptorImpl = null;
        }
        PropertySetterDescriptor propertySetterDescriptorMo124955d = mo124955d();
        if (propertySetterDescriptorMo124955d != null) {
            propertySetterDescriptorImpl = new PropertySetterDescriptorImpl(javaPropertyDescriptor, propertySetterDescriptorMo124955d.getAnnotations(), propertySetterDescriptorMo124955d.mo124663l(), propertySetterDescriptorMo124955d.getVisibility(), propertySetterDescriptorMo124955d.mo124951a0(), propertySetterDescriptorMo124955d.isExternal(), propertySetterDescriptorMo124955d.isInline(), mo124818h(), propertyDescriptorMo125214K0 == null ? null : propertyDescriptorMo125214K0.mo124955d(), propertySetterDescriptorMo124955d.mo124660i());
            propertySetterDescriptorImpl.m125217N0(propertySetterDescriptorImpl.mo124881A0());
            propertySetterDescriptorImpl.m125269R0(propertySetterDescriptorMo124955d.mo124814j().get(0));
        } else {
            propertySetterDescriptorImpl = null;
        }
        javaPropertyDescriptor.m125233W0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, mo124954Q(), mo124953E());
        javaPropertyDescriptor.m125237b1(m125234X0());
        Function0<NullableLazyValue<ConstantValue<?>>> function0 = this.f161385k;
        if (function0 != null) {
            javaPropertyDescriptor.m125311L0(this.f161384j, function0);
        }
        javaPropertyDescriptor.mo124816T(mo124812g());
        javaPropertyDescriptor.m125238c1(kotlinType2, getTypeParameters(), mo124811e0(), kotlinType != null ? DescriptorFactory.m128574i(this, kotlinType, Annotations.f161070o0.m125012b()) : null, C41063f.m123527n());
        return javaPropertyDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: q0 */
    public boolean mo124815q0() {
        return false;
    }
}
