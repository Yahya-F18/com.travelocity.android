package xw1;

import ax1.AbstractC5659h;
import ax1.DealsHeaderData;
import bx1.AbstractC7188b;
import bx1.NoDealAction;
import bx1.NoDealResultData;
import bx1.NoDealsFoundData;
import ck.DealsShoppingNavigateToOverlay;
import ck.DealsShoppingOverlayContainer;
import ck.DealsShoppingProductJoinListContainer;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsGraphicText;
import ge.EgdsParagraph;
import ge.EgdsTextStandardListItem;
import gh.DealListingResultQuery;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.TravelerDetailsInput;
import md0.io0;
import md0.xc0;
import org.jetbrains.annotations.NotNull;
import p319ih.DealErrorResponse;
import p319ih.DealsContentContainerGroup;
import p319ih.DealsErrorView;
import p319ih.DealsHeaderFragment;
import p319ih.DealsSearchInputCriteria;
import s72.C68028d;
import tj.DealsShoppingButton;
import tj.ShoppingActionTrigger;
import uc3.EGDSListItem;
import yw1.DealDiscoveryResultInput;
import zw1.DealsInformationSheetData;

/* compiled from: DealHeaderResponseMapper.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\u000b\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u00002\b\u0010\u0010\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001aK\u0010\"\u001a\u00020!*\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00012\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0016\b\u0002\u0010 \u001a\u0010\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\t\u0018\u00010\u001fH\u0000¢\u0006\u0004\b\"\u0010#\u001a\u0013\u0010&\u001a\u00020%*\u00020$H\u0000¢\u0006\u0004\b&\u0010'\u001a\u0015\u0010*\u001a\u0004\u0018\u00010)*\u00020(H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0017\u0010-\u001a\u0004\u0018\u00010\u001d*\u0004\u0018\u00010,H\u0000¢\u0006\u0004\b-\u0010.\u001a\u0013\u00101\u001a\u000200*\u00020/H\u0002¢\u0006\u0004\b1\u00102\u001a\u001f\u00105\u001a\b\u0012\u0004\u0012\u0002040\u001a*\b\u0012\u0004\u0012\u0002030\u001aH\u0002¢\u0006\u0004\b5\u00106¨\u00067"}, m122960d2 = {"Lih/x0;", "Lax1/q;", "g", "(Lih/x0;)Lax1/q;", "Lck/p$a;", "action", "Lke/l;", "e", "(Lck/p$a;)Lke/l;", "", "actionId", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lih/x0;Ljava/lang/String;)Lck/p$a;", "Lck/p$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lih/x0;Lck/p$a;)Lck/p$d;", "overlay", "Lih/r$b;", "b", "(Lih/x0;Lck/p$d;)Lih/r$b;", "content", "Lzw1/a;", "d", "(Lih/r$b;)Lzw1/a;", "Lih/w;", "dealsHeader", "", "Lax1/h;", OTUXParamsKeys.OT_UX_FILTER_LIST, "Lyw1/d;", "dealsSearchInput", "Lkotlin/Pair;", "displayAnalytics", "Lbx1/d;", "k", "(Lih/w;Lax1/q;Ljava/util/List;Lyw1/d;Lkotlin/Pair;)Lbx1/d;", "Lih/e;", "Lbx1/c;", "l", "(Lih/e;)Lbx1/c;", "Ltj/d0;", "Lbx1/b;", PhoneLaunchActivity.TAG, "(Ltj/d0;)Lbx1/b;", "Lgh/a$k;", "h", "(Lgh/a$k;)Lyw1/d;", "Lge/pa;", "Luc3/d;", "i", "(Lge/pa;)Luc3/d;", "Lih/x0$b;", "Lge/i6;", "j", "(Ljava/util/List;)Ljava/util/List;", "deal-discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: xw1.g */
/* loaded from: classes18.dex */
public final class C84268g {
    /* renamed from: a */
    public static final DealsShoppingProductJoinListContainer.Action m265181a(DealsHeaderFragment dealsHeaderFragment, String str) {
        DealsShoppingNavigateToOverlay dealsShoppingNavigateToOverlay;
        List<DealsShoppingProductJoinListContainer.Action> listM34105a = dealsHeaderFragment.getShoppingJoinListContainer().getDealsShoppingProductJoinListContainer().m34105a();
        Object obj = null;
        if (listM34105a == null) {
            return null;
        }
        Iterator<T> it = listM34105a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay = ((DealsShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToOverlay();
            if (Intrinsics.m123810e((onShoppingNavigateToOverlay == null || (dealsShoppingNavigateToOverlay = onShoppingNavigateToOverlay.getDealsShoppingNavigateToOverlay()) == null) ? null : dealsShoppingNavigateToOverlay.getActionId(), str)) {
                obj = next;
                break;
            }
        }
        return (DealsShoppingProductJoinListContainer.Action) obj;
    }

    /* renamed from: b */
    public static final DealsContentContainerGroup.Content m265182b(DealsHeaderFragment dealsHeaderFragment, DealsShoppingProductJoinListContainer.Overlay overlay) {
        Object next;
        DealsContentContainerGroup dealsContentContainerGroup;
        DealsShoppingOverlayContainer dealsShoppingOverlayContainer;
        List<DealsHeaderFragment.ContentContainer> listM103056a = dealsHeaderFragment.m103056a();
        if (listM103056a != null) {
            Iterator<T> it = listM103056a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((DealsHeaderFragment.ContentContainer) next).getDealsContentContainerGroup().getContentId(), (overlay == null || (dealsShoppingOverlayContainer = overlay.getDealsShoppingOverlayContainer()) == null) ? null : dealsShoppingOverlayContainer.getContentId())) {
                    break;
                }
            }
            DealsHeaderFragment.ContentContainer contentContainer = (DealsHeaderFragment.ContentContainer) next;
            if (contentContainer != null && (dealsContentContainerGroup = contentContainer.getDealsContentContainerGroup()) != null) {
                return dealsContentContainerGroup.getContent();
            }
        }
        return null;
    }

    /* renamed from: c */
    public static final DealsShoppingProductJoinListContainer.Overlay m265183c(DealsHeaderFragment dealsHeaderFragment, DealsShoppingProductJoinListContainer.Action action) {
        DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;
        DealsShoppingNavigateToOverlay dealsShoppingNavigateToOverlay;
        List<DealsShoppingProductJoinListContainer.Overlay> listM34106b = dealsHeaderFragment.getShoppingJoinListContainer().getDealsShoppingProductJoinListContainer().m34106b();
        Object obj = null;
        if (listM34106b == null) {
            return null;
        }
        Iterator<T> it = listM34106b.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (Intrinsics.m123810e(((DealsShoppingProductJoinListContainer.Overlay) next).getDealsShoppingOverlayContainer().getOverlayId(), (action == null || (onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay()) == null || (dealsShoppingNavigateToOverlay = onShoppingNavigateToOverlay.getDealsShoppingNavigateToOverlay()) == null) ? null : dealsShoppingNavigateToOverlay.getOverlayId())) {
                obj = next;
                break;
            }
        }
        return (DealsShoppingProductJoinListContainer.Overlay) obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0065  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final zw1.DealsInformationSheetData m265184d(p319ih.DealsContentContainerGroup.Content r5) {
        /*
            r0 = 0
            if (r5 == 0) goto L77
            ih.r$c r5 = r5.getOnShoppingProductCardSheetListContent()
            if (r5 == 0) goto L77
            java.util.List r1 = r5.m103006a()
            if (r1 == 0) goto L62
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.Iterator r1 = r1.iterator()
        L15:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L62
            java.lang.Object r2 = r1.next()
            ih.r$a r2 = (p319ih.DealsContentContainerGroup.Body) r2
            ih.m r2 = r2.getDealsBodySection()
            ih.m$a r2 = r2.getItems()
            ih.m$c r2 = r2.getOnEGDSUnorderedList()
            if (r2 == 0) goto L5e
            java.util.List r2 = r2.m102959a()
            if (r2 == 0) goto L5e
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r2 = r2.iterator()
        L40:
            boolean r4 = r2.hasNext()
            if (r4 == 0) goto L5f
            java.lang.Object r4 = r2.next()
            ih.m$b r4 = (p319ih.DealsBodySection.ListItem) r4
            ge.pa r4 = r4.getEgdsTextStandardListItem()
            if (r4 == 0) goto L57
            uc3.d r4 = m265189i(r4)
            goto L58
        L57:
            r4 = r0
        L58:
            if (r4 == 0) goto L40
            r3.add(r4)
            goto L40
        L5e:
            r3 = r0
        L5f:
            if (r3 == 0) goto L15
            goto L63
        L62:
            r3 = r0
        L63:
            if (r3 == 0) goto L77
            zw1.a r0 = new zw1.a
            java.lang.String r5 = r5.getTitle()
            if (r5 != 0) goto L6f
            java.lang.String r5 = ""
        L6f:
            uc3.j$d r1 = new uc3.j$d
            r1.<init>(r3)
            r0.<init>(r5, r1)
        L77:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: xw1.C84268g.m265184d(ih.r$b):zw1.a");
    }

    /* renamed from: e */
    public static final ClientSideAnalytics m265185e(DealsShoppingProductJoinListContainer.Action action) {
        DealsShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;
        DealsShoppingNavigateToOverlay dealsShoppingNavigateToOverlay;
        DealsShoppingNavigateToOverlay.Analytics analytics;
        if (action == null || (onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay()) == null || (dealsShoppingNavigateToOverlay = onShoppingNavigateToOverlay.getDealsShoppingNavigateToOverlay()) == null || (analytics = dealsShoppingNavigateToOverlay.getAnalytics()) == null) {
            return null;
        }
        return analytics.getClientSideAnalytics();
    }

    /* renamed from: f */
    public static final AbstractC7188b m265186f(ShoppingActionTrigger shoppingActionTrigger) {
        String actionId = shoppingActionTrigger.getActionId();
        switch (actionId.hashCode()) {
            case -1201309142:
                if (actionId.equals("NO_DEALS_FOUND_SEE_ALL_DEALS")) {
                    return AbstractC7188b.d.f37416a;
                }
                return null;
            case -220523115:
                if (actionId.equals("NO_DEALS_FOUND_RETRY")) {
                    return AbstractC7188b.a.f37413a;
                }
                return null;
            case 1100808608:
                if (actionId.equals("NO_DEALS_FOUND_REMOVE_FILTER")) {
                    return AbstractC7188b.b.f37414a;
                }
                return null;
            case 1674792801:
                if (actionId.equals("SYSTEM_ERROR_RETRY")) {
                    return AbstractC7188b.c.f37415a;
                }
                return null;
            default:
                return null;
        }
    }

    @NotNull
    /* renamed from: g */
    public static final DealsHeaderData m265187g(@NotNull DealsHeaderFragment dealsHeaderFragment) {
        DealsHeaderFragment.Text text;
        EgdsGraphicText egdsGraphicText;
        Intrinsics.checkNotNullParameter(dealsHeaderFragment, "<this>");
        DealsHeaderFragment.Disclaimer disclaimer = dealsHeaderFragment.getDisclaimer();
        String text2 = null;
        DealsShoppingProductJoinListContainer.Action actionM265181a = m265181a(dealsHeaderFragment, disclaimer != null ? disclaimer.getActionId() : null);
        DealsInformationSheetData dealsInformationSheetDataM265184d = m265184d(m265182b(dealsHeaderFragment, m265183c(dealsHeaderFragment, actionM265181a)));
        List listM123531r = C41063f.m123531r(m265185e(actionM265181a));
        DealsHeaderFragment.Heading heading = dealsHeaderFragment.getHeading();
        String text3 = heading != null ? heading.getText() : null;
        List<DealsHeaderFragment.Description> listM103057b = dealsHeaderFragment.m103057b();
        List<EgdsParagraph> listM265190j = listM103057b != null ? m265190j(listM103057b) : null;
        DealsHeaderFragment.Disclaimer disclaimer2 = dealsHeaderFragment.getDisclaimer();
        if (disclaimer2 != null && (text = disclaimer2.getText()) != null && (egdsGraphicText = text.getEgdsGraphicText()) != null) {
            text2 = egdsGraphicText.getText();
        }
        return new DealsHeaderData(text3, listM265190j, text2, dealsInformationSheetDataM265184d, listM123531r);
    }

    /* renamed from: h */
    public static final DealDiscoveryResultInput m265188h(DealListingResultQuery.SearchCriteria searchCriteria) {
        DealsSearchInputCriteria dealsSearchInputCriteria;
        DealsSearchInputCriteria.Flight flight;
        if (searchCriteria == null || (dealsSearchInputCriteria = searchCriteria.getDealsSearchInputCriteria()) == null || (flight = dealsSearchInputCriteria.getFlight()) == null) {
            return null;
        }
        AbstractC46506w0 abstractC46506w0M146519c = AbstractC46506w0.INSTANCE.m146519c(flight.getOriginAirportCode());
        List<DealsSearchInputCriteria.Traveler> listM102944b = flight.m102944b();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM102944b, 10));
        for (DealsSearchInputCriteria.Traveler traveler : listM102944b) {
            arrayList.add(new TravelerDetailsInput(AbstractC46506w0.INSTANCE.m146519c(traveler.getAge()), traveler.getType()));
        }
        return new DealDiscoveryResultInput(abstractC46506w0M146519c, null, arrayList, null, 10, null);
    }

    /* renamed from: i */
    public static final EGDSListItem m265189i(EgdsTextStandardListItem egdsTextStandardListItem) {
        return new EGDSListItem(egdsTextStandardListItem.getText(), C68028d.m213497a(egdsTextStandardListItem.getStyle()));
    }

    /* renamed from: j */
    public static final List<EgdsParagraph> m265190j(List<DealsHeaderFragment.Description> list) {
        List<DealsHeaderFragment.Description> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(new EgdsParagraph(((DealsHeaderFragment.Description) it.next()).getText(), io0.f193083i));
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: k */
    public static final NoDealsFoundData m265191k(@NotNull DealsErrorView dealsErrorView, @NotNull DealsHeaderData dealsHeader, @NotNull List<? extends AbstractC5659h> filterList, DealDiscoveryResultInput dealDiscoveryResultInput, Pair<String, String> pair) {
        Intrinsics.checkNotNullParameter(dealsErrorView, "<this>");
        Intrinsics.checkNotNullParameter(dealsHeader, "dealsHeader");
        Intrinsics.checkNotNullParameter(filterList, "filterList");
        xc0 stateType = dealsErrorView.getStateType();
        List<DealsErrorView.Response> listM103046a = dealsErrorView.m103046a();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listM103046a.iterator();
        while (it.hasNext()) {
            DealErrorResponse dealErrorResponse = ((DealsErrorView.Response) it.next()).getDealErrorResponse();
            NoDealResultData noDealResultDataM265192l = dealErrorResponse != null ? m265192l(dealErrorResponse) : null;
            if (noDealResultDataM265192l != null) {
                arrayList.add(noDealResultDataM265192l);
            }
        }
        return new NoDealsFoundData(dealsHeader, stateType, filterList, arrayList, dealDiscoveryResultInput, pair);
    }

    @NotNull
    /* renamed from: l */
    public static final NoDealResultData m265192l(@NotNull DealErrorResponse dealErrorResponse) {
        List listM123518e;
        List list;
        ArrayList arrayList;
        NoDealAction noDealAction;
        DealsShoppingButton dealsShoppingButton;
        DealsShoppingButton.Action action;
        ShoppingActionTrigger shoppingActionTrigger;
        Intrinsics.checkNotNullParameter(dealErrorResponse, "<this>");
        List<DealErrorResponse.Graphic1> listM102846f = dealErrorResponse.m102846f();
        AbstractC7188b abstractC7188bM265186f = null;
        if (listM102846f != null) {
            List<DealErrorResponse.Graphic1> list2 = listM102846f;
            listM123518e = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                listM123518e.add(((DealErrorResponse.Graphic1) it.next()).getUIGraphicFragment());
            }
        } else {
            listM123518e = null;
        }
        if (listM123518e == null || listM123518e.isEmpty()) {
            listM123518e = null;
        }
        if (listM123518e != null) {
            list = listM123518e;
        } else {
            DealErrorResponse.Graphic graphic = dealErrorResponse.getGraphic();
            if (graphic != null) {
                listM123518e = C41062e.m123518e(graphic.getUIGraphicFragment());
                list = listM123518e;
            } else {
                list = null;
            }
        }
        String text = dealErrorResponse.getHeading().getText();
        List<DealErrorResponse.Description> listM102841a = dealErrorResponse.m102841a();
        if (listM102841a != null) {
            List<DealErrorResponse.Description> list3 = listM102841a;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(list3, 10));
            Iterator<T> it4 = list3.iterator();
            while (it4.hasNext()) {
                arrayList2.add(new EgdsParagraph(((DealErrorResponse.Description) it4.next()).getEgdsParagraph().getText(), io0.f193082h));
            }
            arrayList = arrayList2;
        } else {
            arrayList = null;
        }
        DealErrorResponse.RecoveryButton recoveryButton = dealErrorResponse.getRecoveryButton();
        if (recoveryButton == null || (dealsShoppingButton = recoveryButton.getDealsShoppingButton()) == null) {
            noDealAction = null;
        } else {
            List<DealsShoppingButton.Action> listM228821b = dealsShoppingButton.m228821b();
            if (listM228821b != null && (action = listM228821b.get(0)) != null && (shoppingActionTrigger = action.getShoppingActionTrigger()) != null) {
                abstractC7188bM265186f = m265186f(shoppingActionTrigger);
            }
            String primary = dealsShoppingButton.getPrimary();
            if (abstractC7188bM265186f == null) {
                abstractC7188bM265186f = AbstractC7188b.a.f37413a;
            }
            noDealAction = new NoDealAction(primary, abstractC7188bM265186f);
        }
        xc0 errorStateId = dealErrorResponse.getErrorStateId();
        List<DealErrorResponse.DisplayAnalytic> listM102842b = dealErrorResponse.m102842b();
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM102842b, 10));
        Iterator<T> it5 = listM102842b.iterator();
        while (it5.hasNext()) {
            arrayList3.add(((DealErrorResponse.DisplayAnalytic) it5.next()).getClientSideAnalytics());
        }
        return new NoDealResultData(text, noDealAction, errorStateId, null, arrayList, list, arrayList3);
    }
}
