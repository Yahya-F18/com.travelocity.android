package dl3;

import androidx.annotation.NonNull;
import bl3.C6715k;
import com.google.android.gms.common.annotation.KeepForSdk;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: dl3.c */
/* loaded from: classes10.dex */
public class C22398c {

    /* renamed from: a */
    public final AbstractC55507l0 f77436a;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: dl3.c$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC55507l0.a f77437a = AbstractC55507l0.m172898s();

        @NonNull
        /* renamed from: a */
        public a m65537a(@NonNull C6715k c6715k) {
            this.f77437a.mo172869a(c6715k);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C22398c m65538b() {
            return new C22398c(this, null);
        }
    }

    public /* synthetic */ C22398c(a aVar, C22414n c22414n) {
        this.f77436a = aVar.f77437a.m172910k();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final C22408h m65535a() {
        C22406g c22406g = new C22406g();
        AbstractC55507l0 abstractC55507l0 = this.f77436a;
        int size = abstractC55507l0.size();
        for (int i14 = 0; i14 < size; i14++) {
            c22406g.m65557a((C6715k) abstractC55507l0.get(i14));
        }
        return new C22408h(c22406g);
    }
}
