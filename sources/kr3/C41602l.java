package kr3;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.util.regex.Pattern;

/* compiled from: ButtonUtil.java */
/* renamed from: kr3.l */
/* loaded from: classes11.dex */
public final class C41602l {

    /* renamed from: a */
    public static final SimpleDateFormat f165376a = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ssZZZZZ", Locale.US);

    /* renamed from: b */
    public static final Pattern f165377b = Pattern.compile("(?:[a-z0-9!#$%&'*+/=?^_`{|}~-]+(?:\\.[a-z0-9!#$%&'*+/=?^_`{|}~-]+)*|\"(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21\\x23-\\x5b\\x5d-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])*\")@(?:(?:[a-z0-9](?:[a-z0-9-]*[a-z0-9])?\\.)+[a-z0-9](?:[a-z0-9-]*[a-z0-9])?|\\[(?:(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\.){3}(?:25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?|[a-z0-9-]*[a-z0-9]:(?:[\\x01-\\x08\\x0b\\x0c\\x0e-\\x1f\\x21-\\x5a\\x53-\\x7f]|\\\\[\\x01-\\x09\\x0b\\x0c\\x0e-\\x7f])+)\\])");

    /* renamed from: c */
    public static final Pattern f165378c = Pattern.compile("^app-[0-9a-zA-Z]+$");

    /* renamed from: a */
    public static String m131137a(Date date) {
        return f165376a.format(date);
    }

    /* renamed from: b */
    public static String m131138b(long j14) {
        return m131137a(new Date(j14));
    }

    /* renamed from: c */
    public static boolean m131139c(String str) {
        return str != null && f165378c.matcher(str).matches();
    }
}
