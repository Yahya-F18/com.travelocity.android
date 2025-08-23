package fk3;

import bj3.AbstractC6655f;
import bk3.C6679a;
import ij3.AbstractC34812a0;
import ij3.AbstractC34825n;
import ij3.EnumC34837z;
import java.io.IOException;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;

/* compiled from: ZonedDateTimeKeySerializer.java */
/* renamed from: fk3.a */
/* loaded from: classes10.dex */
public class C27441a extends AbstractC34825n<ZonedDateTime> {

    /* renamed from: d */
    public static final C27441a f100964d = new C27441a();

    /* renamed from: l */
    public static boolean m81692l(AbstractC34812a0 abstractC34812a0) {
        return abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATE_TIMESTAMPS_AS_NANOSECONDS);
    }

    /* renamed from: m */
    public static boolean m81693m(AbstractC34812a0 abstractC34812a0) {
        return abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATE_KEYS_AS_TIMESTAMPS);
    }

    @Override // ij3.AbstractC34825n
    /* renamed from: j, reason: merged with bridge method [inline-methods] */
    public void mo74322f(ZonedDateTime zonedDateTime, AbstractC6655f abstractC6655f, AbstractC34812a0 abstractC34812a0) throws IOException {
        if (abstractC34812a0.m103767o0(EnumC34837z.WRITE_DATES_WITH_ZONE_ID)) {
            abstractC6655f.mo4102z0(DateTimeFormatter.ISO_ZONED_DATE_TIME.format(zonedDateTime));
            return;
        }
        if (!m81693m(abstractC34812a0)) {
            abstractC6655f.mo4102z0(DateTimeFormatter.ISO_OFFSET_DATE_TIME.format(zonedDateTime));
        } else if (m81692l(abstractC34812a0)) {
            abstractC6655f.mo4102z0(C6679a.m29006b(zonedDateTime.toEpochSecond(), zonedDateTime.getNano()).toString());
        } else {
            abstractC6655f.mo4102z0(String.valueOf(zonedDateTime.toInstant().toEpochMilli()));
        }
    }
}
