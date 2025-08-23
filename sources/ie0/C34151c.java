package ie0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8012d;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import xe0.C82577a;

/* compiled from: ByteBufferEncoder.java */
/* renamed from: ie0.c */
/* loaded from: classes17.dex */
public class C34151c implements InterfaceC8012d<ByteBuffer> {
    @Override // ce0.InterfaceC8012d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo33009b(@NonNull ByteBuffer byteBuffer, @NonNull File file, @NonNull C8015g c8015g) throws Throwable {
        try {
            C82577a.m260851f(byteBuffer, file);
            return true;
        } catch (IOException e14) {
            if (!Log.isLoggable("ByteBufferEncoder", 3)) {
                return false;
            }
            Log.d("ByteBufferEncoder", "Failed to write data", e14);
            return false;
        }
    }
}
