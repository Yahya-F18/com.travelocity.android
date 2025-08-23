package ee0;

import android.util.Log;
import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8017i;
import com.bumptech.glide.load.data.InterfaceC8798e;
import com.bumptech.glide.load.engine.GlideException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p397l3.InterfaceC42823f;
import qe0.InterfaceC62279e;
import xe0.C82587k;

/* compiled from: DecodePath.java */
/* renamed from: ee0.i */
/* loaded from: classes17.dex */
public class C24618i<DataType, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<DataType> f87831a;

    /* renamed from: b */
    public final List<? extends InterfaceC8017i<DataType, ResourceType>> f87832b;

    /* renamed from: c */
    public final InterfaceC62279e<ResourceType, Transcode> f87833c;

    /* renamed from: d */
    public final InterfaceC42823f<List<Throwable>> f87834d;

    /* renamed from: e */
    public final String f87835e;

    /* compiled from: DecodePath.java */
    /* renamed from: ee0.i$a */
    public interface a<ResourceType> {
        @NonNull
        /* renamed from: a */
        InterfaceC24630u<ResourceType> mo72773a(@NonNull InterfaceC24630u<ResourceType> interfaceC24630u);
    }

    public C24618i(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends InterfaceC8017i<DataType, ResourceType>> list, InterfaceC62279e<ResourceType, Transcode> interfaceC62279e, InterfaceC42823f<List<Throwable>> interfaceC42823f) {
        this.f87831a = cls;
        this.f87832b = list;
        this.f87833c = interfaceC62279e;
        this.f87834d = interfaceC42823f;
        this.f87835e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public InterfaceC24630u<Transcode> m72784a(InterfaceC8798e<DataType> interfaceC8798e, int i14, int i15, @NonNull C8015g c8015g, a<ResourceType> aVar) throws GlideException {
        return this.f87833c.mo168283a(aVar.mo72773a(m72785b(interfaceC8798e, i14, i15, c8015g)), c8015g);
    }

    @NonNull
    /* renamed from: b */
    public final InterfaceC24630u<ResourceType> m72785b(InterfaceC8798e<DataType> interfaceC8798e, int i14, int i15, @NonNull C8015g c8015g) throws GlideException {
        List<Throwable> list = (List) C82587k.m260876d(this.f87834d.mo135051a());
        try {
            return m72786c(interfaceC8798e, i14, i15, c8015g, list);
        } finally {
            this.f87834d.mo135052b(list);
        }
    }

    @NonNull
    /* renamed from: c */
    public final InterfaceC24630u<ResourceType> m72786c(InterfaceC8798e<DataType> interfaceC8798e, int i14, int i15, @NonNull C8015g c8015g, List<Throwable> list) throws GlideException {
        int size = this.f87832b.size();
        InterfaceC24630u<ResourceType> interfaceC24630uMo33024a = null;
        for (int i16 = 0; i16 < size; i16++) {
            InterfaceC8017i<DataType, ResourceType> interfaceC8017i = this.f87832b.get(i16);
            try {
                if (interfaceC8017i.mo33025b(interfaceC8798e.mo35254a(), c8015g)) {
                    interfaceC24630uMo33024a = interfaceC8017i.mo33024a(interfaceC8798e.mo35254a(), i14, i15, c8015g);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e14) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + interfaceC8017i, e14);
                }
                list.add(e14);
            }
            if (interfaceC24630uMo33024a != null) {
                break;
            }
        }
        if (interfaceC24630uMo33024a != null) {
            return interfaceC24630uMo33024a;
        }
        throw new GlideException(this.f87835e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f87831a + ", decoders=" + this.f87832b + ", transcoder=" + this.f87833c + '}';
    }
}
