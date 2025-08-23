package com.expedia.bookings.dagger;

import android.location.Location;
import com.expedia.bookings.androidcommon.dagger.ActivityScope;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.AbstractC78335e;
import vt3.C78331a;
import ws3.AbstractC80849q;
import ws3.InterfaceC80856x;

/* compiled from: LocationModule.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007J%\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00050\t2\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bJ%\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\f2\u000e\b\u0001\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/dagger/LocationModule;", "", "<init>", "()V", "Lvt3/e;", "Landroid/location/Location;", "providesLastKnownLocationSubject", "()Lvt3/e;", "subject", "Lws3/q;", "providesLastKnownLocationObservable", "(Lvt3/e;)Lws3/q;", "Lws3/x;", "providesLastKnownLocationObserver", "(Lvt3/e;)Lws3/x;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LocationModule {
    public static final int $stable = 0;

    @ActivityScope
    @NotNull
    public final AbstractC80849q<Location> providesLastKnownLocationObservable(@NotNull AbstractC78335e<Location> subject) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        return subject;
    }

    @ActivityScope
    @NotNull
    public final InterfaceC80856x<Location> providesLastKnownLocationObserver(@NotNull AbstractC78335e<Location> subject) {
        Intrinsics.checkNotNullParameter(subject, "subject");
        return subject;
    }

    @ActivityScope
    @NotNull
    public final AbstractC78335e<Location> providesLastKnownLocationSubject() {
        C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        return c78331aM246046c;
    }
}
