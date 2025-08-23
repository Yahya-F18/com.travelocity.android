package com.expedia.legacy.data;

import com.expedia.bookings.data.flights.RichContent;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightRichContentMapper.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\n\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0007J\"\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\f2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006R$\u0010\u0004\u001a\u0016\u0012\u0012\u0012\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0018\u00010\u00060\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/legacy/data/FlightRichContentMapper;", "", "<init>", "()V", "arrayOfRichContentInfo", "", "", "", "Lcom/expedia/bookings/data/flights/RichContent;", "[Ljava/util/Map;", "getRichContentInfoForLegNumber", "legNo", "", "legId", "setRichContentInfoForLeg", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "richContentInfo", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightRichContentMapper {
    public static final int $stable = 8;

    @NotNull
    private final Map<String, RichContent>[] arrayOfRichContentInfo = new Map[5];

    public final RichContent getRichContentInfoForLegNumber(int legNo, @NotNull String legId) {
        Intrinsics.checkNotNullParameter(legId, "legId");
        Map<String, RichContent> map = this.arrayOfRichContentInfo[legNo];
        if (map != null) {
            return map.get(legId);
        }
        return null;
    }

    public final void setRichContentInfoForLeg(int index, @NotNull Map<String, RichContent> richContentInfo) {
        Intrinsics.checkNotNullParameter(richContentInfo, "richContentInfo");
        this.arrayOfRichContentInfo[index] = richContentInfo;
    }
}
