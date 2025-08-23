package com.expedia.bookings.shaketoreport.service;

import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.shaketoreport.service.DirectWordApi;
import com.expedia.bookings.utils.BrandNameProvider;
import com.expedia.bookings.utils.Constants;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import retrofit2.Response;
import ws3.AbstractC80857y;
import ws3.AbstractC80858z;

/* compiled from: ShakeToReportService.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B;\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\u0011JQ\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u00182\u0006\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u001dR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001fR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010 R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010!R\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010!¨\u0006\""}, m122960d2 = {"Lcom/expedia/bookings/shaketoreport/service/ShakeToReportService;", "", "Lcom/expedia/bookings/shaketoreport/service/DirectWordApi;", "directWordApi", "", Constants.APP_VERSION_COOKIE, "Lcom/expedia/bookings/utils/BrandNameProvider;", "brand", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "duaidProvider", "Lws3/y;", "observeOn", "subscribeOn", "<init>", "(Lcom/expedia/bookings/shaketoreport/service/DirectWordApi;Ljava/lang/String;Lcom/expedia/bookings/utils/BrandNameProvider;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lws3/y;Lws3/y;)V", "topic", "buildTopic", "(Ljava/lang/String;)Ljava/lang/String;", "email", "description", "screen", "lob", "path", "severity", "Lws3/z;", "Lretrofit2/Response;", "", "report", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lws3/z;", "Lcom/expedia/bookings/shaketoreport/service/DirectWordApi;", "Ljava/lang/String;", "Lcom/expedia/bookings/utils/BrandNameProvider;", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "Lws3/y;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ShakeToReportService {
    public static final int $stable = 8;

    @NotNull
    private final String appVersion;

    @NotNull
    private final BrandNameProvider brand;

    @NotNull
    private final DirectWordApi directWordApi;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final AbstractC80857y observeOn;

    @NotNull
    private final AbstractC80857y subscribeOn;

    public ShakeToReportService(@NotNull DirectWordApi directWordApi, @NotNull String appVersion, @NotNull BrandNameProvider brand, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull AbstractC80857y observeOn, @NotNull AbstractC80857y subscribeOn) {
        Intrinsics.checkNotNullParameter(directWordApi, "directWordApi");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(brand, "brand");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(observeOn, "observeOn");
        Intrinsics.checkNotNullParameter(subscribeOn, "subscribeOn");
        this.directWordApi = directWordApi;
        this.appVersion = appVersion;
        this.brand = brand;
        this.duaidProvider = duaidProvider;
        this.observeOn = observeOn;
        this.subscribeOn = subscribeOn;
    }

    private final String buildTopic(String topic) {
        return "Android App Dogfood - " + topic;
    }

    @NotNull
    public final AbstractC80858z<Response<Unit>> report(@NotNull String email, @NotNull String description, @NotNull String screen, @NotNull String topic, @NotNull String lob, @NotNull String path, @NotNull String severity) {
        Intrinsics.checkNotNullParameter(email, "email");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(topic, "topic");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(severity, "severity");
        AbstractC80858z<Response<Unit>> abstractC80858zM255848s = DirectWordApi.DefaultImpls.sendFeedback$default(this.directWordApi, new DirectWordRequestBody(email, description, new DirectWordMetaData(this.appVersion, this.brand.getBrandName(), this.duaidProvider.getDuaid(), screen, buildTopic(topic), null, lob, path, severity, null, 544, null)), null, null, 6, null).m255844n(this.observeOn).m255848s(this.subscribeOn);
        Intrinsics.checkNotNullExpressionValue(abstractC80858zM255848s, "subscribeOn(...)");
        return abstractC80858zM255848s;
    }
}
