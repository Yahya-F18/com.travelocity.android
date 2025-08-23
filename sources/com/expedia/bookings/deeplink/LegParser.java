package com.expedia.bookings.deeplink;

import com.expedia.bookings.services.NonFatalLogger;
import java.net.URLDecoder;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;

/* compiled from: LegParser.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fJ\u001a\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\u000b\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\f\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\r\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u000e\u0010\u000e\u001a\u00020\u000fX\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/LegParser;", "", "nonFatalLogger", "Lcom/expedia/bookings/services/NonFatalLogger;", "<init>", "(Lcom/expedia/bookings/services/NonFatalLogger;)V", "originPattern", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "destinationPattern", "DEPARTURE", "AIRPORT_CODE", "DATETIME", "dateFormatFlightSearch", "", "parse", "Lcom/expedia/bookings/deeplink/ParsedLeg;", "leg", "dateFormat", "parseDate", "Lorg/joda/time/LocalDate;", "date", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class LegParser {
    private final Pattern AIRPORT_CODE;
    private final Pattern DATETIME;
    private final Pattern DEPARTURE;

    @NotNull
    private final String dateFormatFlightSearch;
    private final Pattern destinationPattern;

    @NotNull
    private final NonFatalLogger nonFatalLogger;
    private final Pattern originPattern;

    public LegParser(@NotNull NonFatalLogger nonFatalLogger) {
        Intrinsics.checkNotNullParameter(nonFatalLogger, "nonFatalLogger");
        this.nonFatalLogger = nonFatalLogger;
        this.originPattern = Pattern.compile("from:(.+?)(,to:|,departure:|$)");
        this.destinationPattern = Pattern.compile("to:(.+?)(,from:|,departure:|$)");
        this.DEPARTURE = Pattern.compile("departure:(.+)");
        this.AIRPORT_CODE = Pattern.compile("[^A-Z]?([A-Z]{3})[^A-Z]?");
        this.DATETIME = Pattern.compile("([^T]+)T?");
        this.dateFormatFlightSearch = "MM/dd/yyyy";
    }

    private final LocalDate parseDate(String date, String dateFormat) {
        try {
            return LocalDate.parse(URLDecoder.decode(date, "UTF-8"), DateTimeFormat.forPattern(dateFormat));
        } catch (Exception e14) {
            e14.printStackTrace();
            this.nonFatalLogger.logException(e14);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0074  */
    @org.jetbrains.annotations.NotNull
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.expedia.bookings.deeplink.ParsedLeg parse(@org.jetbrains.annotations.NotNull java.lang.String r21, @org.jetbrains.annotations.NotNull java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.deeplink.LegParser.parse(java.lang.String, java.lang.String):com.expedia.bookings.deeplink.ParsedLeg");
    }
}
