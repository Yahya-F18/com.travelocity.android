package com.expedia.shopping.flights.dependency;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.expedia.bookings.androidcommon.banner.notificationsPopup.NotificationsPopupActivity;
import com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks;
import com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity;
import com.expedia.bookings.dagger.AppComponent;
import com.expedia.bookings.dagger.NotificationsPopupComponentFactory;
import com.expedia.bookingservicing.BookingServicingActivity;
import com.expedia.flights.shared.FlightAppFragmentInjectingLifeCycleCallback;
import com.expedia.shopping.flights.activity.FlightActivity;
import com.expedia.shopping.flights.dagger.FlightComponent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightInjectingActivityLifecycleCallbacks.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0016J\u0010\u0010\u0012\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\u0018\u0010\u0013\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016H\u0002J\u0010\u0010\u0017\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0014H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/shopping/flights/dependency/FlightInjectingActivityLifecycleCallbacks;", "Lcom/expedia/bookings/androidcommon/dagger/NoopActivityLifecycleCallbacks;", "appComponent", "Lcom/expedia/bookings/dagger/AppComponent;", "notificationsPopupComponentFactory", "Lcom/expedia/bookings/dagger/NotificationsPopupComponentFactory;", "<init>", "(Lcom/expedia/bookings/dagger/AppComponent;Lcom/expedia/bookings/dagger/NotificationsPopupComponentFactory;)V", "flightInjectingFragmentLifecycleCallbacks", "Lcom/expedia/shopping/flights/dependency/FlightInjectingFragmentLifecycleCallbacks;", "flightAppFragmentInjectingLifeCycleCallback", "Lcom/expedia/flights/shared/FlightAppFragmentInjectingLifeCycleCallback;", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "registerFragmentLifecycleCallback", "Landroidx/appcompat/app/AppCompatActivity;", "flightComponent", "Lcom/expedia/shopping/flights/dagger/FlightComponent;", "unregisterFragmentLifecycleCallback", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class FlightInjectingActivityLifecycleCallbacks extends NoopActivityLifecycleCallbacks {
    public static final int $stable = 8;

    @NotNull
    private final AppComponent appComponent;
    private FlightAppFragmentInjectingLifeCycleCallback flightAppFragmentInjectingLifeCycleCallback;
    private FlightInjectingFragmentLifecycleCallbacks flightInjectingFragmentLifecycleCallbacks;

    @NotNull
    private final NotificationsPopupComponentFactory notificationsPopupComponentFactory;

    public FlightInjectingActivityLifecycleCallbacks(@NotNull AppComponent appComponent, @NotNull NotificationsPopupComponentFactory notificationsPopupComponentFactory) {
        Intrinsics.checkNotNullParameter(appComponent, "appComponent");
        Intrinsics.checkNotNullParameter(notificationsPopupComponentFactory, "notificationsPopupComponentFactory");
        this.appComponent = appComponent;
        this.notificationsPopupComponentFactory = notificationsPopupComponentFactory;
    }

    private final void registerFragmentLifecycleCallback(AppCompatActivity activity, FlightComponent flightComponent) {
        FlightInjectingFragmentLifecycleCallbacks flightInjectingFragmentLifecycleCallbacks = new FlightInjectingFragmentLifecycleCallbacks(flightComponent);
        activity.getSupportFragmentManager().m18183q1(flightInjectingFragmentLifecycleCallbacks, true);
        this.flightInjectingFragmentLifecycleCallbacks = flightInjectingFragmentLifecycleCallbacks;
        Context applicationContext = activity.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        FlightAppFragmentInjectingLifeCycleCallback flightAppFragmentInjectingLifeCycleCallback = new FlightAppFragmentInjectingLifeCycleCallback(applicationContext, this.appComponent.flightsLibSharedComponent().create(flightComponent.sharedViewModel(), flightComponent.pageIdentityProvider(), flightComponent.getGrowthViewModelBuilder(), flightComponent.newGrowthViewModelBuilder()), flightComponent.nonFatalLogger());
        activity.getSupportFragmentManager().m18183q1(flightAppFragmentInjectingLifeCycleCallback, true);
        this.flightAppFragmentInjectingLifeCycleCallback = flightAppFragmentInjectingLifeCycleCallback;
    }

    private final void unregisterFragmentLifecycleCallback(AppCompatActivity activity) {
        FlightInjectingFragmentLifecycleCallbacks flightInjectingFragmentLifecycleCallbacks = this.flightInjectingFragmentLifecycleCallbacks;
        if (flightInjectingFragmentLifecycleCallbacks != null) {
            activity.getSupportFragmentManager().m18123O1(flightInjectingFragmentLifecycleCallbacks);
            this.flightInjectingFragmentLifecycleCallbacks = null;
        }
        FlightAppFragmentInjectingLifeCycleCallback flightAppFragmentInjectingLifeCycleCallback = this.flightAppFragmentInjectingLifeCycleCallback;
        if (flightAppFragmentInjectingLifeCycleCallback != null) {
            activity.getSupportFragmentManager().m18123O1(flightAppFragmentInjectingLifeCycleCallback);
            this.flightAppFragmentInjectingLifeCycleCallback = null;
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(@NotNull Activity activity, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if ((activity instanceof FlightActivity) || (activity instanceof NotificationsPopupActivity) || (activity instanceof BookingServicingActivity)) {
            AbstractAppCompatActivity abstractAppCompatActivity = (AbstractAppCompatActivity) activity;
            if (abstractAppCompatActivity instanceof FlightActivity) {
                FlightComponent flightComponentCreate = this.appComponent.provideFlightComponentFactory().create();
                flightComponentCreate.inject((FlightActivity) activity);
                registerFragmentLifecycleCallback((AppCompatActivity) activity, flightComponentCreate);
            } else if (abstractAppCompatActivity instanceof BookingServicingActivity) {
                FlightComponent flightComponentCreate2 = this.appComponent.provideFlightComponentFactory().create();
                flightComponentCreate2.inject((BookingServicingActivity) activity);
                registerFragmentLifecycleCallback((AppCompatActivity) activity, flightComponentCreate2);
            } else if (abstractAppCompatActivity instanceof NotificationsPopupActivity) {
                NotificationsPopupActivity notificationsPopupActivity = (NotificationsPopupActivity) activity;
                this.notificationsPopupComponentFactory.getComponent(this.appComponent, notificationsPopupActivity).inject(notificationsPopupActivity);
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.dagger.NoopActivityLifecycleCallbacks, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onActivityDestroyed(activity);
        if (activity instanceof FlightActivity) {
            unregisterFragmentLifecycleCallback((AppCompatActivity) activity);
        } else if (activity instanceof BookingServicingActivity) {
            unregisterFragmentLifecycleCallback((AppCompatActivity) activity);
        }
    }
}
