package ie0;

import androidx.annotation.NonNull;
import ce0.C8015g;
import ce0.InterfaceC8013e;
import com.bumptech.glide.load.data.InterfaceC8797d;
import java.util.Collections;
import java.util.List;
import xe0.C82587k;

/* compiled from: ModelLoader.java */
/* renamed from: ie0.n */
/* loaded from: classes17.dex */
public interface InterfaceC34162n<Model, Data> {

    /* compiled from: ModelLoader.java */
    /* renamed from: ie0.n$a */
    public static class a<Data> {

        /* renamed from: a */
        public final InterfaceC8013e f129725a;

        /* renamed from: b */
        public final List<InterfaceC8013e> f129726b;

        /* renamed from: c */
        public final InterfaceC8797d<Data> f129727c;

        public a(@NonNull InterfaceC8013e interfaceC8013e, @NonNull InterfaceC8797d<Data> interfaceC8797d) {
            this(interfaceC8013e, Collections.EMPTY_LIST, interfaceC8797d);
        }

        public a(@NonNull InterfaceC8013e interfaceC8013e, @NonNull List<InterfaceC8013e> list, @NonNull InterfaceC8797d<Data> interfaceC8797d) {
            this.f129725a = (InterfaceC8013e) C82587k.m260876d(interfaceC8013e);
            this.f129726b = (List) C82587k.m260876d(list);
            this.f129727c = (InterfaceC8797d) C82587k.m260876d(interfaceC8797d);
        }
    }

    /* renamed from: a */
    boolean mo101735a(@NonNull Model model);

    /* renamed from: b */
    a<Data> mo101736b(@NonNull Model model, int i14, int i15, @NonNull C8015g c8015g);
}
