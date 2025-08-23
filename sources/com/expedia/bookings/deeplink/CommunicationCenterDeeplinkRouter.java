package com.expedia.bookings.deeplink;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.google.android.libraries.places.api.model.PlaceTypes;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import sw3.AbstractC70099b;

/* compiled from: CommunicationCenterDeeplinkRouter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/CommunicationCenterDeeplinkRouter;", "", "<init>", "()V", PlaceTypes.ROUTE, "", "context", "Landroid/content/Context;", "link", "Lcom/expedia/bookings/deeplink/CommunicationCenterDeepLink;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CommunicationCenterDeeplinkRouter {
    public static final int $stable = 0;

    @NotNull
    public static final CommunicationCenterDeeplinkRouter INSTANCE = new CommunicationCenterDeeplinkRouter();

    private CommunicationCenterDeeplinkRouter() {
    }

    public final void route(@NotNull Context context, @NotNull CommunicationCenterDeepLink link) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(link, "link");
        Intent intent = new Intent(context, (Class<?>) PhoneLaunchActivity.class);
        intent.setFlags(603979776);
        AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
        companion.getSerializersModule();
        intent.putExtra(PhoneLaunchActivity.ARG_COMMUNICATION_CENTER_ID, companion.mo175549c(CommunicationCenterDeepLink.INSTANCE.serializer(), link));
        context.startActivity(intent);
    }
}
