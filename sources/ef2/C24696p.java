package ef2;

import android.content.Context;
import android.content.SharedPreferences;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: TotalPriceOnboardingPersistenceUtil.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\r\u0010\bJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013R\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00158\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m122960d2 = {"Lef2/p;", "", "<init>", "()V", "Landroid/content/Context;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;)V", "appContext", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;)Z", "e", "", Element.JSON_PROPERTY_KEY, "b", "(Landroid/content/Context;Ljava/lang/String;)Z", "Law3/e0;", "Law3/e0;", "_isDismissed", "Law3/s0;", "Law3/s0;", "d", "()Law3/s0;", "isDismissed", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ef2.p */
/* loaded from: classes19.dex */
public final class C24696p {

    /* renamed from: a */
    @NotNull
    public static final C24696p f88178a = new C24696p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5597e0<Boolean> _isDismissed;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final InterfaceC5625s0<Boolean> isDismissed;

    /* renamed from: d */
    public static final int f88181d;

    static {
        InterfaceC5597e0<Boolean> interfaceC5597e0M25784a = C5629u0.m25784a(Boolean.FALSE);
        _isDismissed = interfaceC5597e0M25784a;
        isDismissed = interfaceC5597e0M25784a;
        f88181d = 8;
    }

    /* renamed from: a */
    public final boolean m73025a(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        return m73026b(appContext, "onboarding_bottom_sheet_dismissed");
    }

    /* renamed from: b */
    public final boolean m73026b(Context context, String key) {
        return context.getSharedPreferences("total_price_onboarding_bottom_sheet_shared_pref", 0).getBoolean(key, false);
    }

    /* renamed from: c */
    public final void m73027c(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        _isDismissed.setValue(Boolean.valueOf(context.getSharedPreferences("total_price_onboarding_bottom_sheet_shared_pref", 0).getBoolean("onboarding_bottom_sheet_dismissed", false)));
    }

    @NotNull
    /* renamed from: d */
    public final InterfaceC5625s0<Boolean> m73028d() {
        return isDismissed;
    }

    /* renamed from: e */
    public final void m73029e(@NotNull Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        SharedPreferences sharedPreferences = appContext.getSharedPreferences("total_price_onboarding_bottom_sheet_shared_pref", 0);
        Intrinsics.m123812g(sharedPreferences);
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        editorEdit.putBoolean("onboarding_bottom_sheet_dismissed", true);
        editorEdit.apply();
        _isDismissed.setValue(Boolean.TRUE);
    }
}
