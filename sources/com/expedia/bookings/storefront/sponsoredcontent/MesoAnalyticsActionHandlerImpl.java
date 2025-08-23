package com.expedia.bookings.storefront.sponsoredcontent;

import com.expedia.bookings.androidcommon.action.MesoAnalyticsAction;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import java.io.IOException;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Request;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74584p;

/* compiled from: MesoAnalyticsActionHandler.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/storefront/sponsoredcontent/MesoAnalyticsActionHandlerImpl;", "Lcom/expedia/bookings/storefront/sponsoredcontent/MesoAnalyticsActionHandler;", "Ltz2/p;", "client", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "buildConfigProvider", "<init>", "(Ltz2/p;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "", "url", "", "sendingAnalyticsRequest", "(Ljava/lang/String;)V", "Lcom/expedia/bookings/androidcommon/action/MesoAnalyticsAction;", "action", "fireAnalytics", "(Lcom/expedia/bookings/androidcommon/action/MesoAnalyticsAction;)V", "fireAnalytic", "Ltz2/p;", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class MesoAnalyticsActionHandlerImpl implements MesoAnalyticsActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final InterfaceC74584p client;

    public MesoAnalyticsActionHandlerImpl(@NotNull InterfaceC74584p client, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(client, "client");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.client = client;
        this.buildConfigProvider = buildConfigProvider;
    }

    private final void sendingAnalyticsRequest(String url) {
        try {
            FirebasePerfOkHttpClient.enqueue(InterfaceC74584p.a.m234658a(this.client, null, 1, null).newCall(new Request.Builder().url(url).build()), new Callback() { // from class: com.expedia.bookings.storefront.sponsoredcontent.MesoAnalyticsActionHandlerImpl.sendingAnalyticsRequest.1
                @Override // okhttp3.Callback
                public void onFailure(Call call, IOException e14) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(e14, "e");
                }

                @Override // okhttp3.Callback
                public void onResponse(Call call, Response response) {
                    Intrinsics.checkNotNullParameter(call, "call");
                    Intrinsics.checkNotNullParameter(response, "response");
                }
            });
        } catch (Exception unused) {
            Log.m40552d("MESO_MARQUEE", "fire analytics failed...");
        }
    }

    @Override // com.expedia.bookings.storefront.sponsoredcontent.MesoAnalyticsActionHandler
    public void fireAnalytic(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (this.buildConfigProvider.getIsDebug()) {
            return;
        }
        sendingAnalyticsRequest(url);
    }

    @Override // com.expedia.bookings.storefront.sponsoredcontent.MesoAnalyticsActionHandler
    public void fireAnalytics(@NotNull MesoAnalyticsAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (this.buildConfigProvider.getIsDebug()) {
            return;
        }
        Iterator<T> it = action.getMesoAdUrls().iterator();
        while (it.hasNext()) {
            sendingAnalyticsRequest((String) it.next());
        }
    }
}
