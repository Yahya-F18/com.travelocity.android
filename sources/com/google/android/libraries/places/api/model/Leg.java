package com.google.android.libraries.places.api.model;

import android.os.Parcelable;
import androidx.annotation.RecentlyNonNull;
import java.time.Duration;

/* compiled from: com.google.android.libraries.places:places@@4.1.0 */
/* loaded from: classes10.dex */
public abstract class Leg implements Parcelable {
    @RecentlyNonNull
    public static Leg newInstance(@RecentlyNonNull Duration duration, int i14) {
        return new zzcq(duration, i14);
    }

    public abstract int getDistanceMeters();

    @RecentlyNonNull
    public abstract Duration getDuration();
}
