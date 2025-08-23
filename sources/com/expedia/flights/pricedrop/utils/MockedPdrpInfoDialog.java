package com.expedia.flights.pricedrop.utils;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.flights.pricedrop.data.FlightsActionButton;
import com.expedia.flights.pricedrop.data.ListItem;
import com.expedia.flights.pricedrop.data.StandardLink;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.g31;
import md0.hn0;
import md0.io0;
import md0.j31;
import md0.s11;
import md0.u41;
import md0.uh1;
import md0.um0;
import md0.uq4;
import md0.vm0;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p415lq.ClientActionFragment;
import p415lq.DialogBulletedList;
import p415lq.DialogHeading;
import p415lq.DialogIillustration;
import p415lq.DialogParagraph;
import p415lq.EGDSActionDialogFragment;
import p415lq.EGDSButtonFragment;
import p415lq.EGDSDialogFragment;
import p415lq.FlightsActionButtonFragment;
import p415lq.FlightsClickActionFragment;
import p415lq.FlightsDialogCloseActionFragment;
import p415lq.FlightsDialogTriggerFragment;
import p415lq.FlightsFareChoiceInformation;
import p415lq.PriceDropProtectionDialog;
import p415lq.PriceDropProtectionDialogContent;
import p415lq.TextListItem;
import p415lq.TextStandardListItem;

/* compiled from: MockedPdrpInfoDialog.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b#\u0010$JY\u0010)\u001a\u00020(2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010%\u001a\u00020\u001d2\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\b\b\u0002\u0010'\u001a\u00020&¢\u0006\u0004\b)\u0010*R\u0014\u0010+\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010-\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010.R\u0014\u0010/\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b1\u00102R\u0014\u00103\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b3\u00102R\u001a\u00104\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b4\u00105R\u0014\u00106\u001a\u00020&8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b6\u00107¨\u00068"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/utils/MockedPdrpInfoDialog;", "", "<init>", "()V", "Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "button", "Llq/b0$b;", "getDialogFooter", "(Lcom/expedia/flights/pricedrop/data/FlightsActionButton;)Llq/b0$b;", "Llq/j5;", "getTriggerFragment", "(Lcom/expedia/flights/pricedrop/data/FlightsActionButton;)Llq/j5;", "Llq/f0;", "getButtonFragment", "(Lcom/expedia/flights/pricedrop/data/FlightsActionButton;)Llq/f0;", "Llq/v;", "heading", "getHeading", "(Llq/v;)Llq/v;", "Llq/z;", "paragraph", "getParagraph", "(Llq/z;)Llq/z;", "", "Lcom/expedia/flights/pricedrop/data/ListItem;", "listItems", "Llq/s;", "getBulletedListFragment", "(Ljava/util/List;)Llq/s;", "Lcom/expedia/flights/pricedrop/data/StandardLink;", "link", "Lge/x7;", "getLink", "(Lcom/expedia/flights/pricedrop/data/StandardLink;)Lge/x7;", "Llq/q1$a;", "getAnalytics", "()Llq/q1$a;", "footerLink", "Llq/x;", "illustration", "Llq/c6$b0;", "getMockedPdrpDialog", "(Llq/v;Llq/z;Lcom/expedia/flights/pricedrop/data/FlightsActionButton;Lcom/expedia/flights/pricedrop/data/StandardLink;Lcom/expedia/flights/pricedrop/data/StandardLink;Ljava/util/List;Llq/x;)Llq/c6$b0;", "defaultHeading", "Llq/v;", "defaultParagraph", "Llq/z;", "defaultButton", "Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "defaultLink", "Lcom/expedia/flights/pricedrop/data/StandardLink;", "defaultFooterLink", "defaultListItems", "Ljava/util/List;", "defaultIllustration", "Llq/x;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MockedPdrpInfoDialog {

    @NotNull
    public static final MockedPdrpInfoDialog INSTANCE = new MockedPdrpInfoDialog();

    @NotNull
    private static final DialogHeading defaultHeading = new DialogHeading("get you our best price, even after you book", um0.f202301h, "");

    @NotNull
    private static final DialogParagraph defaultParagraph = new DialogParagraph("Pick a flight. Book with Price Match Promise. Sit back and relax.", io0.f193082h, "");

    @NotNull
    private static final FlightsActionButton defaultButton = new FlightsActionButton("", "", "", "OK", "PRIMARY");

    @NotNull
    private static final StandardLink defaultLink = new StandardLink("View terms and conditions", null, "EXTERNAL", "https://expedia.com/lp/b/price-match-promise/terms?rmv=1", null);

    @NotNull
    private static final StandardLink defaultFooterLink = new StandardLink("View terms and conditions - footer", null, "EXTERNAL", "https://expedia.com/lp/b/price-match-promise/terms?rmv=1/footer", null);

    @NotNull
    private static final List<ListItem> defaultListItems = C41063f.m123530q(new ListItem("We’ll track your flight price daily on Expedia until you fly, so you don’t have to"), new ListItem("If we find a lower price than what you paid, we’ll automatically refund the difference after your trip ends"), new ListItem("View all price tracking updates on Price Drop Protection Dashboard"));

    @NotNull
    private static final DialogIillustration defaultIllustration = new DialogIillustration("illustration description", "https://forever.travel-assets.com/flex/flexmanager/images/2022/10/18/Howitwork-PDrPscreen.png");
    public static final int $stable = 8;

    private MockedPdrpInfoDialog() {
    }

    private final FlightsActionButtonFragment.Analytics getAnalytics() {
        return new FlightsActionButtonFragment.Analytics("", new ClientSideAnalytics("", "", null));
    }

    private final DialogBulletedList getBulletedListFragment(List<ListItem> listItems) {
        return new DialogBulletedList(C41063f.m123530q(new DialogBulletedList.ListItem("", new TextListItem("", new TextStandardListItem(listItems.get(0).getText(), ""))), new DialogBulletedList.ListItem("", new TextListItem("", new TextStandardListItem(listItems.get(1).getText(), ""))), new DialogBulletedList.ListItem("", new TextListItem("", new TextStandardListItem(listItems.get(2).getText(), "")))), "");
    }

    private final EGDSButtonFragment getButtonFragment(FlightsActionButton button) {
        return new EGDSButtonFragment("", new FlightsDialogTriggerFragment(g31.f191446g, j31.f193349J, null, getTriggerFragment(button).getTrigger()), null, null);
    }

    private final EGDSActionDialogFragment.Footer getDialogFooter(FlightsActionButton button) {
        return new EGDSActionDialogFragment.Footer("", C41062e.m123518e(new EGDSActionDialogFragment.Button("", getButtonFragment(button))));
    }

    private final DialogHeading getHeading(DialogHeading heading) {
        return new DialogHeading(heading.getText(), heading.getHeadingType(), "");
    }

    private final EgdsStandardLink getLink(StandardLink link) {
        return new EgdsStandardLink(link.getText(), false, hn0.f192393i, vm0.f204869g, null, new EgdsStandardLink.LinkAction("", new UiLinkAction(null, new UiLinkAction.Resource("", new Uri("", link.getUrl(), new HttpURI(link.getUrl(), ""), null, null, null)), uq4.f202406g, new UiLinkAction.Analytics("", new ClientSideAnalytics("", "", null)))));
    }

    public static /* synthetic */ FlightsFareChoiceInformation.PriceMatchPromiseDialog getMockedPdrpDialog$default(MockedPdrpInfoDialog mockedPdrpInfoDialog, DialogHeading dialogHeading, DialogParagraph dialogParagraph, FlightsActionButton flightsActionButton, StandardLink standardLink, StandardLink standardLink2, List list, DialogIillustration dialogIillustration, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            dialogHeading = defaultHeading;
        }
        if ((i14 & 2) != 0) {
            dialogParagraph = defaultParagraph;
        }
        if ((i14 & 4) != 0) {
            flightsActionButton = defaultButton;
        }
        if ((i14 & 8) != 0) {
            standardLink = defaultLink;
        }
        if ((i14 & 16) != 0) {
            standardLink2 = defaultFooterLink;
        }
        if ((i14 & 32) != 0) {
            list = defaultListItems;
        }
        if ((i14 & 64) != 0) {
            dialogIillustration = defaultIllustration;
        }
        List list2 = list;
        DialogIillustration dialogIillustration2 = dialogIillustration;
        StandardLink standardLink3 = standardLink2;
        FlightsActionButton flightsActionButton2 = flightsActionButton;
        return mockedPdrpInfoDialog.getMockedPdrpDialog(dialogHeading, dialogParagraph, flightsActionButton2, standardLink, standardLink3, list2, dialogIillustration2);
    }

    private final DialogParagraph getParagraph(DialogParagraph paragraph) {
        return new DialogParagraph(paragraph.getText(), paragraph.getStyle(), "");
    }

    private final FlightsDialogTriggerFragment getTriggerFragment(FlightsActionButton button) {
        FlightsDialogTriggerFragment.Trigger trigger = new FlightsDialogTriggerFragment.Trigger("", new FlightsActionButtonFragment(null, new FlightsActionButtonFragment.ClientAction("", new ClientActionFragment("", null, C41062e.m123518e(new ClientActionFragment.AnalyticsList("", new ClientSideAnalytics("", "", null))), null, null, null, null, null, null, null, new FlightsClickActionFragment(null, C41063f.m123527n()), new FlightsDialogCloseActionFragment(null, C41063f.m123527n()), null)), false, u41.f202016g, new FlightsActionButtonFragment.Icon("", new Icon("id", IconElement.JSON_PROPERTY_ICON, uh1.LARGE, "flightTestsIcon", wh1.negative, null, null)), button.getPrimary(), cl0.f189242g, s11.f199553h, getAnalytics()), null);
        return new FlightsDialogTriggerFragment(g31.f191446g, j31.f193349J, null, trigger);
    }

    @NotNull
    public final FlightsFareChoiceInformation.PriceMatchPromiseDialog getMockedPdrpDialog(@NotNull DialogHeading heading, @NotNull DialogParagraph paragraph, @NotNull FlightsActionButton button, @NotNull StandardLink link, @NotNull StandardLink footerLink, @NotNull List<ListItem> listItems, @NotNull DialogIillustration illustration) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(paragraph, "paragraph");
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(footerLink, "footerLink");
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        Intrinsics.checkNotNullParameter(illustration, "illustration");
        return new FlightsFareChoiceInformation.PriceMatchPromiseDialog("", new PriceDropProtectionDialog(new PriceDropProtectionDialog.Dialog("", new EGDSDialogFragment("", null, new EGDSActionDialogFragment("", getDialogFooter(button)), null)), C41063f.m123530q(new PriceDropProtectionDialog.Content("Illustration", new PriceDropProtectionDialogContent("", illustration, null, null, null, null, null)), new PriceDropProtectionDialog.Content("EGDSHeading", new PriceDropProtectionDialogContent("", null, getHeading(heading), null, null, null, null)), new PriceDropProtectionDialog.Content("EGDSParagraph", new PriceDropProtectionDialogContent("", null, null, getParagraph(paragraph), null, null, null)), new PriceDropProtectionDialog.Content("EGDSStandardLink", new PriceDropProtectionDialogContent("", null, null, null, null, getLink(link), null)), new PriceDropProtectionDialog.Content("EGDSBulletedList", new PriceDropProtectionDialogContent("", null, null, null, getBulletedListFragment(listItems), null, null))), C41063f.m123530q(new PriceDropProtectionDialog.Footer("FlightsDialogTrigger", getTriggerFragment(button), null), new PriceDropProtectionDialog.Footer("EGDSStandardLink", null, getLink(footerLink))), j31.f193349J, null));
    }
}
