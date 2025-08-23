package com.expedia.bookings.notification;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDeepLinkGenerator.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0003R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/notification/TripsDeepLinkGenerator;", "", "scheme", "", "<init>", "(Ljava/lang/String;)V", "tripsScheme", "getTripsScheme", "()Ljava/lang/String;", "generateForDetails", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "itinNumber", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class TripsDeepLinkGenerator {
    public static final int $stable = 0;

    @NotNull
    private final String scheme;

    @NotNull
    private final String tripsScheme;

    public TripsDeepLinkGenerator(@NotNull String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        this.scheme = scheme;
        this.tripsScheme = scheme + "://trips/";
    }

    @NotNull
    public final String generateForDetails(@NotNull ItinIdentifier itinIdentifier, @NotNull String itinNumber) {
        Intrinsics.checkNotNullParameter(itinIdentifier, "itinIdentifier");
        Intrinsics.checkNotNullParameter(itinNumber, "itinNumber");
        StringBuilder sb4 = new StringBuilder(this.tripsScheme + itinNumber + "?uniqueId=" + itinIdentifier.getUniqueId());
        String legNumber = itinIdentifier.getLegNumber();
        if (legNumber != null) {
            sb4.append("&legIndex=" + legNumber);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    public final String getTripsScheme() {
        return this.tripsScheme;
    }
}
