package com.expedia.offline.events;

import com.expedia.bookings.reviews.ReviewsScreenConstantsKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: OperationStatus.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/offline/events/OperationStatus;", "", "status", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getStatus", "()Ljava/lang/String;", ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, "FAILED", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class OperationStatus {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ OperationStatus[] $VALUES;

    @NotNull
    private final String status;
    public static final OperationStatus SUCCESS = new OperationStatus(ReviewsScreenConstantsKt.OFFER_MESSAGE_THEME_SUCCESS, 0, "Success");
    public static final OperationStatus FAILED = new OperationStatus("FAILED", 1, "Failed");

    private static final /* synthetic */ OperationStatus[] $values() {
        return new OperationStatus[]{SUCCESS, FAILED};
    }

    static {
        OperationStatus[] operationStatusArr$values = $values();
        $VALUES = operationStatusArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(operationStatusArr$values);
    }

    private OperationStatus(String str, int i14, String str2) {
        this.status = str2;
    }

    @NotNull
    public static EnumEntries<OperationStatus> getEntries() {
        return $ENTRIES;
    }

    public static OperationStatus valueOf(String str) {
        return (OperationStatus) Enum.valueOf(OperationStatus.class, str);
    }

    public static OperationStatus[] values() {
        return (OperationStatus[]) $VALUES.clone();
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }
}
