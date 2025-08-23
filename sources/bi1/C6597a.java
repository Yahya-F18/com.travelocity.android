package bi1;

import ad3.EGDSRadioButtonAttributes;
import ci1.ActivityRadioGroupDialog;
import ci1.ActivityTravelerSelectorDialog;
import ci1.AddToTrip;
import ci1.CallBackMessage;
import ci1.Footer;
import ci1.LineItem;
import ci1.ModifyTrip;
import ci1.OfferTripAction;
import ci1.PriceDetails;
import ci1.PriceDisplay;
import ci1.RadioButtonAttributes;
import ci1.RadioGroupData;
import ci1.RemoveTrip;
import ci1.Selection;
import ci1.TravelerStepInputData;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsButton;
import ge.EgdsFullScreenDialog;
import ge.EgdsHeading;
import ge.EgdsPriceLockup;
import ge.EgdsRadioGroup;
import ge.EgdsStandardBadge;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.UITertiaryButton;
import ke.UiPrimaryButton;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p707wk.ActivityAddToTripActionFragment;
import p707wk.ActivityRemoveTripActionFragment;
import p707wk.ActivityUpdateTripActionFragment;
import p707wk.OfferTripUpdateButtonsFragment;
import p707wk.Offers;

/* compiled from: CommonMapperExtentions.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\n\u001a\u00020\t*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0013\u0010\r\u001a\u00020\f*\u00020\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0013\u0010\u0011\u001a\u00020\u0010*\u00020\u000fH\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0010*\u00020\u0013H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0010*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0013\u0010\u001b\u001a\u00020\u001a*\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\u0000*\b\u0012\u0004\u0012\u00020!0\u0000H\u0000¢\u0006\u0004\b#\u0010\u0004\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0013\u0010*\u001a\u00020)*\u00020(H\u0000¢\u0006\u0004\b*\u0010+¨\u0006,"}, m122960d2 = {"", "Lwk/cb$z;", "Lci1/v;", "k", "(Ljava/util/List;)Ljava/util/List;", "Lwk/ua;", "Lci1/c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lwk/ua;)Lci1/c;", "Lci1/u;", "l", "(Lwk/ua;)Lci1/u;", "Lci1/m;", "e", "(Lwk/ua;)Lci1/m;", "Lwk/d;", "Lci1/o;", PhoneLaunchActivity.TAG, "(Lwk/d;)Lci1/o;", "Lwk/o6;", "i", "(Lwk/o6;)Lci1/o;", "Lwk/ha;", "j", "(Lwk/ha;)Lci1/o;", "Lwk/cb$u;", "Lci1/b;", "b", "(Lwk/cb$u;)Lci1/b;", "Lwk/cb$t;", "Lci1/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lwk/cb$t;)Lci1/a;", "Lci1/s;", "Lad3/a;", "d", "Lwk/cb$v;", "Lci1/q;", "g", "(Lwk/cb$v;)Lci1/q;", "Lwk/cb$w;", "Lci1/r;", "h", "(Lwk/cb$w;)Lci1/r;", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bi1.a */
/* loaded from: classes18.dex */
public final class C6597a {
    @NotNull
    /* renamed from: a */
    public static final ActivityRadioGroupDialog m28659a(@NotNull Offers.OnActivityRadioGroupDialog onActivityRadioGroupDialog) {
        EgdsHeading egdsHeading;
        Intrinsics.checkNotNullParameter(onActivityRadioGroupDialog, "<this>");
        String title = onActivityRadioGroupDialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getTitle();
        EgdsButton egdsButton = onActivityRadioGroupDialog.getDoneButton().getEgdsButton();
        String groupName = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getGroupName();
        Offers.Heading1 heading = onActivityRadioGroupDialog.getHeading();
        String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        List<EgdsRadioGroup.Option> listM88369e = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().m88369e();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM88369e, 10));
        for (EgdsRadioGroup.Option option : listM88369e) {
            arrayList.add(new RadioButtonAttributes(option.getEgdsRadioButton().getLabel(), option.getEgdsRadioButton().getLabelSuffix(), option.getEgdsRadioButton().getDescription(), !option.getEgdsRadioButton().getDisabled(), null, null, option.getEgdsRadioButton().getValue(), 48, null));
        }
        String selected = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getSelected();
        Iterator<EgdsRadioGroup.Option> it = onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().m88369e().iterator();
        int i14 = 0;
        while (true) {
            if (!it.hasNext()) {
                i14 = -1;
                break;
            }
            if (Intrinsics.m123810e(it.next().getEgdsRadioButton().getValue(), onActivityRadioGroupDialog.getRadioGroup().getEgdsRadioGroup().getSelected())) {
                break;
            }
            i14++;
        }
        RadioGroupData radioGroupData = new RadioGroupData(groupName, text, arrayList, selected, i14);
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics = onActivityRadioGroupDialog.getDialog().getEgdsFullScreenDialog().getCloseAnalytics();
        return new ActivityRadioGroupDialog(title, radioGroupData, egdsButton, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null, onActivityRadioGroupDialog.getTrigger().getActivityFakeInputDialogTrigger());
    }

    @NotNull
    /* renamed from: b */
    public static final ActivityTravelerSelectorDialog m28660b(@NotNull Offers.OnActivityTravelerSelectorDialog onActivityTravelerSelectorDialog) {
        EgdsHeading egdsHeading;
        Intrinsics.checkNotNullParameter(onActivityTravelerSelectorDialog, "<this>");
        String title = onActivityTravelerSelectorDialog.getDialog().getEgdsFullScreenDialog().getToolbar().getEgdsDialogToolbar().getTitle();
        Offers.Heading heading = onActivityTravelerSelectorDialog.getHeading();
        String text = (heading == null || (egdsHeading = heading.getEgdsHeading()) == null) ? null : egdsHeading.getText();
        List<Offers.TicketsStepInput> listM251100d = onActivityTravelerSelectorDialog.m251100d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM251100d, 10));
        Iterator<T> it = listM251100d.iterator();
        while (it.hasNext()) {
            arrayList.add(((Offers.TicketsStepInput) it.next()).getEgdsStepInput());
        }
        TravelerStepInputData travelerStepInputData = new TravelerStepInputData(text, arrayList);
        EgdsButton egdsButton = onActivityTravelerSelectorDialog.getDoneButton().getEgdsButton();
        EgdsFullScreenDialog.CloseAnalytics closeAnalytics = onActivityTravelerSelectorDialog.getDialog().getEgdsFullScreenDialog().getCloseAnalytics();
        return new ActivityTravelerSelectorDialog(title, travelerStepInputData, egdsButton, closeAnalytics != null ? closeAnalytics.getClientSideAnalytics() : null, onActivityTravelerSelectorDialog.getTrigger().getActivityFakeInputDialogTrigger());
    }

    @NotNull
    /* renamed from: c */
    public static final AddToTrip m28661c(@NotNull OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment) {
        ActivityAddToTripActionFragment activityAddToTripActionFragment;
        Intrinsics.checkNotNullParameter(offerTripUpdateButtonsFragment, "<this>");
        OfferTripUpdateButtonsFragment.AddToTrip addToTrip = offerTripUpdateButtonsFragment.getAddToTrip();
        OfferTripAction offerTripActionM28664f = null;
        UiPrimaryButton uiPrimaryButton = addToTrip != null ? addToTrip.getUiPrimaryButton() : null;
        OfferTripUpdateButtonsFragment.AddToTripAction addToTripAction = offerTripUpdateButtonsFragment.getAddToTripAction();
        if (addToTripAction != null && (activityAddToTripActionFragment = addToTripAction.getActivityAddToTripActionFragment()) != null) {
            offerTripActionM28664f = m28664f(activityAddToTripActionFragment);
        }
        return new AddToTrip(uiPrimaryButton, offerTripActionM28664f);
    }

    @NotNull
    /* renamed from: d */
    public static final List<EGDSRadioButtonAttributes> m28662d(@NotNull List<RadioButtonAttributes> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<RadioButtonAttributes> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (RadioButtonAttributes radioButtonAttributes : list2) {
            arrayList.add(new EGDSRadioButtonAttributes(radioButtonAttributes.getLabel(), radioButtonAttributes.getSuffix(), radioButtonAttributes.getDescription(), radioButtonAttributes.getIsEnabled()));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final ModifyTrip m28663e(@NotNull OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment) {
        ActivityUpdateTripActionFragment activityUpdateTripActionFragment;
        Intrinsics.checkNotNullParameter(offerTripUpdateButtonsFragment, "<this>");
        OfferTripUpdateButtonsFragment.UpdateTrip updateTrip = offerTripUpdateButtonsFragment.getUpdateTrip();
        OfferTripAction offerTripActionM28668j = null;
        UiPrimaryButton uiPrimaryButton = updateTrip != null ? updateTrip.getUiPrimaryButton() : null;
        OfferTripUpdateButtonsFragment.UpdateTripAction updateTripAction = offerTripUpdateButtonsFragment.getUpdateTripAction();
        if (updateTripAction != null && (activityUpdateTripActionFragment = updateTripAction.getActivityUpdateTripActionFragment()) != null) {
            offerTripActionM28668j = m28668j(activityUpdateTripActionFragment);
        }
        return new ModifyTrip(uiPrimaryButton, offerTripActionM28668j);
    }

    @NotNull
    /* renamed from: f */
    public static final OfferTripAction m28664f(@NotNull ActivityAddToTripActionFragment activityAddToTripActionFragment) {
        Intrinsics.checkNotNullParameter(activityAddToTripActionFragment, "<this>");
        ActivityAddToTripActionFragment.CallbackMessages callbackMessages = activityAddToTripActionFragment.getCallbackMessages();
        String success = callbackMessages != null ? callbackMessages.getSuccess() : null;
        ActivityAddToTripActionFragment.CallbackMessages callbackMessages2 = activityAddToTripActionFragment.getCallbackMessages();
        return new OfferTripAction(new CallBackMessage(callbackMessages2 != null ? callbackMessages2.getFailure() : null, success), activityAddToTripActionFragment.getOfferNaturalKey().getOfferProductNaturalKey(), null, null, activityAddToTripActionFragment.getClientSideAnalytics().getClientSideAnalytics(), 12, null);
    }

    @NotNull
    /* renamed from: g */
    public static final PriceDetails m28665g(@NotNull Offers.PriceDetails priceDetails) {
        Intrinsics.checkNotNullParameter(priceDetails, "<this>");
        Offers.Badge badge = priceDetails.getBadge();
        ArrayList arrayList = null;
        EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
        String totalTitle = priceDetails.getTotalTitle();
        String detailsTitle = priceDetails.getDetailsTitle();
        PriceDisplay priceDisplayM28666h = m28666h(priceDetails.getPriceDisplay());
        List<Offers.LineItem> listM251105d = priceDetails.m251105d();
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM251105d, 10));
        for (Offers.LineItem lineItem : listM251105d) {
            arrayList2.add(new LineItem(lineItem.getLockupPrice(), lineItem.getPriceBreakdown(), lineItem.getStrikeThroughPrice()));
        }
        List<Offers.Footer> listM251104c = priceDetails.m251104c();
        if (listM251104c != null) {
            List<Offers.Footer> list = listM251104c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (Offers.Footer footer : list) {
                arrayList.add(new Footer(footer.getActivityDisclaimerDialogObject(), footer.getEgdsPlainText()));
            }
        }
        return new PriceDetails(egdsStandardBadge, totalTitle, detailsTitle, priceDisplayM28666h, arrayList2, arrayList);
    }

    @NotNull
    /* renamed from: h */
    public static final PriceDisplay m28666h(@NotNull Offers.PriceDisplay priceDisplay) {
        Intrinsics.checkNotNullParameter(priceDisplay, "<this>");
        Offers.PriceLockup priceLockup = priceDisplay.getPriceLockup();
        EgdsPriceLockup egdsPriceLockup = priceLockup != null ? priceLockup.getEgdsPriceLockup() : null;
        Offers.Disclaimer disclaimer = priceDisplay.getDisclaimer();
        return new PriceDisplay(egdsPriceLockup, disclaimer != null ? disclaimer.getActivityDisclaimerDialogObject() : null);
    }

    @NotNull
    /* renamed from: i */
    public static final OfferTripAction m28667i(@NotNull ActivityRemoveTripActionFragment activityRemoveTripActionFragment) {
        Intrinsics.checkNotNullParameter(activityRemoveTripActionFragment, "<this>");
        ActivityRemoveTripActionFragment.CallbackMessages callbackMessages = activityRemoveTripActionFragment.getCallbackMessages();
        String success = callbackMessages != null ? callbackMessages.getSuccess() : null;
        ActivityRemoveTripActionFragment.CallbackMessages callbackMessages2 = activityRemoveTripActionFragment.getCallbackMessages();
        CallBackMessage callBackMessage = new CallBackMessage(callbackMessages2 != null ? callbackMessages2.getFailure() : null, success);
        List<ActivityRemoveTripActionFragment.OfferNaturalKey> listM251617d = activityRemoveTripActionFragment.m251617d();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM251617d, 10));
        Iterator<T> it = listM251617d.iterator();
        while (it.hasNext()) {
            arrayList.add(((ActivityRemoveTripActionFragment.OfferNaturalKey) it.next()).getOfferProductNaturalKey());
        }
        return new OfferTripAction(callBackMessage, null, arrayList, null, activityRemoveTripActionFragment.getClientSideAnalytics().getClientSideAnalytics(), 10, null);
    }

    @NotNull
    /* renamed from: j */
    public static final OfferTripAction m28668j(@NotNull ActivityUpdateTripActionFragment activityUpdateTripActionFragment) {
        Intrinsics.checkNotNullParameter(activityUpdateTripActionFragment, "<this>");
        ActivityUpdateTripActionFragment.CallbackMessages callbackMessages = activityUpdateTripActionFragment.getCallbackMessages();
        String success = callbackMessages != null ? callbackMessages.getSuccess() : null;
        ActivityUpdateTripActionFragment.CallbackMessages callbackMessages2 = activityUpdateTripActionFragment.getCallbackMessages();
        return new OfferTripAction(new CallBackMessage(callbackMessages2 != null ? callbackMessages2.getFailure() : null, success), activityUpdateTripActionFragment.getNewOfferNaturalKey().getOfferProductNaturalKey(), null, activityUpdateTripActionFragment.getOldOfferNaturalKey().getOfferProductNaturalKey(), activityUpdateTripActionFragment.getClientSideAnalytics().getClientSideAnalytics(), 4, null);
    }

    @NotNull
    /* renamed from: k */
    public static final List<Selection> m28669k(List<Offers.Selection> list) {
        ArrayList arrayList = null;
        if (list != null) {
            List<Offers.Selection> list2 = list;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            for (Offers.Selection selection : list2) {
                Offers.OnActivityTravelerSelectorDialog onActivityTravelerSelectorDialog = selection.getOnActivityTravelerSelectorDialog();
                ActivityTravelerSelectorDialog activityTravelerSelectorDialogM28660b = onActivityTravelerSelectorDialog != null ? m28660b(onActivityTravelerSelectorDialog) : null;
                Offers.OnActivityRadioGroupDialog onActivityRadioGroupDialog = selection.getOnActivityRadioGroupDialog();
                arrayList2.add(new Selection(activityTravelerSelectorDialogM28660b, onActivityRadioGroupDialog != null ? m28659a(onActivityRadioGroupDialog) : null, selection.getOnActivityOfferSelectionGraphicText()));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    @NotNull
    /* renamed from: l */
    public static final RemoveTrip m28670l(@NotNull OfferTripUpdateButtonsFragment offerTripUpdateButtonsFragment) {
        ActivityRemoveTripActionFragment activityRemoveTripActionFragment;
        Intrinsics.checkNotNullParameter(offerTripUpdateButtonsFragment, "<this>");
        OfferTripUpdateButtonsFragment.RemoveFromTrip removeFromTrip = offerTripUpdateButtonsFragment.getRemoveFromTrip();
        OfferTripAction offerTripActionM28667i = null;
        UITertiaryButton uITertiaryButton = removeFromTrip != null ? removeFromTrip.getUITertiaryButton() : null;
        OfferTripUpdateButtonsFragment.RemoveFromTripAction removeFromTripAction = offerTripUpdateButtonsFragment.getRemoveFromTripAction();
        if (removeFromTripAction != null && (activityRemoveTripActionFragment = removeFromTripAction.getActivityRemoveTripActionFragment()) != null) {
            offerTripActionM28667i = m28667i(activityRemoveTripActionFragment);
        }
        return new RemoveTrip(uITertiaryButton, offerTripActionM28667i);
    }
}
