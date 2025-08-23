package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.C41068k;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.deserialization.ClassDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.incremental.UtilsKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolver;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.TypeTable;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.VersionRequirementTable;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.DescriptorKindFilter;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationContext;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedPackageMemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class DeserializedPackageMemberScope extends DeserializedMemberScope {

    /* renamed from: g */
    @NotNull
    public final PackageFragmentDescriptor f163667g;

    /* renamed from: h */
    @NotNull
    public final String f163668h;

    /* renamed from: i */
    @NotNull
    public final FqName f163669i;

    public DeserializedPackageMemberScope(@NotNull PackageFragmentDescriptor packageDescriptor, @NotNull ProtoBuf.Package proto, @NotNull NameResolver nameResolver, @NotNull BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource, @NotNull DeserializationComponents components, @NotNull String debugName, @NotNull Function0<? extends Collection<Name>> classNames) {
        Intrinsics.checkNotNullParameter(packageDescriptor, "packageDescriptor");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(components, "components");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(classNames, "classNames");
        ProtoBuf.TypeTable typeTableM127027R = proto.m127027R();
        Intrinsics.checkNotNullExpressionValue(typeTableM127027R, "getTypeTable(...)");
        TypeTable typeTable = new TypeTable(typeTableM127027R);
        VersionRequirementTable.Companion companion = VersionRequirementTable.f162722b;
        ProtoBuf.VersionRequirementTable versionRequirementTableM127028S = proto.m127028S();
        Intrinsics.checkNotNullExpressionValue(versionRequirementTableM127028S, "getVersionRequirementTable(...)");
        DeserializationContext deserializationContextM129060a = components.m129060a(packageDescriptor, nameResolver, typeTable, companion.m127635a(versionRequirementTableM127028S), metadataVersion, deserializedContainerSource);
        List<ProtoBuf.Function> listM127020K = proto.m127020K();
        Intrinsics.checkNotNullExpressionValue(listM127020K, "getFunctionList(...)");
        List<ProtoBuf.Property> listM127023N = proto.m127023N();
        Intrinsics.checkNotNullExpressionValue(listM127023N, "getPropertyList(...)");
        List<ProtoBuf.TypeAlias> listM127026Q = proto.m127026Q();
        Intrinsics.checkNotNullExpressionValue(listM127026Q, "getTypeAliasList(...)");
        super(deserializationContextM129060a, listM127020K, listM127023N, listM127026Q, classNames);
        this.f163667g = packageDescriptor;
        this.f163668h = debugName;
        this.f163669i = packageDescriptor.mo124932e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: B, reason: merged with bridge method [inline-methods] */
    public List<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        Collection<DeclarationDescriptor> collectionM129269m = m129269m(kindFilter, nameFilter, NoLookupLocation.f161477p);
        Iterable<ClassDescriptorFactory> iterableM129071l = m129272s().m129091c().m129071l();
        ArrayList arrayList = new ArrayList();
        Iterator<ClassDescriptorFactory> it = iterableM129071l.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList, it.next().mo124639c(this.f163669i));
        }
        return CollectionsKt.m123319V0(collectionM129269m, arrayList);
    }

    /* renamed from: C */
    public void m129335C(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        UtilsKt.m125462b(m129272s().m129091c().m129075p(), location, this.f163667g, name);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public ClassifierDescriptor mo125812f(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m129335C(name, location);
        return super.mo125812f(name, location);
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* renamed from: j */
    public void mo129242j(@NotNull Collection<DeclarationDescriptor> result, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: p */
    public ClassId mo129245p(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new ClassId(this.f163669i, name);
    }

    @NotNull
    public String toString() {
        return this.f163668h;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* renamed from: v */
    public Set<Name> mo129246v() {
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: w */
    public Set<Name> mo129247w() {
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    @NotNull
    /* renamed from: x */
    public Set<Name> mo129248x() {
        return C41081x.m123629e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedMemberScope
    /* renamed from: z */
    public boolean mo129276z(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (super.mo129276z(name)) {
            return true;
        }
        Iterable<ClassDescriptorFactory> iterableM129071l = m129272s().m129091c().m129071l();
        if ((iterableM129071l instanceof Collection) && ((Collection) iterableM129071l).isEmpty()) {
            return false;
        }
        Iterator<ClassDescriptorFactory> it = iterableM129071l.iterator();
        while (it.hasNext()) {
            if (it.next().mo124637a(this.f163669i, name)) {
                return true;
            }
        }
        return false;
    }
}
