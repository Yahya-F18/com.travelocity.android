package com.expedia.creditcard.utils;

import kotlin.Metadata;

/* compiled from: LongExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\b\n\u0002\u0010\t\n\u0002\b\u0002\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0000\u001a\f\u0010\u0003\u001a\u00020\u0001*\u00020\u0002H\u0000¨\u0006\u0004"}, m122960d2 = {"convertMillisToMinutes", "", "", "convertMillisToSeconds", "credit-card_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class LongExtensionsKt {
    public static final int convertMillisToMinutes(long j14) {
        return (int) ((j14 / 1000) / 60);
    }

    public static final int convertMillisToSeconds(long j14) {
        return (int) ((j14 / 1000) % 60);
    }
}
