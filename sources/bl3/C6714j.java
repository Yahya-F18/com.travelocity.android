package bl3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.j */
/* loaded from: classes10.dex */
public final class C6714j {

    /* renamed from: a */
    public final Uri f35196a;

    /* renamed from: b */
    public final int f35197b;

    /* renamed from: c */
    public final int f35198c;

    /* renamed from: d */
    public final String f35199d;

    /* renamed from: e */
    public final int f35200e;

    /* renamed from: f */
    public final int f35201f;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.j$a */
    public static final class a {

        /* renamed from: a */
        public Uri f35202a;

        /* renamed from: d */
        public String f35205d;

        /* renamed from: b */
        public int f35203b = -1;

        /* renamed from: c */
        public int f35204c = -1;

        /* renamed from: e */
        public int f35206e = 0;

        /* renamed from: f */
        public int f35207f = 0;

        @NonNull
        /* renamed from: a */
        public C6714j m29096a() {
            return new C6714j(this, null);
        }

        @NonNull
        /* renamed from: b */
        public a m29097b(int i14) {
            this.f35203b = i14;
            return this;
        }

        @NonNull
        /* renamed from: c */
        public a m29098c(@NonNull Uri uri) {
            this.f35202a = uri;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m29099d(int i14) {
            this.f35204c = i14;
            return this;
        }
    }

    public /* synthetic */ C6714j(a aVar, C6706b0 c6706b0) {
        this.f35196a = aVar.f35202a;
        this.f35197b = aVar.f35203b;
        this.f35198c = aVar.f35204c;
        this.f35199d = aVar.f35205d;
        this.f35200e = aVar.f35206e;
        this.f35201f = aVar.f35207f;
    }

    @NonNull
    /* renamed from: a */
    public final Bundle m29089a() {
        Bundle bundle = new Bundle();
        Uri uri = this.f35196a;
        if (uri != null) {
            bundle.putParcelable("A", uri);
        }
        bundle.putInt("B", this.f35197b);
        bundle.putInt("C", this.f35198c);
        bundle.putInt("E", this.f35200e);
        bundle.putInt("F", this.f35201f);
        if (!TextUtils.isEmpty(this.f35199d)) {
            bundle.putString("D", this.f35199d);
        }
        return bundle;
    }
}
