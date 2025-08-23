package nw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p551qt.UniversalProfileCallPhoneNumberActionFragment;
import p551qt.UniversalProfileShowSheetActionFragment;
import tm.UniversalProfileAnalyticEvent;
import tm.UniversalProfileInteractionAnalyticEvent;
import tm.UniversalProfileRedirectAction;

/* compiled from: GetEventExtention.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a3\u0010\u000e\u001a\u0004\u0018\u00010\u0005*\u00020\b2\u0016\u0010\f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\n¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Ltm/tb;", "Ltm/u1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ltm/tb;)Ltm/u1;", "Lqt/h0;", "Ltm/o9;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lqt/h0;)Ltm/o9;", "Lqt/f;", "", "", "Lqt/f$a;", "analyticsMap", "eventName", "b", "(Lqt/f;Ljava/util/Map;Ljava/lang/String;)Ltm/o9;", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nw1.f */
/* loaded from: classes18.dex */
public final class C56326f {
    /* renamed from: a */
    public static final UniversalProfileAnalyticEvent m175509a(@NotNull UniversalProfileRedirectAction universalProfileRedirectAction) {
        Intrinsics.checkNotNullParameter(universalProfileRedirectAction, "<this>");
        UniversalProfileRedirectAction.Analytic analytic = (UniversalProfileRedirectAction.Analytic) CollectionsKt.firstOrNull(universalProfileRedirectAction.m231911a());
        if (analytic != null) {
            return analytic.getUniversalProfileAnalyticEvent();
        }
        return null;
    }

    /* renamed from: b */
    public static final UniversalProfileInteractionAnalyticEvent m175510b(@NotNull UniversalProfileCallPhoneNumberActionFragment universalProfileCallPhoneNumberActionFragment, Map<String, UniversalProfileCallPhoneNumberActionFragment.Analytic> map, @NotNull String eventName) {
        Intrinsics.checkNotNullParameter(universalProfileCallPhoneNumberActionFragment, "<this>");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        UniversalProfileCallPhoneNumberActionFragment.Analytic analytic = map != null ? map.get(eventName) : null;
        if (analytic != null) {
            return analytic.getUniversalProfileInteractionAnalyticEvent();
        }
        return null;
    }

    /* renamed from: c */
    public static final UniversalProfileInteractionAnalyticEvent m175511c(@NotNull UniversalProfileShowSheetActionFragment universalProfileShowSheetActionFragment) {
        Intrinsics.checkNotNullParameter(universalProfileShowSheetActionFragment, "<this>");
        UniversalProfileShowSheetActionFragment.Analytic analytic = (UniversalProfileShowSheetActionFragment.Analytic) CollectionsKt.firstOrNull(universalProfileShowSheetActionFragment.m196210a());
        if (analytic != null) {
            return analytic.getUniversalProfileInteractionAnalyticEvent();
        }
        return null;
    }
}
