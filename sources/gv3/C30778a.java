package gv3;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.name.StandardClassIds;
import kotlin.reflect.jvm.internal.impl.resolve.StdlibClassFinder;
import org.jetbrains.annotations.NotNull;

/* compiled from: StdlibClassFinder.kt */
/* renamed from: gv3.a */
/* loaded from: classes11.dex */
public final class C30778a implements StdlibClassFinder {

    /* renamed from: a */
    @NotNull
    public static final C30778a f115059a = new C30778a();

    @Override // kotlin.reflect.jvm.internal.impl.resolve.StdlibClassFinder
    /* renamed from: a */
    public ClassDescriptor mo91873a(@NotNull ModuleDescriptor moduleDescriptor) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        return FindClassInModuleKt.m124876b(moduleDescriptor, StandardClassIds.f162928a.m127904i());
    }
}
