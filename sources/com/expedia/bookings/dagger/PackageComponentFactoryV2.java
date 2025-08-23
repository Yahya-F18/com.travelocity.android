package com.expedia.bookings.dagger;

import com.expedia.bookings.dagger.PackageComponentV2;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageComponentFactoryV2.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0006\u0010\u0006\u001a\u00020\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/dagger/PackageComponentFactoryV2;", "", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;)V", "factory", "Lcom/expedia/bookings/dagger/PackageComponentV2$Factory;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackageComponentFactoryV2 {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    public PackageComponentFactoryV2(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.appComponent = appComponent;
    }

    @NotNull
    public final PackageComponentV2.Factory factory() {
        PackageComponentV2.Factory factoryProvidePackageComponentV2Factory = this.appComponent.providePackageComponentV2Factory();
        Intrinsics.checkNotNullExpressionValue(factoryProvidePackageComponentV2Factory, "providePackageComponentV2Factory(...)");
        return factoryProvidePackageComponentV2Factory;
    }
}
