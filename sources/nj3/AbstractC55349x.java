package nj3;

import aj3.EnumC1145j0;
import aj3.InterfaceC1146k;
import ak3.C1258c;
import ak3.EnumC1254a;
import bj3.AbstractC6657h;
import bj3.C6651b;
import bj3.EnumC6659j;
import com.fasterxml.jackson.core.exc.StreamReadException;
import com.fasterxml.jackson.databind.JsonMappingException;
import ij3.AbstractC34818g;
import ij3.AbstractC34822k;
import ij3.C34817f;
import ij3.EnumC34819h;
import ij3.InterfaceC34815d;
import java.io.IOException;
import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Objects;
import jj3.InterfaceC37005a;
import lj3.InterfaceC44136i;
import lj3.InterfaceC44145r;
import mj3.C52365q;
import mj3.C52366r;
import sj3.AbstractC68909e;
import zj3.EnumC87919f;

/* compiled from: PrimitiveArrayDeserializers.java */
/* renamed from: nj3.x */
/* loaded from: classes10.dex */
public abstract class AbstractC55349x<T> extends AbstractC55315b0<T> implements InterfaceC44136i {

    /* renamed from: h */
    public final Boolean f219175h;

    /* renamed from: i */
    public transient Object f219176i;

    /* renamed from: j */
    public final InterfaceC44145r f219177j;

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$a */
    public static final class a extends AbstractC55349x<boolean[]> {
        private static final long serialVersionUID = 1;

        public a() {
            super(boolean[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo172384u0() {
            return new boolean[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public boolean[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            boolean zM172128I;
            int i14;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.b bVarM3835b = abstractC34818g.m103966Q().m3835b();
            boolean[] zArrM3987f = bVarM3835b.m3987f();
            int i15 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return bVarM3835b.m3986e(zArrM3987f, i15);
                    }
                    try {
                        if (enumC6659jMo4128l1 == EnumC6659j.VALUE_TRUE) {
                            zM172128I = true;
                        } else {
                            if (enumC6659jMo4128l1 != EnumC6659j.VALUE_FALSE) {
                                if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                                    InterfaceC44145r interfaceC44145r = this.f219177j;
                                    if (interfaceC44145r != null) {
                                        interfaceC44145r.getNullValue(abstractC34818g);
                                    } else {
                                        m172150d0(abstractC34818g);
                                    }
                                } else {
                                    zM172128I = m172128I(abstractC6657h, abstractC34818g);
                                }
                            }
                            zM172128I = false;
                        }
                        zArrM3987f[i15] = zM172128I;
                        i15 = i14;
                    } catch (Exception e14) {
                        e = e14;
                        i15 = i14;
                        throw JsonMappingException.m49480s(e, zArrM3987f, bVarM3835b.m3985d() + i15);
                    }
                    if (i15 >= zArrM3987f.length) {
                        boolean[] zArrM3984c = bVarM3835b.m3984c(zArrM3987f, i15);
                        i15 = 0;
                        zArrM3987f = zArrM3984c;
                    }
                    i14 = i15 + 1;
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new boolean[]{m172128I(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new a(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public boolean[] mo172383t0(boolean[] zArr, boolean[] zArr2) {
            int length = zArr.length;
            int length2 = zArr2.length;
            boolean[] zArrCopyOf = Arrays.copyOf(zArr, length + length2);
            System.arraycopy(zArr2, 0, zArrCopyOf, length, length2);
            return zArrCopyOf;
        }

        public a(a aVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(aVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$b */
    public static final class b extends AbstractC55349x<byte[]> {
        private static final long serialVersionUID = 1;

        public b() {
            super(byte[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public byte[] mo172384u0() {
            return new byte[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public byte[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            byte bMo28942s;
            int i14;
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == EnumC6659j.VALUE_STRING) {
                try {
                    return abstractC6657h.mo4133r(abstractC34818g.m103970S());
                } catch (StreamReadException e14) {
                    String strMo49462b = e14.mo49462b();
                    if (strMo49462b.contains("base64")) {
                        return (byte[]) abstractC34818g.m103997p0(byte[].class, abstractC6657h.mo4132q0(), strMo49462b, new Object[0]);
                    }
                }
            }
            if (enumC6659jMo28929g == EnumC6659j.VALUE_EMBEDDED_OBJECT) {
                Object objMo4107O = abstractC6657h.mo4107O();
                if (objMo4107O == null) {
                    return null;
                }
                if (objMo4107O instanceof byte[]) {
                    return (byte[]) objMo4107O;
                }
            }
            if (!abstractC6657h.mo28928f1()) {
                return this.m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.c cVarM3836c = abstractC34818g.m103966Q().m3836c();
            byte[] bArrM3987f = cVarM3836c.m3987f();
            int i15 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return cVarM3836c.m3986e(bArrM3987f, i15);
                    }
                    try {
                        if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                            bMo28942s = abstractC6657h.mo28942s();
                        } else if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                            InterfaceC44145r interfaceC44145r = this.f219177j;
                            if (interfaceC44145r != null) {
                                interfaceC44145r.getNullValue(abstractC34818g);
                            } else {
                                this.m172150d0(abstractC34818g);
                                bMo28942s = 0;
                            }
                        } else {
                            bMo28942s = this.m172129J(abstractC6657h, abstractC34818g);
                        }
                        bArrM3987f[i15] = bMo28942s;
                        i15 = i14;
                    } catch (Exception e15) {
                        e = e15;
                        i15 = i14;
                        throw JsonMappingException.m49480s(e, bArrM3987f, cVarM3836c.m3985d() + i15);
                    }
                    if (i15 >= bArrM3987f.length) {
                        byte[] bArrM3984c = cVarM3836c.m3984c(bArrM3987f, i15);
                        i15 = 0;
                        bArrM3987f = bArrM3984c;
                    }
                    i14 = i15 + 1;
                } catch (Exception e16) {
                    e = e16;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public byte[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            byte bByteValue;
            EnumC6659j enumC6659jMo28929g = abstractC6657h.mo28929g();
            if (enumC6659jMo28929g == EnumC6659j.VALUE_NUMBER_INT) {
                bByteValue = abstractC6657h.mo28942s();
            } else {
                if (enumC6659jMo28929g == EnumC6659j.VALUE_NULL) {
                    InterfaceC44145r interfaceC44145r = this.f219177j;
                    if (interfaceC44145r != null) {
                        interfaceC44145r.getNullValue(abstractC34818g);
                        return (byte[]) getEmptyValue(abstractC34818g);
                    }
                    m172150d0(abstractC34818g);
                    return null;
                }
                bByteValue = ((Number) abstractC34818g.m103990i0(this.f219015d.getComponentType(), abstractC6657h)).byteValue();
            }
            return new byte[]{bByteValue};
        }

        @Override // nj3.AbstractC55349x, ij3.AbstractC34822k
        public EnumC87919f logicalType() {
            return EnumC87919f.Binary;
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new b(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public byte[] mo172383t0(byte[] bArr, byte[] bArr2) {
            int length = bArr.length;
            int length2 = bArr2.length;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, length + length2);
            System.arraycopy(bArr2, 0, bArrCopyOf, length, length2);
            return bArrCopyOf;
        }

        public b(b bVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(bVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$d */
    public static final class d extends AbstractC55349x<double[]> {
        private static final long serialVersionUID = 1;

        public d() {
            super(double[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public double[] mo172384u0() {
            return new double[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public double[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            InterfaceC44145r interfaceC44145r;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.d dVarM3837d = abstractC34818g.m103966Q().m3837d();
            double[] dArr = (double[]) dVarM3837d.m3987f();
            int i14 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return (double[]) dVarM3837d.m3986e(dArr, i14);
                    }
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL || (interfaceC44145r = this.f219177j) == null) {
                        double dM172133O = m172133O(abstractC6657h, abstractC34818g);
                        if (i14 >= dArr.length) {
                            double[] dArr2 = (double[]) dVarM3837d.m3984c(dArr, i14);
                            i14 = 0;
                            dArr = dArr2;
                        }
                        int i15 = i14 + 1;
                        try {
                            dArr[i14] = dM172133O;
                            i14 = i15;
                        } catch (Exception e14) {
                            e = e14;
                            i14 = i15;
                            throw JsonMappingException.m49480s(e, dArr, dVarM3837d.m3985d() + i14);
                        }
                    } else {
                        interfaceC44145r.getNullValue(abstractC34818g);
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public double[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new double[]{m172133O(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new d(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public double[] mo172383t0(double[] dArr, double[] dArr2) {
            int length = dArr.length;
            int length2 = dArr2.length;
            double[] dArrCopyOf = Arrays.copyOf(dArr, length + length2);
            System.arraycopy(dArr2, 0, dArrCopyOf, length, length2);
            return dArrCopyOf;
        }

        public d(d dVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(dVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$e */
    public static final class e extends AbstractC55349x<float[]> {
        private static final long serialVersionUID = 1;

        public e() {
            super(float[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public float[] mo172384u0() {
            return new float[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public float[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            InterfaceC44145r interfaceC44145r;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.e eVarM3838e = abstractC34818g.m103966Q().m3838e();
            float[] fArr = (float[]) eVarM3838e.m3987f();
            int i14 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return (float[]) eVarM3838e.m3986e(fArr, i14);
                    }
                    if (enumC6659jMo4128l1 != EnumC6659j.VALUE_NULL || (interfaceC44145r = this.f219177j) == null) {
                        float fM172135Q = m172135Q(abstractC6657h, abstractC34818g);
                        if (i14 >= fArr.length) {
                            float[] fArr2 = (float[]) eVarM3838e.m3984c(fArr, i14);
                            i14 = 0;
                            fArr = fArr2;
                        }
                        int i15 = i14 + 1;
                        try {
                            fArr[i14] = fM172135Q;
                            i14 = i15;
                        } catch (Exception e14) {
                            e = e14;
                            i14 = i15;
                            throw JsonMappingException.m49480s(e, fArr, eVarM3838e.m3985d() + i14);
                        }
                    } else {
                        interfaceC44145r.getNullValue(abstractC34818g);
                    }
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public float[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new float[]{m172135Q(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new e(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public float[] mo172383t0(float[] fArr, float[] fArr2) {
            int length = fArr.length;
            int length2 = fArr2.length;
            float[] fArrCopyOf = Arrays.copyOf(fArr, length + length2);
            System.arraycopy(fArr2, 0, fArrCopyOf, length, length2);
            return fArrCopyOf;
        }

        public e(e eVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(eVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$f */
    public static final class f extends AbstractC55349x<int[]> {

        /* renamed from: k */
        public static final f f219178k = new f();
        private static final long serialVersionUID = 1;

        public f() {
            super(int[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public int[] mo172384u0() {
            return new int[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public int[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            int iMo4111Y;
            int i14;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.f fVarM3839f = abstractC34818g.m103966Q().m3839f();
            int[] iArr = (int[]) fVarM3839f.m3987f();
            int i15 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return (int[]) fVarM3839f.m3986e(iArr, i15);
                    }
                    try {
                        if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                            iMo4111Y = abstractC6657h.mo4111Y();
                        } else if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                            InterfaceC44145r interfaceC44145r = this.f219177j;
                            if (interfaceC44145r != null) {
                                interfaceC44145r.getNullValue(abstractC34818g);
                            } else {
                                m172150d0(abstractC34818g);
                                iMo4111Y = 0;
                            }
                        } else {
                            iMo4111Y = m172137S(abstractC6657h, abstractC34818g);
                        }
                        iArr[i15] = iMo4111Y;
                        i15 = i14;
                    } catch (Exception e14) {
                        e = e14;
                        i15 = i14;
                        throw JsonMappingException.m49480s(e, iArr, fVarM3839f.m3985d() + i15);
                    }
                    if (i15 >= iArr.length) {
                        int[] iArr2 = (int[]) fVarM3839f.m3984c(iArr, i15);
                        i15 = 0;
                        iArr = iArr2;
                    }
                    i14 = i15 + 1;
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public int[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new int[]{m172137S(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new f(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public int[] mo172383t0(int[] iArr, int[] iArr2) {
            int length = iArr.length;
            int length2 = iArr2.length;
            int[] iArrCopyOf = Arrays.copyOf(iArr, length + length2);
            System.arraycopy(iArr2, 0, iArrCopyOf, length, length2);
            return iArrCopyOf;
        }

        public f(f fVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(fVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$g */
    public static final class g extends AbstractC55349x<long[]> {

        /* renamed from: k */
        public static final g f219179k = new g();
        private static final long serialVersionUID = 1;

        public g() {
            super(long[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public long[] mo172384u0() {
            return new long[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public long[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            long jMo4113Z;
            int i14;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.g gVarM3840g = abstractC34818g.m103966Q().m3840g();
            long[] jArr = (long[]) gVarM3840g.m3987f();
            int i15 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return (long[]) gVarM3840g.m3986e(jArr, i15);
                    }
                    try {
                        if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NUMBER_INT) {
                            jMo4113Z = abstractC6657h.mo4113Z();
                        } else if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                            InterfaceC44145r interfaceC44145r = this.f219177j;
                            if (interfaceC44145r != null) {
                                interfaceC44145r.getNullValue(abstractC34818g);
                            } else {
                                m172150d0(abstractC34818g);
                                jMo4113Z = 0;
                            }
                        } else {
                            jMo4113Z = m172141W(abstractC6657h, abstractC34818g);
                        }
                        jArr[i15] = jMo4113Z;
                        i15 = i14;
                    } catch (Exception e14) {
                        e = e14;
                        i15 = i14;
                        throw JsonMappingException.m49480s(e, jArr, gVarM3840g.m3985d() + i15);
                    }
                    if (i15 >= jArr.length) {
                        long[] jArr2 = (long[]) gVarM3840g.m3984c(jArr, i15);
                        i15 = 0;
                        jArr = jArr2;
                    }
                    i14 = i15 + 1;
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public long[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new long[]{m172141W(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new g(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public long[] mo172383t0(long[] jArr, long[] jArr2) {
            int length = jArr.length;
            int length2 = jArr2.length;
            long[] jArrCopyOf = Arrays.copyOf(jArr, length + length2);
            System.arraycopy(jArr2, 0, jArrCopyOf, length, length2);
            return jArrCopyOf;
        }

        public g(g gVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(gVar, interfaceC44145r, bool);
        }
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$h */
    public static final class h extends AbstractC55349x<short[]> {
        private static final long serialVersionUID = 1;

        public h() {
            super(short[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public short[] mo172384u0() {
            return new short[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public short[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            short sM172143Y;
            int i14;
            if (!abstractC6657h.mo28928f1()) {
                return m172385w0(abstractC6657h, abstractC34818g);
            }
            C1258c.h hVarM3841h = abstractC34818g.m103966Q().m3841h();
            short[] sArrM3987f = hVarM3841h.m3987f();
            int i15 = 0;
            while (true) {
                try {
                    EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                    if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                        return hVarM3841h.m3986e(sArrM3987f, i15);
                    }
                    try {
                        if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                            InterfaceC44145r interfaceC44145r = this.f219177j;
                            if (interfaceC44145r != null) {
                                interfaceC44145r.getNullValue(abstractC34818g);
                            } else {
                                m172150d0(abstractC34818g);
                                sM172143Y = 0;
                            }
                        } else {
                            sM172143Y = m172143Y(abstractC6657h, abstractC34818g);
                        }
                        sArrM3987f[i15] = sM172143Y;
                        i15 = i14;
                    } catch (Exception e14) {
                        e = e14;
                        i15 = i14;
                        throw JsonMappingException.m49480s(e, sArrM3987f, hVarM3841h.m3985d() + i15);
                    }
                    if (i15 >= sArrM3987f.length) {
                        short[] sArrM3984c = hVarM3841h.m3984c(sArrM3987f, i15);
                        i15 = 0;
                        sArrM3987f = sArrM3984c;
                    }
                    i14 = i15 + 1;
                } catch (Exception e15) {
                    e = e15;
                }
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public short[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return new short[]{m172143Y(abstractC6657h, abstractC34818g)};
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return new h(this, interfaceC44145r, bool);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public short[] mo172383t0(short[] sArr, short[] sArr2) {
            int length = sArr.length;
            int length2 = sArr2.length;
            short[] sArrCopyOf = Arrays.copyOf(sArr, length + length2);
            System.arraycopy(sArr2, 0, sArrCopyOf, length, length2);
            return sArrCopyOf;
        }

        public h(h hVar, InterfaceC44145r interfaceC44145r, Boolean bool) {
            super(hVar, interfaceC44145r, bool);
        }
    }

    public AbstractC55349x(Class<T> cls) {
        super((Class<?>) cls);
        this.f219175h = null;
        this.f219177j = null;
    }

    /* renamed from: v0 */
    public static AbstractC34822k<?> m172382v0(Class<?> cls) {
        if (cls == Integer.TYPE) {
            return f.f219178k;
        }
        if (cls == Long.TYPE) {
            return g.f219179k;
        }
        if (cls == Byte.TYPE) {
            return new b();
        }
        if (cls == Short.TYPE) {
            return new h();
        }
        if (cls == Float.TYPE) {
            return new e();
        }
        if (cls == Double.TYPE) {
            return new d();
        }
        if (cls == Boolean.TYPE) {
            return new a();
        }
        if (cls == Character.TYPE) {
            return new c();
        }
        throw new IllegalStateException();
    }

    @Override // lj3.InterfaceC44136i
    /* renamed from: a */
    public AbstractC34822k<?> mo34140a(AbstractC34818g abstractC34818g, InterfaceC34815d interfaceC34815d) throws JsonMappingException {
        Boolean boolM172162j0 = m172162j0(abstractC34818g, interfaceC34815d, this.f219015d, InterfaceC1146k.a.ACCEPT_SINGLE_VALUE_AS_ARRAY);
        EnumC1145j0 enumC1145j0M172156g0 = m172156g0(abstractC34818g, interfaceC34815d);
        InterfaceC44145r interfaceC44145rM164706d = enumC1145j0M172156g0 == EnumC1145j0.SKIP ? C52365q.m164706d() : enumC1145j0M172156g0 == EnumC1145j0.FAIL ? interfaceC34815d == null ? C52366r.m164709c(abstractC34818g.m103938C(this.f219015d.getComponentType())) : C52366r.m164708b(interfaceC34815d, interfaceC34815d.getType().mo104048i()) : null;
        return (Objects.equals(boolM172162j0, this.f219175h) && interfaceC44145rM164706d == this.f219177j) ? this : mo172387y0(interfaceC44145rM164706d, boolM172162j0);
    }

    @Override // ij3.AbstractC34822k
    public T deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, T t14) throws IOException {
        T tDeserialize = deserialize(abstractC6657h, abstractC34818g);
        return (t14 == null || Array.getLength(t14) == 0) ? tDeserialize : mo172383t0(t14, tDeserialize);
    }

    @Override // nj3.AbstractC55315b0, ij3.AbstractC34822k
    public Object deserializeWithType(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g, AbstractC68909e abstractC68909e) throws IOException {
        return abstractC68909e.mo215295d(abstractC6657h, abstractC34818g);
    }

    @Override // ij3.AbstractC34822k
    public EnumC1254a getEmptyAccessPattern() {
        return EnumC1254a.CONSTANT;
    }

    @Override // ij3.AbstractC34822k
    public Object getEmptyValue(AbstractC34818g abstractC34818g) throws JsonMappingException {
        Object obj = this.f219176i;
        if (obj != null) {
            return obj;
        }
        T tMo172384u0 = mo172384u0();
        this.f219176i = tMo172384u0;
        return tMo172384u0;
    }

    @Override // ij3.AbstractC34822k
    public EnumC87919f logicalType() {
        return EnumC87919f.Array;
    }

    @Override // ij3.AbstractC34822k
    public Boolean supportsUpdate(C34817f c34817f) {
        return Boolean.TRUE;
    }

    /* renamed from: t0 */
    public abstract T mo172383t0(T t14, T t15);

    /* renamed from: u0 */
    public abstract T mo172384u0();

    /* renamed from: w0 */
    public T m172385w0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
        if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
            return m172171q(abstractC6657h, abstractC34818g);
        }
        Boolean bool = this.f219175h;
        return (bool == Boolean.TRUE || (bool == null && abstractC34818g.m104002t0(EnumC34819h.ACCEPT_SINGLE_VALUE_AS_ARRAY))) ? mo172386x0(abstractC6657h, abstractC34818g) : (T) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
    }

    /* renamed from: x0 */
    public abstract T mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException;

    /* renamed from: y0 */
    public abstract AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool);

    public AbstractC55349x(AbstractC55349x<?> abstractC55349x, InterfaceC44145r interfaceC44145r, Boolean bool) {
        super(abstractC55349x.f219015d);
        this.f219175h = bool;
        this.f219177j = interfaceC44145r;
    }

    /* compiled from: PrimitiveArrayDeserializers.java */
    @InterfaceC37005a
    /* renamed from: nj3.x$c */
    public static final class c extends AbstractC55349x<char[]> {
        private static final long serialVersionUID = 1;

        public c() {
            super(char[].class);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: A0, reason: merged with bridge method [inline-methods] */
        public char[] mo172384u0() {
            return new char[0];
        }

        @Override // ij3.AbstractC34822k
        /* renamed from: B0, reason: merged with bridge method [inline-methods] */
        public char[] deserialize(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            String strMo4132q0;
            if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_STRING)) {
                char[] cArrMo4134t0 = abstractC6657h.mo4134t0();
                int iMo4139y0 = abstractC6657h.mo4139y0();
                int iMo4136w0 = abstractC6657h.mo4136w0();
                char[] cArr = new char[iMo4136w0];
                System.arraycopy(cArrMo4134t0, iMo4139y0, cArr, 0, iMo4136w0);
                return cArr;
            }
            if (!abstractC6657h.mo28928f1()) {
                if (abstractC6657h.mo28923b1(EnumC6659j.VALUE_EMBEDDED_OBJECT)) {
                    Object objMo4107O = abstractC6657h.mo4107O();
                    if (objMo4107O == null) {
                        return null;
                    }
                    if (objMo4107O instanceof char[]) {
                        return (char[]) objMo4107O;
                    }
                    if (objMo4107O instanceof String) {
                        return ((String) objMo4107O).toCharArray();
                    }
                    if (objMo4107O instanceof byte[]) {
                        return C6651b.m28847a().m28831j((byte[]) objMo4107O, false).toCharArray();
                    }
                }
                return (char[]) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
            }
            StringBuilder sb4 = new StringBuilder(64);
            while (true) {
                EnumC6659j enumC6659jMo4128l1 = abstractC6657h.mo4128l1();
                if (enumC6659jMo4128l1 == EnumC6659j.END_ARRAY) {
                    return sb4.toString().toCharArray();
                }
                if (enumC6659jMo4128l1 == EnumC6659j.VALUE_STRING) {
                    strMo4132q0 = abstractC6657h.mo4132q0();
                } else if (enumC6659jMo4128l1 == EnumC6659j.VALUE_NULL) {
                    InterfaceC44145r interfaceC44145r = this.f219177j;
                    if (interfaceC44145r != null) {
                        interfaceC44145r.getNullValue(abstractC34818g);
                    } else {
                        m172150d0(abstractC34818g);
                        strMo4132q0 = "\u0000";
                    }
                } else {
                    strMo4132q0 = ((CharSequence) abstractC34818g.m103990i0(Character.TYPE, abstractC6657h)).toString();
                }
                if (strMo4132q0.length() != 1) {
                    abstractC34818g.m103947G0(this, "Cannot convert a JSON String of length %d into a char element of char array", Integer.valueOf(strMo4132q0.length()));
                }
                sb4.append(strMo4132q0.charAt(0));
            }
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: C0, reason: merged with bridge method [inline-methods] */
        public char[] mo172386x0(AbstractC6657h abstractC6657h, AbstractC34818g abstractC34818g) throws IOException {
            return (char[]) abstractC34818g.m103990i0(this.f219015d, abstractC6657h);
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: z0, reason: merged with bridge method [inline-methods] */
        public char[] mo172383t0(char[] cArr, char[] cArr2) {
            int length = cArr.length;
            int length2 = cArr2.length;
            char[] cArrCopyOf = Arrays.copyOf(cArr, length + length2);
            System.arraycopy(cArr2, 0, cArrCopyOf, length, length2);
            return cArrCopyOf;
        }

        @Override // nj3.AbstractC55349x
        /* renamed from: y0 */
        public AbstractC55349x<?> mo172387y0(InterfaceC44145r interfaceC44145r, Boolean bool) {
            return this;
        }
    }
}
