package p730x7;

import an3.C1431f;
import android.content.Context;
import android.content.SharedPreferences;
import android.util.ArraySet;
import android.util.Pair;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import sm3.C69391g;
import sm3.C69393i;
import sm3.InterfaceC69385a;
import sm3.InterfaceC69388d;
import tm3.C73762a;
import tm3.C73767f;
import vm3.C78062a;
import vm3.C78063b;
import wm3.C80062a;

/* compiled from: EncryptedSharedPreferences.java */
/* renamed from: x7.a */
/* loaded from: classes12.dex */
public final class SharedPreferencesC81740a implements SharedPreferences {

    /* renamed from: a */
    public final SharedPreferences f337968a;

    /* renamed from: b */
    public final List<SharedPreferences.OnSharedPreferenceChangeListener> f337969b = new ArrayList();

    /* renamed from: c */
    public final String f337970c;

    /* renamed from: d */
    public final String f337971d;

    /* renamed from: e */
    public final InterfaceC69385a f337972e;

    /* renamed from: f */
    public final InterfaceC69388d f337973f;

    /* compiled from: EncryptedSharedPreferences.java */
    /* renamed from: x7.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f337974a;

        static {
            int[] iArr = new int[c.values().length];
            f337974a = iArr;
            try {
                iArr[c.STRING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f337974a[c.INT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f337974a[c.LONG.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f337974a[c.FLOAT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f337974a[c.BOOLEAN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f337974a[c.STRING_SET.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    /* compiled from: EncryptedSharedPreferences.java */
    /* renamed from: x7.a$b */
    public static final class b implements SharedPreferences.Editor {

        /* renamed from: a */
        public final SharedPreferencesC81740a f337975a;

        /* renamed from: b */
        public final SharedPreferences.Editor f337976b;

        /* renamed from: d */
        public AtomicBoolean f337978d = new AtomicBoolean(false);

        /* renamed from: c */
        public final List<String> f337977c = new CopyOnWriteArrayList();

        public b(SharedPreferencesC81740a sharedPreferencesC81740a, SharedPreferences.Editor editor) {
            this.f337975a = sharedPreferencesC81740a;
            this.f337976b = editor;
        }

        /* renamed from: a */
        public final void m258860a() {
            if (this.f337978d.getAndSet(false)) {
                for (String str : this.f337975a.getAll().keySet()) {
                    if (!this.f337977c.contains(str) && !this.f337975a.m258859f(str)) {
                        this.f337976b.remove(this.f337975a.m258856c(str));
                    }
                }
            }
        }

        @Override // android.content.SharedPreferences.Editor
        public void apply() {
            m258860a();
            this.f337976b.apply();
            m258861b();
            this.f337977c.clear();
        }

        /* renamed from: b */
        public final void m258861b() {
            for (SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener : this.f337975a.f337969b) {
                Iterator<String> it = this.f337977c.iterator();
                while (it.hasNext()) {
                    onSharedPreferenceChangeListener.onSharedPreferenceChanged(this.f337975a, it.next());
                }
            }
        }

        /* renamed from: c */
        public final void m258862c(String str, byte[] bArr) {
            if (this.f337975a.m258859f(str)) {
                throw new SecurityException(str + " is a reserved key for the encryption keyset.");
            }
            this.f337977c.add(str);
            if (str == null) {
                str = "__NULL__";
            }
            try {
                Pair<String, String> pairM258857d = this.f337975a.m258857d(str, bArr);
                this.f337976b.putString((String) pairM258857d.first, (String) pairM258857d.second);
            } catch (GeneralSecurityException e14) {
                throw new SecurityException("Could not encrypt data: " + e14.getMessage(), e14);
            }
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor clear() {
            this.f337978d.set(true);
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        public boolean commit() {
            m258860a();
            try {
                return this.f337976b.commit();
            } finally {
                m258861b();
                this.f337977c.clear();
            }
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putBoolean(String str, boolean z14) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(5);
            byteBufferAllocate.putInt(c.BOOLEAN.m258864b());
            byteBufferAllocate.put(z14 ? (byte) 1 : (byte) 0);
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putFloat(String str, float f14) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.FLOAT.m258864b());
            byteBufferAllocate.putFloat(f14);
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putInt(String str, int i14) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(8);
            byteBufferAllocate.putInt(c.INT.m258864b());
            byteBufferAllocate.putInt(i14);
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putLong(String str, long j14) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(12);
            byteBufferAllocate.putInt(c.LONG.m258864b());
            byteBufferAllocate.putLong(j14);
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putString(String str, String str2) {
            if (str2 == null) {
                str2 = "__NULL__";
            }
            byte[] bytes = str2.getBytes(StandardCharsets.UTF_8);
            int length = bytes.length;
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(length + 8);
            byteBufferAllocate.putInt(c.STRING.m258864b());
            byteBufferAllocate.putInt(length);
            byteBufferAllocate.put(bytes);
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor putStringSet(String str, Set<String> set) {
            if (set == null) {
                set = new ArraySet<>();
                set.add("__NULL__");
            }
            ArrayList<byte[]> arrayList = new ArrayList(set.size());
            int size = set.size() * 4;
            Iterator<String> it = set.iterator();
            while (it.hasNext()) {
                byte[] bytes = it.next().getBytes(StandardCharsets.UTF_8);
                arrayList.add(bytes);
                size += bytes.length;
            }
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(size + 4);
            byteBufferAllocate.putInt(c.STRING_SET.m258864b());
            for (byte[] bArr : arrayList) {
                byteBufferAllocate.putInt(bArr.length);
                byteBufferAllocate.put(bArr);
            }
            m258862c(str, byteBufferAllocate.array());
            return this;
        }

        @Override // android.content.SharedPreferences.Editor
        @NonNull
        public SharedPreferences.Editor remove(String str) {
            if (!this.f337975a.m258859f(str)) {
                this.f337976b.remove(this.f337975a.m258856c(str));
                this.f337977c.remove(str);
                return this;
            }
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
    }

    /* compiled from: EncryptedSharedPreferences.java */
    /* renamed from: x7.a$c */
    public enum c {
        STRING(0),
        STRING_SET(1),
        INT(2),
        LONG(3),
        FLOAT(4),
        BOOLEAN(5);


        /* renamed from: d */
        public final int f337986d;

        c(int i14) {
            this.f337986d = i14;
        }

        /* renamed from: a */
        public static c m258863a(int i14) {
            if (i14 == 0) {
                return STRING;
            }
            if (i14 == 1) {
                return STRING_SET;
            }
            if (i14 == 2) {
                return INT;
            }
            if (i14 == 3) {
                return LONG;
            }
            if (i14 == 4) {
                return FLOAT;
            }
            if (i14 != 5) {
                return null;
            }
            return BOOLEAN;
        }

        /* renamed from: b */
        public int m258864b() {
            return this.f337986d;
        }
    }

    /* compiled from: EncryptedSharedPreferences.java */
    /* renamed from: x7.a$d */
    public enum d {
        AES256_SIV(C78062a.m245275j());


        /* renamed from: d */
        public final C69391g f337989d;

        d(C69391g c69391g) {
            this.f337989d = c69391g;
        }

        /* renamed from: a */
        public C69391g m258865a() {
            return this.f337989d;
        }
    }

    /* compiled from: EncryptedSharedPreferences.java */
    /* renamed from: x7.a$e */
    public enum e {
        AES256_GCM(C73767f.m232537j());


        /* renamed from: d */
        public final C69391g f337992d;

        e(C69391g c69391g) {
            this.f337992d = c69391g;
        }

        /* renamed from: a */
        public C69391g m258866a() {
            return this.f337992d;
        }
    }

    public SharedPreferencesC81740a(@NonNull String str, @NonNull String str2, @NonNull SharedPreferences sharedPreferences, @NonNull InterfaceC69385a interfaceC69385a, @NonNull InterfaceC69388d interfaceC69388d) {
        this.f337970c = str;
        this.f337968a = sharedPreferences;
        this.f337971d = str2;
        this.f337972e = interfaceC69385a;
        this.f337973f = interfaceC69388d;
    }

    @NonNull
    /* renamed from: a */
    public static SharedPreferences m258854a(@NonNull String str, @NonNull String str2, @NonNull Context context, @NonNull d dVar, @NonNull e eVar) throws GeneralSecurityException, IOException {
        C78063b.m245286b();
        C73762a.m232508b();
        C69393i c69393iM252863c = new C80062a.b().m252871h(dVar.m258865a()).m252873j(context, "__androidx_security_crypto_encrypted_prefs_key_keyset__", str).m252872i("android-keystore://" + str2).m252867d().m252863c();
        C69393i c69393iM252863c2 = new C80062a.b().m252871h(eVar.m258866a()).m252873j(context, "__androidx_security_crypto_encrypted_prefs_value_keyset__", str).m252872i("android-keystore://" + str2).m252867d().m252863c();
        return new SharedPreferencesC81740a(str, str2, context.getSharedPreferences(str, 0), (InterfaceC69385a) c69393iM252863c2.m216711h(InterfaceC69385a.class), (InterfaceC69388d) c69393iM252863c.m216711h(InterfaceC69388d.class));
    }

    /* renamed from: b */
    public String m258855b(String str) {
        try {
            String str2 = new String(this.f337973f.mo4523a(C1431f.m4528a(str, 0), this.f337970c.getBytes()), StandardCharsets.UTF_8);
            if (str2.equals("__NULL__")) {
                return null;
            }
            return str2;
        } catch (GeneralSecurityException e14) {
            throw new SecurityException("Could not decrypt key. " + e14.getMessage(), e14);
        }
    }

    /* renamed from: c */
    public String m258856c(String str) {
        if (str == null) {
            str = "__NULL__";
        }
        try {
            return C1431f.m4531d(this.f337973f.mo4524b(str.getBytes(StandardCharsets.UTF_8), this.f337970c.getBytes()));
        } catch (GeneralSecurityException e14) {
            throw new SecurityException("Could not encrypt key. " + e14.getMessage(), e14);
        }
    }

    @Override // android.content.SharedPreferences
    public boolean contains(String str) {
        if (!m258859f(str)) {
            return this.f337968a.contains(m258856c(str));
        }
        throw new SecurityException(str + " is a reserved key for the encryption keyset.");
    }

    /* renamed from: d */
    public Pair<String, String> m258857d(String str, byte[] bArr) throws GeneralSecurityException {
        String strM258856c = m258856c(str);
        return new Pair<>(strM258856c, C1431f.m4531d(this.f337972e.mo4514a(bArr, strM258856c.getBytes(StandardCharsets.UTF_8))));
    }

    /* renamed from: e */
    public final Object m258858e(String str) {
        if (m258859f(str)) {
            throw new SecurityException(str + " is a reserved key for the encryption keyset.");
        }
        if (str == null) {
            str = "__NULL__";
        }
        try {
            String strM258856c = m258856c(str);
            String string = this.f337968a.getString(strM258856c, null);
            if (string != null) {
                byte[] bArrM4528a = C1431f.m4528a(string, 0);
                InterfaceC69385a interfaceC69385a = this.f337972e;
                Charset charset = StandardCharsets.UTF_8;
                ByteBuffer byteBufferWrap = ByteBuffer.wrap(interfaceC69385a.mo4515b(bArrM4528a, strM258856c.getBytes(charset)));
                byteBufferWrap.position(0);
                switch (a.f337974a[c.m258863a(byteBufferWrap.getInt()).ordinal()]) {
                    case 1:
                        int i14 = byteBufferWrap.getInt();
                        ByteBuffer byteBufferSlice = byteBufferWrap.slice();
                        byteBufferWrap.limit(i14);
                        String string2 = charset.decode(byteBufferSlice).toString();
                        if (string2.equals("__NULL__")) {
                            return null;
                        }
                        return string2;
                    case 2:
                        return Integer.valueOf(byteBufferWrap.getInt());
                    case 3:
                        return Long.valueOf(byteBufferWrap.getLong());
                    case 4:
                        return Float.valueOf(byteBufferWrap.getFloat());
                    case 5:
                        return Boolean.valueOf(byteBufferWrap.get() != 0);
                    case 6:
                        ArraySet arraySet = new ArraySet();
                        while (byteBufferWrap.hasRemaining()) {
                            int i15 = byteBufferWrap.getInt();
                            ByteBuffer byteBufferSlice2 = byteBufferWrap.slice();
                            byteBufferSlice2.limit(i15);
                            byteBufferWrap.position(byteBufferWrap.position() + i15);
                            arraySet.add(StandardCharsets.UTF_8.decode(byteBufferSlice2).toString());
                        }
                        if (arraySet.size() == 1 && "__NULL__".equals(arraySet.valueAt(0))) {
                            return null;
                        }
                        return arraySet;
                }
            }
            return null;
        } catch (GeneralSecurityException e14) {
            throw new SecurityException("Could not decrypt value. " + e14.getMessage(), e14);
        }
    }

    @Override // android.content.SharedPreferences
    @NonNull
    public SharedPreferences.Editor edit() {
        return new b(this, this.f337968a.edit());
    }

    /* renamed from: f */
    public boolean m258859f(String str) {
        return "__androidx_security_crypto_encrypted_prefs_key_keyset__".equals(str) || "__androidx_security_crypto_encrypted_prefs_value_keyset__".equals(str);
    }

    @Override // android.content.SharedPreferences
    @NonNull
    public Map<String, ?> getAll() {
        HashMap map = new HashMap();
        for (Map.Entry<String, ?> entry : this.f337968a.getAll().entrySet()) {
            if (!m258859f(entry.getKey())) {
                String strM258855b = m258855b(entry.getKey());
                map.put(strM258855b, m258858e(strM258855b));
            }
        }
        return map;
    }

    @Override // android.content.SharedPreferences
    public boolean getBoolean(String str, boolean z14) {
        Object objM258858e = m258858e(str);
        return (objM258858e == null || !(objM258858e instanceof Boolean)) ? z14 : ((Boolean) objM258858e).booleanValue();
    }

    @Override // android.content.SharedPreferences
    public float getFloat(String str, float f14) {
        Object objM258858e = m258858e(str);
        return (objM258858e == null || !(objM258858e instanceof Float)) ? f14 : ((Float) objM258858e).floatValue();
    }

    @Override // android.content.SharedPreferences
    public int getInt(String str, int i14) {
        Object objM258858e = m258858e(str);
        return (objM258858e == null || !(objM258858e instanceof Integer)) ? i14 : ((Integer) objM258858e).intValue();
    }

    @Override // android.content.SharedPreferences
    public long getLong(String str, long j14) {
        Object objM258858e = m258858e(str);
        return (objM258858e == null || !(objM258858e instanceof Long)) ? j14 : ((Long) objM258858e).longValue();
    }

    @Override // android.content.SharedPreferences
    public String getString(String str, String str2) {
        Object objM258858e = m258858e(str);
        return (objM258858e == null || !(objM258858e instanceof String)) ? str2 : (String) objM258858e;
    }

    @Override // android.content.SharedPreferences
    public Set<String> getStringSet(String str, Set<String> set) {
        Object objM258858e = m258858e(str);
        Set<String> arraySet = objM258858e instanceof Set ? (Set) objM258858e : new ArraySet<>();
        return arraySet.size() > 0 ? arraySet : set;
    }

    @Override // android.content.SharedPreferences
    public void registerOnSharedPreferenceChangeListener(@NonNull SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f337969b.add(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public void unregisterOnSharedPreferenceChangeListener(@NonNull SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.f337969b.remove(onSharedPreferenceChangeListener);
    }
}
