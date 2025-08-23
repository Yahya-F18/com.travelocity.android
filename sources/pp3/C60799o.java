package pp3;

import com.expedia.flights.shared.FlightsConstants;
import com.google.gson.AbstractC19433k;
import com.google.gson.AbstractC19444v;
import com.google.gson.C19427e;
import com.google.gson.C19430h;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.google.gson.C19437o;
import com.google.gson.InterfaceC19445w;
import com.google.gson.JsonIOException;
import com.google.gson.JsonSyntaxException;
import java.io.IOException;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.net.InetAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Calendar;
import java.util.Currency;
import java.util.GregorianCalendar;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.StringTokenizer;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicIntegerArray;
import np3.InterfaceC55851c;
import op3.C58190g;
import tp3.C73923a;
import up3.C76131a;
import up3.C76133c;
import up3.EnumC76132b;

/* compiled from: TypeAdapters.java */
/* renamed from: pp3.o */
/* loaded from: classes10.dex */
public final class C60799o {

    /* renamed from: A */
    public static final AbstractC19444v<BigInteger> f241962A;

    /* renamed from: B */
    public static final AbstractC19444v<C58190g> f241963B;

    /* renamed from: C */
    public static final InterfaceC19445w f241964C;

    /* renamed from: D */
    public static final AbstractC19444v<StringBuilder> f241965D;

    /* renamed from: E */
    public static final InterfaceC19445w f241966E;

    /* renamed from: F */
    public static final AbstractC19444v<StringBuffer> f241967F;

    /* renamed from: G */
    public static final InterfaceC19445w f241968G;

    /* renamed from: H */
    public static final AbstractC19444v<URL> f241969H;

    /* renamed from: I */
    public static final InterfaceC19445w f241970I;

    /* renamed from: J */
    public static final AbstractC19444v<URI> f241971J;

    /* renamed from: K */
    public static final InterfaceC19445w f241972K;

    /* renamed from: L */
    public static final AbstractC19444v<InetAddress> f241973L;

    /* renamed from: M */
    public static final InterfaceC19445w f241974M;

    /* renamed from: N */
    public static final AbstractC19444v<UUID> f241975N;

    /* renamed from: O */
    public static final InterfaceC19445w f241976O;

    /* renamed from: P */
    public static final AbstractC19444v<Currency> f241977P;

    /* renamed from: Q */
    public static final InterfaceC19445w f241978Q;

    /* renamed from: R */
    public static final AbstractC19444v<Calendar> f241979R;

    /* renamed from: S */
    public static final InterfaceC19445w f241980S;

    /* renamed from: T */
    public static final AbstractC19444v<Locale> f241981T;

    /* renamed from: U */
    public static final InterfaceC19445w f241982U;

    /* renamed from: V */
    public static final AbstractC19444v<AbstractC19433k> f241983V;

    /* renamed from: W */
    public static final InterfaceC19445w f241984W;

    /* renamed from: X */
    public static final InterfaceC19445w f241985X;

    /* renamed from: a */
    public static final AbstractC19444v<Class> f241986a;

    /* renamed from: b */
    public static final InterfaceC19445w f241987b;

    /* renamed from: c */
    public static final AbstractC19444v<BitSet> f241988c;

    /* renamed from: d */
    public static final InterfaceC19445w f241989d;

    /* renamed from: e */
    public static final AbstractC19444v<Boolean> f241990e;

    /* renamed from: f */
    public static final AbstractC19444v<Boolean> f241991f;

    /* renamed from: g */
    public static final InterfaceC19445w f241992g;

    /* renamed from: h */
    public static final AbstractC19444v<Number> f241993h;

    /* renamed from: i */
    public static final InterfaceC19445w f241994i;

    /* renamed from: j */
    public static final AbstractC19444v<Number> f241995j;

    /* renamed from: k */
    public static final InterfaceC19445w f241996k;

    /* renamed from: l */
    public static final AbstractC19444v<Number> f241997l;

    /* renamed from: m */
    public static final InterfaceC19445w f241998m;

    /* renamed from: n */
    public static final AbstractC19444v<AtomicInteger> f241999n;

    /* renamed from: o */
    public static final InterfaceC19445w f242000o;

    /* renamed from: p */
    public static final AbstractC19444v<AtomicBoolean> f242001p;

    /* renamed from: q */
    public static final InterfaceC19445w f242002q;

    /* renamed from: r */
    public static final AbstractC19444v<AtomicIntegerArray> f242003r;

    /* renamed from: s */
    public static final InterfaceC19445w f242004s;

    /* renamed from: t */
    public static final AbstractC19444v<Number> f242005t;

    /* renamed from: u */
    public static final AbstractC19444v<Number> f242006u;

    /* renamed from: v */
    public static final AbstractC19444v<Number> f242007v;

    /* renamed from: w */
    public static final AbstractC19444v<Character> f242008w;

    /* renamed from: x */
    public static final InterfaceC19445w f242009x;

    /* renamed from: y */
    public static final AbstractC19444v<String> f242010y;

    /* renamed from: z */
    public static final AbstractC19444v<BigDecimal> f242011z;

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$a */
    public class a extends AbstractC19444v<AtomicIntegerArray> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicIntegerArray read(C76131a c76131a) throws IOException {
            ArrayList arrayList = new ArrayList();
            c76131a.mo189856a();
            while (c76131a.hasNext()) {
                try {
                    arrayList.add(Integer.valueOf(c76131a.nextInt()));
                } catch (NumberFormatException e14) {
                    throw new JsonSyntaxException(e14);
                }
            }
            c76131a.mo189858f();
            int size = arrayList.size();
            AtomicIntegerArray atomicIntegerArray = new AtomicIntegerArray(size);
            for (int i14 = 0; i14 < size; i14++) {
                atomicIntegerArray.set(i14, ((Integer) arrayList.get(i14)).intValue());
            }
            return atomicIntegerArray;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AtomicIntegerArray atomicIntegerArray) throws IOException {
            c76133c.mo189870c();
            int length = atomicIntegerArray.length();
            for (int i14 = 0; i14 < length; i14++) {
                c76133c.mo189875i0(atomicIntegerArray.get(i14));
            }
            c76133c.mo189873f();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$a0 */
    public class a0 implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ Class f242012d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC19444v f242013e;

        /* JADX INFO: Add missing generic type declarations: [T1] */
        /* compiled from: TypeAdapters.java */
        /* renamed from: pp3.o$a0$a */
        public class a<T1> extends AbstractC19444v<T1> {

            /* renamed from: a */
            public final /* synthetic */ Class f242014a;

            public a(Class cls) {
                this.f242014a = cls;
            }

            @Override // com.google.gson.AbstractC19444v
            public T1 read(C76131a c76131a) throws IOException {
                T1 t14 = (T1) a0.this.f242013e.read(c76131a);
                if (t14 == null || this.f242014a.isInstance(t14)) {
                    return t14;
                }
                throw new JsonSyntaxException("Expected a " + this.f242014a.getName() + " but was " + t14.getClass().getName() + "; at path " + c76131a.mo189861m());
            }

            @Override // com.google.gson.AbstractC19444v
            public void write(C76133c c76133c, T1 t14) throws IOException {
                a0.this.f242013e.write(c76133c, t14);
            }
        }

        public a0(Class cls, AbstractC19444v abstractC19444v) {
            this.f242012d = cls;
            this.f242013e = abstractC19444v;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T2> AbstractC19444v<T2> create(C19427e c19427e, C73923a<T2> c73923a) {
            Class<? super T2> rawType = c73923a.getRawType();
            if (this.f242012d.isAssignableFrom(rawType)) {
                return new a(rawType);
            }
            return null;
        }

        public String toString() {
            return "Factory[typeHierarchy=" + this.f242012d.getName() + ",adapter=" + this.f242013e + "]";
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$b */
    public class b extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            try {
                return Long.valueOf(c76131a.nextLong());
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189875i0(number.longValue());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$b0 */
    public static /* synthetic */ class b0 {

        /* renamed from: a */
        public static final /* synthetic */ int[] f242016a;

        static {
            int[] iArr = new int[EnumC76132b.values().length];
            f242016a = iArr;
            try {
                iArr[EnumC76132b.NUMBER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f242016a[EnumC76132b.STRING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f242016a[EnumC76132b.BOOLEAN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f242016a[EnumC76132b.BEGIN_ARRAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f242016a[EnumC76132b.BEGIN_OBJECT.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f242016a[EnumC76132b.NULL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$c */
    public class c extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Float.valueOf((float) c76131a.nextDouble());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
                return;
            }
            if (!(number instanceof Float)) {
                number = Float.valueOf(number.floatValue());
            }
            c76133c.mo189877l0(number);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$c0 */
    public class c0 extends AbstractC19444v<Boolean> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(C76131a c76131a) throws IOException {
            EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
            if (enumC76132bMo189855I != EnumC76132b.NULL) {
                return enumC76132bMo189855I == EnumC76132b.STRING ? Boolean.valueOf(Boolean.parseBoolean(c76131a.nextString())) : Boolean.valueOf(c76131a.nextBoolean());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Boolean bool) throws IOException {
            c76133c.mo189876k0(bool);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$d */
    public class d extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Double.valueOf(c76131a.nextDouble());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189871c0(number.doubleValue());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$d0 */
    public class d0 extends AbstractC19444v<Boolean> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return Boolean.valueOf(c76131a.nextString());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Boolean bool) throws IOException {
            c76133c.mo189878m0(bool == null ? "null" : bool.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$e */
    public class e extends AbstractC19444v<Character> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Character read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            if (strNextString.length() == 1) {
                return Character.valueOf(strNextString.charAt(0));
            }
            throw new JsonSyntaxException("Expecting character, got: " + strNextString + "; at " + c76131a.mo189861m());
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Character ch4) throws IOException {
            c76133c.mo189878m0(ch4 == null ? null : String.valueOf(ch4));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$e0 */
    public class e0 extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            try {
                int iNextInt = c76131a.nextInt();
                if (iNextInt <= 255 && iNextInt >= -128) {
                    return Byte.valueOf((byte) iNextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to byte; at path " + c76131a.mo189861m());
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189875i0(number.byteValue());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$f */
    public class f extends AbstractC19444v<String> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public String read(C76131a c76131a) throws IOException {
            EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
            if (enumC76132bMo189855I != EnumC76132b.NULL) {
                return enumC76132bMo189855I == EnumC76132b.BOOLEAN ? Boolean.toString(c76131a.nextBoolean()) : c76131a.nextString();
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, String str) throws IOException {
            c76133c.mo189878m0(str);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$f0 */
    public class f0 extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            try {
                int iNextInt = c76131a.nextInt();
                if (iNextInt <= 65535 && iNextInt >= -32768) {
                    return Short.valueOf((short) iNextInt);
                }
                throw new JsonSyntaxException("Lossy conversion from " + iNextInt + " to short; at path " + c76131a.mo189861m());
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189875i0(number.shortValue());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$g */
    public class g extends AbstractC19444v<BigDecimal> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigDecimal read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            try {
                return new BigDecimal(strNextString);
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigDecimal; at path " + c76131a.mo189861m(), e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, BigDecimal bigDecimal) throws IOException {
            c76133c.mo189877l0(bigDecimal);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$g0 */
    public class g0 extends AbstractC19444v<Number> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Number read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            try {
                return Integer.valueOf(c76131a.nextInt());
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Number number) throws IOException {
            if (number == null) {
                c76133c.mo189884x();
            } else {
                c76133c.mo189875i0(number.intValue());
            }
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$h */
    public class h extends AbstractC19444v<BigInteger> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BigInteger read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            try {
                return new BigInteger(strNextString);
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as BigInteger; at path " + c76131a.mo189861m(), e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, BigInteger bigInteger) throws IOException {
            c76133c.mo189877l0(bigInteger);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$h0 */
    public class h0 extends AbstractC19444v<AtomicInteger> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicInteger read(C76131a c76131a) throws IOException {
            try {
                return new AtomicInteger(c76131a.nextInt());
            } catch (NumberFormatException e14) {
                throw new JsonSyntaxException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AtomicInteger atomicInteger) throws IOException {
            c76133c.mo189875i0(atomicInteger.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$i */
    public class i extends AbstractC19444v<C58190g> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public C58190g read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return new C58190g(c76131a.nextString());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, C58190g c58190g) throws IOException {
            c76133c.mo189877l0(c58190g);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$i0 */
    public class i0 extends AbstractC19444v<AtomicBoolean> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AtomicBoolean read(C76131a c76131a) throws IOException {
            return new AtomicBoolean(c76131a.nextBoolean());
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AtomicBoolean atomicBoolean) throws IOException {
            c76133c.mo189879n0(atomicBoolean.get());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$j */
    public class j extends AbstractC19444v<StringBuilder> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuilder read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return new StringBuilder(c76131a.nextString());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, StringBuilder sb4) throws IOException {
            c76133c.mo189878m0(sb4 == null ? null : sb4.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$j0 */
    public static final class j0<T extends Enum<T>> extends AbstractC19444v<T> {

        /* renamed from: a */
        public final Map<String, T> f242017a = new HashMap();

        /* renamed from: b */
        public final Map<String, T> f242018b = new HashMap();

        /* renamed from: c */
        public final Map<T, String> f242019c = new HashMap();

        /* compiled from: TypeAdapters.java */
        /* renamed from: pp3.o$j0$a */
        public class a implements PrivilegedAction<Field[]> {

            /* renamed from: a */
            public final /* synthetic */ Class f242020a;

            public a(Class cls) {
                this.f242020a = cls;
            }

            @Override // java.security.PrivilegedAction
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Field[] run() throws SecurityException {
                Field[] declaredFields = this.f242020a.getDeclaredFields();
                ArrayList arrayList = new ArrayList(declaredFields.length);
                for (Field field : declaredFields) {
                    if (field.isEnumConstant()) {
                        arrayList.add(field);
                    }
                }
                Field[] fieldArr = (Field[]) arrayList.toArray(new Field[0]);
                AccessibleObject.setAccessible(fieldArr, true);
                return fieldArr;
            }
        }

        public j0(Class<T> cls) {
            try {
                for (Field field : (Field[]) AccessController.doPrivileged(new a(cls))) {
                    Enum r44 = (Enum) field.get(null);
                    String strName = r44.name();
                    String string = r44.toString();
                    InterfaceC55851c interfaceC55851c = (InterfaceC55851c) field.getAnnotation(InterfaceC55851c.class);
                    if (interfaceC55851c != null) {
                        strName = interfaceC55851c.value();
                        for (String str : interfaceC55851c.alternate()) {
                            this.f242017a.put(str, r44);
                        }
                    }
                    this.f242017a.put(strName, r44);
                    this.f242018b.put(string, r44);
                    this.f242019c.put(r44, strName);
                }
            } catch (IllegalAccessException e14) {
                throw new AssertionError(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public T read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            T t14 = this.f242017a.get(strNextString);
            return t14 == null ? this.f242018b.get(strNextString) : t14;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, T t14) throws IOException {
            c76133c.mo189878m0(t14 == null ? null : this.f242019c.get(t14));
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$k */
    public class k extends AbstractC19444v<Class> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Class read(C76131a c76131a) throws IOException {
            throw new UnsupportedOperationException("Attempted to deserialize a java.lang.Class. Forgot to register a type adapter?");
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Class cls) throws IOException {
            throw new UnsupportedOperationException("Attempted to serialize java.lang.Class: " + cls.getName() + ". Forgot to register a type adapter?");
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$l */
    public class l extends AbstractC19444v<StringBuffer> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public StringBuffer read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return new StringBuffer(c76131a.nextString());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, StringBuffer stringBuffer) throws IOException {
            c76133c.mo189878m0(stringBuffer == null ? null : stringBuffer.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$m */
    public class m extends AbstractC19444v<URL> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public URL read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            if ("null".equals(strNextString)) {
                return null;
            }
            return new URL(strNextString);
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, URL url) throws IOException {
            c76133c.mo189878m0(url == null ? null : url.toExternalForm());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$n */
    public class n extends AbstractC19444v<URI> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public URI read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            try {
                String strNextString = c76131a.nextString();
                if ("null".equals(strNextString)) {
                    return null;
                }
                return new URI(strNextString);
            } catch (URISyntaxException e14) {
                throw new JsonIOException(e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, URI uri) throws IOException {
            c76133c.mo189878m0(uri == null ? null : uri.toASCIIString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$o */
    public class o extends AbstractC19444v<InetAddress> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public InetAddress read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() != EnumC76132b.NULL) {
                return InetAddress.getByName(c76131a.nextString());
            }
            c76131a.mo189867y();
            return null;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, InetAddress inetAddress) throws IOException {
            c76133c.mo189878m0(inetAddress == null ? null : inetAddress.getHostAddress());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$p */
    public class p extends AbstractC19444v<UUID> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public UUID read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            String strNextString = c76131a.nextString();
            try {
                return UUID.fromString(strNextString);
            } catch (IllegalArgumentException e14) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as UUID; at path " + c76131a.mo189861m(), e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, UUID uuid) throws IOException {
            c76133c.mo189878m0(uuid == null ? null : uuid.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$q */
    public class q extends AbstractC19444v<Currency> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Currency read(C76131a c76131a) throws IOException {
            String strNextString = c76131a.nextString();
            try {
                return Currency.getInstance(strNextString);
            } catch (IllegalArgumentException e14) {
                throw new JsonSyntaxException("Failed parsing '" + strNextString + "' as Currency; at path " + c76131a.mo189861m(), e14);
            }
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Currency currency) throws IOException {
            c76133c.mo189878m0(currency.getCurrencyCode());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$r */
    public class r extends AbstractC19444v<Calendar> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Calendar read(C76131a c76131a) throws IOException, NumberFormatException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            c76131a.mo189857b();
            int i14 = 0;
            int i15 = 0;
            int i16 = 0;
            int i17 = 0;
            int i18 = 0;
            int i19 = 0;
            while (c76131a.mo189855I() != EnumC76132b.END_OBJECT) {
                String strNextName = c76131a.nextName();
                int iNextInt = c76131a.nextInt();
                if ("year".equals(strNextName)) {
                    i14 = iNextInt;
                } else if ("month".equals(strNextName)) {
                    i15 = iNextInt;
                } else if ("dayOfMonth".equals(strNextName)) {
                    i16 = iNextInt;
                } else if ("hourOfDay".equals(strNextName)) {
                    i17 = iNextInt;
                } else if ("minute".equals(strNextName)) {
                    i18 = iNextInt;
                } else if ("second".equals(strNextName)) {
                    i19 = iNextInt;
                }
            }
            c76131a.mo189859g();
            return new GregorianCalendar(i14, i15, i16, i17, i18, i19);
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Calendar calendar) throws IOException {
            if (calendar == null) {
                c76133c.mo189884x();
                return;
            }
            c76133c.mo189872d();
            c76133c.mo189881s("year");
            c76133c.mo189875i0(calendar.get(1));
            c76133c.mo189881s("month");
            c76133c.mo189875i0(calendar.get(2));
            c76133c.mo189881s("dayOfMonth");
            c76133c.mo189875i0(calendar.get(5));
            c76133c.mo189881s("hourOfDay");
            c76133c.mo189875i0(calendar.get(11));
            c76133c.mo189881s("minute");
            c76133c.mo189875i0(calendar.get(12));
            c76133c.mo189881s("second");
            c76133c.mo189875i0(calendar.get(13));
            c76133c.mo189874g();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$s */
    public class s extends AbstractC19444v<Locale> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Locale read(C76131a c76131a) throws IOException {
            if (c76131a.mo189855I() == EnumC76132b.NULL) {
                c76131a.mo189867y();
                return null;
            }
            StringTokenizer stringTokenizer = new StringTokenizer(c76131a.nextString(), "_");
            String strNextToken = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken2 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            String strNextToken3 = stringTokenizer.hasMoreElements() ? stringTokenizer.nextToken() : null;
            return (strNextToken2 == null && strNextToken3 == null) ? new Locale(strNextToken) : strNextToken3 == null ? new Locale(strNextToken, strNextToken2) : new Locale(strNextToken, strNextToken2, strNextToken3);
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, Locale locale) throws IOException {
            c76133c.mo189878m0(locale == null ? null : locale.toString());
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$t */
    public class t extends AbstractC19444v<AbstractC19433k> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public AbstractC19433k read(C76131a c76131a) throws IOException {
            if (c76131a instanceof C60790f) {
                return ((C60790f) c76131a).m189863o0();
            }
            EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
            AbstractC19433k abstractC19433kM189979c = m189979c(c76131a, enumC76132bMo189855I);
            if (abstractC19433kM189979c == null) {
                return m189978b(c76131a, enumC76132bMo189855I);
            }
            ArrayDeque arrayDeque = new ArrayDeque();
            while (true) {
                if (c76131a.hasNext()) {
                    String strNextName = abstractC19433kM189979c instanceof C19435m ? c76131a.nextName() : null;
                    EnumC76132b enumC76132bMo189855I2 = c76131a.mo189855I();
                    AbstractC19433k abstractC19433kM189979c2 = m189979c(c76131a, enumC76132bMo189855I2);
                    boolean z14 = abstractC19433kM189979c2 != null;
                    if (abstractC19433kM189979c2 == null) {
                        abstractC19433kM189979c2 = m189978b(c76131a, enumC76132bMo189855I2);
                    }
                    if (abstractC19433kM189979c instanceof C19430h) {
                        ((C19430h) abstractC19433kM189979c).m53950u(abstractC19433kM189979c2);
                    } else {
                        ((C19435m) abstractC19433kM189979c).m53972u(strNextName, abstractC19433kM189979c2);
                    }
                    if (z14) {
                        arrayDeque.addLast(abstractC19433kM189979c);
                        abstractC19433kM189979c = abstractC19433kM189979c2;
                    }
                } else {
                    if (abstractC19433kM189979c instanceof C19430h) {
                        c76131a.mo189858f();
                    } else {
                        c76131a.mo189859g();
                    }
                    if (arrayDeque.isEmpty()) {
                        return abstractC19433kM189979c;
                    }
                    abstractC19433kM189979c = (AbstractC19433k) arrayDeque.removeLast();
                }
            }
        }

        /* renamed from: b */
        public final AbstractC19433k m189978b(C76131a c76131a, EnumC76132b enumC76132b) throws IOException {
            int i14 = b0.f242016a[enumC76132b.ordinal()];
            if (i14 == 1) {
                return new C19437o(new C58190g(c76131a.nextString()));
            }
            if (i14 == 2) {
                return new C19437o(c76131a.nextString());
            }
            if (i14 == 3) {
                return new C19437o(Boolean.valueOf(c76131a.nextBoolean()));
            }
            if (i14 == 6) {
                c76131a.mo189867y();
                return C19434l.f64291d;
            }
            throw new IllegalStateException("Unexpected token: " + enumC76132b);
        }

        /* renamed from: c */
        public final AbstractC19433k m189979c(C76131a c76131a, EnumC76132b enumC76132b) throws IOException {
            int i14 = b0.f242016a[enumC76132b.ordinal()];
            if (i14 == 4) {
                c76131a.mo189856a();
                return new C19430h();
            }
            if (i14 != 5) {
                return null;
            }
            c76131a.mo189857b();
            return new C19435m();
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, AbstractC19433k abstractC19433k) throws IOException {
            if (abstractC19433k == null || abstractC19433k.m53959q()) {
                c76133c.mo189884x();
                return;
            }
            if (abstractC19433k.m53961t()) {
                C19437o c19437oM53957l = abstractC19433k.m53957l();
                if (c19437oM53957l.m53984y()) {
                    c76133c.mo189877l0(c19437oM53957l.mo53948n());
                    return;
                } else if (c19437oM53957l.m53983v()) {
                    c76133c.mo189879n0(c19437oM53957l.mo53945b());
                    return;
                } else {
                    c76133c.mo189878m0(c19437oM53957l.mo53949o());
                    return;
                }
            }
            if (abstractC19433k.m53958p()) {
                c76133c.mo189870c();
                Iterator<AbstractC19433k> it = abstractC19433k.m53955j().iterator();
                while (it.hasNext()) {
                    write(c76133c, it.next());
                }
                c76133c.mo189873f();
                return;
            }
            if (!abstractC19433k.m53960s()) {
                throw new IllegalArgumentException("Couldn't write " + abstractC19433k.getClass());
            }
            c76133c.mo189872d();
            for (Map.Entry<String, AbstractC19433k> entry : abstractC19433k.m53956k().m53964C()) {
                c76133c.mo189881s(entry.getKey());
                write(c76133c, entry.getValue());
            }
            c76133c.mo189874g();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$u */
    public class u implements InterfaceC19445w {
        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Class<? super T> rawType = c73923a.getRawType();
            if (!Enum.class.isAssignableFrom(rawType) || rawType == Enum.class) {
                return null;
            }
            if (!rawType.isEnum()) {
                rawType = rawType.getSuperclass();
            }
            return new j0(rawType);
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$v */
    public class v extends AbstractC19444v<BitSet> {
        @Override // com.google.gson.AbstractC19444v
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public BitSet read(C76131a c76131a) throws IOException, NumberFormatException {
            BitSet bitSet = new BitSet();
            c76131a.mo189856a();
            EnumC76132b enumC76132bMo189855I = c76131a.mo189855I();
            int i14 = 0;
            while (enumC76132bMo189855I != EnumC76132b.END_ARRAY) {
                int i15 = b0.f242016a[enumC76132bMo189855I.ordinal()];
                boolean zNextBoolean = true;
                if (i15 == 1 || i15 == 2) {
                    int iNextInt = c76131a.nextInt();
                    if (iNextInt == 0) {
                        zNextBoolean = false;
                    } else if (iNextInt != 1) {
                        throw new JsonSyntaxException("Invalid bitset value " + iNextInt + ", expected 0 or 1; at path " + c76131a.mo189861m());
                    }
                } else {
                    if (i15 != 3) {
                        throw new JsonSyntaxException("Invalid bitset value type: " + enumC76132bMo189855I + "; at path " + c76131a.getPath());
                    }
                    zNextBoolean = c76131a.nextBoolean();
                }
                if (zNextBoolean) {
                    bitSet.set(i14);
                }
                i14++;
                enumC76132bMo189855I = c76131a.mo189855I();
            }
            c76131a.mo189858f();
            return bitSet;
        }

        @Override // com.google.gson.AbstractC19444v
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public void write(C76133c c76133c, BitSet bitSet) throws IOException {
            c76133c.mo189870c();
            int length = bitSet.length();
            for (int i14 = 0; i14 < length; i14++) {
                c76133c.mo189875i0(bitSet.get(i14) ? 1L : 0L);
            }
            c76133c.mo189873f();
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$w */
    public class w implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ C73923a f242022d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC19444v f242023e;

        public w(C73923a c73923a, AbstractC19444v abstractC19444v) {
            this.f242022d = c73923a;
            this.f242023e = abstractC19444v;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            if (c73923a.equals(this.f242022d)) {
                return this.f242023e;
            }
            return null;
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$x */
    public class x implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ Class f242024d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC19444v f242025e;

        public x(Class cls, AbstractC19444v abstractC19444v) {
            this.f242024d = cls;
            this.f242025e = abstractC19444v;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            if (c73923a.getRawType() == this.f242024d) {
                return this.f242025e;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f242024d.getName() + ",adapter=" + this.f242025e + "]";
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$y */
    public class y implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ Class f242026d;

        /* renamed from: e */
        public final /* synthetic */ Class f242027e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC19444v f242028f;

        public y(Class cls, Class cls2, AbstractC19444v abstractC19444v) {
            this.f242026d = cls;
            this.f242027e = cls2;
            this.f242028f = abstractC19444v;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Class<? super T> rawType = c73923a.getRawType();
            if (rawType == this.f242026d || rawType == this.f242027e) {
                return this.f242028f;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f242027e.getName() + FlightsConstants.PLUS_OPERATOR + this.f242026d.getName() + ",adapter=" + this.f242028f + "]";
        }
    }

    /* compiled from: TypeAdapters.java */
    /* renamed from: pp3.o$z */
    public class z implements InterfaceC19445w {

        /* renamed from: d */
        public final /* synthetic */ Class f242029d;

        /* renamed from: e */
        public final /* synthetic */ Class f242030e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC19444v f242031f;

        public z(Class cls, Class cls2, AbstractC19444v abstractC19444v) {
            this.f242029d = cls;
            this.f242030e = cls2;
            this.f242031f = abstractC19444v;
        }

        @Override // com.google.gson.InterfaceC19445w
        public <T> AbstractC19444v<T> create(C19427e c19427e, C73923a<T> c73923a) {
            Class<? super T> rawType = c73923a.getRawType();
            if (rawType == this.f242029d || rawType == this.f242030e) {
                return this.f242031f;
            }
            return null;
        }

        public String toString() {
            return "Factory[type=" + this.f242029d.getName() + FlightsConstants.PLUS_OPERATOR + this.f242030e.getName() + ",adapter=" + this.f242031f + "]";
        }
    }

    static {
        AbstractC19444v<Class> abstractC19444vNullSafe = new k().nullSafe();
        f241986a = abstractC19444vNullSafe;
        f241987b = m189917a(Class.class, abstractC19444vNullSafe);
        AbstractC19444v<BitSet> abstractC19444vNullSafe2 = new v().nullSafe();
        f241988c = abstractC19444vNullSafe2;
        f241989d = m189917a(BitSet.class, abstractC19444vNullSafe2);
        c0 c0Var = new c0();
        f241990e = c0Var;
        f241991f = new d0();
        f241992g = m189918b(Boolean.TYPE, Boolean.class, c0Var);
        e0 e0Var = new e0();
        f241993h = e0Var;
        f241994i = m189918b(Byte.TYPE, Byte.class, e0Var);
        f0 f0Var = new f0();
        f241995j = f0Var;
        f241996k = m189918b(Short.TYPE, Short.class, f0Var);
        g0 g0Var = new g0();
        f241997l = g0Var;
        f241998m = m189918b(Integer.TYPE, Integer.class, g0Var);
        AbstractC19444v<AtomicInteger> abstractC19444vNullSafe3 = new h0().nullSafe();
        f241999n = abstractC19444vNullSafe3;
        f242000o = m189917a(AtomicInteger.class, abstractC19444vNullSafe3);
        AbstractC19444v<AtomicBoolean> abstractC19444vNullSafe4 = new i0().nullSafe();
        f242001p = abstractC19444vNullSafe4;
        f242002q = m189917a(AtomicBoolean.class, abstractC19444vNullSafe4);
        AbstractC19444v<AtomicIntegerArray> abstractC19444vNullSafe5 = new a().nullSafe();
        f242003r = abstractC19444vNullSafe5;
        f242004s = m189917a(AtomicIntegerArray.class, abstractC19444vNullSafe5);
        f242005t = new b();
        f242006u = new c();
        f242007v = new d();
        e eVar = new e();
        f242008w = eVar;
        f242009x = m189918b(Character.TYPE, Character.class, eVar);
        f fVar = new f();
        f242010y = fVar;
        f242011z = new g();
        f241962A = new h();
        f241963B = new i();
        f241964C = m189917a(String.class, fVar);
        j jVar = new j();
        f241965D = jVar;
        f241966E = m189917a(StringBuilder.class, jVar);
        l lVar = new l();
        f241967F = lVar;
        f241968G = m189917a(StringBuffer.class, lVar);
        m mVar = new m();
        f241969H = mVar;
        f241970I = m189917a(URL.class, mVar);
        n nVar = new n();
        f241971J = nVar;
        f241972K = m189917a(URI.class, nVar);
        o oVar = new o();
        f241973L = oVar;
        f241974M = m189921e(InetAddress.class, oVar);
        p pVar = new p();
        f241975N = pVar;
        f241976O = m189917a(UUID.class, pVar);
        AbstractC19444v<Currency> abstractC19444vNullSafe6 = new q().nullSafe();
        f241977P = abstractC19444vNullSafe6;
        f241978Q = m189917a(Currency.class, abstractC19444vNullSafe6);
        r rVar = new r();
        f241979R = rVar;
        f241980S = m189920d(Calendar.class, GregorianCalendar.class, rVar);
        s sVar = new s();
        f241981T = sVar;
        f241982U = m189917a(Locale.class, sVar);
        t tVar = new t();
        f241983V = tVar;
        f241984W = m189921e(AbstractC19433k.class, tVar);
        f241985X = new u();
    }

    /* renamed from: a */
    public static <TT> InterfaceC19445w m189917a(Class<TT> cls, AbstractC19444v<TT> abstractC19444v) {
        return new x(cls, abstractC19444v);
    }

    /* renamed from: b */
    public static <TT> InterfaceC19445w m189918b(Class<TT> cls, Class<TT> cls2, AbstractC19444v<? super TT> abstractC19444v) {
        return new y(cls, cls2, abstractC19444v);
    }

    /* renamed from: c */
    public static <TT> InterfaceC19445w m189919c(C73923a<TT> c73923a, AbstractC19444v<TT> abstractC19444v) {
        return new w(c73923a, abstractC19444v);
    }

    /* renamed from: d */
    public static <TT> InterfaceC19445w m189920d(Class<TT> cls, Class<? extends TT> cls2, AbstractC19444v<? super TT> abstractC19444v) {
        return new z(cls, cls2, abstractC19444v);
    }

    /* renamed from: e */
    public static <T1> InterfaceC19445w m189921e(Class<T1> cls, AbstractC19444v<T1> abstractC19444v) {
        return new a0(cls, abstractC19444v);
    }
}
