package androidx.datastore.preferences.protobuf;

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
/* renamed from: androidx.datastore.preferences.protobuf.a0 */
/* loaded from: classes.dex */
public final class EnumC3866a0 {

    /* renamed from: g */
    public static final EnumC3866a0 f21471g;

    /* renamed from: h */
    public static final EnumC3866a0 f21472h;

    /* renamed from: i */
    public static final EnumC3866a0 f21473i;

    /* renamed from: j */
    public static final EnumC3866a0 f21474j;

    /* renamed from: k */
    public static final EnumC3866a0 f21475k;

    /* renamed from: l */
    public static final EnumC3866a0 f21476l;

    /* renamed from: m */
    public static final EnumC3866a0 f21477m;

    /* renamed from: n */
    public static final EnumC3866a0 f21478n;

    /* renamed from: o */
    public static final EnumC3866a0 f21479o;

    /* renamed from: p */
    public static final EnumC3866a0 f21480p;

    /* renamed from: q */
    public static final /* synthetic */ EnumC3866a0[] f21481q;

    /* renamed from: d */
    public final Class<?> f21482d;

    /* renamed from: e */
    public final Class<?> f21483e;

    /* renamed from: f */
    public final Object f21484f;

    static {
        EnumC3866a0 enumC3866a0 = new EnumC3866a0("VOID", 0, Void.class, Void.class, null);
        f21471g = enumC3866a0;
        Class cls = Integer.TYPE;
        EnumC3866a0 enumC3866a02 = new EnumC3866a0("INT", 1, cls, Integer.class, 0);
        f21472h = enumC3866a02;
        EnumC3866a0 enumC3866a03 = new EnumC3866a0("LONG", 2, Long.TYPE, Long.class, 0L);
        f21473i = enumC3866a03;
        EnumC3866a0 enumC3866a04 = new EnumC3866a0("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        f21474j = enumC3866a04;
        EnumC3866a0 enumC3866a05 = new EnumC3866a0("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(MapConstants.DEFAULT_COORDINATE));
        f21475k = enumC3866a05;
        EnumC3866a0 enumC3866a06 = new EnumC3866a0("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        f21476l = enumC3866a06;
        EnumC3866a0 enumC3866a07 = new EnumC3866a0("STRING", 6, String.class, String.class, "");
        f21477m = enumC3866a07;
        EnumC3866a0 enumC3866a08 = new EnumC3866a0("BYTE_STRING", 7, AbstractC3886h.class, AbstractC3886h.class, AbstractC3886h.f21531e);
        f21478n = enumC3866a08;
        EnumC3866a0 enumC3866a09 = new EnumC3866a0("ENUM", 8, cls, Integer.class, null);
        f21479o = enumC3866a09;
        EnumC3866a0 enumC3866a010 = new EnumC3866a0(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 9, Object.class, Object.class, null);
        f21480p = enumC3866a010;
        f21481q = new EnumC3866a0[]{enumC3866a0, enumC3866a02, enumC3866a03, enumC3866a04, enumC3866a05, enumC3866a06, enumC3866a07, enumC3866a08, enumC3866a09, enumC3866a010};
    }

    public EnumC3866a0(String str, int i14, Class cls, Class cls2, Object obj) {
        this.f21482d = cls;
        this.f21483e = cls2;
        this.f21484f = obj;
    }

    public static EnumC3866a0 valueOf(String str) {
        return (EnumC3866a0) Enum.valueOf(EnumC3866a0.class, str);
    }

    public static EnumC3866a0[] values() {
        return (EnumC3866a0[]) f21481q.clone();
    }

    /* renamed from: a */
    public Class<?> m17080a() {
        return this.f21483e;
    }
}
