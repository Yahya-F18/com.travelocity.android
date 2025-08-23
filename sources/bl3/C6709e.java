package bl3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.e */
/* loaded from: classes10.dex */
public final class C6709e extends C6720p {

    /* renamed from: b */
    public final C6723s f35168b;

    public /* synthetic */ C6709e(C6724t c6724t, C6725u c6725u) {
        super(8);
        this.f35168b = new C6723s(c6724t.f35227a, null);
    }

    @Override // bl3.C6720p
    @NonNull
    /* renamed from: a */
    public final Bundle mo29063a() {
        Bundle bundleMo29063a = super.mo29063a();
        bundleMo29063a.putBundle("A", this.f35168b.m29119a());
        return bundleMo29063a;
    }
}
