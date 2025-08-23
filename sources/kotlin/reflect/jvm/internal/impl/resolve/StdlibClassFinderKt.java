package kotlin.reflect.jvm.internal.impl.resolve;

import gv3.C30778a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: StdlibClassFinder.kt */
/* loaded from: classes11.dex */
public final class StdlibClassFinderKt {

    /* renamed from: a */
    @NotNull
    public static final ModuleCapability<StdlibClassFinder> f163311a = new ModuleCapability<>("StdlibClassFinder");

    @NotNull
    /* renamed from: a */
    public static final StdlibClassFinder m128788a(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "<this>");
        StdlibClassFinder stdlibClassFinder = (StdlibClassFinder) moduleDescriptor.mo124916V(f163311a);
        return stdlibClassFinder == null ? C30778a.f115059a : stdlibClassFinder;
    }
}
