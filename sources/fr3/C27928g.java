package fr3;

import java.text.DateFormat;
import java.text.ParsePosition;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: HttpDate.java */
/* renamed from: fr3.g */
/* loaded from: classes11.dex */
public final class C27928g {

    /* renamed from: a */
    public static final TimeZone f103417a = TimeZone.getTimeZone("GMT");

    /* renamed from: b */
    public static final ThreadLocal<DateFormat> f103418b = new a();

    /* renamed from: c */
    public static final String[] f103419c;

    /* renamed from: d */
    public static final DateFormat[] f103420d;

    /* compiled from: HttpDate.java */
    /* renamed from: fr3.g$a */
    public static class a extends ThreadLocal<DateFormat> {
        @Override // java.lang.ThreadLocal
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateFormat initialValue() {
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
            simpleDateFormat.setLenient(false);
            simpleDateFormat.setTimeZone(C27928g.f103417a);
            return simpleDateFormat;
        }
    }

    static {
        String[] strArr = {"EEE, dd MMM yyyy HH:mm:ss zzz", "EEEE, dd-MMM-yy HH:mm:ss zzz", "EEE MMM d HH:mm:ss yyyy", "EEE, dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MMM-yyyy HH-mm-ss z", "EEE, dd MMM yy HH:mm:ss z", "EEE dd-MMM-yyyy HH:mm:ss z", "EEE dd MMM yyyy HH:mm:ss z", "EEE dd-MMM-yyyy HH-mm-ss z", "EEE dd-MMM-yy HH:mm:ss z", "EEE dd MMM yy HH:mm:ss z", "EEE,dd-MMM-yy HH:mm:ss z", "EEE,dd-MMM-yyyy HH:mm:ss z", "EEE, dd-MM-yyyy HH:mm:ss z", "EEE MMM d yyyy HH:mm:ss z"};
        f103419c = strArr;
        f103420d = new DateFormat[strArr.length];
    }

    /* renamed from: b */
    public static Date m83166b(String str) {
        if (str.length() == 0) {
            return null;
        }
        ParsePosition parsePosition = new ParsePosition(0);
        Date date = f103418b.get().parse(str, parsePosition);
        if (parsePosition.getIndex() == str.length()) {
            return date;
        }
        String[] strArr = f103419c;
        synchronized (strArr) {
            try {
                int length = strArr.length;
                for (int i14 = 0; i14 < length; i14++) {
                    DateFormat[] dateFormatArr = f103420d;
                    DateFormat simpleDateFormat = dateFormatArr[i14];
                    if (simpleDateFormat == null) {
                        simpleDateFormat = new SimpleDateFormat(f103419c[i14], Locale.US);
                        simpleDateFormat.setTimeZone(f103417a);
                        dateFormatArr[i14] = simpleDateFormat;
                    }
                    parsePosition.setIndex(0);
                    Date date2 = simpleDateFormat.parse(str, parsePosition);
                    if (parsePosition.getIndex() != 0) {
                        return date2;
                    }
                }
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
