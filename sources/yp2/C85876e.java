package yp2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.C73824t;
import kotlin.Metadata;
import l10.EGDSSearchFormButtonFragment;
import l10.EGDSSubmitSearchFormActionFragment;
import q10.SearchFormClientSideAnalyticsFragment;

/* compiled from: SearchFormButtonUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Ll10/c0;", "Lke/l;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll10/c0;)Lke/l;", "clickAnalytics", "search-tools_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yp2.e */
/* loaded from: classes2.dex */
public final class C85876e {
    /* renamed from: a */
    public static final ClientSideAnalytics m269611a(EGDSSearchFormButtonFragment eGDSSearchFormButtonFragment) {
        EGDSSearchFormButtonFragment.OnClick onClick;
        EGDSSubmitSearchFormActionFragment eGDSSubmitSearchFormActionFragment;
        EGDSSubmitSearchFormActionFragment.Analytics analytics;
        SearchFormClientSideAnalyticsFragment searchFormClientSideAnalyticsFragment;
        if (eGDSSearchFormButtonFragment == null || (onClick = eGDSSearchFormButtonFragment.getOnClick()) == null || (eGDSSubmitSearchFormActionFragment = onClick.getEGDSSubmitSearchFormActionFragment()) == null || (analytics = eGDSSubmitSearchFormActionFragment.getAnalytics()) == null || (searchFormClientSideAnalyticsFragment = analytics.getSearchFormClientSideAnalyticsFragment()) == null) {
            return null;
        }
        return C73824t.m232872d(searchFormClientSideAnalyticsFragment);
    }
}
