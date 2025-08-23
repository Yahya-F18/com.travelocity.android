package com.expedia.hotels.extensions;

import com.expedia.p125lx.common.MapConstants;
import kotlin.Metadata;

/* compiled from: DoubleExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u000b\n\u0002\u0010\u0006\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, m122960d2 = {"isWholeNumber", "", "", "hotels_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DoubleExtensionsKt {
    public static final boolean isWholeNumber(double d14) {
        return d14 - ((double) ((int) d14)) == MapConstants.DEFAULT_COORDINATE;
    }
}
