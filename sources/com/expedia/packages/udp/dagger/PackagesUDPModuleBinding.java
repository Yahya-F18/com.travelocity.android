package com.expedia.packages.udp.dagger;

import com.expedia.packages.udp.PackagesUDPFragmentViewModel;
import com.expedia.packages.udp.PackagesUDPFragmentViewModelImpl;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModel;
import com.expedia.packages.udpContainer.viewmodel.PackageUDPContainerViewModelImpl;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesUDPModule.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH'¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/packages/udp/dagger/PackagesUDPModuleBinding;", "", "<init>", "()V", "bindPackageUDPContainerViewModel", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModel;", "impl", "Lcom/expedia/packages/udpContainer/viewmodel/PackageUDPContainerViewModelImpl;", "bindPackagesUDPFragmentViewModel", "Lcom/expedia/packages/udp/PackagesUDPFragmentViewModel;", "Lcom/expedia/packages/udp/PackagesUDPFragmentViewModelImpl;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesUDPModuleBinding {
    public static final int $stable = 0;

    @PackagesUDPScope
    @NotNull
    public abstract PackageUDPContainerViewModel bindPackageUDPContainerViewModel(@NotNull PackageUDPContainerViewModelImpl impl);

    @PackagesUDPScope
    @NotNull
    public abstract PackagesUDPFragmentViewModel bindPackagesUDPFragmentViewModel(@NotNull PackagesUDPFragmentViewModelImpl impl);
}
