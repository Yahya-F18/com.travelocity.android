package com.expedia.bookings.data.hotels;

import com.expedia.bookings.analytics.ClickAnalytics;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelReviewsScreenResponse.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\nHÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jc\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020%HÖ\u0001J\t\u0010&\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006'"}, m122960d2 = {"Lcom/expedia/bookings/data/hotels/MoreInfo;", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "disclaimerText", "disclaimerUrl", "triggerClickAnalytics", "Lcom/expedia/bookings/analytics/ClickAnalytics;", "dialogCloseAnalytics", "disclaimerDialogButtons", "", "Lcom/expedia/bookings/data/hotels/DialogButton;", "accessibilityText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/analytics/ClickAnalytics;Lcom/expedia/bookings/analytics/ClickAnalytics;Ljava/util/List;Ljava/lang/String;)V", "getText", "()Ljava/lang/String;", "getDisclaimerText", "getDisclaimerUrl", "getTriggerClickAnalytics", "()Lcom/expedia/bookings/analytics/ClickAnalytics;", "getDialogCloseAnalytics", "getDisclaimerDialogButtons", "()Ljava/util/List;", "getAccessibilityText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MoreInfo {
    private final String accessibilityText;
    private final ClickAnalytics dialogCloseAnalytics;
    private final List<DialogButton> disclaimerDialogButtons;
    private final String disclaimerText;
    private final String disclaimerUrl;
    private final String text;
    private final ClickAnalytics triggerClickAnalytics;

    public MoreInfo(String str, String str2, String str3, ClickAnalytics clickAnalytics, ClickAnalytics clickAnalytics2, List<DialogButton> list, String str4) {
        this.text = str;
        this.disclaimerText = str2;
        this.disclaimerUrl = str3;
        this.triggerClickAnalytics = clickAnalytics;
        this.dialogCloseAnalytics = clickAnalytics2;
        this.disclaimerDialogButtons = list;
        this.accessibilityText = str4;
    }

    public static /* synthetic */ MoreInfo copy$default(MoreInfo moreInfo, String str, String str2, String str3, ClickAnalytics clickAnalytics, ClickAnalytics clickAnalytics2, List list, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = moreInfo.text;
        }
        if ((i14 & 2) != 0) {
            str2 = moreInfo.disclaimerText;
        }
        if ((i14 & 4) != 0) {
            str3 = moreInfo.disclaimerUrl;
        }
        if ((i14 & 8) != 0) {
            clickAnalytics = moreInfo.triggerClickAnalytics;
        }
        if ((i14 & 16) != 0) {
            clickAnalytics2 = moreInfo.dialogCloseAnalytics;
        }
        if ((i14 & 32) != 0) {
            list = moreInfo.disclaimerDialogButtons;
        }
        if ((i14 & 64) != 0) {
            str4 = moreInfo.accessibilityText;
        }
        List list2 = list;
        String str5 = str4;
        ClickAnalytics clickAnalytics3 = clickAnalytics2;
        String str6 = str3;
        return moreInfo.copy(str, str2, str6, clickAnalytics, clickAnalytics3, list2, str5);
    }

    /* renamed from: component1, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component2, reason: from getter */
    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    /* renamed from: component3, reason: from getter */
    public final String getDisclaimerUrl() {
        return this.disclaimerUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final ClickAnalytics getTriggerClickAnalytics() {
        return this.triggerClickAnalytics;
    }

    /* renamed from: component5, reason: from getter */
    public final ClickAnalytics getDialogCloseAnalytics() {
        return this.dialogCloseAnalytics;
    }

    public final List<DialogButton> component6() {
        return this.disclaimerDialogButtons;
    }

    /* renamed from: component7, reason: from getter */
    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    @NotNull
    public final MoreInfo copy(String text, String disclaimerText, String disclaimerUrl, ClickAnalytics triggerClickAnalytics, ClickAnalytics dialogCloseAnalytics, List<DialogButton> disclaimerDialogButtons, String accessibilityText) {
        return new MoreInfo(text, disclaimerText, disclaimerUrl, triggerClickAnalytics, dialogCloseAnalytics, disclaimerDialogButtons, accessibilityText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MoreInfo)) {
            return false;
        }
        MoreInfo moreInfo = (MoreInfo) other;
        return Intrinsics.m123810e(this.text, moreInfo.text) && Intrinsics.m123810e(this.disclaimerText, moreInfo.disclaimerText) && Intrinsics.m123810e(this.disclaimerUrl, moreInfo.disclaimerUrl) && Intrinsics.m123810e(this.triggerClickAnalytics, moreInfo.triggerClickAnalytics) && Intrinsics.m123810e(this.dialogCloseAnalytics, moreInfo.dialogCloseAnalytics) && Intrinsics.m123810e(this.disclaimerDialogButtons, moreInfo.disclaimerDialogButtons) && Intrinsics.m123810e(this.accessibilityText, moreInfo.accessibilityText);
    }

    public final String getAccessibilityText() {
        return this.accessibilityText;
    }

    public final ClickAnalytics getDialogCloseAnalytics() {
        return this.dialogCloseAnalytics;
    }

    public final List<DialogButton> getDisclaimerDialogButtons() {
        return this.disclaimerDialogButtons;
    }

    public final String getDisclaimerText() {
        return this.disclaimerText;
    }

    public final String getDisclaimerUrl() {
        return this.disclaimerUrl;
    }

    public final String getText() {
        return this.text;
    }

    public final ClickAnalytics getTriggerClickAnalytics() {
        return this.triggerClickAnalytics;
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.disclaimerText;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.disclaimerUrl;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ClickAnalytics clickAnalytics = this.triggerClickAnalytics;
        int iHashCode4 = (iHashCode3 + (clickAnalytics == null ? 0 : clickAnalytics.hashCode())) * 31;
        ClickAnalytics clickAnalytics2 = this.dialogCloseAnalytics;
        int iHashCode5 = (iHashCode4 + (clickAnalytics2 == null ? 0 : clickAnalytics2.hashCode())) * 31;
        List<DialogButton> list = this.disclaimerDialogButtons;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.accessibilityText;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "MoreInfo(text=" + this.text + ", disclaimerText=" + this.disclaimerText + ", disclaimerUrl=" + this.disclaimerUrl + ", triggerClickAnalytics=" + this.triggerClickAnalytics + ", dialogCloseAnalytics=" + this.dialogCloseAnalytics + ", disclaimerDialogButtons=" + this.disclaimerDialogButtons + ", accessibilityText=" + this.accessibilityText + ")";
    }

    public /* synthetic */ MoreInfo(String str, String str2, String str3, ClickAnalytics clickAnalytics, ClickAnalytics clickAnalytics2, List list, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : clickAnalytics, (i14 & 16) != 0 ? null : clickAnalytics2, (i14 & 32) != 0 ? null : list, (i14 & 64) != 0 ? null : str4);
    }
}
