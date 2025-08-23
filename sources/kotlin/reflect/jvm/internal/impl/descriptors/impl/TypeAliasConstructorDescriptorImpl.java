package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ImplicitContextReceiver;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ReceiverValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;
import tu3.C74190i;

/* compiled from: TypeAliasConstructorDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeAliasConstructorDescriptorImpl extends FunctionDescriptorImpl implements TypeAliasConstructorDescriptor {

    /* renamed from: H */
    @NotNull
    public final StorageManager f161367H;

    /* renamed from: I */
    @NotNull
    public final TypeAliasDescriptor f161368I;

    /* renamed from: J */
    @NotNull
    public final NullableLazyValue f161369J;

    /* renamed from: K */
    @NotNull
    public ClassConstructorDescriptor f161370K;

    /* renamed from: M */
    public static final /* synthetic */ KProperty<Object>[] f161366M = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(TypeAliasConstructorDescriptorImpl.class), "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;"))};

    /* renamed from: L */
    @NotNull
    public static final Companion f161365L = new Companion(null);

    /* compiled from: TypeAliasConstructorDescriptor.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final TypeAliasConstructorDescriptor m125288b(@NotNull StorageManager storageManager, @NotNull TypeAliasDescriptor typeAliasDescriptor, @NotNull ClassConstructorDescriptor constructor) {
            ClassConstructorDescriptor classConstructorDescriptorMo124820c;
            List<ReceiverParameterDescriptor> listM123527n;
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            TypeSubstitutor typeSubstitutorM125289c = m125289c(typeAliasDescriptor);
            if (typeSubstitutorM125289c == null || (classConstructorDescriptorMo124820c = constructor.mo124820c(typeSubstitutorM125289c)) == null) {
                return null;
            }
            Annotations annotations = constructor.getAnnotations();
            CallableMemberDescriptor.Kind kindMo124818h = constructor.mo124818h();
            Intrinsics.checkNotNullExpressionValue(kindMo124818h, "getKind(...)");
            SourceElement sourceElementMo124660i = typeAliasDescriptor.mo124660i();
            Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
            TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = new TypeAliasConstructorDescriptorImpl(storageManager, typeAliasDescriptor, classConstructorDescriptorMo124820c, null, annotations, kindMo124818h, sourceElementMo124660i, null);
            List<ValueParameterDescriptor> listM125111O0 = FunctionDescriptorImpl.m125111O0(typeAliasConstructorDescriptorImpl, constructor.mo124814j(), typeSubstitutorM125289c);
            if (listM125111O0 == null) {
                return null;
            }
            SimpleType simpleTypeM129514c = FlexibleTypesKt.m129514c(classConstructorDescriptorMo124820c.getReturnType().mo129532P0());
            SimpleType simpleTypeMo124825t = typeAliasDescriptor.mo124825t();
            Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
            SimpleType simpleTypeM129572j = SpecialTypesKt.m129572j(simpleTypeM129514c, simpleTypeMo124825t);
            ReceiverParameterDescriptor receiverParameterDescriptorMo124811e0 = constructor.mo124811e0();
            ReceiverParameterDescriptor receiverParameterDescriptorM128574i = receiverParameterDescriptorMo124811e0 != null ? DescriptorFactory.m128574i(typeAliasConstructorDescriptorImpl, typeSubstitutorM125289c.m129689n(receiverParameterDescriptorMo124811e0.getType(), Variance.f163859h), Annotations.f161070o0.m125012b()) : null;
            ClassDescriptor classDescriptorMo124970m = typeAliasDescriptor.mo124970m();
            if (classDescriptorMo124970m != null) {
                List<ReceiverParameterDescriptor> listMo124808D0 = constructor.mo124808D0();
                Intrinsics.checkNotNullExpressionValue(listMo124808D0, "getContextReceiverParameters(...)");
                List<ReceiverParameterDescriptor> list = listMo124808D0;
                listM123527n = new ArrayList<>(C41064g.m123540y(list, 10));
                int i14 = 0;
                for (Object obj : list) {
                    int i15 = i14 + 1;
                    if (i14 < 0) {
                        C41063f.m123537x();
                    }
                    ReceiverParameterDescriptor receiverParameterDescriptor = (ReceiverParameterDescriptor) obj;
                    KotlinType kotlinTypeM129689n = typeSubstitutorM125289c.m129689n(receiverParameterDescriptor.getType(), Variance.f163859h);
                    ReceiverValue value = receiverParameterDescriptor.getValue();
                    Intrinsics.m123813h(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listM123527n.add(DescriptorFactory.m128568c(classDescriptorMo124970m, kotlinTypeM129689n, ((ImplicitContextReceiver) value).mo129004a(), Annotations.f161070o0.m125012b(), i14));
                    i14 = i15;
                }
            } else {
                listM123527n = C41063f.m123527n();
            }
            typeAliasConstructorDescriptorImpl.mo125117R0(receiverParameterDescriptorM128574i, null, listM123527n, typeAliasDescriptor.mo124670u(), listM125111O0, simpleTypeM129572j, Modality.f161004e, typeAliasDescriptor.getVisibility());
            return typeAliasConstructorDescriptorImpl;
        }

        /* renamed from: c */
        public final TypeSubstitutor m125289c(TypeAliasDescriptor typeAliasDescriptor) {
            if (typeAliasDescriptor.mo124970m() == null) {
                return null;
            }
            return TypeSubstitutor.m129680f(typeAliasDescriptor.mo124969b0());
        }

        private Companion() {
        }
    }

    public /* synthetic */ TypeAliasConstructorDescriptorImpl(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations annotations, CallableMemberDescriptor.Kind kind, SourceElement sourceElement, DefaultConstructorMarker defaultConstructorMarker) {
        this(storageManager, typeAliasDescriptor, classConstructorDescriptor, typeAliasConstructorDescriptor, annotations, kind, sourceElement);
    }

    /* renamed from: r1 */
    public static final TypeAliasConstructorDescriptorImpl m125280r1(TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl, ClassConstructorDescriptor classConstructorDescriptor) {
        StorageManager storageManager = typeAliasConstructorDescriptorImpl.f161367H;
        TypeAliasDescriptor typeAliasDescriptorM125285p1 = typeAliasConstructorDescriptorImpl.m125285p1();
        Annotations annotations = classConstructorDescriptor.getAnnotations();
        CallableMemberDescriptor.Kind kindMo124818h = classConstructorDescriptor.mo124818h();
        Intrinsics.checkNotNullExpressionValue(kindMo124818h, "getKind(...)");
        SourceElement sourceElementMo124660i = typeAliasConstructorDescriptorImpl.m125285p1().mo124660i();
        Intrinsics.checkNotNullExpressionValue(sourceElementMo124660i, "getSource(...)");
        TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl2 = new TypeAliasConstructorDescriptorImpl(storageManager, typeAliasDescriptorM125285p1, classConstructorDescriptor, typeAliasConstructorDescriptorImpl, annotations, kindMo124818h, sourceElementMo124660i);
        TypeSubstitutor typeSubstitutorM125289c = f161365L.m125289c(typeAliasConstructorDescriptorImpl.m125285p1());
        if (typeSubstitutorM125289c == null) {
            return null;
        }
        ReceiverParameterDescriptor receiverParameterDescriptorMo124811e0 = classConstructorDescriptor.mo124811e0();
        ReceiverParameterDescriptor receiverParameterDescriptorMo124820c = receiverParameterDescriptorMo124811e0 != null ? receiverParameterDescriptorMo124811e0.mo124820c(typeSubstitutorM125289c) : null;
        List<ReceiverParameterDescriptor> listMo124808D0 = classConstructorDescriptor.mo124808D0();
        Intrinsics.checkNotNullExpressionValue(listMo124808D0, "getContextReceiverParameters(...)");
        List<ReceiverParameterDescriptor> list = listMo124808D0;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ReceiverParameterDescriptor) it.next()).mo124820c(typeSubstitutorM125289c));
        }
        typeAliasConstructorDescriptorImpl2.mo125117R0(null, receiverParameterDescriptorMo124820c, arrayList, typeAliasConstructorDescriptorImpl.m125285p1().mo124670u(), typeAliasConstructorDescriptorImpl.mo124814j(), typeAliasConstructorDescriptorImpl.getReturnType(), Modality.f161004e, typeAliasConstructorDescriptorImpl.m125285p1().getVisibility());
        return typeAliasConstructorDescriptorImpl2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptor
    @NotNull
    /* renamed from: G */
    public ClassConstructorDescriptor mo125278G() {
        return this.f161370K;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    @NotNull
    /* renamed from: L */
    public ClassDescriptor mo124831L() {
        ClassDescriptor classDescriptorMo124831L = mo125278G().mo124831L();
        Intrinsics.checkNotNullExpressionValue(classDescriptorMo124831L, "getConstructedClass(...)");
        return classDescriptorMo124831L;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor
    @NotNull
    public KotlinType getReturnType() {
        KotlinType returnType = super.getReturnType();
        Intrinsics.m123812g(returnType);
        return returnType;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
    @NotNull
    /* renamed from: l1, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo124817g0(@NotNull DeclarationDescriptor newOwner, @NotNull Modality modality, @NotNull DescriptorVisibility visibility, @NotNull CallableMemberDescriptor.Kind kind, boolean z14) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        FunctionDescriptor functionDescriptorBuild = mo124884n().mo124902r(newOwner).mo124901q(modality).mo124900p(visibility).mo124903s(kind).mo124894j(z14).build();
        Intrinsics.m123813h(functionDescriptorBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorBuild;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl
    @NotNull
    /* renamed from: m1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptorImpl mo124683L0(@NotNull DeclarationDescriptor newOwner, FunctionDescriptor functionDescriptor, @NotNull CallableMemberDescriptor.Kind kind, Name name, @NotNull Annotations annotations, @NotNull SourceElement source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        CallableMemberDescriptor.Kind kind2 = CallableMemberDescriptor.Kind.DECLARATION;
        if (kind != kind2) {
            CallableMemberDescriptor.Kind kind3 = CallableMemberDescriptor.Kind.SYNTHESIZED;
        }
        return new TypeAliasConstructorDescriptorImpl(this.f161367H, m125285p1(), mo125278G(), this, annotations, kind2, source);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: n1, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo124658b() {
        return m125285p1();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor
    /* renamed from: o0 */
    public boolean mo124832o0() {
        return mo125278G().mo124832o0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorNonRootImpl, kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: o1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo124810a() {
        FunctionDescriptor functionDescriptorMo124810a = super.mo124810a();
        Intrinsics.m123813h(functionDescriptorMo124810a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (TypeAliasConstructorDescriptor) functionDescriptorMo124810a;
    }

    @NotNull
    /* renamed from: p1 */
    public TypeAliasDescriptor m125285p1() {
        return this.f161368I;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl, kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    /* renamed from: q1, reason: merged with bridge method [inline-methods] */
    public TypeAliasConstructorDescriptor mo124820c(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        FunctionDescriptor functionDescriptorMo124820c = super.mo124820c(substitutor);
        Intrinsics.m123813h(functionDescriptorMo124820c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl = (TypeAliasConstructorDescriptorImpl) functionDescriptorMo124820c;
        TypeSubstitutor typeSubstitutorM129680f = TypeSubstitutor.m129680f(typeAliasConstructorDescriptorImpl.getReturnType());
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorM129680f, "create(...)");
        ClassConstructorDescriptor classConstructorDescriptorMo124820c = mo125278G().mo124810a().mo124820c(typeSubstitutorM129680f);
        if (classConstructorDescriptorMo124820c == null) {
            return null;
        }
        typeAliasConstructorDescriptorImpl.f161370K = classConstructorDescriptorMo124820c;
        return typeAliasConstructorDescriptorImpl;
    }

    public TypeAliasConstructorDescriptorImpl(StorageManager storageManager, TypeAliasDescriptor typeAliasDescriptor, ClassConstructorDescriptor classConstructorDescriptor, TypeAliasConstructorDescriptor typeAliasConstructorDescriptor, Annotations annotations, CallableMemberDescriptor.Kind kind, SourceElement sourceElement) {
        super(typeAliasDescriptor, typeAliasConstructorDescriptor, annotations, SpecialNames.f162881j, kind, sourceElement);
        this.f161367H = storageManager;
        this.f161368I = typeAliasDescriptor;
        m125121V0(m125285p1().mo124662k0());
        this.f161369J = storageManager.mo129361g(new C74190i(this, classConstructorDescriptor));
        this.f161370K = classConstructorDescriptor;
    }
}
