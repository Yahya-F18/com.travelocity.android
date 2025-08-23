package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes11.dex */
public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {

    /* renamed from: A */
    public PropertyGetterDescriptorImpl f161324A;

    /* renamed from: B */
    public PropertySetterDescriptor f161325B;

    /* renamed from: C */
    public boolean f161326C;

    /* renamed from: D */
    public FieldDescriptor f161327D;

    /* renamed from: E */
    public FieldDescriptor f161328E;

    /* renamed from: l */
    public final Modality f161329l;

    /* renamed from: m */
    public DescriptorVisibility f161330m;

    /* renamed from: n */
    public Collection<? extends PropertyDescriptor> f161331n;

    /* renamed from: o */
    public final PropertyDescriptor f161332o;

    /* renamed from: p */
    public final CallableMemberDescriptor.Kind f161333p;

    /* renamed from: q */
    public final boolean f161334q;

    /* renamed from: r */
    public final boolean f161335r;

    /* renamed from: s */
    public final boolean f161336s;

    /* renamed from: t */
    public final boolean f161337t;

    /* renamed from: u */
    public final boolean f161338u;

    /* renamed from: v */
    public final boolean f161339v;

    /* renamed from: w */
    public List<ReceiverParameterDescriptor> f161340w;

    /* renamed from: x */
    public ReceiverParameterDescriptor f161341x;

    /* renamed from: y */
    public ReceiverParameterDescriptor f161342y;

    /* renamed from: z */
    public List<TypeParameterDescriptor> f161343z;

    public class CopyConfiguration {

        /* renamed from: a */
        public DeclarationDescriptor f161344a;

        /* renamed from: b */
        public Modality f161345b;

        /* renamed from: c */
        public DescriptorVisibility f161346c;

        /* renamed from: f */
        public CallableMemberDescriptor.Kind f161349f;

        /* renamed from: i */
        public ReceiverParameterDescriptor f161352i;

        /* renamed from: k */
        public Name f161354k;

        /* renamed from: l */
        public KotlinType f161355l;

        /* renamed from: d */
        public PropertyDescriptor f161347d = null;

        /* renamed from: e */
        public boolean f161348e = false;

        /* renamed from: g */
        public TypeSubstitution f161350g = TypeSubstitution.f163841b;

        /* renamed from: h */
        public boolean f161351h = true;

        /* renamed from: j */
        public List<TypeParameterDescriptor> f161353j = null;

        public CopyConfiguration() {
            this.f161344a = PropertyDescriptorImpl.this.mo124658b();
            this.f161345b = PropertyDescriptorImpl.this.mo124663l();
            this.f161346c = PropertyDescriptorImpl.this.getVisibility();
            this.f161349f = PropertyDescriptorImpl.this.mo124818h();
            this.f161352i = PropertyDescriptorImpl.this.f161341x;
            this.f161354k = PropertyDescriptorImpl.this.getName();
            this.f161355l = PropertyDescriptorImpl.this.getType();
        }

        /* renamed from: a */
        public static /* synthetic */ void m125240a(int i14) {
            String str = (i14 == 1 || i14 == 2 || i14 == 3 || i14 == 5 || i14 == 7 || i14 == 9 || i14 == 11 || i14 == 19 || i14 == 13 || i14 == 14 || i14 == 16 || i14 == 17) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i14 == 1 || i14 == 2 || i14 == 3 || i14 == 5 || i14 == 7 || i14 == 9 || i14 == 11 || i14 == 19 || i14 == 13 || i14 == 14 || i14 == 16 || i14 == 17) ? 2 : 3];
            switch (i14) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
                    break;
                case 4:
                    objArr[0] = "type";
                    break;
                case 6:
                    objArr[0] = "modality";
                    break;
                case 8:
                    objArr[0] = "visibility";
                    break;
                case 10:
                    objArr[0] = "kind";
                    break;
                case 12:
                    objArr[0] = "typeParameters";
                    break;
                case 15:
                    objArr[0] = "substitution";
                    break;
                case 18:
                    objArr[0] = "name";
                    break;
                default:
                    objArr[0] = "owner";
                    break;
            }
            if (i14 == 1) {
                objArr[1] = "setOwner";
            } else if (i14 == 2) {
                objArr[1] = "setOriginal";
            } else if (i14 == 3) {
                objArr[1] = "setPreserveSourceElement";
            } else if (i14 == 5) {
                objArr[1] = "setReturnType";
            } else if (i14 == 7) {
                objArr[1] = "setModality";
            } else if (i14 == 9) {
                objArr[1] = "setVisibility";
            } else if (i14 == 11) {
                objArr[1] = "setKind";
            } else if (i14 == 19) {
                objArr[1] = "setName";
            } else if (i14 == 13) {
                objArr[1] = "setTypeParameters";
            } else if (i14 == 14) {
                objArr[1] = "setDispatchReceiverParameter";
            } else if (i14 == 16) {
                objArr[1] = "setSubstitution";
            } else if (i14 != 17) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/descriptors/impl/PropertyDescriptorImpl$CopyConfiguration";
            } else {
                objArr[1] = "setCopyOverrides";
            }
            switch (i14) {
                case 1:
                case 2:
                case 3:
                case 5:
                case 7:
                case 9:
                case 11:
                case 13:
                case 14:
                case 16:
                case 17:
                case 19:
                    break;
                case 4:
                    objArr[2] = "setReturnType";
                    break;
                case 6:
                    objArr[2] = "setModality";
                    break;
                case 8:
                    objArr[2] = "setVisibility";
                    break;
                case 10:
                    objArr[2] = "setKind";
                    break;
                case 12:
                    objArr[2] = "setTypeParameters";
                    break;
                case 15:
                    objArr[2] = "setSubstitution";
                    break;
                case 18:
                    objArr[2] = "setName";
                    break;
                default:
                    objArr[2] = "setOwner";
                    break;
            }
            String str2 = String.format(str, objArr);
            if (i14 != 1 && i14 != 2 && i14 != 3 && i14 != 5 && i14 != 7 && i14 != 9 && i14 != 11 && i14 != 19 && i14 != 13 && i14 != 14 && i14 != 16 && i14 != 17) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* renamed from: n */
        public PropertyDescriptor m125253n() {
            return PropertyDescriptorImpl.this.m125229R0(this);
        }

        /* renamed from: o */
        public PropertyGetterDescriptor m125254o() {
            PropertyDescriptor propertyDescriptor = this.f161347d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.mo124956f();
        }

        /* renamed from: p */
        public PropertySetterDescriptor m125255p() {
            PropertyDescriptor propertyDescriptor = this.f161347d;
            if (propertyDescriptor == null) {
                return null;
            }
            return propertyDescriptor.mo124955d();
        }

        @NotNull
        /* renamed from: q */
        public CopyConfiguration m125256q(boolean z14) {
            this.f161351h = z14;
            return this;
        }

        @NotNull
        /* renamed from: r */
        public CopyConfiguration m125257r(@NotNull CallableMemberDescriptor.Kind kind) {
            if (kind == null) {
                m125240a(10);
            }
            this.f161349f = kind;
            return this;
        }

        @NotNull
        /* renamed from: s */
        public CopyConfiguration m125258s(@NotNull Modality modality) {
            if (modality == null) {
                m125240a(6);
            }
            this.f161345b = modality;
            return this;
        }

        @NotNull
        /* renamed from: t */
        public CopyConfiguration m125259t(CallableMemberDescriptor callableMemberDescriptor) {
            this.f161347d = (PropertyDescriptor) callableMemberDescriptor;
            return this;
        }

        @NotNull
        /* renamed from: u */
        public CopyConfiguration m125260u(@NotNull DeclarationDescriptor declarationDescriptor) {
            if (declarationDescriptor == null) {
                m125240a(0);
            }
            this.f161344a = declarationDescriptor;
            return this;
        }

        @NotNull
        /* renamed from: v */
        public CopyConfiguration m125261v(@NotNull TypeSubstitution typeSubstitution) {
            if (typeSubstitution == null) {
                m125240a(15);
            }
            this.f161350g = typeSubstitution;
            return this;
        }

        @NotNull
        /* renamed from: w */
        public CopyConfiguration m125262w(@NotNull DescriptorVisibility descriptorVisibility) {
            if (descriptorVisibility == null) {
                m125240a(8);
            }
            this.f161346c = descriptorVisibility;
            return this;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PropertyDescriptorImpl(@NotNull DeclarationDescriptor declarationDescriptor, PropertyDescriptor propertyDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, boolean z14, @NotNull Name name, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        super(declarationDescriptor, annotations, name, null, z14, sourceElement);
        if (declarationDescriptor == null) {
            m125225r0(0);
        }
        if (annotations == null) {
            m125225r0(1);
        }
        if (modality == null) {
            m125225r0(2);
        }
        if (descriptorVisibility == null) {
            m125225r0(3);
        }
        if (name == null) {
            m125225r0(4);
        }
        if (kind == null) {
            m125225r0(5);
        }
        if (sourceElement == null) {
            m125225r0(6);
        }
        this.f161331n = null;
        this.f161340w = Collections.EMPTY_LIST;
        this.f161329l = modality;
        this.f161330m = descriptorVisibility;
        this.f161332o = propertyDescriptor == null ? this : propertyDescriptor;
        this.f161333p = kind;
        this.f161334q = z15;
        this.f161335r = z16;
        this.f161336s = z17;
        this.f161337t = z18;
        this.f161338u = z19;
        this.f161339v = z24;
    }

    @NotNull
    /* renamed from: P0 */
    public static PropertyDescriptorImpl m125220P0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Annotations annotations, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, boolean z14, @NotNull Name name, @NotNull CallableMemberDescriptor.Kind kind, @NotNull SourceElement sourceElement, boolean z15, boolean z16, boolean z17, boolean z18, boolean z19, boolean z24) {
        if (declarationDescriptor == null) {
            m125225r0(7);
        }
        if (annotations == null) {
            m125225r0(8);
        }
        if (modality == null) {
            m125225r0(9);
        }
        if (descriptorVisibility == null) {
            m125225r0(10);
        }
        if (name == null) {
            m125225r0(11);
        }
        if (kind == null) {
            m125225r0(12);
        }
        if (sourceElement == null) {
            m125225r0(13);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, null, annotations, modality, descriptorVisibility, z14, name, kind, sourceElement, z15, z16, z17, z18, z19, z24);
    }

    /* renamed from: U0 */
    public static FunctionDescriptor m125221U0(@NotNull TypeSubstitutor typeSubstitutor, @NotNull PropertyAccessorDescriptor propertyAccessorDescriptor) {
        if (typeSubstitutor == null) {
            m125225r0(30);
        }
        if (propertyAccessorDescriptor == null) {
            m125225r0(31);
        }
        if (propertyAccessorDescriptor.mo124881A0() != null) {
            return propertyAccessorDescriptor.mo124881A0().mo124820c(typeSubstitutor);
        }
        return null;
    }

    /* renamed from: Z0 */
    public static DescriptorVisibility m125222Z0(DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind) {
        return (kind == CallableMemberDescriptor.Kind.FAKE_OVERRIDE && DescriptorVisibilities.m124857g(descriptorVisibility.mo124846f())) ? DescriptorVisibilities.f160988h : descriptorVisibility;
    }

    /* renamed from: e1 */
    public static ReceiverParameterDescriptor m125223e1(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeM129690p = typeSubstitutor.m129690p(receiverParameterDescriptor.getType(), Variance.f163860i);
        if (kotlinTypeM129690p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ContextReceiver(propertyDescriptor, kotlinTypeM129690p, ((ImplicitContextReceiver) receiverParameterDescriptor.getValue()).mo129004a(), receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* renamed from: f1 */
    public static ReceiverParameterDescriptor m125224f1(TypeSubstitutor typeSubstitutor, PropertyDescriptor propertyDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor) {
        KotlinType kotlinTypeM129690p = typeSubstitutor.m129690p(receiverParameterDescriptor.getType(), Variance.f163860i);
        if (kotlinTypeM129690p == null) {
            return null;
        }
        return new ReceiverParameterDescriptorImpl(propertyDescriptor, new ExtensionReceiver(propertyDescriptor, kotlinTypeM129690p, receiverParameterDescriptor.getValue()), receiverParameterDescriptor.getAnnotations());
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x002c  */
    /* renamed from: r0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static /* synthetic */ void m125225r0(int r11) {
        /*
            Method dump skipped, instructions count: 538
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl.m125225r0(int):void");
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: D0 */
    public List<ReceiverParameterDescriptor> mo124808D0() {
        List<ReceiverParameterDescriptor> list = this.f161340w;
        if (list == null) {
            m125225r0(22);
        }
        return list;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: E */
    public FieldDescriptor mo124953E() {
        return this.f161328E;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: E0 */
    public boolean mo124992E0() {
        return this.f161334q;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor
    /* renamed from: K */
    public boolean mo124993K() {
        return this.f161335r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: O0, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor mo124817g0(DeclarationDescriptor declarationDescriptor, Modality modality, DescriptorVisibility descriptorVisibility, CallableMemberDescriptor.Kind kind, boolean z14) {
        PropertyDescriptor propertyDescriptorM125253n = m125235Y0().m125260u(declarationDescriptor).m125259t(null).m125258s(modality).m125262w(descriptorVisibility).m125257r(kind).m125256q(z14).m125253n();
        if (propertyDescriptorM125253n == null) {
            m125225r0(42);
        }
        return propertyDescriptorM125253n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: P */
    public <V> V mo124809P(CallableDescriptor.UserDataKey<V> userDataKey) {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: Q */
    public FieldDescriptor mo124954Q() {
        return this.f161327D;
    }

    @NotNull
    /* renamed from: Q0 */
    public PropertyDescriptorImpl mo125228Q0(@NotNull DeclarationDescriptor declarationDescriptor, @NotNull Modality modality, @NotNull DescriptorVisibility descriptorVisibility, PropertyDescriptor propertyDescriptor, @NotNull CallableMemberDescriptor.Kind kind, @NotNull Name name, @NotNull SourceElement sourceElement) {
        if (declarationDescriptor == null) {
            m125225r0(32);
        }
        if (modality == null) {
            m125225r0(33);
        }
        if (descriptorVisibility == null) {
            m125225r0(34);
        }
        if (kind == null) {
            m125225r0(35);
        }
        if (name == null) {
            m125225r0(36);
        }
        if (sourceElement == null) {
            m125225r0(37);
        }
        return new PropertyDescriptorImpl(declarationDescriptor, propertyDescriptor, getAnnotations(), modality, descriptorVisibility, mo124991D(), name, kind, sourceElement, mo124992E0(), mo124993K(), mo124669t0(), mo124662k0(), isExternal(), mo124995Z());
    }

    /* renamed from: R0 */
    public PropertyDescriptor m125229R0(@NotNull CopyConfiguration copyConfiguration) {
        ReceiverParameterDescriptor receiverParameterDescriptor;
        Function0<NullableLazyValue<ConstantValue<?>>> function0;
        if (copyConfiguration == null) {
            m125225r0(29);
        }
        PropertyDescriptorImpl propertyDescriptorImplMo125228Q0 = mo125228Q0(copyConfiguration.f161344a, copyConfiguration.f161345b, copyConfiguration.f161346c, copyConfiguration.f161347d, copyConfiguration.f161349f, copyConfiguration.f161354k, m125231T0(copyConfiguration.f161348e, copyConfiguration.f161347d));
        List<TypeParameterDescriptor> typeParameters = copyConfiguration.f161353j == null ? getTypeParameters() : copyConfiguration.f161353j;
        ArrayList arrayList = new ArrayList(typeParameters.size());
        TypeSubstitutor typeSubstitutorM129494b = DescriptorSubstitutor.m129494b(typeParameters, copyConfiguration.f161350g, propertyDescriptorImplMo125228Q0, arrayList);
        KotlinType kotlinType = copyConfiguration.f161355l;
        KotlinType kotlinTypeM129690p = typeSubstitutorM129494b.m129690p(kotlinType, Variance.f163861j);
        if (kotlinTypeM129690p == null) {
            return null;
        }
        KotlinType kotlinTypeM129690p2 = typeSubstitutorM129494b.m129690p(kotlinType, Variance.f163860i);
        if (kotlinTypeM129690p2 != null) {
            propertyDescriptorImplMo125228Q0.mo125236a1(kotlinTypeM129690p2);
        }
        ReceiverParameterDescriptor receiverParameterDescriptor2 = copyConfiguration.f161352i;
        if (receiverParameterDescriptor2 != null) {
            ReceiverParameterDescriptor receiverParameterDescriptorMo124820c = receiverParameterDescriptor2.mo124820c(typeSubstitutorM129494b);
            if (receiverParameterDescriptorMo124820c == null) {
                return null;
            }
            receiverParameterDescriptor = receiverParameterDescriptorMo124820c;
        } else {
            receiverParameterDescriptor = null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptor3 = this.f161342y;
        ReceiverParameterDescriptor receiverParameterDescriptorM125224f1 = receiverParameterDescriptor3 != null ? m125224f1(typeSubstitutorM129494b, propertyDescriptorImplMo125228Q0, receiverParameterDescriptor3) : null;
        ArrayList arrayList2 = new ArrayList();
        Iterator<ReceiverParameterDescriptor> it = this.f161340w.iterator();
        while (it.hasNext()) {
            ReceiverParameterDescriptor receiverParameterDescriptorM125223e1 = m125223e1(typeSubstitutorM129494b, propertyDescriptorImplMo125228Q0, it.next());
            if (receiverParameterDescriptorM125223e1 != null) {
                arrayList2.add(receiverParameterDescriptorM125223e1);
            }
        }
        propertyDescriptorImplMo125228Q0.m125238c1(kotlinTypeM129690p, arrayList, receiverParameterDescriptor, receiverParameterDescriptorM125224f1, arrayList2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f161324A == null ? null : new PropertyGetterDescriptorImpl(propertyDescriptorImplMo125228Q0, this.f161324A.getAnnotations(), copyConfiguration.f161345b, m125222Z0(this.f161324A.getVisibility(), copyConfiguration.f161349f), this.f161324A.mo124951a0(), this.f161324A.isExternal(), this.f161324A.isInline(), copyConfiguration.f161349f, copyConfiguration.m125254o(), SourceElement.f161032a);
        if (propertyGetterDescriptorImpl != null) {
            KotlinType returnType = this.f161324A.getReturnType();
            propertyGetterDescriptorImpl.m125217N0(m125221U0(typeSubstitutorM129494b, this.f161324A));
            propertyGetterDescriptorImpl.m125265Q0(returnType != null ? typeSubstitutorM129494b.m129690p(returnType, Variance.f163861j) : null);
        }
        PropertySetterDescriptorImpl propertySetterDescriptorImpl = this.f161325B == null ? null : new PropertySetterDescriptorImpl(propertyDescriptorImplMo125228Q0, this.f161325B.getAnnotations(), copyConfiguration.f161345b, m125222Z0(this.f161325B.getVisibility(), copyConfiguration.f161349f), this.f161325B.mo124951a0(), this.f161325B.isExternal(), this.f161325B.isInline(), copyConfiguration.f161349f, copyConfiguration.m125255p(), SourceElement.f161032a);
        if (propertySetterDescriptorImpl != null) {
            List<ValueParameterDescriptor> listM125112P0 = FunctionDescriptorImpl.m125112P0(propertySetterDescriptorImpl, this.f161325B.mo124814j(), typeSubstitutorM129494b, false, false, null);
            if (listM125112P0 == null) {
                propertyDescriptorImplMo125228Q0.m125237b1(true);
                listM125112P0 = Collections.singletonList(PropertySetterDescriptorImpl.m125266P0(propertySetterDescriptorImpl, DescriptorUtilsKt.m128883m(copyConfiguration.f161344a).m124555H(), this.f161325B.mo124814j().get(0).getAnnotations()));
            }
            if (listM125112P0.size() != 1) {
                throw new IllegalStateException();
            }
            propertySetterDescriptorImpl.m125217N0(m125221U0(typeSubstitutorM129494b, this.f161325B));
            propertySetterDescriptorImpl.m125269R0(listM125112P0.get(0));
        }
        FieldDescriptor fieldDescriptor = this.f161327D;
        FieldDescriptorImpl fieldDescriptorImpl = fieldDescriptor == null ? null : new FieldDescriptorImpl(fieldDescriptor.getAnnotations(), propertyDescriptorImplMo125228Q0);
        FieldDescriptor fieldDescriptor2 = this.f161328E;
        propertyDescriptorImplMo125228Q0.m125233W0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, fieldDescriptorImpl, fieldDescriptor2 == null ? null : new FieldDescriptorImpl(fieldDescriptor2.getAnnotations(), propertyDescriptorImplMo125228Q0));
        if (copyConfiguration.f161351h) {
            SmartSet smartSetM130064j = SmartSet.m130064j();
            Iterator<? extends PropertyDescriptor> it4 = mo124812g().iterator();
            while (it4.hasNext()) {
                smartSetM130064j.add(it4.next().mo124820c(typeSubstitutorM129494b));
            }
            propertyDescriptorImplMo125228Q0.mo124816T(smartSetM130064j);
        }
        if (mo124993K() && (function0 = this.f161385k) != null) {
            propertyDescriptorImplMo125228Q0.m125311L0(this.f161384j, function0);
        }
        return propertyDescriptorImplMo125228Q0;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: S0, reason: merged with bridge method [inline-methods] */
    public PropertyGetterDescriptorImpl mo124956f() {
        return this.f161324A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    /* renamed from: T */
    public void mo124816T(@NotNull Collection<? extends CallableMemberDescriptor> collection) {
        if (collection == 0) {
            m125225r0(40);
        }
        this.f161331n = collection;
    }

    @NotNull
    /* renamed from: T0 */
    public final SourceElement m125231T0(boolean z14, PropertyDescriptor propertyDescriptor) {
        SourceElement sourceElementMo124660i;
        if (z14) {
            if (propertyDescriptor == null) {
                propertyDescriptor = mo124810a();
            }
            sourceElementMo124660i = propertyDescriptor.mo124660i();
        } else {
            sourceElementMo124660i = SourceElement.f161032a;
        }
        if (sourceElementMo124660i == null) {
            m125225r0(28);
        }
        return sourceElementMo124660i;
    }

    /* renamed from: V0 */
    public void m125232V0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor) {
        m125233W0(propertyGetterDescriptorImpl, propertySetterDescriptor, null, null);
    }

    /* renamed from: W0 */
    public void m125233W0(PropertyGetterDescriptorImpl propertyGetterDescriptorImpl, PropertySetterDescriptor propertySetterDescriptor, FieldDescriptor fieldDescriptor, FieldDescriptor fieldDescriptor2) {
        this.f161324A = propertyGetterDescriptorImpl;
        this.f161325B = propertySetterDescriptor;
        this.f161327D = fieldDescriptor;
        this.f161328E = fieldDescriptor2;
    }

    /* renamed from: X0 */
    public boolean m125234X0() {
        return this.f161326C;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return declarationDescriptorVisitor.mo124051c(this, d14);
    }

    @NotNull
    /* renamed from: Y0 */
    public CopyConfiguration m125235Y0() {
        return new CopyConfiguration();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptorWithAccessors
    /* renamed from: Z */
    public boolean mo124995Z() {
        return this.f161339v;
    }

    /* renamed from: a1 */
    public void mo125236a1(@NotNull KotlinType kotlinType) {
        if (kotlinType == null) {
            m125225r0(14);
        }
    }

    /* renamed from: b1 */
    public void m125237b1(boolean z14) {
        this.f161326C = z14;
    }

    /* renamed from: c1 */
    public void m125238c1(@NotNull KotlinType kotlinType, @NotNull List<? extends TypeParameterDescriptor> list, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, @NotNull List<ReceiverParameterDescriptor> list2) {
        if (kotlinType == null) {
            m125225r0(17);
        }
        if (list == null) {
            m125225r0(18);
        }
        if (list2 == null) {
            m125225r0(19);
        }
        m125309K0(kotlinType);
        this.f161343z = new ArrayList(list);
        this.f161342y = receiverParameterDescriptor2;
        this.f161341x = receiverParameterDescriptor;
        this.f161340w = list2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    /* renamed from: d */
    public PropertySetterDescriptor mo124955d() {
        return this.f161325B;
    }

    /* renamed from: d1 */
    public void m125239d1(@NotNull DescriptorVisibility descriptorVisibility) {
        if (descriptorVisibility == null) {
            m125225r0(20);
        }
        this.f161330m = descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: e0 */
    public ReceiverParameterDescriptor mo124811e0() {
        return this.f161341x;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    /* renamed from: g */
    public Collection<? extends PropertyDescriptor> mo124812g() {
        Collection<? extends PropertyDescriptor> collection = this.f161331n;
        if (collection == null) {
            collection = Collections.EMPTY_LIST;
        }
        if (collection == null) {
            m125225r0(41);
        }
        return collection;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    public KotlinType getReturnType() {
        KotlinType type = getType();
        if (type == null) {
            m125225r0(23);
        }
        return type;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    public List<TypeParameterDescriptor> getTypeParameters() {
        List<TypeParameterDescriptor> list = this.f161343z;
        if (list != null) {
            return list;
        }
        throw new IllegalStateException("typeParameters == null for " + this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        DescriptorVisibility descriptorVisibility = this.f161330m;
        if (descriptorVisibility == null) {
            m125225r0(25);
        }
        return descriptorVisibility;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: h */
    public CallableMemberDescriptor.Kind mo124818h() {
        CallableMemberDescriptor.Kind kind = this.f161333p;
        if (kind == null) {
            m125225r0(39);
        }
        return kind;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    /* renamed from: h0 */
    public ReceiverParameterDescriptor mo124813h0() {
        return this.f161342y;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        return this.f161338u;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return this.f161337t;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        Modality modality = this.f161329l;
        if (modality == null) {
            m125225r0(24);
        }
        return modality;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        return this.f161336s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor
    @NotNull
    /* renamed from: w */
    public List<PropertyAccessorDescriptor> mo124957w() {
        ArrayList arrayList = new ArrayList(2);
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl = this.f161324A;
        if (propertyGetterDescriptorImpl != null) {
            arrayList.add(propertyGetterDescriptorImpl);
        }
        PropertySetterDescriptor propertySetterDescriptor = this.f161325B;
        if (propertySetterDescriptor != null) {
            arrayList.add(propertySetterDescriptor);
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: c */
    public PropertyDescriptor mo124820c(@NotNull TypeSubstitutor typeSubstitutor) {
        if (typeSubstitutor == null) {
            m125225r0(27);
        }
        return typeSubstitutor.m129687k() ? this : m125235Y0().m125261v(typeSubstitutor.m129686j()).m125259t(mo124810a()).m125253n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor] */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.VariableDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyDescriptor mo124810a() {
        PropertyDescriptor propertyDescriptor = this.f161332o;
        ?? Mo125214K0 = this;
        if (propertyDescriptor != this) {
            Mo125214K0 = propertyDescriptor.mo124810a();
        }
        if (Mo125214K0 == 0) {
            m125225r0(38);
        }
        return Mo125214K0;
    }
}
