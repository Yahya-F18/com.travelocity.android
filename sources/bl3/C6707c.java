package bl3;

import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.c */
/* loaded from: classes10.dex */
public final class C6707c {

    /* renamed from: a */
    public final String f35164a;

    /* renamed from: b */
    public final C6714j f35165b;

    @NonNull
    /* renamed from: a */
    public final Bundle m29061a() {
        Bundle bundle = new Bundle();
        if (!TextUtils.isEmpty(this.f35164a)) {
            bundle.putString("A", this.f35164a);
        }
        C6714j c6714j = this.f35165b;
        if (c6714j != null) {
            bundle.putBundle("B", c6714j.m29089a());
        }
        return bundle;
    }
}
