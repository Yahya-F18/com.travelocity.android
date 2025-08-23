package com.quantummetric.instrument.internal;

/* renamed from: com.quantummetric.instrument.internal.df */
/* loaded from: classes11.dex */
public final class C19994df {

    /* renamed from: A */
    static String f67361A = "multiple";

    /* renamed from: B */
    static String f67362B = "once";

    /* renamed from: C */
    static String f67363C = "unique";

    /* renamed from: D */
    static String f67364D = "trigger";

    /* renamed from: E */
    static String f67365E = "get_value";

    /* renamed from: F */
    public static String f67366F = "--bc";

    /* renamed from: G */
    public static String f67367G = "color";

    /* renamed from: H */
    public static String f67368H = "font-size";

    /* renamed from: I */
    public static String f67369I = "--fs";

    /* renamed from: J */
    public static String f67370J = "font-family";

    /* renamed from: K */
    public static String f67371K = "font-weight";

    /* renamed from: L */
    public static String f67372L = "bold";

    /* renamed from: M */
    public static String f67373M = "font-style";

    /* renamed from: N */
    public static String f67374N = "italic";

    /* renamed from: O */
    public static String f67375O = "text-decoration";

    /* renamed from: P */
    public static String f67376P = "line-through";

    /* renamed from: Q */
    public static String f67377Q = "underline";

    /* renamed from: R */
    public static String f67378R = "padding-right";

    /* renamed from: S */
    public static String f67379S = "padding-top";

    /* renamed from: T */
    public static String f67380T = "padding-left";

    /* renamed from: U */
    public static String f67381U = "padding-bottom";

    /* renamed from: V */
    public static String f67382V = "hidden";

    /* renamed from: W */
    public static String f67383W = "--h";

    /* renamed from: X */
    public static String f67384X = "--w";

    /* renamed from: Y */
    public static String f67385Y = "height";

    /* renamed from: Z */
    public static String f67386Z = "width";

    /* renamed from: a */
    public static String f67387a = "QTM_SID";

    /* renamed from: aa */
    public static String f67388aa = "left";

    /* renamed from: ab */
    public static String f67389ab = "top";

    /* renamed from: ac */
    static String f67390ac = "--br";

    /* renamed from: ad */
    public static String f67391ad = "--d";

    /* renamed from: ae */
    public static String f67392ae = "--z";

    /* renamed from: af */
    public static String f67393af = "z-index";

    /* renamed from: b */
    public static String f67394b = "QTM_UID";

    /* renamed from: c */
    public static boolean f67395c = false;

    /* renamed from: d */
    public static boolean f67396d = false;

    /* renamed from: e */
    public static String f67397e = "px";

    /* renamed from: f */
    public static String f67398f = "*****";

    /* renamed from: g */
    static String f67399g = "";

    /* renamed from: h */
    public static boolean f67400h = false;

    /* renamed from: i */
    public static boolean f67401i = false;

    /* renamed from: j */
    public static boolean f67402j = false;

    /* renamed from: k */
    public static boolean f67403k = false;

    /* renamed from: l */
    public static boolean f67404l = true;

    /* renamed from: m */
    public static int f67405m = 0;

    /* renamed from: n */
    public static int f67406n = 0;

    /* renamed from: o */
    public static int f67407o = 1291845632;

    /* renamed from: p */
    public static boolean f67408p = false;

    /* renamed from: q */
    public static boolean f67409q = false;

    /* renamed from: r */
    public static boolean f67410r = true;

    /* renamed from: s */
    public static boolean f67411s = false;

    /* renamed from: t */
    public static boolean f67412t = false;

    /* renamed from: u */
    public static boolean f67413u = false;

    /* renamed from: v */
    public static boolean f67414v = false;

    /* renamed from: w */
    static boolean f67415w = false;

    /* renamed from: x */
    public static boolean f67416x = false;

    /* renamed from: y */
    public static int f67417y;

    /* renamed from: z */
    public static int f67418z;

    /* renamed from: a */
    public static String m56884a(String str) {
        return String.format("i.QMRLImageHashCache-%1$s", str);
    }

    /* renamed from: b */
    public static String m56886b(String str) {
        return String.format("i.QMException-%1$s", str);
    }

    /* renamed from: c */
    public static String m56887c(String str) {
        return String.format("i.QMFontHashCache-%1$s", str);
    }

    /* renamed from: d */
    public static String m56888d(String str) {
        return str + "-testdata";
    }

    /* renamed from: e */
    public static String m56889e(String str) {
        return "QMUser-".concat(String.valueOf(str));
    }

    /* renamed from: f */
    public static String m56890f(String str) {
        return String.format("i.QMConfig-%1$s", str);
    }

    /* renamed from: a */
    public static String m56885a(String str, boolean z14) {
        String str2 = f67399g;
        if (!C20020ed.m57232b(str2)) {
            return str2;
        }
        if (z14) {
            str = str + "-test";
        }
        return String.format("https://cdn.quantummetric.com/qmobilescripts/android/%1$s.json", str);
    }
}
