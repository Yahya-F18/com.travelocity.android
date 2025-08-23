package com.expedia.communications.util;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.EGWebViewLauncher;
import com.expedia.bookings.server.EndpointProviderInterface;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ur1.InterfaceC76255b;

/* compiled from: ExploreTripsDefaultUrlProvider.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/communications/util/ExploreTripsDefaultUrlProviderImpl;", "Lcom/expedia/communications/util/ExploreTripsDefaultUrlProvider;", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "egWebViewLauncher", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "endpointProvider", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;Lcom/expedia/bookings/server/EndpointProviderInterface;)V", "", "getDefaultExploreTripsUrl", "()Ljava/lang/String;", "Lur1/b$e;", "action", "", "navigateToExploreTrips", "(Lur1/b$e;)V", "Lcom/expedia/bookings/androidcommon/utils/EGWebViewLauncher;", "Lcom/expedia/bookings/server/EndpointProviderInterface;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class ExploreTripsDefaultUrlProviderImpl implements ExploreTripsDefaultUrlProvider {
    public static final int $stable = 8;

    @NotNull
    private final EGWebViewLauncher egWebViewLauncher;

    @NotNull
    private final EndpointProviderInterface endpointProvider;

    public ExploreTripsDefaultUrlProviderImpl(@NotNull EGWebViewLauncher egWebViewLauncher, @NotNull EndpointProviderInterface endpointProvider) {
        Intrinsics.checkNotNullParameter(egWebViewLauncher, "egWebViewLauncher");
        Intrinsics.checkNotNullParameter(endpointProvider, "endpointProvider");
        this.egWebViewLauncher = egWebViewLauncher;
        this.endpointProvider = endpointProvider;
    }

    private final String getDefaultExploreTripsUrl() {
        return this.endpointProvider.getE3EndpointUrl() + Constants.COMMSCENTER_EXPLORE_DEALS_ENDPOINT;
    }

    @Override // com.expedia.communications.util.ExploreTripsDefaultUrlProvider
    public void navigateToExploreTrips(@NotNull InterfaceC76255b.e action) {
        Intrinsics.checkNotNullParameter(action, "action");
        EGWebViewLauncher eGWebViewLauncher = this.egWebViewLauncher;
        Context context = action.getContext();
        String url = action.getUrl();
        if (StringsKt.m130339n0(url)) {
            url = getDefaultExploreTripsUrl();
        }
        EGWebViewLauncher.DefaultImpls.launchWebViewActivityWithStringTitle$default(eGWebViewLauncher, context, action.getTitle(), url, null, false, false, false, false, false, false, 1008, null);
    }
}
