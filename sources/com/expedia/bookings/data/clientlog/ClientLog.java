package com.expedia.bookings.data.clientlog;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.bookings.launch.referral.ShortJourneyConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientLog.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0016\u0018\u00002\u00020\u0001:\u0002$%B\u0091\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001b\u0010\u0019R\u0015\u0010\t\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001d\u0010\u0019R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0015R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b \u0010\u0015R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\"R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b#\u0010\u0015¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/clientlog/ClientLog;", "", "pageName", "", "eventName", "deviceName", "requestTime", "", "responseTime", "processingTime", "requestToUser", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "authenticationType", "errorMessage", "errorCause", "isMobile", "", "deviceType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;)V", "getPageName", "()Ljava/lang/String;", "getEventName", "getDeviceName", "getRequestTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getResponseTime", "getProcessingTime", "getRequestToUser", "getDuaid", "getAuthenticationType", "getErrorMessage", "getErrorCause", "()Z", "getDeviceType", "ResultBuilder", "ResponseCLBuilder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ClientLog {
    private final String authenticationType;
    private final String deviceName;

    @NotNull
    private final String deviceType;
    private final String duaid;
    private final String errorCause;
    private final String errorMessage;
    private final String eventName;
    private final boolean isMobile;
    private final String pageName;
    private final Long processingTime;
    private final Long requestTime;
    private final Long requestToUser;
    private final Long responseTime;

    /* compiled from: ClientLog.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\b\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0010J\u0010\u0010\u000b\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0005J\u0006\u0010\u0012\u001a\u00020\u0013R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/data/clientlog/ClientLog$ResponseCLBuilder;", "", "<init>", "()V", "pageName", "", "eventName", "deviceName", "responseTime", "", "Ljava/lang/Long;", "authenticationType", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "event", "device", "time", "(Ljava/lang/Long;)Lcom/expedia/bookings/data/clientlog/ClientLog$ResponseCLBuilder;", "type", "build", "Lcom/expedia/bookings/data/clientlog/ClientLog;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResponseCLBuilder {
        private String authenticationType;
        private String deviceName;
        private String eventName;
        private String pageName;
        private Long responseTime;

        @NotNull
        public final ResponseCLBuilder authenticationType(String type) {
            this.authenticationType = type;
            return this;
        }

        @NotNull
        public final ClientLog build() {
            return new ClientLog(this.pageName, this.eventName, this.deviceName, null, this.responseTime, null, null, null, this.authenticationType, null, null, false, null, 7808, null);
        }

        @NotNull
        public final ResponseCLBuilder deviceName(String device) {
            this.deviceName = device;
            return this;
        }

        @NotNull
        public final ResponseCLBuilder eventName(String event) {
            this.eventName = event;
            return this;
        }

        @NotNull
        public final ResponseCLBuilder pageName(String page) {
            this.pageName = page;
            return this;
        }

        @NotNull
        public final ResponseCLBuilder responseTime(Long time) {
            this.responseTime = time;
            return this;
        }
    }

    /* compiled from: ClientLog.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0006\u001a\u00020\u00002\b\u0010\u000f\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0007\u001a\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\u0005J\u0015\u0010\b\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0012J\u0015\u0010\u000b\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0012J\u0015\u0010\f\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0012J\u0015\u0010\r\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\u0012J\u0006\u0010\u0013\u001a\u00020\u0014J\u0017\u0010\u0015\u001a\u00020\t2\b\u0010\u0011\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0002\u0010\u0016R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\f\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\nR\u0012\u0010\r\u001a\u0004\u0018\u00010\tX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/data/clientlog/ClientLog$ResultBuilder;", "", "<init>", "()V", "pageName", "", "eventName", "deviceName", "requestTime", "", "Ljava/lang/Long;", "responseTime", "processingTime", "requestToUser", ShortJourneyConstants.SHORT_JOURNEY_PAGE_TITLE, "event", "device", "time", "(Ljava/lang/Long;)Lcom/expedia/bookings/data/clientlog/ClientLog$ResultBuilder;", "build", "Lcom/expedia/bookings/data/clientlog/ClientLog;", "calculateTimeDiff", "(Ljava/lang/Long;)J", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ResultBuilder {
        private String deviceName;
        private String eventName;
        private String pageName;
        private Long processingTime;
        private Long requestTime;
        private Long requestToUser;
        private Long responseTime;

        private final long calculateTimeDiff(Long time) {
            Long l14 = this.requestTime;
            if (time == null || l14 == null) {
                return 0L;
            }
            return time.longValue() - l14.longValue();
        }

        @NotNull
        public final ClientLog build() {
            String str = this.pageName;
            Intrinsics.m123812g(str);
            String str2 = this.eventName;
            Intrinsics.m123812g(str2);
            String str3 = this.deviceName;
            Intrinsics.m123812g(str3);
            return new ClientLog(str, str2, str3, 0L, Long.valueOf(calculateTimeDiff(this.responseTime)), Long.valueOf(calculateTimeDiff(this.processingTime)), Long.valueOf(calculateTimeDiff(this.requestToUser)), null, null, null, null, false, null, 8064, null);
        }

        @NotNull
        public final ResultBuilder deviceName(String device) {
            this.deviceName = device;
            return this;
        }

        @NotNull
        public final ResultBuilder eventName(String event) {
            this.eventName = event;
            return this;
        }

        @NotNull
        public final ResultBuilder pageName(String page) {
            this.pageName = page;
            return this;
        }

        @NotNull
        public final ResultBuilder processingTime(Long time) {
            this.processingTime = time;
            return this;
        }

        @NotNull
        public final ResultBuilder requestTime(Long time) {
            this.requestTime = time;
            return this;
        }

        @NotNull
        public final ResultBuilder requestToUser(Long time) {
            this.requestToUser = time;
            return this;
        }

        @NotNull
        public final ResultBuilder responseTime(Long time) {
            this.responseTime = time;
            return this;
        }
    }

    public ClientLog(String str, String str2, String str3, Long l14, Long l15, Long l16, Long l17, String str4, String str5, String str6, String str7, boolean z14, @NotNull String deviceType) {
        Intrinsics.checkNotNullParameter(deviceType, "deviceType");
        this.pageName = str;
        this.eventName = str2;
        this.deviceName = str3;
        this.requestTime = l14;
        this.responseTime = l15;
        this.processingTime = l16;
        this.requestToUser = l17;
        this.duaid = str4;
        this.authenticationType = str5;
        this.errorMessage = str6;
        this.errorCause = str7;
        this.isMobile = z14;
        this.deviceType = deviceType;
    }

    public final String getAuthenticationType() {
        return this.authenticationType;
    }

    public final String getDeviceName() {
        return this.deviceName;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
    }

    public final String getDuaid() {
        return this.duaid;
    }

    public final String getErrorCause() {
        return this.errorCause;
    }

    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public final String getEventName() {
        return this.eventName;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final Long getProcessingTime() {
        return this.processingTime;
    }

    public final Long getRequestTime() {
        return this.requestTime;
    }

    public final Long getRequestToUser() {
        return this.requestToUser;
    }

    public final Long getResponseTime() {
        return this.responseTime;
    }

    /* renamed from: isMobile, reason: from getter */
    public final boolean getIsMobile() {
        return this.isMobile;
    }

    public /* synthetic */ ClientLog(String str, String str2, String str3, Long l14, Long l15, Long l16, Long l17, String str4, String str5, String str6, String str7, boolean z14, String str8, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, l14, l15, l16, l17, (i14 & 128) != 0 ? null : str4, (i14 & 256) != 0 ? null : str5, (i14 & 512) != 0 ? null : str6, (i14 & 1024) != 0 ? null : str7, (i14 & 2048) != 0 ? true : z14, (i14 & 4096) != 0 ? "android" : str8);
    }
}
