package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.builtins.FunctionTypesKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionForAbsentTypeParameter;
import kotlin.reflect.jvm.internal.impl.types.StarProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributeTranslator;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import lv3.C45461m;
import lv3.C45462n;
import lv3.C45463o;
import lv3.C45464p;
import lv3.C45465q;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeDeserializer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeDeserializer {

    /* renamed from: a */
    @NotNull
    public final DeserializationContext f163578a;

    /* renamed from: b */
    public final TypeDeserializer f163579b;

    /* renamed from: c */
    @NotNull
    public final String f163580c;

    /* renamed from: d */
    @NotNull
    public final String f163581d;

    /* renamed from: e */
    @NotNull
    public final Function1<Integer, ClassifierDescriptor> f163582e;

    /* renamed from: f */
    @NotNull
    public final Function1<Integer, ClassifierDescriptor> f163583f;

    /* renamed from: g */
    @NotNull
    public final Map<Integer, TypeParameterDescriptor> f163584g;

    public TypeDeserializer(@NotNull DeserializationContext c14, TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull String debugName, @NotNull String containerPresentableName) {
        Map<Integer, TypeParameterDescriptor> linkedHashMap;
        Intrinsics.checkNotNullParameter(c14, "c");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(containerPresentableName, "containerPresentableName");
        this.f163578a = c14;
        this.f163579b = typeDeserializer;
        this.f163580c = debugName;
        this.f163581d = containerPresentableName;
        this.f163582e = c14.m129096h().mo129357c(new C45461m(this));
        this.f163583f = c14.m129096h().mo129357c(new C45462n(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = C41077t.m123590j();
        } else {
            linkedHashMap = new LinkedHashMap<>();
            int i14 = 0;
            for (ProtoBuf.TypeParameter typeParameter : typeParameterProtos) {
                linkedHashMap.put(Integer.valueOf(typeParameter.m127416I()), new DeserializedTypeParameterDescriptor(this.f163578a, typeParameter, i14));
                i14++;
            }
        }
        this.f163584g = linkedHashMap;
    }

    /* renamed from: A */
    public static final int m129158A(ProtoBuf.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m127259Q();
    }

    /* renamed from: f */
    public static final ClassifierDescriptor m129164f(TypeDeserializer typeDeserializer, int i14) {
        return typeDeserializer.m129171g(i14);
    }

    /* renamed from: p */
    public static final List<ProtoBuf.Type.Argument> m129165p(ProtoBuf.Type type, TypeDeserializer typeDeserializer) {
        List<ProtoBuf.Type.Argument> listM127260R = type.m127260R();
        Intrinsics.checkNotNullExpressionValue(listM127260R, "getArgumentList(...)");
        List<ProtoBuf.Type.Argument> list = listM127260R;
        ProtoBuf.Type typeM127622j = ProtoTypeTableUtilKt.m127622j(type, typeDeserializer.f163578a.m129098j());
        List<ProtoBuf.Type.Argument> listM129165p = typeM127622j != null ? m129165p(typeM127622j, typeDeserializer) : null;
        if (listM129165p == null) {
            listM129165p = C41063f.m123527n();
        }
        return CollectionsKt.m123319V0(list, listM129165p);
    }

    /* renamed from: q */
    public static /* synthetic */ SimpleType m129166q(TypeDeserializer typeDeserializer, ProtoBuf.Type type, boolean z14, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return typeDeserializer.m129179o(type, z14);
    }

    /* renamed from: r */
    public static final List m129167r(TypeDeserializer typeDeserializer, ProtoBuf.Type type) {
        return typeDeserializer.f163578a.m129091c().m129063d().mo126286h(type, typeDeserializer.f163578a.m129095g());
    }

    /* renamed from: v */
    public static final ClassifierDescriptor m129168v(TypeDeserializer typeDeserializer, int i14) {
        return typeDeserializer.m129173i(i14);
    }

    /* renamed from: y */
    public static final ClassDescriptor m129169y(TypeDeserializer typeDeserializer, ProtoBuf.Type type, int i14) {
        ClassId classIdM129140a = NameResolverUtilKt.m129140a(typeDeserializer.f163578a.m129095g(), i14);
        List<Integer> listM130131K = SequencesKt___SequencesKt.m130131K(SequencesKt___SequencesKt.m130121A(SequencesKt__SequencesKt.m130115i(type, new C45464p(typeDeserializer)), C45465q.f182634d));
        int iM130134n = SequencesKt___SequencesKt.m130134n(SequencesKt__SequencesKt.m130115i(classIdM129140a, new PropertyReference1() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer.a
            @Override // kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((ClassId) obj).m127842e();
            }

            @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
            public String getName() {
                return "outerClassId";
            }

            @Override // kotlin.jvm.internal.CallableReference
            public KDeclarationContainer getOwner() {
                return Reflection.m123839c(ClassId.class);
            }

            @Override // kotlin.jvm.internal.CallableReference
            public String getSignature() {
                return "getOuterClassId()Lorg/jetbrains/kotlin/name/ClassId;";
            }
        }));
        while (listM130131K.size() < iM130134n) {
            listM130131K.add(0);
        }
        return typeDeserializer.f163578a.m129091c().m129077r().m124926d(classIdM129140a, listM130131K);
    }

    /* renamed from: z */
    public static final ProtoBuf.Type m129170z(TypeDeserializer typeDeserializer, ProtoBuf.Type it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return ProtoTypeTableUtilKt.m127622j(it, typeDeserializer.f163578a.m129098j());
    }

    /* renamed from: g */
    public final ClassifierDescriptor m129171g(int i14) {
        ClassId classIdM129140a = NameResolverUtilKt.m129140a(this.f163578a.m129095g(), i14);
        return classIdM129140a.m127846i() ? this.f163578a.m129091c().m129061b(classIdM129140a) : FindClassInModuleKt.m124877c(this.f163578a.m129091c().m129076q(), classIdM129140a);
    }

    /* renamed from: h */
    public final SimpleType m129172h(int i14) {
        if (NameResolverUtilKt.m129140a(this.f163578a.m129095g(), i14).m127846i()) {
            return this.f163578a.m129091c().m129074o().mo129110a();
        }
        return null;
    }

    /* renamed from: i */
    public final ClassifierDescriptor m129173i(int i14) {
        ClassId classIdM129140a = NameResolverUtilKt.m129140a(this.f163578a.m129095g(), i14);
        if (classIdM129140a.m127846i()) {
            return null;
        }
        return FindClassInModuleKt.m124880f(this.f163578a.m129091c().m129076q(), classIdM129140a);
    }

    /* renamed from: j */
    public final SimpleType m129174j(KotlinType kotlinType, KotlinType kotlinType2) {
        KotlinBuiltIns kotlinBuiltInsM129941n = TypeUtilsKt.m129941n(kotlinType);
        Annotations annotations = kotlinType.getAnnotations();
        KotlinType kotlinTypeM124498k = FunctionTypesKt.m124498k(kotlinType);
        List<KotlinType> listM124492e = FunctionTypesKt.m124492e(kotlinType);
        List listN0 = CollectionsKt.m123345n0(FunctionTypesKt.m124500m(kotlinType), 1);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listN0, 10));
        Iterator it = listN0.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        return FunctionTypesKt.m124489b(kotlinBuiltInsM129941n, annotations, kotlinTypeM124498k, listM124492e, arrayList, null, kotlinType2, true).mo126120T0(kotlinType.mo126119N0());
    }

    /* renamed from: k */
    public final SimpleType m129175k(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z14) {
        List<? extends TypeProjection> list2;
        SimpleType simpleTypeM129176l;
        int size;
        int size2 = typeConstructor.getParameters().size() - list.size();
        if (size2 != 0) {
            simpleTypeM129176l = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                TypeConstructor typeConstructorMo124665o = typeConstructor.mo125054q().m124568X(size).mo124665o();
                Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
                list2 = list;
                simpleTypeM129176l = KotlinTypeFactory.m129543m(typeAttributes, typeConstructorMo124665o, list2, z14, null, 16, null);
            } else {
                list2 = list;
            }
        } else {
            list2 = list;
            simpleTypeM129176l = m129176l(typeAttributes, typeConstructor, list2, z14);
        }
        return simpleTypeM129176l == null ? ErrorUtils.f164040a.m129904f(ErrorTypeKind.f163988S, list2, typeConstructor, new String[0]) : simpleTypeM129176l;
    }

    /* renamed from: l */
    public final SimpleType m129176l(TypeAttributes typeAttributes, TypeConstructor typeConstructor, List<? extends TypeProjection> list, boolean z14) {
        SimpleType simpleTypeM129543m = KotlinTypeFactory.m129543m(typeAttributes, typeConstructor, list, z14, null, 16, null);
        if (FunctionTypesKt.m124504q(simpleTypeM129543m)) {
            return m129181t(simpleTypeM129543m);
        }
        return null;
    }

    @NotNull
    /* renamed from: m */
    public final List<TypeParameterDescriptor> m129177m() {
        return CollectionsKt.m123352q1(this.f163584g.values());
    }

    /* renamed from: n */
    public final TypeParameterDescriptor m129178n(int i14) {
        TypeParameterDescriptor typeParameterDescriptor = this.f163584g.get(Integer.valueOf(i14));
        if (typeParameterDescriptor != null) {
            return typeParameterDescriptor;
        }
        TypeDeserializer typeDeserializer = this.f163579b;
        if (typeDeserializer != null) {
            return typeDeserializer.m129178n(i14);
        }
        return null;
    }

    @NotNull
    /* renamed from: o */
    public final SimpleType m129179o(@NotNull ProtoBuf.Type proto, boolean z14) {
        SimpleType simpleTypeM129486c;
        SimpleType simpleTypeM129572j;
        Intrinsics.checkNotNullParameter(proto, "proto");
        SimpleType simpleTypeM129172h = proto.m127275h0() ? m129172h(proto.m127261S()) : proto.m127283p0() ? m129172h(proto.m127270c0()) : null;
        if (simpleTypeM129172h != null) {
            return simpleTypeM129172h;
        }
        TypeConstructor typeConstructorM129184x = m129184x(proto);
        if (ErrorUtils.m129900m(typeConstructorM129184x.mo124677c())) {
            return ErrorUtils.f164040a.m129902c(ErrorTypeKind.f163987R0, typeConstructorM129184x, typeConstructorM129184x.toString());
        }
        DeserializedAnnotations deserializedAnnotations = new DeserializedAnnotations(this.f163578a.m129096h(), new C45463o(this, proto));
        TypeAttributes typeAttributesM129180s = m129180s(this.f163578a.m129091c().m129081v(), deserializedAnnotations, typeConstructorM129184x, this.f163578a.m129093e());
        List<ProtoBuf.Type.Argument> listM129165p = m129165p(proto, this);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM129165p, 10));
        int i14 = 0;
        for (Object obj : listM129165p) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            List<TypeParameterDescriptor> parameters = typeConstructorM129184x.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            arrayList.add(m129183w((TypeParameterDescriptor) CollectionsKt.m123365x0(parameters, i14), (ProtoBuf.Type.Argument) obj));
            i14 = i15;
        }
        List<? extends TypeProjection> listQ1 = CollectionsKt.m123352q1(arrayList);
        ClassifierDescriptor classifierDescriptorMo124677c = typeConstructorM129184x.mo124677c();
        if (z14 && (classifierDescriptorMo124677c instanceof TypeAliasDescriptor)) {
            SimpleType simpleTypeM129535c = KotlinTypeFactory.m129535c((TypeAliasDescriptor) classifierDescriptorMo124677c, listQ1);
            simpleTypeM129486c = simpleTypeM129535c.mo126120T0(KotlinTypeKt.m129554b(simpleTypeM129535c) || proto.m127267Z()).mo126067S0(m129180s(this.f163578a.m129091c().m129081v(), Annotations.f161070o0.m125011a(CollectionsKt.m123317T0(deserializedAnnotations, simpleTypeM129535c.getAnnotations())), typeConstructorM129184x, this.f163578a.m129093e()));
        } else if (Flags.f162689a.mo127597d(proto.m127263V()).booleanValue()) {
            simpleTypeM129486c = m129175k(typeAttributesM129180s, typeConstructorM129184x, listQ1, proto.m127267Z());
        } else {
            SimpleType simpleTypeM129543m = KotlinTypeFactory.m129543m(typeAttributesM129180s, typeConstructorM129184x, listQ1, proto.m127267Z(), null, 16, null);
            if (Flags.f162690b.mo127597d(proto.m127263V()).booleanValue()) {
                simpleTypeM129486c = DefinitelyNotNullType.Companion.m129486c(DefinitelyNotNullType.f163751g, simpleTypeM129543m, true, false, 4, null);
                if (simpleTypeM129486c == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + simpleTypeM129543m + '\'').toString());
                }
            } else {
                simpleTypeM129486c = simpleTypeM129543m;
            }
        }
        ProtoBuf.Type typeM127613a = ProtoTypeTableUtilKt.m127613a(proto, this.f163578a.m129098j());
        return (typeM127613a == null || (simpleTypeM129572j = SpecialTypesKt.m129572j(simpleTypeM129486c, m129179o(typeM127613a, false))) == null) ? simpleTypeM129486c : simpleTypeM129572j;
    }

    /* renamed from: s */
    public final TypeAttributes m129180s(List<? extends TypeAttributeTranslator> list, Annotations annotations, TypeConstructor typeConstructor, DeclarationDescriptor declarationDescriptor) {
        List<? extends TypeAttributeTranslator> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeAttributeTranslator) it.next()).mo129483a(annotations, typeConstructor, declarationDescriptor));
        }
        return TypeAttributes.f163804e.m129617i(C41064g.m123538A(arrayList));
    }

    /* renamed from: t */
    public final SimpleType m129181t(KotlinType kotlinType) {
        KotlinType type;
        TypeProjection typeProjection = (TypeProjection) CollectionsKt.m123306I0(FunctionTypesKt.m124500m(kotlinType));
        if (typeProjection == null || (type = typeProjection.getType()) == null) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = type.mo128792M0().mo124677c();
        FqName fqNameM128885o = classifierDescriptorMo124677c != null ? DescriptorUtilsKt.m128885o(classifierDescriptorMo124677c) : null;
        if (type.mo128790K0().size() != 1 || (!Intrinsics.m123810e(fqNameM128885o, StandardNames.f160730v) && !Intrinsics.m123810e(fqNameM128885o, TypeDeserializerKt.f163586a))) {
            return (SimpleType) kotlinType;
        }
        KotlinType type2 = ((TypeProjection) CollectionsKt.m123324a1(type.mo128790K0())).getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        DeclarationDescriptor declarationDescriptorM129093e = this.f163578a.m129093e();
        CallableDescriptor callableDescriptor = declarationDescriptorM129093e instanceof CallableDescriptor ? (CallableDescriptor) declarationDescriptorM129093e : null;
        return Intrinsics.m123810e(callableDescriptor != null ? DescriptorUtilsKt.m128881k(callableDescriptor) : null, SuspendFunctionTypeUtilKt.f163576a) ? m129174j(kotlinType, type2) : m129174j(kotlinType, type2);
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        sb4.append(this.f163580c);
        if (this.f163579b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f163579b.f163580c;
        }
        sb4.append(str);
        return sb4.toString();
    }

    @NotNull
    /* renamed from: u */
    public final KotlinType m129182u(@NotNull ProtoBuf.Type proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        if (!proto.m127277j0()) {
            return m129179o(proto, true);
        }
        String string = this.f163578a.m129095g().getString(proto.m127264W());
        SimpleType simpleTypeM129166q = m129166q(this, proto, false, 2, null);
        ProtoBuf.Type typeM127618f = ProtoTypeTableUtilKt.m127618f(proto, this.f163578a.m129098j());
        Intrinsics.m123812g(typeM127618f);
        return this.f163578a.m129091c().m129072m().mo126360a(proto, string, simpleTypeM129166q, m129166q(this, typeM127618f, false, 2, null));
    }

    /* renamed from: w */
    public final TypeProjection m129183w(TypeParameterDescriptor typeParameterDescriptor, ProtoBuf.Type.Argument argument) {
        if (argument.m127299t() == ProtoBuf.Type.Argument.Projection.STAR) {
            return typeParameterDescriptor == null ? new StarProjectionForAbsentTypeParameter(this.f163578a.m129091c().m129076q().mo124917q()) : new StarProjectionImpl(typeParameterDescriptor);
        }
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f163564a;
        ProtoBuf.Type.Argument.Projection projectionM127299t = argument.m127299t();
        Intrinsics.checkNotNullExpressionValue(projectionM127299t, "getProjection(...)");
        Variance varianceM129154c = protoEnumFlags.m129154c(projectionM127299t);
        ProtoBuf.Type typeM127628p = ProtoTypeTableUtilKt.m127628p(argument, this.f163578a.m129098j());
        return typeM127628p == null ? new TypeProjectionImpl(ErrorUtils.m129899d(ErrorTypeKind.f163997W0, argument.toString())) : new TypeProjectionImpl(varianceM129154c, m129182u(typeM127628p));
    }

    /* renamed from: x */
    public final TypeConstructor m129184x(ProtoBuf.Type type) {
        ClassifierDescriptor classifierDescriptorInvoke;
        Object next;
        if (type.m127275h0()) {
            classifierDescriptorInvoke = this.f163582e.invoke(Integer.valueOf(type.m127261S()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m129169y(this, type, type.m127261S());
            }
        } else if (type.m127284q0()) {
            classifierDescriptorInvoke = m129178n(type.m127271d0());
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f164040a.m129903e(ErrorTypeKind.f163984Q, String.valueOf(type.m127271d0()), this.f163581d);
            }
        } else if (type.m127285r0()) {
            String string = this.f163578a.m129095g().getString(type.m127272e0());
            Iterator<T> it = m129177m().iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((TypeParameterDescriptor) next).getName().m127888b(), string)) {
                    break;
                }
            }
            classifierDescriptorInvoke = (TypeParameterDescriptor) next;
            if (classifierDescriptorInvoke == null) {
                return ErrorUtils.f164040a.m129903e(ErrorTypeKind.f163986R, string, this.f163578a.m129093e().toString());
            }
        } else {
            if (!type.m127283p0()) {
                return ErrorUtils.f164040a.m129903e(ErrorTypeKind.f163992U, new String[0]);
            }
            classifierDescriptorInvoke = this.f163583f.invoke(Integer.valueOf(type.m127270c0()));
            if (classifierDescriptorInvoke == null) {
                classifierDescriptorInvoke = m129169y(this, type, type.m127270c0());
            }
        }
        TypeConstructor typeConstructorMo124665o = classifierDescriptorInvoke.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        return typeConstructorMo124665o;
    }
}
