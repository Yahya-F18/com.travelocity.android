package ie0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8012d;
import fe0.InterfaceC27039b;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;

/* compiled from: StreamEncoder.java */
/* renamed from: ie0.u */
/* loaded from: classes17.dex */
public class C34169u implements InterfaceC8012d<InputStream> {

    /* renamed from: a */
    public final InterfaceC27039b f129759a;

    public C34169u(InterfaceC27039b interfaceC27039b) {
        this.f129759a = interfaceC27039b;
    }

    @Override // ce0.InterfaceC8012d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo33009b(@NonNull InputStream inputStream, @NonNull File file, @NonNull C8015g c8015g) throws Throwable {
        byte[] bArr = (byte[]) this.f129759a.mo80236c(65536, byte[].class);
        FileOutputStream fileOutputStream = null;
        try {
            try {
                FileOutputStream fileOutputStream2 = new FileOutputStream(file);
                while (true) {
                    try {
                        int i14 = inputStream.read(bArr);
                        if (i14 == -1) {
                            break;
                        }
                        fileOutputStream2.write(bArr, 0, i14);
                    } catch (IOException e14) {
                        e = e14;
                        fileOutputStream = fileOutputStream2;
                        if (Log.isLoggable("StreamEncoder", 3)) {
                            Log.d("StreamEncoder", "Failed to encode data onto the OutputStream", e);
                        }
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused) {
                            }
                        }
                        this.f129759a.put(bArr);
                        return false;
                    } catch (Throwable th4) {
                        th = th4;
                        fileOutputStream = fileOutputStream2;
                        if (fileOutputStream != null) {
                            try {
                                fileOutputStream.close();
                            } catch (IOException unused2) {
                            }
                        }
                        this.f129759a.put(bArr);
                        throw th;
                    }
                }
                fileOutputStream2.close();
                try {
                    fileOutputStream2.close();
                } catch (IOException unused3) {
                }
                this.f129759a.put(bArr);
                return true;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (IOException e15) {
            e = e15;
        }
    }
}
