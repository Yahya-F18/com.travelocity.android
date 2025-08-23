package com.expedia.bookings.mia;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.mia.activity.TermsAndConditionsActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.intent.EGIntentFactory;
import com.expedia.cars.utils.CarSearchUrlQueryParams;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: MerchandisingHeaderViewModel.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000e\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0011\u0010\n\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\u00138F¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u000b8F¢\u0006\u0006\u001a\u0004\b\u0017\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/mia/MerchandisingHeaderViewModel;", "", "campaignDetails", "Lcom/expedia/bookings/mia/CampaignDetails;", "intentFactory", "Lcom/expedia/bookings/utils/intent/EGIntentFactory;", "tracking", "Lcom/expedia/bookings/mia/MerchandisingScreenTracking;", "<init>", "(Lcom/expedia/bookings/mia/CampaignDetails;Lcom/expedia/bookings/utils/intent/EGIntentFactory;Lcom/expedia/bookings/mia/MerchandisingScreenTracking;)V", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "getSubtitle", "()Ljava/lang/String;", "title", "getTitle", "description", "getDescription", "hasTerms", "", "getHasTerms", "()Z", CarSearchUrlQueryParams.PARAM_MICID, "getMcicid", "onTermsLinkClicked", "", "context", "Landroid/content/Context;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class MerchandisingHeaderViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CampaignDetails campaignDetails;

    @NotNull
    private final EGIntentFactory intentFactory;

    @NotNull
    private final MerchandisingScreenTracking tracking;

    public MerchandisingHeaderViewModel(@NotNull CampaignDetails campaignDetails, @NotNull EGIntentFactory intentFactory, @NotNull MerchandisingScreenTracking tracking) {
        Intrinsics.checkNotNullParameter(campaignDetails, "campaignDetails");
        Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.campaignDetails = campaignDetails;
        this.intentFactory = intentFactory;
        this.tracking = tracking;
    }

    @NotNull
    public final String getDescription() {
        return this.campaignDetails.getDescription();
    }

    public final boolean getHasTerms() {
        return !StringsKt.m130339n0(this.campaignDetails.getTermsAndConditions());
    }

    @NotNull
    public final String getMcicid() {
        return this.campaignDetails.getMcicid();
    }

    @NotNull
    public final String getSubtitle() {
        return this.campaignDetails.getSubtitle();
    }

    @NotNull
    public final String getTitle() {
        return this.campaignDetails.getTitle();
    }

    public final void onTermsLinkClicked(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.tracking.trackTermsLinkClick(this.campaignDetails.getRecommendedType(), getMcicid());
        Intent intentCreate = this.intentFactory.create(context, TermsAndConditionsActivity.class);
        intentCreate.putExtra(Constants.TERMS_AND_CONDITIONS_KEY, this.campaignDetails.getTermsAndConditions());
        context.startActivity(intentCreate);
    }
}
