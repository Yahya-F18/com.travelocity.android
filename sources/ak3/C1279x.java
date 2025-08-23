package ak3;

import ej3.C24967h;
import java.text.DateFormat;
import java.text.FieldPosition;
import java.text.ParseException;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.joda.time.DateTimeConstants;

/* compiled from: StdDateFormat.java */
/* renamed from: ak3.x */
/* loaded from: classes10.dex */
public class C1279x extends DateFormat {

    /* renamed from: j */
    public static final Pattern f6468j = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d");

    /* renamed from: k */
    public static final Pattern f6469k;

    /* renamed from: l */
    public static final String[] f6470l;

    /* renamed from: m */
    public static final TimeZone f6471m;

    /* renamed from: n */
    public static final Locale f6472n;

    /* renamed from: o */
    public static final DateFormat f6473o;

    /* renamed from: p */
    public static final C1279x f6474p;

    /* renamed from: q */
    public static final Calendar f6475q;

    /* renamed from: d */
    public transient TimeZone f6476d;

    /* renamed from: e */
    public final Locale f6477e;

    /* renamed from: f */
    public Boolean f6478f;

    /* renamed from: g */
    public transient Calendar f6479g;

    /* renamed from: h */
    public transient DateFormat f6480h;

    /* renamed from: i */
    public boolean f6481i;

    static {
        try {
            f6469k = Pattern.compile("\\d\\d\\d\\d[-]\\d\\d[-]\\d\\d[T]\\d\\d[:]\\d\\d(?:[:]\\d\\d)?(\\.\\d+)?(Z|[+-]\\d\\d(?:[:]?\\d\\d)?)?");
            f6470l = new String[]{"yyyy-MM-dd'T'HH:mm:ss.SSSX", "yyyy-MM-dd'T'HH:mm:ss.SSS", "EEE, dd MMM yyyy HH:mm:ss zzz", "yyyy-MM-dd"};
            TimeZone timeZone = TimeZone.getTimeZone("UTC");
            f6471m = timeZone;
            Locale locale = Locale.US;
            f6472n = locale;
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss zzz", locale);
            f6473o = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            f6474p = new C1279x();
            f6475q = new GregorianCalendar(timeZone, locale);
        } catch (Throwable th4) {
            throw new RuntimeException(th4);
        }
    }

    public C1279x() {
        this.f6481i = true;
        this.f6477e = f6472n;
    }

    /* renamed from: c */
    public static final DateFormat m4018c(DateFormat dateFormat, String str, TimeZone timeZone, Locale locale, Boolean bool) {
        DateFormat simpleDateFormat;
        if (locale.equals(f6472n)) {
            simpleDateFormat = (DateFormat) dateFormat.clone();
            if (timeZone != null) {
                simpleDateFormat.setTimeZone(timeZone);
            }
        } else {
            simpleDateFormat = new SimpleDateFormat(str, locale);
            if (timeZone == null) {
                timeZone = f6471m;
            }
            simpleDateFormat.setTimeZone(timeZone);
        }
        if (bool != null) {
            simpleDateFormat.setLenient(bool.booleanValue());
        }
        return simpleDateFormat;
    }

    /* renamed from: d */
    public static <T> boolean m4019d(T t14, T t15) {
        if (t14 == t15) {
            return true;
        }
        return t14 != null && t14.equals(t15);
    }

    /* renamed from: h */
    public static int m4020h(String str, int i14) {
        return ((str.charAt(i14) - '0') * 10) + (str.charAt(i14 + 1) - '0');
    }

    /* renamed from: i */
    public static int m4021i(String str, int i14) {
        return ((str.charAt(i14) - '0') * 1000) + ((str.charAt(i14 + 1) - '0') * 100) + ((str.charAt(i14 + 2) - '0') * 10) + (str.charAt(i14 + 3) - '0');
    }

    /* renamed from: p */
    public static void m4022p(StringBuffer stringBuffer, int i14) {
        int i15 = i14 / 10;
        if (i15 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i15 + 48));
            i14 -= i15 * 10;
        }
        stringBuffer.append((char) (i14 + 48));
    }

    /* renamed from: q */
    public static void m4023q(StringBuffer stringBuffer, int i14) {
        int i15 = i14 / 100;
        if (i15 == 0) {
            stringBuffer.append('0');
        } else {
            stringBuffer.append((char) (i15 + 48));
            i14 -= i15 * 100;
        }
        m4022p(stringBuffer, i14);
    }

    /* renamed from: r */
    public static void m4024r(StringBuffer stringBuffer, int i14) {
        int i15 = i14 / 100;
        if (i15 == 0) {
            stringBuffer.append('0');
            stringBuffer.append('0');
        } else {
            if (i15 > 99) {
                stringBuffer.append(i15);
            } else {
                m4022p(stringBuffer, i15);
            }
            i14 -= i15 * 100;
        }
        m4022p(stringBuffer, i14);
    }

    /* renamed from: a */
    public void m4025a() {
        this.f6480h = null;
    }

    /* renamed from: e */
    public void m4026e(TimeZone timeZone, Locale locale, Date date, StringBuffer stringBuffer) {
        Calendar calendarM4028g = m4028g(timeZone);
        calendarM4028g.setTime(date);
        int i14 = calendarM4028g.get(1);
        if (calendarM4028g.get(0) == 0) {
            m4027f(stringBuffer, i14);
        } else {
            if (i14 > 9999) {
                stringBuffer.append('+');
            }
            m4024r(stringBuffer, i14);
        }
        stringBuffer.append('-');
        m4022p(stringBuffer, calendarM4028g.get(2) + 1);
        stringBuffer.append('-');
        m4022p(stringBuffer, calendarM4028g.get(5));
        stringBuffer.append('T');
        m4022p(stringBuffer, calendarM4028g.get(11));
        stringBuffer.append(':');
        m4022p(stringBuffer, calendarM4028g.get(12));
        stringBuffer.append(':');
        m4022p(stringBuffer, calendarM4028g.get(13));
        stringBuffer.append('.');
        m4023q(stringBuffer, calendarM4028g.get(14));
        int offset = timeZone.getOffset(calendarM4028g.getTimeInMillis());
        if (offset == 0) {
            if (this.f6481i) {
                stringBuffer.append("+00:00");
                return;
            } else {
                stringBuffer.append("+0000");
                return;
            }
        }
        int i15 = offset / 60000;
        int iAbs = Math.abs(i15 / 60);
        int iAbs2 = Math.abs(i15 % 60);
        stringBuffer.append(offset < 0 ? '-' : '+');
        m4022p(stringBuffer, iAbs);
        if (this.f6481i) {
            stringBuffer.append(':');
        }
        m4022p(stringBuffer, iAbs2);
    }

    @Override // java.text.DateFormat
    public boolean equals(Object obj) {
        return obj == this;
    }

    /* renamed from: f */
    public void m4027f(StringBuffer stringBuffer, int i14) {
        if (i14 == 1) {
            stringBuffer.append("+0000");
        } else {
            stringBuffer.append('-');
            m4024r(stringBuffer, i14 - 1);
        }
    }

    @Override // java.text.DateFormat
    public StringBuffer format(Date date, StringBuffer stringBuffer, FieldPosition fieldPosition) {
        TimeZone timeZone = this.f6476d;
        if (timeZone == null) {
            timeZone = f6471m;
        }
        m4026e(timeZone, this.f6477e, date, stringBuffer);
        return stringBuffer;
    }

    /* renamed from: g */
    public Calendar m4028g(TimeZone timeZone) {
        Calendar calendar = this.f6479g;
        if (calendar == null) {
            calendar = (Calendar) f6475q.clone();
            this.f6479g = calendar;
        }
        if (!calendar.getTimeZone().equals(timeZone)) {
            calendar.setTimeZone(timeZone);
        }
        calendar.setLenient(isLenient());
        return calendar;
    }

    @Override // java.text.DateFormat
    public TimeZone getTimeZone() {
        return this.f6476d;
    }

    @Override // java.text.DateFormat
    public int hashCode() {
        return System.identityHashCode(this);
    }

    @Override // java.text.DateFormat
    public boolean isLenient() {
        Boolean bool = this.f6478f;
        return bool == null || bool.booleanValue();
    }

    /* renamed from: j */
    public Date m4029j(String str, ParsePosition parsePosition) throws ParseException, IllegalArgumentException {
        String str2;
        int length = str.length();
        TimeZone timeZone = f6471m;
        if (this.f6476d != null && 'Z' != str.charAt(length - 1)) {
            timeZone = this.f6476d;
        }
        Calendar calendarM4028g = m4028g(timeZone);
        calendarM4028g.clear();
        int iCharAt = 0;
        if (length > 10) {
            Matcher matcher = f6469k.matcher(str);
            if (matcher.matches()) {
                int iStart = matcher.start(2);
                int iEnd = matcher.end(2);
                int i14 = iEnd - iStart;
                if (i14 > 1) {
                    int iM4020h = m4020h(str, iStart + 1) * DateTimeConstants.SECONDS_PER_HOUR;
                    if (i14 >= 5) {
                        iM4020h += m4020h(str, iEnd - 2) * 60;
                    }
                    calendarM4028g.set(15, str.charAt(iStart) == '-' ? iM4020h * (-1000) : iM4020h * 1000);
                    calendarM4028g.set(16, 0);
                }
                calendarM4028g.set(m4021i(str, 0), m4020h(str, 5) - 1, m4020h(str, 8), m4020h(str, 11), m4020h(str, 14), (length <= 16 || str.charAt(16) != ':') ? 0 : m4020h(str, 17));
                int iStart2 = matcher.start(1);
                int i15 = iStart2 + 1;
                int iEnd2 = matcher.end(1);
                if (i15 >= iEnd2) {
                    calendarM4028g.set(14, 0);
                } else {
                    int i16 = iEnd2 - i15;
                    if (i16 != 0) {
                        if (i16 != 1) {
                            if (i16 != 2) {
                                if (i16 != 3 && i16 > 9) {
                                    throw new ParseException(String.format("Cannot parse date \"%s\": invalid fractional seconds '%s'; can use at most 9 digits", str, matcher.group(1).substring(1)), i15);
                                }
                                iCharAt = str.charAt(iStart2 + 3) - '0';
                            }
                            iCharAt += (str.charAt(iStart2 + 2) - '0') * 10;
                        }
                        iCharAt += (str.charAt(i15) - '0') * 100;
                    }
                    calendarM4028g.set(14, iCharAt);
                }
                return calendarM4028g.getTime();
            }
            str2 = "yyyy-MM-dd'T'HH:mm:ss.SSSX";
        } else {
            if (f6468j.matcher(str).matches()) {
                calendarM4028g.set(m4021i(str, 0), m4020h(str, 5) - 1, m4020h(str, 8), 0, 0, 0);
                calendarM4028g.set(14, 0);
                return calendarM4028g.getTime();
            }
            str2 = "yyyy-MM-dd";
        }
        throw new ParseException(String.format("Cannot parse date \"%s\": while it seems to fit format '%s', parsing fails (leniency? %s)", str, str2, this.f6478f), 0);
    }

    /* renamed from: l */
    public Date m4030l(String str, ParsePosition parsePosition) throws ParseException {
        if (m4033o(str)) {
            return m4034t(str, parsePosition);
        }
        int length = str.length();
        while (true) {
            length--;
            if (length < 0) {
                break;
            }
            char cCharAt = str.charAt(length);
            if (cCharAt < '0' || cCharAt > '9') {
                if (length > 0 || cCharAt != '-') {
                    break;
                }
            }
        }
        return (length >= 0 || !(str.charAt(0) == '-' || C24967h.m74196a(str, false))) ? m4035u(str, parsePosition) : m4031m(str, parsePosition);
    }

    /* renamed from: m */
    public final Date m4031m(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return new Date(C24967h.m74206k(str));
        } catch (NumberFormatException unused) {
            throw new ParseException(String.format("Timestamp value %s out of 64-bit value range", str), parsePosition.getErrorIndex());
        }
    }

    @Override // java.text.DateFormat, java.text.Format
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C1279x clone() {
        return new C1279x(this.f6476d, this.f6477e, this.f6478f, this.f6481i);
    }

    /* renamed from: o */
    public boolean m4033o(String str) {
        return str.length() >= 7 && Character.isDigit(str.charAt(0)) && Character.isDigit(str.charAt(3)) && str.charAt(4) == '-' && Character.isDigit(str.charAt(5));
    }

    @Override // java.text.DateFormat
    public Date parse(String str) throws ParseException {
        String strTrim = str.trim();
        ParsePosition parsePosition = new ParsePosition(0);
        Date dateM4030l = m4030l(strTrim, parsePosition);
        if (dateM4030l != null) {
            return dateM4030l;
        }
        StringBuilder sb4 = new StringBuilder();
        for (String str2 : f6470l) {
            if (sb4.length() > 0) {
                sb4.append("\", \"");
            } else {
                sb4.append('\"');
            }
            sb4.append(str2);
        }
        sb4.append('\"');
        throw new ParseException(String.format("Cannot parse date \"%s\": not compatible with any of standard forms (%s)", strTrim, sb4.toString()), parsePosition.getErrorIndex());
    }

    @Override // java.text.DateFormat
    public void setLenient(boolean z14) {
        Boolean boolValueOf = Boolean.valueOf(z14);
        if (m4019d(boolValueOf, this.f6478f)) {
            return;
        }
        this.f6478f = boolValueOf;
        m4025a();
    }

    @Override // java.text.DateFormat
    public void setTimeZone(TimeZone timeZone) {
        if (timeZone.equals(this.f6476d)) {
            return;
        }
        m4025a();
        this.f6476d = timeZone;
    }

    /* renamed from: t */
    public Date m4034t(String str, ParsePosition parsePosition) throws ParseException {
        try {
            return m4029j(str, parsePosition);
        } catch (IllegalArgumentException e14) {
            throw new ParseException(String.format("Cannot parse date \"%s\", problem: %s", str, e14.getMessage()), parsePosition.getErrorIndex());
        }
    }

    public String toString() {
        return String.format("DateFormat %s: (timezone: %s, locale: %s, lenient: %s)", getClass().getName(), this.f6476d, this.f6477e, this.f6478f);
    }

    /* renamed from: u */
    public Date m4035u(String str, ParsePosition parsePosition) {
        if (this.f6480h == null) {
            this.f6480h = m4018c(f6473o, "EEE, dd MMM yyyy HH:mm:ss zzz", this.f6476d, this.f6477e, this.f6478f);
        }
        return this.f6480h.parse(str, parsePosition);
    }

    /* renamed from: v */
    public String m4036v() {
        StringBuilder sb4 = new StringBuilder(100);
        sb4.append("[one of: '");
        sb4.append("yyyy-MM-dd'T'HH:mm:ss.SSSX");
        sb4.append("', '");
        sb4.append("EEE, dd MMM yyyy HH:mm:ss zzz");
        sb4.append("' (");
        sb4.append(Boolean.FALSE.equals(this.f6478f) ? "strict" : "lenient");
        sb4.append(")]");
        return sb4.toString();
    }

    /* renamed from: w */
    public C1279x m4037w(boolean z14) {
        return this.f6481i == z14 ? this : new C1279x(this.f6476d, this.f6477e, this.f6478f, z14);
    }

    /* renamed from: x */
    public C1279x m4038x(Boolean bool) {
        return m4019d(bool, this.f6478f) ? this : new C1279x(this.f6476d, this.f6477e, bool, this.f6481i);
    }

    /* renamed from: y */
    public C1279x m4039y(Locale locale) {
        return locale.equals(this.f6477e) ? this : new C1279x(this.f6476d, locale, this.f6478f, this.f6481i);
    }

    /* renamed from: z */
    public C1279x m4040z(TimeZone timeZone) {
        if (timeZone == null) {
            timeZone = f6471m;
        }
        TimeZone timeZone2 = this.f6476d;
        return (timeZone == timeZone2 || timeZone.equals(timeZone2)) ? this : new C1279x(timeZone, this.f6477e, this.f6478f, this.f6481i);
    }

    public C1279x(TimeZone timeZone, Locale locale, Boolean bool, boolean z14) {
        this.f6476d = timeZone;
        this.f6477e = locale;
        this.f6478f = bool;
        this.f6481i = z14;
    }

    @Override // java.text.DateFormat
    public Date parse(String str, ParsePosition parsePosition) {
        try {
            return m4030l(str, parsePosition);
        } catch (ParseException unused) {
            return null;
        }
    }
}
