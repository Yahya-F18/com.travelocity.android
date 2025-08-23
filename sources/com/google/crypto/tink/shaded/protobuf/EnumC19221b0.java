package com.google.crypto.tink.shaded.protobuf;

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
/* renamed from: com.google.crypto.tink.shaded.protobuf.b0 */
/* loaded from: classes10.dex */
public final class EnumC19221b0 {

    /* renamed from: g */
    public static final EnumC19221b0 f63444g;

    /* renamed from: h */
    public static final EnumC19221b0 f63445h;

    /* renamed from: i */
    public static final EnumC19221b0 f63446i;

    /* renamed from: j */
    public static final EnumC19221b0 f63447j;

    /* renamed from: k */
    public static final EnumC19221b0 f63448k;

    /* renamed from: l */
    public static final EnumC19221b0 f63449l;

    /* renamed from: m */
    public static final EnumC19221b0 f63450m;

    /* renamed from: n */
    public static final EnumC19221b0 f63451n;

    /* renamed from: o */
    public static final EnumC19221b0 f63452o;

    /* renamed from: p */
    public static final EnumC19221b0 f63453p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC19221b0[] f63454q;

    /* renamed from: d */
    public final Class<?> f63455d;

    /* renamed from: e */
    public final Class<?> f63456e;

    /* renamed from: f */
    public final Object f63457f;

    static {
        EnumC19221b0 enumC19221b0 = new EnumC19221b0("VOID", 0, Void.class, Void.class, null);
        f63444g = enumC19221b0;
        Class cls = Integer.TYPE;
        EnumC19221b0 enumC19221b02 = new EnumC19221b0("INT", 1, cls, Integer.class, 0);
        f63445h = enumC19221b02;
        EnumC19221b0 enumC19221b03 = new EnumC19221b0("LONG", 2, Long.TYPE, Long.class, 0L);
        f63446i = enumC19221b03;
        EnumC19221b0 enumC19221b04 = new EnumC19221b0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f63447j = enumC19221b04;
        EnumC19221b0 enumC19221b05 = new EnumC19221b0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        f63448k = enumC19221b05;
        EnumC19221b0 enumC19221b06 = new EnumC19221b0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f63449l = enumC19221b06;
        EnumC19221b0 enumC19221b07 = new EnumC19221b0("STRING", 6, String.class, String.class, "");
        f63450m = enumC19221b07;
        EnumC19221b0 enumC19221b08 = new EnumC19221b0("BYTE_STRING", 7, AbstractC19241i.class, AbstractC19241i.class, AbstractC19241i.f63507e);
        f63451n = enumC19221b08;
        EnumC19221b0 enumC19221b09 = new EnumC19221b0("ENUM", 8, cls, Integer.class, null);
        f63452o = enumC19221b09;
        EnumC19221b0 enumC19221b010 = new EnumC19221b0(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 9, Object.class, Object.class, null);
        f63453p = enumC19221b010;
        f63454q = new EnumC19221b0[]{enumC19221b0, enumC19221b02, enumC19221b03, enumC19221b04, enumC19221b05, enumC19221b06, enumC19221b07, enumC19221b08, enumC19221b09, enumC19221b010};
    }

    public EnumC19221b0(String str, int i14, Class cls, Class cls2, Object obj) {
        this.f63455d = cls;
        this.f63456e = cls2;
        this.f63457f = obj;
    }

    public static EnumC19221b0 valueOf(String str) {
        return (EnumC19221b0) Enum.valueOf(EnumC19221b0.class, str);
    }

    public static EnumC19221b0[] values() {
        return (EnumC19221b0[]) f63454q.clone();
    }

    /* renamed from: a */
    public Class<?> m52430a() {
        return this.f63456e;
    }
}
