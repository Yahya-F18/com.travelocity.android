package com.expedia.flights.pricedrop.data;

import com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt;
import ge.EgdsDialogToolbar;
import ge.EgdsFullScreenDialog;
import ge.EgdsStandardLink;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import md0.uq4;
import org.jetbrains.annotations.NotNull;
import p415lq.DialogBulletedList;
import p415lq.DialogHeading;
import p415lq.DialogIillustration;
import p415lq.DialogParagraph;
import p415lq.EGDSDialogFragment;
import p415lq.FlightsFareChoiceInformation;
import p415lq.PriceDropProtectionDialog;
import p415lq.PriceDropProtectionDialogContent;
import p415lq.TextStandardListItem;

/* compiled from: PriceDropProtectionDialogMapper.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u00020\u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001b\u0010\t\u001a\u00020\u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\t\u0010\bJ\u001b\u0010\u000b\u001a\u00020\n*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u000f\u001a\u00020\u0006*\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\bJ\u0013\u0010\u0012\u001a\u00020\u0011*\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0013\u0010\u0015\u001a\u00020\u0014*\u00020\u0010H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0013\u0010\u001b\u001a\u00020\u0018*\u00020\u0017H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionDialogMapper;", "", "<init>", "()V", "", "Llq/mg$a;", "Lcom/expedia/flights/pricedrop/data/DialogElement;", "toHeading", "(Ljava/util/List;)Lcom/expedia/flights/pricedrop/data/DialogElement;", "toParagraph", "Lcom/expedia/flights/pricedrop/data/Illustration;", "toIllustration", "(Ljava/util/List;)Lcom/expedia/flights/pricedrop/data/Illustration;", "toListItems", "(Ljava/util/List;)Ljava/util/List;", "toLink", "Llq/mg;", "Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "toFooterButton", "(Llq/mg;)Lcom/expedia/flights/pricedrop/data/FlightsActionButton;", "Lcom/expedia/flights/pricedrop/data/StandardLink;", "toFooterLink", "(Llq/mg;)Lcom/expedia/flights/pricedrop/data/StandardLink;", "Llq/c6$b0;", "Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "toPriceDropProtectionDialog$flights_release", "(Llq/c6$b0;)Lcom/expedia/flights/pricedrop/data/PriceDropProtectionInfoDialog;", "toPriceDropProtectionDialog", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PriceDropProtectionDialogMapper {
    public static final int $stable = 0;

    @NotNull
    public static final PriceDropProtectionDialogMapper INSTANCE = new PriceDropProtectionDialogMapper();

    private PriceDropProtectionDialogMapper() {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.expedia.flights.pricedrop.data.FlightsActionButton toFooterButton(p415lq.PriceDropProtectionDialog r9) {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.pricedrop.data.PriceDropProtectionDialogMapper.toFooterButton(lq.mg):com.expedia.flights.pricedrop.data.FlightsActionButton");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final com.expedia.flights.pricedrop.data.StandardLink toFooterLink(p415lq.PriceDropProtectionDialog r7) {
        /*
            r6 = this;
            java.util.List r6 = r7.m141230e()
            r7 = 0
            if (r6 == 0) goto L31
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        Ld:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L27
            java.lang.Object r0 = r6.next()
            r1 = r0
            lq.mg$d r1 = (p415lq.PriceDropProtectionDialog.Footer) r1
            java.lang.String r1 = r1.get__typename()
            java.lang.String r2 = "EGDSStandardLink"
            boolean r1 = kotlin.jvm.internal.Intrinsics.m123810e(r1, r2)
            if (r1 == 0) goto Ld
            goto L28
        L27:
            r0 = r7
        L28:
            lq.mg$d r0 = (p415lq.PriceDropProtectionDialog.Footer) r0
            if (r0 == 0) goto L31
            ge.x7 r6 = r0.getEgdsStandardLink()
            goto L32
        L31:
            r6 = r7
        L32:
            com.expedia.flights.pricedrop.data.StandardLink r0 = new com.expedia.flights.pricedrop.data.StandardLink
            if (r6 == 0) goto L3b
            java.lang.String r1 = r6.getText()
            goto L3c
        L3b:
            r1 = r7
        L3c:
            java.lang.String r2 = ""
            if (r1 != 0) goto L41
            r1 = r2
        L41:
            if (r6 == 0) goto L54
            ge.x7$a r3 = r6.getLinkAction()
            if (r3 == 0) goto L54
            ke.s3 r3 = r3.getUiLinkAction()
            if (r3 == 0) goto L54
            java.lang.String r3 = r3.getAccessibility()
            goto L55
        L54:
            r3 = r7
        L55:
            if (r6 == 0) goto L6e
            ge.x7$a r4 = r6.getLinkAction()
            if (r4 == 0) goto L6e
            ke.s3 r4 = r4.getUiLinkAction()
            if (r4 == 0) goto L6e
            md0.uq4 r4 = r4.getTarget()
            if (r4 == 0) goto L6e
            java.lang.String r4 = r4.name()
            goto L6f
        L6e:
            r4 = r7
        L6f:
            if (r4 != 0) goto L72
            r4 = r2
        L72:
            if (r6 == 0) goto L97
            ge.x7$a r5 = r6.getLinkAction()
            if (r5 == 0) goto L97
            ke.s3 r5 = r5.getUiLinkAction()
            if (r5 == 0) goto L97
            ke.s3$b r5 = r5.getResource()
            if (r5 == 0) goto L97
            ke.p4 r5 = r5.getUri()
            if (r5 == 0) goto L97
            ke.x1 r5 = r5.getHttpURI()
            if (r5 == 0) goto L97
            java.lang.String r5 = r5.getValue()
            goto L98
        L97:
            r5 = r7
        L98:
            if (r5 != 0) goto L9b
            goto L9c
        L9b:
            r2 = r5
        L9c:
            if (r6 == 0) goto Lba
            ge.x7$a r6 = r6.getLinkAction()
            if (r6 == 0) goto Lba
            ke.s3 r6 = r6.getUiLinkAction()
            if (r6 == 0) goto Lba
            ke.s3$a r6 = r6.getAnalytics()
            if (r6 == 0) goto Lba
            ke.l r6 = r6.getClientSideAnalytics()
            if (r6 == 0) goto Lba
            java.util.List r7 = com.expedia.flights.network.extensions.FlightsSearchGraphQLExtensionsKt.toAnalytics(r6)
        Lba:
            r5 = r4
            r4 = r2
            r2 = r3
            r3 = r5
            r5 = r7
            r0.<init>(r1, r2, r3, r4, r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.flights.pricedrop.data.PriceDropProtectionDialogMapper.toFooterLink(lq.mg):com.expedia.flights.pricedrop.data.StandardLink");
    }

    private final DialogElement toHeading(List<PriceDropProtectionDialog.Content> list) {
        PriceDropProtectionDialog.Content content;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent;
        DialogHeading dialogHeading;
        um0 headingType;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent2;
        DialogHeading dialogHeading2;
        Object next;
        String strName = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PriceDropProtectionDialog.Content) next).get__typename(), "EGDSHeading")) {
                    break;
                }
            }
            content = (PriceDropProtectionDialog.Content) next;
        } else {
            content = null;
        }
        String text = (content == null || (priceDropProtectionDialogContent2 = content.getPriceDropProtectionDialogContent()) == null || (dialogHeading2 = priceDropProtectionDialogContent2.getDialogHeading()) == null) ? null : dialogHeading2.getText();
        if (text == null) {
            text = "";
        }
        if (content != null && (priceDropProtectionDialogContent = content.getPriceDropProtectionDialogContent()) != null && (dialogHeading = priceDropProtectionDialogContent.getDialogHeading()) != null && (headingType = dialogHeading.getHeadingType()) != null) {
            strName = headingType.name();
        }
        return new Heading(text, strName != null ? strName : "");
    }

    private final Illustration toIllustration(List<PriceDropProtectionDialog.Content> list) {
        PriceDropProtectionDialog.Content content;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent;
        DialogIillustration dialogIillustration;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent2;
        DialogIillustration dialogIillustration2;
        Object next;
        String description = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PriceDropProtectionDialog.Content) next).get__typename(), "Illustration")) {
                    break;
                }
            }
            content = (PriceDropProtectionDialog.Content) next;
        } else {
            content = null;
        }
        String illustrationUrl = (content == null || (priceDropProtectionDialogContent2 = content.getPriceDropProtectionDialogContent()) == null || (dialogIillustration2 = priceDropProtectionDialogContent2.getDialogIillustration()) == null) ? null : dialogIillustration2.getIllustrationUrl();
        if (illustrationUrl == null) {
            illustrationUrl = "";
        }
        if (content != null && (priceDropProtectionDialogContent = content.getPriceDropProtectionDialogContent()) != null && (dialogIillustration = priceDropProtectionDialogContent.getDialogIillustration()) != null) {
            description = dialogIillustration.getDescription();
        }
        return new Illustration(illustrationUrl, description != null ? description : "");
    }

    private final DialogElement toLink(List<PriceDropProtectionDialog.Content> list) {
        PriceDropProtectionDialog.Content content;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent;
        EgdsStandardLink egdsStandardLink;
        EgdsStandardLink.LinkAction linkAction;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent2;
        EgdsStandardLink egdsStandardLink2;
        EgdsStandardLink.LinkAction linkAction2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HttpURI httpURI;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent3;
        EgdsStandardLink egdsStandardLink3;
        EgdsStandardLink.LinkAction linkAction3;
        UiLinkAction uiLinkAction3;
        uq4 target;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent4;
        EgdsStandardLink egdsStandardLink4;
        EgdsStandardLink.LinkAction linkAction4;
        UiLinkAction uiLinkAction4;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent5;
        EgdsStandardLink egdsStandardLink5;
        Object next;
        List<Pair<String, String>> analytics2 = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PriceDropProtectionDialog.Content) next).get__typename(), "EGDSStandardLink")) {
                    break;
                }
            }
            content = (PriceDropProtectionDialog.Content) next;
        } else {
            content = null;
        }
        String text = (content == null || (priceDropProtectionDialogContent5 = content.getPriceDropProtectionDialogContent()) == null || (egdsStandardLink5 = priceDropProtectionDialogContent5.getEgdsStandardLink()) == null) ? null : egdsStandardLink5.getText();
        if (text == null) {
            text = "";
        }
        String accessibility = (content == null || (priceDropProtectionDialogContent4 = content.getPriceDropProtectionDialogContent()) == null || (egdsStandardLink4 = priceDropProtectionDialogContent4.getEgdsStandardLink()) == null || (linkAction4 = egdsStandardLink4.getLinkAction()) == null || (uiLinkAction4 = linkAction4.getUiLinkAction()) == null) ? null : uiLinkAction4.getAccessibility();
        String strName = (content == null || (priceDropProtectionDialogContent3 = content.getPriceDropProtectionDialogContent()) == null || (egdsStandardLink3 = priceDropProtectionDialogContent3.getEgdsStandardLink()) == null || (linkAction3 = egdsStandardLink3.getLinkAction()) == null || (uiLinkAction3 = linkAction3.getUiLinkAction()) == null || (target = uiLinkAction3.getTarget()) == null) ? null : target.name();
        if (strName == null) {
            strName = "";
        }
        String value = (content == null || (priceDropProtectionDialogContent2 = content.getPriceDropProtectionDialogContent()) == null || (egdsStandardLink2 = priceDropProtectionDialogContent2.getEgdsStandardLink()) == null || (linkAction2 = egdsStandardLink2.getLinkAction()) == null || (uiLinkAction2 = linkAction2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null || (httpURI = uri.getHttpURI()) == null) ? null : httpURI.getValue();
        if (value == null) {
            value = "";
        }
        if (content != null && (priceDropProtectionDialogContent = content.getPriceDropProtectionDialogContent()) != null && (egdsStandardLink = priceDropProtectionDialogContent.getEgdsStandardLink()) != null && (linkAction = egdsStandardLink.getLinkAction()) != null && (uiLinkAction = linkAction.getUiLinkAction()) != null && (analytics = uiLinkAction.getAnalytics()) != null && (clientSideAnalytics = analytics.getClientSideAnalytics()) != null) {
            analytics2 = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics);
        }
        return new StandardLink(text, accessibility, strName, value, analytics2);
    }

    private final List<DialogElement> toListItems(List<PriceDropProtectionDialog.Content> list) {
        PriceDropProtectionDialog.Content content;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent;
        DialogBulletedList dialogBulletedList;
        List<DialogBulletedList.ListItem> listM141649a;
        Object next;
        ArrayList arrayList = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PriceDropProtectionDialog.Content) next).get__typename(), "EGDSBulletedList")) {
                    break;
                }
            }
            content = (PriceDropProtectionDialog.Content) next;
        } else {
            content = null;
        }
        if (content != null && (priceDropProtectionDialogContent = content.getPriceDropProtectionDialogContent()) != null && (dialogBulletedList = priceDropProtectionDialogContent.getDialogBulletedList()) != null && (listM141649a = dialogBulletedList.m141649a()) != null) {
            List<DialogBulletedList.ListItem> list2 = listM141649a;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it4 = list2.iterator();
            while (it4.hasNext()) {
                TextStandardListItem textStandardListItem = ((DialogBulletedList.ListItem) it4.next()).getTextListItem().getTextStandardListItem();
                String text = textStandardListItem != null ? textStandardListItem.getText() : null;
                if (text == null) {
                    text = "";
                }
                arrayList2.add(new ListItem(text));
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    private final DialogElement toParagraph(List<PriceDropProtectionDialog.Content> list) {
        PriceDropProtectionDialog.Content content;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent;
        DialogParagraph dialogParagraph;
        io0 style;
        PriceDropProtectionDialogContent priceDropProtectionDialogContent2;
        DialogParagraph dialogParagraph2;
        Object next;
        String strName = null;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((PriceDropProtectionDialog.Content) next).get__typename(), "EGDSParagraph")) {
                    break;
                }
            }
            content = (PriceDropProtectionDialog.Content) next;
        } else {
            content = null;
        }
        String text = (content == null || (priceDropProtectionDialogContent2 = content.getPriceDropProtectionDialogContent()) == null || (dialogParagraph2 = priceDropProtectionDialogContent2.getDialogParagraph()) == null) ? null : dialogParagraph2.getText();
        if (text == null) {
            text = "";
        }
        if (content != null && (priceDropProtectionDialogContent = content.getPriceDropProtectionDialogContent()) != null && (dialogParagraph = priceDropProtectionDialogContent.getDialogParagraph()) != null && (style = dialogParagraph.getStyle()) != null) {
            strName = style.name();
        }
        return new Paragraph(text, strName != null ? strName : "");
    }

    @NotNull
    public final PriceDropProtectionInfoDialog toPriceDropProtectionDialog$flights_release(@NotNull FlightsFareChoiceInformation.PriceMatchPromiseDialog priceMatchPromiseDialog) {
        ClientSideAnalytics clientSideAnalytics;
        EgdsFullScreenDialog.Toolbar toolbar;
        EgdsDialogToolbar egdsDialogToolbar;
        Intrinsics.checkNotNullParameter(priceMatchPromiseDialog, "<this>");
        EGDSDialogFragment eGDSDialogFragment = priceMatchPromiseDialog.getPriceDropProtectionDialog().getDialog().getEGDSDialogFragment();
        List<PriceDropProtectionDialog.Content> listM141226a = priceMatchPromiseDialog.getPriceDropProtectionDialog().m141226a();
        List listM123533t = C41063f.m123533t(toIllustration(listM141226a), toHeading(listM141226a), toParagraph(listM141226a), toLink(listM141226a));
        listM123533t.addAll(toListItems(listM141226a));
        EgdsFullScreenDialog egdsFullScreenDialog = eGDSDialogFragment.getEgdsFullScreenDialog();
        List<Pair<String, String>> listM123527n = null;
        String closeText = (egdsFullScreenDialog == null || (toolbar = egdsFullScreenDialog.getToolbar()) == null || (egdsDialogToolbar = toolbar.getEgdsDialogToolbar()) == null) ? null : egdsDialogToolbar.getCloseText();
        if (closeText == null) {
            closeText = "";
        }
        String str = closeText;
        FlightsActionButton footerButton = toFooterButton(priceMatchPromiseDialog.getPriceDropProtectionDialog());
        StandardLink footerLink = toFooterLink(priceMatchPromiseDialog.getPriceDropProtectionDialog());
        String strName = priceMatchPromiseDialog.getPriceDropProtectionDialog().getDialogId().name();
        EGDSDialogFragment.CloseAnalytics closeAnalytics = eGDSDialogFragment.getCloseAnalytics();
        if (closeAnalytics != null && (clientSideAnalytics = closeAnalytics.getClientSideAnalytics()) != null) {
            listM123527n = FlightsSearchGraphQLExtensionsKt.toAnalytics(clientSideAnalytics);
        }
        if (listM123527n == null) {
            listM123527n = C41063f.m123527n();
        }
        return new PriceDropProtectionInfoDialog(str, footerButton, footerLink, listM123533t, strName, listM123527n);
    }
}
