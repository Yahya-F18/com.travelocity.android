package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.MonthDay;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.temporal.ChronoField;

/* compiled from: MonthDayKeyDeserializer.java */
/* renamed from: dk3.h */
/* loaded from: classes10.dex */
public class C22246h extends AbstractC22242d {

    /* renamed from: d */
    public static final C22246h f76864d = new C22246h();

    /* renamed from: e */
    public static final DateTimeFormatter f76865e = new DateTimeFormatterBuilder().appendLiteral("--").appendValue(ChronoField.MONTH_OF_YEAR, 2).appendLiteral('-').appendValue(ChronoField.DAY_OF_MONTH, 2).toFormatter();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public MonthDay mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return MonthDay.parse(str, f76865e);
        } catch (DateTimeException e14) {
            return (MonthDay) this.m65111b(abstractC34818g, MonthDay.class, e14, str);
        }
    }
}
