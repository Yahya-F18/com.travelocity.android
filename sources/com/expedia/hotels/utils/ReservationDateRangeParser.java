package com.expedia.hotels.utils;

import com.expedia.bookings.data.hotels.ReservationDates;
import com.expedia.bookings.utils.StringExtKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;

/* compiled from: ReservationDateRangeParser.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\n\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0016R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\fX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/hotels/utils/ReservationDateRangeParser;", "Lcom/expedia/hotels/utils/ReservationParser;", "uriParameterExtractor", "Lcom/expedia/hotels/utils/ParameterExtractor;", "<init>", "(Lcom/expedia/hotels/utils/ParameterExtractor;)V", "urlString", "", "(Ljava/lang/String;)V", "dateParser", "Lcom/expedia/hotels/utils/DateParser;", "queryParams", "", "parseDates", "Lcom/expedia/bookings/data/hotels/ReservationDates;", "Companion", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ReservationDateRangeParser implements ReservationParser {

    @NotNull
    private static final String QUERY_KEY_CHECK_IN = "chkin";

    @NotNull
    private static final String QUERY_KEY_CHECK_OUT = "chkout";

    @NotNull
    private final DateParser dateParser;

    @NotNull
    private final Map<String, String> queryParams;
    public static final int $stable = 8;

    public ReservationDateRangeParser(@NotNull ParameterExtractor uriParameterExtractor) {
        Intrinsics.checkNotNullParameter(uriParameterExtractor, "uriParameterExtractor");
        this.dateParser = new DefaultDateParser();
        this.queryParams = uriParameterExtractor.extractParameters();
    }

    @Override // com.expedia.hotels.utils.ReservationParser
    public ReservationDates parseDates() {
        String strNullIfBlank = StringExtKt.nullIfBlank(this.queryParams.get(QUERY_KEY_CHECK_IN));
        String strNullIfBlank2 = StringExtKt.nullIfBlank(this.queryParams.get(QUERY_KEY_CHECK_OUT));
        if (strNullIfBlank == null || strNullIfBlank2 == null) {
            return null;
        }
        LocalDate localDate = this.dateParser.parse(strNullIfBlank);
        LocalDate localDate2 = this.dateParser.parse(strNullIfBlank2);
        if (localDate == null || localDate2 == null) {
            return null;
        }
        return new ReservationDates(localDate, localDate2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReservationDateRangeParser(@NotNull String urlString) {
        this(new UriParameterExtractor(urlString));
        Intrinsics.checkNotNullParameter(urlString, "urlString");
    }
}
