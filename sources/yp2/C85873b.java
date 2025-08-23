package yp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCardinalLocalizedText;
import ge.EgdsLocalizedText;
import ke.ClientSideAnalytics;
import kotlin.C73824t;
import kotlin.Metadata;
import l10.ClientSideImpressionEventAnalyticsFragment;
import l10.EGDSErrorSummaryFragment;

/* compiled from: ErrorSummaryUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003\"\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"Ll10/j;", "Lge/t1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/j;)Lge/t1;", "cardinalLocalizedText", "Lke/l;", "b", "(Ll10/j;)Lke/l;", "errorImpressionAnalytics", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp2.b */
/* loaded from: classes2.dex */
public final class C85873b {
    /* renamed from: a */
    public static final EgdsCardinalLocalizedText m269602a(EGDSErrorSummaryFragment eGDSErrorSummaryFragment) {
        EGDSErrorSummaryFragment.HeadingTemplate headingTemplate;
        EgdsLocalizedText egdsLocalizedText;
        if (eGDSErrorSummaryFragment == null || (headingTemplate = eGDSErrorSummaryFragment.getHeadingTemplate()) == null || (egdsLocalizedText = headingTemplate.getEgdsLocalizedText()) == null) {
            return null;
        }
        return egdsLocalizedText.getEgdsCardinalLocalizedText();
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m269603b(EGDSErrorSummaryFragment eGDSErrorSummaryFragment) {
        EGDSErrorSummaryFragment.ImpressionAnalytics impressionAnalytics;
        ClientSideImpressionEventAnalyticsFragment clientSideImpressionEventAnalyticsFragment;
        if (eGDSErrorSummaryFragment == null || (impressionAnalytics = eGDSErrorSummaryFragment.getImpressionAnalytics()) == null || (clientSideImpressionEventAnalyticsFragment = impressionAnalytics.getClientSideImpressionEventAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232874f(clientSideImpressionEventAnalyticsFragment, null, 1, null);
    }
}
