package oi3;

import android.os.RemoteException;
import com.android.installreferrer.api.InstallReferrerClient;
import com.android.installreferrer.api.InstallReferrerStateListener;
import com.android.installreferrer.api.ReferrerDetails;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: InstallReferrerUtil.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001\u000fB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u000f\u0010\n\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\n\u0010\u0003R\u0014\u0010\u000e\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, m122960d2 = {"Loi3/w;", "", "<init>", "()V", "Loi3/w$a;", "callback", "", "d", "(Loi3/w$a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "", "b", "()Z", "isUpdated", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: oi3.w */
/* loaded from: classes8.dex */
public final class C57586w {

    /* renamed from: a */
    @NotNull
    public static final C57586w f228933a = new C57586w();

    /* compiled from: InstallReferrerUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bæ\u0080\u0001\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Loi3/w$a;", "", "", "s", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.w$a */
    public interface a {
        /* renamed from: a */
        void mo180057a(String s14);
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m180053d(@NotNull a callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        C57586w c57586w = f228933a;
        if (c57586w.m180054b()) {
            return;
        }
        c57586w.m180055c(callback);
    }

    /* renamed from: b */
    public final boolean m180054b() {
        return C18749v.m49442l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).getBoolean("is_referrer_updated", false);
    }

    /* renamed from: c */
    public final void m180055c(a callback) {
        InstallReferrerClient installReferrerClientBuild = InstallReferrerClient.newBuilder(C18749v.m49442l()).build();
        try {
            installReferrerClientBuild.startConnection(new b(installReferrerClientBuild, callback));
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    public final void m180056e() {
        C18749v.m49442l().getSharedPreferences("com.facebook.sdk.appEventPreferences", 0).edit().putBoolean("is_referrer_updated", true).apply();
    }

    /* compiled from: InstallReferrerUtil.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0017¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"oi3/w$b", "Lcom/android/installreferrer/api/InstallReferrerStateListener;", "", "responseCode", "", "onInstallReferrerSetupFinished", "(I)V", "onInstallReferrerServiceDisconnected", "()V", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: oi3.w$b */
    public static final class b implements InstallReferrerStateListener {

        /* renamed from: a */
        public final /* synthetic */ InstallReferrerClient f228934a;

        /* renamed from: b */
        public final /* synthetic */ a f228935b;

        public b(InstallReferrerClient installReferrerClient, a aVar) {
            this.f228934a = installReferrerClient;
            this.f228935b = aVar;
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerSetupFinished(int responseCode) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                if (responseCode != 0) {
                    if (responseCode != 2) {
                        return;
                    }
                    C57586w.f228933a.m180056e();
                    return;
                }
                try {
                    ReferrerDetails installReferrer = this.f228934a.getInstallReferrer();
                    Intrinsics.checkNotNullExpressionValue(installReferrer, "{\n                      referrerClient.installReferrer\n                    }");
                    String installReferrer2 = installReferrer.getInstallReferrer();
                    if (installReferrer2 != null && (StringsKt.m130301U(installReferrer2, "fb", false, 2, null) || StringsKt.m130301U(installReferrer2, "facebook", false, 2, null))) {
                        this.f228935b.mo180057a(installReferrer2);
                    }
                    C57586w.f228933a.m180056e();
                } catch (RemoteException unused) {
                }
            } catch (Throwable th4) {
                C72602a.m228781b(th4, this);
            }
        }

        @Override // com.android.installreferrer.api.InstallReferrerStateListener
        public void onInstallReferrerServiceDisconnected() {
        }
    }
}
