package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ChainedMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.LazyScopeAdapter;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import tu3.C74185d;
import tu3.C74186e;
import tu3.C74187f;

/* compiled from: LazyPackageViewDescriptorImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class LazyPackageViewDescriptorImpl extends DeclarationDescriptorImpl implements PackageViewDescriptor {

    /* renamed from: k */
    public static final /* synthetic */ KProperty<Object>[] f161272k = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyPackageViewDescriptorImpl.class), "fragments", "getFragments()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(LazyPackageViewDescriptorImpl.class), "empty", "getEmpty()Z"))};

    /* renamed from: f */
    @NotNull
    public final ModuleDescriptorImpl f161273f;

    /* renamed from: g */
    @NotNull
    public final FqName f161274g;

    /* renamed from: h */
    @NotNull
    public final NotNullLazyValue f161275h;

    /* renamed from: i */
    @NotNull
    public final NotNullLazyValue f161276i;

    /* renamed from: j */
    @NotNull
    public final MemberScope f161277j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LazyPackageViewDescriptorImpl(@NotNull ModuleDescriptorImpl module, @NotNull FqName fqName, @NotNull StorageManager storageManager) {
        super(Annotations.f161070o0.m125012b(), fqName.m127859h());
        Intrinsics.checkNotNullParameter(module, "module");
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        this.f161273f = module;
        this.f161274g = fqName;
        this.f161275h = storageManager.mo129359e(new C74185d(this));
        this.f161276i = storageManager.mo129359e(new C74186e(this));
        this.f161277j = new LazyScopeAdapter(storageManager, new C74187f(this));
    }

    /* renamed from: L0 */
    public static final boolean m125169L0(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        return PackageFragmentProviderKt.m124942b(lazyPackageViewDescriptorImpl.mo124944F0().m125196M0(), lazyPackageViewDescriptorImpl.mo124946e());
    }

    /* renamed from: M0 */
    public static final List m125170M0(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        return PackageFragmentProviderKt.m124943c(lazyPackageViewDescriptorImpl.mo124944F0().m125196M0(), lazyPackageViewDescriptorImpl.mo124946e());
    }

    /* renamed from: Q0 */
    public static final MemberScope m125171Q0(LazyPackageViewDescriptorImpl lazyPackageViewDescriptorImpl) {
        if (lazyPackageViewDescriptorImpl.isEmpty()) {
            return MemberScope.Empty.f163428b;
        }
        List<PackageFragmentDescriptor> listMo124945N = lazyPackageViewDescriptorImpl.mo124945N();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo124945N, 10));
        Iterator<T> it = listMo124945N.iterator();
        while (it.hasNext()) {
            arrayList.add(((PackageFragmentDescriptor) it.next()).mo124789s());
        }
        List listW0 = CollectionsKt.m123320W0(arrayList, new SubpackagesScope(lazyPackageViewDescriptorImpl.mo124944F0(), lazyPackageViewDescriptorImpl.mo124946e()));
        return ChainedMemberScope.f163384d.m128937a("package view scope for " + lazyPackageViewDescriptorImpl.mo124946e() + " in " + lazyPackageViewDescriptorImpl.mo124944F0().getName(), listW0);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    @NotNull
    /* renamed from: N */
    public List<PackageFragmentDescriptor> mo124945N() {
        return (List) StorageKt.m129397a(this.f161275h, this, f161272k[0]);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: N0, reason: merged with bridge method [inline-methods] */
    public PackageViewDescriptor mo124658b() {
        if (mo124946e().m127855d()) {
            return null;
        }
        ModuleDescriptorImpl moduleDescriptorImplMo124944F0 = mo124944F0();
        FqName fqNameM127856e = mo124946e().m127856e();
        Intrinsics.checkNotNullExpressionValue(fqNameM127856e, "parent(...)");
        return moduleDescriptorImplMo124944F0.mo124914O(fqNameM127856e);
    }

    /* renamed from: O0 */
    public final boolean m125173O0() {
        return ((Boolean) StorageKt.m129397a(this.f161276i, this, f161272k[1])).booleanValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    @NotNull
    /* renamed from: P0, reason: merged with bridge method [inline-methods] */
    public ModuleDescriptorImpl mo124944F0() {
        return this.f161273f;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(@NotNull DeclarationDescriptorVisitor<R, D> visitor, D d14) {
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        return visitor.mo124835b(this, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    @NotNull
    /* renamed from: e */
    public FqName mo124946e() {
        return this.f161274g;
    }

    public boolean equals(Object obj) {
        PackageViewDescriptor packageViewDescriptor = obj instanceof PackageViewDescriptor ? (PackageViewDescriptor) obj : null;
        return packageViewDescriptor != null && Intrinsics.m123810e(mo124946e(), packageViewDescriptor.mo124946e()) && Intrinsics.m123810e(mo124944F0(), packageViewDescriptor.mo124944F0());
    }

    public int hashCode() {
        return (mo124944F0().hashCode() * 31) + mo124946e().hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    public boolean isEmpty() {
        return m125173O0();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor
    @NotNull
    /* renamed from: s */
    public MemberScope mo124947s() {
        return this.f161277j;
    }
}
