package com.expedia.bookings.sdui.map;

import android.content.Context;
import android.content.Intent;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImplicitIntentFactory.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007H&¨\u0006\t"}, m122960d2 = {"Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;", "", "createOpenMapCoordsQueryIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", C20311h.a.f69492b, "", C20311h.a.f69493c, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface ImplicitIntentFactory {
    @NotNull
    Intent createOpenMapCoordsQueryIntent(@NotNull Context context, float latitude, float longitude);
}
