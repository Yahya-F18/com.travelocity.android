package ii3;

import android.os.Bundle;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import di3.C22013a;
import ii3.C34704e;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import ti3.C72602a;
import yh3.C85457d;

/* compiled from: RemoteServiceParametersHelper.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\f\u0010\rJ%\u0010\u000f\u001a\u00020\u000e2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0016\u001a\n \u0014*\u0004\u0018\u00010\u00060\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lii3/d;", "", "<init>", "()V", "Lii3/e$a;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "applicationId", "", "Lyh3/d;", "appEvents", "Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lii3/e$a;Ljava/lang/String;Ljava/util/List;)Landroid/os/Bundle;", "Lorg/json/JSONArray;", "b", "(Ljava/util/List;Ljava/lang/String;)Lorg/json/JSONArray;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Z", "kotlin.jvm.PlatformType", "Ljava/lang/String;", "TAG", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ii3.d */
/* loaded from: classes7.dex */
public final class C34703d {

    /* renamed from: a */
    @NotNull
    public static final C34703d f132000a = new C34703d();

    /* renamed from: b, reason: from kotlin metadata */
    public static final String TAG = C34704e.class.getSimpleName();

    @JvmStatic
    /* renamed from: a */
    public static final Bundle m103426a(@NotNull C34704e.a eventType, @NotNull String applicationId, @NotNull List<C85457d> appEvents) {
        if (C72602a.m228783d(C34703d.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(appEvents, "appEvents");
            Bundle bundle = new Bundle();
            bundle.putString("event", eventType.getCom.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys.EVENT_TYPE java.lang.String());
            bundle.putString("app_id", applicationId);
            if (C34704e.a.CUSTOM_APP_EVENTS != eventType) {
                return bundle;
            }
            JSONArray jSONArrayM103427b = f132000a.m103427b(appEvents, applicationId);
            if (jSONArrayM103427b.length() == 0) {
                return null;
            }
            bundle.putString("custom_events", jSONArrayM103427b.toString());
            return bundle;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C34703d.class);
            return null;
        }
    }

    /* renamed from: b */
    public final JSONArray m103427b(List<C85457d> appEvents, String applicationId) {
        if (C72602a.m228783d(this)) {
            return null;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            List<C85457d> listT1 = CollectionsKt.m123358t1(appEvents);
            C22013a.m64594d(listT1);
            boolean zM103428c = m103428c(applicationId);
            for (C85457d c85457d : listT1) {
                if (!c85457d.m268512g()) {
                    C57569k0 c57569k0 = C57569k0.f228819a;
                    C57569k0.m179928e0(TAG, Intrinsics.m123821p("Event with invalid checksum: ", c85457d));
                } else if (!c85457d.m268513h() || (c85457d.m268513h() && zM103428c)) {
                    jSONArray.put(c85457d.getJsonObject());
                }
            }
            return jSONArray;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return null;
        }
    }

    /* renamed from: c */
    public final boolean m103428c(String applicationId) {
        if (C72602a.m228783d(this)) {
            return false;
        }
        try {
            C57578p c57578pM180042n = C57583t.m180042n(applicationId, false);
            if (c57578pM180042n != null) {
                return c57578pM180042n.getSupportsImplicitLogging();
            }
            return false;
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
            return false;
        }
    }
}
