package com.google.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* compiled from: WireFormat.java */
/* renamed from: com.google.protobuf.v1 */
/* loaded from: classes11.dex */
public final class C19523v1 {

    /* renamed from: a */
    public static final int f64688a = m55030c(1, 3);

    /* renamed from: b */
    public static final int f64689b = m55030c(1, 4);

    /* renamed from: c */
    public static final int f64690c = m55030c(2, 0);

    /* renamed from: d */
    public static final int f64691d = m55030c(3, 2);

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
    /* renamed from: com.google.protobuf.v1$b */
    public static class b {

        /* renamed from: f */
        public static final b f64692f;

        /* renamed from: g */
        public static final b f64693g;

        /* renamed from: h */
        public static final b f64694h;

        /* renamed from: i */
        public static final b f64695i;

        /* renamed from: j */
        public static final b f64696j;

        /* renamed from: k */
        public static final b f64697k;

        /* renamed from: l */
        public static final b f64698l;

        /* renamed from: m */
        public static final b f64699m;

        /* renamed from: n */
        public static final b f64700n;

        /* renamed from: o */
        public static final b f64701o;

        /* renamed from: p */
        public static final b f64702p;

        /* renamed from: q */
        public static final b f64703q;

        /* renamed from: r */
        public static final b f64704r;

        /* renamed from: s */
        public static final b f64705s;

        /* renamed from: t */
        public static final b f64706t;

        /* renamed from: u */
        public static final b f64707u;

        /* renamed from: v */
        public static final b f64708v;

        /* renamed from: w */
        public static final b f64709w;

        /* renamed from: x */
        public static final /* synthetic */ b[] f64710x;

        /* renamed from: d */
        public final c f64711d;

        /* renamed from: e */
        public final int f64712e;

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.protobuf.v1$b$a */
        public enum a extends b {
            public a(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.protobuf.v1$b$b, reason: collision with other inner class name */
        public enum C89599b extends b {
            public C89599b(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.protobuf.v1$b$c */
        public enum c extends b {
            public c(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.protobuf.v1$b$d */
        public enum d extends b {
            public d(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f64692f = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f64693g = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f64694h = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f64695i = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f64696j = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f64697k = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f64698l = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f64699m = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f64700n = aVar;
            c cVar3 = c.MESSAGE;
            C89599b c89599b = new C89599b("GROUP", 9, cVar3, 3);
            f64701o = c89599b;
            c cVar4 = new c(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, cVar3, 2);
            f64702p = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f64703q = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f64704r = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f64705s = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f64706t = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f64707u = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f64708v = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f64709w = bVar14;
            f64710x = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c89599b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f64710x.clone();
        }

        /* renamed from: a */
        public c m55031a() {
            return this.f64711d;
        }

        /* renamed from: b */
        public int m55032b() {
            return this.f64712e;
        }

        public b(String str, int i14, c cVar, int i15) {
            this.f64711d = cVar;
            this.f64712e = i15;
        }
    }

    /* compiled from: WireFormat.java */
    /* renamed from: com.google.protobuf.v1$c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(MapConstants.DEFAULT_COORDINATE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC19479h.f64410e),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: d */
        public final Object f64723d;

        c(Object obj) {
            this.f64723d = obj;
        }
    }

    /* renamed from: a */
    public static int m55028a(int i14) {
        return i14 >>> 3;
    }

    /* renamed from: b */
    public static int m55029b(int i14) {
        return i14 & 7;
    }

    /* renamed from: c */
    public static int m55030c(int i14, int i15) {
        return (i14 << 3) | i15;
    }
}
