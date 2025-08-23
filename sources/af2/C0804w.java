package af2;

import cd2.AbstractC7926l;
import cd2.LodgingCancellationInfo;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsBadge;
import ge.EgdsHeading;
import ge.EgdsIconRating;
import ge.EgdsPlainText;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.Mark;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.oq0;
import md0.sn3;
import md0.tn3;
import md0.uh1;
import md0.wh1;
import mk.LodgingProductCardQuery;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p497oy.LodgingCardChangeUnitDialogAction;
import p497oy.LodgingCardChangeUnitSheetAction;
import p497oy.LodgingCardGuestRating;
import p497oy.LodgingCardGuestRatingSection;
import p497oy.LodgingCardMoreDetailsTrigger;
import p497oy.LodgingCardProductSummarySection;
import p497oy.LodgingCardPropertyDetailsDialogAction;
import p497oy.LodgingCardPropertyDialogAction;
import p497oy.LodgingCardRating;
import p497oy.LodgingCardUnitDetailsDialogAction;
import p497oy.ShoppingLink;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import re.EgdsStylizedTextFragment;

/* compiled from: LodgingPropertyListingSummarySectionsData.kt */
@Metadata(m122959d1 = {"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007*\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0000¢\u0006\u0004\b\t\u0010\n\u001a!\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0012\u001a\u00020\u0011*\u0004\u0018\u00010\u0010H\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0015*\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u0015*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0013\u0010 \u001a\u00020\u001f*\u00020\u001eH\u0000¢\u0006\u0004\b \u0010!\u001a\u0013\u0010$\u001a\u00020#*\u00020\"H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020#*\u00020&H\u0000¢\u0006\u0004\b'\u0010(\u001a\u0013\u0010+\u001a\u00020**\u00020)H\u0000¢\u0006\u0004\b+\u0010,\u001a\u0013\u0010/\u001a\u00020.*\u00020-H\u0000¢\u0006\u0004\b/\u00100\u001a\u0013\u00103\u001a\u000202*\u000201H\u0000¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Loy/q2;", "Laf2/h;", "h", "(Loy/q2;)Laf2/h;", "Loy/c1;", "Lmk/a$h;", "lodgingCancellationInfo", "", "Laf2/b0;", "l", "(Loy/c1;Lmk/a$h;)Ljava/util/List;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lcd2/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILmk/a$h;)Lcd2/i;", "Lke/l;", "Laf2/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lke/l;)Laf2/c;", "Loy/k6$c;", "Laf2/e;", "e", "(Loy/k6$c;)Laf2/e;", "Loy/d7$c;", PhoneLaunchActivity.TAG, "(Loy/d7$c;)Laf2/e;", "Loy/d1$c;", "d", "(Loy/d1$c;)Laf2/e;", "Loy/i5;", "Laf2/x;", "j", "(Loy/i5;)Laf2/x;", "Loy/d7;", "Laf2/d;", "m", "(Loy/d7;)Laf2/d;", "Loy/k6;", "k", "(Loy/k6;)Laf2/d;", "Loy/m5$a;", "Laf2/y;", "b", "(Loy/m5$a;)Laf2/y;", "Loy/g2;", "Laf2/g;", "g", "(Loy/g2;)Laf2/g;", "Lge/i4$a;", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "i", "(Lge/i4$a;)Lcom/bex/graphqlmodels/egds/fragment/Icon;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: af2.w */
/* loaded from: classes19.dex */
public final class C0804w {
    /* renamed from: a */
    public static final LodgingCancellationInfo m2611a(int i14, LodgingProductCardQuery.PropertyCancellationInfo propertyCancellationInfo) {
        LodgingProductCardQuery.OnMishopUIText onMishopUIText;
        LodgingProductCardQuery.OnMishopUIText onMishopUIText2;
        sn3 theme = null;
        if (i14 != 0) {
            return null;
        }
        String text = (propertyCancellationInfo == null || (onMishopUIText2 = propertyCancellationInfo.getOnMishopUIText()) == null) ? null : onMishopUIText2.getText();
        if (propertyCancellationInfo != null && (onMishopUIText = propertyCancellationInfo.getOnMishopUIText()) != null) {
            theme = onMishopUIText.getTheme();
        }
        return new LodgingCancellationInfo(text, theme);
    }

    @NotNull
    /* renamed from: b */
    public static final ProductAmenity m2612b(@NotNull LodgingCardProductSummarySection.Amenity amenity) {
        Intrinsics.checkNotNullParameter(amenity, "<this>");
        return new ProductAmenity(C62963h.m195969j(amenity.getIcon().getIcon(), null, null, 3, null), amenity.getText());
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m2613c(ClientSideAnalytics clientSideAnalytics) {
        return new ClientSideAnalytics(clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null, clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null);
    }

    /* renamed from: d */
    public static final EGDSDialogToolbar m2614d(LodgingCardChangeUnitDialogAction.Toolbar toolbar) {
        return new EGDSDialogToolbar(toolbar.getCloseText(), toolbar.getTitle());
    }

    /* renamed from: e */
    public static final EGDSDialogToolbar m2615e(LodgingCardPropertyDetailsDialogAction.Toolbar toolbar) {
        return new EGDSDialogToolbar(toolbar.getEgdsDialogToolbar().getCloseText(), toolbar.getEgdsDialogToolbar().getTitle());
    }

    /* renamed from: f */
    public static final EGDSDialogToolbar m2616f(LodgingCardUnitDetailsDialogAction.Toolbar toolbar) {
        return new EGDSDialogToolbar(toolbar.getEgdsDialogToolbar().getCloseText(), toolbar.getEgdsDialogToolbar().getTitle());
    }

    @NotNull
    /* renamed from: g */
    public static final GuestRating m2617g(@NotNull LodgingCardGuestRating lodgingCardGuestRating) {
        Intrinsics.checkNotNullParameter(lodgingCardGuestRating, "<this>");
        ArrayList arrayList = new ArrayList();
        for (LodgingCardGuestRating.PhrasePart phrasePart : lodgingCardGuestRating.m183358b()) {
            EgdsIconRating egdsIconRating = phrasePart.getEgdsIconRating();
            if (egdsIconRating != null) {
                arrayList.add(new LodgingCardPhraseParts(new LodgingCardPhraseIcon(null, egdsIconRating.getRating(), m2619i(egdsIconRating.getIcon()), 1, null), null, null, null, 14, null));
            }
            EgdsStylizedTextFragment egdsStylizedTextFragment = phrasePart.getEgdsStylizedTextFragment();
            if (egdsStylizedTextFragment != null) {
                String text = egdsStylizedTextFragment.getText();
                sn3 theme = egdsStylizedTextFragment.getTheme();
                String rawValue = theme != null ? theme.getRawValue() : null;
                tn3 weight = egdsStylizedTextFragment.getWeight();
                String rawValue2 = weight != null ? weight.getRawValue() : null;
                String size = egdsStylizedTextFragment.getSize();
                String accessibility = egdsStylizedTextFragment.getAccessibility();
                if (accessibility == null) {
                    accessibility = egdsStylizedTextFragment.getText();
                }
                arrayList.add(new LodgingCardPhraseParts(null, new LodgingCardPhrase(text, rawValue, rawValue2, size, accessibility), null, null, 13, null));
            }
            EgdsPlainText egdsPlainText = phrasePart.getEgdsPlainText();
            if (egdsPlainText != null) {
                arrayList.add(new LodgingCardPhraseParts(null, new LodgingCardPhrase(egdsPlainText.getText(), null, null, null, null, 30, null), null, null, 13, null));
            }
            ShoppingLink shoppingLink = phrasePart.getShoppingLink();
            if (shoppingLink != null) {
                arrayList.add(new LodgingCardPhraseParts(null, null, new LodgingCardPhraseLink(shoppingLink.getActionId(), shoppingLink.getText()), null, 11, null));
            }
            LodgingCardGuestRating.OnShoppingActionableIcon onShoppingActionableIcon = phrasePart.getOnShoppingActionableIcon();
            if (onShoppingActionableIcon != null) {
                arrayList.add(new LodgingCardPhraseParts(null, null, null, onShoppingActionableIcon, 7, null));
            }
        }
        return new GuestRating(null, arrayList, (LodgingCardGuestRating.TopRatedSentiment) CollectionsKt.firstOrNull(lodgingCardGuestRating.m183359c()), lodgingCardGuestRating.m183357a(), 1, null);
    }

    @NotNull
    /* renamed from: h */
    public static final GuestRatingSection m2618h(@NotNull LodgingCardGuestRatingSection lodgingCardGuestRatingSection) {
        LodgingCardRating lodgingCardRating;
        List listM123527n;
        EgdsBadge egdsBadge;
        LodgingCardGuestRating lodgingCardGuestRating;
        Intrinsics.checkNotNullParameter(lodgingCardGuestRatingSection, "<this>");
        LodgingCardGuestRatingSection.OnLodgingCardPhrase onLodgingCardPhrase = lodgingCardGuestRatingSection.getOnLodgingCardPhrase();
        EgdsStandardBadge egdsStandardBadge = null;
        if (onLodgingCardPhrase != null && (lodgingCardGuestRating = onLodgingCardPhrase.getLodgingCardGuestRating()) != null) {
            return new GuestRatingSection(null, C41062e.m123518e(m2617g(lodgingCardGuestRating)));
        }
        LodgingCardGuestRatingSection.OnLodgingCardRating onLodgingCardRating = lodgingCardGuestRatingSection.getOnLodgingCardRating();
        if (onLodgingCardRating == null || (lodgingCardRating = onLodgingCardRating.getLodgingCardRating()) == null) {
            return new GuestRatingSection(null, C41063f.m123527n());
        }
        List<LodgingCardRating.Phrase> listM184171b = lodgingCardRating.m184171b();
        if (listM184171b != null) {
            List<LodgingCardRating.Phrase> list = listM184171b;
            listM123527n = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                listM123527n.add(m2617g(((LodgingCardRating.Phrase) it.next()).getLodgingCardGuestRating()));
            }
        } else {
            listM123527n = C41063f.m123527n();
        }
        LodgingCardRating.Badge badge = lodgingCardRating.getBadge();
        if (badge != null && (egdsBadge = badge.getEgdsBadge()) != null) {
            egdsStandardBadge = egdsBadge.getEgdsStandardBadge();
        }
        return new GuestRatingSection(egdsStandardBadge, listM123527n);
    }

    @NotNull
    /* renamed from: i */
    public static final Icon m2619i(@NotNull EgdsIconRating.Icon icon) {
        Intrinsics.checkNotNullParameter(icon, "<this>");
        String id4 = icon.getIcon().getId();
        String description = icon.getIcon().getDescription();
        uh1 size = icon.getIcon().getSize();
        wh1 theme = icon.getIcon().getTheme();
        return new Icon(id4, description, size, icon.getIcon().getToken(), theme, icon.getIcon().getTitle(), icon.getIcon().getSpotLight());
    }

    @NotNull
    /* renamed from: j */
    public static final MoreDetailsTrigger m2620j(@NotNull LodgingCardMoreDetailsTrigger lodgingCardMoreDetailsTrigger) {
        Icon icon;
        Intrinsics.checkNotNullParameter(lodgingCardMoreDetailsTrigger, "<this>");
        String accessibilityLabel = lodgingCardMoreDetailsTrigger.getAccessibilityLabel();
        ClientSideAnalytics clientSideAnalyticsM2613c = m2613c(lodgingCardMoreDetailsTrigger.getAnalytics().getClientSideAnalytics());
        LodgingCardMoreDetailsTrigger.Icon icon2 = lodgingCardMoreDetailsTrigger.getIcon();
        return new MoreDetailsTrigger(accessibilityLabel, clientSideAnalyticsM2613c, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken(), lodgingCardMoreDetailsTrigger.getLabel());
    }

    @NotNull
    /* renamed from: k */
    public static final DetailsDialogAction m2621k(@NotNull LodgingCardPropertyDetailsDialogAction lodgingCardPropertyDetailsDialogAction) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(lodgingCardPropertyDetailsDialogAction, "<this>");
        LodgingCardPropertyDetailsDialogAction.CloseAnalytics closeAnalytics = lodgingCardPropertyDetailsDialogAction.getDialog().getCloseAnalytics();
        return new DetailsDialogAction((closeAnalytics == null || (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) == null) ? null : m2613c(clientSideAnalytics), m2615e(lodgingCardPropertyDetailsDialogAction.getDialog().getToolbar()), m2620j(lodgingCardPropertyDetailsDialogAction.getTrigger().getLodgingCardMoreDetailsTrigger()));
    }

    @NotNull
    /* renamed from: l */
    public static final List<SummarySection> m2622l(@NotNull LodgingCard lodgingCard, LodgingProductCardQuery.PropertyCancellationInfo propertyCancellationInfo) {
        Iterator it;
        int i14;
        SummarySection summarySection;
        PropertyLink propertyLink;
        ArrayList arrayList;
        LodgingCardProductSummarySection lodgingCardProductSummarySection;
        List listM123527n;
        List<LodgingCardProductSummarySection.ListItem> listM183724a;
        Iterator it4;
        LodgingCardProductSummarySection lodgingCardProductSummarySection2;
        int i15;
        FooterMessageData footerMessageData;
        C62970o c62970oM196001l;
        Mark mark;
        List<LodgingCard.Message> listM183139f;
        EgdsHeading egdsHeading;
        LodgingCardProductSummarySection.OnImage onImage;
        Image image;
        LodgingCardGuestRatingSection lodgingCardGuestRatingSection;
        LodgingCardPropertyDialogAction.OnLodgingCardPropertyDetailsDialog onLodgingCardPropertyDetailsDialog;
        LodgingCardPropertyDetailsDialogAction lodgingCardPropertyDetailsDialogAction;
        LodgingCardPropertyDialogAction.OnLodgingCardUnitDetailsDialog onLodgingCardUnitDetailsDialog;
        LodgingCardUnitDetailsDialogAction lodgingCardUnitDetailsDialogAction;
        LodgingCardChangeUnitSheetAction.Trigger trigger;
        LodgingCardMoreDetailsTrigger lodgingCardMoreDetailsTrigger;
        LodgingCardChangeUnitSheetAction.Sheet sheet;
        LodgingCardChangeUnitSheetAction.Sheet sheet2;
        LodgingCardChangeUnitSheetAction.CloseAnalytics closeAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        LodgingCardChangeUnitDialogAction.Trigger trigger2;
        LodgingCardMoreDetailsTrigger lodgingCardMoreDetailsTrigger2;
        LodgingCardChangeUnitDialogAction.Dialog dialog;
        LodgingCardChangeUnitDialogAction.Toolbar toolbar;
        LodgingCardChangeUnitDialogAction.Dialog dialog2;
        LodgingCardChangeUnitDialogAction.CloseAnalytics closeAnalytics2;
        ClientSideAnalytics clientSideAnalytics2;
        LodgingCard lodgingCard2 = lodgingCard;
        Intrinsics.checkNotNullParameter(lodgingCard2, "<this>");
        List<LodgingCard.SummarySection> listM183021v = lodgingCard2.m183021v();
        int i16 = 10;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM183021v, 10));
        Iterator it5 = listM183021v.iterator();
        int i17 = 0;
        while (it5.hasNext()) {
            Object next = it5.next();
            int i18 = i17 + 1;
            if (i17 < 0) {
                C41063f.m123537x();
            }
            LodgingCardProductSummarySection lodgingCardProductSummarySection3 = ((LodgingCard.SummarySection) next).getLodgingCardProductSummarySection();
            if (lodgingCardProductSummarySection3 != null) {
                LodgingCardProductSummarySection.ChangeActionDialog changeActionDialog = lodgingCardProductSummarySection3.getChangeActionDialog();
                LodgingCardChangeUnitDialogAction lodgingCardChangeUnitDialogAction = changeActionDialog != null ? changeActionDialog.getLodgingCardChangeUnitDialogAction() : null;
                ChangeActionDialog changeActionDialog2 = new ChangeActionDialog((lodgingCardChangeUnitDialogAction == null || (dialog2 = lodgingCardChangeUnitDialogAction.getDialog()) == null || (closeAnalytics2 = dialog2.getCloseAnalytics()) == null || (clientSideAnalytics2 = closeAnalytics2.getClientSideAnalytics()) == null) ? null : m2613c(clientSideAnalytics2), (lodgingCardChangeUnitDialogAction == null || (dialog = lodgingCardChangeUnitDialogAction.getDialog()) == null || (toolbar = dialog.getToolbar()) == null) ? null : m2614d(toolbar), (lodgingCardChangeUnitDialogAction == null || (trigger2 = lodgingCardChangeUnitDialogAction.getTrigger()) == null || (lodgingCardMoreDetailsTrigger2 = trigger2.getLodgingCardMoreDetailsTrigger()) == null) ? null : m2620j(lodgingCardMoreDetailsTrigger2));
                LodgingCardProductSummarySection.ChangeActionSheet changeActionSheet = lodgingCardProductSummarySection3.getChangeActionSheet();
                LodgingCardChangeUnitSheetAction lodgingCardChangeUnitSheetAction = changeActionSheet != null ? changeActionSheet.getLodgingCardChangeUnitSheetAction() : null;
                ChangeActionSheet changeActionSheet2 = new ChangeActionSheet((lodgingCardChangeUnitSheetAction == null || (sheet2 = lodgingCardChangeUnitSheetAction.getSheet()) == null || (closeAnalytics = sheet2.getCloseAnalytics()) == null || (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) == null) ? null : m2613c(clientSideAnalytics), (lodgingCardChangeUnitSheetAction == null || (sheet = lodgingCardChangeUnitSheetAction.getSheet()) == null) ? null : sheet.getCloseText(), (lodgingCardChangeUnitSheetAction == null || (trigger = lodgingCardChangeUnitSheetAction.getTrigger()) == null || (lodgingCardMoreDetailsTrigger = trigger.getLodgingCardMoreDetailsTrigger()) == null) ? null : m2620j(lodgingCardMoreDetailsTrigger));
                LodgingCardProductSummarySection.DetailsAction detailsAction = lodgingCardProductSummarySection3.getDetailsAction();
                LodgingCardPropertyDialogAction lodgingCardPropertyDialogAction = detailsAction != null ? detailsAction.getLodgingCardPropertyDialogAction() : null;
                PropertyDialogAction propertyDialogAction = new PropertyDialogAction((lodgingCardPropertyDialogAction == null || (onLodgingCardUnitDetailsDialog = lodgingCardPropertyDialogAction.getOnLodgingCardUnitDetailsDialog()) == null || (lodgingCardUnitDetailsDialogAction = onLodgingCardUnitDetailsDialog.getLodgingCardUnitDetailsDialogAction()) == null) ? null : m2623m(lodgingCardUnitDetailsDialogAction), (lodgingCardPropertyDialogAction == null || (onLodgingCardPropertyDetailsDialog = lodgingCardPropertyDialogAction.getOnLodgingCardPropertyDetailsDialog()) == null || (lodgingCardPropertyDetailsDialogAction = onLodgingCardPropertyDetailsDialog.getLodgingCardPropertyDetailsDialogAction()) == null) ? null : m2621k(lodgingCardPropertyDetailsDialogAction));
                LodgingCardProductSummarySection.DetailsLink detailsLink = lodgingCardProductSummarySection3.getDetailsLink();
                if (detailsLink != null) {
                    String actionId = detailsLink.getOnShoppingLink().getActionId();
                    String text = detailsLink.getOnShoppingLink().getText();
                    LodgingCardProductSummarySection.TrailingIcon trailingIcon = detailsLink.getOnShoppingLink().getTrailingIcon();
                    propertyLink = new PropertyLink(actionId, text, trailingIcon != null ? trailingIcon.getIcon() : null, detailsLink.getOnShoppingLink().getAccessibility());
                } else {
                    propertyLink = null;
                }
                LodgingCardProductSummarySection.GuestRatingSectionV2 guestRatingSectionV2 = lodgingCardProductSummarySection3.getGuestRatingSectionV2();
                GuestRatingSection guestRatingSectionM2618h = (guestRatingSectionV2 == null || (lodgingCardGuestRatingSection = guestRatingSectionV2.getLodgingCardGuestRatingSection()) == null) ? null : m2618h(lodgingCardGuestRatingSection);
                LodgingCardProductSummarySection.VendorLogo vendorLogo = lodgingCardProductSummarySection3.getVendorLogo();
                VendorIcon vendorIcon = (vendorLogo == null || (onImage = vendorLogo.getOnImage()) == null || (image = onImage.getImage()) == null) ? null : new VendorIcon(image.m120543g(), image.m120541e(), image.m120540d());
                LodgingCardProductSummarySection.Heading heading = lodgingCardProductSummarySection3.getHeading();
                String text2 = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
                List<LodgingCardProductSummarySection.Amenity> listM183703a = lodgingCardProductSummarySection3.m183703a();
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM183703a, i16));
                Iterator<T> it6 = listM183703a.iterator();
                while (it6.hasNext()) {
                    arrayList3.add(m2612b((LodgingCardProductSummarySection.Amenity) it6.next()));
                }
                LodgingCard.HeadingSection headingSection = lodgingCard2.getHeadingSection();
                if (headingSection == null || (listM183139f = headingSection.m183139f()) == null) {
                    arrayList = null;
                } else {
                    List<LodgingCard.Message> list = listM183139f;
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(list, i16));
                    Iterator<T> it7 = list.iterator();
                    while (it7.hasNext()) {
                        arrayList4.add((LodgingCard.Message) it7.next());
                    }
                    arrayList = arrayList4;
                }
                LodgingCardProductSummarySection.FooterMessages footerMessages = lodgingCardProductSummarySection3.getFooterMessages();
                if (footerMessages == null || (listM183724a = footerMessages.m183724a()) == null) {
                    it = it5;
                    lodgingCardProductSummarySection = lodgingCardProductSummarySection3;
                    i14 = i18;
                    listM123527n = C41063f.m123527n();
                } else {
                    listM123527n = new ArrayList();
                    Iterator<T> it8 = listM183724a.iterator();
                    while (it8.hasNext()) {
                        LodgingCardProductSummarySection.OnEGDSTextWithMarkListItem onEGDSTextWithMarkListItem = ((LodgingCardProductSummarySection.ListItem) it8.next()).getOnEGDSTextWithMarkListItem();
                        if (onEGDSTextWithMarkListItem != null) {
                            String text3 = onEGDSTextWithMarkListItem.getText();
                            it4 = it5;
                            AbstractC7926l.Companion companion = AbstractC7926l.INSTANCE;
                            oq0 style = onEGDSTextWithMarkListItem.getStyle();
                            AbstractC7926l abstractC7926lM32575a = companion.m32575a(style != null ? style.getRawValue() : null);
                            LodgingCardProductSummarySection.Mark mark2 = onEGDSTextWithMarkListItem.getMark();
                            if (mark2 == null || (mark = mark2.getMark()) == null) {
                                lodgingCardProductSummarySection2 = lodgingCardProductSummarySection3;
                                i15 = i18;
                                c62970oM196001l = null;
                            } else {
                                lodgingCardProductSummarySection2 = lodgingCardProductSummarySection3;
                                i15 = i18;
                                c62970oM196001l = C62974s.m196001l(mark, null, 1, null);
                            }
                            footerMessageData = new FooterMessageData(text3, abstractC7926lM32575a, c62970oM196001l);
                        } else {
                            it4 = it5;
                            lodgingCardProductSummarySection2 = lodgingCardProductSummarySection3;
                            i15 = i18;
                            footerMessageData = null;
                        }
                        if (footerMessageData != null) {
                            listM123527n.add(footerMessageData);
                        }
                        lodgingCardProductSummarySection3 = lodgingCardProductSummarySection2;
                        it5 = it4;
                        i18 = i15;
                    }
                    it = it5;
                    lodgingCardProductSummarySection = lodgingCardProductSummarySection3;
                    i14 = i18;
                }
                summarySection = new SummarySection(text2, arrayList3, arrayList, changeActionDialog2, changeActionSheet2, propertyDialogAction, propertyLink, guestRatingSectionM2618h, listM123527n, vendorIcon, lodgingCardProductSummarySection.getHighlightMessages(), (LodgingCardProductSummarySection.TopRatedSentimentV2) CollectionsKt.firstOrNull(lodgingCardProductSummarySection.m183712j()), m2611a(i17, propertyCancellationInfo));
            } else {
                it = it5;
                i14 = i18;
                summarySection = new SummarySection(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
            }
            arrayList2.add(summarySection);
            lodgingCard2 = lodgingCard;
            it5 = it;
            i17 = i14;
            i16 = 10;
        }
        return arrayList2;
    }

    @NotNull
    /* renamed from: m */
    public static final DetailsDialogAction m2623m(@NotNull LodgingCardUnitDetailsDialogAction lodgingCardUnitDetailsDialogAction) {
        ClientSideAnalytics clientSideAnalytics;
        Intrinsics.checkNotNullParameter(lodgingCardUnitDetailsDialogAction, "<this>");
        LodgingCardUnitDetailsDialogAction.CloseAnalytics closeAnalytics = lodgingCardUnitDetailsDialogAction.getDialog().getCloseAnalytics();
        return new DetailsDialogAction((closeAnalytics == null || (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) == null) ? null : m2613c(clientSideAnalytics), m2616f(lodgingCardUnitDetailsDialogAction.getDialog().getToolbar()), m2620j(lodgingCardUnitDetailsDialogAction.getTrigger().getLodgingCardMoreDetailsTrigger()));
    }
}
