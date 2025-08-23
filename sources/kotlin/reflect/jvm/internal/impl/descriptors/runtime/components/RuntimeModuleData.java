package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializationComponentsForJava;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.DeserializationComponents;
import org.jetbrains.annotations.NotNull;

/* compiled from: RuntimeModuleData.kt */
/* loaded from: classes11.dex */
public final class RuntimeModuleData {

    /* renamed from: c */
    @NotNull
    public static final Companion f161402c = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final DeserializationComponents f161403a;

    /* renamed from: b */
    @NotNull
    public final PackagePartScopeCache f161404b;

    /* compiled from: RuntimeModuleData.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RuntimeModuleData m125338a(@NotNull ClassLoader classLoader) {
            Intrinsics.checkNotNullParameter(classLoader, "classLoader");
            ReflectKotlinClassFinder reflectKotlinClassFinder = new ReflectKotlinClassFinder(classLoader);
            DeserializationComponentsForJava.Companion companion = DeserializationComponentsForJava.f161981b;
            ClassLoader classLoader2 = Unit.class.getClassLoader();
            Intrinsics.checkNotNullExpressionValue(classLoader2, "getClassLoader(...)");
            DeserializationComponentsForJava.Companion.ModuleData moduleDataM126336a = companion.m126336a(reflectKotlinClassFinder, new ReflectKotlinClassFinder(classLoader2), new ReflectJavaClassFinder(classLoader), "runtime module for " + classLoader, RuntimeErrorReporter.f161401b, RuntimeSourceElementFactory.f161405a);
            return new RuntimeModuleData(moduleDataM126336a.m126337a().m126335a(), new PackagePartScopeCache(moduleDataM126336a.m126338b(), reflectKotlinClassFinder), null);
        }

        private Companion() {
        }
    }

    public /* synthetic */ RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache, DefaultConstructorMarker defaultConstructorMarker) {
        this(deserializationComponents, packagePartScopeCache);
    }

    @NotNull
    /* renamed from: a */
    public final DeserializationComponents m125335a() {
        return this.f161403a;
    }

    @NotNull
    /* renamed from: b */
    public final ModuleDescriptor m125336b() {
        return this.f161403a.m129076q();
    }

    @NotNull
    /* renamed from: c */
    public final PackagePartScopeCache m125337c() {
        return this.f161404b;
    }

    public RuntimeModuleData(DeserializationComponents deserializationComponents, PackagePartScopeCache packagePartScopeCache) {
        this.f161403a = deserializationComponents;
        this.f161404b = packagePartScopeCache;
    }
}
