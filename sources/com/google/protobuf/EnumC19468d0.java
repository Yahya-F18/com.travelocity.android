package com.google.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'h' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: JavaType.java */
/* renamed from: com.google.protobuf.d0 */
/* loaded from: classes11.dex */
public final class EnumC19468d0 {

    /* renamed from: g */
    public static final EnumC19468d0 f64361g;

    /* renamed from: h */
    public static final EnumC19468d0 f64362h;

    /* renamed from: i */
    public static final EnumC19468d0 f64363i;

    /* renamed from: j */
    public static final EnumC19468d0 f64364j;

    /* renamed from: k */
    public static final EnumC19468d0 f64365k;

    /* renamed from: l */
    public static final EnumC19468d0 f64366l;

    /* renamed from: m */
    public static final EnumC19468d0 f64367m;

    /* renamed from: n */
    public static final EnumC19468d0 f64368n;

    /* renamed from: o */
    public static final EnumC19468d0 f64369o;

    /* renamed from: p */
    public static final EnumC19468d0 f64370p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC19468d0[] f64371q;

    /* renamed from: d */
    public final Class<?> f64372d;

    /* renamed from: e */
    public final Class<?> f64373e;

    /* renamed from: f */
    public final Object f64374f;

    static {
        EnumC19468d0 enumC19468d0 = new EnumC19468d0("VOID", 0, Void.class, Void.class, null);
        f64361g = enumC19468d0;
        Class cls = Integer.TYPE;
        EnumC19468d0 enumC19468d02 = new EnumC19468d0("INT", 1, cls, Integer.class, 0);
        f64362h = enumC19468d02;
        EnumC19468d0 enumC19468d03 = new EnumC19468d0("LONG", 2, Long.TYPE, Long.class, 0L);
        f64363i = enumC19468d03;
        EnumC19468d0 enumC19468d04 = new EnumC19468d0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f64364j = enumC19468d04;
        EnumC19468d0 enumC19468d05 = new EnumC19468d0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        f64365k = enumC19468d05;
        EnumC19468d0 enumC19468d06 = new EnumC19468d0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f64366l = enumC19468d06;
        EnumC19468d0 enumC19468d07 = new EnumC19468d0("STRING", 6, String.class, String.class, "");
        f64367m = enumC19468d07;
        EnumC19468d0 enumC19468d08 = new EnumC19468d0("BYTE_STRING", 7, AbstractC19479h.class, AbstractC19479h.class, AbstractC19479h.f64410e);
        f64368n = enumC19468d08;
        EnumC19468d0 enumC19468d09 = new EnumC19468d0("ENUM", 8, cls, Integer.class, null);
        f64369o = enumC19468d09;
        EnumC19468d0 enumC19468d010 = new EnumC19468d0(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 9, Object.class, Object.class, null);
        f64370p = enumC19468d010;
        f64371q = new EnumC19468d0[]{enumC19468d0, enumC19468d02, enumC19468d03, enumC19468d04, enumC19468d05, enumC19468d06, enumC19468d07, enumC19468d08, enumC19468d09, enumC19468d010};
    }

    public EnumC19468d0(String str, int i14, Class cls, Class cls2, Object obj) {
        this.f64372d = cls;
        this.f64373e = cls2;
        this.f64374f = obj;
    }

    public static EnumC19468d0 valueOf(String str) {
        return (EnumC19468d0) Enum.valueOf(EnumC19468d0.class, str);
    }

    public static EnumC19468d0[] values() {
        return (EnumC19468d0[]) f64371q.clone();
    }

    /* renamed from: a */
    public Class<?> m54182a() {
        return this.f64373e;
    }
}
