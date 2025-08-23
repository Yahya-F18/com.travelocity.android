package bl3;

import android.net.Uri;
import android.os.Bundle;
import androidx.annotation.NonNull;
import bl3.C6710f;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.l */
/* loaded from: classes10.dex */
public final class C6716l extends AbstractC6711g {

    /* renamed from: b */
    public final C6710f f35218b;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    /* renamed from: bl3.l$a */
    public static final class a {

        /* renamed from: a */
        public final C6710f.a f35219a = new C6710f.a();

        @NonNull
        /* renamed from: a */
        public a m29110a(@NonNull C6714j c6714j) {
            this.f35219a.m29070b(c6714j);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C6716l m29111b() {
            return new C6716l(this, null);
        }

        @NonNull
        /* renamed from: c */
        public a m29112c(@NonNull Uri uri) {
            this.f35219a.m29071c(uri);
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m29113d(@NonNull String str) {
            this.f35219a.m29072d(str);
            return this;
        }
    }

    public /* synthetic */ C6716l(a aVar, C6718n c6718n) {
        super(23);
        this.f35218b = new C6710f(aVar.f35219a, null);
    }

    @Override // bl3.AbstractC6711g
    @NonNull
    /* renamed from: b */
    public final Bundle mo29044b() {
        Bundle bundleMo29044b = super.mo29044b();
        bundleMo29044b.putBundle("A", this.f35218b.m29064a());
        return bundleMo29044b;
    }
}
