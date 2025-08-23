package com.expedia.destination.utils;

import java.util.List;
import kb2.TripsViewData;
import ke.ClientSideIncludeUISPrimeAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;
import s30.ClientSideImpressionAnalytics;
import s30.TripsAction;
import s30.TripsActionFields;
import s30.TripsActionOrActionContainerAction;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsToast;

/* compiled from: Extensions.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0005\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0006\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0007\u0010\u0003\u001a\u0015\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000H\u0000¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lkb2/k2;", "", "getToastLabel", "(Lkb2/k2;)Ljava/lang/String;", "getActionLabel", "getTripViewID", "getLinkName", "getReferrerID", "Lmd0/vr0;", "getEGEvent", "(Lkb2/k2;)Lmd0/vr0;", "destination_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ExtensionsKt {
    @NotNull
    public static final String getActionLabel(@NotNull TripsViewData tripsViewData) {
        TripsInlineActionToast tripsInlineActionToast;
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButtonFields tripsButtonFields;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        String primary = (toast == null || (tripsInlineActionToast = toast.getTripsInlineActionToast()) == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (tripsButtonFields = tripsButton.getTripsButtonFields()) == null) ? null : tripsButtonFields.getPrimary();
        return primary == null ? "" : primary;
    }

    public static final vr0 getEGEvent(@NotNull TripsViewData tripsViewData) {
        TripsToast.ImpressionTracking impressionTracking;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        if (toast == null || (impressionTracking = toast.getImpressionTracking()) == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null || (clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics()) == null) {
            return null;
        }
        return clientSideIncludeUISPrimeAnalytics.getEventType();
    }

    @NotNull
    public static final String getLinkName(@NotNull TripsViewData tripsViewData) {
        TripsToast.ImpressionTracking impressionTracking;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        String linkName = (toast == null || (impressionTracking = toast.getImpressionTracking()) == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null || (clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics()) == null) ? null : clientSideIncludeUISPrimeAnalytics.getLinkName();
        return linkName == null ? "" : linkName;
    }

    @NotNull
    public static final String getReferrerID(@NotNull TripsViewData tripsViewData) {
        TripsToast.ImpressionTracking impressionTracking;
        ClientSideImpressionAnalytics clientSideImpressionAnalytics;
        ClientSideImpressionAnalytics.UisPrimeAnalytics uisPrimeAnalytics;
        ClientSideIncludeUISPrimeAnalytics clientSideIncludeUISPrimeAnalytics;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        String referrerId = (toast == null || (impressionTracking = toast.getImpressionTracking()) == null || (clientSideImpressionAnalytics = impressionTracking.getClientSideImpressionAnalytics()) == null || (uisPrimeAnalytics = clientSideImpressionAnalytics.getUisPrimeAnalytics()) == null || (clientSideIncludeUISPrimeAnalytics = uisPrimeAnalytics.getClientSideIncludeUISPrimeAnalytics()) == null) ? null : clientSideIncludeUISPrimeAnalytics.getReferrerId();
        return referrerId == null ? "" : referrerId;
    }

    @NotNull
    public static final String getToastLabel(@NotNull TripsViewData tripsViewData) {
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        String primary = toast != null ? toast.getPrimary() : null;
        return primary == null ? "" : primary;
    }

    @NotNull
    public static final String getTripViewID(@NotNull TripsViewData tripsViewData) throws JSONException {
        TripsInlineActionToast tripsInlineActionToast;
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButton.ButtonAction buttonAction;
        TripsActionOrActionContainerAction tripsActionOrActionContainerAction;
        TripsAction tripsAction;
        TripsActionFields tripsActionFields;
        TripsActionFields.Analytics analytics;
        UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        UisPrimeClientSideAnalytics.UisPrimeMessage uisPrimeMessage;
        Intrinsics.checkNotNullParameter(tripsViewData, "<this>");
        TripsToast toast = tripsViewData.getToast();
        String messageContent = (toast == null || (tripsInlineActionToast = toast.getTripsInlineActionToast()) == null || (button = tripsInlineActionToast.getButton()) == null || (tripsButton = button.getTripsButton()) == null || (buttonAction = tripsButton.getButtonAction()) == null || (tripsActionOrActionContainerAction = buttonAction.getTripsActionOrActionContainerAction()) == null || (tripsAction = tripsActionOrActionContainerAction.getTripsAction()) == null || (tripsActionFields = tripsAction.getTripsActionFields()) == null || (analytics = tripsActionFields.getAnalytics()) == null || (uisPrimeClientSideAnalytics = analytics.getUisPrimeClientSideAnalytics()) == null || (listM120756c = uisPrimeClientSideAnalytics.m120756c()) == null || (uisPrimeMessage = (UisPrimeClientSideAnalytics.UisPrimeMessage) CollectionsKt.m123361v0(listM120756c)) == null) ? null : uisPrimeMessage.getMessageContent();
        if (messageContent == null) {
            messageContent = "";
        }
        String string = new JSONObject(messageContent).getString("tripDomainId");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }
}
