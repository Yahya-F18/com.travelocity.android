package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.C41063f;
import kotlin.collections.C41068k;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.incremental.components.LookupLocation;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.storage.NotNullLazyValue;
import kotlin.reflect.jvm.internal.impl.storage.StorageKt;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.utils.SmartList;
import kv3.C42214a;
import org.jetbrains.annotations.NotNull;

/* compiled from: GivenFunctionsMemberScope.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class GivenFunctionsMemberScope extends MemberScopeImpl {

    /* renamed from: d */
    public static final /* synthetic */ KProperty<Object>[] f163418d = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(GivenFunctionsMemberScope.class), "allDescriptors", "getAllDescriptors()Ljava/util/List;"))};

    /* renamed from: b */
    @NotNull
    public final ClassDescriptor f163419b;

    /* renamed from: c */
    @NotNull
    public final NotNullLazyValue f163420c;

    public GivenFunctionsMemberScope(@NotNull StorageManager storageManager, @NotNull ClassDescriptor containingClass) {
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(containingClass, "containingClass");
        this.f163419b = containingClass;
        this.f163420c = storageManager.mo129359e(new C42214a(this));
    }

    /* renamed from: i */
    public static final List m128967i(GivenFunctionsMemberScope givenFunctionsMemberScope) {
        List<FunctionDescriptor> listMo124197j = givenFunctionsMemberScope.mo124197j();
        return CollectionsKt.m123319V0(listMo124197j, givenFunctionsMemberScope.m128968k(listMo124197j));
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: b */
    public Collection<SimpleFunctionDescriptor> mo125094b(@NotNull Name name, @NotNull LookupLocation location) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List<DeclarationDescriptor> listM128969l = m128969l();
        if (listM128969l.isEmpty()) {
            listM123527n = C41063f.m123527n();
        } else {
            SmartList smartList = new SmartList();
            for (Object obj : listM128969l) {
                if ((obj instanceof SimpleFunctionDescriptor) && Intrinsics.m123810e(((SimpleFunctionDescriptor) obj).getName(), name)) {
                    smartList.add(obj);
                }
            }
            listM123527n = smartList;
        }
        return listM123527n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope
    @NotNull
    /* renamed from: c */
    public Collection<PropertyDescriptor> mo125095c(@NotNull Name name, @NotNull LookupLocation location) {
        List listM123527n;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        List<DeclarationDescriptor> listM128969l = m128969l();
        if (listM128969l.isEmpty()) {
            listM123527n = C41063f.m123527n();
        } else {
            SmartList smartList = new SmartList();
            for (Object obj : listM128969l) {
                if ((obj instanceof PropertyDescriptor) && Intrinsics.m123810e(((PropertyDescriptor) obj).getName(), name)) {
                    smartList.add(obj);
                }
            }
            listM123527n = smartList;
        }
        return listM123527n;
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScopeImpl, kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope
    @NotNull
    /* renamed from: g */
    public Collection<DeclarationDescriptor> mo125098g(@NotNull DescriptorKindFilter kindFilter, @NotNull Function1<? super Name, Boolean> nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return !kindFilter.m128950a(DescriptorKindFilter.f163403p.m128952m()) ? C41063f.m123527n() : m128969l();
    }

    @NotNull
    /* renamed from: j */
    public abstract List<FunctionDescriptor> mo124197j();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: k */
    public final List<DeclarationDescriptor> m128968k(List<? extends FunctionDescriptor> list) {
        Collection<? extends CallableMemberDescriptor> collectionM123527n;
        final ArrayList arrayList = new ArrayList(3);
        Collection<KotlinType> collectionMo125053f = this.f163419b.mo124665o().mo125053f();
        Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
        ArrayList arrayList2 = new ArrayList();
        Iterator<T> it = collectionMo125053f.iterator();
        while (it.hasNext()) {
            C41068k.m123544E(arrayList2, ResolutionScope.DefaultImpls.m128978a(((KotlinType) it.next()).mo126073s(), null, null, 3, null));
        }
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : arrayList2) {
            if (obj instanceof CallableMemberDescriptor) {
                arrayList3.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList3) {
            Name name = ((CallableMemberDescriptor) obj2).getName();
            Object arrayList4 = linkedHashMap.get(name);
            if (arrayList4 == null) {
                arrayList4 = new ArrayList();
                linkedHashMap.put(name, arrayList4);
            }
            ((List) arrayList4).add(obj2);
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            Object key = entry.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "component1(...)");
            Name name2 = (Name) key;
            List list2 = (List) entry.getValue();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj3 : list2) {
                Boolean boolValueOf = Boolean.valueOf(((CallableMemberDescriptor) obj3) instanceof FunctionDescriptor);
                Object arrayList5 = linkedHashMap2.get(boolValueOf);
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                    linkedHashMap2.put(boolValueOf, arrayList5);
                }
                ((List) arrayList5).add(obj3);
            }
            for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                boolean zBooleanValue = ((Boolean) entry2.getKey()).booleanValue();
                List list3 = (List) entry2.getValue();
                OverridingUtil overridingUtil = OverridingUtil.f163284f;
                List list4 = list3;
                if (zBooleanValue) {
                    collectionM123527n = new ArrayList<>();
                    for (Object obj4 : list) {
                        if (Intrinsics.m123810e(((FunctionDescriptor) obj4).getName(), name2)) {
                            collectionM123527n.add(obj4);
                        }
                    }
                } else {
                    collectionM123527n = C41063f.m123527n();
                }
                overridingUtil.m128679v(name2, list4, collectionM123527n, this.f163419b, new NonReportingOverrideStrategy() { // from class: kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope$createFakeOverrides$4
                    @Override // kotlin.reflect.jvm.internal.impl.resolve.OverridingStrategy
                    /* renamed from: a */
                    public void mo125108a(CallableMemberDescriptor fakeOverride) {
                        Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                        OverridingUtil.m128649K(fakeOverride, null);
                        arrayList.add(fakeOverride);
                    }

                    @Override // kotlin.reflect.jvm.internal.impl.resolve.NonReportingOverrideStrategy
                    /* renamed from: e */
                    public void mo125109e(CallableMemberDescriptor fromSuper, CallableMemberDescriptor fromCurrent) {
                        Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                        Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                        throw new IllegalStateException(("Conflict in scope of " + this.m128970m() + ": " + fromSuper + " vs " + fromCurrent).toString());
                    }
                });
            }
        }
        return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130025c(arrayList);
    }

    /* renamed from: l */
    public final List<DeclarationDescriptor> m128969l() {
        return (List) StorageKt.m129397a(this.f163420c, this, f163418d[0]);
    }

    @NotNull
    /* renamed from: m */
    public final ClassDescriptor m128970m() {
        return this.f163419b;
    }
}
