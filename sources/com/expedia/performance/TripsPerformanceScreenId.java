package com.expedia.performance;

import com.expedia.bookings.androidcommon.performance.ScreenIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsPerformanceScreenId.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/performance/TripsPerformanceScreenId;", "Lcom/expedia/bookings/androidcommon/performance/ScreenIdentifier;", "id", "", GraphQLAction.JSON_PROPERTY_OPERATION_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getId", "()Ljava/lang/String;", "getOperationName", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class TripsPerformanceScreenId implements ScreenIdentifier {
    public static final int $stable = 0;

    @NotNull
    private final String id;

    @NotNull
    private final String operationName;

    public TripsPerformanceScreenId(@NotNull String id4, @NotNull String operationName) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        this.id = id4;
        this.operationName = operationName;
    }

    public static /* synthetic */ TripsPerformanceScreenId copy$default(TripsPerformanceScreenId tripsPerformanceScreenId, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = tripsPerformanceScreenId.id;
        }
        if ((i14 & 2) != 0) {
            str2 = tripsPerformanceScreenId.operationName;
        }
        return tripsPerformanceScreenId.copy(str, str2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOperationName() {
        return this.operationName;
    }

    @NotNull
    public final TripsPerformanceScreenId copy(@NotNull String id4, @NotNull String operationName) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(operationName, "operationName");
        return new TripsPerformanceScreenId(id4, operationName);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsPerformanceScreenId)) {
            return false;
        }
        TripsPerformanceScreenId tripsPerformanceScreenId = (TripsPerformanceScreenId) other;
        return Intrinsics.m123810e(this.id, tripsPerformanceScreenId.id) && Intrinsics.m123810e(this.operationName, tripsPerformanceScreenId.operationName);
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenIdentifier
    @NotNull
    public String getContentId() {
        return ScreenIdentifier.DefaultImpls.getContentId(this);
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenIdentifier
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.androidcommon.performance.ScreenIdentifier
    @NotNull
    public String getOperationName() {
        return this.operationName;
    }

    public int hashCode() {
        return (this.id.hashCode() * 31) + this.operationName.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsPerformanceScreenId(id=" + this.id + ", operationName=" + this.operationName + ")";
    }

    public /* synthetic */ TripsPerformanceScreenId(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? "" : str2);
    }
}
