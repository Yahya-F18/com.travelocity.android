package com.expedia.bookings.egTrueValue;

import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGTrueValueResponse.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0018B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse;", "", "status", "", "data", "Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;Ljava/lang/String;)V", "getStatus", "()Ljava/lang/String;", "getData", "()Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", "getMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "Data", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class EGTrueValueResponse {
    public static final int $stable = 0;

    @NotNull
    private final Data data;
    private final String message;

    @NotNull
    private final String status;

    /* compiled from: EGTrueValueResponse.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/egTrueValue/EGTrueValueResponse$Data;", "", AppsFlyerConstants.TRUE_VALUE_AMOUNT, "", "currency", "", "<init>", "(DLjava/lang/String;)V", "getEgTrueValueAmountLocal", "()D", "getCurrency", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Data {
        public static final int $stable = 0;

        @NotNull
        private final String currency;
        private final double egTrueValueAmountLocal;

        public Data(double d14, @NotNull String currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            this.egTrueValueAmountLocal = d14;
            this.currency = currency;
        }

        public static /* synthetic */ Data copy$default(Data data, double d14, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                d14 = data.egTrueValueAmountLocal;
            }
            if ((i14 & 2) != 0) {
                str = data.currency;
            }
            return data.copy(d14, str);
        }

        /* renamed from: component1, reason: from getter */
        public final double getEgTrueValueAmountLocal() {
            return this.egTrueValueAmountLocal;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getCurrency() {
            return this.currency;
        }

        @NotNull
        public final Data copy(double egTrueValueAmountLocal, @NotNull String currency) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            return new Data(egTrueValueAmountLocal, currency);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Data)) {
                return false;
            }
            Data data = (Data) other;
            return Double.compare(this.egTrueValueAmountLocal, data.egTrueValueAmountLocal) == 0 && Intrinsics.m123810e(this.currency, data.currency);
        }

        @NotNull
        public final String getCurrency() {
            return this.currency;
        }

        public final double getEgTrueValueAmountLocal() {
            return this.egTrueValueAmountLocal;
        }

        public int hashCode() {
            return (Double.hashCode(this.egTrueValueAmountLocal) * 31) + this.currency.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(egTrueValueAmountLocal=" + this.egTrueValueAmountLocal + ", currency=" + this.currency + ")";
        }
    }

    public EGTrueValueResponse(@NotNull String status, @NotNull Data data, String str) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(data, "data");
        this.status = status;
        this.data = data;
        this.message = str;
    }

    public static /* synthetic */ EGTrueValueResponse copy$default(EGTrueValueResponse eGTrueValueResponse, String str, Data data, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGTrueValueResponse.status;
        }
        if ((i14 & 2) != 0) {
            data = eGTrueValueResponse.data;
        }
        if ((i14 & 4) != 0) {
            str2 = eGTrueValueResponse.message;
        }
        return eGTrueValueResponse.copy(str, data, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final Data getData() {
        return this.data;
    }

    /* renamed from: component3, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final EGTrueValueResponse copy(@NotNull String status, @NotNull Data data, String message) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(data, "data");
        return new EGTrueValueResponse(status, data, message);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGTrueValueResponse)) {
            return false;
        }
        EGTrueValueResponse eGTrueValueResponse = (EGTrueValueResponse) other;
        return Intrinsics.m123810e(this.status, eGTrueValueResponse.status) && Intrinsics.m123810e(this.data, eGTrueValueResponse.data) && Intrinsics.m123810e(this.message, eGTrueValueResponse.message);
    }

    @NotNull
    public final Data getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int iHashCode = ((this.status.hashCode() * 31) + this.data.hashCode()) * 31;
        String str = this.message;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "EGTrueValueResponse(status=" + this.status + ", data=" + this.data + ", message=" + this.message + ")";
    }

    public /* synthetic */ EGTrueValueResponse(String str, Data data, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, data, (i14 & 4) != 0 ? null : str2);
    }
}
