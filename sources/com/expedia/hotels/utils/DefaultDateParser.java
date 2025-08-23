package com.expedia.hotels.utils;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: DateParser.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\b\u001a\u0004\u0018\u00010\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016R\u0018\u0010\u0004\u001a\n \u0006*\u0004\u0018\u00010\u00050\u0005X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\r"}, m122960d2 = {"Lcom/expedia/hotels/utils/DefaultDateParser;", "Lcom/expedia/hotels/utils/DateParser;", "<init>", "()V", "formatter", "Lorg/joda/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Lorg/joda/time/format/DateTimeFormatter;", "parse", "Lorg/joda/time/LocalDate;", "date", "", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DefaultDateParser implements DateParser {

    @NotNull
    public static final String ISO_DATE_FORMAT = "yyyy-MM-dd";
    private final DateTimeFormatter formatter = DateTimeFormat.forPattern("yyyy-MM-dd");
    public static final int $stable = 8;

    @Override // com.expedia.hotels.utils.DateParser
    public LocalDate parse(@NotNull String date) {
        Intrinsics.checkNotNullParameter(date, "date");
        try {
            return this.formatter.parseLocalDate(date);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }
}
