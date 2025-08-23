package nn3;

import androidx.annotation.NonNull;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.zip.GZIPOutputStream;
import qn3.AbstractC62696f0;

/* compiled from: BytesBackedNativeSessionFile.java */
/* renamed from: nn3.g */
/* loaded from: classes10.dex */
public class C55694g implements InterfaceC55709n0 {

    /* renamed from: a */
    public final byte[] f220755a;

    /* renamed from: b */
    @NonNull
    public final String f220756b;

    /* renamed from: c */
    @NonNull
    public final String f220757c;

    public C55694g(@NonNull String str, @NonNull String str2, byte[] bArr) {
        this.f220756b = str;
        this.f220757c = str2;
        this.f220755a = bArr;
    }

    @Override // nn3.InterfaceC55709n0
    @NonNull
    /* renamed from: a */
    public String mo173712a() {
        return this.f220757c;
    }

    @Override // nn3.InterfaceC55709n0
    /* renamed from: b */
    public AbstractC62696f0.d.b mo173713b() throws IOException {
        byte[] bArrM173714c = m173714c();
        if (bArrM173714c == null) {
            return null;
        }
        return AbstractC62696f0.d.b.m195180a().mo195184b(bArrM173714c).mo195185c(this.f220756b).mo195183a();
    }

    /* renamed from: c */
    public final byte[] m173714c() throws IOException {
        if (m173715d()) {
            return null;
        }
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            try {
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                try {
                    gZIPOutputStream.write(this.f220755a);
                    gZIPOutputStream.finish();
                    byte[] byteArray = byteArrayOutputStream.toByteArray();
                    gZIPOutputStream.close();
                    byteArrayOutputStream.close();
                    return byteArray;
                } finally {
                }
            } finally {
            }
        } catch (IOException unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final boolean m173715d() {
        byte[] bArr = this.f220755a;
        return bArr == null || bArr.length == 0;
    }

    @Override // nn3.InterfaceC55709n0
    /* renamed from: g */
    public InputStream mo173716g() {
        if (m173715d()) {
            return null;
        }
        return new ByteArrayInputStream(this.f220755a);
    }
}
