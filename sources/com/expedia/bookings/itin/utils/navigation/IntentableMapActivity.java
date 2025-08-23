package com.expedia.bookings.itin.utils.navigation;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.itin.tripstore.data.NameAddress;
import com.google.android.gms.maps.model.LatLng;
import com.google.gson.C19427e;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Intentable.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J/\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/IntentableMapActivity;", "", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/itin/tripstore/data/NameAddress;", "nameAddress", "Lcom/google/android/gms/maps/model/LatLng;", "latLng", "Lcom/google/gson/e;", "gson", "Landroid/content/Intent;", "createIntent", "(Landroid/content/Context;Lcom/expedia/bookings/itin/tripstore/data/NameAddress;Lcom/google/android/gms/maps/model/LatLng;Lcom/google/gson/e;)Landroid/content/Intent;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface IntentableMapActivity {
    @NotNull
    Intent createIntent(@NotNull Context context, @NotNull NameAddress nameAddress, @NotNull LatLng latLng, @NotNull C19427e gson);
}
