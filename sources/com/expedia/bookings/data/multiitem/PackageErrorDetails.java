package com.expedia.bookings.data.multiitem;

import com.expedia.bookings.data.ApiError;
import com.expedia.bookings.data.packages.PackageApiError;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageErrorDetails.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0002\b\tB\u0011\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0082\u0001\u0002\n\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/PackageErrorDetails;", "", "errorKey", "", "<init>", "(Ljava/lang/String;)V", "getErrorKey", "()Ljava/lang/String;", "PackageAPIErrorDetails", "ApiErrorDetails", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$ApiErrorDetails;", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$PackageAPIErrorDetails;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class PackageErrorDetails {

    @NotNull
    private final String errorKey;

    /* compiled from: PackageErrorDetails.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$ApiErrorDetails;", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails;", Element.JSON_PROPERTY_KEY, "", "errorCode", "Lcom/expedia/bookings/data/ApiError$Code;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/ApiError$Code;)V", "getKey", "()Ljava/lang/String;", "getErrorCode", "()Lcom/expedia/bookings/data/ApiError$Code;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class ApiErrorDetails extends PackageErrorDetails {

        @NotNull
        private final ApiError.Code errorCode;

        @NotNull
        private final String key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public ApiErrorDetails(@NotNull String key, @NotNull ApiError.Code errorCode) {
            super(key, null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this.key = key;
            this.errorCode = errorCode;
        }

        @NotNull
        public final ApiError.Code getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    /* compiled from: PackageErrorDetails.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/data/multiitem/PackageErrorDetails$PackageAPIErrorDetails;", "Lcom/expedia/bookings/data/multiitem/PackageErrorDetails;", Element.JSON_PROPERTY_KEY, "", "errorCode", "Lcom/expedia/bookings/data/packages/PackageApiError$Code;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/packages/PackageApiError$Code;)V", "getKey", "()Ljava/lang/String;", "getErrorCode", "()Lcom/expedia/bookings/data/packages/PackageApiError$Code;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class PackageAPIErrorDetails extends PackageErrorDetails {

        @NotNull
        private final PackageApiError.Code errorCode;

        @NotNull
        private final String key;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public PackageAPIErrorDetails(@NotNull String key, @NotNull PackageApiError.Code errorCode) {
            super(key, null);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
            this.key = key;
            this.errorCode = errorCode;
        }

        @NotNull
        public final PackageApiError.Code getErrorCode() {
            return this.errorCode;
        }

        @NotNull
        public final String getKey() {
            return this.key;
        }
    }

    public /* synthetic */ PackageErrorDetails(String str, DefaultConstructorMarker defaultConstructorMarker) {
        this(str);
    }

    @NotNull
    public final String getErrorKey() {
        return this.errorKey;
    }

    private PackageErrorDetails(String str) {
        this.errorKey = str;
    }
}
