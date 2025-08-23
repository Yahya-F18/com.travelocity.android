package com.expedia.bookings.itin.utils.navigation;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import kotlin.Deprecated;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinIdentifierGsonParserInterface.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0003H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifierGsonParserInterface;", "", "toJson", "", "itinIdentifier", "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "fromJson", TypeaheadConstants.RESPONSE_FORMAT, "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface ItinIdentifierGsonParserInterface {
    @NotNull
    ItinIdentifier fromJson(@NotNull String json);

    @NotNull
    String toJson(@NotNull ItinIdentifier itinIdentifier);
}
