package com.expedia.bookings.packages.dependency;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.androidcommon.filters.activity.SortAndFilterFragment;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.dagger.PackageComponentV2;
import com.expedia.bookings.data.Codes;
import com.expedia.bookings.packages.activity.PackageActivityV2;
import com.expedia.flights.shared.dagger.FlightsLibSharedComponent;
import com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.search.sortAndFilter.HotelFilterActivity;
import com.expedia.packages.shared.PackagesSharedViewModel;
import com.expedia.packages.shared.dagger.PackageSharedLibComponent;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesInjectingActivityLifecycleCallbacksV2.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\r\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0011\u0010\fJ\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J!\u0010\u001d\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001a2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R4\u0010&\u001a\"\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010$0\"j\u0010\u0012\u0004\u0012\u00020#\u0012\u0006\u0012\u0004\u0018\u00010$`%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010)\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010\u0013\u001a\u00020\u00128\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0013\u0010+¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/PackagesInjectingActivityLifecycleCallbacksV2;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "Lcom/expedia/bookings/dagger/AppComponent;", "appComponent", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;)V", "", "createPackageComponentIfNecessary", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "registerPackagesFragmentLifecycleCallback", "(Landroidx/appcompat/app/AppCompatActivity;)V", "unregisterPackagesFragmentLifecycleCallback", "Lcom/expedia/hotels/search/sortAndFilter/HotelFilterActivity;", "registerPackagesFragmentsForSortAndFilter", "(Lcom/expedia/hotels/search/sortAndFilter/HotelFilterActivity;)V", "unregisterPackagesFragmentsForSortAndFilter", "Lcom/expedia/bookings/dagger/PackageComponentV2;", "packageComponent", "Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "getPkgSharedLibComponent", "(Lcom/expedia/bookings/dagger/PackageComponentV2;)Lcom/expedia/packages/shared/dagger/PackageSharedLibComponent;", "Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "getFlightsSharedLibModule", "(Lcom/expedia/bookings/dagger/AppComponent;Lcom/expedia/bookings/dagger/PackageComponentV2;)Lcom/expedia/flights/shared/dagger/FlightsLibSharedComponent;", "Landroid/app/Activity;", "Landroid/os/Bundle;", "savedInstanceState", "onActivityCreated", "(Landroid/app/Activity;Landroid/os/Bundle;)V", "onActivityDestroyed", "(Landroid/app/Activity;)V", "Lcom/expedia/bookings/dagger/AppComponent;", "Ljava/util/HashMap;", "", "Lcom/expedia/bookings/packages/dependency/PackagesInjectingFragmentLifecycleCallbacksV2;", "Lkotlin/collections/HashMap;", "fragmentCallbackMap", "Ljava/util/HashMap;", "Landroidx/fragment/app/FragmentManager$l;", "sortAndFilterFragmentLifecycleCallbacks", "Landroidx/fragment/app/FragmentManager$l;", "Lcom/expedia/bookings/dagger/PackageComponentV2;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class PackagesInjectingActivityLifecycleCallbacksV2 extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    @NotNull
    private final HashMap<String, PackagesInjectingFragmentLifecycleCallbacksV2> fragmentCallbackMap;
    private PackageComponentV2 packageComponent;
    private FragmentManager.AbstractC3984l sortAndFilterFragmentLifecycleCallbacks;

    public PackagesInjectingActivityLifecycleCallbacksV2(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.appComponent = appComponent;
        this.fragmentCallbackMap = new HashMap<>();
    }

    private final void createPackageComponentIfNecessary() {
        if (this.packageComponent == null) {
            this.packageComponent = this.appComponent.providePackageComponentV2Factory().create();
        }
    }

    private final FlightsLibSharedComponent getFlightsSharedLibModule(AppComponent appComponent, PackageComponentV2 packageComponent) {
        return appComponent.flightsLibSharedComponent().create(packageComponent.pkgSharedViewModel(), packageComponent.providePackagesPageIdentityProvider(), packageComponent.growthViewModelBuilder(), packageComponent.newGrowthViewModelBuilder());
    }

    private final PackageSharedLibComponent getPkgSharedLibComponent(PackageComponentV2 packageComponent) {
        return this.appComponent.packageSharedLibComponentBuilder().create(packageComponent.packagesTracking(), packageComponent.growthShareViewModel(), packageComponent.webViewConfirmationUtils(), packageComponent.filterTracking(), packageComponent.pkgSharedViewModel(), packageComponent.packageNavUtils(), packageComponent.filterViewModel(), packageComponent.hotelSearchManager(), packageComponent.packageErrorDetails(), packageComponent.phoneCallUtil(), packageComponent.itinCheckoutUtil());
    }

    private final void registerPackagesFragmentLifecycleCallback(AppCompatActivity activity) {
        PackageComponentV2 packageComponentV2 = this.packageComponent;
        PackageComponentV2 packageComponentV22 = null;
        if (packageComponentV2 == null) {
            Intrinsics.m123828w("packageComponent");
            packageComponentV2 = null;
        }
        PackagesSharedViewModel packagesSharedViewModelPkgSharedViewModel = packageComponentV2.pkgSharedViewModel();
        PackageComponentV2 packageComponentV23 = this.packageComponent;
        if (packageComponentV23 == null) {
            Intrinsics.m123828w("packageComponent");
            packageComponentV23 = null;
        }
        PackageSharedLibComponent pkgSharedLibComponent = getPkgSharedLibComponent(packageComponentV23);
        AppComponent appComponent = this.appComponent;
        PackageComponentV2 packageComponentV24 = this.packageComponent;
        if (packageComponentV24 == null) {
            Intrinsics.m123828w("packageComponent");
        } else {
            packageComponentV22 = packageComponentV24;
        }
        PackagesInjectingFragmentLifecycleCallbacksV2 packagesInjectingFragmentLifecycleCallbacksV2 = new PackagesInjectingFragmentLifecycleCallbacksV2(packagesSharedViewModelPkgSharedViewModel, pkgSharedLibComponent, getFlightsSharedLibModule(appComponent, packageComponentV22), this.appComponent);
        this.fragmentCallbackMap.put(activity.getLocalClassName(), packagesInjectingFragmentLifecycleCallbacksV2);
        activity.getSupportFragmentManager().m18183q1(packagesInjectingFragmentLifecycleCallbacksV2, true);
    }

    private final void registerPackagesFragmentsForSortAndFilter(HotelFilterActivity activity) {
        FragmentManager.AbstractC3984l abstractC3984l = new FragmentManager.AbstractC3984l() { // from class: com.expedia.bookings.packages.dependency.PackagesInjectingActivityLifecycleCallbacksV2.registerPackagesFragmentsForSortAndFilter.1
            @Override // androidx.fragment.app.FragmentManager.AbstractC3984l
            public void onFragmentPreAttached(FragmentManager fm4, Fragment f14, Context context) {
                Intrinsics.checkNotNullParameter(fm4, "fm");
                Intrinsics.checkNotNullParameter(f14, "f");
                Intrinsics.checkNotNullParameter(context, "context");
                super.onFragmentPreAttached(fm4, f14, context);
                if (f14 instanceof SortAndFilterFragment) {
                    PackageComponentV2 packageComponentV2 = PackagesInjectingActivityLifecycleCallbacksV2.this.packageComponent;
                    if (packageComponentV2 == null) {
                        Intrinsics.m123828w("packageComponent");
                        packageComponentV2 = null;
                    }
                    packageComponentV2.inject((SortAndFilterFragment) f14);
                }
            }
        };
        activity.getSupportFragmentManager().m18183q1(abstractC3984l, true);
        this.sortAndFilterFragmentLifecycleCallbacks = abstractC3984l;
    }

    private final void unregisterPackagesFragmentLifecycleCallback(AppCompatActivity activity) {
        PackagesInjectingFragmentLifecycleCallbacksV2 packagesInjectingFragmentLifecycleCallbacksV2 = this.fragmentCallbackMap.get(activity.getLocalClassName());
        if (packagesInjectingFragmentLifecycleCallbacksV2 != null) {
            activity.getSupportFragmentManager().m18123O1(packagesInjectingFragmentLifecycleCallbacksV2);
            this.fragmentCallbackMap.put(activity.getLocalClassName(), null);
        }
    }

    private final void unregisterPackagesFragmentsForSortAndFilter(AppCompatActivity activity) {
        FragmentManager.AbstractC3984l abstractC3984l = this.sortAndFilterFragmentLifecycleCallbacks;
        if (abstractC3984l != null) {
            activity.getSupportFragmentManager().m18123O1(abstractC3984l);
            this.sortAndFilterFragmentLifecycleCallbacks = null;
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityCreated(activity, savedInstanceState);
        PackageComponentV2 packageComponentV2 = null;
        if (activity instanceof PackageActivityV2) {
            this.packageComponent = this.appComponent.providePackageComponentV2Factory().create();
            registerPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
            PackageComponentV2 packageComponentV22 = this.packageComponent;
            if (packageComponentV22 == null) {
                Intrinsics.m123828w("packageComponent");
            } else {
                packageComponentV2 = packageComponentV22;
            }
            packageComponentV2.inject((PackageActivityV2) activity);
            return;
        }
        if (activity instanceof HotelDetailGalleryActivity) {
            HotelDetailGalleryActivity hotelDetailGalleryActivity = (HotelDetailGalleryActivity) activity;
            if (hotelDetailGalleryActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                createPackageComponentIfNecessary();
                PackageComponentV2 packageComponentV23 = this.packageComponent;
                if (packageComponentV23 == null) {
                    Intrinsics.m123828w("packageComponent");
                } else {
                    packageComponentV2 = packageComponentV23;
                }
                packageComponentV2.inject(hotelDetailGalleryActivity);
                registerPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
                return;
            }
            return;
        }
        if (activity instanceof HotelGalleryGridActivity) {
            HotelGalleryGridActivity hotelGalleryGridActivity = (HotelGalleryGridActivity) activity;
            if (hotelGalleryGridActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                createPackageComponentIfNecessary();
                PackageComponentV2 packageComponentV24 = this.packageComponent;
                if (packageComponentV24 == null) {
                    Intrinsics.m123828w("packageComponent");
                } else {
                    packageComponentV2 = packageComponentV24;
                }
                packageComponentV2.inject(hotelGalleryGridActivity);
                registerPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
                return;
            }
            return;
        }
        if (activity instanceof HotelFilterActivity) {
            HotelFilterActivity hotelFilterActivity = (HotelFilterActivity) activity;
            if (hotelFilterActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                createPackageComponentIfNecessary();
                PackageComponentV2 packageComponentV25 = this.packageComponent;
                if (packageComponentV25 == null) {
                    Intrinsics.m123828w("packageComponent");
                } else {
                    packageComponentV2 = packageComponentV25;
                }
                packageComponentV2.inject(hotelFilterActivity);
                registerPackagesFragmentsForSortAndFilter(hotelFilterActivity);
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityDestroyed(activity);
        if (activity instanceof PackageActivityV2) {
            unregisterPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
            return;
        }
        if (activity instanceof HotelDetailGalleryActivity) {
            if (((HotelDetailGalleryActivity) activity).getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                unregisterPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
                return;
            }
            return;
        }
        if (activity instanceof HotelGalleryGridActivity) {
            if (((HotelGalleryGridActivity) activity).getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                unregisterPackagesFragmentLifecycleCallback((AppCompatActivity) activity);
            }
        } else if (activity instanceof HotelFilterActivity) {
            HotelFilterActivity hotelFilterActivity = (HotelFilterActivity) activity;
            if (hotelFilterActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                createPackageComponentIfNecessary();
                PackageComponentV2 packageComponentV2 = this.packageComponent;
                if (packageComponentV2 == null) {
                    Intrinsics.m123828w("packageComponent");
                    packageComponentV2 = null;
                }
                packageComponentV2.inject(hotelFilterActivity);
                unregisterPackagesFragmentsForSortAndFilter((AppCompatActivity) activity);
            }
        }
    }
}
