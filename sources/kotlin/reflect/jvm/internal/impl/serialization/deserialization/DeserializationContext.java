package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionSpecificBehaviorKt;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;

/* compiled from: context.kt */
/* loaded from: classes11.dex */
public final class DeserializationContext {

    /* renamed from: a */
    @NotNull
    public final DeserializationComponents f163520a;

    /* renamed from: b */
    @NotNull
    public final NameResolver f163521b;

    /* renamed from: c */
    @NotNull
    public final DeclarationDescriptor f163522c;

    /* renamed from: d */
    @NotNull
    public final TypeTable f163523d;

    /* renamed from: e */
    @NotNull
    public final VersionRequirementTable f163524e;

    /* renamed from: f */
    @NotNull
    public final BinaryVersion f163525f;

    /* renamed from: g */
    public final DeserializedContainerSource f163526g;

    /* renamed from: h */
    @NotNull
    public final TypeDeserializer f163527h;

    /* renamed from: i */
    @NotNull
    public final MemberDeserializer f163528i;

    public DeserializationContext(@NotNull DeserializationComponents components, @NotNull NameResolver nameResolver, @NotNull DeclarationDescriptor containingDeclaration, @NotNull TypeTable typeTable, @NotNull VersionRequirementTable versionRequirementTable, @NotNull BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, TypeDeserializer typeDeserializer, @NotNull List<ProtoBuf.TypeParameter> typeParameters) {
        String strMo126366a;
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(containingDeclaration, "containingDeclaration");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
        this.f163520a = components;
        this.f163521b = nameResolver;
        this.f163522c = containingDeclaration;
        this.f163523d = typeTable;
        this.f163524e = versionRequirementTable;
        this.f163525f = metadataVersion;
        this.f163526g = deserializedContainerSource;
        this.f163527h = new TypeDeserializer(this, typeDeserializer, typeParameters, "Deserializer for \"" + containingDeclaration.getName() + '\"', (deserializedContainerSource == null || (strMo126366a = deserializedContainerSource.mo126366a()) == null) ? "[container not found]" : strMo126366a);
        this.f163528i = new MemberDeserializer(this);
    }

    /* renamed from: b */
    public static /* synthetic */ DeserializationContext m129089b(DeserializationContext deserializationContext, DeclarationDescriptor declarationDescriptor, List list, NameResolver nameResolver, TypeTable typeTable, VersionRequirementTable versionRequirementTable, BinaryVersion binaryVersion, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            nameResolver = deserializationContext.f163521b;
        }
        NameResolver nameResolver2 = nameResolver;
        if ((i14 & 8) != 0) {
            typeTable = deserializationContext.f163523d;
        }
        TypeTable typeTable2 = typeTable;
        if ((i14 & 16) != 0) {
            versionRequirementTable = deserializationContext.f163524e;
        }
        VersionRequirementTable versionRequirementTable2 = versionRequirementTable;
        if ((i14 & 32) != 0) {
            binaryVersion = deserializationContext.f163525f;
        }
        return deserializationContext.m129090a(declarationDescriptor, list, nameResolver2, typeTable2, versionRequirementTable2, binaryVersion);
    }

    @NotNull
    /* renamed from: a */
    public final DeserializationContext m129090a(@NotNull DeclarationDescriptor descriptor, @NotNull List<ProtoBuf.TypeParameter> typeParameterProtos, @NotNull NameResolver nameResolver, @NotNull TypeTable typeTable, @NotNull VersionRequirementTable versionRequirementTable, @NotNull BinaryVersion metadataVersion) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(versionRequirementTable, "versionRequirementTable");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        return new DeserializationContext(this.f163520a, nameResolver, descriptor, typeTable, VersionSpecificBehaviorKt.m127638b(metadataVersion) ? versionRequirementTable : this.f163524e, metadataVersion, this.f163526g, this.f163527h, typeParameterProtos);
    }

    @NotNull
    /* renamed from: c */
    public final DeserializationComponents m129091c() {
        return this.f163520a;
    }

    /* renamed from: d */
    public final DeserializedContainerSource m129092d() {
        return this.f163526g;
    }

    @NotNull
    /* renamed from: e */
    public final DeclarationDescriptor m129093e() {
        return this.f163522c;
    }

    @NotNull
    /* renamed from: f */
    public final MemberDeserializer m129094f() {
        return this.f163528i;
    }

    @NotNull
    /* renamed from: g */
    public final NameResolver m129095g() {
        return this.f163521b;
    }

    @NotNull
    /* renamed from: h */
    public final StorageManager m129096h() {
        return this.f163520a.m129080u();
    }

    @NotNull
    /* renamed from: i */
    public final TypeDeserializer m129097i() {
        return this.f163527h;
    }

    @NotNull
    /* renamed from: j */
    public final TypeTable m129098j() {
        return this.f163523d;
    }

    @NotNull
    /* renamed from: k */
    public final VersionRequirementTable m129099k() {
        return this.f163524e;
    }
}
