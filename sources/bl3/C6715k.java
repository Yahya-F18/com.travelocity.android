package bl3;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
@KeepForSdk
/* renamed from: bl3.k */
/* loaded from: classes10.dex */
public final class C6715k extends C6720p {

    /* renamed from: b */
    public final C6723s f35208b;

    /* renamed from: c */
    public final String f35209c;

    /* renamed from: d */
    public final String f35210d;

    /* renamed from: e */
    public final String f35211e;

    /* renamed from: f */
    public final Uri f35212f;

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    @KeepForSdk
    /* renamed from: bl3.k$a */
    public static final class a {

        /* renamed from: a */
        public String f35213a;

        /* renamed from: b */
        public String f35214b;

        /* renamed from: c */
        public String f35215c;

        /* renamed from: d */
        public Uri f35216d;

        /* renamed from: e */
        public final C6721q f35217e = new C6721q();

        @NonNull
        /* renamed from: a */
        public a m29105a(@NonNull AbstractC6711g abstractC6711g) {
            this.f35217e.m29118b(abstractC6711g);
            return this;
        }

        @NonNull
        /* renamed from: b */
        public C6715k m29106b() {
            return new C6715k(this, null);
        }

        @NonNull
        /* renamed from: c */
        public a m29107c(@NonNull Uri uri) {
            this.f35216d = uri;
            return this;
        }

        @NonNull
        /* renamed from: d */
        public a m29108d(@NonNull String str) {
            this.f35213a = str;
            return this;
        }
    }

    public /* synthetic */ C6715k(a aVar, C6717m c6717m) {
        super(1);
        this.f35208b = new C6723s(aVar.f35217e, null);
        this.f35209c = aVar.f35213a;
        this.f35210d = aVar.f35214b;
        this.f35211e = aVar.f35215c;
        this.f35212f = aVar.f35216d;
    }

    @Override // bl3.C6720p
    @NonNull
    /* renamed from: a */
    public final Bundle mo29063a() {
        Bundle bundleMo29063a = super.mo29063a();
        bundleMo29063a.putBundle("A", this.f35208b.m29119a());
        if (!TextUtils.isEmpty(this.f35209c)) {
            bundleMo29063a.putString("B", this.f35209c);
        }
        if (!TextUtils.isEmpty(this.f35210d)) {
            bundleMo29063a.putString("C", this.f35210d);
        }
        if (!TextUtils.isEmpty(this.f35211e)) {
            bundleMo29063a.putString("E", this.f35211e);
        }
        Uri uri = this.f35212f;
        if (uri != null) {
            bundleMo29063a.putParcelable("D", uri);
        }
        return bundleMo29063a;
    }
}
