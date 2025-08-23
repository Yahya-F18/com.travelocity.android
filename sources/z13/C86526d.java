package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import n13.C53608a;
import o03.ClientSideAnalytics;
import o03.EGDSSheet;
import o03.EGDSSheetTypePerViewSize;
import o03.IdentityButton;
import o03.IdentityLegalConsentPopupComponent;
import o03.IdentityLegalPopupAction;
import org.jetbrains.annotations.NotNull;
import r03.C63528a;
import v03.EventData;
import x03.EnumC81275c0;

/* compiled from: IdentityLegalConsentPopupComponentExtension.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\"\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u0004*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006\"\u0017\u0010\u000b\u001a\u0004\u0018\u00010\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\t\u0010\n\"\u0017\u0010\r\u001a\u0004\u0018\u00010\b*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b\f\u0010\n¨\u0006\u000e"}, m122960d2 = {"Lo03/b3;", "Ln13/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/b3;)Ln13/a;", "Lx03/c0;", "d", "(Lo03/b3;)Lx03/c0;", "egdsSheetTypeViewSize", "Lv03/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/b3;)Lv03/l;", "continueButtonAnalytics", "b", "cancelButtonAnalytics", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z13.d */
/* loaded from: classes3.dex */
public final class C86526d {
    @NotNull
    /* renamed from: a */
    public static final C53608a m271541a(@NotNull IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent) {
        Intrinsics.checkNotNullParameter(identityLegalConsentPopupComponent, "<this>");
        return new C53608a(identityLegalConsentPopupComponent.getConsentCheckBox());
    }

    /* renamed from: b */
    public static final EventData m271542b(@NotNull IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent) {
        IdentityButton identityButton;
        IdentityButton.Action action;
        IdentityLegalPopupAction identityLegalPopupAction;
        IdentityLegalPopupAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(identityLegalConsentPopupComponent, "<this>");
        IdentityLegalConsentPopupComponent.CancelButton cancelButton = identityLegalConsentPopupComponent.getCancelButton();
        if (cancelButton == null || (identityButton = cancelButton.getIdentityButton()) == null || (action = identityButton.getAction()) == null || (identityLegalPopupAction = action.getIdentityLegalPopupAction()) == null || (analytics = identityLegalPopupAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return C63528a.m197810a(clientSideAnalytics);
    }

    /* renamed from: c */
    public static final EventData m271543c(@NotNull IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent) {
        IdentityButton identityButton;
        IdentityButton.Action action;
        IdentityLegalPopupAction identityLegalPopupAction;
        IdentityLegalPopupAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(identityLegalConsentPopupComponent, "<this>");
        IdentityLegalConsentPopupComponent.ContinueButton continueButton = identityLegalConsentPopupComponent.getContinueButton();
        if (continueButton == null || (identityButton = continueButton.getIdentityButton()) == null || (action = identityButton.getAction()) == null || (identityLegalPopupAction = action.getIdentityLegalPopupAction()) == null || (analytics = identityLegalPopupAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return null;
        }
        return C63528a.m197810a(clientSideAnalytics);
    }

    /* renamed from: d */
    public static final EnumC81275c0 m271544d(@NotNull IdentityLegalConsentPopupComponent identityLegalConsentPopupComponent) {
        EGDSSheet eGDSSheet;
        List<EGDSSheet.SheetType> listM176285a;
        EGDSSheet.SheetType sheetType;
        EGDSSheetTypePerViewSize eGDSSheetTypePerViewSize;
        Intrinsics.checkNotNullParameter(identityLegalConsentPopupComponent, "<this>");
        IdentityLegalConsentPopupComponent.EgdsSheet egdsSheet = identityLegalConsentPopupComponent.getEgdsSheet();
        if (egdsSheet == null || (eGDSSheet = egdsSheet.getEGDSSheet()) == null || (listM176285a = eGDSSheet.m176285a()) == null || (sheetType = (EGDSSheet.SheetType) CollectionsKt.firstOrNull(listM176285a)) == null || (eGDSSheetTypePerViewSize = sheetType.getEGDSSheetTypePerViewSize()) == null) {
            return null;
        }
        return eGDSSheetTypePerViewSize.getViewSize();
    }
}
