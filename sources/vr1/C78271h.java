package vr1;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsStandardBadge;
import ge.EgdsStylizedText;
import java.util.List;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterMessageProductDetailQuery;
import re.CommunicationCenterButton;
import re.CommunicationCenterUiLinkAction;
import uz2.AbstractC76863d;

/* compiled from: ProductDetailExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005*\u00020\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\t\u001a\u0004\u0018\u00010\b*\u00020\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u0013\u0010\f\u001a\u0004\u0018\u00010\u000b*\u00020\b¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0001*\u00020\b¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0010\u0010\u0003\u001a\u001f\u0010\u0014\u001a\u0004\u0018\u00010\u0000*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\u00120\u0011¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwb/i$b;", "", "d", "(Lwb/i$b;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lge/r7;", "e", "(Lwb/i$b;)Lge/r7;", "Lre/rg;", "b", "(Lwb/i$b;)Lre/rg;", "Lge/m1;", "h", "(Lre/rg;)Lge/m1;", "g", "(Lre/rg;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/d3;", "Luz2/d;", "Lwb/i$e;", PhoneLaunchActivity.TAG, "(Ln0/d3;)Lwb/i$b;", "communication-center_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vr1.h */
/* loaded from: classes18.dex */
public final class C78271h {
    @NotNull
    /* renamed from: a */
    public static final String m245914a(@NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
        Icon icon;
        Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "<this>");
        CommunicationCenterMessageProductDetailQuery.NavigationIcon navigationIcon = communicationCenterMessageProductDetail.getNavigationIcon();
        String description = (navigationIcon == null || (icon = navigationIcon.getIcon()) == null) ? null : icon.getDescription();
        return description == null ? "" : description;
    }

    /* renamed from: b */
    public static final CommunicationCenterButton m245915b(@NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "<this>");
        CommunicationCenterMessageProductDetailQuery.ViewDetailButton viewDetailButton = communicationCenterMessageProductDetail.getViewDetailButton();
        if (viewDetailButton != null) {
            return viewDetailButton.getCommunicationCenterButton();
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final String m245916c(@NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
        EgdsStylizedText egdsStylizedText;
        Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "<this>");
        CommunicationCenterMessageProductDetailQuery.EntityName entityName = communicationCenterMessageProductDetail.getEntityName();
        String text = (entityName == null || (egdsStylizedText = entityName.getEgdsStylizedText()) == null) ? null : egdsStylizedText.getText();
        return text == null ? "" : text;
    }

    /* renamed from: d */
    public static final String m245917d(@NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
        List<CommunicationCenterMessageProductDetailQuery.Content> listM248585a;
        Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "<this>");
        CommunicationCenterMessageProductDetailQuery.EntityOwner entityOwner = communicationCenterMessageProductDetail.getEntityOwner();
        String text = entityOwner != null ? entityOwner.getText() : null;
        CommunicationCenterMessageProductDetailQuery.EntityOwner entityOwner2 = communicationCenterMessageProductDetail.getEntityOwner();
        if (entityOwner2 != null && (listM248585a = entityOwner2.m248585a()) != null) {
            int i14 = 0;
            for (Object obj : listM248585a) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                EgdsStylizedText egdsStylizedText = ((CommunicationCenterMessageProductDetailQuery.Content) obj).getEgdsStylizedText();
                String text2 = egdsStylizedText != null ? egdsStylizedText.getText() : null;
                text = ((Object) text) + (i14 == 0 ? String.valueOf(text2) : ", " + text2);
                i14 = i15;
            }
        }
        return text;
    }

    /* renamed from: e */
    public static final EgdsStandardBadge m245918e(@NotNull CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail communicationCenterMessageProductDetail) {
        Intrinsics.checkNotNullParameter(communicationCenterMessageProductDetail, "<this>");
        CommunicationCenterMessageProductDetailQuery.Status status = communicationCenterMessageProductDetail.getStatus();
        if (status != null) {
            return status.getEgdsStandardBadge();
        }
        return null;
    }

    /* renamed from: f */
    public static final CommunicationCenterMessageProductDetailQuery.CommunicationCenterMessageProductDetail m245919f(@NotNull InterfaceC53426d3<? extends AbstractC76863d<CommunicationCenterMessageProductDetailQuery.Data>> interfaceC53426d3) {
        CommunicationCenterMessageProductDetailQuery.CommunicationCenter communicationCenter;
        Intrinsics.checkNotNullParameter(interfaceC53426d3, "<this>");
        CommunicationCenterMessageProductDetailQuery.Data dataMo240752a = interfaceC53426d3.getValue().mo240752a();
        if (dataMo240752a == null || (communicationCenter = dataMo240752a.getCommunicationCenter()) == null) {
            return null;
        }
        return communicationCenter.getCommunicationCenterMessageProductDetail();
    }

    /* renamed from: g */
    public static final String m245920g(@NotNull CommunicationCenterButton communicationCenterButton) {
        CommunicationCenterUiLinkAction communicationCenterUiLinkAction;
        CommunicationCenterUiLinkAction.Resource resource;
        Intrinsics.checkNotNullParameter(communicationCenterButton, "<this>");
        CommunicationCenterButton.Action action = communicationCenterButton.getAction();
        if (action == null || (communicationCenterUiLinkAction = action.getCommunicationCenterUiLinkAction()) == null || (resource = communicationCenterUiLinkAction.getResource()) == null) {
            return null;
        }
        return resource.getValue();
    }

    /* renamed from: h */
    public static final EgdsButton m245921h(@NotNull CommunicationCenterButton communicationCenterButton) {
        Intrinsics.checkNotNullParameter(communicationCenterButton, "<this>");
        CommunicationCenterButton.Button button = communicationCenterButton.getButton();
        if (button != null) {
            return button.getEgdsButton();
        }
        return null;
    }
}
