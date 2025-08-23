package com.expedia.packages.error.dagger;

import com.expedia.bookings.androidcommon.error.ErrorFragment;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesErrorComponent.kt */
@PackagesErrorScope
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0006J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/error/dagger/PackagesErrorComponent;", "", "inject", "", "errorFragment", "Lcom/expedia/bookings/androidcommon/error/ErrorFragment;", "Builder", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface PackagesErrorComponent {

    /* compiled from: PackagesErrorComponent.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0004H&J\b\u0010\u0005\u001a\u00020\u0006H&¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/packages/error/dagger/PackagesErrorComponent$Builder;", "", "packagesErrorModule", "module", "Lcom/expedia/packages/error/dagger/PackagesErrorModule;", "build", "Lcom/expedia/packages/error/dagger/PackagesErrorComponent;", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface Builder {
        @NotNull
        PackagesErrorComponent build();

        @NotNull
        Builder packagesErrorModule(@NotNull PackagesErrorModule module);
    }

    void inject(@NotNull ErrorFragment errorFragment);
}
