package net.danlew.android.joda;

import android.content.Context;
import java.io.DataInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import net.danlew.android.joda.C54991R;
import org.joda.time.DateTimeZone;
import org.joda.time.p490tz.Provider;
import vw3.C78492b;

/* compiled from: ResourceZoneInfoProvider.java */
/* renamed from: net.danlew.android.joda.a */
/* loaded from: classes11.dex */
public class C54992a implements Provider {

    /* renamed from: a */
    public Context f217559a;

    /* renamed from: b */
    public final Map<String, Object> f217560b;

    public C54992a(Context context) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("Context must not be null");
        }
        this.f217559a = context.getApplicationContext();
        this.f217560b = m171158b(m171161c("ZoneInfoMap"));
    }

    /* renamed from: b */
    public static Map<String, Object> m171158b(InputStream inputStream) throws IOException {
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        DataInputStream dataInputStream = new DataInputStream(inputStream);
        try {
            m171159d(dataInputStream, concurrentHashMap);
            concurrentHashMap.put("UTC", new SoftReference(DateTimeZone.UTC));
            return concurrentHashMap;
        } finally {
            try {
                dataInputStream.close();
            } catch (IOException unused) {
            }
        }
    }

    /* renamed from: d */
    public static void m171159d(DataInputStream dataInputStream, Map<String, Object> map) throws IOException {
        int unsignedShort = dataInputStream.readUnsignedShort();
        String[] strArr = new String[unsignedShort];
        for (int i14 = 0; i14 < unsignedShort; i14++) {
            strArr[i14] = dataInputStream.readUTF().intern();
        }
        int unsignedShort2 = dataInputStream.readUnsignedShort();
        for (int i15 = 0; i15 < unsignedShort2; i15++) {
            try {
                map.put(strArr[dataInputStream.readUnsignedShort()], strArr[dataInputStream.readUnsignedShort()]);
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IOException("Corrupt zone info map");
            }
        }
    }

    /* JADX WARN: Not initialized variable reg: 1, insn: 0x001a: MOVE (r0 I:??[OBJECT, ARRAY]) = (r1 I:??[OBJECT, ARRAY]) (LINE:27), block:B:9:0x001a */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.joda.time.DateTimeZone m171160a(java.lang.String r6) throws java.lang.Throwable {
        /*
            r5 = this;
            r0 = 0
            java.io.InputStream r1 = r5.m171161c(r6)     // Catch: java.lang.Throwable -> L1e java.io.IOException -> L20
            org.joda.time.DateTimeZone r2 = org.joda.time.p490tz.DateTimeZoneBuilder.readFrom(r1, r6)     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            java.util.Map<java.lang.String, java.lang.Object> r3 = r5.f217560b     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            java.lang.ref.SoftReference r4 = new java.lang.ref.SoftReference     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            r4.<init>(r2)     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            r3.put(r6, r4)     // Catch: java.lang.Throwable -> L19 java.io.IOException -> L1c
            if (r1 == 0) goto L18
            r1.close()     // Catch: java.io.IOException -> L18
        L18:
            return r2
        L19:
            r5 = move-exception
            r0 = r1
            goto L30
        L1c:
            r2 = move-exception
            goto L22
        L1e:
            r5 = move-exception
            goto L30
        L20:
            r2 = move-exception
            r1 = r0
        L22:
            r5.m171162e(r2)     // Catch: java.lang.Throwable -> L19
            java.util.Map<java.lang.String, java.lang.Object> r5 = r5.f217560b     // Catch: java.lang.Throwable -> L19
            r5.remove(r6)     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L2f
            r1.close()     // Catch: java.io.IOException -> L2f
        L2f:
            return r0
        L30:
            if (r0 == 0) goto L35
            r0.close()     // Catch: java.io.IOException -> L35
        L35:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: net.danlew.android.joda.C54992a.m171160a(java.lang.String):org.joda.time.DateTimeZone");
    }

    /* renamed from: c */
    public final InputStream m171161c(String str) throws IllegalAccessException, IOException, IllegalArgumentException {
        if (this.f217559a == null) {
            throw new RuntimeException("Need to call JodaTimeAndroid.init() before using joda-time-android");
        }
        String strM246419c = C78492b.m246419c(str);
        int iM246418b = C78492b.m246418b(C54991R.raw.class, strM246419c);
        if (iM246418b != 0) {
            return this.f217559a.getResources().openRawResource(iM246418b);
        }
        throw new IOException("Resource not found: \"" + str + "\" (resName: \"" + strM246419c + "\")");
    }

    /* renamed from: e */
    public void m171162e(Exception exc) {
        exc.printStackTrace();
    }

    @Override // org.joda.time.p490tz.Provider
    public Set<String> getAvailableIDs() {
        return new TreeSet(this.f217560b.keySet());
    }

    @Override // org.joda.time.p490tz.Provider
    public DateTimeZone getZone(String str) {
        Object obj;
        if (str == null || (obj = this.f217560b.get(str)) == null) {
            return null;
        }
        if (str.equals(obj)) {
            return m171160a(str);
        }
        if (!(obj instanceof SoftReference)) {
            return getZone((String) obj);
        }
        DateTimeZone dateTimeZone = (DateTimeZone) ((SoftReference) obj).get();
        return dateTimeZone != null ? dateTimeZone : m171160a(str);
    }
}
