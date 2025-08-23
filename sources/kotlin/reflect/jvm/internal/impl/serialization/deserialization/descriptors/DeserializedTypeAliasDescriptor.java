package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterUtilsKt;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedMemberDescriptor.kt */
/* loaded from: classes11.dex */
public final class DeserializedTypeAliasDescriptor extends AbstractTypeAliasDescriptor implements DeserializedMemberDescriptor {

    /* renamed from: n */
    @NotNull
    public final ProtoBuf.TypeAlias f163680n;

    /* renamed from: o */
    @NotNull
    public final NameResolver f163681o;

    /* renamed from: p */
    @NotNull
    public final TypeTable f163682p;

    /* renamed from: q */
    @NotNull
    public final VersionRequirementTable f163683q;

    /* renamed from: r */
    public final DeserializedContainerSource f163684r;

    /* renamed from: s */
    public SimpleType f163685s;

    /* renamed from: t */
    public SimpleType f163686t;

    /* renamed from: u */
    public List<? extends TypeParameterDescriptor> f163687u;

    /* renamed from: v */
    public SimpleType f163688v;

    /* JADX WARN: Illegal instructions before constructor call */
    public DeserializedTypeAliasDescriptor(@NotNull StorageManager storageManager, @NotNull DeclarationDescriptor containingDeclaration, @NotNull Annotations annotations, @NotNull Name name, @NotNull DescriptorVisibility visibility, @NotNull ProtoBuf.TypeAlias proto, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull VersionRequirementTable versionRequirementTable, DeserializedContainerSource deserializedContainerSource) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        SourceElement NO_SOURCE = SourceElement.f161032a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        super(storageManager, containingDeclaration, annotations, name, NO_SOURCE, visibility);
        this.f163680n = proto;
        this.f163681o = nameResolver;
        this.f163682p = typeTable;
        this.f163683q = versionRequirementTable;
        this.f163684r = deserializedContainerSource;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    @NotNull
    /* renamed from: B */
    public TypeTable mo129195B() {
        return this.f163682p;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    @NotNull
    /* renamed from: B0 */
    public SimpleType mo124968B0() {
        SimpleType simpleType = this.f163685s;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m123828w("underlyingType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.AbstractTypeAliasDescriptor
    @NotNull
    /* renamed from: R0 */
    public List<TypeParameterDescriptor> mo125048R0() {
        List list = this.f163687u;
        if (list != null) {
            return list;
        }
        Intrinsics.m123828w("typeConstructorParameters");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    @NotNull
    /* renamed from: U0, reason: merged with bridge method [inline-methods] */
    public ProtoBuf.TypeAlias mo129196M() {
        return this.f163680n;
    }

    @NotNull
    /* renamed from: V0 */
    public VersionRequirementTable m129341V0() {
        return this.f163683q;
    }

    /* renamed from: W0 */
    public final void m129342W0(@NotNull List<? extends TypeParameterDescriptor> declaredTypeParameters, @NotNull SimpleType underlyingType, @NotNull SimpleType expandedType) {
        Intrinsics.checkNotNullParameter(declaredTypeParameters, "declaredTypeParameters");
        Intrinsics.checkNotNullParameter(underlyingType, "underlyingType");
        Intrinsics.checkNotNullParameter(expandedType, "expandedType");
        m125049S0(declaredTypeParameters);
        this.f163685s = underlyingType;
        this.f163686t = expandedType;
        this.f163687u = TypeParameterUtilsKt.m124981g(this);
        this.f163688v = m125045M0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.Substitutable
    @NotNull
    /* renamed from: X0, reason: merged with bridge method [inline-methods] */
    public TypeAliasDescriptor mo124820c(@NotNull TypeSubstitutor substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        if (substitutor.m129687k()) {
            return this;
        }
        StorageManager storageManagerM125050f0 = m125050f0();
        DeclarationDescriptor declarationDescriptorMo124658b = mo124658b();
        Intrinsics.checkNotNullExpressionValue(declarationDescriptorMo124658b, "getContainingDeclaration(...)");
        Annotations annotations = getAnnotations();
        Intrinsics.checkNotNullExpressionValue(annotations, "<get-annotations>(...)");
        Name name = getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        DeserializedTypeAliasDescriptor deserializedTypeAliasDescriptor = new DeserializedTypeAliasDescriptor(storageManagerM125050f0, declarationDescriptorMo124658b, annotations, name, getVisibility(), mo129196M(), mo129197c0(), mo129195B(), m129341V0(), mo129198d0());
        List<TypeParameterDescriptor> listMo124670u = mo124670u();
        SimpleType simpleTypeMo124968B0 = mo124968B0();
        Variance variance = Variance.f163859h;
        KotlinType kotlinTypeM129689n = substitutor.m129689n(simpleTypeMo124968B0, variance);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129689n, "safeSubstitute(...)");
        SimpleType simpleTypeM129669a = TypeSubstitutionKt.m129669a(kotlinTypeM129689n);
        KotlinType kotlinTypeM129689n2 = substitutor.m129689n(mo124969b0(), variance);
        Intrinsics.checkNotNullExpressionValue(kotlinTypeM129689n2, "safeSubstitute(...)");
        deserializedTypeAliasDescriptor.m129342W0(listMo124670u, simpleTypeM129669a, TypeSubstitutionKt.m129669a(kotlinTypeM129689n2));
        return deserializedTypeAliasDescriptor;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    @NotNull
    /* renamed from: b0 */
    public SimpleType mo124969b0() {
        SimpleType simpleType = this.f163686t;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m123828w("expandedType");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    @NotNull
    /* renamed from: c0 */
    public NameResolver mo129197c0() {
        return this.f163681o;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberDescriptor
    /* renamed from: d0 */
    public DeserializedContainerSource mo129198d0() {
        return this.f163684r;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor
    /* renamed from: m */
    public ClassDescriptor mo124970m() {
        if (KotlinTypeKt.m129553a(mo124969b0())) {
            return null;
        }
        ClassifierDescriptor classifierDescriptorMo124677c = mo124969b0().mo128792M0().mo124677c();
        if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
            return (ClassDescriptor) classifierDescriptorMo124677c;
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor
    @NotNull
    /* renamed from: t */
    public SimpleType mo124825t() {
        SimpleType simpleType = this.f163688v;
        if (simpleType != null) {
            return simpleType;
        }
        Intrinsics.m123828w("defaultTypeImpl");
        return null;
    }
}
