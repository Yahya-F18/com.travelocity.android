package com.expedia.bookings.androidcommon.checkout;

import com.expedia.bookings.androidcommon.utils.ServerXDebugTraceController;
import com.expedia.bookings.platformfeatures.buildconfig.BuildConfigProvider;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewHeaderProvider.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProviderImpl;", "Lcom/expedia/bookings/androidcommon/checkout/WebViewHeaderProvider;", "serverXDebugTraceController", "Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;", "buildConfigProvider", "Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/ServerXDebugTraceController;Lcom/expedia/bookings/platformfeatures/buildconfig/BuildConfigProvider;)V", "headers", "", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class WebViewHeaderProviderImpl implements WebViewHeaderProvider {
    public static final int $stable = 8;

    @NotNull
    private final BuildConfigProvider buildConfigProvider;

    @NotNull
    private final ServerXDebugTraceController serverXDebugTraceController;

    public WebViewHeaderProviderImpl(@NotNull ServerXDebugTraceController serverXDebugTraceController, @NotNull BuildConfigProvider buildConfigProvider) {
        Intrinsics.checkNotNullParameter(serverXDebugTraceController, "serverXDebugTraceController");
        Intrinsics.checkNotNullParameter(buildConfigProvider, "buildConfigProvider");
        this.serverXDebugTraceController = serverXDebugTraceController;
        this.buildConfigProvider = buildConfigProvider;
    }

    @Override // com.expedia.bookings.androidcommon.checkout.WebViewHeaderProvider
    @NotNull
    public Map<String, String> headers() {
        Map mapM123581c = C41076s.m123581c();
        if (this.serverXDebugTraceController.isXDebugTracingAvailable()) {
            mapM123581c.put("x-debug-trace", this.serverXDebugTraceController.getXDebugTokenAndRefreshIfNeeded());
        }
        if (Intrinsics.m123810e(this.buildConfigProvider.getFlavor(), "hcom")) {
            mapM123581c.put("x-hob-app", "1");
        }
        mapM123581c.put("Client-Info", this.buildConfigProvider.getClientInfo());
        return C41076s.m123580b(mapM123581c);
    }
}
