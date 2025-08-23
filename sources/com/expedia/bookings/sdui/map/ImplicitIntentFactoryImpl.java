package com.expedia.bookings.sdui.map;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.salesforce.marketingcloud.storage.p158db.C20311h;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImplicitIntentFactory.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/sdui/map/ImplicitIntentFactoryImpl;", "Lcom/expedia/bookings/sdui/map/ImplicitIntentFactory;", "<init>", "()V", "createOpenMapCoordsQueryIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", C20311h.a.f69492b, "", C20311h.a.f69493c, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ImplicitIntentFactoryImpl implements ImplicitIntentFactory {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.sdui.map.ImplicitIntentFactory
    @NotNull
    public Intent createOpenMapCoordsQueryIntent(@NotNull Context context, float latitude, float longitude) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse("geo:0,0?q=" + latitude + "," + longitude));
        return intent;
    }
}
