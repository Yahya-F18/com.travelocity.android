package com.expedia.bookings.engagement.appUpgrade;

import e12.AppUpgradeButton;
import e12.ForceUpgradeScreenModel;
import e12.RecommendedUpdateBannerModel;
import e12.SDUIAppUpgradeData;
import gl.UpdateNotificationQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AppUpgradeDataMapper.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\t\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/engagement/appUpgrade/AppUpgradeDataMapper;", "", "<init>", "()V", "Lgl/a$i;", "data", "Le12/d;", "mapToSDUIAppUpgradeData$engagement_release", "(Lgl/a$i;)Le12/d;", "mapToSDUIAppUpgradeData", "engagement_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AppUpgradeDataMapper {
    public static final int $stable = 0;

    public final SDUIAppUpgradeData mapToSDUIAppUpgradeData$engagement_release(@NotNull UpdateNotificationQuery.Data data) {
        RecommendedUpdateBannerModel recommendedUpdateBannerModel;
        Intrinsics.checkNotNullParameter(data, "data");
        UpdateNotificationQuery.AppUpgradeNotification appUpgradeNotification = data.getNotification().getAppUpgradeNotification();
        ForceUpgradeScreenModel forceUpgradeScreenModel = null;
        if (appUpgradeNotification == null) {
            return null;
        }
        UpdateNotificationQuery.OnRecommendedUpdateExperience onRecommendedUpdateExperience = appUpgradeNotification.getOnRecommendedUpdateExperience();
        if (onRecommendedUpdateExperience != null) {
            String clickStreamAnalytics = onRecommendedUpdateExperience.getCloseButton().getClickStreamAnalytics();
            UpdateNotificationQuery.OnUITertiaryButton onUITertiaryButton = onRecommendedUpdateExperience.getCloseButton().getButton().getOnUITertiaryButton();
            String accessibility = onUITertiaryButton != null ? onUITertiaryButton.getAccessibility() : null;
            String str = accessibility == null ? "" : accessibility;
            String text = onRecommendedUpdateExperience.getHeader().getText();
            String str2 = text == null ? "" : text;
            String text2 = onRecommendedUpdateExperience.getBody().getText();
            String str3 = text2 == null ? "" : text2;
            UpdateNotificationQuery.OnUIPrimaryButton onUIPrimaryButton = onRecommendedUpdateExperience.getUpdateButton().getButton().getOnUIPrimaryButton();
            String primary = onUIPrimaryButton != null ? onUIPrimaryButton.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            String clickStreamAnalytics2 = onRecommendedUpdateExperience.getUpdateButton().getClickStreamAnalytics();
            UpdateNotificationQuery.OnUIPrimaryButton onUIPrimaryButton2 = onRecommendedUpdateExperience.getUpdateButton().getButton().getOnUIPrimaryButton();
            String primary2 = onUIPrimaryButton2 != null ? onUIPrimaryButton2.getPrimary() : null;
            if (primary2 == null) {
                primary2 = "";
            }
            AppUpgradeButton appUpgradeButton = new AppUpgradeButton(primary, clickStreamAnalytics2, primary2);
            UpdateNotificationQuery.OnUITertiaryButton onUITertiaryButton2 = onRecommendedUpdateExperience.getCloseButton().getButton().getOnUITertiaryButton();
            String primary3 = onUITertiaryButton2 != null ? onUITertiaryButton2.getPrimary() : null;
            String str4 = primary3 == null ? "" : primary3;
            String clickStreamAnalytics3 = onRecommendedUpdateExperience.getCloseButton().getClickStreamAnalytics();
            UpdateNotificationQuery.OnUITertiaryButton onUITertiaryButton3 = onRecommendedUpdateExperience.getCloseButton().getButton().getOnUITertiaryButton();
            String primary4 = onUITertiaryButton3 != null ? onUITertiaryButton3.getPrimary() : null;
            recommendedUpdateBannerModel = new RecommendedUpdateBannerModel(0, clickStreamAnalytics, str, str2, str3, appUpgradeButton, str4, clickStreamAnalytics3, primary4 == null ? "" : primary4, onRecommendedUpdateExperience.getImpressionAnalytics());
        } else {
            recommendedUpdateBannerModel = null;
        }
        UpdateNotificationQuery.OnForceUpdateExperience onForceUpdateExperience = appUpgradeNotification.getOnForceUpdateExperience();
        if (onForceUpdateExperience != null) {
            String text3 = onForceUpdateExperience.getHeader().getText();
            String str5 = text3 == null ? "" : text3;
            String text4 = onForceUpdateExperience.getBody().getText();
            String str6 = text4 == null ? "" : text4;
            UpdateNotificationQuery.OnUIPrimaryButton1 onUIPrimaryButton3 = onForceUpdateExperience.getUpdateButton().getButton().getOnUIPrimaryButton();
            String primary5 = onUIPrimaryButton3 != null ? onUIPrimaryButton3.getPrimary() : null;
            if (primary5 == null) {
                primary5 = "";
            }
            String clickStreamAnalytics4 = onForceUpdateExperience.getUpdateButton().getClickStreamAnalytics();
            UpdateNotificationQuery.OnUIPrimaryButton1 onUIPrimaryButton4 = onForceUpdateExperience.getUpdateButton().getButton().getOnUIPrimaryButton();
            String primary6 = onUIPrimaryButton4 != null ? onUIPrimaryButton4.getPrimary() : null;
            forceUpgradeScreenModel = new ForceUpgradeScreenModel(0, 0, str5, str6, new AppUpgradeButton(primary5, clickStreamAnalytics4, primary6 != null ? primary6 : ""), onForceUpdateExperience.getImpressionAnalytics());
        }
        return new SDUIAppUpgradeData(recommendedUpdateBannerModel, forceUpgradeScreenModel);
    }
}
