package qs1;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg1.CommunicationCenterBookingConfirmationNotificationCard;
import lg1.CommunicationCenterNotificationCard;
import lg1.CommunicationCenterNotificationMoreMenu;
import org.jetbrains.annotations.NotNull;
import pz2.C61719f;
import qs1.AbstractC63013v;
import w12.EnumC78671a;

/* compiled from: NotificationMenuModel.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB\u0011\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\t\u0010\rB\u0011\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000e¢\u0006\u0004\b\t\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001a\u001a\u00020\u00102\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u001c\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u001d\u0010\u001eR \u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0000X\u0080\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001f\u0010%R\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b!\u0010&\u001a\u0004\b#\u0010\u0015¨\u0006'"}, m122960d2 = {"Lqs1/w;", "", "", "Lqs1/u;", "items", "Las1/c;", "clickAnalytics", "", "contentDescription", "<init>", "(Ljava/util/List;Las1/c;Ljava/lang/String;)V", "Llg1/c2;", "card", "(Llg1/c2;)V", "Llg1/q;", "(Llg1/q;)V", "", "isNotificationUnread", "e", "(ZLandroidx/compose/runtime/a;I)Ljava/util/List;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "isPriceAlertSupported", "d", "(ZZ)Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Las1/c;", "()Las1/c;", "Ljava/lang/String;", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qs1.w, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class NotificationMenuModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<NotificationMenuItemModel> items;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String contentDescription;

    public NotificationMenuModel(@NotNull List<NotificationMenuItemModel> items, AnalyticsUiState analyticsUiState, String str) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.clickAnalytics = analyticsUiState;
        this.contentDescription = str;
    }

    /* renamed from: a, reason: from getter */
    public final AnalyticsUiState getClickAnalytics() {
        return this.clickAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getContentDescription() {
        return this.contentDescription;
    }

    @NotNull
    /* renamed from: c */
    public final List<NotificationMenuItemModel> m196137c() {
        return this.items;
    }

    /* renamed from: d */
    public final List<NotificationMenuItemModel> m196138d(boolean isNotificationUnread, boolean isPriceAlertSupported) {
        List<NotificationMenuItemModel> list = this.items;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            AbstractC63013v abstractC63013vM196133d = ((NotificationMenuItemModel) obj).getType();
            boolean z14 = true;
            if (!(abstractC63013vM196133d instanceof AbstractC63013v.a)) {
                if (abstractC63013vM196133d instanceof AbstractC63013v.b) {
                    z14 = isNotificationUnread;
                } else if (abstractC63013vM196133d instanceof AbstractC63013v.c) {
                    if (isNotificationUnread) {
                        z14 = false;
                    }
                } else if (abstractC63013vM196133d instanceof AbstractC63013v.e) {
                    z14 = isPriceAlertSupported;
                } else {
                    if (!(abstractC63013vM196133d instanceof AbstractC63013v.d)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z14 = false;
                }
            }
            if (z14) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public final List<NotificationMenuItemModel> m196139e(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1898489148);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1898489148, i14, -1, "com.eg.shareduicomponents.communicationcenter.model.cc.NotificationMenuModel.getValidItems (NotificationMenuModel.kt:39)");
        }
        boolean z15 = true;
        if (!C61719f.m192516a(EnumC78671a.f322503d1, true, interfaceC3048a, 54, 0) && !C61719f.m192516a(EnumC78671a.f322513f1, true, interfaceC3048a, 54, 0)) {
            z15 = false;
        }
        List<NotificationMenuItemModel> listM196138d = m196138d(z14, z15);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM196138d;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NotificationMenuModel)) {
            return false;
        }
        NotificationMenuModel notificationMenuModel = (NotificationMenuModel) other;
        return Intrinsics.m123810e(this.items, notificationMenuModel.items) && Intrinsics.m123810e(this.clickAnalytics, notificationMenuModel.clickAnalytics) && Intrinsics.m123810e(this.contentDescription, notificationMenuModel.contentDescription);
    }

    public int hashCode() {
        int iHashCode = this.items.hashCode() * 31;
        AnalyticsUiState analyticsUiState = this.clickAnalytics;
        int iHashCode2 = (iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        String str = this.contentDescription;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "NotificationMenuModel(items=" + this.items + ", clickAnalytics=" + this.clickAnalytics + ", contentDescription=" + this.contentDescription + ")";
    }

    public /* synthetic */ NotificationMenuModel(List list, AnalyticsUiState analyticsUiState, String str, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? null : analyticsUiState, (i14 & 4) != 0 ? null : str);
    }

    public NotificationMenuModel(@NotNull CommunicationCenterNotificationCard card) {
        ArrayList arrayList;
        CommunicationCenterNotificationMoreMenu communicationCenterNotificationMoreMenu;
        CommunicationCenterNotificationCard.RevealAction revealAction;
        ClientSideAnalytics clientSideAnalytics;
        CommunicationCenterNotificationMoreMenu communicationCenterNotificationMoreMenu2;
        List<CommunicationCenterNotificationMoreMenu.UserAction> listM138020b;
        Intrinsics.checkNotNullParameter(card, "card");
        CommunicationCenterNotificationCard.MoreMenuButton moreMenuButton = card.getMoreMenuButton();
        if (moreMenuButton != null && (communicationCenterNotificationMoreMenu2 = moreMenuButton.getCommunicationCenterNotificationMoreMenu()) != null && (listM138020b = communicationCenterNotificationMoreMenu2.m138020b()) != null) {
            List<CommunicationCenterNotificationMoreMenu.UserAction> list = listM138020b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new NotificationMenuItemModel(((CommunicationCenterNotificationMoreMenu.UserAction) it.next()).getCommunicationCenterNotificationUserAction()));
            }
        } else {
            List<CommunicationCenterNotificationCard.UserAction> listM137783m = card.m137783m();
            arrayList = new ArrayList(C41064g.m123540y(listM137783m, 10));
            Iterator<T> it4 = listM137783m.iterator();
            while (it4.hasNext()) {
                arrayList.add(new NotificationMenuItemModel(((CommunicationCenterNotificationCard.UserAction) it4.next()).getCommunicationCenterNotificationUserAction()));
            }
        }
        List<CommunicationCenterNotificationCard.RevealAction> listM137778h = card.m137778h();
        String accessibilityLabel = null;
        AnalyticsUiState analyticsUiState = (listM137778h == null || (revealAction = (CommunicationCenterNotificationCard.RevealAction) CollectionsKt.firstOrNull(listM137778h)) == null || (clientSideAnalytics = revealAction.getClientSideAnalytics()) == null) ? null : new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
        CommunicationCenterNotificationCard.MoreMenuButton moreMenuButton2 = card.getMoreMenuButton();
        if (moreMenuButton2 != null && (communicationCenterNotificationMoreMenu = moreMenuButton2.getCommunicationCenterNotificationMoreMenu()) != null) {
            accessibilityLabel = communicationCenterNotificationMoreMenu.getAccessibilityLabel();
        }
        this(arrayList, analyticsUiState, accessibilityLabel);
    }

    public NotificationMenuModel(@NotNull CommunicationCenterBookingConfirmationNotificationCard card) {
        ArrayList arrayList;
        CommunicationCenterNotificationMoreMenu communicationCenterNotificationMoreMenu;
        CommunicationCenterBookingConfirmationNotificationCard.RevealAction revealAction;
        ClientSideAnalytics clientSideAnalytics;
        CommunicationCenterNotificationMoreMenu communicationCenterNotificationMoreMenu2;
        List<CommunicationCenterNotificationMoreMenu.UserAction> listM138020b;
        Intrinsics.checkNotNullParameter(card, "card");
        CommunicationCenterBookingConfirmationNotificationCard.MoreMenuButton moreMenuButton = card.getMoreMenuButton();
        if (moreMenuButton != null && (communicationCenterNotificationMoreMenu2 = moreMenuButton.getCommunicationCenterNotificationMoreMenu()) != null && (listM138020b = communicationCenterNotificationMoreMenu2.m138020b()) != null) {
            List<CommunicationCenterNotificationMoreMenu.UserAction> list = listM138020b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(new NotificationMenuItemModel(((CommunicationCenterNotificationMoreMenu.UserAction) it.next()).getCommunicationCenterNotificationUserAction()));
            }
        } else {
            List<CommunicationCenterBookingConfirmationNotificationCard.UserAction> listM138069m = card.m138069m();
            arrayList = new ArrayList(C41064g.m123540y(listM138069m, 10));
            Iterator<T> it4 = listM138069m.iterator();
            while (it4.hasNext()) {
                arrayList.add(new NotificationMenuItemModel(((CommunicationCenterBookingConfirmationNotificationCard.UserAction) it4.next()).getCommunicationCenterNotificationUserAction()));
            }
        }
        List<CommunicationCenterBookingConfirmationNotificationCard.RevealAction> listM138065i = card.m138065i();
        String accessibilityLabel = null;
        AnalyticsUiState analyticsUiState = (listM138065i == null || (revealAction = (CommunicationCenterBookingConfirmationNotificationCard.RevealAction) CollectionsKt.firstOrNull(listM138065i)) == null || (clientSideAnalytics = revealAction.getClientSideAnalytics()) == null) ? null : new AnalyticsUiState(clientSideAnalytics, false, 2, (DefaultConstructorMarker) null);
        CommunicationCenterBookingConfirmationNotificationCard.MoreMenuButton moreMenuButton2 = card.getMoreMenuButton();
        if (moreMenuButton2 != null && (communicationCenterNotificationMoreMenu = moreMenuButton2.getCommunicationCenterNotificationMoreMenu()) != null) {
            accessibilityLabel = communicationCenterNotificationMoreMenu.getAccessibilityLabel();
        }
        this(arrayList, analyticsUiState, accessibilityLabel);
    }
}
