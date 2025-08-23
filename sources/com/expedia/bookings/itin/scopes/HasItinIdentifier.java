package com.expedia.bookings.itin.scopes;

import com.expedia.bookings.itin.utils.navigation.ItinIdentifier;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Dependencies.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/bookings/itin/scopes/HasItinIdentifier;", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "getIdentifier", "()Lcom/expedia/bookings/itin/utils/navigation/ItinIdentifier;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public interface HasItinIdentifier {
    @NotNull
    ItinIdentifier getIdentifier();
}
