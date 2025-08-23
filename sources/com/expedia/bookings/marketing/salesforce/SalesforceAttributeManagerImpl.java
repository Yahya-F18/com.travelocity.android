package com.expedia.bookings.marketing.salesforce;

import com.expedia.analytics.legacy.carnival.PushNotificationsBySalesforceSource;
import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import com.expedia.bookings.data.tnl.TnLMVTValue;
import com.expedia.bookings.platformfeatures.duaid.DeviceUserAgentIdProvider;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.bookings.utils.AppLocaleSource;
import com.expedia.bookings.utils.EGAccountIDSource;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: SalesforceAttributeManagerImpl.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B9\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r¢\u0006\u0004\b\u000e\u0010\u000fJ\b\u0010\u0015\u001a\u00020\u0016H\u0016J\b\u0010\u0017\u001a\u00020\u0016H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00120\u0011X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManagerImpl;", "Lcom/expedia/bookings/marketing/salesforce/SalesforceAttributeManager;", "pushNotificationsBySalesforceSource", "Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;", "egAccountIdSource", "Lcom/expedia/bookings/utils/EGAccountIDSource;", "duaidProvider", "Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "pointOfSale", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "appLocaleSource", "Lcom/expedia/bookings/utils/AppLocaleSource;", "<init>", "(Lcom/expedia/analytics/legacy/carnival/PushNotificationsBySalesforceSource;Lcom/expedia/bookings/utils/EGAccountIDSource;Lcom/expedia/bookings/platformfeatures/duaid/DeviceUserAgentIdProvider;Lcom/expedia/bookings/tnl/TnLEvaluator;Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;Lcom/expedia/bookings/utils/AppLocaleSource;)V", "attributesMap", "", "", "getAttributesMap$project_travelocityRelease", "()Ljava/util/Map;", "setCommonAttributes", "", "setUserAttributes", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class SalesforceAttributeManagerImpl implements SalesforceAttributeManager {
    public static final int $stable = 8;

    @NotNull
    private final AppLocaleSource appLocaleSource;

    @NotNull
    private final Map<String, String> attributesMap;

    @NotNull
    private final DeviceUserAgentIdProvider duaidProvider;

    @NotNull
    private final EGAccountIDSource egAccountIdSource;

    @NotNull
    private final PointOfSaleSource pointOfSale;

    @NotNull
    private final PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    public SalesforceAttributeManagerImpl(@NotNull PushNotificationsBySalesforceSource pushNotificationsBySalesforceSource, @NotNull EGAccountIDSource egAccountIdSource, @NotNull DeviceUserAgentIdProvider duaidProvider, @NotNull TnLEvaluator tnLEvaluator, @NotNull PointOfSaleSource pointOfSale, @NotNull AppLocaleSource appLocaleSource) {
        Intrinsics.checkNotNullParameter(pushNotificationsBySalesforceSource, "pushNotificationsBySalesforceSource");
        Intrinsics.checkNotNullParameter(egAccountIdSource, "egAccountIdSource");
        Intrinsics.checkNotNullParameter(duaidProvider, "duaidProvider");
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        Intrinsics.checkNotNullParameter(pointOfSale, "pointOfSale");
        Intrinsics.checkNotNullParameter(appLocaleSource, "appLocaleSource");
        this.pushNotificationsBySalesforceSource = pushNotificationsBySalesforceSource;
        this.egAccountIdSource = egAccountIdSource;
        this.duaidProvider = duaidProvider;
        this.tnLEvaluator = tnLEvaluator;
        this.pointOfSale = pointOfSale;
        this.appLocaleSource = appLocaleSource;
        this.attributesMap = new LinkedHashMap();
    }

    @NotNull
    public final Map<String, String> getAttributesMap$project_travelocityRelease() {
        return this.attributesMap;
    }

    @Override // com.expedia.bookings.marketing.salesforce.SalesforceAttributeManager
    public void setUserAttributes() {
        if (TnLEvaluator.DefaultImpls.isVariant$default(this.tnLEvaluator, TnLMVTValue.USE_POS_LOCALE_INSTEAD_OF_SYSTEM_LOCALE, false, 2, null)) {
            String localeIdentifier = this.pointOfSale.getPointOfSale().getLocaleIdentifier();
            if (localeIdentifier != null) {
                this.attributesMap.put("AppLocale", localeIdentifier);
            }
        } else {
            String appLocale = this.appLocaleSource.getAppLocale();
            if (appLocale != null) {
                this.attributesMap.put("AppLocale", appLocale);
            }
        }
        this.attributesMap.put("deviceIdentifier", this.duaidProvider.getDuaid());
        String eGAccountId = this.egAccountIdSource.getEGAccountId();
        if (eGAccountId != null) {
            this.attributesMap.put("EGAID", eGAccountId);
            this.pushNotificationsBySalesforceSource.setProfileId(eGAccountId);
            this.pushNotificationsBySalesforceSource.setProfileAttributes(this.attributesMap);
            return;
        }
        String str = "egaid:duaid:" + this.duaidProvider.getDuaid();
        this.attributesMap.put("EGAID", str);
        this.pushNotificationsBySalesforceSource.setProfileId(str);
        this.pushNotificationsBySalesforceSource.setProfileAttributes(this.attributesMap);
    }

    @Override // com.expedia.bookings.marketing.salesforce.SalesforceAttributeManager
    public void setCommonAttributes() {
    }
}
