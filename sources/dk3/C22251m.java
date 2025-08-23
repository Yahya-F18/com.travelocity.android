package dk3;

import ij3.AbstractC34818g;
import java.io.IOException;
import java.time.DateTimeException;
import java.time.YearMonth;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.SignStyle;
import java.time.temporal.ChronoField;

/* compiled from: YearMonthKeyDeserializer.java */
/* renamed from: dk3.m */
/* loaded from: classes10.dex */
public class C22251m extends AbstractC22242d {

    /* renamed from: d */
    public static final C22251m f76870d = new C22251m();

    /* renamed from: e */
    public static final DateTimeFormatter f76871e = new DateTimeFormatterBuilder().appendValue(ChronoField.YEAR, 4, 10, SignStyle.EXCEEDS_PAD).appendLiteral('-').appendValue(ChronoField.MONTH_OF_YEAR, 2).toFormatter();

    @Override // dk3.AbstractC22242d
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public YearMonth mo65107c(String str, AbstractC34818g abstractC34818g) throws IOException {
        try {
            return YearMonth.parse(str, f76871e);
        } catch (DateTimeException e14) {
            return (YearMonth) this.m65111b(abstractC34818g, YearMonth.class, e14, str);
        }
    }
}
