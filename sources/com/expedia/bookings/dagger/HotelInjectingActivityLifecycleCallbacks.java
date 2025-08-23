package com.expedia.bookings.dagger;

import android.app.Activity;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.data.Codes;
import com.expedia.hotels.infosite.details.fullScreenGallery.FullScreenGalleryActivity;
import com.expedia.hotels.infosite.details.fullScreenGallery.dagger.FullScreenGalleryComponent;
import com.expedia.hotels.infosite.details.fullScreenGallery.repository.FullScreenGalleryRepository;
import com.expedia.hotels.infosite.details.gallery.HotelDetailGalleryActivity;
import com.expedia.hotels.infosite.details.gallery.grid.HotelGalleryGridActivity;
import com.expedia.hotels.main.HotelActivity;
import com.expedia.hotels.search.sortAndFilter.HotelFilterActivity;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelInjectingActivityLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0016J\u0010\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u001a\u001a\u00020\u0014H\u0002J\u0010\u0010\u001b\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001cH\u0002J\u0010\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u001cH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R.\u0010\u0006\u001a\"\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007j\u0010\u0012\u0004\u0012\u00020\b\u0012\u0006\u0012\u0004\u0018\u00010\t`\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082.¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/bookings/dagger/HotelInjectingActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;)V", "fragmentCallbackMap", "Ljava/util/HashMap;", "", "Lcom/expedia/bookings/dagger/HotelInjectingFragmentLifecycleCallbacks;", "Lkotlin/collections/HashMap;", "hotelComponent", "Lcom/expedia/bookings/dagger/HotelComponent;", "hotelFullScreenComponent", "Lcom/expedia/hotels/infosite/details/fullScreenGallery/dagger/FullScreenGalleryComponent;", "getHotelFullScreenComponent", "()Lcom/expedia/hotels/infosite/details/fullScreenGallery/dagger/FullScreenGalleryComponent;", "hotelFullScreenComponent$delegate", "Lkotlin/Lazy;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "createHotelComponentIfNecessary", "registerFragmentLifecycleCallback", "Landroidx/appcompat/app/AppCompatActivity;", "unregisterFragmentLifecycleCallback", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HotelInjectingActivityLifecycleCallbacks extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;

    @NotNull
    private final HashMap<String, HotelInjectingFragmentLifecycleCallbacks> fragmentCallbackMap;
    private HotelComponent hotelComponent;

    /* renamed from: hotelFullScreenComponent$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy hotelFullScreenComponent;

    public HotelInjectingActivityLifecycleCallbacks(@NotNull AppComponent appComponent) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        this.appComponent = appComponent;
        this.fragmentCallbackMap = new HashMap<>();
        this.hotelFullScreenComponent = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.dagger.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return HotelInjectingActivityLifecycleCallbacks.hotelFullScreenComponent_delegate$lambda$0(this.f48247d);
            }
        });
    }

    private final void createHotelComponentIfNecessary() {
        if (this.hotelComponent == null) {
            this.hotelComponent = this.appComponent.provideHotelComponentFactory().create();
        }
    }

    private final FullScreenGalleryComponent getHotelFullScreenComponent() {
        return (FullScreenGalleryComponent) this.hotelFullScreenComponent.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FullScreenGalleryComponent hotelFullScreenComponent_delegate$lambda$0(HotelInjectingActivityLifecycleCallbacks hotelInjectingActivityLifecycleCallbacks) {
        hotelInjectingActivityLifecycleCallbacks.createHotelComponentIfNecessary();
        FullScreenGalleryComponent.Factory factoryFullScreenGalleryFactory = hotelInjectingActivityLifecycleCallbacks.appComponent.fullScreenGalleryFactory();
        HotelComponent hotelComponent = hotelInjectingActivityLifecycleCallbacks.hotelComponent;
        HotelComponent hotelComponent2 = null;
        if (hotelComponent == null) {
            Intrinsics.m123828w("hotelComponent");
            hotelComponent = null;
        }
        FullScreenGalleryRepository fullScreenGalleryRepository = hotelComponent.fullScreenGalleryRepository();
        HotelComponent hotelComponent3 = hotelInjectingActivityLifecycleCallbacks.hotelComponent;
        if (hotelComponent3 == null) {
            Intrinsics.m123828w("hotelComponent");
        } else {
            hotelComponent2 = hotelComponent3;
        }
        return factoryFullScreenGalleryFactory.create(fullScreenGalleryRepository, hotelComponent2.hotelsTracking());
    }

    private final void registerFragmentLifecycleCallback(AppCompatActivity activity) {
        AppComponent appComponent = this.appComponent;
        HotelComponent hotelComponent = this.hotelComponent;
        if (hotelComponent == null) {
            Intrinsics.m123828w("hotelComponent");
            hotelComponent = null;
        }
        HotelInjectingFragmentLifecycleCallbacks hotelInjectingFragmentLifecycleCallbacks = new HotelInjectingFragmentLifecycleCallbacks(appComponent, hotelComponent);
        this.fragmentCallbackMap.put(activity.getLocalClassName(), hotelInjectingFragmentLifecycleCallbacks);
        activity.getSupportFragmentManager().m18183q1(hotelInjectingFragmentLifecycleCallbacks, true);
    }

    private final void unregisterFragmentLifecycleCallback(AppCompatActivity activity) {
        HotelInjectingFragmentLifecycleCallbacks hotelInjectingFragmentLifecycleCallbacks = this.fragmentCallbackMap.get(activity.getLocalClassName());
        if (hotelInjectingFragmentLifecycleCallbacks != null) {
            activity.getSupportFragmentManager().m18123O1(hotelInjectingFragmentLifecycleCallbacks);
            this.fragmentCallbackMap.put(activity.getLocalClassName(), null);
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityCreated(activity, savedInstanceState);
        HotelComponent hotelComponent = null;
        if (activity instanceof HotelActivity) {
            HotelComponent hotelComponentCreate = this.appComponent.provideHotelComponentFactory().create();
            this.hotelComponent = hotelComponentCreate;
            if (hotelComponentCreate == null) {
                Intrinsics.m123828w("hotelComponent");
            } else {
                hotelComponent = hotelComponentCreate;
            }
            hotelComponent.inject((HotelActivity) activity);
            registerFragmentLifecycleCallback((AppCompatActivity) activity);
            return;
        }
        if (activity instanceof HotelDetailGalleryActivity) {
            HotelDetailGalleryActivity hotelDetailGalleryActivity = (HotelDetailGalleryActivity) activity;
            if (hotelDetailGalleryActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                return;
            }
            createHotelComponentIfNecessary();
            HotelComponent hotelComponent2 = this.hotelComponent;
            if (hotelComponent2 == null) {
                Intrinsics.m123828w("hotelComponent");
            } else {
                hotelComponent = hotelComponent2;
            }
            hotelComponent.inject(hotelDetailGalleryActivity);
            registerFragmentLifecycleCallback((AppCompatActivity) activity);
            return;
        }
        if (activity instanceof HotelFilterActivity) {
            HotelFilterActivity hotelFilterActivity = (HotelFilterActivity) activity;
            if (hotelFilterActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                return;
            }
            createHotelComponentIfNecessary();
            HotelComponent hotelComponent3 = this.hotelComponent;
            if (hotelComponent3 == null) {
                Intrinsics.m123828w("hotelComponent");
            } else {
                hotelComponent = hotelComponent3;
            }
            hotelComponent.inject(hotelFilterActivity);
            registerFragmentLifecycleCallback((AppCompatActivity) activity);
            return;
        }
        if (!(activity instanceof HotelGalleryGridActivity)) {
            if (activity instanceof FullScreenGalleryActivity) {
                getHotelFullScreenComponent().inject((FullScreenGalleryActivity) activity);
                return;
            }
            return;
        }
        HotelGalleryGridActivity hotelGalleryGridActivity = (HotelGalleryGridActivity) activity;
        if (hotelGalleryGridActivity.getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
            return;
        }
        createHotelComponentIfNecessary();
        HotelComponent hotelComponent4 = this.hotelComponent;
        if (hotelComponent4 == null) {
            Intrinsics.m123828w("hotelComponent");
        } else {
            hotelComponent = hotelComponent4;
        }
        hotelComponent.inject(hotelGalleryGridActivity);
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityDestroyed(activity);
        if (activity instanceof HotelActivity) {
            if (((HotelActivity) activity).getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                return;
            }
            unregisterFragmentLifecycleCallback((AppCompatActivity) activity);
        } else if (activity instanceof HotelDetailGalleryActivity) {
            if (((HotelDetailGalleryActivity) activity).getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                return;
            }
            unregisterFragmentLifecycleCallback((AppCompatActivity) activity);
        } else {
            if (!(activity instanceof HotelFilterActivity) || ((HotelFilterActivity) activity).getIntent().getBooleanExtra(Codes.ARG_IS_FROM_PACKAGE, false)) {
                return;
            }
            unregisterFragmentLifecycleCallback((AppCompatActivity) activity);
        }
    }
}
