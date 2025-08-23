package dl3;

import androidx.annotation.NonNull;
import bl3.C6703a;
import com.google.android.engage.service.ClusterMetadata;
import com.google.android.gms.common.annotation.KeepForSdk;
import mm3.AbstractC52606n;
import nm3.AbstractC55507l0;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: dl3.a */
/* loaded from: classes10.dex */
public class C22394a {

    /* renamed from: a */
    public final AbstractC55507l0 f77423a;

    /* renamed from: b */
    public final int f77424b;

    /* renamed from: c */
    public final boolean f77425c;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: dl3.a$a */
    public static class a {

        /* renamed from: a */
        public final AbstractC55507l0.a f77426a = AbstractC55507l0.m172898s();

        /* renamed from: b */
        public int f77427b = 0;

        /* renamed from: c */
        public boolean f77428c = false;

        /* renamed from: d */
        public static /* bridge */ /* synthetic */ C6703a m65526d(a aVar) {
            aVar.getClass();
            return null;
        }

        @NonNull
        /* renamed from: a */
        public a m65529a(int i14) {
            this.f77426a.mo172869a(Integer.valueOf(i14));
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C22394a m65530b() {
            return new C22394a(this, null);
        }
    }

    public /* synthetic */ C22394a(a aVar, C22411k c22411k) {
        this.f77423a = aVar.f77426a.m172910k();
        a.m65526d(aVar);
        this.f77424b = aVar.f77427b;
        this.f77425c = aVar.f77428c;
    }

    /* renamed from: a */
    public C6703a m65521a() {
        return null;
    }

    /* renamed from: b */
    public int m65522b() {
        return this.f77424b;
    }

    /* renamed from: c */
    public boolean m65523c() {
        return this.f77425c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    /* renamed from: d */
    public final AbstractC52606n m65524d() {
        if (this.f77423a.isEmpty()) {
            return AbstractC52606n.m165273a();
        }
        C22410j c22410j = new C22410j();
        AbstractC55507l0 abstractC55507l0 = this.f77423a;
        int size = abstractC55507l0.size();
        for (int i14 = 0; i14 < size; i14++) {
            c22410j.m65559a(((Integer) abstractC55507l0.get(i14)).intValue());
        }
        return AbstractC52606n.m165274d(new ClusterMetadata(c22410j));
    }
}
