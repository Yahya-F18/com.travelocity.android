package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FieldDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedSimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.NonEmptyDeserializedAnnotations;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import lv3.C45453e;
import lv3.C45454f;
import lv3.C45455g;
import lv3.C45456h;
import lv3.C45457i;
import lv3.C45458j;
import lv3.C45459k;
import lv3.C45460l;
import org.jetbrains.annotations.NotNull;

/* compiled from: MemberDeserializer.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class MemberDeserializer {

    /* renamed from: a */
    @NotNull
    public final DeserializationContext f163548a;

    /* renamed from: b */
    @NotNull
    public final AnnotationDeserializer f163549b;

    public MemberDeserializer(@NotNull DeserializationContext c14) {
        Intrinsics.checkNotNullParameter(c14, "c");
        this.f163548a = c14;
        this.f163549b = new AnnotationDeserializer(c14.m129091c().m129076q(), c14.m129091c().m129077r());
    }

    /* renamed from: C */
    public static final List m129111C(MemberDeserializer memberDeserializer, ProtoContainer protoContainer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind, int i14, ProtoBuf.ValueParameter valueParameter) {
        return CollectionsKt.m123352q1(memberDeserializer.f163548a.m129091c().m129063d().mo126280a(protoContainer, messageLite, annotatedCallableKind, i14, valueParameter));
    }

    /* renamed from: k */
    public static final List m129120k(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        ProtoContainer protoContainerM129129i = memberDeserializer.m129129i(memberDeserializer.f163548a.m129093e());
        List listQ1 = protoContainerM129129i != null ? CollectionsKt.m123352q1(memberDeserializer.f163548a.m129091c().m129063d().mo126287i(protoContainerM129129i, messageLite, annotatedCallableKind)) : null;
        return listQ1 == null ? C41063f.m123527n() : listQ1;
    }

    /* renamed from: n */
    public static final List m129121n(MemberDeserializer memberDeserializer, boolean z14, ProtoBuf.Property property) {
        ProtoContainer protoContainerM129129i = memberDeserializer.m129129i(memberDeserializer.f163548a.m129093e());
        List listQ1 = protoContainerM129129i != null ? z14 ? CollectionsKt.m123352q1(memberDeserializer.f163548a.m129091c().m129063d().mo126289l(protoContainerM129129i, property)) : CollectionsKt.m123352q1(memberDeserializer.f163548a.m129091c().m129063d().mo126284f(protoContainerM129129i, property)) : null;
        return listQ1 == null ? C41063f.m123527n() : listQ1;
    }

    /* renamed from: p */
    public static final List m129122p(MemberDeserializer memberDeserializer, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        ProtoContainer protoContainerM129129i = memberDeserializer.m129129i(memberDeserializer.f163548a.m129093e());
        List<AnnotationDescriptor> listMo126285g = protoContainerM129129i != null ? memberDeserializer.f163548a.m129091c().m129063d().mo126285g(protoContainerM129129i, messageLite, annotatedCallableKind) : null;
        return listMo126285g == null ? C41063f.m123527n() : listMo126285g;
    }

    /* renamed from: v */
    public static final NullableLazyValue m129123v(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        return memberDeserializer.f163548a.m129096h().mo129361g(new C45459k(memberDeserializer, property, deserializedPropertyDescriptor));
    }

    /* renamed from: w */
    public static final ConstantValue m129124w(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        ProtoContainer protoContainerM129129i = memberDeserializer.m129129i(memberDeserializer.f163548a.m129093e());
        Intrinsics.m123812g(protoContainerM129129i);
        AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoaderM129063d = memberDeserializer.f163548a.m129091c().m129063d();
        KotlinType returnType = deserializedPropertyDescriptor.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoaderM129063d.mo126270e(protoContainerM129129i, property, returnType);
    }

    /* renamed from: x */
    public static final NullableLazyValue m129125x(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        return memberDeserializer.f163548a.m129096h().mo129361g(new C45460l(memberDeserializer, property, deserializedPropertyDescriptor));
    }

    /* renamed from: y */
    public static final ConstantValue m129126y(MemberDeserializer memberDeserializer, ProtoBuf.Property property, DeserializedPropertyDescriptor deserializedPropertyDescriptor) {
        ProtoContainer protoContainerM129129i = memberDeserializer.m129129i(memberDeserializer.f163548a.m129093e());
        Intrinsics.m123812g(protoContainerM129129i);
        AnnotationAndConstantLoader<AnnotationDescriptor, ConstantValue<?>> annotationAndConstantLoaderM129063d = memberDeserializer.f163548a.m129091c().m129063d();
        KotlinType returnType = deserializedPropertyDescriptor.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return annotationAndConstantLoaderM129063d.mo126271j(protoContainerM129129i, property, returnType);
    }

    /* renamed from: A */
    public final ReceiverParameterDescriptor m129127A(ProtoBuf.Type type, DeserializationContext deserializationContext, CallableDescriptor callableDescriptor, int i14) {
        return DescriptorFactory.m128567b(callableDescriptor, deserializationContext.m129097i().m129182u(type), null, Annotations.f161070o0.m125012b(), i14);
    }

    /* renamed from: B */
    public final List<ValueParameterDescriptor> m129128B(List<ProtoBuf.ValueParameter> list, MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        DeclarationDescriptor declarationDescriptorM129093e = this.f163548a.m129093e();
        Intrinsics.m123813h(declarationDescriptorM129093e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        CallableDescriptor callableDescriptor = (CallableDescriptor) declarationDescriptorM129093e;
        DeclarationDescriptor declarationDescriptorMo124658b = callableDescriptor.mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        ProtoContainer protoContainerM129129i = m129129i(declarationDescriptorMo124658b);
        List<ProtoBuf.ValueParameter> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        int i14 = 0;
        for (Object obj : list2) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ProtoBuf.ValueParameter valueParameter = (ProtoBuf.ValueParameter) obj;
            int iM127487G = valueParameter.m127493M() ? valueParameter.m127487G() : 0;
            Annotations annotationsM125012b = (protoContainerM129129i == null || !Flags.f162691c.mo127597d(iM127487G).booleanValue()) ? Annotations.f161070o0.m125012b() : new NonEmptyDeserializedAnnotations(this.f163548a.m129096h(), new C45458j(this, protoContainerM129129i, messageLite, annotatedCallableKind, i14, valueParameter));
            Name nameM129141b = NameResolverUtilKt.m129141b(this.f163548a.m129095g(), valueParameter.m127488H());
            KotlinType kotlinTypeM129182u = this.f163548a.m129097i().m129182u(ProtoTypeTableUtilKt.m127629q(valueParameter, this.f163548a.m129098j()));
            Boolean boolMo127597d = Flags.f162680H.mo127597d(iM127487G);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
            boolean zBooleanValue = boolMo127597d.booleanValue();
            Boolean boolMo127597d2 = Flags.f162681I.mo127597d(iM127487G);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d2, "get(...)");
            boolean zBooleanValue2 = boolMo127597d2.booleanValue();
            Boolean boolMo127597d3 = Flags.f162682J.mo127597d(iM127487G);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d3, "get(...)");
            boolean zBooleanValue3 = boolMo127597d3.booleanValue();
            ProtoBuf.Type typeM127632t = ProtoTypeTableUtilKt.m127632t(valueParameter, this.f163548a.m129098j());
            KotlinType kotlinTypeM129182u2 = typeM127632t != null ? this.f163548a.m129097i().m129182u(typeM127632t) : null;
            SourceElement NO_SOURCE = SourceElement.f161032a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            CallableDescriptor callableDescriptor2 = callableDescriptor;
            arrayList.add(new ValueParameterDescriptorImpl(callableDescriptor2, null, i14, annotationsM125012b, nameM129141b, kotlinTypeM129182u, zBooleanValue, zBooleanValue2, zBooleanValue3, kotlinTypeM129182u2, NO_SOURCE));
            callableDescriptor = callableDescriptor2;
            i14 = i15;
        }
        return CollectionsKt.m123352q1(arrayList);
    }

    /* renamed from: i */
    public final ProtoContainer m129129i(DeclarationDescriptor declarationDescriptor) {
        if (declarationDescriptor instanceof PackageFragmentDescriptor) {
            return new ProtoContainer.Package(((PackageFragmentDescriptor) declarationDescriptor).mo124932e(), this.f163548a.m129095g(), this.f163548a.m129098j(), this.f163548a.m129092d());
        }
        if (declarationDescriptor instanceof DeserializedClassDescriptor) {
            return ((DeserializedClassDescriptor) declarationDescriptor).m129229i1();
        }
        return null;
    }

    /* renamed from: j */
    public final Annotations m129130j(MessageLite messageLite, int i14, AnnotatedCallableKind annotatedCallableKind) {
        return !Flags.f162691c.mo127597d(i14).booleanValue() ? Annotations.f161070o0.m125012b() : new NonEmptyDeserializedAnnotations(this.f163548a.m129096h(), new C45455g(this, messageLite, annotatedCallableKind));
    }

    /* renamed from: l */
    public final ReceiverParameterDescriptor m129131l() {
        DeclarationDescriptor declarationDescriptorM129093e = this.f163548a.m129093e();
        ClassDescriptor classDescriptor = declarationDescriptorM129093e instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM129093e : null;
        if (classDescriptor != null) {
            return classDescriptor.mo124823W();
        }
        return null;
    }

    /* renamed from: m */
    public final Annotations m129132m(ProtoBuf.Property property, boolean z14) {
        return !Flags.f162691c.mo127597d(property.m127113W()).booleanValue() ? Annotations.f161070o0.m125012b() : new NonEmptyDeserializedAnnotations(this.f163548a.m129096h(), new C45456h(this, z14, property));
    }

    /* renamed from: o */
    public final Annotations m129133o(MessageLite messageLite, AnnotatedCallableKind annotatedCallableKind) {
        return new DeserializedAnnotations(this.f163548a.m129096h(), new C45457i(this, messageLite, annotatedCallableKind));
    }

    /* renamed from: q */
    public final void m129134q(DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor, ReceiverParameterDescriptor receiverParameterDescriptor2, List<? extends ReceiverParameterDescriptor> list, List<? extends TypeParameterDescriptor> list2, List<? extends ValueParameterDescriptor> list3, KotlinType kotlinType, Modality modality, DescriptorVisibility descriptorVisibility, Map<? extends CallableDescriptor.UserDataKey<?>, ?> map) {
        deserializedSimpleFunctionDescriptor.mo125276o1(receiverParameterDescriptor, receiverParameterDescriptor2, list, list2, list3, kotlinType, modality, descriptorVisibility, map);
    }

    @NotNull
    /* renamed from: r */
    public final ClassConstructorDescriptor m129135r(@NotNull ProtoBuf.Constructor proto, boolean z14) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        DeclarationDescriptor declarationDescriptorM129093e = this.f163548a.m129093e();
        Intrinsics.m123813h(declarationDescriptorM129093e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        ClassDescriptor classDescriptor = (ClassDescriptor) declarationDescriptorM129093e;
        int iM126767F = proto.m126767F();
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        DeserializedClassConstructorDescriptor deserializedClassConstructorDescriptor = new DeserializedClassConstructorDescriptor(classDescriptor, null, m129130j(proto, iM126767F, annotatedCallableKind), z14, CallableMemberDescriptor.Kind.DECLARATION, proto, this.f163548a.m129095g(), this.f163548a.m129098j(), this.f163548a.m129099k(), this.f163548a.m129092d(), null, 1024, null);
        MemberDeserializer memberDeserializerM129094f = DeserializationContext.m129089b(this.f163548a, deserializedClassConstructorDescriptor, C41063f.m123527n(), null, null, null, null, 60, null).m129094f();
        List<ProtoBuf.ValueParameter> listM126770I = proto.m126770I();
        Intrinsics.checkNotNullExpressionValue(listM126770I, "getValueParameterList(...)");
        deserializedClassConstructorDescriptor.m125075q1(memberDeserializerM129094f.m129128B(listM126770I, proto, annotatedCallableKind), ProtoEnumFlagsUtilsKt.m129156a(ProtoEnumFlags.f163564a, Flags.f162692d.mo127597d(proto.m126767F())));
        deserializedClassConstructorDescriptor.m125131g1(classDescriptor.mo124825t());
        deserializedClassConstructorDescriptor.m125122W0(classDescriptor.mo124669t0());
        deserializedClassConstructorDescriptor.mo125124Y0(!Flags.f162703o.mo127597d(proto.m126767F()).booleanValue());
        return deserializedClassConstructorDescriptor;
    }

    @NotNull
    /* renamed from: s */
    public final SimpleFunctionDescriptor m129136s(@NotNull ProtoBuf.Function proto) {
        KotlinType kotlinTypeM129182u;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int iM126950Y = proto.m126966o0() ? proto.m126950Y() : m129137t(proto.m126952a0());
        AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.FUNCTION;
        Annotations annotationsM129130j = m129130j(proto, iM126950Y, annotatedCallableKind);
        Annotations annotationsM129133o = ProtoTypeTableUtilKt.m127619g(proto) ? m129133o(proto, annotatedCallableKind) : Annotations.f161070o0.m125012b();
        DeserializedSimpleFunctionDescriptor deserializedSimpleFunctionDescriptor = new DeserializedSimpleFunctionDescriptor(this.f163548a.m129093e(), null, annotationsM129130j, NameResolverUtilKt.m129141b(this.f163548a.m129095g(), proto.m126951Z()), ProtoEnumFlagsUtilsKt.m129157b(ProtoEnumFlags.f163564a, Flags.f162704p.mo127597d(iM126950Y)), proto, this.f163548a.m129095g(), this.f163548a.m129098j(), Intrinsics.m123810e(DescriptorUtilsKt.m128885o(this.f163548a.m129093e()).m127854c(NameResolverUtilKt.m129141b(this.f163548a.m129095g(), proto.m126951Z())), SuspendFunctionTypeUtilKt.f163576a) ? VersionRequirementTable.f162722b.m127636b() : this.f163548a.m129099k(), this.f163548a.m129092d(), null, 1024, null);
        DeserializationContext deserializationContext = this.f163548a;
        List<ProtoBuf.TypeParameter> listM126959h0 = proto.m126959h0();
        Intrinsics.checkNotNullExpressionValue(listM126959h0, "getTypeParameterList(...)");
        DeserializationContext deserializationContextM129089b = DeserializationContext.m129089b(deserializationContext, deserializedSimpleFunctionDescriptor, listM126959h0, null, null, null, null, 60, null);
        ProtoBuf.Type typeM127623k = ProtoTypeTableUtilKt.m127623k(proto, this.f163548a.m129098j());
        ReceiverParameterDescriptor receiverParameterDescriptorM128574i = (typeM127623k == null || (kotlinTypeM129182u = deserializationContextM129089b.m129097i().m129182u(typeM127623k)) == null) ? null : DescriptorFactory.m128574i(deserializedSimpleFunctionDescriptor, kotlinTypeM129182u, annotationsM129133o);
        ReceiverParameterDescriptor receiverParameterDescriptorM129131l = m129131l();
        List<ProtoBuf.Type> listM127615c = ProtoTypeTableUtilKt.m127615c(proto, this.f163548a.m129098j());
        ArrayList arrayList = new ArrayList();
        int i14 = 0;
        for (Object obj : listM127615c) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            ReceiverParameterDescriptor receiverParameterDescriptorM129127A = m129127A((ProtoBuf.Type) obj, deserializationContextM129089b, deserializedSimpleFunctionDescriptor, i14);
            if (receiverParameterDescriptorM129127A != null) {
                arrayList.add(receiverParameterDescriptorM129127A);
            }
            i14 = i15;
        }
        List<TypeParameterDescriptor> listM129177m = deserializationContextM129089b.m129097i().m129177m();
        MemberDeserializer memberDeserializerM129094f = deserializationContextM129089b.m129094f();
        List<ProtoBuf.ValueParameter> listM126963l0 = proto.m126963l0();
        Intrinsics.checkNotNullExpressionValue(listM126963l0, "getValueParameterList(...)");
        List<ValueParameterDescriptor> listM129128B = memberDeserializerM129094f.m129128B(listM126963l0, proto, AnnotatedCallableKind.FUNCTION);
        KotlinType kotlinTypeM129182u2 = deserializationContextM129089b.m129097i().m129182u(ProtoTypeTableUtilKt.m127625m(proto, this.f163548a.m129098j()));
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f163564a;
        m129134q(deserializedSimpleFunctionDescriptor, receiverParameterDescriptorM128574i, receiverParameterDescriptorM129131l, arrayList, listM129177m, listM129128B, kotlinTypeM129182u2, protoEnumFlags.m129153b(Flags.f162693e.mo127597d(iM126950Y)), ProtoEnumFlagsUtilsKt.m129156a(protoEnumFlags, Flags.f162692d.mo127597d(iM126950Y)), C41077t.m123590j());
        deserializedSimpleFunctionDescriptor.m125130f1(Flags.f162705q.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125128c1(Flags.f162706r.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125123X0(Flags.f162709u.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125129e1(Flags.f162707s.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125133i1(Flags.f162708t.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125132h1(Flags.f162710v.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.m125122W0(Flags.f162711w.mo127597d(iM126950Y).booleanValue());
        deserializedSimpleFunctionDescriptor.mo125124Y0(!Flags.f162712x.mo127597d(iM126950Y).booleanValue());
        Pair<CallableDescriptor.UserDataKey<?>, Object> pairMo129058a = this.f163548a.m129091c().m129067h().mo129058a(proto, deserializedSimpleFunctionDescriptor, this.f163548a.m129098j(), deserializationContextM129089b.m129097i());
        if (pairMo129058a != null) {
            deserializedSimpleFunctionDescriptor.m125120U0(pairMo129058a.m122970e(), pairMo129058a.m122971f());
        }
        return deserializedSimpleFunctionDescriptor;
    }

    /* renamed from: t */
    public final int m129137t(int i14) {
        return (i14 & 63) + ((i14 >> 8) << 6);
    }

    @NotNull
    /* renamed from: u */
    public final PropertyDescriptor m129138u(@NotNull ProtoBuf.Property proto) {
        DeserializationContext deserializationContext;
        Flags.FlagField<ProtoBuf.Visibility> flagField;
        Flags.FlagField<ProtoBuf.Modality> flagField2;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImplM128569d;
        PropertyGetterDescriptorImpl propertyGetterDescriptorImpl;
        boolean z14;
        PropertySetterDescriptorImpl propertySetterDescriptorImpl;
        KotlinType kotlinTypeM129182u;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int iM127113W = proto.m127127k0() ? proto.m127113W() : m129137t(proto.m127116Z());
        DeclarationDescriptor declarationDescriptorM129093e = this.f163548a.m129093e();
        Annotations annotationsM129130j = m129130j(proto, iM127113W, AnnotatedCallableKind.PROPERTY);
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f163564a;
        Modality modalityM129153b = protoEnumFlags.m129153b(Flags.f162693e.mo127597d(iM127113W));
        DescriptorVisibility descriptorVisibilityM129156a = ProtoEnumFlagsUtilsKt.m129156a(protoEnumFlags, Flags.f162692d.mo127597d(iM127113W));
        Boolean boolMo127597d = Flags.f162713y.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        boolean zBooleanValue = boolMo127597d.booleanValue();
        Name nameM129141b = NameResolverUtilKt.m129141b(this.f163548a.m129095g(), proto.m127115Y());
        CallableMemberDescriptor.Kind kindM129157b = ProtoEnumFlagsUtilsKt.m129157b(protoEnumFlags, Flags.f162704p.mo127597d(iM127113W));
        Boolean boolMo127597d2 = Flags.f162675C.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d2, "get(...)");
        boolean zBooleanValue2 = boolMo127597d2.booleanValue();
        Boolean boolMo127597d3 = Flags.f162674B.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d3, "get(...)");
        boolean zBooleanValue3 = boolMo127597d3.booleanValue();
        Boolean boolMo127597d4 = Flags.f162677E.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d4, "get(...)");
        boolean zBooleanValue4 = boolMo127597d4.booleanValue();
        Boolean boolMo127597d5 = Flags.f162678F.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d5, "get(...)");
        boolean zBooleanValue5 = boolMo127597d5.booleanValue();
        Boolean boolMo127597d6 = Flags.f162679G.mo127597d(iM127113W);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d6, "get(...)");
        int i14 = iM127113W;
        DeserializedPropertyDescriptor deserializedPropertyDescriptor = new DeserializedPropertyDescriptor(declarationDescriptorM129093e, null, annotationsM129130j, modalityM129153b, descriptorVisibilityM129156a, zBooleanValue, nameM129141b, kindM129157b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo127597d6.booleanValue(), proto, this.f163548a.m129095g(), this.f163548a.m129098j(), this.f163548a.m129099k(), this.f163548a.m129092d());
        DeserializationContext deserializationContext2 = this.f163548a;
        List<ProtoBuf.TypeParameter> listM127125i0 = proto.m127125i0();
        Intrinsics.checkNotNullExpressionValue(listM127125i0, "getTypeParameterList(...)");
        DeserializationContext deserializationContextM129089b = DeserializationContext.m129089b(deserializationContext2, deserializedPropertyDescriptor, listM127125i0, null, null, null, null, 60, null);
        Boolean boolMo127597d7 = Flags.f162714z.mo127597d(i14);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d7, "get(...)");
        boolean zBooleanValue6 = boolMo127597d7.booleanValue();
        Annotations annotationsM129133o = (zBooleanValue6 && ProtoTypeTableUtilKt.m127620h(proto)) ? m129133o(proto, AnnotatedCallableKind.PROPERTY_GETTER) : Annotations.f161070o0.m125012b();
        KotlinType kotlinTypeM129182u2 = deserializationContextM129089b.m129097i().m129182u(ProtoTypeTableUtilKt.m127626n(proto, this.f163548a.m129098j()));
        List<TypeParameterDescriptor> listM129177m = deserializationContextM129089b.m129097i().m129177m();
        ReceiverParameterDescriptor receiverParameterDescriptorM129131l = m129131l();
        ProtoBuf.Type typeM127624l = ProtoTypeTableUtilKt.m127624l(proto, this.f163548a.m129098j());
        ReceiverParameterDescriptor receiverParameterDescriptorM128574i = (typeM127624l == null || (kotlinTypeM129182u = deserializationContextM129089b.m129097i().m129182u(typeM127624l)) == null) ? null : DescriptorFactory.m128574i(deserializedPropertyDescriptor, kotlinTypeM129182u, annotationsM129133o);
        List<ProtoBuf.Type> listM127616d = ProtoTypeTableUtilKt.m127616d(proto, this.f163548a.m129098j());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM127616d, 10));
        int i15 = 0;
        for (Object obj : listM127616d) {
            int i16 = i15 + 1;
            if (i15 < 0) {
                C41063f.m123537x();
            }
            arrayList.add(m129127A((ProtoBuf.Type) obj, deserializationContextM129089b, deserializedPropertyDescriptor, i15));
            i15 = i16;
        }
        deserializedPropertyDescriptor.m125238c1(kotlinTypeM129182u2, listM129177m, receiverParameterDescriptorM129131l, receiverParameterDescriptorM128574i, arrayList);
        Boolean boolMo127597d8 = Flags.f162691c.mo127597d(i14);
        Intrinsics.checkNotNullExpressionValue(boolMo127597d8, "get(...)");
        boolean zBooleanValue7 = boolMo127597d8.booleanValue();
        Flags.FlagField<ProtoBuf.Visibility> flagField3 = Flags.f162692d;
        ProtoBuf.Visibility visibilityMo127597d = flagField3.mo127597d(i14);
        Flags.FlagField<ProtoBuf.Modality> flagField4 = Flags.f162693e;
        int iM127596b = Flags.m127596b(zBooleanValue7, visibilityMo127597d, flagField4.mo127597d(i14), false, false, false);
        if (zBooleanValue6) {
            int iM127114X = proto.m127128l0() ? proto.m127114X() : iM127596b;
            Boolean boolMo127597d9 = Flags.f162683K.mo127597d(iM127114X);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d9, "get(...)");
            boolean zBooleanValue8 = boolMo127597d9.booleanValue();
            Boolean boolMo127597d10 = Flags.f162684L.mo127597d(iM127114X);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d10, "get(...)");
            boolean zBooleanValue9 = boolMo127597d10.booleanValue();
            Boolean boolMo127597d11 = Flags.f162685M.mo127597d(iM127114X);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d11, "get(...)");
            boolean zBooleanValue10 = boolMo127597d11.booleanValue();
            Annotations annotationsM129130j2 = m129130j(proto, iM127114X, AnnotatedCallableKind.PROPERTY_GETTER);
            if (zBooleanValue8) {
                ProtoEnumFlags protoEnumFlags2 = ProtoEnumFlags.f163564a;
                flagField = flagField3;
                deserializationContext = deserializationContextM129089b;
                flagField2 = flagField4;
                propertyGetterDescriptorImplM128569d = new PropertyGetterDescriptorImpl(deserializedPropertyDescriptor, annotationsM129130j2, protoEnumFlags2.m129153b(flagField4.mo127597d(iM127114X)), ProtoEnumFlagsUtilsKt.m129156a(protoEnumFlags2, flagField3.mo127597d(iM127114X)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, deserializedPropertyDescriptor.mo124818h(), null, SourceElement.f161032a);
            } else {
                deserializationContext = deserializationContextM129089b;
                flagField = flagField3;
                flagField2 = flagField4;
                propertyGetterDescriptorImplM128569d = DescriptorFactory.m128569d(deserializedPropertyDescriptor, annotationsM129130j2);
                Intrinsics.m123812g(propertyGetterDescriptorImplM128569d);
            }
            propertyGetterDescriptorImplM128569d.m125265Q0(deserializedPropertyDescriptor.getReturnType());
        } else {
            deserializationContext = deserializationContextM129089b;
            flagField = flagField3;
            flagField2 = flagField4;
            propertyGetterDescriptorImplM128569d = null;
        }
        if (Flags.f162673A.mo127597d(i14).booleanValue()) {
            if (proto.m127135s0()) {
                iM127596b = proto.m127121e0();
            }
            int i17 = iM127596b;
            Boolean boolMo127597d12 = Flags.f162683K.mo127597d(i17);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d12, "get(...)");
            boolean zBooleanValue11 = boolMo127597d12.booleanValue();
            Boolean boolMo127597d13 = Flags.f162684L.mo127597d(i17);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d13, "get(...)");
            boolean zBooleanValue12 = boolMo127597d13.booleanValue();
            Boolean boolMo127597d14 = Flags.f162685M.mo127597d(i17);
            Intrinsics.checkNotNullExpressionValue(boolMo127597d14, "get(...)");
            boolean zBooleanValue13 = boolMo127597d14.booleanValue();
            AnnotatedCallableKind annotatedCallableKind = AnnotatedCallableKind.PROPERTY_SETTER;
            Annotations annotationsM129130j3 = m129130j(proto, i17, annotatedCallableKind);
            if (zBooleanValue11) {
                ProtoEnumFlags protoEnumFlags3 = ProtoEnumFlags.f163564a;
                propertyGetterDescriptorImpl = propertyGetterDescriptorImplM128569d;
                z14 = true;
                PropertySetterDescriptorImpl propertySetterDescriptorImpl2 = new PropertySetterDescriptorImpl(deserializedPropertyDescriptor, annotationsM129130j3, protoEnumFlags3.m129153b(flagField2.mo127597d(i17)), ProtoEnumFlagsUtilsKt.m129156a(protoEnumFlags3, flagField.mo127597d(i17)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, deserializedPropertyDescriptor.mo124818h(), null, SourceElement.f161032a);
                propertySetterDescriptorImpl = propertySetterDescriptorImpl2;
                propertySetterDescriptorImpl.m125269R0((ValueParameterDescriptor) CollectionsKt.m123324a1(DeserializationContext.m129089b(deserializationContext, propertySetterDescriptorImpl2, C41063f.m123527n(), null, null, null, null, 60, null).m129094f().m129128B(C41062e.m123518e(proto.m127122f0()), proto, annotatedCallableKind)));
            } else {
                propertyGetterDescriptorImpl = propertyGetterDescriptorImplM128569d;
                z14 = true;
                PropertySetterDescriptorImpl propertySetterDescriptorImplM128570e = DescriptorFactory.m128570e(deserializedPropertyDescriptor, annotationsM129130j3, Annotations.f161070o0.m125012b());
                Intrinsics.m123812g(propertySetterDescriptorImplM128570e);
                propertySetterDescriptorImpl = propertySetterDescriptorImplM128570e;
            }
        } else {
            propertyGetterDescriptorImpl = propertyGetterDescriptorImplM128569d;
            z14 = true;
            propertySetterDescriptorImpl = null;
        }
        if (Flags.f162676D.mo127597d(i14).booleanValue()) {
            deserializedPropertyDescriptor.m125312M0(new C45453e(this, proto, deserializedPropertyDescriptor));
        }
        DeclarationDescriptor declarationDescriptorM129093e2 = this.f163548a.m129093e();
        ClassDescriptor classDescriptor = declarationDescriptorM129093e2 instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptorM129093e2 : null;
        if ((classDescriptor != null ? classDescriptor.mo124659h() : null) == ClassKind.f160974i) {
            deserializedPropertyDescriptor.m125312M0(new C45454f(this, proto, deserializedPropertyDescriptor));
        }
        deserializedPropertyDescriptor.m125233W0(propertyGetterDescriptorImpl, propertySetterDescriptorImpl, new FieldDescriptorImpl(m129132m(proto, false), deserializedPropertyDescriptor), new FieldDescriptorImpl(m129132m(proto, z14), deserializedPropertyDescriptor));
        return deserializedPropertyDescriptor;
    }

    @NotNull
    /* renamed from: z */
    public final TypeAliasDescriptor m129139z(@NotNull ProtoBuf.TypeAlias proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Annotations.Companion companion = Annotations.f161070o0;
        List<ProtoBuf.Annotation> listM127363M = proto.m127363M();
        Intrinsics.checkNotNullExpressionValue(listM127363M, "getAnnotationList(...)");
        List<ProtoBuf.Annotation> list = listM127363M;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        for (ProtoBuf.Annotation annotation : list) {
            AnnotationDeserializer annotationDeserializer = this.f163549b;
            Intrinsics.m123812g(annotation);
            arrayList.add(annotationDeserializer.m129038a(annotation, this.f163548a.m129095g()));
        }
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(this.f163548a.m129096h(), this.f163548a.m129093e(), companion.m125011a(arrayList), NameResolverUtilKt.m129141b(this.f163548a.m129095g(), proto.m127368S()), ProtoEnumFlagsUtilsKt.m129156a(ProtoEnumFlags.f163564a, Flags.f162692d.mo127597d(proto.m127367R())), proto, this.f163548a.m129095g(), this.f163548a.m129098j(), this.f163548a.m129099k(), this.f163548a.m129092d());
        DeserializationContext deserializationContext = this.f163548a;
        List<ProtoBuf.TypeParameter> listM127371V = proto.m127371V();
        Intrinsics.checkNotNullExpressionValue(listM127371V, "getTypeParameterList(...)");
        DeserializationContext deserializationContextM129089b = DeserializationContext.m129089b(deserializationContext, deserializedTypeAliasDescriptor, listM127371V, null, null, null, null, 60, null);
        deserializedTypeAliasDescriptor.m129342W0(deserializationContextM129089b.m129097i().m129177m(), deserializationContextM129089b.m129097i().m129179o(ProtoTypeTableUtilKt.m127630r(proto, this.f163548a.m129098j()), false), deserializationContextM129089b.m129097i().m129179o(ProtoTypeTableUtilKt.m127617e(proto, this.f163548a.m129098j()), false));
        return deserializedTypeAliasDescriptor;
    }
}
