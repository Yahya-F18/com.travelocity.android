package androidx.work;

import android.util.Log;
import androidx.annotation.NonNull;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: Data.java */
/* renamed from: androidx.work.g */
/* loaded from: classes12.dex */
public final class C4902g {

    /* renamed from: b */
    public static final String f26860b = AbstractC4957v.m23600i("Data");

    /* renamed from: c */
    public static final C4902g f26861c = new a().m23396a();

    /* renamed from: a */
    public Map<String, Object> f26862a;

    /* compiled from: Data.java */
    /* renamed from: androidx.work.g$a */
    public static final class a {

        /* renamed from: a */
        public Map<String, Object> f26863a = new HashMap();

        @NonNull
        /* renamed from: a */
        public C4902g m23396a() throws Throwable {
            C4902g c4902g = new C4902g((Map<String, ?>) this.f26863a);
            C4902g.m23391l(c4902g);
            return c4902g;
        }

        @NonNull
        /* renamed from: b */
        public a m23397b(@NonNull String str, Object obj) {
            if (obj == null) {
                this.f26863a.put(str, null);
                return this;
            }
            Class<?> cls = obj.getClass();
            if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
                this.f26863a.put(str, obj);
                return this;
            }
            if (cls == boolean[].class) {
                this.f26863a.put(str, C4902g.m23384a((boolean[]) obj));
                return this;
            }
            if (cls == byte[].class) {
                this.f26863a.put(str, C4902g.m23385b((byte[]) obj));
                return this;
            }
            if (cls == int[].class) {
                this.f26863a.put(str, C4902g.m23388e((int[]) obj));
                return this;
            }
            if (cls == long[].class) {
                this.f26863a.put(str, C4902g.m23389f((long[]) obj));
                return this;
            }
            if (cls == float[].class) {
                this.f26863a.put(str, C4902g.m23387d((float[]) obj));
                return this;
            }
            if (cls == double[].class) {
                this.f26863a.put(str, C4902g.m23386c((double[]) obj));
                return this;
            }
            throw new IllegalArgumentException("Key " + str + " has invalid type " + cls);
        }

        @NonNull
        /* renamed from: c */
        public a m23398c(@NonNull Map<String, Object> map) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                m23397b(entry.getKey(), entry.getValue());
            }
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m23399d(@NonNull String str, boolean z14) {
            this.f26863a.put(str, Boolean.valueOf(z14));
            return this;
        }

        @NonNull
        /* renamed from: e */
        public a m23400e(@NonNull String str, String str2) {
            this.f26863a.put(str, str2);
            return this;
        }
    }

    public C4902g() {
    }

    @NonNull
    /* renamed from: a */
    public static Boolean[] m23384a(@NonNull boolean[] zArr) {
        Boolean[] boolArr = new Boolean[zArr.length];
        for (int i14 = 0; i14 < zArr.length; i14++) {
            boolArr[i14] = Boolean.valueOf(zArr[i14]);
        }
        return boolArr;
    }

    @NonNull
    /* renamed from: b */
    public static Byte[] m23385b(@NonNull byte[] bArr) {
        Byte[] bArr2 = new Byte[bArr.length];
        for (int i14 = 0; i14 < bArr.length; i14++) {
            bArr2[i14] = Byte.valueOf(bArr[i14]);
        }
        return bArr2;
    }

    @NonNull
    /* renamed from: c */
    public static Double[] m23386c(@NonNull double[] dArr) {
        Double[] dArr2 = new Double[dArr.length];
        for (int i14 = 0; i14 < dArr.length; i14++) {
            dArr2[i14] = Double.valueOf(dArr[i14]);
        }
        return dArr2;
    }

    @NonNull
    /* renamed from: d */
    public static Float[] m23387d(@NonNull float[] fArr) {
        Float[] fArr2 = new Float[fArr.length];
        for (int i14 = 0; i14 < fArr.length; i14++) {
            fArr2[i14] = Float.valueOf(fArr[i14]);
        }
        return fArr2;
    }

    @NonNull
    /* renamed from: e */
    public static Integer[] m23388e(@NonNull int[] iArr) {
        Integer[] numArr = new Integer[iArr.length];
        for (int i14 = 0; i14 < iArr.length; i14++) {
            numArr[i14] = Integer.valueOf(iArr[i14]);
        }
        return numArr;
    }

    @NonNull
    /* renamed from: f */
    public static Long[] m23389f(@NonNull long[] jArr) {
        Long[] lArr = new Long[jArr.length];
        for (int i14 = 0; i14 < jArr.length; i14++) {
            lArr[i14] = Long.valueOf(jArr[i14]);
        }
        return lArr;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0066 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @androidx.annotation.NonNull
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static androidx.work.C4902g m23390g(@androidx.annotation.NonNull byte[] r7) throws java.lang.Throwable {
        /*
            java.lang.String r0 = "Error in Data#fromByteArray: "
            int r1 = r7.length
            r2 = 10240(0x2800, float:1.4349E-41)
            if (r1 > r2) goto L7b
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream
            r2.<init>(r7)
            r7 = 0
            java.io.ObjectInputStream r3 = new java.io.ObjectInputStream     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L48
            r3.<init>(r2)     // Catch: java.lang.Throwable -> L44 java.lang.Throwable -> L48
            int r7 = r3.readInt()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L2d
        L1b:
            if (r7 <= 0) goto L2f
            java.lang.String r4 = r3.readUTF()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L2d
            java.lang.Object r5 = r3.readObject()     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L2d
            r1.put(r4, r5)     // Catch: java.lang.Throwable -> L2b java.lang.Throwable -> L2d
            int r7 = r7 + (-1)
            goto L1b
        L2b:
            r7 = move-exception
            goto L64
        L2d:
            r7 = move-exception
            goto L4c
        L2f:
            r3.close()     // Catch: java.io.IOException -> L33
            goto L39
        L33:
            r7 = move-exception
            java.lang.String r3 = androidx.work.C4902g.f26860b
            android.util.Log.e(r3, r0, r7)
        L39:
            r2.close()     // Catch: java.io.IOException -> L3d
            goto L5e
        L3d:
            r7 = move-exception
            java.lang.String r2 = androidx.work.C4902g.f26860b
            android.util.Log.e(r2, r0, r7)
            goto L5e
        L44:
            r1 = move-exception
            r3 = r7
            r7 = r1
            goto L64
        L48:
            r3 = move-exception
            r6 = r3
            r3 = r7
            r7 = r6
        L4c:
            java.lang.String r4 = androidx.work.C4902g.f26860b     // Catch: java.lang.Throwable -> L2b
            android.util.Log.e(r4, r0, r7)     // Catch: java.lang.Throwable -> L2b
            if (r3 == 0) goto L39
            r3.close()     // Catch: java.io.IOException -> L57
            goto L39
        L57:
            r7 = move-exception
            java.lang.String r3 = androidx.work.C4902g.f26860b
            android.util.Log.e(r3, r0, r7)
            goto L39
        L5e:
            androidx.work.g r7 = new androidx.work.g
            r7.<init>(r1)
            return r7
        L64:
            if (r3 == 0) goto L70
            r3.close()     // Catch: java.io.IOException -> L6a
            goto L70
        L6a:
            r1 = move-exception
            java.lang.String r3 = androidx.work.C4902g.f26860b
            android.util.Log.e(r3, r0, r1)
        L70:
            r2.close()     // Catch: java.io.IOException -> L74
            goto L7a
        L74:
            r1 = move-exception
            java.lang.String r2 = androidx.work.C4902g.f26860b
            android.util.Log.e(r2, r0, r1)
        L7a:
            throw r7
        L7b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "Data cannot occupy more than 10240 bytes when serialized"
            r7.<init>(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.work.C4902g.m23390g(byte[]):androidx.work.g");
    }

    @NonNull
    /* renamed from: l */
    public static byte[] m23391l(@NonNull C4902g c4902g) throws Throwable {
        ObjectOutputStream objectOutputStream;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ObjectOutputStream objectOutputStream2 = null;
        try {
            try {
                objectOutputStream = new ObjectOutputStream(byteArrayOutputStream);
            } catch (Throwable th4) {
                th = th4;
            }
        } catch (IOException e14) {
            e = e14;
        }
        try {
            objectOutputStream.writeInt(c4902g.m23395k());
            for (Map.Entry<String, Object> entry : c4902g.f26862a.entrySet()) {
                objectOutputStream.writeUTF(entry.getKey());
                objectOutputStream.writeObject(entry.getValue());
            }
            try {
                objectOutputStream.close();
            } catch (IOException e15) {
                Log.e(f26860b, "Error in Data#toByteArray: ", e15);
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e16) {
                Log.e(f26860b, "Error in Data#toByteArray: ", e16);
            }
            if (byteArrayOutputStream.size() <= 10240) {
                return byteArrayOutputStream.toByteArray();
            }
            throw new IllegalStateException("Data cannot occupy more than 10240 bytes when serialized");
        } catch (IOException e17) {
            e = e17;
            objectOutputStream2 = objectOutputStream;
            Log.e(f26860b, "Error in Data#toByteArray: ", e);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e18) {
                    Log.e(f26860b, "Error in Data#toByteArray: ", e18);
                }
            }
            try {
                byteArrayOutputStream.close();
            } catch (IOException e19) {
                Log.e(f26860b, "Error in Data#toByteArray: ", e19);
            }
            return byteArray;
        } catch (Throwable th5) {
            th = th5;
            objectOutputStream2 = objectOutputStream;
            if (objectOutputStream2 != null) {
                try {
                    objectOutputStream2.close();
                } catch (IOException e24) {
                    Log.e(f26860b, "Error in Data#toByteArray: ", e24);
                }
            }
            try {
                byteArrayOutputStream.close();
                throw th;
            } catch (IOException e25) {
                Log.e(f26860b, "Error in Data#toByteArray: ", e25);
                throw th;
            }
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4902g.class != obj.getClass()) {
            return false;
        }
        C4902g c4902g = (C4902g) obj;
        Set<String> setKeySet = this.f26862a.keySet();
        if (!setKeySet.equals(c4902g.f26862a.keySet())) {
            return false;
        }
        for (String str : setKeySet) {
            Object obj2 = this.f26862a.get(str);
            Object obj3 = c4902g.f26862a.get(str);
            if (!((obj2 == null || obj3 == null) ? obj2 == obj3 : ((obj2 instanceof Object[]) && (obj3 instanceof Object[])) ? Arrays.deepEquals((Object[]) obj2, (Object[]) obj3) : obj2.equals(obj3))) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: h */
    public boolean m23392h(@NonNull String str, boolean z14) {
        Object obj = this.f26862a.get(str);
        return obj instanceof Boolean ? ((Boolean) obj).booleanValue() : z14;
    }

    public int hashCode() {
        return this.f26862a.hashCode() * 31;
    }

    @NonNull
    /* renamed from: i */
    public Map<String, Object> m23393i() {
        return Collections.unmodifiableMap(this.f26862a);
    }

    /* renamed from: j */
    public String m23394j(@NonNull String str) {
        Object obj = this.f26862a.get(str);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    /* renamed from: k */
    public int m23395k() {
        return this.f26862a.size();
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder("Data {");
        if (!this.f26862a.isEmpty()) {
            for (String str : this.f26862a.keySet()) {
                sb4.append(str);
                sb4.append(" : ");
                Object obj = this.f26862a.get(str);
                if (obj instanceof Object[]) {
                    sb4.append(Arrays.toString((Object[]) obj));
                } else {
                    sb4.append(obj);
                }
                sb4.append(", ");
            }
        }
        sb4.append("}");
        return sb4.toString();
    }

    public C4902g(@NonNull C4902g c4902g) {
        this.f26862a = new HashMap(c4902g.f26862a);
    }

    public C4902g(@NonNull Map<String, ?> map) {
        this.f26862a = new HashMap(map);
    }
}
