package kotlin.reflect.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import nu3.C56193b2;
import org.jetbrains.annotations.NotNull;

/* compiled from: moduleByClassLoader.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"&\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u00060\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u0007¨\u0006\t"}, m122960d2 = {"Ljava/lang/Class;", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "Ljava/util/concurrent/ConcurrentMap;", "Lnu3/b2;", "Ljava/lang/ref/WeakReference;", "Ljava/util/concurrent/ConcurrentMap;", "moduleByClassLoader", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ModuleByClassLoaderKt {

    /* renamed from: a */
    @NotNull
    public static final ConcurrentMap<C56193b2, WeakReference<RuntimeModuleData>> f160587a = new ConcurrentHashMap();

    @NotNull
    /* renamed from: a */
    public static final RuntimeModuleData m124352a(@NotNull Class<?> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        ClassLoader classLoaderM125371j = ReflectClassUtilKt.m125371j(cls);
        C56193b2 c56193b2 = new C56193b2(classLoaderM125371j);
        ConcurrentMap<C56193b2, WeakReference<RuntimeModuleData>> concurrentMap = f160587a;
        WeakReference<RuntimeModuleData> weakReference = concurrentMap.get(c56193b2);
        if (weakReference != null) {
            RuntimeModuleData runtimeModuleData = weakReference.get();
            if (runtimeModuleData != null) {
                return runtimeModuleData;
            }
            concurrentMap.remove(c56193b2, weakReference);
        }
        RuntimeModuleData runtimeModuleDataM125338a = RuntimeModuleData.f161402c.m125338a(classLoaderM125371j);
        while (true) {
            try {
                ConcurrentMap<C56193b2, WeakReference<RuntimeModuleData>> concurrentMap2 = f160587a;
                WeakReference<RuntimeModuleData> weakReferencePutIfAbsent = concurrentMap2.putIfAbsent(c56193b2, new WeakReference<>(runtimeModuleDataM125338a));
                if (weakReferencePutIfAbsent == null) {
                    return runtimeModuleDataM125338a;
                }
                RuntimeModuleData runtimeModuleData2 = weakReferencePutIfAbsent.get();
                if (runtimeModuleData2 != null) {
                    return runtimeModuleData2;
                }
                concurrentMap2.remove(c56193b2, weakReferencePutIfAbsent);
            } finally {
                c56193b2.m175362a(null);
            }
        }
    }
}
