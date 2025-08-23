package bl3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: bl3.f */
/* loaded from: classes10.dex */
public final class C6710f {

    /* renamed from: a */
    public final C6729y f35169a;

    /* renamed from: b */
    public final String f35170b;

    /* renamed from: c */
    public final Uri f35171c;

    /* renamed from: d */
    public final String f35172d;

    /* renamed from: e */
    public final String f35173e;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.f$a */
    public static final class a {

        /* renamed from: a */
        public final C6727w f35174a = new C6727w();

        /* renamed from: b */
        public String f35175b;

        /* renamed from: c */
        public Uri f35176c;

        /* renamed from: d */
        public String f35177d;

        /* renamed from: e */
        public String f35178e;

        /* renamed from: b */
        public final a m29070b(C6714j c6714j) {
            this.f35174a.m29125a(c6714j);
            return this;
        }

        /* renamed from: c */
        public final a m29071c(Uri uri) {
            this.f35176c = uri;
            return this;
        }

        /* renamed from: d */
        public final a m29072d(String str) {
            this.f35177d = str;
            return this;
        }
    }

    public /* synthetic */ C6710f(a aVar, C6726v c6726v) {
        this.f35169a = new C6729y(aVar.f35174a, null);
        this.f35170b = aVar.f35175b;
        this.f35171c = aVar.f35176c;
        this.f35172d = aVar.f35177d;
        this.f35173e = aVar.f35178e;
    }

    /* renamed from: a */
    public final Bundle m29064a() {
        Bundle bundle = new Bundle();
        bundle.putBundle("A", this.f35169a.m29126a());
        if (!TextUtils.isEmpty(this.f35170b)) {
            bundle.putString("B", this.f35170b);
        }
        Uri uri = this.f35171c;
        if (uri != null) {
            bundle.putParcelable("C", uri);
        }
        if (!TextUtils.isEmpty(this.f35172d)) {
            bundle.putString("D", this.f35172d);
        }
        if (!TextUtils.isEmpty(this.f35173e)) {
            bundle.putString("E", this.f35173e);
        }
        return bundle;
    }
}
