package com.expedia.keyComponents;

import com.expedia.bookings.androidcommon.data.lodging.PdpNTTIComponentListTypes;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyComponentsProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H&¨\u0006\b"}, m122960d2 = {"Lcom/expedia/keyComponents/KeyComponentsProvider;", "", "provideKeyComponents", "Lcom/expedia/keyComponents/ScreenData;", CarConstants.KEY_LINE_OF_BUSINESS, "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "nttiComponentListTypes", "Lcom/expedia/bookings/androidcommon/data/lodging/PdpNTTIComponentListTypes;", "shopping-store_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface KeyComponentsProvider {
    ScreenData provideKeyComponents(@NotNull LineOfBusiness lineOfBusiness, @NotNull PdpNTTIComponentListTypes nttiComponentListTypes);
}
