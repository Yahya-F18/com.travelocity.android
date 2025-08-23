package com.expedia.creditcard.utils;

import android.content.res.Resources;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.creditcard.C14239R;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardTimerFormatter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\b\u0007\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u000e\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tJ\u0018\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H\u0002J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0002J\u0010\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\tH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardTimerFormatter;", "", "stringProvider", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringProvider;)V", "format", "", "value", "", "formatTimer", CreditCardTimerFormatter.MINUTES_KEY, CreditCardTimerFormatter.SECONDS_KEY, "formatMinutes", "millis", "formatSeconds", "Companion", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CreditCardTimerFormatter {

    @Deprecated
    @NotNull
    public static final String MINUTES_KEY = "minutes";

    @Deprecated
    @NotNull
    public static final String SECONDS_KEY = "seconds";

    @NotNull
    private final StringProvider stringProvider;

    @NotNull
    private static final Companion Companion = new Companion(null);
    public static final int $stable = StringProvider.$stable;

    /* compiled from: CreditCardTimerFormatter.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"}, m122960d2 = {"Lcom/expedia/creditcard/utils/CreditCardTimerFormatter$Companion;", "", "<init>", "()V", "MINUTES_KEY", "", "SECONDS_KEY", "credit-card_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public CreditCardTimerFormatter(@NotNull StringProvider stringProvider) {
        Intrinsics.checkNotNullParameter(stringProvider, "stringProvider");
        this.stringProvider = stringProvider;
    }

    private final String formatMinutes(long millis) throws Resources.NotFoundException {
        int iConvertMillisToMinutes = LongExtensionsKt.convertMillisToMinutes(millis);
        if (iConvertMillisToMinutes < 1) {
            return "";
        }
        String strFetchQuantityString = this.stringProvider.fetchQuantityString(C14239R.plurals.counter_minutes_template, iConvertMillisToMinutes, new Object[0]);
        return this.stringProvider.formatWithPhrase(strFetchQuantityString, C41076s.m123584f(TuplesKt.m122991a(MINUTES_KEY, String.valueOf(iConvertMillisToMinutes))), C41077t.m123590j()).toString();
    }

    private final String formatSeconds(long millis) throws Resources.NotFoundException {
        int iConvertMillisToSeconds = LongExtensionsKt.convertMillisToSeconds(millis);
        String strFetchQuantityString = this.stringProvider.fetchQuantityString(C14239R.plurals.counter_seconds_template, iConvertMillisToSeconds, new Object[0]);
        return this.stringProvider.formatWithPhrase(strFetchQuantityString, C41076s.m123584f(TuplesKt.m122991a(SECONDS_KEY, String.valueOf(iConvertMillisToSeconds))), C41077t.m123590j()).toString();
    }

    private final String formatTimer(String minutes, String seconds) {
        String strFetchWithFormat = this.stringProvider.fetchWithFormat(C14239R.string.counter_minutes_seconds_template, new Object[0]);
        return this.stringProvider.formatWithPhrase(strFetchWithFormat, C41077t.m123594n(TuplesKt.m122991a(MINUTES_KEY, minutes), TuplesKt.m122991a(SECONDS_KEY, seconds)), C41077t.m123590j()).toString();
    }

    @NotNull
    public final String format(long value) {
        return formatTimer(formatMinutes(value), formatSeconds(value));
    }
}
