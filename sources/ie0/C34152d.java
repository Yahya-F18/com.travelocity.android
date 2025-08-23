package ie0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.EnumC8009a;
import com.bumptech.glide.EnumC8785g;
import com.bumptech.glide.load.data.InterfaceC8797d;
import ie0.InterfaceC34162n;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import we0.C79352d;
import xe0.C82577a;

/* compiled from: ByteBufferFileLoader.java */
/* renamed from: ie0.d */
/* loaded from: classes17.dex */
public class C34152d implements InterfaceC34162n<File, ByteBuffer> {

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: ie0.d$b */
    public static class b implements InterfaceC34163o<File, ByteBuffer> {
        @Override // ie0.InterfaceC34163o
        @NonNull
        /* renamed from: c */
        public InterfaceC34162n<File, ByteBuffer> mo101740c(@NonNull C34166r c34166r) {
            return new C34152d();
        }
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC34162n.a<ByteBuffer> mo101736b(@NonNull File file, int i14, int i15, @NonNull C8015g c8015g) {
        return new InterfaceC34162n.a<>(new C79352d(file), new a(file));
    }

    @Override // ie0.InterfaceC34162n
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean mo101735a(@NonNull File file) {
        return true;
    }

    /* compiled from: ByteBufferFileLoader.java */
    /* renamed from: ie0.d$a */
    public static final class a implements InterfaceC8797d<ByteBuffer> {

        /* renamed from: d */
        public final File f129682d;

        public a(File file) {
            this.f129682d = file;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: a */
        public Class<ByteBuffer> mo35259a() {
            return ByteBuffer.class;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        @NonNull
        /* renamed from: b */
        public EnumC8009a mo35264b() {
            return EnumC8009a.LOCAL;
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        /* renamed from: c */
        public void mo35265c(@NonNull EnumC8785g enumC8785g, @NonNull InterfaceC8797d.a<? super ByteBuffer> aVar) {
            try {
                aVar.mo35270d(C82577a.m260846a(this.f129682d));
            } catch (IOException e14) {
                if (Log.isLoggable("ByteBufferFileLoader", 3)) {
                    Log.d("ByteBufferFileLoader", "Failed to obtain ByteBuffer for file", e14);
                }
                aVar.mo35271e(e14);
            }
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cancel() {
        }

        @Override // com.bumptech.glide.load.data.InterfaceC8797d
        public void cleanup() {
        }
    }
}
