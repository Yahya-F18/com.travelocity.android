package com.expedia.bookings.utils;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NetworkError.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00020\u0001:\u0003\u000b\f\rB\u001b\b\u0004\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0006\u0010\n\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b\u0082\u0001\u0003\u000e\u000f\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/utils/NetworkError;", "", "group", "", "subGroup", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getGroup", "()Ljava/lang/String;", "getSubGroup", "getTrackingName", "NoInternet", "Timeout", "Unknown", "Lcom/expedia/bookings/utils/NetworkError$NoInternet;", "Lcom/expedia/bookings/utils/NetworkError$Timeout;", "Lcom/expedia/bookings/utils/NetworkError$Unknown;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class NetworkError {

    @NotNull
    private final String group;
    private final String subGroup;

    /* compiled from: NetworkError.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/utils/NetworkError$NoInternet;", "Lcom/expedia/bookings/utils/NetworkError;", "subGroup", "", "<init>", "(Ljava/lang/String;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class NoInternet extends NetworkError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public NoInternet(@NotNull String subGroup) {
            super("NetworkError", subGroup, null);
            Intrinsics.checkNotNullParameter(subGroup, "subGroup");
        }
    }

    /* compiled from: NetworkError.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/utils/NetworkError$Timeout;", "Lcom/expedia/bookings/utils/NetworkError;", "<init>", "()V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Timeout extends NetworkError {

        @NotNull
        public static final Timeout INSTANCE = new Timeout();

        /* JADX WARN: Multi-variable type inference failed */
        private Timeout() {
            super("NetworkTimeOut", null, 0 == true ? 1 : 0);
        }
    }

    /* compiled from: NetworkError.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/utils/NetworkError$Unknown;", "Lcom/expedia/bookings/utils/NetworkError;", "subGroup", "", "<init>", "(Ljava/lang/String;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Unknown extends NetworkError {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Unknown(@NotNull String subGroup) {
            super("UnknownRetrofitError", subGroup, null);
            Intrinsics.checkNotNullParameter(subGroup, "subGroup");
        }
    }

    public /* synthetic */ NetworkError(String str, String str2, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2);
    }

    @NotNull
    public final String getGroup() {
        return this.group;
    }

    public final String getSubGroup() {
        return this.subGroup;
    }

    @NotNull
    public final String getTrackingName() {
        String str = this.subGroup;
        if (str == null || str.length() <= 0) {
            return this.group;
        }
        return this.group + TypeaheadConstants.DOT_VALUE + this.subGroup;
    }

    private NetworkError(String str, String str2) {
        this.group = str;
        this.subGroup = str2;
    }
}
