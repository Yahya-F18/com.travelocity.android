package com.expedia.packages.error.dagger;

import com.expedia.bookings.androidcommon.error.ErrorFragmentViewModel;
import com.expedia.packages.error.PackagesErrorFragmentViewModel;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorModule.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H'¨\u0006\b"}, m122960d2 = {"Lcom/expedia/packages/error/dagger/PackagesErrorModuleBinding;", "", "<init>", "()V", "bindsPackagesErrorFragmentViewModelImpl", "Lcom/expedia/bookings/androidcommon/error/ErrorFragmentViewModel;", "viewModelImpl", "Lcom/expedia/packages/error/PackagesErrorFragmentViewModel;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class PackagesErrorModuleBinding {
    public static final int $stable = 0;

    @PackagesErrorScope
    @NotNull
    public abstract ErrorFragmentViewModel bindsPackagesErrorFragmentViewModelImpl(@NotNull PackagesErrorFragmentViewModel viewModelImpl);
}
