package com.expedia.bookings.services;

import com.expedia.bookings.utils.Strings;
import com.google.gson.AbstractC19444v;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: DateTimeTypeAdapterRetainTimezone.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/services/DateTimeTypeAdapterRetainTimezone;", "Lcom/google/gson/v;", "Lorg/joda/time/DateTime;", "<init>", "()V", "Lup3/c;", "out", "value", "", "write", "(Lup3/c;Lorg/joda/time/DateTime;)V", "Lup3/a;", "reader", "read", "(Lup3/a;)Lorg/joda/time/DateTime;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DateTimeTypeAdapterRetainTimezone extends AbstractC19444v<DateTime> {
    @Override // com.google.gson.AbstractC19444v
    @NotNull
    public DateTime read(@NotNull C76131a reader) throws IOException, NumberFormatException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        long jNextLong = 0;
        int iNextInt = 0;
        if (reader.mo189855I() == EnumC76132b.BEGIN_OBJECT) {
            reader.mo189857b();
            while (reader.mo189855I() != EnumC76132b.END_OBJECT) {
                String strNextName = reader.nextName();
                if (Strings.equals(strNextName, "epochSeconds")) {
                    jNextLong = reader.nextLong();
                } else if (Strings.equals(strNextName, "timeZoneOffsetSeconds")) {
                    iNextInt = reader.nextInt();
                } else {
                    reader.skipValue();
                }
            }
            reader.mo189859g();
        }
        return new DateTime(jNextLong * 1000, DateTimeZone.forOffsetMillis(iNextInt * 1000));
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(@NotNull C76133c out, @NotNull DateTime value) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(value, "value");
        out.mo189872d();
        out.mo189881s("epochSeconds");
        DateTimeTypeAdapterUtil dateTimeTypeAdapterUtil = DateTimeTypeAdapterUtil.INSTANCE;
        out.mo189875i0(dateTimeTypeAdapterUtil.getEpochSecondsFromDateTime(value));
        out.mo189881s("timeZoneOffsetSeconds");
        out.mo189875i0(dateTimeTypeAdapterUtil.getOffsetFromDateTime(value));
        out.mo189874g();
    }
}
