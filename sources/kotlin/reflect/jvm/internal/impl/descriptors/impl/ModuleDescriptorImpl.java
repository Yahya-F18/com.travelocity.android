package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.InvalidModuleExceptionKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageViewDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PackageViewDescriptorFactory;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.platform.TargetPlatform;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import org.jetbrains.annotations.NotNull;
import tu3.C74188g;
import tu3.C74189h;

/* compiled from: ModuleDescriptorImpl.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ModuleDescriptorImpl extends DeclarationDescriptorImpl implements ModuleDescriptor {

    /* renamed from: f */
    @NotNull
    public final StorageManager f161291f;

    /* renamed from: g */
    @NotNull
    public final KotlinBuiltIns f161292g;

    /* renamed from: h */
    public final TargetPlatform f161293h;

    /* renamed from: i */
    public final Name f161294i;

    /* renamed from: j */
    @NotNull
    public final Map<ModuleCapability<?>, Object> f161295j;

    /* renamed from: k */
    @NotNull
    public final PackageViewDescriptorFactory f161296k;

    /* renamed from: l */
    public ModuleDependencies f161297l;

    /* renamed from: m */
    public PackageFragmentProvider f161298m;

    /* renamed from: n */
    public boolean f161299n;

    /* renamed from: o */
    @NotNull
    public final MemoizedFunctionToNotNull<FqName, PackageViewDescriptor> f161300o;

    /* renamed from: p */
    @NotNull
    public final Lazy f161301p;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull Name moduleName, @NotNull StorageManager storageManager, @NotNull KotlinBuiltIns builtIns, TargetPlatform targetPlatform) {
        this(moduleName, storageManager, builtIns, targetPlatform, null, null, 48, null);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
    }

    /* renamed from: P0 */
    private final boolean m125191P0() {
        return this.f161298m != null;
    }

    /* renamed from: R0 */
    public static final CompositePackageFragmentProvider m125192R0(ModuleDescriptorImpl moduleDescriptorImpl) {
        ModuleDependencies moduleDependencies = moduleDescriptorImpl.f161297l;
        if (moduleDependencies == null) {
            throw new AssertionError("Dependencies of module " + moduleDescriptorImpl.m125195L0() + " were not set before querying module content");
        }
        List<ModuleDescriptorImpl> listMo125188c = moduleDependencies.mo125188c();
        moduleDescriptorImpl.m125194K0();
        listMo125188c.contains(moduleDescriptorImpl);
        List<ModuleDescriptorImpl> list = listMo125188c;
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            ((ModuleDescriptorImpl) it.next()).m125191P0();
        }
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
        Iterator<T> it4 = list.iterator();
        while (it4.hasNext()) {
            PackageFragmentProvider packageFragmentProvider = ((ModuleDescriptorImpl) it4.next()).f161298m;
            Intrinsics.m123812g(packageFragmentProvider);
            arrayList.add(packageFragmentProvider);
        }
        return new CompositePackageFragmentProvider(arrayList, "CompositeProvider@ModuleDescriptor for " + moduleDescriptorImpl.getName());
    }

    /* renamed from: S0 */
    public static final PackageViewDescriptor m125193S0(ModuleDescriptorImpl moduleDescriptorImpl, FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return moduleDescriptorImpl.f161296k.mo125210a(moduleDescriptorImpl, fqName, moduleDescriptorImpl.f161291f);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* renamed from: C */
    public boolean mo124913C(@NotNull ModuleDescriptor targetModule) {
        Intrinsics.checkNotNullParameter(targetModule, "targetModule");
        if (Intrinsics.m123810e(this, targetModule)) {
            return true;
        }
        ModuleDependencies moduleDependencies = this.f161297l;
        Intrinsics.m123812g(moduleDependencies);
        return CollectionsKt.m123339k0(moduleDependencies.mo125187b(), targetModule) || mo124915R().contains(targetModule) || targetModule.mo124915R().contains(this);
    }

    /* renamed from: K0 */
    public void m125194K0() {
        if (m125199Q0()) {
            return;
        }
        InvalidModuleExceptionKt.m124908a(this);
    }

    /* renamed from: L0 */
    public final String m125195L0() {
        String string = getName().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: M0 */
    public final PackageFragmentProvider m125196M0() {
        m125194K0();
        return m125197N0();
    }

    /* renamed from: N0 */
    public final CompositePackageFragmentProvider m125197N0() {
        return (CompositePackageFragmentProvider) this.f161301p.getValue();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: O */
    public PackageViewDescriptor mo124914O(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        m125194K0();
        return this.f161300o.invoke(fqName);
    }

    /* renamed from: O0 */
    public final void m125198O0(@NotNull PackageFragmentProvider providerForModuleContent) {
        Intrinsics.checkNotNullParameter(providerForModuleContent, "providerForModuleContent");
        m125191P0();
        this.f161298m = providerForModuleContent;
    }

    /* renamed from: Q0 */
    public boolean m125199Q0() {
        return this.f161299n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: R */
    public List<ModuleDescriptor> mo124915R() {
        ModuleDependencies moduleDependencies = this.f161297l;
        if (moduleDependencies != null) {
            return moduleDependencies.mo125186a();
        }
        throw new AssertionError("Dependencies of module " + m125195L0() + " were not set");
    }

    /* renamed from: T0 */
    public final void m125200T0(@NotNull List<ModuleDescriptorImpl> descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        m125201U0(descriptors, C41081x.m123629e());
    }

    /* renamed from: U0 */
    public final void m125201U0(@NotNull List<ModuleDescriptorImpl> descriptors, @NotNull Set<ModuleDescriptorImpl> friends) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Intrinsics.checkNotNullParameter(friends, "friends");
        m125202V0(new ModuleDependenciesImpl(descriptors, friends, C41063f.m123527n(), C41081x.m123629e()));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    /* renamed from: V */
    public <T> T mo124916V(@NotNull ModuleCapability<T> capability) {
        Intrinsics.checkNotNullParameter(capability, "capability");
        T t14 = (T) this.f161295j.get(capability);
        if (t14 == null) {
            return null;
        }
        return t14;
    }

    /* renamed from: V0 */
    public final void m125202V0(@NotNull ModuleDependencies dependencies) {
        Intrinsics.checkNotNullParameter(dependencies, "dependencies");
        this.f161297l = dependencies;
    }

    /* renamed from: W0 */
    public final void m125203W0(@NotNull ModuleDescriptorImpl... descriptors) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        m125200T0(ArraysKt___ArraysKt.m123250c1(descriptors));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: Y */
    public <R, D> R mo124833Y(@NotNull DeclarationDescriptorVisitor<R, D> declarationDescriptorVisitor, D d14) {
        return (R) ModuleDescriptor.DefaultImpls.m124919a(this, declarationDescriptorVisitor, d14);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor
    /* renamed from: b */
    public DeclarationDescriptor mo124658b() {
        return ModuleDescriptor.DefaultImpls.m124920b(this);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo124917q() {
        return this.f161292g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor
    @NotNull
    /* renamed from: r */
    public Collection<FqName> mo124918r(@NotNull FqName fqName, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        m125194K0();
        return m125196M0().mo124934r(fqName, nameFilter);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.DeclarationDescriptorImpl
    @NotNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(super.toString());
        if (!m125199Q0()) {
            sb4.append(" !isValid");
        }
        sb4.append(" packageFragmentProvider: ");
        PackageFragmentProvider packageFragmentProvider = this.f161298m;
        sb4.append(packageFragmentProvider != null ? packageFragmentProvider.getClass().getSimpleName() : null);
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public /* synthetic */ ModuleDescriptorImpl(Name name, StorageManager storageManager, KotlinBuiltIns kotlinBuiltIns, TargetPlatform targetPlatform, Map map, Name name2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(name, storageManager, kotlinBuiltIns, (i14 & 8) != 0 ? null : targetPlatform, (i14 & 16) != 0 ? C41077t.m123590j() : map, (i14 & 32) != 0 ? null : name2);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ModuleDescriptorImpl(@NotNull Name moduleName, @NotNull StorageManager storageManager, @NotNull KotlinBuiltIns builtIns, TargetPlatform targetPlatform, @NotNull Map<ModuleCapability<?>, ? extends Object> capabilities, Name name) {
        super(Annotations.f161070o0.m125012b(), moduleName);
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(builtIns, "builtIns");
        Intrinsics.checkNotNullParameter(capabilities, "capabilities");
        this.f161291f = storageManager;
        this.f161292g = builtIns;
        this.f161293h = targetPlatform;
        this.f161294i = name;
        if (moduleName.m127891p()) {
            this.f161295j = capabilities;
            PackageViewDescriptorFactory packageViewDescriptorFactory = (PackageViewDescriptorFactory) mo124916V(PackageViewDescriptorFactory.f161312a.m125211a());
            this.f161296k = packageViewDescriptorFactory == null ? PackageViewDescriptorFactory.Default.f161315b : packageViewDescriptorFactory;
            this.f161299n = true;
            this.f161300o = storageManager.mo129363i(new C74188g(this));
            this.f161301p = LazyKt__LazyJVMKt.m122956b(new C74189h(this));
            return;
        }
        throw new IllegalArgumentException("Module name must be special: " + moduleName);
    }
}
