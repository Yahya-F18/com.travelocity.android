package pe0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8011c;
import ce0.InterfaceC8018j;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import ee0.InterfaceC24630u;
import java.io.File;
import java.io.IOException;
import xe0.C82577a;

/* compiled from: GifDrawableEncoder.java */
/* renamed from: pe0.c */
/* loaded from: classes17.dex */
public class C59958c implements InterfaceC8018j<GifDrawable> {
    @Override // ce0.InterfaceC8018j
    @NonNull
    /* renamed from: a */
    public EnumC8011c mo33026a(@NonNull C8015g c8015g) {
        return EnumC8011c.SOURCE;
    }

    @Override // ce0.InterfaceC8012d
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public boolean mo33009b(@NonNull InterfaceC24630u<GifDrawable> interfaceC24630u, @NonNull File file, @NonNull C8015g c8015g) throws Throwable {
        try {
            C82577a.m260851f(interfaceC24630u.get().m35331c(), file);
            return true;
        } catch (IOException e14) {
            if (!Log.isLoggable("GifEncoder", 5)) {
                return false;
            }
            Log.w("GifEncoder", "Failed to encode GIF drawable data", e14);
            return false;
        }
    }
}
