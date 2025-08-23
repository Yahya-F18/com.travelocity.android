package ac2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import ke.UiToggle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShopWithPointsToggleData.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u0004\u0018\u00010\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\n\u001a\u00020\u0004*\u00020\u0000H\u0000¢\u0006\u0004\b\n\u0010\u0006¨\u0006\u000b"}, m122960d2 = {"Lke/i4;", "Lac2/b;", "d", "(Lke/i4;)Lac2/b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/i4;)Ljava/lang/String;", "Lke/l;", "b", "(Lke/i4;)Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ac2.c */
/* loaded from: classes19.dex */
public final class C0648c {
    @NotNull
    /* renamed from: a */
    public static final String m2053a(@NotNull UiToggle uiToggle) {
        Intrinsics.checkNotNullParameter(uiToggle, "<this>");
        String checkedAccessibilityLabel = uiToggle.getChecked() ? uiToggle.getCheckedAccessibilityLabel() : uiToggle.getUncheckedAccessibilityLabel();
        return checkedAccessibilityLabel == null ? "" : checkedAccessibilityLabel;
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m2054b(@NotNull UiToggle uiToggle) {
        Intrinsics.checkNotNullParameter(uiToggle, "<this>");
        if (uiToggle.getChecked()) {
            UiToggle.UncheckedAnalytics uncheckedAnalytics = uiToggle.getUncheckedAnalytics();
            if (uncheckedAnalytics != null) {
                return uncheckedAnalytics.getClientSideAnalytics();
            }
            return null;
        }
        UiToggle.CheckedAnalytics checkedAnalytics = uiToggle.getCheckedAnalytics();
        if (checkedAnalytics != null) {
            return checkedAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final String m2055c(@NotNull UiToggle uiToggle) {
        Intrinsics.checkNotNullParameter(uiToggle, "<this>");
        return uiToggle.getChecked() ? uiToggle.getCheckedLabel() : uiToggle.getUncheckedLabel();
    }

    @NotNull
    /* renamed from: d */
    public static final ShopWithPointsToggleData m2056d(@NotNull UiToggle uiToggle) {
        Intrinsics.checkNotNullParameter(uiToggle, "<this>");
        return new ShopWithPointsToggleData(uiToggle.getChecked(), m2053a(uiToggle), m2054b(uiToggle), m2055c(uiToggle), uiToggle.getEnabled());
    }
}
