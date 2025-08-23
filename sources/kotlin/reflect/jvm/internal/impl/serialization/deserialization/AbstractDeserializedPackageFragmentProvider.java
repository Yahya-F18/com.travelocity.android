package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.Collection;
import java.util.List;
import kotlin.Deprecated;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNullable;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.CollectionsKt;
import lv3.C45449a;
import org.jetbrains.annotations.NotNull;

/* compiled from: AbstractDeserializedPackageFragmentProvider.kt */
/* loaded from: classes11.dex */
public abstract class AbstractDeserializedPackageFragmentProvider implements PackageFragmentProviderOptimized {

    /* renamed from: a */
    @NotNull
    public final StorageManager f163471a;

    /* renamed from: b */
    @NotNull
    public final KotlinMetadataFinder f163472b;

    /* renamed from: c */
    @NotNull
    public final ModuleDescriptor f163473c;

    /* renamed from: d */
    public DeserializationComponents f163474d;

    /* renamed from: e */
    @NotNull
    public final MemoizedFunctionToNullable<FqName, PackageFragmentDescriptor> f163475e;

    public AbstractDeserializedPackageFragmentProvider(@NotNull StorageManager storageManager, @NotNull KotlinMetadataFinder finder, @NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(finder, "finder");
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        this.f163471a = storageManager;
        this.f163472b = finder;
        this.f163473c = moduleDescriptor;
        this.f163475e = storageManager.mo129357c(new C45449a(this));
    }

    /* renamed from: f */
    public static final PackageFragmentDescriptor m129029f(AbstractDeserializedPackageFragmentProvider abstractDeserializedPackageFragmentProvider, FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        DeserializedPackageFragment deserializedPackageFragmentMo124795e = abstractDeserializedPackageFragmentProvider.mo124795e(fqName);
        if (deserializedPackageFragmentMo124795e == null) {
            return null;
        }
        deserializedPackageFragmentMo124795e.mo129102L0(abstractDeserializedPackageFragmentProvider.m129030g());
        return deserializedPackageFragmentMo124795e;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    @Deprecated
    @NotNull
    /* renamed from: a */
    public List<PackageFragmentDescriptor> mo124933a(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return C41063f.m123531r(this.f163475e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* renamed from: b */
    public void mo124939b(@NotNull FqName fqName, @NotNull Collection<PackageFragmentDescriptor> packageFragments) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(packageFragments, "packageFragments");
        CollectionsKt.m130023a(packageFragments, this.f163475e.invoke(fqName));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderOptimized
    /* renamed from: c */
    public boolean mo124940c(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return (this.f163475e.mo129387j(fqName) ? (PackageFragmentDescriptor) this.f163475e.invoke(fqName) : mo124795e(fqName)) == null;
    }

    /* renamed from: e */
    public abstract DeserializedPackageFragment mo124795e(@NotNull FqName fqName);

    @NotNull
    /* renamed from: g */
    public final DeserializationComponents m129030g() {
        DeserializationComponents deserializationComponents = this.f163474d;
        if (deserializationComponents != null) {
            return deserializationComponents;
        }
        Intrinsics.m123828w("components");
        return null;
    }

    @NotNull
    /* renamed from: h */
    public final KotlinMetadataFinder m129031h() {
        return this.f163472b;
    }

    @NotNull
    /* renamed from: i */
    public final ModuleDescriptor m129032i() {
        return this.f163473c;
    }

    @NotNull
    /* renamed from: j */
    public final StorageManager m129033j() {
        return this.f163471a;
    }

    /* renamed from: k */
    public final void m129034k(@NotNull DeserializationComponents deserializationComponents) {
        Intrinsics.checkNotNullParameter(deserializationComponents, "<set-?>");
        this.f163474d = deserializationComponents;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider
    @NotNull
    /* renamed from: r */
    public Collection<FqName> mo124934r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return C41081x.m123629e();
    }
}
