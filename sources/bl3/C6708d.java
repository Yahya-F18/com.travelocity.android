package bl3;

import android.os.Bundle;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.d */
/* loaded from: classes10.dex */
public final class C6708d {

    /* renamed from: a */
    public final Long f35166a;

    /* renamed from: b */
    public final Long f35167b;

    @NonNull
    /* renamed from: a */
    public final Bundle m29062a() {
        Bundle bundle = new Bundle();
        Long l14 = this.f35166a;
        if (l14 != null) {
            bundle.putLong("A", l14.longValue());
        }
        Long l15 = this.f35167b;
        if (l15 != null) {
            bundle.putLong("B", l15.longValue());
        }
        return bundle;
    }
}
