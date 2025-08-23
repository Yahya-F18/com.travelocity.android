package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JavaDescriptorResolver;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleClassResolver.kt */
/* loaded from: classes11.dex */
public final class SingleModuleClassResolver implements ModuleClassResolver {

    /* renamed from: a */
    public JavaDescriptorResolver f161758a;

    @Override // kotlin.reflect.jvm.internal.impl.load.java.lazy.ModuleClassResolver
    /* renamed from: a */
    public ClassDescriptor mo125797a(@NotNull JavaClass javaClass) {
        Intrinsics.checkNotNullParameter(javaClass, "javaClass");
        return m125798b().m128917b(javaClass);
    }

    @NotNull
    /* renamed from: b */
    public final JavaDescriptorResolver m125798b() {
        JavaDescriptorResolver javaDescriptorResolver = this.f161758a;
        if (javaDescriptorResolver != null) {
            return javaDescriptorResolver;
        }
        Intrinsics.m123828w("resolver");
        return null;
    }

    /* renamed from: c */
    public final void m125799c(@NotNull JavaDescriptorResolver javaDescriptorResolver) {
        Intrinsics.checkNotNullParameter(javaDescriptorResolver, "<set-?>");
        this.f161758a = javaDescriptorResolver;
    }
}
