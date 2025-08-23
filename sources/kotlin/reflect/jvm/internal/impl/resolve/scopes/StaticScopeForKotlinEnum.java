package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.Collection;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import kv3.C42217d;
import kv3.C42218e;
import org.jetbrains.annotations.NotNull;

/* compiled from: StaticScopeForKotlinEnum.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class StaticScopeForKotlinEnum extends MemberScopeImpl {

    /* renamed from: f */
    public static final /* synthetic */ KProperty<Object>[] f163429f = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(StaticScopeForKotlinEnum.class), "functions", "getFunctions()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(StaticScopeForKotlinEnum.class), "properties", "getProperties()Ljava/util/List;"))};

    /* renamed from: b */
    @NotNull
    public final ClassDescriptor f163430b;

    /* renamed from: c */
    public final boolean f163431c;

    /* renamed from: d */
    @NotNull
    public final NotNullLazyValue f163432d;

    /* renamed from: e */
    @NotNull
    public final NotNullLazyValue f163433e;

    public StaticScopeForKotlinEnum(@NotNull StorageManager storageManager, @NotNull ClassDescriptor containingClass, boolean z14) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f163430b = containingClass;
        this.f163431c = z14;
        containingClass.mo124659h();
        ClassKind classKind = ClassKind.f160970e;
        this.f163432d = storageManager.mo129359e(new C42217d(this));
        this.f163433e = storageManager.mo129359e(new C42218e(this));
    }

    /* renamed from: j */
    public static final List m128981j(StaticScopeForKotlinEnum staticScopeForKotlinEnum) {
        return C41063f.m123530q(DescriptorFactory.m128572g(staticScopeForKotlinEnum.f163430b), DescriptorFactory.m128573h(staticScopeForKotlinEnum.f163430b));
    }

    /* renamed from: p */
    public static final List m128982p(StaticScopeForKotlinEnum staticScopeForKotlinEnum) {
        return staticScopeForKotlinEnum.f163431c ? C41063f.m123531r(DescriptorFactory.m128571f(staticScopeForKotlinEnum.f163430b)) : C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List<PropertyDescriptor> listM128987o = m128987o();
        SmartList smartList = new SmartList();
        for (Object obj : listM128987o) {
            if (Intrinsics.m123810e(((PropertyDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    /* renamed from: f */
    public /* bridge */ /* synthetic */ ClassifierDescriptor mo125812f(Name name, LookupLocation lookupLocation) {
        return (ClassifierDescriptor) m128983k(name, lookupLocation);
    }

    /* renamed from: k */
    public Void m128983k(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<CallableMemberDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return CollectionsKt.m123319V0(m128986n(), m128987o());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public SmartList<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List<SimpleFunctionDescriptor> listM128986n = m128986n();
        SmartList<SimpleFunctionDescriptor> smartList = new SmartList<>();
        for (Object obj : listM128986n) {
            if (Intrinsics.m123810e(((SimpleFunctionDescriptor) obj).getName(), name)) {
                smartList.add(obj);
            }
        }
        return smartList;
    }

    /* renamed from: n */
    public final List<SimpleFunctionDescriptor> m128986n() {
        return (List) StorageKt.m129397a(this.f163432d, this, f163429f[0]);
    }

    /* renamed from: o */
    public final List<PropertyDescriptor> m128987o() {
        return (List) StorageKt.m129397a(this.f163433e, this, f163429f[1]);
    }
}
