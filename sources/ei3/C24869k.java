package ei3;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oi3.C57570l;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;

/* compiled from: InAppPurchaseManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0003J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\f\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u000b¨\u0006\r"}, m122960d2 = {"Lei3/k;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "enabled", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ei3.k */
/* loaded from: classes7.dex */
public final class C24869k {

    /* renamed from: a */
    @NotNull
    public static final C24869k f89180a = new C24869k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean enabled = new AtomicBoolean(false);

    @JvmStatic
    /* renamed from: a */
    public static final void m73802a() {
        if (C72602a.m228783d(C24869k.class)) {
            return;
        }
        try {
            enabled.set(true);
            m73803b();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24869k.class);
        }
    }

    @JvmStatic
    /* renamed from: b */
    public static final void m73803b() {
        if (C72602a.m228783d(C24869k.class)) {
            return;
        }
        try {
            if (enabled.get()) {
                if (f89180a.m73804c()) {
                    C57570l c57570l = C57570l.f228827a;
                    if (C57570l.m179982g(C57570l.b.IapLoggingLib2)) {
                        C24864f c24864f = C24864f.f89139a;
                        C24864f.m73746d(C18749v.m49442l());
                        return;
                    }
                }
                C24859a.m73736g();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C24869k.class);
        }
    }

    /* renamed from: c */
    public final boolean m73804c() {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            Context contextM49442l = C18749v.m49442l();
            ApplicationInfo applicationInfo = contextM49442l.getPackageManager().getApplicationInfo(contextM49442l.getPackageName(), 128);
            Intrinsics.checkNotNullExpressionValue(applicationInfo, "context.packageManager.getApplicationInfo(\n              context.packageName, PackageManager.GET_META_DATA)");
            String string = applicationInfo.metaData.getString("com.google.android.play.billingclient.version");
            if (string == null) {
                return false;
            }
            return Integer.parseInt((String) StringsKt.split$default(string, new String[]{TypeaheadConstants.DOT_VALUE}, false, 3, 2, null).get(0)) >= 2;
        } catch (Exception unused) {
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
