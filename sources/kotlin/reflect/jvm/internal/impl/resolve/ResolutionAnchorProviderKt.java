package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: ResolutionAnchorProvider.kt */
/* loaded from: classes11.dex */
public final class ResolutionAnchorProviderKt {

    /* renamed from: a */
    @NotNull
    public static final ModuleCapability<ResolutionAnchorProvider> f163310a = new ModuleCapability<>("ResolutionAnchorProvider");

    /* renamed from: a */
    public static final ModuleDescriptor m128787a(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        ResolutionAnchorProvider resolutionAnchorProvider = (ResolutionAnchorProvider) moduleDescriptor.mo124916V(f163310a);
        if (resolutionAnchorProvider != null) {
            return resolutionAnchorProvider.m128786a(moduleDescriptor);
        }
        return null;
    }
}
