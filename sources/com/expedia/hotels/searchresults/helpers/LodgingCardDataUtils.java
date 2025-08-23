package com.expedia.hotels.searchresults.helpers;

import cd2.AmenityData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import qr1.C62963h;

/* compiled from: LodgingCardDataUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\b\u001a\u00020\u0005*\u00020\u0004H\u0000¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/helpers/LodgingCardDataUtils;", "", "<init>", "()V", "Loy/c1$c;", "Lcd2/a;", "toAmenityData$hotels_release", "(Loy/c1$c;)Lcd2/a;", "toAmenityData", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LodgingCardDataUtils {
    public static final int $stable = 0;

    @NotNull
    public static final LodgingCardDataUtils INSTANCE = new LodgingCardDataUtils();

    private LodgingCardDataUtils() {
    }

    @NotNull
    public final AmenityData toAmenityData$hotels_release(@NotNull LodgingCard.Amenity amenity) {
        Intrinsics.checkNotNullParameter(amenity, "<this>");
        return new AmenityData(amenity.getText(), C62963h.m195969j(amenity.getIcon().getIcon(), null, null, 3, null), null);
    }
}
