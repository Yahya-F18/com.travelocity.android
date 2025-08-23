package com.expedia.bookings.itin.utils.navigation;

import com.expedia.flights.shared.FlightsConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinIdentifier.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J+\u0010\u000f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0013HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierImpl;", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinId", "", "uniqueId", FlightsConstants.LEG_NUMBER, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getItinId", "()Ljava/lang/String;", "getUniqueId", "getLegNumber", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class ItinIdentifierImpl implements ItinIdentifier {
    public static final int $stable = 0;

    @NotNull
    private final String itinId;
    private final String legNumber;
    private final String uniqueId;

    public ItinIdentifierImpl(@NotNull String itinId, String str, String str2) {
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        this.itinId = itinId;
        this.uniqueId = str;
        this.legNumber = str2;
    }

    public static /* synthetic */ ItinIdentifierImpl copy$default(ItinIdentifierImpl itinIdentifierImpl, String str, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = itinIdentifierImpl.itinId;
        }
        if ((i14 & 2) != 0) {
            str2 = itinIdentifierImpl.uniqueId;
        }
        if ((i14 & 4) != 0) {
            str3 = itinIdentifierImpl.legNumber;
        }
        return itinIdentifierImpl.copy(str, str2, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getItinId() {
        return this.itinId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUniqueId() {
        return this.uniqueId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLegNumber() {
        return this.legNumber;
    }

    @NotNull
    public final ItinIdentifierImpl copy(@NotNull String itinId, String uniqueId, String legNumber) {
        Intrinsics.checkNotNullParameter(itinId, "itinId");
        return new ItinIdentifierImpl(itinId, uniqueId, legNumber);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ItinIdentifierImpl)) {
            return false;
        }
        ItinIdentifierImpl itinIdentifierImpl = (ItinIdentifierImpl) other;
        return Intrinsics.m123810e(this.itinId, itinIdentifierImpl.itinId) && Intrinsics.m123810e(this.uniqueId, itinIdentifierImpl.uniqueId) && Intrinsics.m123810e(this.legNumber, itinIdentifierImpl.legNumber);
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinIdentifier
    @NotNull
    public String getItinId() {
        return this.itinId;
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinIdentifier
    public String getLegNumber() {
        return this.legNumber;
    }

    @Override // com.expedia.bookings.itin.utils.navigation.ItinIdentifier
    public String getUniqueId() {
        return this.uniqueId;
    }

    public int hashCode() {
        int iHashCode = this.itinId.hashCode() * 31;
        String str = this.uniqueId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.legNumber;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ItinIdentifierImpl(itinId=" + this.itinId + ", uniqueId=" + this.uniqueId + ", legNumber=" + this.legNumber + ")";
    }
}
