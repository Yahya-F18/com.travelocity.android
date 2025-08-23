package ii3;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41081x;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import yh3.C85457d;

/* compiled from: OnDeviceProcessingManager.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\"\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J#\u0010\u000b\u001a\u00020\n2\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00070\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lii3/c;", "", "<init>", "()V", "", "d", "()Z", "", "applicationId", "preferencesName", "", "g", "(Ljava/lang/String;Ljava/lang/String;)V", "Lyh3/d;", "event", "e", "(Ljava/lang/String;Lyh3/d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyh3/d;)Z", "", "b", "Ljava/util/Set;", "ALLOWED_IMPLICIT_EVENTS", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ii3.c */
/* loaded from: classes7.dex */
public final class C34702c {

    /* renamed from: a */
    @NotNull
    public static final C34702c f131998a = new C34702c();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> ALLOWED_IMPLICIT_EVENTS = C41081x.m123634j("fb_mobile_purchase", "StartTrial", "Subscribe");

    @JvmStatic
    /* renamed from: d */
    public static final boolean m103420d() {
        if (C72602a.m228783d(C34702c.class)) {
            return false;
        }
        try {
            if (!C18749v.m49456z(C18749v.m49442l()) && !C57569k0.m179916U()) {
                if (C34704e.m103429b()) {
                    return true;
                }
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34702c.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final void m103421e(@NotNull final String applicationId, @NotNull final C85457d event) {
        if (C72602a.m228783d(C34702c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(event, "event");
            if (f131998a.m103425c(event)) {
                C18749v.m49450t().execute(new Runnable() { // from class: ii3.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        C34702c.m103422f(applicationId, event);
                    }
                });
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34702c.class);
        }
    }

    /* renamed from: f */
    public static final void m103422f(String applicationId, C85457d event) {
        if (C72602a.m228783d(C34702c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(applicationId, "$applicationId");
            Intrinsics.checkNotNullParameter(event, "$event");
            C34704e c34704e = C34704e.f132002a;
            C34704e.m103430c(applicationId, C41062e.m123518e(event));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34702c.class);
        }
    }

    @JvmStatic
    /* renamed from: g */
    public static final void m103423g(final String applicationId, final String preferencesName) {
        if (C72602a.m228783d(C34702c.class)) {
            return;
        }
        try {
            final Context contextM49442l = C18749v.m49442l();
            if (contextM49442l == null || applicationId == null || preferencesName == null) {
                return;
            }
            C18749v.m49450t().execute(new Runnable() { // from class: ii3.b
                @Override // java.lang.Runnable
                public final void run() {
                    C34702c.m103424h(contextM49442l, preferencesName, applicationId);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34702c.class);
        }
    }

    /* renamed from: h */
    public static final void m103424h(Context context, String str, String str2) {
        if (C72602a.m228783d(C34702c.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "$context");
            SharedPreferences sharedPreferences = context.getSharedPreferences(str, 0);
            String strM123821p = Intrinsics.m123821p(str2, "pingForOnDevice");
            if (sharedPreferences.getLong(strM123821p, 0L) == 0) {
                C34704e.m103431e(str2);
                SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                editorEdit.putLong(strM123821p, System.currentTimeMillis());
                editorEdit.apply();
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34702c.class);
        }
    }

    /* renamed from: c */
    public final boolean m103425c(C85457d event) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            return !event.m268513h() || (event.m268513h() && ALLOWED_IMPLICIT_EVENTS.contains(event.getName()));
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
