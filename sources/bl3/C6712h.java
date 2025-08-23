package bl3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.h */
/* loaded from: classes10.dex */
public final class C6712h extends C6720p {

    /* renamed from: b */
    public final C6723s f35180b;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.h$a */
    public static final class a {

        /* renamed from: a */
        public final C6721q f35181a = new C6721q();

        @NonNull
        /* renamed from: a */
        public a m29075a(@NonNull AbstractC6711g abstractC6711g) {
            this.f35181a.m29118b(abstractC6711g);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C6712h m29076b() {
            return new C6712h(this, null);
        }
    }

    public /* synthetic */ C6712h(a aVar, C6730z c6730z) {
        super(2);
        this.f35180b = new C6723s(aVar.f35181a, null);
    }

    @Override // bl3.C6720p
    @NonNull
    /* renamed from: a */
    public final Bundle mo29063a() {
        Bundle bundleMo29063a = super.mo29063a();
        bundleMo29063a.putBundle("A", this.f35180b.m29119a());
        return bundleMo29063a;
    }
}
