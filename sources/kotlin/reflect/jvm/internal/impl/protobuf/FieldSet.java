package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.FieldDescriptorLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyField;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

/* loaded from: classes11.dex */
public final class FieldSet<FieldDescriptorType extends FieldDescriptorLite<FieldDescriptorType>> {

    /* renamed from: d */
    public static final FieldSet f163015d = new FieldSet(true);

    /* renamed from: b */
    public boolean f163017b;

    /* renamed from: c */
    public boolean f163018c = false;

    /* renamed from: a */
    public final C41272d<FieldDescriptorType, Object> f163016a = C41272d.m128240q(16);

    public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
        /* renamed from: d */
        WireFormat.FieldType mo128132d();

        /* renamed from: e */
        WireFormat.JavaType mo128133e();

        /* renamed from: f */
        boolean mo128134f();

        /* renamed from: g */
        boolean mo128135g();

        int getNumber();

        /* renamed from: o */
        MessageLite.Builder mo128136o(MessageLite.Builder builder, MessageLite messageLite);
    }

    /* renamed from: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet$a */
    public static /* synthetic */ class C41256a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f163019a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f163020b;

        static {
            int[] iArr = new int[WireFormat.FieldType.values().length];
            f163020b = iArr;
            try {
                iArr[WireFormat.FieldType.f163064f.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f163020b[WireFormat.FieldType.f163065g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f163020b[WireFormat.FieldType.f163066h.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f163020b[WireFormat.FieldType.f163067i.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f163020b[WireFormat.FieldType.f163068j.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f163020b[WireFormat.FieldType.f163069k.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f163020b[WireFormat.FieldType.f163070l.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f163020b[WireFormat.FieldType.f163071m.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f163020b[WireFormat.FieldType.f163072n.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f163020b[WireFormat.FieldType.f163075q.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f163020b[WireFormat.FieldType.f163076r.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f163020b[WireFormat.FieldType.f163078t.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f163020b[WireFormat.FieldType.f163079u.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                f163020b[WireFormat.FieldType.f163080v.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                f163020b[WireFormat.FieldType.f163081w.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                f163020b[WireFormat.FieldType.f163073o.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                f163020b[WireFormat.FieldType.f163074p.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                f163020b[WireFormat.FieldType.f163077s.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            int[] iArr2 = new int[WireFormat.JavaType.values().length];
            f163019a = iArr2;
            try {
                iArr2[WireFormat.JavaType.INT.ordinal()] = 1;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                f163019a[WireFormat.JavaType.LONG.ordinal()] = 2;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                f163019a[WireFormat.JavaType.FLOAT.ordinal()] = 3;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                f163019a[WireFormat.JavaType.DOUBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                f163019a[WireFormat.JavaType.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                f163019a[WireFormat.JavaType.STRING.ordinal()] = 6;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                f163019a[WireFormat.JavaType.BYTE_STRING.ordinal()] = 7;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                f163019a[WireFormat.JavaType.ENUM.ordinal()] = 8;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                f163019a[WireFormat.JavaType.MESSAGE.ordinal()] = 9;
            } catch (NoSuchFieldError unused27) {
            }
        }
    }

    public FieldSet() {
    }

    /* renamed from: d */
    public static int m128106d(WireFormat.FieldType fieldType, int i14, Object obj) {
        int iM128027D = CodedOutputStream.m128027D(i14);
        if (fieldType == WireFormat.FieldType.f163073o) {
            iM128027D *= 2;
        }
        return iM128027D + m128107e(fieldType, obj);
    }

    /* renamed from: e */
    public static int m128107e(WireFormat.FieldType fieldType, Object obj) {
        switch (C41256a.f163020b[fieldType.ordinal()]) {
            case 1:
                return CodedOutputStream.m128039g(((Double) obj).doubleValue());
            case 2:
                return CodedOutputStream.m128045m(((Float) obj).floatValue());
            case 3:
                return CodedOutputStream.m128049q(((Long) obj).longValue());
            case 4:
                return CodedOutputStream.m128029F(((Long) obj).longValue());
            case 5:
                return CodedOutputStream.m128048p(((Integer) obj).intValue());
            case 6:
                return CodedOutputStream.m128043k(((Long) obj).longValue());
            case 7:
                return CodedOutputStream.m128042j(((Integer) obj).intValue());
            case 8:
                return CodedOutputStream.m128034b(((Boolean) obj).booleanValue());
            case 9:
                return CodedOutputStream.m128026C((String) obj);
            case 10:
                return obj instanceof ByteString ? CodedOutputStream.m128037e((ByteString) obj) : CodedOutputStream.m128035c((byte[]) obj);
            case 11:
                return CodedOutputStream.m128028E(((Integer) obj).intValue());
            case 12:
                return CodedOutputStream.m128056x(((Integer) obj).intValue());
            case 13:
                return CodedOutputStream.m128057y(((Long) obj).longValue());
            case 14:
                return CodedOutputStream.m128058z(((Integer) obj).intValue());
            case 15:
                return CodedOutputStream.m128025B(((Long) obj).longValue());
            case 16:
                return CodedOutputStream.m128046n((MessageLite) obj);
            case 17:
                return obj instanceof LazyField ? CodedOutputStream.m128050r((LazyField) obj) : CodedOutputStream.m128052t((MessageLite) obj);
            case 18:
                return obj instanceof Internal.EnumLite ? CodedOutputStream.m128041i(((Internal.EnumLite) obj).getNumber()) : CodedOutputStream.m128041i(((Integer) obj).intValue());
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* renamed from: f */
    public static int m128108f(FieldDescriptorLite<?> fieldDescriptorLite, Object obj) {
        WireFormat.FieldType fieldTypeMo128132d = fieldDescriptorLite.mo128132d();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.mo128134f()) {
            return m128106d(fieldTypeMo128132d, number, obj);
        }
        int iM128106d = 0;
        if (fieldDescriptorLite.mo128135g()) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                iM128106d += m128107e(fieldTypeMo128132d, it.next());
            }
            return CodedOutputStream.m128027D(number) + iM128106d + CodedOutputStream.m128054v(iM128106d);
        }
        Iterator it4 = ((List) obj).iterator();
        while (it4.hasNext()) {
            iM128106d += m128106d(fieldTypeMo128132d, number, it4.next());
        }
        return iM128106d;
    }

    /* renamed from: g */
    public static <T extends FieldDescriptorLite<T>> FieldSet<T> m128109g() {
        return f163015d;
    }

    /* renamed from: l */
    public static int m128110l(WireFormat.FieldType fieldType, boolean z14) {
        if (z14) {
            return 2;
        }
        return fieldType.m128210b();
    }

    /* renamed from: t */
    public static <T extends FieldDescriptorLite<T>> FieldSet<T> m128111t() {
        return new FieldSet<>();
    }

    /* renamed from: u */
    public static Object m128112u(CodedInputStream codedInputStream, WireFormat.FieldType fieldType, boolean z14) throws IOException {
        switch (C41256a.f163020b[fieldType.ordinal()]) {
            case 1:
                return Double.valueOf(codedInputStream.m128010m());
            case 2:
                return Float.valueOf(codedInputStream.m128014q());
            case 3:
                return Long.valueOf(codedInputStream.m128017t());
            case 4:
                return Long.valueOf(codedInputStream.m127994M());
            case 5:
                return Integer.valueOf(codedInputStream.m128016s());
            case 6:
                return Long.valueOf(codedInputStream.m128013p());
            case 7:
                return Integer.valueOf(codedInputStream.m128012o());
            case 8:
                return Boolean.valueOf(codedInputStream.m128008k());
            case 9:
                return z14 ? codedInputStream.m127991J() : codedInputStream.m127990I();
            case 10:
                return codedInputStream.m128009l();
            case 11:
                return Integer.valueOf(codedInputStream.m127993L());
            case 12:
                return Integer.valueOf(codedInputStream.m127986E());
            case 13:
                return Long.valueOf(codedInputStream.m127987F());
            case 14:
                return Integer.valueOf(codedInputStream.m127988G());
            case 15:
                return Long.valueOf(codedInputStream.m127989H());
            case 16:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
            case 17:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
            case 18:
                throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
            default:
                throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001e  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void m128113w(kotlin.reflect.jvm.internal.impl.protobuf.WireFormat.FieldType r2, java.lang.Object r3) {
        /*
            r3.getClass()
            int[] r0 = kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.C41256a.f163019a
            kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$JavaType r2 = r2.m128209a()
            int r2 = r2.ordinal()
            r2 = r0[r2]
            r0 = 1
            r1 = 0
            switch(r2) {
                case 1: goto L42;
                case 2: goto L3f;
                case 3: goto L3c;
                case 4: goto L39;
                case 5: goto L36;
                case 6: goto L33;
                case 7: goto L2a;
                case 8: goto L21;
                case 9: goto L15;
                default: goto L14;
            }
        L14:
            goto L44
        L15:
            boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.MessageLite
            if (r2 != 0) goto L1f
            boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.LazyField
            if (r2 == 0) goto L1e
            goto L1f
        L1e:
            r0 = r1
        L1f:
            r1 = r0
            goto L44
        L21:
            boolean r2 = r3 instanceof java.lang.Integer
            if (r2 != 0) goto L1f
            boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.Internal.EnumLite
            if (r2 == 0) goto L1e
            goto L1f
        L2a:
            boolean r2 = r3 instanceof kotlin.reflect.jvm.internal.impl.protobuf.ByteString
            if (r2 != 0) goto L1f
            boolean r2 = r3 instanceof byte[]
            if (r2 == 0) goto L1e
            goto L1f
        L33:
            boolean r1 = r3 instanceof java.lang.String
            goto L44
        L36:
            boolean r1 = r3 instanceof java.lang.Boolean
            goto L44
        L39:
            boolean r1 = r3 instanceof java.lang.Double
            goto L44
        L3c:
            boolean r1 = r3 instanceof java.lang.Float
            goto L44
        L3f:
            boolean r1 = r3 instanceof java.lang.Long
            goto L44
        L42:
            boolean r1 = r3 instanceof java.lang.Integer
        L44:
            if (r1 == 0) goto L47
            return
        L47:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Wrong object type used with protocol message reflection."
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.protobuf.FieldSet.m128113w(kotlin.reflect.jvm.internal.impl.protobuf.WireFormat$FieldType, java.lang.Object):void");
    }

    /* renamed from: x */
    public static void m128114x(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, int i14, Object obj) throws IOException {
        if (fieldType == WireFormat.FieldType.f163073o) {
            codedOutputStream.m128074Y(i14, (MessageLite) obj);
        } else {
            codedOutputStream.m128098w0(i14, m128110l(fieldType, false));
            m128115y(codedOutputStream, fieldType, obj);
        }
    }

    /* renamed from: y */
    public static void m128115y(CodedOutputStream codedOutputStream, WireFormat.FieldType fieldType, Object obj) throws IOException {
        switch (C41256a.f163020b[fieldType.ordinal()]) {
            case 1:
                codedOutputStream.m128067R(((Double) obj).doubleValue());
                break;
            case 2:
                codedOutputStream.m128073X(((Float) obj).floatValue());
                break;
            case 3:
                codedOutputStream.m128078c0(((Long) obj).longValue());
                break;
            case 4:
                codedOutputStream.m128101z0(((Long) obj).longValue());
                break;
            case 5:
                codedOutputStream.m128077b0(((Integer) obj).intValue());
                break;
            case 6:
                codedOutputStream.m128071V(((Long) obj).longValue());
                break;
            case 7:
                codedOutputStream.m128070U(((Integer) obj).intValue());
                break;
            case 8:
                codedOutputStream.m128062M(((Boolean) obj).booleanValue());
                break;
            case 9:
                codedOutputStream.m128097v0((String) obj);
                break;
            case 10:
                if (!(obj instanceof ByteString)) {
                    codedOutputStream.m128063N((byte[]) obj);
                    break;
                } else {
                    codedOutputStream.m128065P((ByteString) obj);
                    break;
                }
            case 11:
                codedOutputStream.m128100y0(((Integer) obj).intValue());
                break;
            case 12:
                codedOutputStream.m128092q0(((Integer) obj).intValue());
                break;
            case 13:
                codedOutputStream.m128093r0(((Long) obj).longValue());
                break;
            case 14:
                codedOutputStream.m128094s0(((Integer) obj).intValue());
                break;
            case 15:
                codedOutputStream.m128096u0(((Long) obj).longValue());
                break;
            case 16:
                codedOutputStream.m128075Z((MessageLite) obj);
                break;
            case 17:
                codedOutputStream.m128080e0((MessageLite) obj);
                break;
            case 18:
                if (!(obj instanceof Internal.EnumLite)) {
                    codedOutputStream.m128069T(((Integer) obj).intValue());
                    break;
                } else {
                    codedOutputStream.m128069T(((Internal.EnumLite) obj).getNumber());
                    break;
                }
        }
    }

    /* renamed from: z */
    public static void m128116z(FieldDescriptorLite<?> fieldDescriptorLite, Object obj, CodedOutputStream codedOutputStream) throws IOException {
        WireFormat.FieldType fieldTypeMo128132d = fieldDescriptorLite.mo128132d();
        int number = fieldDescriptorLite.getNumber();
        if (!fieldDescriptorLite.mo128134f()) {
            if (obj instanceof LazyField) {
                m128114x(codedOutputStream, fieldTypeMo128132d, number, ((LazyField) obj).m128182e());
                return;
            } else {
                m128114x(codedOutputStream, fieldTypeMo128132d, number, obj);
                return;
            }
        }
        List list = (List) obj;
        if (!fieldDescriptorLite.mo128135g()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                m128114x(codedOutputStream, fieldTypeMo128132d, number, it.next());
            }
            return;
        }
        codedOutputStream.m128098w0(number, 2);
        Iterator it4 = list.iterator();
        int iM128107e = 0;
        while (it4.hasNext()) {
            iM128107e += m128107e(fieldTypeMo128132d, it4.next());
        }
        codedOutputStream.m128090o0(iM128107e);
        Iterator it5 = list.iterator();
        while (it5.hasNext()) {
            m128115y(codedOutputStream, fieldTypeMo128132d, it5.next());
        }
    }

    /* renamed from: a */
    public void m128117a(FieldDescriptorType fielddescriptortype, Object obj) {
        List arrayList;
        if (!fielddescriptortype.mo128134f()) {
            throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
        }
        m128113w(fielddescriptortype.mo128132d(), obj);
        Object objM128120h = m128120h(fielddescriptortype);
        if (objM128120h == null) {
            arrayList = new ArrayList();
            this.f163016a.m128250r(fielddescriptortype, arrayList);
        } else {
            arrayList = (List) objM128120h;
        }
        arrayList.add(obj);
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public FieldSet<FieldDescriptorType> clone() {
        FieldSet<FieldDescriptorType> fieldSetM128111t = m128111t();
        for (int i14 = 0; i14 < this.f163016a.m128245j(); i14++) {
            Map.Entry<K, Object> entryM128244h = this.f163016a.m128244h(i14);
            fieldSetM128111t.m128131v((FieldDescriptorLite) entryM128244h.getKey(), entryM128244h.getValue());
        }
        Iterator it = this.f163016a.m128246k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            fieldSetM128111t.m128131v((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        fieldSetM128111t.f163018c = this.f163018c;
        return fieldSetM128111t;
    }

    /* renamed from: c */
    public final Object m128119c(Object obj) {
        if (!(obj instanceof byte[])) {
            return obj;
        }
        byte[] bArr = (byte[]) obj;
        byte[] bArr2 = new byte[bArr.length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        return bArr2;
    }

    /* renamed from: h */
    public Object m128120h(FieldDescriptorType fielddescriptortype) {
        Object obj = this.f163016a.get(fielddescriptortype);
        return obj instanceof LazyField ? ((LazyField) obj).m128182e() : obj;
    }

    /* renamed from: i */
    public Object m128121i(FieldDescriptorType fielddescriptortype, int i14) {
        if (!fielddescriptortype.mo128134f()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM128120h = m128120h(fielddescriptortype);
        if (objM128120h != null) {
            return ((List) objM128120h).get(i14);
        }
        throw new IndexOutOfBoundsException();
    }

    /* renamed from: j */
    public int m128122j(FieldDescriptorType fielddescriptortype) {
        if (!fielddescriptortype.mo128134f()) {
            throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
        }
        Object objM128120h = m128120h(fielddescriptortype);
        if (objM128120h == null) {
            return 0;
        }
        return ((List) objM128120h).size();
    }

    /* renamed from: k */
    public int m128123k() {
        int iM128108f = 0;
        for (int i14 = 0; i14 < this.f163016a.m128245j(); i14++) {
            Map.Entry<K, Object> entryM128244h = this.f163016a.m128244h(i14);
            iM128108f += m128108f((FieldDescriptorLite) entryM128244h.getKey(), entryM128244h.getValue());
        }
        Iterator it = this.f163016a.m128246k().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            iM128108f += m128108f((FieldDescriptorLite) entry.getKey(), entry.getValue());
        }
        return iM128108f;
    }

    /* renamed from: m */
    public boolean m128124m(FieldDescriptorType fielddescriptortype) {
        if (fielddescriptortype.mo128134f()) {
            throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
        }
        return this.f163016a.get(fielddescriptortype) != null;
    }

    /* renamed from: n */
    public boolean m128125n() {
        for (int i14 = 0; i14 < this.f163016a.m128245j(); i14++) {
            if (!m128126o(this.f163016a.m128244h(i14))) {
                return false;
            }
        }
        Iterator it = this.f163016a.m128246k().iterator();
        while (it.hasNext()) {
            if (!m128126o((Map.Entry) it.next())) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: o */
    public final boolean m128126o(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        if (key.mo128133e() == WireFormat.JavaType.MESSAGE) {
            if (key.mo128134f()) {
                Iterator it = ((List) entry.getValue()).iterator();
                while (it.hasNext()) {
                    if (!((MessageLite) it.next()).isInitialized()) {
                        return false;
                    }
                }
            } else {
                Object value = entry.getValue();
                if (!(value instanceof MessageLite)) {
                    if (value instanceof LazyField) {
                        return true;
                    }
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                if (!((MessageLite) value).isInitialized()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* renamed from: p */
    public Iterator<Map.Entry<FieldDescriptorType, Object>> m128127p() {
        return this.f163018c ? new LazyField.C41261c(this.f163016a.entrySet().iterator()) : this.f163016a.entrySet().iterator();
    }

    /* renamed from: q */
    public void m128128q() {
        if (this.f163017b) {
            return;
        }
        this.f163016a.mo128249p();
        this.f163017b = true;
    }

    /* renamed from: r */
    public void m128129r(FieldSet<FieldDescriptorType> fieldSet) {
        for (int i14 = 0; i14 < fieldSet.f163016a.m128245j(); i14++) {
            m128130s(fieldSet.f163016a.m128244h(i14));
        }
        Iterator it = fieldSet.f163016a.m128246k().iterator();
        while (it.hasNext()) {
            m128130s((Map.Entry) it.next());
        }
    }

    /* renamed from: s */
    public final void m128130s(Map.Entry<FieldDescriptorType, Object> entry) {
        FieldDescriptorType key = entry.getKey();
        Object value = entry.getValue();
        if (value instanceof LazyField) {
            value = ((LazyField) value).m128182e();
        }
        if (key.mo128134f()) {
            Object objM128120h = m128120h(key);
            if (objM128120h == null) {
                objM128120h = new ArrayList();
            }
            Iterator it = ((List) value).iterator();
            while (it.hasNext()) {
                ((List) objM128120h).add(m128119c(it.next()));
            }
            this.f163016a.m128250r(key, objM128120h);
            return;
        }
        if (key.mo128133e() != WireFormat.JavaType.MESSAGE) {
            this.f163016a.m128250r(key, m128119c(value));
            return;
        }
        Object objM128120h2 = m128120h(key);
        if (objM128120h2 == null) {
            this.f163016a.m128250r(key, m128119c(value));
        } else {
            this.f163016a.m128250r(key, key.mo128136o(((MessageLite) objM128120h2).toBuilder(), (MessageLite) value).build());
        }
    }

    /* renamed from: v */
    public void m128131v(FieldDescriptorType fielddescriptortype, Object obj) {
        if (!fielddescriptortype.mo128134f()) {
            m128113w(fielddescriptortype.mo128132d(), obj);
        } else {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m128113w(fielddescriptortype.mo128132d(), it.next());
            }
            obj = arrayList;
        }
        if (obj instanceof LazyField) {
            this.f163018c = true;
        }
        this.f163016a.m128250r(fielddescriptortype, obj);
    }

    public FieldSet(boolean z14) {
        m128128q();
    }
}
