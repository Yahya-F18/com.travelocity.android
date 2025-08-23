package p465o5;

import android.net.Uri;
import androidx.media3.common.util.C4176a;
import androidx.media3.datasource.InterfaceC4223a;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import java.util.Map;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import p336j5.C36135d;
import p336j5.C36137f;
import p336j5.InterfaceC36146o;

/* compiled from: Aes128DataSource.java */
/* renamed from: o5.a */
/* loaded from: classes.dex */
public class C56984a implements InterfaceC4223a {

    /* renamed from: a */
    public final InterfaceC4223a f225757a;

    /* renamed from: b */
    public final byte[] f225758b;

    /* renamed from: c */
    public final byte[] f225759c;

    /* renamed from: d */
    public CipherInputStream f225760d;

    public C56984a(InterfaceC4223a interfaceC4223a, byte[] bArr, byte[] bArr2) {
        this.f225757a = interfaceC4223a;
        this.f225758b = bArr;
        this.f225759c = bArr2;
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: a */
    public final long mo19440a(C36137f c36137f) throws InvalidKeyException, IOException, InvalidAlgorithmParameterException {
        try {
            Cipher cipherM177653o = m177653o();
            try {
                cipherM177653o.init(2, new SecretKeySpec(this.f225758b, "AES"), new IvParameterSpec(this.f225759c));
                C36135d c36135d = new C36135d(this.f225757a, c36137f);
                this.f225760d = new CipherInputStream(c36135d, cipherM177653o);
                c36135d.m108183b();
                return -1L;
            } catch (InvalidAlgorithmParameterException | InvalidKeyException e14) {
                throw new RuntimeException(e14);
            }
        } catch (NoSuchAlgorithmException | NoSuchPaddingException e15) {
            throw new RuntimeException(e15);
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: c */
    public final Map<String, List<String>> mo19451c() {
        return this.f225757a.mo19451c();
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    public void close() throws IOException {
        if (this.f225760d != null) {
            this.f225760d = null;
            this.f225757a.close();
        }
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: d */
    public final void mo19452d(InterfaceC36146o interfaceC36146o) {
        C4176a.m19074e(interfaceC36146o);
        this.f225757a.mo19452d(interfaceC36146o);
    }

    @Override // androidx.media3.datasource.InterfaceC4223a
    /* renamed from: g */
    public final Uri mo19441g() {
        return this.f225757a.mo19441g();
    }

    /* renamed from: o */
    public Cipher m177653o() throws NoSuchPaddingException, NoSuchAlgorithmException {
        return Cipher.getInstance("AES/CBC/PKCS7Padding");
    }

    @Override // p200e5.InterfaceC24014k
    public final int read(byte[] bArr, int i14, int i15) throws IOException {
        C4176a.m19074e(this.f225760d);
        int i16 = this.f225760d.read(bArr, i14, i15);
        if (i16 < 0) {
            return -1;
        }
        return i16;
    }
}
