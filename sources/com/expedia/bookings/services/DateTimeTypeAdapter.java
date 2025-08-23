package com.expedia.bookings.services;

import com.expedia.bookings.utils.Strings;
import com.google.gson.AbstractC19444v;
import java.io.IOException;
import org.joda.time.DateTime;
import org.joda.time.DateTimeZone;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* loaded from: classes5.dex */
public class DateTimeTypeAdapter extends AbstractC19444v<DateTime> {
    @Override // com.google.gson.AbstractC19444v
    public DateTime read(C76131a c76131a) throws IOException, NumberFormatException {
        long jNextLong = 0;
        int iNextInt = 0;
        if (c76131a.mo189855I().equals(EnumC76132b.BEGIN_OBJECT)) {
            c76131a.mo189857b();
            while (!c76131a.mo189855I().equals(EnumC76132b.END_OBJECT)) {
                String strNextName = c76131a.nextName();
                if (Strings.equals(strNextName, "epochSeconds")) {
                    jNextLong = c76131a.nextLong();
                } else if (Strings.equals(strNextName, "timeZoneOffsetSeconds")) {
                    iNextInt = c76131a.nextInt();
                } else {
                    c76131a.skipValue();
                }
            }
            c76131a.mo189859g();
        }
        return new DateTime(jNextLong * 1000, DateTimeZone.forOffsetMillis(iNextInt * 1000));
    }

    @Override // com.google.gson.AbstractC19444v
    public void write(C76133c c76133c, DateTime dateTime) throws IOException {
        c76133c.mo189872d();
        c76133c.mo189881s("epochSeconds");
        c76133c.mo189875i0(dateTime.getMillis() / 1000);
        c76133c.mo189881s("timeZoneOffsetSeconds");
        c76133c.mo189875i0(dateTime.withZone(DateTimeZone.UTC).getZone().getOffset(0L) / 1000);
        c76133c.mo189874g();
    }
}
