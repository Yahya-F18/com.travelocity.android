package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ModuleDescriptorImpl.kt */
/* loaded from: classes11.dex */
public final class ModuleDependenciesImpl implements ModuleDependencies {

    /* renamed from: a */
    @NotNull
    public final List<ModuleDescriptorImpl> f161287a;

    /* renamed from: b */
    @NotNull
    public final Set<ModuleDescriptorImpl> f161288b;

    /* renamed from: c */
    @NotNull
    public final List<ModuleDescriptorImpl> f161289c;

    /* renamed from: d */
    @NotNull
    public final Set<ModuleDescriptorImpl> f161290d;

    public ModuleDependenciesImpl(@NotNull List<ModuleDescriptorImpl> allDependencies, @NotNull Set<ModuleDescriptorImpl> modulesWhoseInternalsAreVisible, @NotNull List<ModuleDescriptorImpl> directExpectedByDependencies, @NotNull Set<ModuleDescriptorImpl> allExpectedByDependencies) {
        Intrinsics.checkNotNullParameter(allDependencies, "allDependencies");
        Intrinsics.checkNotNullParameter(modulesWhoseInternalsAreVisible, "modulesWhoseInternalsAreVisible");
        Intrinsics.checkNotNullParameter(directExpectedByDependencies, "directExpectedByDependencies");
        Intrinsics.checkNotNullParameter(allExpectedByDependencies, "allExpectedByDependencies");
        this.f161287a = allDependencies;
        this.f161288b = modulesWhoseInternalsAreVisible;
        this.f161289c = directExpectedByDependencies;
        this.f161290d = allExpectedByDependencies;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    @NotNull
    /* renamed from: a */
    public List<ModuleDescriptorImpl> mo125186a() {
        return this.f161289c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    @NotNull
    /* renamed from: b */
    public Set<ModuleDescriptorImpl> mo125187b() {
        return this.f161288b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDependencies
    @NotNull
    /* renamed from: c */
    public List<ModuleDescriptorImpl> mo125188c() {
        return this.f161287a;
    }
}
