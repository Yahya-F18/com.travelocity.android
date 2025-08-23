package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InvalidModuleException.kt */
/* loaded from: classes11.dex */
public final class InvalidModuleExceptionKt {

    /* renamed from: a */
    @NotNull
    public static final ModuleCapability<InvalidModuleNotifier> f161002a = new ModuleCapability<>("InvalidModuleNotifier");

    /* renamed from: a */
    public static final void m124908a(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        InvalidModuleNotifier invalidModuleNotifier = (InvalidModuleNotifier) moduleDescriptor.mo124916V(f161002a);
        if (invalidModuleNotifier != null) {
            invalidModuleNotifier.m124909a(moduleDescriptor);
            return;
        }
        throw new InvalidModuleException("Accessing invalid module descriptor " + moduleDescriptor);
    }
}
