package p598s7;

import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.BitSet;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

/* compiled from: ProfileTranscoder.java */
/* renamed from: s7.i */
/* loaded from: classes12.dex */
public class C68006i {

    /* renamed from: a */
    public static final byte[] f271955a = {112, 114, 111, 0};

    /* renamed from: b */
    public static final byte[] f271956b = {112, 114, 109, 0};

    /* renamed from: A */
    public static void m213430A(@NonNull byte[] bArr, int i14, int i15, @NonNull C67999b c67999b) {
        int iM213459m = m213459m(i14, i15, c67999b.f271938g);
        int i16 = iM213459m / 8;
        bArr[i16] = (byte) ((1 << (iM213459m % 8)) | bArr[i16]);
    }

    /* renamed from: B */
    public static void m213431B(@NonNull InputStream inputStream) throws IOException {
        C68000c.m213417h(inputStream);
        int iM213419j = C68000c.m213419j(inputStream);
        if (iM213419j == 6 || iM213419j == 7) {
            return;
        }
        while (iM213419j > 0) {
            C68000c.m213419j(inputStream);
            for (int iM213419j2 = C68000c.m213419j(inputStream); iM213419j2 > 0; iM213419j2--) {
                C68000c.m213417h(inputStream);
            }
            iM213419j--;
        }
    }

    /* renamed from: C */
    public static boolean m213432C(@NonNull OutputStream outputStream, @NonNull byte[] bArr, @NonNull C67999b[] c67999bArr) throws IOException {
        if (Arrays.equals(bArr, C68007j.f271957a)) {
            m213445P(outputStream, c67999bArr);
            return true;
        }
        if (Arrays.equals(bArr, C68007j.f271958b)) {
            m213444O(outputStream, c67999bArr);
            return true;
        }
        if (Arrays.equals(bArr, C68007j.f271960d)) {
            m213442M(outputStream, c67999bArr);
            return true;
        }
        if (Arrays.equals(bArr, C68007j.f271959c)) {
            m213443N(outputStream, c67999bArr);
            return true;
        }
        if (!Arrays.equals(bArr, C68007j.f271961e)) {
            return false;
        }
        m213441L(outputStream, c67999bArr);
        return true;
    }

    /* renamed from: D */
    public static void m213433D(@NonNull OutputStream outputStream, @NonNull C67999b c67999b) throws IOException {
        int[] iArr = c67999b.f271939h;
        int length = iArr.length;
        int i14 = 0;
        int i15 = 0;
        while (i14 < length) {
            int i16 = iArr[i14];
            C68000c.m213425p(outputStream, i16 - i15);
            i14++;
            i15 = i16;
        }
    }

    /* renamed from: E */
    public static C68008k m213434E(@NonNull C67999b[] c67999bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            C68000c.m213425p(byteArrayOutputStream, c67999bArr.length);
            int i14 = 2;
            for (C67999b c67999b : c67999bArr) {
                C68000c.m213426q(byteArrayOutputStream, c67999b.f271934c);
                C68000c.m213426q(byteArrayOutputStream, c67999b.f271935d);
                C68000c.m213426q(byteArrayOutputStream, c67999b.f271938g);
                String strM213456j = m213456j(c67999b.f271932a, c67999b.f271933b, C68007j.f271957a);
                int iM213420k = C68000c.m213420k(strM213456j);
                C68000c.m213425p(byteArrayOutputStream, iM213420k);
                i14 = i14 + 14 + iM213420k;
                C68000c.m213423n(byteArrayOutputStream, strM213456j);
            }
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            if (i14 == byteArray.length) {
                C68008k c68008k = new C68008k(EnumC68001d.DEX_FILES, i14, byteArray, false);
                byteArrayOutputStream.close();
                return c68008k;
            }
            throw C68000c.m213412c("Expected size " + i14 + ", does not match actual size " + byteArray.length);
        } catch (Throwable th4) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* renamed from: F */
    public static void m213435F(@NonNull OutputStream outputStream, byte[] bArr) throws IOException {
        outputStream.write(f271955a);
        outputStream.write(bArr);
    }

    /* renamed from: G */
    public static void m213436G(@NonNull OutputStream outputStream, @NonNull C67999b c67999b) throws IOException {
        m213440K(outputStream, c67999b);
        m213433D(outputStream, c67999b);
        m213438I(outputStream, c67999b);
    }

    /* renamed from: H */
    public static void m213437H(@NonNull OutputStream outputStream, @NonNull C67999b c67999b, @NonNull String str) throws IOException {
        C68000c.m213425p(outputStream, C68000c.m213420k(str));
        C68000c.m213425p(outputStream, c67999b.f271936e);
        C68000c.m213426q(outputStream, c67999b.f271937f);
        C68000c.m213426q(outputStream, c67999b.f271934c);
        C68000c.m213426q(outputStream, c67999b.f271938g);
        C68000c.m213423n(outputStream, str);
    }

    /* renamed from: I */
    public static void m213438I(@NonNull OutputStream outputStream, @NonNull C67999b c67999b) throws IOException {
        byte[] bArr = new byte[m213457k(c67999b.f271938g)];
        for (Map.Entry<Integer, Integer> entry : c67999b.f271940i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            if ((iIntValue2 & 2) != 0) {
                m213430A(bArr, 2, iIntValue, c67999b);
            }
            if ((iIntValue2 & 4) != 0) {
                m213430A(bArr, 4, iIntValue, c67999b);
            }
        }
        outputStream.write(bArr);
    }

    /* renamed from: J */
    public static void m213439J(@NonNull OutputStream outputStream, int i14, @NonNull C67999b c67999b) throws IOException {
        byte[] bArr = new byte[m213458l(i14, c67999b.f271938g)];
        for (Map.Entry<Integer, Integer> entry : c67999b.f271940i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            int i15 = 0;
            for (int i16 = 1; i16 <= 4; i16 <<= 1) {
                if (i16 != 1 && (i16 & i14) != 0) {
                    if ((i16 & iIntValue2) == i16) {
                        int i17 = (c67999b.f271938g * i15) + iIntValue;
                        int i18 = i17 / 8;
                        bArr[i18] = (byte) ((1 << (i17 % 8)) | bArr[i18]);
                    }
                    i15++;
                }
            }
        }
        outputStream.write(bArr);
    }

    /* renamed from: K */
    public static void m213440K(@NonNull OutputStream outputStream, @NonNull C67999b c67999b) throws IOException {
        int i14 = 0;
        for (Map.Entry<Integer, Integer> entry : c67999b.f271940i.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            if ((entry.getValue().intValue() & 1) != 0) {
                C68000c.m213425p(outputStream, iIntValue - i14);
                C68000c.m213425p(outputStream, 0);
                i14 = iIntValue;
            }
        }
    }

    /* renamed from: L */
    public static void m213441L(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        C68000c.m213425p(outputStream, c67999bArr.length);
        for (C67999b c67999b : c67999bArr) {
            String strM213456j = m213456j(c67999b.f271932a, c67999b.f271933b, C68007j.f271961e);
            C68000c.m213425p(outputStream, C68000c.m213420k(strM213456j));
            C68000c.m213425p(outputStream, c67999b.f271940i.size());
            C68000c.m213425p(outputStream, c67999b.f271939h.length);
            C68000c.m213426q(outputStream, c67999b.f271934c);
            C68000c.m213423n(outputStream, strM213456j);
            Iterator<Integer> it = c67999b.f271940i.keySet().iterator();
            while (it.hasNext()) {
                C68000c.m213425p(outputStream, it.next().intValue());
            }
            for (int i14 : c67999b.f271939h) {
                C68000c.m213425p(outputStream, i14);
            }
        }
    }

    /* renamed from: M */
    public static void m213442M(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        C68000c.m213427r(outputStream, c67999bArr.length);
        for (C67999b c67999b : c67999bArr) {
            int size = c67999b.f271940i.size() * 4;
            String strM213456j = m213456j(c67999b.f271932a, c67999b.f271933b, C68007j.f271960d);
            C68000c.m213425p(outputStream, C68000c.m213420k(strM213456j));
            C68000c.m213425p(outputStream, c67999b.f271939h.length);
            C68000c.m213426q(outputStream, size);
            C68000c.m213426q(outputStream, c67999b.f271934c);
            C68000c.m213423n(outputStream, strM213456j);
            Iterator<Integer> it = c67999b.f271940i.keySet().iterator();
            while (it.hasNext()) {
                C68000c.m213425p(outputStream, it.next().intValue());
                C68000c.m213425p(outputStream, 0);
            }
            for (int i14 : c67999b.f271939h) {
                C68000c.m213425p(outputStream, i14);
            }
        }
    }

    /* renamed from: N */
    public static void m213443N(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        byte[] bArrM213448b = m213448b(c67999bArr, C68007j.f271959c);
        C68000c.m213427r(outputStream, c67999bArr.length);
        C68000c.m213422m(outputStream, bArrM213448b);
    }

    /* renamed from: O */
    public static void m213444O(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        byte[] bArrM213448b = m213448b(c67999bArr, C68007j.f271958b);
        C68000c.m213427r(outputStream, c67999bArr.length);
        C68000c.m213422m(outputStream, bArrM213448b);
    }

    /* renamed from: P */
    public static void m213445P(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        m213446Q(outputStream, c67999bArr);
    }

    /* renamed from: Q */
    public static void m213446Q(@NonNull OutputStream outputStream, @NonNull C67999b[] c67999bArr) throws IOException {
        int length;
        ArrayList arrayList = new ArrayList(3);
        ArrayList arrayList2 = new ArrayList(3);
        arrayList.add(m213434E(c67999bArr));
        arrayList.add(m213449c(c67999bArr));
        arrayList.add(m213450d(c67999bArr));
        long length2 = C68007j.f271957a.length + f271955a.length + 4 + (arrayList.size() * 16);
        C68000c.m213426q(outputStream, arrayList.size());
        for (int i14 = 0; i14 < arrayList.size(); i14++) {
            C68008k c68008k = (C68008k) arrayList.get(i14);
            C68000c.m213426q(outputStream, c68008k.f271964a.m213429b());
            C68000c.m213426q(outputStream, length2);
            if (c68008k.f271967d) {
                byte[] bArr = c68008k.f271966c;
                long length3 = bArr.length;
                byte[] bArrM213411b = C68000c.m213411b(bArr);
                arrayList2.add(bArrM213411b);
                C68000c.m213426q(outputStream, bArrM213411b.length);
                C68000c.m213426q(outputStream, length3);
                length = bArrM213411b.length;
            } else {
                arrayList2.add(c68008k.f271966c);
                C68000c.m213426q(outputStream, c68008k.f271966c.length);
                C68000c.m213426q(outputStream, 0L);
                length = c68008k.f271966c.length;
            }
            length2 += length;
        }
        for (int i15 = 0; i15 < arrayList2.size(); i15++) {
            outputStream.write((byte[]) arrayList2.get(i15));
        }
    }

    /* renamed from: a */
    public static int m213447a(@NonNull C67999b c67999b) {
        Iterator<Map.Entry<Integer, Integer>> it = c67999b.f271940i.entrySet().iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue |= it.next().getValue().intValue();
        }
        return iIntValue;
    }

    @NonNull
    /* renamed from: b */
    public static byte[] m213448b(@NonNull C67999b[] c67999bArr, @NonNull byte[] bArr) throws IOException {
        int i14 = 0;
        int iM213420k = 0;
        for (C67999b c67999b : c67999bArr) {
            iM213420k += C68000c.m213420k(m213456j(c67999b.f271932a, c67999b.f271933b, bArr)) + 16 + (c67999b.f271936e * 2) + c67999b.f271937f + m213457k(c67999b.f271938g);
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(iM213420k);
        if (Arrays.equals(bArr, C68007j.f271959c)) {
            int length = c67999bArr.length;
            while (i14 < length) {
                C67999b c67999b2 = c67999bArr[i14];
                m213437H(byteArrayOutputStream, c67999b2, m213456j(c67999b2.f271932a, c67999b2.f271933b, bArr));
                m213436G(byteArrayOutputStream, c67999b2);
                i14++;
            }
        } else {
            for (C67999b c67999b3 : c67999bArr) {
                m213437H(byteArrayOutputStream, c67999b3, m213456j(c67999b3.f271932a, c67999b3.f271933b, bArr));
            }
            int length2 = c67999bArr.length;
            while (i14 < length2) {
                m213436G(byteArrayOutputStream, c67999bArr[i14]);
                i14++;
            }
        }
        if (byteArrayOutputStream.size() == iM213420k) {
            return byteArrayOutputStream.toByteArray();
        }
        throw C68000c.m213412c("The bytes saved do not match expectation. actual=" + byteArrayOutputStream.size() + " expected=" + iM213420k);
    }

    /* renamed from: c */
    public static C68008k m213449c(@NonNull C67999b[] c67999bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i14 = 0;
        for (int i15 = 0; i15 < c67999bArr.length; i15++) {
            try {
                C67999b c67999b = c67999bArr[i15];
                C68000c.m213425p(byteArrayOutputStream, i15);
                C68000c.m213425p(byteArrayOutputStream, c67999b.f271936e);
                i14 = i14 + 4 + (c67999b.f271936e * 2);
                m213433D(byteArrayOutputStream, c67999b);
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i14 == byteArray.length) {
            C68008k c68008k = new C68008k(EnumC68001d.CLASSES, i14, byteArray, true);
            byteArrayOutputStream.close();
            return c68008k;
        }
        throw C68000c.m213412c("Expected size " + i14 + ", does not match actual size " + byteArray.length);
    }

    /* renamed from: d */
    public static C68008k m213450d(@NonNull C67999b[] c67999bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int i14 = 0;
        for (int i15 = 0; i15 < c67999bArr.length; i15++) {
            try {
                C67999b c67999b = c67999bArr[i15];
                int iM213447a = m213447a(c67999b);
                byte[] bArrM213451e = m213451e(iM213447a, c67999b);
                byte[] bArrM213452f = m213452f(c67999b);
                C68000c.m213425p(byteArrayOutputStream, i15);
                int length = bArrM213451e.length + 2 + bArrM213452f.length;
                C68000c.m213426q(byteArrayOutputStream, length);
                C68000c.m213425p(byteArrayOutputStream, iM213447a);
                byteArrayOutputStream.write(bArrM213451e);
                byteArrayOutputStream.write(bArrM213452f);
                i14 = i14 + 6 + length;
            } catch (Throwable th4) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th5) {
                    th4.addSuppressed(th5);
                }
                throw th4;
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        if (i14 == byteArray.length) {
            C68008k c68008k = new C68008k(EnumC68001d.METHODS, i14, byteArray, true);
            byteArrayOutputStream.close();
            return c68008k;
        }
        throw C68000c.m213412c("Expected size " + i14 + ", does not match actual size " + byteArray.length);
    }

    /* renamed from: e */
    public static byte[] m213451e(int i14, @NonNull C67999b c67999b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m213439J(byteArrayOutputStream, i14, c67999b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th4) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    /* renamed from: f */
    public static byte[] m213452f(@NonNull C67999b c67999b) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        try {
            m213440K(byteArrayOutputStream, c67999b);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            byteArrayOutputStream.close();
            return byteArray;
        } catch (Throwable th4) {
            try {
                byteArrayOutputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @NonNull
    /* renamed from: g */
    public static String m213453g(@NonNull String str, @NonNull String str2) {
        return "!".equals(str2) ? str.replace(":", "!") : ":".equals(str2) ? str.replace("!", ":") : str;
    }

    @NonNull
    /* renamed from: h */
    public static String m213454h(@NonNull String str) {
        int iIndexOf = str.indexOf("!");
        if (iIndexOf < 0) {
            iIndexOf = str.indexOf(":");
        }
        return iIndexOf > 0 ? str.substring(iIndexOf + 1) : str;
    }

    /* renamed from: i */
    public static C67999b m213455i(@NonNull C67999b[] c67999bArr, @NonNull String str) {
        if (c67999bArr.length <= 0) {
            return null;
        }
        String strM213454h = m213454h(str);
        for (int i14 = 0; i14 < c67999bArr.length; i14++) {
            if (c67999bArr[i14].f271933b.equals(strM213454h)) {
                return c67999bArr[i14];
            }
        }
        return null;
    }

    @NonNull
    /* renamed from: j */
    public static String m213456j(@NonNull String str, @NonNull String str2, @NonNull byte[] bArr) {
        String strM213473a = C68007j.m213473a(bArr);
        if (str.length() <= 0) {
            return m213453g(str2, strM213473a);
        }
        if (str2.equals("classes.dex")) {
            return str;
        }
        if (str2.contains("!") || str2.contains(":")) {
            return m213453g(str2, strM213473a);
        }
        if (str2.endsWith(".apk")) {
            return str2;
        }
        return str + C68007j.m213473a(bArr) + str2;
    }

    /* renamed from: k */
    public static int m213457k(int i14) {
        return m213472z(i14 * 2) / 8;
    }

    /* renamed from: l */
    public static int m213458l(int i14, int i15) {
        return m213472z(Integer.bitCount(i14 & (-2)) * i15) / 8;
    }

    /* renamed from: m */
    public static int m213459m(int i14, int i15, int i16) {
        if (i14 == 1) {
            throw C68000c.m213412c("HOT methods are not stored in the bitmap");
        }
        if (i14 == 2) {
            return i15;
        }
        if (i14 == 4) {
            return i15 + i16;
        }
        throw C68000c.m213412c("Unexpected flag: " + i14);
    }

    /* renamed from: n */
    public static int[] m213460n(@NonNull InputStream inputStream, int i14) throws IOException {
        int[] iArr = new int[i14];
        int iM213417h = 0;
        for (int i15 = 0; i15 < i14; i15++) {
            iM213417h += C68000c.m213417h(inputStream);
            iArr[i15] = iM213417h;
        }
        return iArr;
    }

    /* renamed from: o */
    public static int m213461o(@NonNull BitSet bitSet, int i14, int i15) {
        int i16 = bitSet.get(m213459m(2, i14, i15)) ? 2 : 0;
        return bitSet.get(m213459m(4, i14, i15)) ? i16 | 4 : i16;
    }

    /* renamed from: p */
    public static byte[] m213462p(@NonNull InputStream inputStream, @NonNull byte[] bArr) throws IOException {
        if (Arrays.equals(bArr, C68000c.m213413d(inputStream, bArr.length))) {
            return C68000c.m213413d(inputStream, C68007j.f271958b.length);
        }
        throw C68000c.m213412c("Invalid magic");
    }

    /* renamed from: q */
    public static void m213463q(@NonNull InputStream inputStream, @NonNull C67999b c67999b) throws IOException {
        int iAvailable = inputStream.available() - c67999b.f271937f;
        int iM213417h = 0;
        while (inputStream.available() > iAvailable) {
            iM213417h += C68000c.m213417h(inputStream);
            c67999b.f271940i.put(Integer.valueOf(iM213417h), 1);
            for (int iM213417h2 = C68000c.m213417h(inputStream); iM213417h2 > 0; iM213417h2--) {
                m213431B(inputStream);
            }
        }
        if (inputStream.available() != iAvailable) {
            throw C68000c.m213412c("Read too much data during profile line parse");
        }
    }

    @NonNull
    /* renamed from: r */
    public static C67999b[] m213464r(@NonNull InputStream inputStream, @NonNull byte[] bArr, @NonNull byte[] bArr2, C67999b[] c67999bArr) throws IOException {
        if (Arrays.equals(bArr, C68007j.f271962f)) {
            if (Arrays.equals(C68007j.f271957a, bArr2)) {
                throw C68000c.m213412c("Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher");
            }
            return m213465s(inputStream, bArr, c67999bArr);
        }
        if (Arrays.equals(bArr, C68007j.f271963g)) {
            return m213467u(inputStream, bArr2, c67999bArr);
        }
        throw C68000c.m213412c("Unsupported meta version");
    }

    @NonNull
    /* renamed from: s */
    public static C67999b[] m213465s(@NonNull InputStream inputStream, @NonNull byte[] bArr, C67999b[] c67999bArr) throws IOException {
        if (!Arrays.equals(bArr, C68007j.f271962f)) {
            throw C68000c.m213412c("Unsupported meta version");
        }
        int iM213419j = C68000c.m213419j(inputStream);
        byte[] bArrM213414e = C68000c.m213414e(inputStream, (int) C68000c.m213418i(inputStream), (int) C68000c.m213418i(inputStream));
        if (inputStream.read() > 0) {
            throw C68000c.m213412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM213414e);
        try {
            C67999b[] c67999bArrM213466t = m213466t(byteArrayInputStream, iM213419j, c67999bArr);
            byteArrayInputStream.close();
            return c67999bArrM213466t;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @NonNull
    /* renamed from: t */
    public static C67999b[] m213466t(@NonNull InputStream inputStream, int i14, C67999b[] c67999bArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C67999b[0];
        }
        if (i14 != c67999bArr.length) {
            throw C68000c.m213412c("Mismatched number of dex files found in metadata");
        }
        String[] strArr = new String[i14];
        int[] iArr = new int[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            int iM213417h = C68000c.m213417h(inputStream);
            iArr[i15] = C68000c.m213417h(inputStream);
            strArr[i15] = C68000c.m213415f(inputStream, iM213417h);
        }
        for (int i16 = 0; i16 < i14; i16++) {
            C67999b c67999b = c67999bArr[i16];
            if (!c67999b.f271933b.equals(strArr[i16])) {
                throw C68000c.m213412c("Order of dexfiles in metadata did not match baseline");
            }
            int i17 = iArr[i16];
            c67999b.f271936e = i17;
            c67999b.f271939h = m213460n(inputStream, i17);
        }
        return c67999bArr;
    }

    @NonNull
    /* renamed from: u */
    public static C67999b[] m213467u(@NonNull InputStream inputStream, @NonNull byte[] bArr, C67999b[] c67999bArr) throws IOException {
        int iM213417h = C68000c.m213417h(inputStream);
        byte[] bArrM213414e = C68000c.m213414e(inputStream, (int) C68000c.m213418i(inputStream), (int) C68000c.m213418i(inputStream));
        if (inputStream.read() > 0) {
            throw C68000c.m213412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM213414e);
        try {
            C67999b[] c67999bArrM213468v = m213468v(byteArrayInputStream, bArr, iM213417h, c67999bArr);
            byteArrayInputStream.close();
            return c67999bArrM213468v;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @NonNull
    /* renamed from: v */
    public static C67999b[] m213468v(@NonNull InputStream inputStream, @NonNull byte[] bArr, int i14, C67999b[] c67999bArr) throws IOException {
        if (inputStream.available() == 0) {
            return new C67999b[0];
        }
        if (i14 != c67999bArr.length) {
            throw C68000c.m213412c("Mismatched number of dex files found in metadata");
        }
        for (int i15 = 0; i15 < i14; i15++) {
            C68000c.m213417h(inputStream);
            String strM213415f = C68000c.m213415f(inputStream, C68000c.m213417h(inputStream));
            long jM213418i = C68000c.m213418i(inputStream);
            int iM213417h = C68000c.m213417h(inputStream);
            C67999b c67999bM213455i = m213455i(c67999bArr, strM213415f);
            if (c67999bM213455i == null) {
                throw C68000c.m213412c("Missing profile key: " + strM213415f);
            }
            c67999bM213455i.f271935d = jM213418i;
            int[] iArrM213460n = m213460n(inputStream, iM213417h);
            if (Arrays.equals(bArr, C68007j.f271961e)) {
                c67999bM213455i.f271936e = iM213417h;
                c67999bM213455i.f271939h = iArrM213460n;
            }
        }
        return c67999bArr;
    }

    /* renamed from: w */
    public static void m213469w(@NonNull InputStream inputStream, @NonNull C67999b c67999b) throws IOException {
        BitSet bitSetValueOf = BitSet.valueOf(C68000c.m213413d(inputStream, C68000c.m213410a(c67999b.f271938g * 2)));
        int i14 = 0;
        while (true) {
            int i15 = c67999b.f271938g;
            if (i14 >= i15) {
                return;
            }
            int iM213461o = m213461o(bitSetValueOf, i14, i15);
            if (iM213461o != 0) {
                Integer num = c67999b.f271940i.get(Integer.valueOf(i14));
                if (num == null) {
                    num = 0;
                }
                c67999b.f271940i.put(Integer.valueOf(i14), Integer.valueOf(iM213461o | num.intValue()));
            }
            i14++;
        }
    }

    @NonNull
    /* renamed from: x */
    public static C67999b[] m213470x(@NonNull InputStream inputStream, @NonNull byte[] bArr, @NonNull String str) throws IOException {
        if (!Arrays.equals(bArr, C68007j.f271958b)) {
            throw C68000c.m213412c("Unsupported version");
        }
        int iM213419j = C68000c.m213419j(inputStream);
        byte[] bArrM213414e = C68000c.m213414e(inputStream, (int) C68000c.m213418i(inputStream), (int) C68000c.m213418i(inputStream));
        if (inputStream.read() > 0) {
            throw C68000c.m213412c("Content found after the end of file");
        }
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArrM213414e);
        try {
            C67999b[] c67999bArrM213471y = m213471y(byteArrayInputStream, str, iM213419j);
            byteArrayInputStream.close();
            return c67999bArrM213471y;
        } catch (Throwable th4) {
            try {
                byteArrayInputStream.close();
            } catch (Throwable th5) {
                th4.addSuppressed(th5);
            }
            throw th4;
        }
    }

    @NonNull
    /* renamed from: y */
    public static C67999b[] m213471y(@NonNull InputStream inputStream, @NonNull String str, int i14) throws IOException {
        if (inputStream.available() == 0) {
            return new C67999b[0];
        }
        C67999b[] c67999bArr = new C67999b[i14];
        for (int i15 = 0; i15 < i14; i15++) {
            int iM213417h = C68000c.m213417h(inputStream);
            int iM213417h2 = C68000c.m213417h(inputStream);
            c67999bArr[i15] = new C67999b(str, C68000c.m213415f(inputStream, iM213417h), C68000c.m213418i(inputStream), 0L, iM213417h2, (int) C68000c.m213418i(inputStream), (int) C68000c.m213418i(inputStream), new int[iM213417h2], new TreeMap());
        }
        for (int i16 = 0; i16 < i14; i16++) {
            C67999b c67999b = c67999bArr[i16];
            m213463q(inputStream, c67999b);
            c67999b.f271939h = m213460n(inputStream, c67999b.f271936e);
            m213469w(inputStream, c67999b);
        }
        return c67999bArr;
    }

    /* renamed from: z */
    public static int m213472z(int i14) {
        return (i14 + 7) & (-8);
    }
}
