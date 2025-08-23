package com.expedia.bookings.androidcommon.viewmodel;

import androidx.fragment.app.C4035u;
import androidx.fragment.app.Fragment;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xt3.InterfaceC83974a;

/* compiled from: InjectingFragmentFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B)\u0012 \u0010\u0006\u001a\u001c\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000eR.\u0010\u0010\u001a\u001c\u0012\f\u0012\n \u000f*\u0004\u0018\u00010\u000b0\u000b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/viewmodel/InjectingFragmentFactory;", "Landroidx/fragment/app/u;", "", "Ljava/lang/Class;", "Landroidx/fragment/app/Fragment;", "Lxt3/a;", "fragmentClassToFactoryMap", "<init>", "(Ljava/util/Map;)V", "Ljava/lang/ClassLoader;", "classLoader", "", "className", "instantiate", "(Ljava/lang/ClassLoader;Ljava/lang/String;)Landroidx/fragment/app/Fragment;", "kotlin.jvm.PlatformType", "fragmentNameToFactoryMap", "Ljava/util/Map;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class InjectingFragmentFactory extends C4035u {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, InterfaceC83974a<Fragment>> fragmentNameToFactoryMap;

    public InjectingFragmentFactory(@NotNull Map<Class<? extends Fragment>, ? extends InterfaceC83974a<Fragment>> fragmentClassToFactoryMap) {
        Intrinsics.checkNotNullParameter(fragmentClassToFactoryMap, "fragmentClassToFactoryMap");
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41076s.m123583e(fragmentClassToFactoryMap.size()));
        Iterator<T> it = fragmentClassToFactoryMap.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            linkedHashMap.put(((Class) entry.getKey()).getName(), entry.getValue());
        }
        this.fragmentNameToFactoryMap = linkedHashMap;
    }

    @Override // androidx.fragment.app.C4035u
    @NotNull
    public Fragment instantiate(@NotNull ClassLoader classLoader, @NotNull String className) {
        Fragment fragment;
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        Intrinsics.checkNotNullParameter(className, "className");
        InterfaceC83974a<Fragment> interfaceC83974a = this.fragmentNameToFactoryMap.get(className);
        if (interfaceC83974a != null && (fragment = interfaceC83974a.get()) != null) {
            return fragment;
        }
        Fragment fragmentInstantiate = super.instantiate(classLoader, className);
        Intrinsics.checkNotNullExpressionValue(fragmentInstantiate, "instantiate(...)");
        return fragmentInstantiate;
    }
}
