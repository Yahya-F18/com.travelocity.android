package p371k5;

import android.annotation.SuppressLint;
import android.content.ContentValues;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4178b;
import androidx.media3.common.util.C4197k0;
import androidx.media3.database.DatabaseIOException;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.p063eg.clickstream.serde.Key;
import java.io.BufferedInputStream;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.CipherOutputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import nm3.AbstractC55477b2;
import nm3.AbstractC55519p0;
import p310i5.C33656c;
import p310i5.InterfaceC33654a;

/* compiled from: CachedContentIndex.java */
/* renamed from: k5.g */
/* loaded from: classes.dex */
public class C38698g {

    /* renamed from: a */
    public final HashMap<String, C38697f> f149644a;

    /* renamed from: b */
    public final SparseArray<String> f149645b;

    /* renamed from: c */
    public final SparseBooleanArray f149646c;

    /* renamed from: d */
    public final SparseBooleanArray f149647d;

    /* renamed from: e */
    public c f149648e;

    /* renamed from: f */
    public c f149649f;

    /* compiled from: CachedContentIndex.java */
    /* renamed from: k5.g$a */
    public static final class a implements c {

        /* renamed from: e */
        public static final String[] f149650e = {"id", Element.JSON_PROPERTY_KEY, Key.METADATA};

        /* renamed from: a */
        public final InterfaceC33654a f149651a;

        /* renamed from: b */
        public final SparseArray<C38697f> f149652b = new SparseArray<>();

        /* renamed from: c */
        public String f149653c;

        /* renamed from: d */
        public String f149654d;

        public a(InterfaceC33654a interfaceC33654a) {
            this.f149651a = interfaceC33654a;
        }

        /* renamed from: j */
        public static void m115718j(InterfaceC33654a interfaceC33654a, String str) throws DatabaseIOException {
            try {
                String strM115720n = m115720n(str);
                SQLiteDatabase writableDatabase = interfaceC33654a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    C33656c.m99841c(writableDatabase, 1, str);
                    m115719l(writableDatabase, strM115720n);
                    writableDatabase.setTransactionSuccessful();
                } finally {
                    writableDatabase.endTransaction();
                }
            } catch (SQLException e14) {
                throw new DatabaseIOException(e14);
            }
        }

        /* renamed from: l */
        public static void m115719l(SQLiteDatabase sQLiteDatabase, String str) throws SQLException {
            sQLiteDatabase.execSQL("DROP TABLE IF EXISTS " + str);
        }

        /* renamed from: n */
        public static String m115720n(String str) {
            return "ExoPlayerCacheIndex" + str;
        }

        @Override // p371k5.C38698g.c
        /* renamed from: a */
        public void mo115721a(C38697f c38697f) {
            this.f149652b.put(c38697f.f149637a, c38697f);
        }

        @Override // p371k5.C38698g.c
        /* renamed from: b */
        public void mo115722b(long j14) {
            String hexString = Long.toHexString(j14);
            this.f149653c = hexString;
            this.f149654d = m115720n(hexString);
        }

        @Override // p371k5.C38698g.c
        /* renamed from: c */
        public void mo115723c(C38697f c38697f, boolean z14) {
            if (z14) {
                this.f149652b.delete(c38697f.f149637a);
            } else {
                this.f149652b.put(c38697f.f149637a, null);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: d */
        public void mo115724d(HashMap<String, C38697f> map) throws IOException {
            try {
                SQLiteDatabase writableDatabase = this.f149651a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                try {
                    m115732o(writableDatabase);
                    Iterator<C38697f> it = map.values().iterator();
                    while (it.hasNext()) {
                        m115729i(writableDatabase, it.next());
                    }
                    writableDatabase.setTransactionSuccessful();
                    this.f149652b.clear();
                    writableDatabase.endTransaction();
                } catch (Throwable th4) {
                    writableDatabase.endTransaction();
                    throw th4;
                }
            } catch (SQLException e14) {
                throw new DatabaseIOException(e14);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: e */
        public boolean mo115725e() throws DatabaseIOException {
            try {
                return C33656c.m99840b(this.f149651a.getReadableDatabase(), 1, (String) C4176a.m19074e(this.f149653c)) != -1;
            } catch (SQLException e14) {
                throw new DatabaseIOException(e14);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: f */
        public void mo115726f(HashMap<String, C38697f> map) throws IOException {
            if (this.f149652b.size() == 0) {
                return;
            }
            try {
                SQLiteDatabase writableDatabase = this.f149651a.getWritableDatabase();
                writableDatabase.beginTransactionNonExclusive();
                for (int i14 = 0; i14 < this.f149652b.size(); i14++) {
                    try {
                        C38697f c38697fValueAt = this.f149652b.valueAt(i14);
                        if (c38697fValueAt == null) {
                            m115730k(writableDatabase, this.f149652b.keyAt(i14));
                        } else {
                            m115729i(writableDatabase, c38697fValueAt);
                        }
                    } catch (Throwable th4) {
                        writableDatabase.endTransaction();
                        throw th4;
                    }
                }
                writableDatabase.setTransactionSuccessful();
                this.f149652b.clear();
                writableDatabase.endTransaction();
            } catch (SQLException e14) {
                throw new DatabaseIOException(e14);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: g */
        public void mo115727g(HashMap<String, C38697f> map, SparseArray<String> sparseArray) throws IOException {
            C4176a.m19076g(this.f149652b.size() == 0);
            try {
                if (C33656c.m99840b(this.f149651a.getReadableDatabase(), 1, (String) C4176a.m19074e(this.f149653c)) != 1) {
                    SQLiteDatabase writableDatabase = this.f149651a.getWritableDatabase();
                    writableDatabase.beginTransactionNonExclusive();
                    try {
                        m115732o(writableDatabase);
                        writableDatabase.setTransactionSuccessful();
                        writableDatabase.endTransaction();
                    } catch (Throwable th4) {
                        writableDatabase.endTransaction();
                        throw th4;
                    }
                }
                Cursor cursorM115731m = m115731m();
                while (cursorM115731m.moveToNext()) {
                    try {
                        C38697f c38697f = new C38697f(cursorM115731m.getInt(0), (String) C4176a.m19074e(cursorM115731m.getString(1)), C38698g.m115704q(new DataInputStream(new ByteArrayInputStream(cursorM115731m.getBlob(2)))));
                        map.put(c38697f.f149638b, c38697f);
                        sparseArray.put(c38697f.f149637a, c38697f.f149638b);
                    } finally {
                    }
                }
                cursorM115731m.close();
            } catch (SQLiteException e14) {
                map.clear();
                sparseArray.clear();
                throw new DatabaseIOException(e14);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: h */
        public void mo115728h() throws DatabaseIOException {
            m115718j(this.f149651a, (String) C4176a.m19074e(this.f149653c));
        }

        /* renamed from: i */
        public final void m115729i(SQLiteDatabase sQLiteDatabase, C38697f c38697f) throws IOException, SQLException {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            C38698g.m115705t(c38697f.m115686c(), new DataOutputStream(byteArrayOutputStream));
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            ContentValues contentValues = new ContentValues();
            contentValues.put("id", Integer.valueOf(c38697f.f149637a));
            contentValues.put(Element.JSON_PROPERTY_KEY, c38697f.f149638b);
            contentValues.put(Key.METADATA, byteArray);
            sQLiteDatabase.replaceOrThrow((String) C4176a.m19074e(this.f149654d), null, contentValues);
        }

        /* renamed from: k */
        public final void m115730k(SQLiteDatabase sQLiteDatabase, int i14) {
            sQLiteDatabase.delete((String) C4176a.m19074e(this.f149654d), "id = ?", new String[]{Integer.toString(i14)});
        }

        /* renamed from: m */
        public final Cursor m115731m() {
            return this.f149651a.getReadableDatabase().query((String) C4176a.m19074e(this.f149654d), f149650e, null, null, null, null, null);
        }

        /* renamed from: o */
        public final void m115732o(SQLiteDatabase sQLiteDatabase) throws DatabaseIOException, SQLException {
            C33656c.m99842d(sQLiteDatabase, 1, (String) C4176a.m19074e(this.f149653c), 1);
            m115719l(sQLiteDatabase, (String) C4176a.m19074e(this.f149654d));
            sQLiteDatabase.execSQL("CREATE TABLE " + this.f149654d + " (id INTEGER PRIMARY KEY NOT NULL,key TEXT NOT NULL,metadata BLOB NOT NULL)");
        }
    }

    /* compiled from: CachedContentIndex.java */
    /* renamed from: k5.g$c */
    public interface c {
        /* renamed from: a */
        void mo115721a(C38697f c38697f);

        /* renamed from: b */
        void mo115722b(long j14);

        /* renamed from: c */
        void mo115723c(C38697f c38697f, boolean z14);

        /* renamed from: d */
        void mo115724d(HashMap<String, C38697f> map) throws IOException;

        /* renamed from: e */
        boolean mo115725e() throws IOException;

        /* renamed from: f */
        void mo115726f(HashMap<String, C38697f> map) throws IOException;

        /* renamed from: g */
        void mo115727g(HashMap<String, C38697f> map, SparseArray<String> sparseArray) throws IOException;

        /* renamed from: h */
        void mo115728h() throws IOException;
    }

    public C38698g(InterfaceC33654a interfaceC33654a, File file, byte[] bArr, boolean z14, boolean z15) {
        C4176a.m19076g((interfaceC33654a == null && file == null) ? false : true);
        this.f149644a = new HashMap<>();
        this.f149645b = new SparseArray<>();
        this.f149646c = new SparseBooleanArray();
        this.f149647d = new SparseBooleanArray();
        a aVar = interfaceC33654a != null ? new a(interfaceC33654a) : null;
        b bVar = file != null ? new b(new File(file, "cached_content_index.exi"), bArr, z14) : null;
        if (aVar == null || (bVar != null && z15)) {
            this.f149648e = (c) C4197k0.m19260i(bVar);
            this.f149649f = aVar;
        } else {
            this.f149648e = aVar;
            this.f149649f = bVar;
        }
    }

    @SuppressLint({"GetInstance"})
    /* renamed from: i */
    public static Cipher m115701i() throws NoSuchPaddingException, NoSuchAlgorithmException {
        if (C4197k0.f23020a == 18) {
            try {
                return Cipher.getInstance("AES/CBC/PKCS5PADDING", "BC");
            } catch (Throwable unused) {
            }
        }
        return Cipher.getInstance("AES/CBC/PKCS5PADDING");
    }

    /* renamed from: l */
    public static int m115702l(SparseArray<String> sparseArray) {
        int size = sparseArray.size();
        int i14 = 0;
        int iKeyAt = size == 0 ? 0 : sparseArray.keyAt(size - 1) + 1;
        if (iKeyAt >= 0) {
            return iKeyAt;
        }
        while (i14 < size && i14 == sparseArray.keyAt(i14)) {
            i14++;
        }
        return i14;
    }

    /* renamed from: o */
    public static boolean m115703o(String str) {
        return str.startsWith("cached_content_index.exi");
    }

    /* renamed from: q */
    public static C38701j m115704q(DataInputStream dataInputStream) throws IOException {
        int i14 = dataInputStream.readInt();
        HashMap map = new HashMap();
        for (int i15 = 0; i15 < i14; i15++) {
            String utf = dataInputStream.readUTF();
            int i16 = dataInputStream.readInt();
            if (i16 < 0) {
                throw new IOException("Invalid value size: " + i16);
            }
            int iMin = Math.min(i16, 10485760);
            byte[] bArrCopyOf = C4197k0.f23025f;
            int i17 = 0;
            while (i17 != i16) {
                int i18 = i17 + iMin;
                bArrCopyOf = Arrays.copyOf(bArrCopyOf, i18);
                dataInputStream.readFully(bArrCopyOf, i17, iMin);
                iMin = Math.min(i16 - i18, 10485760);
                i17 = i18;
            }
            map.put(utf, bArrCopyOf);
        }
        return new C38701j(map);
    }

    /* renamed from: t */
    public static void m115705t(C38701j c38701j, DataOutputStream dataOutputStream) throws IOException {
        Set<Map.Entry<String, byte[]>> setM115755g = c38701j.m115755g();
        dataOutputStream.writeInt(setM115755g.size());
        for (Map.Entry<String, byte[]> entry : setM115755g) {
            dataOutputStream.writeUTF(entry.getKey());
            byte[] value = entry.getValue();
            dataOutputStream.writeInt(value.length);
            dataOutputStream.write(value);
        }
    }

    /* renamed from: d */
    public final C38697f m115706d(String str) {
        int iM115702l = m115702l(this.f149645b);
        C38697f c38697f = new C38697f(iM115702l, str);
        this.f149644a.put(str, c38697f);
        this.f149645b.put(iM115702l, str);
        this.f149647d.put(iM115702l, true);
        this.f149648e.mo115721a(c38697f);
        return c38697f;
    }

    /* renamed from: e */
    public void m115707e(String str, C38700i c38700i) {
        C38697f c38697fM115713m = m115713m(str);
        if (c38697fM115713m.m115685b(c38700i)) {
            this.f149648e.mo115721a(c38697fM115713m);
        }
    }

    /* renamed from: f */
    public int m115708f(String str) {
        return m115713m(str).f149637a;
    }

    /* renamed from: g */
    public C38697f m115709g(String str) {
        return this.f149644a.get(str);
    }

    /* renamed from: h */
    public Collection<C38697f> m115710h() {
        return Collections.unmodifiableCollection(this.f149644a.values());
    }

    /* renamed from: j */
    public InterfaceC38699h m115711j(String str) {
        C38697f c38697fM115709g = m115709g(str);
        return c38697fM115709g != null ? c38697fM115709g.m115686c() : C38701j.f149664c;
    }

    /* renamed from: k */
    public String m115712k(int i14) {
        return this.f149645b.get(i14);
    }

    /* renamed from: m */
    public C38697f m115713m(String str) {
        C38697f c38697f = this.f149644a.get(str);
        return c38697f == null ? m115706d(str) : c38697f;
    }

    /* renamed from: n */
    public void m115714n(long j14) throws IOException {
        c cVar;
        this.f149648e.mo115722b(j14);
        c cVar2 = this.f149649f;
        if (cVar2 != null) {
            cVar2.mo115722b(j14);
        }
        if (this.f149648e.mo115725e() || (cVar = this.f149649f) == null || !cVar.mo115725e()) {
            this.f149648e.mo115727g(this.f149644a, this.f149645b);
        } else {
            this.f149649f.mo115727g(this.f149644a, this.f149645b);
            this.f149648e.mo115724d(this.f149644a);
        }
        c cVar3 = this.f149649f;
        if (cVar3 != null) {
            cVar3.mo115728h();
            this.f149649f = null;
        }
    }

    /* renamed from: p */
    public void m115715p(String str) {
        C38697f c38697f = this.f149644a.get(str);
        if (c38697f != null && c38697f.m115689f() && c38697f.m115691h()) {
            this.f149644a.remove(str);
            int i14 = c38697f.f149637a;
            boolean z14 = this.f149647d.get(i14);
            this.f149648e.mo115723c(c38697f, z14);
            if (z14) {
                this.f149645b.remove(i14);
                this.f149647d.delete(i14);
            } else {
                this.f149645b.put(i14, null);
                this.f149646c.put(i14, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r */
    public void m115716r() {
        AbstractC55477b2 it = AbstractC55519p0.m172983w(this.f149644a.keySet()).iterator();
        while (it.hasNext()) {
            m115715p((String) it.next());
        }
    }

    /* renamed from: s */
    public void m115717s() throws IOException {
        this.f149648e.mo115726f(this.f149644a);
        int size = this.f149646c.size();
        for (int i14 = 0; i14 < size; i14++) {
            this.f149645b.remove(this.f149646c.keyAt(i14));
        }
        this.f149646c.clear();
        this.f149647d.clear();
    }

    /* compiled from: CachedContentIndex.java */
    /* renamed from: k5.g$b */
    public static class b implements c {

        /* renamed from: a */
        public final boolean f149655a;

        /* renamed from: b */
        public final Cipher f149656b;

        /* renamed from: c */
        public final SecretKeySpec f149657c;

        /* renamed from: d */
        public final SecureRandom f149658d;

        /* renamed from: e */
        public final C4178b f149659e;

        /* renamed from: f */
        public boolean f149660f;

        /* renamed from: g */
        public C38704m f149661g;

        public b(File file, byte[] bArr, boolean z14) {
            Cipher cipherM115701i;
            SecretKeySpec secretKeySpec;
            C4176a.m19076g((bArr == null && z14) ? false : true);
            if (bArr != null) {
                C4176a.m19070a(bArr.length == 16);
                try {
                    cipherM115701i = C38698g.m115701i();
                    secretKeySpec = new SecretKeySpec(bArr, "AES");
                } catch (NoSuchAlgorithmException | NoSuchPaddingException e14) {
                    throw new IllegalStateException(e14);
                }
            } else {
                C4176a.m19070a(!z14);
                cipherM115701i = null;
                secretKeySpec = null;
            }
            this.f149655a = z14;
            this.f149656b = cipherM115701i;
            this.f149657c = secretKeySpec;
            this.f149658d = z14 ? new SecureRandom() : null;
            this.f149659e = new C4178b(file);
        }

        @Override // p371k5.C38698g.c
        /* renamed from: a */
        public void mo115721a(C38697f c38697f) {
            this.f149660f = true;
        }

        @Override // p371k5.C38698g.c
        /* renamed from: c */
        public void mo115723c(C38697f c38697f, boolean z14) {
            this.f149660f = true;
        }

        @Override // p371k5.C38698g.c
        /* renamed from: d */
        public void mo115724d(HashMap<String, C38697f> map) throws Throwable {
            m115737m(map);
            this.f149660f = false;
        }

        @Override // p371k5.C38698g.c
        /* renamed from: e */
        public boolean mo115725e() {
            return this.f149659e.m19084c();
        }

        @Override // p371k5.C38698g.c
        /* renamed from: f */
        public void mo115726f(HashMap<String, C38697f> map) throws Throwable {
            if (this.f149660f) {
                mo115724d(map);
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: g */
        public void mo115727g(HashMap<String, C38697f> map, SparseArray<String> sparseArray) {
            C4176a.m19076g(!this.f149660f);
            if (m115735k(map, sparseArray)) {
                return;
            }
            map.clear();
            sparseArray.clear();
            this.f149659e.m19082a();
        }

        @Override // p371k5.C38698g.c
        /* renamed from: h */
        public void mo115728h() {
            this.f149659e.m19082a();
        }

        /* renamed from: i */
        public final int m115733i(C38697f c38697f, int i14) {
            int i15;
            int iHashCode;
            int iHashCode2 = (c38697f.f149637a * 31) + c38697f.f149638b.hashCode();
            if (i14 < 2) {
                long jM115739c = InterfaceC38699h.m115739c(c38697f.m115686c());
                i15 = iHashCode2 * 31;
                iHashCode = (int) (jM115739c ^ (jM115739c >>> 32));
            } else {
                i15 = iHashCode2 * 31;
                iHashCode = c38697f.m115686c().hashCode();
            }
            return i15 + iHashCode;
        }

        /* renamed from: j */
        public final C38697f m115734j(int i14, DataInputStream dataInputStream) throws IOException {
            C38701j c38701jM115704q;
            int i15 = dataInputStream.readInt();
            String utf = dataInputStream.readUTF();
            if (i14 < 2) {
                long j14 = dataInputStream.readLong();
                C38700i c38700i = new C38700i();
                C38700i.m115741g(c38700i, j14);
                c38701jM115704q = C38701j.f149664c.m115754f(c38700i);
            } else {
                c38701jM115704q = C38698g.m115704q(dataInputStream);
            }
            return new C38697f(i15, utf, c38701jM115704q);
        }

        /* renamed from: k */
        public final boolean m115735k(HashMap<String, C38697f> map, SparseArray<String> sparseArray) throws Throwable {
            BufferedInputStream bufferedInputStream;
            DataInputStream dataInputStream;
            if (!this.f149659e.m19084c()) {
                return true;
            }
            DataInputStream dataInputStream2 = null;
            try {
                bufferedInputStream = new BufferedInputStream(this.f149659e.m19085d());
                dataInputStream = new DataInputStream(bufferedInputStream);
            } catch (IOException unused) {
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                int i14 = dataInputStream.readInt();
                if (i14 >= 0 && i14 <= 2) {
                    if ((dataInputStream.readInt() & 1) != 0) {
                        if (this.f149656b == null) {
                            C4197k0.m19272m(dataInputStream);
                            return false;
                        }
                        byte[] bArr = new byte[16];
                        dataInputStream.readFully(bArr);
                        try {
                            this.f149656b.init(2, (java.security.Key) C4197k0.m19260i(this.f149657c), new IvParameterSpec(bArr));
                            dataInputStream = new DataInputStream(new CipherInputStream(bufferedInputStream, this.f149656b));
                        } catch (InvalidAlgorithmParameterException | InvalidKeyException e14) {
                            throw new IllegalStateException(e14);
                        }
                    } else if (this.f149655a) {
                        this.f149660f = true;
                    }
                    int i15 = dataInputStream.readInt();
                    int iM115733i = 0;
                    for (int i16 = 0; i16 < i15; i16++) {
                        C38697f c38697fM115734j = m115734j(i14, dataInputStream);
                        map.put(c38697fM115734j.f149638b, c38697fM115734j);
                        sparseArray.put(c38697fM115734j.f149637a, c38697fM115734j.f149638b);
                        iM115733i += m115733i(c38697fM115734j, i14);
                    }
                    int i17 = dataInputStream.readInt();
                    boolean z14 = dataInputStream.read() == -1;
                    if (i17 == iM115733i && z14) {
                        C4197k0.m19272m(dataInputStream);
                        return true;
                    }
                    C4197k0.m19272m(dataInputStream);
                    return false;
                }
                C4197k0.m19272m(dataInputStream);
                return false;
            } catch (IOException unused2) {
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C4197k0.m19272m(dataInputStream2);
                }
                return false;
            } catch (Throwable th5) {
                th = th5;
                dataInputStream2 = dataInputStream;
                if (dataInputStream2 != null) {
                    C4197k0.m19272m(dataInputStream2);
                }
                throw th;
            }
        }

        /* renamed from: l */
        public final void m115736l(C38697f c38697f, DataOutputStream dataOutputStream) throws IOException {
            dataOutputStream.writeInt(c38697f.f149637a);
            dataOutputStream.writeUTF(c38697f.f149638b);
            C38698g.m115705t(c38697f.m115686c(), dataOutputStream);
        }

        /* renamed from: m */
        public final void m115737m(HashMap<String, C38697f> map) throws Throwable {
            C38704m c38704m;
            DataOutputStream dataOutputStream;
            Closeable closeable = null;
            try {
                OutputStream outputStreamM19087f = this.f149659e.m19087f();
                C38704m c38704m2 = this.f149661g;
                if (c38704m2 == null) {
                    this.f149661g = new C38704m(outputStreamM19087f);
                } else {
                    c38704m2.m115759a(outputStreamM19087f);
                }
                c38704m = this.f149661g;
                dataOutputStream = new DataOutputStream(c38704m);
            } catch (Throwable th4) {
                th = th4;
            }
            try {
                dataOutputStream.writeInt(2);
                dataOutputStream.writeInt(this.f149655a ? 1 : 0);
                if (this.f149655a) {
                    byte[] bArr = new byte[16];
                    ((SecureRandom) C4197k0.m19260i(this.f149658d)).nextBytes(bArr);
                    dataOutputStream.write(bArr);
                    try {
                        ((Cipher) C4197k0.m19260i(this.f149656b)).init(1, (java.security.Key) C4197k0.m19260i(this.f149657c), new IvParameterSpec(bArr));
                        dataOutputStream.flush();
                        dataOutputStream = new DataOutputStream(new CipherOutputStream(c38704m, this.f149656b));
                    } catch (InvalidAlgorithmParameterException | InvalidKeyException e14) {
                        throw new IllegalStateException(e14);
                    }
                }
                dataOutputStream.writeInt(map.size());
                int iM115733i = 0;
                for (C38697f c38697f : map.values()) {
                    m115736l(c38697f, dataOutputStream);
                    iM115733i += m115733i(c38697f, 2);
                }
                dataOutputStream.writeInt(iM115733i);
                this.f149659e.m19083b(dataOutputStream);
                C4197k0.m19272m(null);
            } catch (Throwable th5) {
                th = th5;
                closeable = dataOutputStream;
                C4197k0.m19272m(closeable);
                throw th;
            }
        }

        @Override // p371k5.C38698g.c
        /* renamed from: b */
        public void mo115722b(long j14) {
        }
    }
}
