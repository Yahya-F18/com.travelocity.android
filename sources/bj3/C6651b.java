package bj3;

import com.expedia.flights.shared.FlightsConstants;
import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: Base64Variants.java */
/* renamed from: bj3.b */
/* loaded from: classes9.dex */
public final class C6651b {

    /* renamed from: a */
    public static final C6650a f34891a;

    /* renamed from: b */
    public static final C6650a f34892b;

    /* renamed from: c */
    public static final C6650a f34893c;

    /* renamed from: d */
    public static final C6650a f34894d;

    static {
        C6650a c6650a = new C6650a("MIME", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/", true, '=', 76);
        f34891a = c6650a;
        f34892b = new C6650a(c6650a, "MIME-NO-LINEFEEDS", Integer.MAX_VALUE);
        f34893c = new C6650a(c6650a, "PEM", true, '=', 64);
        StringBuilder sb4 = new StringBuilder("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        sb4.setCharAt(sb4.indexOf(FlightsConstants.PLUS_OPERATOR), '-');
        sb4.setCharAt(sb4.indexOf(AgentHeaderCreator.AGENT_DIVIDER), '_');
        f34894d = new C6650a("MODIFIED-FOR-URL", sb4.toString(), false, (char) 0, Integer.MAX_VALUE);
    }

    /* renamed from: a */
    public static C6650a m28847a() {
        return f34892b;
    }

    /* renamed from: b */
    public static C6650a m28848b(String str) throws IllegalArgumentException {
        String str2;
        C6650a c6650a = f34891a;
        if (c6650a.f34882g.equals(str)) {
            return c6650a;
        }
        C6650a c6650a2 = f34892b;
        if (c6650a2.f34882g.equals(str)) {
            return c6650a2;
        }
        C6650a c6650a3 = f34893c;
        if (c6650a3.f34882g.equals(str)) {
            return c6650a3;
        }
        C6650a c6650a4 = f34894d;
        if (c6650a4.f34882g.equals(str)) {
            return c6650a4;
        }
        if (str == null) {
            str2 = "<null>";
        } else {
            str2 = "'" + str + "'";
        }
        throw new IllegalArgumentException("No Base64Variant with name " + str2);
    }
}
