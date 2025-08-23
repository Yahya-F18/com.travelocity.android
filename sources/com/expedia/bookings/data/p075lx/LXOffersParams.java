package com.expedia.bookings.data.p075lx;

import com.expedia.bookings.extensions.LocalDateGraphQLExtensionKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.DateInput;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: LXOffersParams.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u000eB\u001b\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\b\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u000b\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXOffersParams;", "", "", "activityId", "Lmd0/fc0;", "selectedDate", "<init>", "(Ljava/lang/String;Lmd0/fc0;)V", "Ljava/lang/String;", "getActivityId", "()Ljava/lang/String;", "Lmd0/fc0;", "getSelectedDate", "()Lmd0/fc0;", "Builder", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class LXOffersParams {

    @NotNull
    private final String activityId;
    private final DateInput selectedDate;

    /* compiled from: LXOffersParams.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00002\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fR\u0016\u0010\u000b\u001a\u00020\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/data/lx/LXOffersParams$Builder;", "", "<init>", "()V", "", "hasValidActivityId", "()Z", "Lorg/joda/time/LocalDate;", "selectedDate", "(Lorg/joda/time/LocalDate;)Lcom/expedia/bookings/data/lx/LXOffersParams$Builder;", "", "activityId", "(Ljava/lang/String;)Lcom/expedia/bookings/data/lx/LXOffersParams$Builder;", "Lcom/expedia/bookings/data/lx/LXOffersParams;", "build", "()Lcom/expedia/bookings/data/lx/LXOffersParams;", "Ljava/lang/String;", "Lmd0/fc0;", "Lmd0/fc0;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Builder {

        @NotNull
        private String activityId = "";
        private DateInput selectedDate;

        private final boolean hasValidActivityId() {
            return !StringsKt.m130339n0(this.activityId);
        }

        @NotNull
        public final Builder activityId(@NotNull String activityId) {
            Intrinsics.checkNotNullParameter(activityId, "activityId");
            this.activityId = activityId;
            return this;
        }

        @NotNull
        public final LXOffersParams build() {
            if (hasValidActivityId()) {
                return new LXOffersParams(this.activityId, this.selectedDate, null);
            }
            throw new IllegalArgumentException("Invalid activity Id");
        }

        @NotNull
        public final Builder selectedDate(LocalDate selectedDate) {
            this.selectedDate = selectedDate != null ? LocalDateGraphQLExtensionKt.toDateInput(selectedDate) : null;
            return this;
        }
    }

    public /* synthetic */ LXOffersParams(String str, DateInput dateInput, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, dateInput);
    }

    @NotNull
    public final String getActivityId() {
        return this.activityId;
    }

    public final DateInput getSelectedDate() {
        return this.selectedDate;
    }

    private LXOffersParams(String str, DateInput dateInput) {
        this.activityId = str;
        this.selectedDate = dateInput;
    }
}
