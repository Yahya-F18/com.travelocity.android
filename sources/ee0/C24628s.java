package ee0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import com.bumptech.glide.load.data.InterfaceC8798e;
import com.bumptech.glide.load.engine.GlideException;
import ee0.C24618i;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p397l3.InterfaceC42823f;
import xe0.C82587k;

/* compiled from: LoadPath.java */
/* renamed from: ee0.s */
/* loaded from: classes17.dex */
public class C24628s<Data, ResourceType, Transcode> {

    /* renamed from: a */
    public final Class<Data> f87918a;

    /* renamed from: b */
    public final InterfaceC42823f<List<Throwable>> f87919b;

    /* renamed from: c */
    public final List<? extends C24618i<Data, ResourceType, Transcode>> f87920c;

    /* renamed from: d */
    public final String f87921d;

    public C24628s(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<C24618i<Data, ResourceType, Transcode>> list, InterfaceC42823f<List<Throwable>> interfaceC42823f) {
        this.f87918a = cls;
        this.f87919b = interfaceC42823f;
        this.f87920c = (List) C82587k.m260875c(list);
        this.f87921d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public InterfaceC24630u<Transcode> m72840a(InterfaceC8798e<Data> interfaceC8798e, @NonNull C8015g c8015g, int i14, int i15, C24618i.a<ResourceType> aVar) throws GlideException {
        List<Throwable> list = (List) C82587k.m260876d(this.f87919b.mo135051a());
        try {
            return m72841b(interfaceC8798e, c8015g, i14, i15, aVar, list);
        } finally {
            this.f87919b.mo135052b(list);
        }
    }

    /* renamed from: b */
    public final InterfaceC24630u<Transcode> m72841b(InterfaceC8798e<Data> interfaceC8798e, @NonNull C8015g c8015g, int i14, int i15, C24618i.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f87920c.size();
        InterfaceC24630u<Transcode> interfaceC24630uM72784a = null;
        for (int i16 = 0; i16 < size; i16++) {
            try {
                interfaceC24630uM72784a = this.f87920c.get(i16).m72784a(interfaceC8798e, i14, i15, c8015g, aVar);
            } catch (GlideException e14) {
                list.add(e14);
            }
            if (interfaceC24630uM72784a != null) {
                break;
            }
        }
        if (interfaceC24630uM72784a != null) {
            return interfaceC24630uM72784a;
        }
        throw new GlideException(this.f87921d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f87920c.toArray()) + '}';
    }
}
