package androidx.datastore.preferences.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* compiled from: WireFormat.java */
/* renamed from: androidx.datastore.preferences.protobuf.q1 */
/* loaded from: classes.dex */
public final class C3915q1 {

    /* renamed from: a */
    public static final int f21663a = m17706c(1, 3);

    /* renamed from: b */
    public static final int f21664b = m17706c(1, 4);

    /* renamed from: c */
    public static final int f21665c = m17706c(2, 0);

    /* renamed from: d */
    public static final int f21666d = m17706c(3, 2);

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
    /* compiled from: WireFormat.java */
    /* renamed from: androidx.datastore.preferences.protobuf.q1$b */
    public static class b {

        /* renamed from: f */
        public static final b f21667f;

        /* renamed from: g */
        public static final b f21668g;

        /* renamed from: h */
        public static final b f21669h;

        /* renamed from: i */
        public static final b f21670i;

        /* renamed from: j */
        public static final b f21671j;

        /* renamed from: k */
        public static final b f21672k;

        /* renamed from: l */
        public static final b f21673l;

        /* renamed from: m */
        public static final b f21674m;

        /* renamed from: n */
        public static final b f21675n;

        /* renamed from: o */
        public static final b f21676o;

        /* renamed from: p */
        public static final b f21677p;

        /* renamed from: q */
        public static final b f21678q;

        /* renamed from: r */
        public static final b f21679r;

        /* renamed from: s */
        public static final b f21680s;

        /* renamed from: t */
        public static final b f21681t;

        /* renamed from: u */
        public static final b f21682u;

        /* renamed from: v */
        public static final b f21683v;

        /* renamed from: w */
        public static final b f21684w;

        /* renamed from: x */
        public static final /* synthetic */ b[] f21685x;

        /* renamed from: d */
        public final c f21686d;

        /* renamed from: e */
        public final int f21687e;

        /* compiled from: WireFormat.java */
        /* renamed from: androidx.datastore.preferences.protobuf.q1$b$a */
        public enum a extends b {
            public a(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: androidx.datastore.preferences.protobuf.q1$b$b, reason: collision with other inner class name */
        public enum C89245b extends b {
            public C89245b(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: androidx.datastore.preferences.protobuf.q1$b$c */
        public enum c extends b {
            public c(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: androidx.datastore.preferences.protobuf.q1$b$d */
        public enum d extends b {
            public d(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f21667f = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f21668g = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f21669h = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f21670i = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f21671j = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f21672k = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f21673l = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f21674m = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f21675n = aVar;
            c cVar3 = c.MESSAGE;
            C89245b c89245b = new C89245b("GROUP", 9, cVar3, 3);
            f21676o = c89245b;
            c cVar4 = new c(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, cVar3, 2);
            f21677p = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f21678q = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f21679r = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f21680s = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f21681t = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f21682u = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f21683v = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f21684w = bVar14;
            f21685x = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c89245b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f21685x.clone();
        }

        /* renamed from: a */
        public c m17707a() {
            return this.f21686d;
        }

        /* renamed from: b */
        public int m17708b() {
            return this.f21687e;
        }

        public b(String str, int i14, c cVar, int i15) {
            this.f21686d = cVar;
            this.f21687e = i15;
        }
    }

    /* compiled from: WireFormat.java */
    /* renamed from: androidx.datastore.preferences.protobuf.q1$c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(MapConstants.DEFAULT_COORDINATE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC3886h.f21531e),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: d */
        public final Object f21698d;

        c(Object obj) {
            this.f21698d = obj;
        }
    }

    /* renamed from: a */
    public static int m17704a(int i14) {
        return i14 >>> 3;
    }

    /* renamed from: b */
    public static int m17705b(int i14) {
        return i14 & 7;
    }

    /* renamed from: c */
    public static int m17706c(int i14, int i15) {
        return (i14 << 3) | i15;
    }
}
