package kotlin.reflect.jvm.internal.impl.protobuf;

import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.auth.api.phone.IncomingCallRetriever;

/* loaded from: classes11.dex */
public final class WireFormat {

    /* renamed from: a */
    public static final int f163060a = m128208c(1, 3);

    /* renamed from: b */
    public static final int f163061b = m128208c(1, 4);

    /* renamed from: c */
    public static final int f163062c = m128208c(2, 0);

    /* renamed from: d */
    public static final int f163063d = m128208c(3, 2);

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
    public static class FieldType {

        /* renamed from: f */
        public static final FieldType f163064f;

        /* renamed from: g */
        public static final FieldType f163065g;

        /* renamed from: h */
        public static final FieldType f163066h;

        /* renamed from: i */
        public static final FieldType f163067i;

        /* renamed from: j */
        public static final FieldType f163068j;

        /* renamed from: k */
        public static final FieldType f163069k;

        /* renamed from: l */
        public static final FieldType f163070l;

        /* renamed from: m */
        public static final FieldType f163071m;

        /* renamed from: n */
        public static final FieldType f163072n;

        /* renamed from: o */
        public static final FieldType f163073o;

        /* renamed from: p */
        public static final FieldType f163074p;

        /* renamed from: q */
        public static final FieldType f163075q;

        /* renamed from: r */
        public static final FieldType f163076r;

        /* renamed from: s */
        public static final FieldType f163077s;

        /* renamed from: t */
        public static final FieldType f163078t;

        /* renamed from: u */
        public static final FieldType f163079u;

        /* renamed from: v */
        public static final FieldType f163080v;

        /* renamed from: w */
        public static final FieldType f163081w;

        /* renamed from: x */
        public static final /* synthetic */ FieldType[] f163082x;

        /* renamed from: d */
        public final JavaType f163083d;

        /* renamed from: e */
        public final int f163084e;

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType$a */
        public enum C41264a extends FieldType {
            public C41264a(String str, int i14, JavaType javaType, int i15) {
                super(str, i14, javaType, i15);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
            /* renamed from: i */
            public boolean mo128211i() {
                return false;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType$b */
        public enum C41265b extends FieldType {
            public C41265b(String str, int i14, JavaType javaType, int i15) {
                super(str, i14, javaType, i15);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
            /* renamed from: i */
            public boolean mo128211i() {
                return false;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType$c */
        public enum C41266c extends FieldType {
            public C41266c(String str, int i14, JavaType javaType, int i15) {
                super(str, i14, javaType, i15);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
            /* renamed from: i */
            public boolean mo128211i() {
                return false;
            }
        }

        /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType$d */
        public enum C41267d extends FieldType {
            public C41267d(String str, int i14, JavaType javaType, int i15) {
                super(str, i14, javaType, i15);
            }

            @Override // kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType
            /* renamed from: i */
            public boolean mo128211i() {
                return false;
            }
        }

        static {
            FieldType fieldType = new FieldType("DOUBLE", 0, JavaType.DOUBLE, 1);
            f163064f = fieldType;
            FieldType fieldType2 = new FieldType("FLOAT", 1, JavaType.FLOAT, 5);
            f163065g = fieldType2;
            JavaType javaType = JavaType.LONG;
            FieldType fieldType3 = new FieldType("INT64", 2, javaType, 0);
            f163066h = fieldType3;
            FieldType fieldType4 = new FieldType("UINT64", 3, javaType, 0);
            f163067i = fieldType4;
            JavaType javaType2 = JavaType.INT;
            FieldType fieldType5 = new FieldType("INT32", 4, javaType2, 0);
            f163068j = fieldType5;
            FieldType fieldType6 = new FieldType("FIXED64", 5, javaType, 1);
            f163069k = fieldType6;
            FieldType fieldType7 = new FieldType("FIXED32", 6, javaType2, 5);
            f163070l = fieldType7;
            FieldType fieldType8 = new FieldType("BOOL", 7, JavaType.BOOLEAN, 0);
            f163071m = fieldType8;
            C41264a c41264a = new C41264a("STRING", 8, JavaType.STRING, 2);
            f163072n = c41264a;
            JavaType javaType3 = JavaType.MESSAGE;
            C41265b c41265b = new C41265b("GROUP", 9, javaType3, 3);
            f163073o = c41265b;
            C41266c c41266c = new C41266c(IncomingCallRetriever.ACTIVITY_RESULT_INTENT_EXTRA_MESSAGE, 10, javaType3, 2);
            f163074p = c41266c;
            C41267d c41267d = new C41267d("BYTES", 11, JavaType.BYTE_STRING, 2);
            f163075q = c41267d;
            FieldType fieldType9 = new FieldType("UINT32", 12, javaType2, 0);
            f163076r = fieldType9;
            FieldType fieldType10 = new FieldType("ENUM", 13, JavaType.ENUM, 0);
            f163077s = fieldType10;
            FieldType fieldType11 = new FieldType("SFIXED32", 14, javaType2, 5);
            f163078t = fieldType11;
            FieldType fieldType12 = new FieldType("SFIXED64", 15, javaType, 1);
            f163079u = fieldType12;
            FieldType fieldType13 = new FieldType("SINT32", 16, javaType2, 0);
            f163080v = fieldType13;
            FieldType fieldType14 = new FieldType("SINT64", 17, javaType, 0);
            f163081w = fieldType14;
            f163082x = new FieldType[]{fieldType, fieldType2, fieldType3, fieldType4, fieldType5, fieldType6, fieldType7, fieldType8, c41264a, c41265b, c41266c, c41267d, fieldType9, fieldType10, fieldType11, fieldType12, fieldType13, fieldType14};
        }

        public static FieldType valueOf(String str) {
            return (FieldType) Enum.valueOf(FieldType.class, str);
        }

        public static FieldType[] values() {
            return (FieldType[]) f163082x.clone();
        }

        /* renamed from: a */
        public JavaType m128209a() {
            return this.f163083d;
        }

        /* renamed from: b */
        public int m128210b() {
            return this.f163084e;
        }

        /* renamed from: i */
        public boolean mo128211i() {
            return true;
        }

        public FieldType(String str, int i14, JavaType javaType, int i15) {
            this.f163083d = javaType;
            this.f163084e = i15;
        }
    }

    public enum JavaType {
        INT(0),
        LONG(0L),
        FLOAT(Float.valueOf(0.0f)),
        DOUBLE(Double.valueOf(MapConstants.DEFAULT_COORDINATE)),
        BOOLEAN(Boolean.FALSE),
        STRING(""),
        BYTE_STRING(ByteString.f162986d),
        ENUM(null),
        MESSAGE(null);


        /* renamed from: d */
        public final Object f163095d;

        JavaType(Object obj) {
            this.f163095d = obj;
        }
    }

    /* renamed from: a */
    public static int m128206a(int i14) {
        return i14 >>> 3;
    }

    /* renamed from: b */
    public static int m128207b(int i14) {
        return i14 & 7;
    }

    /* renamed from: c */
    public static int m128208c(int i14, int i15) {
        return (i14 << 3) | i15;
    }
}
