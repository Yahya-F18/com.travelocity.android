package ki3;

import android.app.Activity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import gi3.C30159f;
import hi3.C32186f;
import java.io.File;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57578p;
import oi3.C57583t;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONObject;
import ti3.C72602a;

/* compiled from: SuggestedEventsManager.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010#\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0003J\u0017\u0010\b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u000f\u0010\u000eJ\u0019\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\nH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0013\u0010\u0003R\u0014\u0010\u0016\u001a\u00020\u00148\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0015R\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001a\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\n0\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001c"}, m122960d2 = {"Lki3/e;", "", "<init>", "()V", "", "b", "Landroid/app/Activity;", "activity", "h", "(Landroid/app/Activity;)V", "", "event", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "e", "rawSuggestedEventSetting", "g", "(Ljava/lang/String;)V", "d", "Ljava/util/concurrent/atomic/AtomicBoolean;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "enabled", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Set;", "productionEvents", "eligibleEvents", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: ki3.e */
/* loaded from: classes7.dex */
public final class C40538e {

    /* renamed from: a */
    @NotNull
    public static final C40538e f157806a = new C40538e();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final AtomicBoolean enabled = new AtomicBoolean(false);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> productionEvents = new LinkedHashSet();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Set<String> eligibleEvents = new LinkedHashSet();

    @JvmStatic
    /* renamed from: b */
    public static final synchronized void m121767b() {
        if (C72602a.m228783d(C40538e.class)) {
            return;
        }
        try {
            C18749v.m49450t().execute(new Runnable() { // from class: ki3.d
                @Override // java.lang.Runnable
                public final void run() {
                    C40538e.m121768c();
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40538e.class);
        }
    }

    /* renamed from: c */
    public static final void m121768c() {
        if (C72602a.m228783d(C40538e.class)) {
            return;
        }
        try {
            AtomicBoolean atomicBoolean = enabled;
            if (atomicBoolean.get()) {
                return;
            }
            atomicBoolean.set(true);
            f157806a.m121772d();
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40538e.class);
        }
    }

    @JvmStatic
    /* renamed from: e */
    public static final boolean m121769e(@NotNull String event) {
        if (C72602a.m228783d(C40538e.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return eligibleEvents.contains(event);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40538e.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: f */
    public static final boolean m121770f(@NotNull String event) {
        if (C72602a.m228783d(C40538e.class)) {
            return false;
        }
        try {
            Intrinsics.checkNotNullParameter(event, "event");
            return productionEvents.contains(event);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40538e.class);
            return false;
        }
    }

    @JvmStatic
    /* renamed from: h */
    public static final void m121771h(@NotNull Activity activity) {
        if (C72602a.m228783d(C40538e.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(activity, "activity");
            try {
                if (!enabled.get() || !C40534a.m121746f() || (productionEvents.isEmpty() && eligibleEvents.isEmpty())) {
                    ViewTreeObserverOnGlobalLayoutListenerC40540g.INSTANCE.m121783b(activity);
                    return;
                }
                ViewTreeObserverOnGlobalLayoutListenerC40540g.INSTANCE.m121782a(activity);
            } catch (Exception unused) {
            }
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C40538e.class);
        }
    }

    /* renamed from: d */
    public final void m121772d() {
        String suggestedEventsSetting;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            C57583t c57583t = C57583t.f228915a;
            C57578p c57578pM180042n = C57583t.m180042n(C18749v.m49443m(), false);
            if (c57578pM180042n != null && (suggestedEventsSetting = c57578pM180042n.getSuggestedEventsSetting()) != null) {
                m121773g(suggestedEventsSetting);
                if (productionEvents.isEmpty() && eligibleEvents.isEmpty()) {
                    return;
                }
                C32186f c32186f = C32186f.f121000a;
                File fileM95276l = C32186f.m95276l(C32186f.a.MTML_APP_EVENT_PREDICTION);
                if (fileM95276l == null) {
                    return;
                }
                C40534a.m121745d(fileM95276l);
                Activity activityM89994l = C30159f.m89994l();
                if (activityM89994l != null) {
                    m121771h(activityM89994l);
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }

    /* renamed from: g */
    public final void m121773g(String rawSuggestedEventSetting) {
        JSONArray jSONArray;
        int length;
        JSONArray jSONArray2;
        int length2;
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(rawSuggestedEventSetting);
            int i14 = 0;
            if (jSONObject.has("production_events") && (length2 = (jSONArray2 = jSONObject.getJSONArray("production_events")).length()) > 0) {
                int i15 = 0;
                while (true) {
                    int i16 = i15 + 1;
                    Set<String> set = productionEvents;
                    String string = jSONArray2.getString(i15);
                    Intrinsics.checkNotNullExpressionValue(string, "jsonArray.getString(i)");
                    set.add(string);
                    if (i16 >= length2) {
                        break;
                    } else {
                        i15 = i16;
                    }
                }
            }
            if (!jSONObject.has("eligible_for_prediction_events") || (length = (jSONArray = jSONObject.getJSONArray("eligible_for_prediction_events")).length()) <= 0) {
                return;
            }
            while (true) {
                int i17 = i14 + 1;
                Set<String> set2 = eligibleEvents;
                String string2 = jSONArray.getString(i14);
                Intrinsics.checkNotNullExpressionValue(string2, "jsonArray.getString(i)");
                set2.add(string2);
                if (i17 >= length) {
                    return;
                } else {
                    i14 = i17;
                }
            }
        } catch (Exception unused) {
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
