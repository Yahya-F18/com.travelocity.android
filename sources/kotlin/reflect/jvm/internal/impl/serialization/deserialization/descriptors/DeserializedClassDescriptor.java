package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41076s;
import kotlin.collections.C41082y;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDeclarationsFromSupertypeConflictDataKey;
import kotlin.reflect.jvm.internal.impl.descriptors.DeserializedDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.InlineClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ScopesHolderForClass;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.SupertypeLoopChecker;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueClassRepresentation;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EnumEntrySyntheticClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.FunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.Flags;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoTypeTableUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.CliSealedClassInheritorsProvider;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.StaticScopeForKotlinEnum;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ContextClassReceiver;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ErrorReporter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.NameResolverUtilKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoContainer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlags;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ProtoEnumFlagsUtilsKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.TypeDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.ValueClassUtilKt;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.NullableLazyValue;
import kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;
import mv3.C53254a;
import mv3.C53256b;
import mv3.C53258c;
import mv3.C53260d;
import mv3.C53262e;
import mv3.C53264f;
import mv3.C53265g;
import mv3.C53266h;
import mv3.C53267i;
import mv3.C53268j;
import mv3.C53269k;
import mv3.C53270l;
import mv3.C53271m;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedClassDescriptor.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class DeserializedClassDescriptor extends AbstractClassDescriptor implements DeserializedDescriptor {

    /* renamed from: A */
    @NotNull
    public final NullableLazyValue<ValueClassRepresentation<SimpleType>> f163598A;

    /* renamed from: B */
    @NotNull
    public final ProtoContainer.Class f163599B;

    /* renamed from: C */
    @NotNull
    public final Annotations f163600C;

    /* renamed from: i */
    @NotNull
    public final ProtoBuf.Class f163601i;

    /* renamed from: j */
    @NotNull
    public final BinaryVersion f163602j;

    /* renamed from: k */
    @NotNull
    public final SourceElement f163603k;

    /* renamed from: l */
    @NotNull
    public final ClassId f163604l;

    /* renamed from: m */
    @NotNull
    public final Modality f163605m;

    /* renamed from: n */
    @NotNull
    public final DescriptorVisibility f163606n;

    /* renamed from: o */
    @NotNull
    public final ClassKind f163607o;

    /* renamed from: p */
    @NotNull
    public final DeserializationContext f163608p;

    /* renamed from: q */
    public final boolean f163609q;

    /* renamed from: r */
    @NotNull
    public final MemberScopeImpl f163610r;

    /* renamed from: s */
    @NotNull
    public final C41294a f163611s;

    /* renamed from: t */
    @NotNull
    public final ScopesHolderForClass<DeserializedClassMemberScope> f163612t;

    /* renamed from: u */
    public final C41295b f163613u;

    /* renamed from: v */
    @NotNull
    public final DeclarationDescriptor f163614v;

    /* renamed from: w */
    @NotNull
    public final NullableLazyValue<ClassConstructorDescriptor> f163615w;

    /* renamed from: x */
    @NotNull
    public final NotNullLazyValue<Collection<ClassConstructorDescriptor>> f163616x;

    /* renamed from: y */
    @NotNull
    public final NullableLazyValue<ClassDescriptor> f163617y;

    /* renamed from: z */
    @NotNull
    public final NotNullLazyValue<Collection<ClassDescriptor>> f163618z;

    /* compiled from: DeserializedClassDescriptor.kt */
    @SourceDebugExtension
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$a */
    public final class C41294a extends AbstractClassTypeConstructor {

        /* renamed from: d */
        @NotNull
        public final NotNullLazyValue<List<TypeParameterDescriptor>> f163624d;

        public C41294a() {
            super(DeserializedClassDescriptor.this.m129224d1().m129096h());
            this.f163624d = DeserializedClassDescriptor.this.m129224d1().m129096h().mo129359e(new C53268j(DeserializedClassDescriptor.this));
        }

        /* renamed from: L */
        public static final List m129250L(DeserializedClassDescriptor deserializedClassDescriptor) {
            return TypeParameterUtilsKt.m124981g(deserializedClassDescriptor);
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractClassTypeConstructor, kotlin.reflect.jvm.internal.impl.types.ClassifierBasedTypeConstructor, kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        /* renamed from: K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public DeserializedClassDescriptor mo124677c() {
            return DeserializedClassDescriptor.this;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        /* renamed from: d */
        public boolean mo124678d() {
            return true;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
        @NotNull
        public List<TypeParameterDescriptor> getParameters() {
            return this.f163624d.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: r */
        public Collection<KotlinType> mo124679r() {
            String strM127888b;
            FqName fqNameM127839a;
            List<ProtoBuf.Type> listM127627o = ProtoTypeTableUtilKt.m127627o(DeserializedClassDescriptor.this.m129225e1(), DeserializedClassDescriptor.this.m129224d1().m129098j());
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(listM127627o, 10));
            Iterator<T> it = listM127627o.iterator();
            while (it.hasNext()) {
                arrayList.add(deserializedClassDescriptor.m129224d1().m129097i().m129182u((ProtoBuf.Type) it.next()));
            }
            List listV0 = CollectionsKt.m123319V0(arrayList, DeserializedClassDescriptor.this.m129224d1().m129091c().m129062c().mo124778c(DeserializedClassDescriptor.this));
            ArrayList<NotFoundClasses.MockClassDescriptor> arrayList2 = new ArrayList();
            Iterator it4 = listV0.iterator();
            while (it4.hasNext()) {
                ClassifierDescriptor classifierDescriptorMo124677c = ((KotlinType) it4.next()).mo128792M0().mo124677c();
                NotFoundClasses.MockClassDescriptor mockClassDescriptor = classifierDescriptorMo124677c instanceof NotFoundClasses.MockClassDescriptor ? (NotFoundClasses.MockClassDescriptor) classifierDescriptorMo124677c : null;
                if (mockClassDescriptor != null) {
                    arrayList2.add(mockClassDescriptor);
                }
            }
            if (!arrayList2.isEmpty()) {
                ErrorReporter errorReporterM129069j = DeserializedClassDescriptor.this.m129224d1().m129091c().m129069j();
                DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                for (NotFoundClasses.MockClassDescriptor mockClassDescriptor2 : arrayList2) {
                    ClassId classIdM128884n = DescriptorUtilsKt.m128884n(mockClassDescriptor2);
                    if (classIdM128884n == null || (fqNameM127839a = classIdM128884n.m127839a()) == null || (strM127888b = fqNameM127839a.m127853b()) == null) {
                        strM127888b = mockClassDescriptor2.getName().m127888b();
                        Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
                    }
                    arrayList3.add(strM127888b);
                }
                errorReporterM129069j.mo125334b(deserializedClassDescriptor2, arrayList3);
            }
            return CollectionsKt.m123352q1(listV0);
        }

        @NotNull
        public String toString() {
            String string = DeserializedClassDescriptor.this.getName().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // kotlin.reflect.jvm.internal.impl.types.AbstractTypeConstructor
        @NotNull
        /* renamed from: v */
        public SupertypeLoopChecker mo124680v() {
            return SupertypeLoopChecker.EMPTY.f161034a;
        }
    }

    /* compiled from: DeserializedClassDescriptor.kt */
    @SourceDebugExtension
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$b */
    public final class C41295b {

        /* renamed from: a */
        @NotNull
        public final Map<Name, ProtoBuf.EnumEntry> f163626a;

        /* renamed from: b */
        @NotNull
        public final MemoizedFunctionToNullable<Name, ClassDescriptor> f163627b;

        /* renamed from: c */
        @NotNull
        public final NotNullLazyValue<Set<Name>> f163628c;

        public C41295b() {
            List<ProtoBuf.EnumEntry> listM126717y0 = DeserializedClassDescriptor.this.m129225e1().m126717y0();
            Intrinsics.checkNotNullExpressionValue(listM126717y0, "getEnumEntryList(...)");
            List<ProtoBuf.EnumEntry> list = listM126717y0;
            LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(list, 10)), 16));
            for (Object obj : list) {
                linkedHashMap.put(NameResolverUtilKt.m129141b(DeserializedClassDescriptor.this.m129224d1().m129095g(), ((ProtoBuf.EnumEntry) obj).m126854B()), obj);
            }
            this.f163626a = linkedHashMap;
            this.f163627b = DeserializedClassDescriptor.this.m129224d1().m129096h().mo129357c(new C53269k(this, DeserializedClassDescriptor.this));
            this.f163628c = DeserializedClassDescriptor.this.m129224d1().m129096h().mo129359e(new C53270l(this));
        }

        /* renamed from: f */
        public static final ClassDescriptor m129255f(C41295b c41295b, DeserializedClassDescriptor deserializedClassDescriptor, Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            ProtoBuf.EnumEntry enumEntry = c41295b.f163626a.get(name);
            if (enumEntry != null) {
                return EnumEntrySyntheticClassDescriptor.m125088L0(deserializedClassDescriptor.m129224d1().m129096h(), deserializedClassDescriptor, name, c41295b.f163628c, new DeserializedAnnotations(deserializedClassDescriptor.m129224d1().m129096h(), new C53271m(deserializedClassDescriptor, enumEntry)), SourceElement.f161032a);
            }
            return null;
        }

        /* renamed from: g */
        public static final List m129256g(DeserializedClassDescriptor deserializedClassDescriptor, ProtoBuf.EnumEntry enumEntry) {
            return CollectionsKt.m123352q1(deserializedClassDescriptor.m129224d1().m129091c().m129063d().mo126282c(deserializedClassDescriptor.m129229i1(), enumEntry));
        }

        /* renamed from: h */
        public static final Set m129257h(C41295b c41295b) {
            return c41295b.m129259e();
        }

        @NotNull
        /* renamed from: d */
        public final Collection<ClassDescriptor> m129258d() {
            Set<Name> setKeySet = this.f163626a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = setKeySet.iterator();
            while (it.hasNext()) {
                ClassDescriptor classDescriptorM129260i = m129260i((Name) it.next());
                if (classDescriptorM129260i != null) {
                    arrayList.add(classDescriptorM129260i);
                }
            }
            return arrayList;
        }

        /* renamed from: e */
        public final Set<Name> m129259e() {
            HashSet hashSet = new HashSet();
            Iterator<KotlinType> it = DeserializedClassDescriptor.this.mo124665o().mo125053f().iterator();
            while (it.hasNext()) {
                for (DeclarationDescriptor declarationDescriptor : ResolutionScope.DefaultImpls.m128978a(it.next().mo126073s(), null, null, 3, null)) {
                    if ((declarationDescriptor instanceof SimpleFunctionDescriptor) || (declarationDescriptor instanceof PropertyDescriptor)) {
                        hashSet.add(((CallableMemberDescriptor) declarationDescriptor).getName());
                    }
                }
            }
            List<ProtoBuf.Function> listM126667D0 = DeserializedClassDescriptor.this.m129225e1().m126667D0();
            Intrinsics.checkNotNullExpressionValue(listM126667D0, "getFunctionList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor = DeserializedClassDescriptor.this;
            Iterator<T> it4 = listM126667D0.iterator();
            while (it4.hasNext()) {
                hashSet.add(NameResolverUtilKt.m129141b(deserializedClassDescriptor.m129224d1().m129095g(), ((ProtoBuf.Function) it4.next()).m126951Z()));
            }
            List<ProtoBuf.Property> listM126681R0 = DeserializedClassDescriptor.this.m129225e1().m126681R0();
            Intrinsics.checkNotNullExpressionValue(listM126681R0, "getPropertyList(...)");
            DeserializedClassDescriptor deserializedClassDescriptor2 = DeserializedClassDescriptor.this;
            Iterator<T> it5 = listM126681R0.iterator();
            while (it5.hasNext()) {
                hashSet.add(NameResolverUtilKt.m129141b(deserializedClassDescriptor2.m129224d1().m129095g(), ((ProtoBuf.Property) it5.next()).m127115Y()));
            }
            return C41082y.m123637m(hashSet, hashSet);
        }

        /* renamed from: i */
        public final ClassDescriptor m129260i(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f163627b.invoke(name);
        }
    }

    /* compiled from: DeserializedClassDescriptor.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$c */
    public /* synthetic */ class C41296c extends FunctionReference implements Function1<ProtoBuf.Type, SimpleType> {
        public C41296c(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "simpleType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(Intrinsics.Kotlin.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "computeValueClassRepresentation$simpleType(Lorg/jetbrains/kotlin/serialization/deserialization/TypeDeserializer;Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final SimpleType invoke(ProtoBuf.Type p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return TypeDeserializer.m129166q((TypeDeserializer) this.receiver, p04, false, 2, null);
        }
    }

    /* compiled from: DeserializedClassDescriptor.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$d */
    public /* synthetic */ class C41297d extends FunctionReference implements Function1<Name, SimpleType> {
        public C41297d(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "getValueClassPropertyType";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(DeserializedClassDescriptor.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final SimpleType invoke(Name p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return ((DeserializedClassDescriptor) this.receiver).m129230j1(p04);
        }
    }

    /* compiled from: DeserializedClassDescriptor.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$e */
    public /* synthetic */ class C41298e extends FunctionReference implements Function1<KotlinTypeRefiner, DeserializedClassMemberScope> {
        public C41298e(Object obj) {
            super(1, obj);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(DeserializedClassMemberScope.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final DeserializedClassMemberScope invoke(KotlinTypeRefiner p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return new DeserializedClassMemberScope((DeserializedClassDescriptor) this.receiver, p04);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedClassDescriptor(@NotNull DeserializationContext outerContext, @NotNull ProtoBuf.Class classProto, @NotNull NameResolver nameResolver, @NotNull BinaryVersion metadataVersion, @NotNull SourceElement sourceElement) {
        MemberScopeImpl staticScopeForKotlinEnum;
        super(outerContext.m129096h(), NameResolverUtilKt.m129140a(nameResolver, classProto.m126664A0()).m127845h());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f163601i = classProto;
        this.f163602j = metadataVersion;
        this.f163603k = sourceElement;
        this.f163604l = NameResolverUtilKt.m129140a(nameResolver, classProto.m126664A0());
        ProtoEnumFlags protoEnumFlags = ProtoEnumFlags.f163564a;
        this.f163605m = protoEnumFlags.m129153b(Flags.f162693e.mo127597d(classProto.m126718z0()));
        this.f163606n = ProtoEnumFlagsUtilsKt.m129156a(protoEnumFlags, Flags.f162692d.mo127597d(classProto.m126718z0()));
        ClassKind classKindM129152a = protoEnumFlags.m129152a(Flags.f162694f.mo127597d(classProto.m126718z0()));
        this.f163607o = classKindM129152a;
        List<ProtoBuf.TypeParameter> listM126692c1 = classProto.m126692c1();
        Intrinsics.checkNotNullExpressionValue(listM126692c1, "getTypeParameterList(...)");
        ProtoBuf.TypeTable typeTableM126693d1 = classProto.m126693d1();
        Intrinsics.checkNotNullExpressionValue(typeTableM126693d1, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(typeTableM126693d1);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f162722b;
        ProtoBuf.VersionRequirementTable versionRequirementTableM126695f1 = classProto.m126695f1();
        Intrinsics.checkNotNullExpressionValue(versionRequirementTableM126695f1, "getVersionRequirementTable(...)");
        DeserializationContext deserializationContextM129090a = outerContext.m129090a(this, listM126692c1, nameResolver, typeTable, companion.m127635a(versionRequirementTableM126695f1), metadataVersion);
        this.f163608p = deserializationContextM129090a;
        Boolean boolMo127597d = Flags.f162701m.mo127597d(classProto.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        boolean zBooleanValue = boolMo127597d.booleanValue();
        this.f163609q = zBooleanValue;
        ClassKind classKind = ClassKind.f160972g;
        if (classKindM129152a == classKind) {
            staticScopeForKotlinEnum = new StaticScopeForKotlinEnum(deserializationContextM129090a.m129096h(), this, zBooleanValue || Intrinsics.m123810e(deserializationContextM129090a.m129091c().m129068i().mo129108a(), Boolean.TRUE));
        } else {
            staticScopeForKotlinEnum = MemberScope.Empty.f163428b;
        }
        this.f163610r = staticScopeForKotlinEnum;
        this.f163611s = new C41294a();
        this.f163612t = ScopesHolderForClass.f161026e.m124964a(this, deserializationContextM129090a.m129096h(), deserializationContextM129090a.m129091c().m129073n().mo129844c(), new C41298e(this));
        this.f163613u = classKindM129152a == classKind ? new C41295b() : null;
        DeclarationDescriptor declarationDescriptorM129093e = outerContext.m129093e();
        this.f163614v = declarationDescriptorM129093e;
        this.f163615w = deserializationContextM129090a.m129096h().mo129361g(new C53254a(this));
        this.f163616x = deserializationContextM129090a.m129096h().mo129359e(new C53256b(this));
        this.f163617y = deserializationContextM129090a.m129096h().mo129361g(new C53258c(this));
        this.f163618z = deserializationContextM129090a.m129096h().mo129359e(new C53260d(this));
        this.f163598A = deserializationContextM129090a.m129096h().mo129361g(new C53262e(this));
        NameResolver nameResolverM129095g = deserializationContextM129090a.m129095g();
        TypeTable typeTableM129098j = deserializationContextM129090a.m129098j();
        DeserializedClassDescriptor deserializedClassDescriptor = declarationDescriptorM129093e instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) declarationDescriptorM129093e : null;
        this.f163599B = new ProtoContainer.Class(classProto, nameResolverM129095g, typeTableM129098j, sourceElement, deserializedClassDescriptor != null ? deserializedClassDescriptor.f163599B : null);
        this.f163600C = !Flags.f162691c.mo127597d(classProto.m126718z0()).booleanValue() ? Annotations.f161070o0.m125012b() : new NonEmptyDeserializedAnnotations(deserializationContextM129090a.m129096h(), new C53264f(this));
    }

    /* renamed from: U0 */
    public static final List m129212U0(DeserializedClassDescriptor deserializedClassDescriptor) {
        return CollectionsKt.m123352q1(deserializedClassDescriptor.f163608p.m129091c().m129063d().mo126281b(deserializedClassDescriptor.f163599B));
    }

    /* renamed from: V0 */
    public static final ClassDescriptor m129213V0(DeserializedClassDescriptor deserializedClassDescriptor) {
        return deserializedClassDescriptor.m129218W0();
    }

    /* renamed from: c1 */
    public static final Collection m129214c1(DeserializedClassDescriptor deserializedClassDescriptor) {
        return deserializedClassDescriptor.m129219X0();
    }

    /* renamed from: l1 */
    public static final ClassConstructorDescriptor m129215l1(DeserializedClassDescriptor deserializedClassDescriptor) {
        return deserializedClassDescriptor.m129220Y0();
    }

    /* renamed from: m1 */
    public static final Collection m129216m1(DeserializedClassDescriptor deserializedClassDescriptor) {
        return deserializedClassDescriptor.m129222a1();
    }

    /* renamed from: n1 */
    public static final ValueClassRepresentation m129217n1(DeserializedClassDescriptor deserializedClassDescriptor) {
        return deserializedClassDescriptor.m129223b1();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: A */
    public ClassConstructorDescriptor mo124646A() {
        return this.f163615w.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: I0 */
    public boolean mo124647I0() {
        Boolean boolMo127597d = Flags.f162696h.mo127597d(this.f163601i.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    /* renamed from: W0 */
    public final ClassDescriptor m129218W0() {
        if (!this.f163601i.m126696g1()) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo125812f = m129226f1().mo125812f(NameResolverUtilKt.m129141b(this.f163608p.m129095g(), this.f163601i.m126702m0()), NoLookupLocation.f161482u);
        if (classifierDescriptorMo125812f instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo125812f;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: X */
    public Collection<ClassDescriptor> mo124655X() {
        return this.f163618z.invoke();
    }

    /* renamed from: X0 */
    public final Collection<ClassConstructorDescriptor> m129219X0() {
        return CollectionsKt.m123319V0(CollectionsKt.m123319V0(m129221Z0(), C41063f.m123531r(mo124646A())), this.f163608p.m129091c().m129062c().mo124777b(this));
    }

    /* renamed from: Y0 */
    public final ClassConstructorDescriptor m129220Y0() {
        Object next;
        if (this.f163607o.m124828b()) {
            ClassConstructorDescriptorImpl classConstructorDescriptorImplM128577l = DescriptorFactory.m128577l(this, SourceElement.f161032a);
            classConstructorDescriptorImplM128577l.m125131g1(mo124825t());
            return classConstructorDescriptorImplM128577l;
        }
        List<ProtoBuf.Constructor> listM126707p0 = this.f163601i.m126707p0();
        Intrinsics.checkNotNullExpressionValue(listM126707p0, "getConstructorList(...)");
        Iterator<T> it = listM126707p0.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!Flags.f162702n.mo127597d(((ProtoBuf.Constructor) next).m126767F()).booleanValue()) {
                break;
            }
        }
        ProtoBuf.Constructor constructor = (ProtoBuf.Constructor) next;
        if (constructor != null) {
            return this.f163608p.m129094f().m129135r(constructor, true);
        }
        return null;
    }

    /* renamed from: Z0 */
    public final List<ClassConstructorDescriptor> m129221Z0() {
        List<ProtoBuf.Constructor> listM126707p0 = this.f163601i.m126707p0();
        Intrinsics.checkNotNullExpressionValue(listM126707p0, "getConstructorList(...)");
        ArrayList<ProtoBuf.Constructor> arrayList = new ArrayList();
        for (Object obj : listM126707p0) {
            Boolean boolMo127597d = Flags.f162702n.mo127597d(((ProtoBuf.Constructor) obj).m126767F());
            Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
            if (boolMo127597d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        for (ProtoBuf.Constructor constructor : arrayList) {
            MemberDeserializer memberDeserializerM129094f = this.f163608p.m129094f();
            Intrinsics.m123812g(constructor);
            arrayList2.add(memberDeserializerM129094f.m129135r(constructor, false));
        }
        return arrayList2;
    }

    /* renamed from: a1 */
    public final Collection<ClassDescriptor> m129222a1() {
        if (this.f163605m != Modality.f161005f) {
            return C41063f.m123527n();
        }
        List<Integer> listM126682S0 = this.f163601i.m126682S0();
        Intrinsics.m123812g(listM126682S0);
        if (listM126682S0.isEmpty()) {
            return CliSealedClassInheritorsProvider.f163267a.m128547a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listM126682S0) {
            DeserializationComponents deserializationComponentsM129091c = this.f163608p.m129091c();
            NameResolver nameResolverM129095g = this.f163608p.m129095g();
            Intrinsics.m123812g(num);
            ClassDescriptor classDescriptorM129061b = deserializationComponentsM129091c.m129061b(NameResolverUtilKt.m129140a(nameResolverM129095g, num.intValue()));
            if (classDescriptorM129061b != null) {
                arrayList.add(classDescriptorM129061b);
            }
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorNonRoot, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    @NotNull
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        return this.f163614v;
    }

    /* renamed from: b1 */
    public final ValueClassRepresentation<SimpleType> m129223b1() {
        if (!isInline() && !mo124672v()) {
            return null;
        }
        ValueClassRepresentation<SimpleType> valueClassRepresentationM129186a = ValueClassUtilKt.m129186a(this.f163601i, this.f163608p.m129095g(), this.f163608p.m129098j(), new C41296c(this.f163608p.m129097i()), new C41297d(this));
        if (valueClassRepresentationM129186a != null) {
            return valueClassRepresentationM129186a;
        }
        if (this.f163602j.m127590c(1, 5, 1)) {
            return null;
        }
        ClassConstructorDescriptor classConstructorDescriptorMo124646A = mo124646A();
        if (classConstructorDescriptorMo124646A == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List<ValueParameterDescriptor> listMo124814j = classConstructorDescriptorMo124646A.mo124814j();
        Intrinsics.checkNotNullExpressionValue(listMo124814j, "getValueParameters(...)");
        Name name = ((ValueParameterDescriptor) CollectionsKt.m123361v0(listMo124814j)).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        SimpleType simpleTypeM129230j1 = m129230j1(name);
        if (simpleTypeM129230j1 != null) {
            return new InlineClassRepresentation(name, simpleTypeM129230j1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    @NotNull
    /* renamed from: d1 */
    public final DeserializationContext m129224d1() {
        return this.f163608p;
    }

    @NotNull
    /* renamed from: e1 */
    public final ProtoBuf.Class m129225e1() {
        return this.f163601i;
    }

    /* renamed from: f1 */
    public final DeserializedClassMemberScope m129226f1() {
        return (DeserializedClassMemberScope) this.f163612t.m124962c(this.f163608p.m129091c().m129073n().mo129844c());
    }

    @NotNull
    /* renamed from: g1 */
    public final BinaryVersion m129227g1() {
        return this.f163602j;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotated
    @NotNull
    public Annotations getAnnotations() {
        return this.f163600C;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithVisibility
    @NotNull
    public DescriptorVisibility getVisibility() {
        return this.f163606n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h */
    public ClassKind mo124659h() {
        return this.f163607o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: h1, reason: merged with bridge method [inline-methods] */
    public MemberScopeImpl mo124671u0() {
        return this.f163610r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorWithSource
    @NotNull
    /* renamed from: i */
    public SourceElement mo124660i() {
        return this.f163603k;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: i0 */
    public ValueClassRepresentation<SimpleType> mo124661i0() {
        return this.f163598A.invoke();
    }

    @NotNull
    /* renamed from: i1 */
    public final ProtoContainer.Class m129229i1() {
        return this.f163599B;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    public boolean isExternal() {
        Boolean boolMo127597d = Flags.f162697i.mo127597d(this.f163601i.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    public boolean isInline() {
        return Flags.f162699k.mo127597d(this.f163601i.m126718z0()).booleanValue() && this.f163602j.m127592e(1, 4, 1);
    }

    /* renamed from: j1 */
    public final SimpleType m129230j1(Name name) {
        Iterator<T> it = m129226f1().mo125095c(name, NoLookupLocation.f161482u).iterator();
        boolean z14 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z14) {
                    break;
                }
            } else {
                Object next = it.next();
                if (((PropertyDescriptor) next).mo124813h0() == null) {
                    if (z14) {
                        break;
                    }
                    z14 = true;
                    obj = next;
                }
            }
        }
        obj = null;
        PropertyDescriptor propertyDescriptor = (PropertyDescriptor) obj;
        return (SimpleType) (propertyDescriptor != null ? propertyDescriptor.getType() : null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: k0 */
    public boolean mo124662k0() {
        return false;
    }

    /* renamed from: k1 */
    public final boolean m129231k1(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m129226f1().m129273t().contains(name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    @NotNull
    /* renamed from: l */
    public Modality mo124663l() {
        return this.f163605m;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: l0 */
    public List<ReceiverParameterDescriptor> mo124824l0() {
        List<ProtoBuf.Type> listM127614b = ProtoTypeTableUtilKt.m127614b(this.f163601i, this.f163608p.m129098j());
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM127614b, 10));
        Iterator<T> it = listM127614b.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReceiverParameterDescriptorImpl(mo124823W(), new ContextClassReceiver(this, this.f163608p.m129097i().m129182u((ProtoBuf.Type) it.next()), null, null), Annotations.f161070o0.m125012b()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: n0 */
    public boolean mo124664n0() {
        return Flags.f162694f.mo127597d(this.f163601i.m126718z0()) == ProtoBuf.Class.Kind.COMPANION_OBJECT;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: o */
    public TypeConstructor mo124665o() {
        return this.f163611s;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    @NotNull
    /* renamed from: p */
    public Collection<ClassConstructorDescriptor> mo124666p() {
        return this.f163616x.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: p0 */
    public boolean mo124667p0() {
        Boolean boolMo127597d = Flags.f162700l.mo127597d(this.f163601i.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptor
    @NotNull
    /* renamed from: s0 */
    public MemberScope mo124668s0(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f163612t.m124962c(kotlinTypeRefiner);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor
    /* renamed from: t0 */
    public boolean mo124669t0() {
        Boolean boolMo127597d = Flags.f162698j.mo127597d(this.f163601i.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("deserialized ");
        sb4.append(mo124669t0() ? "expect " : "");
        sb4.append("class ");
        sb4.append(getName());
        return sb4.toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor, kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    @NotNull
    /* renamed from: u */
    public List<TypeParameterDescriptor> mo124670u() {
        return this.f163608p.m129097i().m129177m();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v */
    public boolean mo124672v() {
        return Flags.f162699k.mo127597d(this.f163601i.m126718z0()).booleanValue() && this.f163602j.m127590c(1, 4, 2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor
    /* renamed from: v0 */
    public ClassDescriptor mo124673v0() {
        return this.f163617y.invoke();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptorWithTypeParameters
    /* renamed from: y */
    public boolean mo124674y() {
        Boolean boolMo127597d = Flags.f162695g.mo127597d(this.f163601i.m126718z0());
        Intrinsics.checkNotNullExpressionValue(boolMo127597d, "get(...)");
        return boolMo127597d.booleanValue();
    }

    /* compiled from: DeserializedClassDescriptor.kt */
    @SourceDebugExtension
    public final class DeserializedClassMemberScope extends DeserializedMemberScope {

        /* renamed from: g */
        @NotNull
        public final KotlinTypeRefiner f163619g;

        /* renamed from: h */
        @NotNull
        public final NotNullLazyValue<Collection<DeclarationDescriptor>> f163620h;

        /* renamed from: i */
        @NotNull
        public final NotNullLazyValue<Collection<KotlinType>> f163621i;

        /* renamed from: j */
        public final /* synthetic */ DeserializedClassDescriptor f163622j;

        public DeserializedClassMemberScope(@NotNull DeserializedClassDescriptor deserializedClassDescriptor, KotlinTypeRefiner kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f163622j = deserializedClassDescriptor;
            DeserializationContext deserializationContextM129224d1 = deserializedClassDescriptor.m129224d1();
            List<ProtoBuf.Function> listM126667D0 = deserializedClassDescriptor.m129225e1().m126667D0();
            Intrinsics.checkNotNullExpressionValue(listM126667D0, "getFunctionList(...)");
            List<ProtoBuf.Property> listM126681R0 = deserializedClassDescriptor.m129225e1().m126681R0();
            Intrinsics.checkNotNullExpressionValue(listM126681R0, "getPropertyList(...)");
            List<ProtoBuf.TypeAlias> listM126689Z0 = deserializedClassDescriptor.m129225e1().m126689Z0();
            Intrinsics.checkNotNullExpressionValue(listM126689Z0, "getTypeAliasList(...)");
            List<Integer> listM126678O0 = deserializedClassDescriptor.m129225e1().m126678O0();
            Intrinsics.checkNotNullExpressionValue(listM126678O0, "getNestedClassNameList(...)");
            List<Integer> list = listM126678O0;
            NameResolver nameResolverM129095g = deserializedClassDescriptor.m129224d1().m129095g();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(NameResolverUtilKt.m129141b(nameResolverM129095g, ((Number) it.next()).intValue()));
            }
            super(deserializationContextM129224d1, listM126667D0, listM126681R0, listM126689Z0, new C53265g(arrayList));
            this.f163619g = kotlinTypeRefiner;
            this.f163620h = m129272s().m129096h().mo129359e(new C53266h(this));
            this.f163621i = m129272s().m129096h().mo129359e(new C53267i(this));
        }

        /* renamed from: F */
        public static final Collection m129236F(DeserializedClassMemberScope deserializedClassMemberScope) {
            return deserializedClassMemberScope.m129269m(DescriptorKindFilter.f163402o, MemberScope.f163425a.m128976c(), NoLookupLocation.f161477p);
        }

        /* renamed from: J */
        public static final Collection m129237J(DeserializedClassMemberScope deserializedClassMemberScope) {
            return deserializedClassMemberScope.f163619g.mo129817g(deserializedClassMemberScope.m129240H());
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: A */
        public boolean mo129238A(@NotNull SimpleFunctionDescriptor function) {
            Intrinsics.checkNotNullParameter(function, "function");
            return m129272s().m129091c().m129079t().mo124776a(this.f163622j, function);
        }

        /* renamed from: G */
        public final <D extends CallableMemberDescriptor> void m129239G(Name name, Collection<? extends D> collection, final List<D> list) {
            m129272s().m129091c().m129073n().mo129843b().m128679v(name, collection, new ArrayList(list), m129240H(), new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor$DeserializedClassMemberScope$generateFakeOverrides$1
                @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                /* renamed from: a */
                public void mo125108a(CallableMemberDescriptor fakeOverride) {
                    Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                    OverridingUtil.m128649K(fakeOverride, null);
                    list.add(fakeOverride);
                }

                @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                /* renamed from: e */
                public void mo125109e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                    Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                    Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                    if (fromCurrent instanceof FunctionDescriptorImpl) {
                        ((FunctionDescriptorImpl) fromCurrent).m125120U0(DeserializedDeclarationsFromSupertypeConflictDataKey.f160998a, fromSuper);
                    }
                }
            });
        }

        /* renamed from: H */
        public final DeserializedClassDescriptor m129240H() {
            return this.f163622j;
        }

        /* renamed from: I */
        public void m129241I(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            UtilsKt.m125461a(m129272s().m129091c().m129075p(), location, m129240H(), name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: b */
        public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m129241I(name, location);
            return super.mo125094b(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
        @NotNull
        /* renamed from: c */
        public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m129241I(name, location);
            return super.mo125095c(name, location);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        /* renamed from: f */
        public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
            ClassDescriptor classDescriptorM129260i;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m129241I(name, location);
            C41295b c41295b = m129240H().f163613u;
            return (c41295b == null || (classDescriptorM129260i = c41295b.m129260i(name)) == null) ? super.mo125812f(name, location) : classDescriptorM129260i;
        }

        @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
        @NotNull
        /* renamed from: g */
        public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            return this.f163620h.invoke();
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: j */
        public void mo129242j(@NotNull Collection<DeclarationDescriptor> result, @NotNull Function1<? super Name, Boolean> nameFilter) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            C41295b c41295b = m129240H().f163613u;
            List listM129258d = c41295b != null ? c41295b.m129258d() : null;
            if (listM129258d == null) {
                listM129258d = C41063f.m123527n();
            }
            result.addAll(listM129258d);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: n */
        public void mo129243n(@NotNull Name name, @NotNull List<SimpleFunctionDescriptor> functions) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType> it = this.f163621i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo126073s().mo125094b(name, NoLookupLocation.f161476o));
            }
            functions.addAll(m129272s().m129091c().m129062c().mo124779d(name, this.f163622j));
            m129239G(name, arrayList, functions);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: o */
        public void mo129244o(@NotNull Name name, @NotNull List<PropertyDescriptor> descriptors) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator<KotlinType> it = this.f163621i.invoke().iterator();
            while (it.hasNext()) {
                arrayList.addAll(it.next().mo126073s().mo125095c(name, NoLookupLocation.f161476o));
            }
            m129239G(name, arrayList, descriptors);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: p */
        public ClassId mo129245p(@NotNull Name name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f163622j.f163604l.m127841d(name);
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        /* renamed from: v */
        public Set<Name> mo129246v() {
            List<KotlinType> listMo125053f = m129240H().f163611s.mo125053f();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo125053f.iterator();
            while (it.hasNext()) {
                Set<Name> setMo125097e = ((KotlinType) it.next()).mo126073s().mo125097e();
                if (setMo125097e == null) {
                    return null;
                }
                C41068k.m123544E(linkedHashSet, setMo125097e);
            }
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: w */
        public Set<Name> mo129247w() {
            List<KotlinType> listMo125053f = m129240H().f163611s.mo125053f();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo125053f.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(linkedHashSet, ((KotlinType) it.next()).mo126073s().mo125093a());
            }
            linkedHashSet.addAll(m129272s().m129091c().m129062c().mo124780e(this.f163622j));
            return linkedHashSet;
        }

        @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
        @NotNull
        /* renamed from: x */
        public Set<Name> mo129248x() {
            List<KotlinType> listMo125053f = m129240H().f163611s.mo125053f();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator<T> it = listMo125053f.iterator();
            while (it.hasNext()) {
                C41068k.m123544E(linkedHashSet, ((KotlinType) it.next()).mo126073s().mo125096d());
            }
            return linkedHashSet;
        }

        /* renamed from: B */
        public static final List m129232B(List list) {
            return list;
        }
    }
}
