package com.expedia.bookings.deeplink;

import com.expedia.cars.utils.CarSearchUrlQueryParams;
import kotlin.Metadata;
import md0.ActivityDestinationInput;
import org.joda.time.LocalDate;

/* compiled from: ActivityDeepLink.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR$\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\nR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R$\u0010\u0015\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0010\u001a\u0004\b\u0016\u0010\u0012\"\u0004\b\u0017\u0010\u0014R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001b\"\u0004\b\u001c\u0010\u001dR$\u0010\u001e\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0010\u001a\u0004\b\u001f\u0010\u0012\"\u0004\b \u0010\u0014R$\u0010!\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b!\u0010\u0010\u001a\u0004\b\"\u0010\u0012\"\u0004\b#\u0010\u0014R\"\u0010$\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u001b\"\u0004\b&\u0010\u001dR$\u0010(\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Lcom/expedia/bookings/deeplink/ActivityDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "<init>", "()V", "Lorg/joda/time/LocalDate;", "startDate", "Lorg/joda/time/LocalDate;", "getStartDate", "()Lorg/joda/time/LocalDate;", "setStartDate", "(Lorg/joda/time/LocalDate;)V", "endDate", "getEndDate", "setEndDate", "", "activityID", "Ljava/lang/String;", "getActivityID", "()Ljava/lang/String;", "setActivityID", "(Ljava/lang/String;)V", "filters", "getFilters", "setFilters", "", "isBaseURL", "Z", "()Z", "setBaseURL", "(Z)V", "rfrr", "getRfrr", "setRfrr", CarSearchUrlQueryParams.PARAM_MICID, "getMcicid", "setMcicid", "shouldDeeplinkSearchForm", "getShouldDeeplinkSearchForm", "setShouldDeeplinkSearchForm", "Lmd0/e1;", "destinationInput", "Lmd0/e1;", "getDestinationInput", "()Lmd0/e1;", "setDestinationInput", "(Lmd0/e1;)V", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ActivityDeepLink implements DeepLink {
    private String activityID;
    private ActivityDestinationInput destinationInput;
    private LocalDate endDate;
    private String filters;
    private boolean isBaseURL;
    private String mcicid;
    private String rfrr;
    private boolean shouldDeeplinkSearchForm;
    private LocalDate startDate;

    public final String getActivityID() {
        return this.activityID;
    }

    public final ActivityDestinationInput getDestinationInput() {
        return this.destinationInput;
    }

    public final LocalDate getEndDate() {
        return this.endDate;
    }

    public final String getFilters() {
        return this.filters;
    }

    public final String getMcicid() {
        return this.mcicid;
    }

    public final String getRfrr() {
        return this.rfrr;
    }

    public final boolean getShouldDeeplinkSearchForm() {
        return this.shouldDeeplinkSearchForm;
    }

    public final LocalDate getStartDate() {
        return this.startDate;
    }

    /* renamed from: isBaseURL, reason: from getter */
    public final boolean getIsBaseURL() {
        return this.isBaseURL;
    }

    public final void setActivityID(String str) {
        this.activityID = str;
    }

    public final void setBaseURL(boolean z14) {
        this.isBaseURL = z14;
    }

    public final void setDestinationInput(ActivityDestinationInput activityDestinationInput) {
        this.destinationInput = activityDestinationInput;
    }

    public final void setEndDate(LocalDate localDate) {
        this.endDate = localDate;
    }

    public final void setFilters(String str) {
        this.filters = str;
    }

    public final void setMcicid(String str) {
        this.mcicid = str;
    }

    public final void setRfrr(String str) {
        this.rfrr = str;
    }

    public final void setShouldDeeplinkSearchForm(boolean z14) {
        this.shouldDeeplinkSearchForm = z14;
    }

    public final void setStartDate(LocalDate localDate) {
        this.startDate = localDate;
    }
}
