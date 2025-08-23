package bl3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.g */
/* loaded from: classes10.dex */
public abstract class AbstractC6711g {

    /* renamed from: a */
    public final int f35179a;

    public AbstractC6711g(int i14) {
        this.f35179a = i14;
    }

    /* renamed from: a */
    public int m29073a() {
        return this.f35179a;
    }

    @NonNull
    /* renamed from: b */
    public Bundle mo29044b() {
        Bundle bundle = new Bundle();
        bundle.putInt("E_T", m29073a());
        return bundle;
    }
}
