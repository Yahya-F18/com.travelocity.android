package zb2;

import android.content.Context;
import android.content.SharedPreferences;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.salesforce.marketingcloud.messages.iam.C20236j;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.AbstractC74583o;
import w12.EnumC78671a;

/* compiled from: PricingCoachMarkPersistenceUtil.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010\u000e\n\u0002\b\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0014\u001a\u00020\u000b¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u000b¢\u0006\u0004\b\u0018\u0010\u0016J\u0015\u0010\u0019\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\bJ\u001f\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ'\u0010$\u001a\u00020\u000b2\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010%J'\u0010&\u001a\u00020\u00112\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0011H\u0002¢\u0006\u0004\b&\u0010'J'\u0010)\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020\u0011H\u0002¢\u0006\u0004\b)\u0010*J'\u0010+\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00042\u0006\u0010\"\u001a\u00020!2\u0006\u0010(\u001a\u00020\u000bH\u0002¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lzb2/g0;", "", "<init>", "()V", "Landroid/content/Context;", "appContext", "", "e", "(Landroid/content/Context;)V", "Ltz2/o;", "experimentProvider", "", "i", "(Landroid/content/Context;Ltz2/o;)Z", "isSrp", "g", "(Landroid/content/Context;Z)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)I", C20236j.f69127f, "j", "(Landroid/content/Context;Z)V", "trafficRecorded", "l", "b", "(Landroid/content/Context;)Z", "h", PhoneLaunchActivity.TAG, "count", "k", "(Landroid/content/Context;I)V", "context", "", Element.JSON_PROPERTY_KEY, "defaultValue", "d", "(Landroid/content/Context;Ljava/lang/String;Z)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Ljava/lang/String;I)I", "value", "m", "(Landroid/content/Context;Ljava/lang/String;I)V", "n", "(Landroid/content/Context;Ljava/lang/String;Z)V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb2.g0 */
/* loaded from: classes19.dex */
public final class C87042g0 {

    /* renamed from: a */
    @NotNull
    public static final C87042g0 f359895a = new C87042g0();

    /* renamed from: a */
    public final int m273243a(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return m273245c(appContext, "attach_marketing_coach_mark_count", 0);
    }

    /* renamed from: b */
    public final boolean m273244b(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return m273246d(appContext, "california_coach_mark_traffic", false);
    }

    /* renamed from: c */
    public final int m273245c(Context context, String key, int defaultValue) {
        return context.getSharedPreferences("california_pricing_coach_mark_shared_pref", 0).getInt(key, defaultValue);
    }

    /* renamed from: d */
    public final boolean m273246d(Context context, String key, boolean defaultValue) {
        return context.getSharedPreferences("california_pricing_coach_mark_shared_pref", 0).getBoolean(key, defaultValue);
    }

    /* renamed from: e */
    public final void m273247e(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m273248f(appContext);
    }

    /* renamed from: f */
    public final void m273248f(Context appContext) {
        m273253k(appContext, m273243a(appContext) + 1);
    }

    /* renamed from: g */
    public final boolean m273249g(@NotNull Context appContext, boolean isSrp) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return m273250h(appContext, isSrp);
    }

    /* renamed from: h */
    public final boolean m273250h(Context appContext, boolean isSrp) {
        boolean z14 = m273243a(appContext) < 1;
        if (isSrp) {
            return z14;
        }
        return z14 && !m273246d(appContext, "attach_marketing_coach_dismissed_on_srp", false);
    }

    /* renamed from: i */
    public final boolean m273251i(@NotNull Context appContext, @NotNull AbstractC74583o experimentProvider) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(experimentProvider, "experimentProvider");
        return experimentProvider.resolveExperimentAndLog(EnumC78671a.f322429N2.getId()).isVariant1() && m273250h(appContext, false);
    }

    /* renamed from: j */
    public final void m273252j(@NotNull Context appContext, boolean dismissed) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m273256n(appContext, "attach_marketing_coach_dismissed_on_srp", dismissed);
    }

    /* renamed from: k */
    public final void m273253k(Context appContext, int count) {
        m273255m(appContext, "attach_marketing_coach_mark_count", count);
    }

    /* renamed from: l */
    public final void m273254l(@NotNull Context appContext, boolean trafficRecorded) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        m273256n(appContext, "california_coach_mark_traffic", trafficRecorded);
    }

    /* renamed from: m */
    public final void m273255m(Context context, String key, int value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("california_pricing_coach_mark_shared_pref", 0).edit();
        editorEdit.putInt(key, value);
        editorEdit.apply();
    }

    /* renamed from: n */
    public final void m273256n(Context context, String key, boolean value) {
        SharedPreferences.Editor editorEdit = context.getSharedPreferences("california_pricing_coach_mark_shared_pref", 0).edit();
        editorEdit.putBoolean(key, value);
        editorEdit.apply();
    }
}
