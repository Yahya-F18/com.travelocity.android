package com.google.crypto.tink.shaded.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* compiled from: WireFormat.java */
/* renamed from: com.google.crypto.tink.shaded.protobuf.r1 */
/* loaded from: classes10.dex */
public final class C19270r1 {

    /* renamed from: a */
    public static final int f63622a = m53061c(1, 3);

    /* renamed from: b */
    public static final int f63623b = m53061c(1, 4);

    /* renamed from: c */
    public static final int f63624c = m53061c(2, 0);

    /* renamed from: d */
    public static final int f63625d = m53061c(3, 2);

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
    /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$b */
    public static class b {

        /* renamed from: f */
        public static final b f63626f;

        /* renamed from: g */
        public static final b f63627g;

        /* renamed from: h */
        public static final b f63628h;

        /* renamed from: i */
        public static final b f63629i;

        /* renamed from: j */
        public static final b f63630j;

        /* renamed from: k */
        public static final b f63631k;

        /* renamed from: l */
        public static final b f63632l;

        /* renamed from: m */
        public static final b f63633m;

        /* renamed from: n */
        public static final b f63634n;

        /* renamed from: o */
        public static final b f63635o;

        /* renamed from: p */
        public static final b f63636p;

        /* renamed from: q */
        public static final b f63637q;

        /* renamed from: r */
        public static final b f63638r;

        /* renamed from: s */
        public static final b f63639s;

        /* renamed from: t */
        public static final b f63640t;

        /* renamed from: u */
        public static final b f63641u;

        /* renamed from: v */
        public static final b f63642v;

        /* renamed from: w */
        public static final b f63643w;

        /* renamed from: x */
        public static final /* synthetic */ b[] f63644x;

        /* renamed from: d */
        public final c f63645d;

        /* renamed from: e */
        public final int f63646e;

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$b$a */
        public enum a extends b {
            public a(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$b$b, reason: collision with other inner class name */
        public enum C89597b extends b {
            public C89597b(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$b$c */
        public enum c extends b {
            public c(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        /* compiled from: WireFormat.java */
        /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$b$d */
        public enum d extends b {
            public d(String str, int i14, c cVar, int i15) {
                super(str, i14, cVar, i15);
            }
        }

        static {
            b bVar = new b("DOUBLE", 0, c.DOUBLE, 1);
            f63626f = bVar;
            b bVar2 = new b("FLOAT", 1, c.FLOAT, 5);
            f63627g = bVar2;
            c cVar = c.LONG;
            b bVar3 = new b("INT64", 2, cVar, 0);
            f63628h = bVar3;
            b bVar4 = new b("UINT64", 3, cVar, 0);
            f63629i = bVar4;
            c cVar2 = c.INT;
            b bVar5 = new b("INT32", 4, cVar2, 0);
            f63630j = bVar5;
            b bVar6 = new b("FIXED64", 5, cVar, 1);
            f63631k = bVar6;
            b bVar7 = new b("FIXED32", 6, cVar2, 5);
            f63632l = bVar7;
            b bVar8 = new b("BOOL", 7, c.BOOLEAN, 0);
            f63633m = bVar8;
            a aVar = new a("STRING", 8, c.STRING, 2);
            f63634n = aVar;
            c cVar3 = c.MESSAGE;
            C89597b c89597b = new C89597b("GROUP", 9, cVar3, 3);
            f63635o = c89597b;
            c cVar4 = new c(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, cVar3, 2);
            f63636p = cVar4;
            d dVar = new d("BYTES", 11, c.BYTE_STRING, 2);
            f63637q = dVar;
            b bVar9 = new b("UINT32", 12, cVar2, 0);
            f63638r = bVar9;
            b bVar10 = new b("ENUM", 13, c.ENUM, 0);
            f63639s = bVar10;
            b bVar11 = new b("SFIXED32", 14, cVar2, 5);
            f63640t = bVar11;
            b bVar12 = new b("SFIXED64", 15, cVar, 1);
            f63641u = bVar12;
            b bVar13 = new b("SINT32", 16, cVar2, 0);
            f63642v = bVar13;
            b bVar14 = new b("SINT64", 17, cVar, 0);
            f63643w = bVar14;
            f63644x = new b[]{bVar, bVar2, bVar3, bVar4, bVar5, bVar6, bVar7, bVar8, aVar, c89597b, cVar4, dVar, bVar9, bVar10, bVar11, bVar12, bVar13, bVar14};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f63644x.clone();
        }

        /* renamed from: a */
        public c m53062a() {
            return this.f63645d;
        }

        public b(String str, int i14, c cVar, int i15) {
            this.f63645d = cVar;
            this.f63646e = i15;
        }
    }

    /* compiled from: WireFormat.java */
    /* renamed from: com.google.crypto.tink.shaded.protobuf.r1$c */
    public enum c {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(MapConstants.DEFAULT_COORDINATE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(AbstractC19241i.f63507e),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: d */
        public final Object f63657d;

        c(Object obj) {
            this.f63657d = obj;
        }
    }

    /* renamed from: a */
    public static int m53059a(int i14) {
        return i14 >>> 3;
    }

    /* renamed from: b */
    public static int m53060b(int i14) {
        return i14 & 7;
    }

    /* renamed from: c */
    public static int m53061c(int i14, int i15) {
        return (i14 << 3) | i15;
    }
}
