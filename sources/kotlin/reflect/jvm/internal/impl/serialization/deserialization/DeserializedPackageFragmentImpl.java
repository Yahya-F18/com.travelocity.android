package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.BinaryVersion;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.NameResolverImpl;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerSource;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedPackageMemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import lv3.C45451c;
import lv3.C45452d;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeserializedPackageFragmentImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class DeserializedPackageFragmentImpl extends DeserializedPackageFragment {

    /* renamed from: k */
    @NotNull
    public final BinaryVersion f163531k;

    /* renamed from: l */
    public final DeserializedContainerSource f163532l;

    /* renamed from: m */
    @NotNull
    public final NameResolverImpl f163533m;

    /* renamed from: n */
    @NotNull
    public final ProtoBasedClassDataFinder f163534n;

    /* renamed from: o */
    public ProtoBuf.PackageFragment f163535o;

    /* renamed from: p */
    public MemberScope f163536p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DeserializedPackageFragmentImpl(@NotNull FqName fqName, @NotNull StorageManager storageManager, @NotNull ModuleDescriptor module, @NotNull ProtoBuf.PackageFragment proto, @NotNull BinaryVersion metadataVersion, DeserializedContainerSource deserializedContainerSource) {
        super(fqName, storageManager, module);
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        this.f163531k = metadataVersion;
        this.f163532l = deserializedContainerSource;
        ProtoBuf.StringTable stringTableM127065K = proto.m127065K();
        Intrinsics.checkNotNullExpressionValue(stringTableM127065K, "getStrings(...)");
        ProtoBuf.QualifiedNameTable qualifiedNameTableM127064J = proto.m127064J();
        Intrinsics.checkNotNullExpressionValue(qualifiedNameTableM127064J, "getQualifiedNames(...)");
        NameResolverImpl nameResolverImpl = new NameResolverImpl(stringTableM127065K, qualifiedNameTableM127064J);
        this.f163533m = nameResolverImpl;
        this.f163534n = new ProtoBasedClassDataFinder(proto, nameResolverImpl, metadataVersion, new C45451c(this));
        this.f163535o = proto;
    }

    /* renamed from: O0 */
    public static final SourceElement m129105O0(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl, ClassId it) {
        Intrinsics.checkNotNullParameter(it, "it");
        DeserializedContainerSource deserializedContainerSource = deserializedPackageFragmentImpl.f163532l;
        if (deserializedContainerSource != null) {
            return deserializedContainerSource;
        }
        SourceElement NO_SOURCE = SourceElement.f161032a;
        Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
        return NO_SOURCE;
    }

    /* renamed from: Q0 */
    public static final Collection m129106Q0(DeserializedPackageFragmentImpl deserializedPackageFragmentImpl) {
        Collection<ClassId> collectionM129142b = deserializedPackageFragmentImpl.mo129100J0().m129142b();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionM129142b) {
            ClassId classId = (ClassId) obj;
            if (!classId.m127847j() && !ClassDeserializer.f163489c.m129055a().contains(classId)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((ClassId) it.next()).m127845h());
        }
        return arrayList2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    /* renamed from: L0 */
    public void mo129102L0(@NotNull DeserializationComponents components) {
        Intrinsics.checkNotNullParameter(components, "components");
        ProtoBuf.PackageFragment packageFragment = this.f163535o;
        if (packageFragment == null) {
            throw new IllegalStateException("Repeated call to DeserializedPackageFragmentImpl::initialize");
        }
        this.f163535o = null;
        ProtoBuf.Package packageM127063I = packageFragment.m127063I();
        Intrinsics.checkNotNullExpressionValue(packageM127063I, "getPackage(...)");
        this.f163536p = new DeserializedPackageMemberScope(this, packageM127063I, this.f163533m, this.f163531k, this.f163532l, components, "scope of " + this, new C45452d(this));
    }

    @Override // kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializedPackageFragment
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public ProtoBasedClassDataFinder mo129100J0() {
        return this.f163534n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor
    @NotNull
    /* renamed from: s */
    public MemberScope mo124789s() {
        MemberScope memberScope = this.f163536p;
        if (memberScope != null) {
            return memberScope;
        }
        Intrinsics.m123828w("_memberScope");
        return null;
    }
}
