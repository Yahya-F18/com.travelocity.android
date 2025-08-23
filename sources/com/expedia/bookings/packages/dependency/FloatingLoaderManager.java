package com.expedia.bookings.packages.dependency;

import android.os.Bundle;
import com.expedia.packages.data.PackagesConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FloatingLoaderManager.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/packages/dependency/FloatingLoaderManager;", "", "Lvt3/b;", "", "packagesFloatingLoaderSubject", "flightsFloatingLoaderSubject", "<init>", "(Lvt3/b;Lvt3/b;)V", "Landroid/os/Bundle;", Condition.JSON_PROPERTY_ARGUMENTS, "getCorrectLoader", "(Landroid/os/Bundle;)Lvt3/b;", "Lvt3/b;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class FloatingLoaderManager {
    public static final int $stable = 8;

    @NotNull
    private final C78332b<Boolean> flightsFloatingLoaderSubject;

    @NotNull
    private final C78332b<Boolean> packagesFloatingLoaderSubject;

    public FloatingLoaderManager(@NotNull C78332b<Boolean> packagesFloatingLoaderSubject, @NotNull C78332b<Boolean> flightsFloatingLoaderSubject) {
        Intrinsics.checkNotNullParameter(packagesFloatingLoaderSubject, "packagesFloatingLoaderSubject");
        Intrinsics.checkNotNullParameter(flightsFloatingLoaderSubject, "flightsFloatingLoaderSubject");
        this.packagesFloatingLoaderSubject = packagesFloatingLoaderSubject;
        this.flightsFloatingLoaderSubject = flightsFloatingLoaderSubject;
    }

    public final C78332b<Boolean> getCorrectLoader(Bundle arguments) {
        return (arguments == null || !arguments.getBoolean(PackagesConstants.IS_FLIGHTS_FLOATING_LOADER)) ? this.packagesFloatingLoaderSubject : this.flightsFloatingLoaderSubject;
    }
}
