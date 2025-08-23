package kotlin;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsBasicPill;
import ge.EgdsBasicRemovablePill;
import ge.EgdsBasicTriggerPill;
import ge.EgdsPill;
import ge.EgdsPillCommonFields;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.UiSecondaryButton;
import kotlin.AbstractC32855r0;
import kotlin.AbstractC32873v0;
import kotlin.AbstractC32881x0;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.dl3;
import md0.uh1;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.QuickAccessFooter;
import p813zj.ShoppingQuickAccessFilterFields;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilterQuickFilter;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilterToggleFilter;
import p813zj.ShoppingSortAndFilters;
import p813zj.SortAndFilterModalFooter;
import p813zj.UiFloatingActionButton;
import p813zj.UiToolbar;
import qr1.C62959d;
import qr1.C62963h;
import zc3.AbstractC87105b;

/* compiled from: QuickAccessFiltersExtensions.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001d\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u00002\u0006\u0010\u0007\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\b\u0010\t\u001a-\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003*\u00020\n2\u0006\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u000f\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0012\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a!\u0010\u0019\u001a\u00020\u0018*\u00020\u00152\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0016H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a+\u0010\u001c\u001a\u00020\u0018*\u00020\u001b2\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u00162\b\b\u0002\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u001bH\u0002¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010\"\u001a\u0004\u0018\u00010!*\u00020\u001b2\u0006\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\"\u0010#\u001a#\u0010*\u001a\u00020)*\u00020$2\u0006\u0010&\u001a\u00020%2\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010-\u001a\u0004\u0018\u00010,*\u00020\u0015H\u0002¢\u0006\u0004\b-\u0010.\u001a\u0015\u0010/\u001a\u0004\u0018\u00010,*\u00020\u0015H\u0002¢\u0006\u0004\b/\u0010.\u001a)\u00103\u001a\b\u0012\u0004\u0012\u0002020\u0003\"\u0004\b\u0000\u001002\u000e\u00101\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003¢\u0006\u0004\b3\u00104¨\u00065"}, m122960d2 = {"Lzj/cb;", "", "useSUIAllFiltersModal", "", "Lhr2/r0;", "l", "(Lzj/cb;Z)Ljava/util/List;", "renderAsQuickFilter", "e", "(Lzj/cb;Z)Lhr2/r0;", "Lzj/v3;", "showBetaMessaging", "allFiltersPill", "i", "(Lzj/v3;ZLhr2/r0;)Ljava/util/List;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzj/v3;)Lhr2/r0;", "sortAndFilterData", "d", "(Lzj/cb;)Lhr2/r0;", "Lzj/sa;", "", "parsedQuickFilters", "", "b", "(Lzj/sa;Ljava/util/List;)V", "Lzj/m8;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/m8;Ljava/util/List;Z)V", "Lhr2/r0$c;", "h", "(Lzj/m8;)Lhr2/r0$c;", "Lhr2/r0$a;", "g", "(Lzj/m8;Z)Lhr2/r0$a;", "Lzj/la;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lzj/fa;", "footer", "Lhr2/r0$d;", "j", "(Lzj/la;ILzj/fa;)Lhr2/r0$d;", "Lhr2/r0$e;", "k", "(Lzj/sa;)Lhr2/r0$e;", "n", "T", "sections", "Lzj/pa;", PhoneLaunchActivity.TAG, "(Ljava/util/List;)Ljava/util/List;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: hr2.u0 */
/* loaded from: classes2.dex */
public final class C32869u0 {
    /* renamed from: a */
    public static final void m97577a(ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger, List<AbstractC32855r0> list, boolean z14) {
        if (shoppingSortAndFilterButtonTrigger.getContainer().getOnShoppingSortAndFilterCenteredSheetAIContainer() != null) {
            AbstractC32855r0.a aVarM97583g = m97583g(shoppingSortAndFilterButtonTrigger, z14);
            if (aVarM97583g != null) {
                list.add(aVarM97583g);
                return;
            }
            return;
        }
        AbstractC32855r0.c cVarM97584h = m97584h(shoppingSortAndFilterButtonTrigger);
        if (cVarM97584h != null) {
            list.add(cVarM97584h);
        }
    }

    /* renamed from: b */
    public static final void m97578b(ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter, List<AbstractC32855r0> list) {
        AbstractC32855r0.e eVarM97587k;
        AbstractC32855r0.e eVarM97590n;
        ShoppingSortAndFilterToggleFilter.FilterPill filterPill = shoppingSortAndFilterToggleFilter.getFilterPill();
        if ((filterPill != null ? filterPill.getEgdsBasicRemovablePill() : null) != null && (eVarM97590n = m97590n(shoppingSortAndFilterToggleFilter)) != null) {
            list.add(eVarM97590n);
        }
        ShoppingSortAndFilterToggleFilter.FilterPill filterPill2 = shoppingSortAndFilterToggleFilter.getFilterPill();
        if ((filterPill2 != null ? filterPill2.getEgdsBasicPill() : null) == null || (eVarM97587k = m97587k(shoppingSortAndFilterToggleFilter)) == null) {
            return;
        }
        list.add(eVarM97587k);
    }

    /* renamed from: c */
    public static final AbstractC32855r0 m97579c(QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
        Object next;
        QuickAccessFiltersOnShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        QuickAccessFiltersOnShoppingSortAndFilters.RevealAction revealAction;
        Icon icon;
        List<QuickAccessFiltersOnShoppingSortAndFilters.Container> listM276158a = quickAccessFiltersOnShoppingSortAndFilters.m276158a();
        C62959d c62959dM195969j = null;
        if (listM276158a != null) {
            Iterator<T> it = listM276158a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                QuickAccessFiltersOnShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer2 = ((QuickAccessFiltersOnShoppingSortAndFilters.Container) next).getOnShoppingSortAndFilterDialogContainer();
                if ((onShoppingSortAndFilterDialogContainer2 != null ? onShoppingSortAndFilterDialogContainer2.getView() : null) == dl3.f189874h) {
                    break;
                }
            }
            QuickAccessFiltersOnShoppingSortAndFilters.Container container = (QuickAccessFiltersOnShoppingSortAndFilters.Container) next;
            if (container != null && (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) != null && (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) != null) {
                String primary = revealAction.getUiFloatingActionButton().getPrimary();
                if (primary == null) {
                    primary = "";
                }
                Integer badge = revealAction.getUiFloatingActionButton().getBadge();
                boolean z14 = (badge != null ? badge.intValue() : 0) > 0;
                AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
                QuickAccessFiltersOnShoppingSortAndFilters.Analytics analytics = revealAction.getAnalytics();
                AbstractC32881x0.b bVar = new AbstractC32881x0.b(new AbstractC32873v0.b(analytics != null ? analytics.getClientSideAnalytics() : null));
                String accessibility = revealAction.getUiFloatingActionButton().getAccessibility();
                UiFloatingActionButton.Icon icon2 = revealAction.getUiFloatingActionButton().getIcon();
                if (icon2 != null && (icon = icon2.getIcon()) != null) {
                    c62959dM195969j = C62963h.m195969j(icon, null, null, 3, null);
                }
                return new AbstractC32855r0.b(primary, z14, cVar, bVar, accessibility, c62959dM195969j);
            }
        }
        return null;
    }

    /* renamed from: d */
    public static final AbstractC32855r0 m97580d(@NotNull ShoppingSortAndFilters sortAndFilterData) {
        Object next;
        ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        UiFloatingActionButton.Icon icon;
        Icon icon2;
        UiFloatingActionButton.Analytics analytics;
        Integer badge;
        String primary;
        Intrinsics.checkNotNullParameter(sortAndFilterData, "sortAndFilterData");
        List<ShoppingSortAndFilters.Container> listM275027d = sortAndFilterData.m275027d();
        C62959d c62959dM195969j = null;
        if (listM275027d != null) {
            Iterator<T> it = listM275027d.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer2 = ((ShoppingSortAndFilters.Container) next).getOnShoppingSortAndFilterDialogContainer();
                if ((onShoppingSortAndFilterDialogContainer2 != null ? onShoppingSortAndFilterDialogContainer2.getView() : null) == dl3.f189874h) {
                    break;
                }
            }
            ShoppingSortAndFilters.Container container = (ShoppingSortAndFilters.Container) next;
            if (container != null && (onShoppingSortAndFilterDialogContainer = container.getOnShoppingSortAndFilterDialogContainer()) != null) {
                ShoppingSortAndFilters.RevealAction1 revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction();
                UiFloatingActionButton uiFloatingActionButton = revealAction != null ? revealAction.getUiFloatingActionButton() : null;
                ShoppingSortAndFilters.ApplyAction1 applyAction = onShoppingSortAndFilterDialogContainer.getApplyAction();
                UiFloatingActionButton uiFloatingActionButton2 = applyAction != null ? applyAction.getUiFloatingActionButton() : null;
                ShoppingSortAndFilters.Toolbar1 toolbar = onShoppingSortAndFilterDialogContainer.getToolbar();
                UiToolbar uiToolbar = toolbar != null ? toolbar.getUiToolbar() : null;
                List listV0 = CollectionsKt.m123319V0(m97582f(sortAndFilterData.m275032i()), m97582f(sortAndFilterData.m275028e()));
                String str = (uiFloatingActionButton == null || (primary = uiFloatingActionButton.getPrimary()) == null) ? "" : primary;
                boolean z14 = ((uiFloatingActionButton == null || (badge = uiFloatingActionButton.getBadge()) == null) ? 0 : badge.intValue()) > 0;
                AbstractC32873v0.b bVar = new AbstractC32873v0.b((uiFloatingActionButton == null || (analytics = uiFloatingActionButton.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
                String footerLabel = sortAndFilterData.getFooterLabel();
                Intrinsics.m123812g(uiFloatingActionButton2);
                AbstractC32881x0.c cVar = new AbstractC32881x0.c(uiToolbar, listV0, bVar, new ShoppingSortAndFilterFooter("", new SortAndFilterModalFooter(footerLabel, null, new SortAndFilterModalFooter.FallbackApplyAction("", uiFloatingActionButton2)), new QuickAccessFooter(null)), null, "AllFilters", 16, null);
                String accessibility = uiFloatingActionButton != null ? uiFloatingActionButton.getAccessibility() : null;
                AbstractC87105b.c cVar2 = AbstractC87105b.c.f360156b;
                if (uiFloatingActionButton != null && (icon = uiFloatingActionButton.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
                    c62959dM195969j = C62963h.m195969j(icon2, null, null, 3, null);
                }
                return new AbstractC32855r0.d(str, z14, cVar2, cVar, accessibility, "AllFilters", c62959dM195969j);
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final AbstractC32855r0 m97581e(ShoppingSortAndFilters shoppingSortAndFilters, boolean z14) {
        if (shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters().m276159b() == null) {
            return null;
        }
        return z14 ? m97580d(shoppingSortAndFilters) : m97579c(shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters());
    }

    @NotNull
    /* renamed from: f */
    public static final <T> List<ShoppingSortAndFilterSection> m97582f(List<? extends T> list) {
        ShoppingSortAndFilterSection shoppingSortAndFilterSection;
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            for (T t14 : list) {
                if (t14 instanceof ShoppingSortAndFilters.FilterSection) {
                    ShoppingSortAndFilters.FilterSection filterSection = (ShoppingSortAndFilters.FilterSection) t14;
                    String title = filterSection.getShoppingSortAndFilterSection().getTitle();
                    List<ShoppingSortAndFilterSection.Field> listM275883c = filterSection.getShoppingSortAndFilterSection().m275883c();
                    ArrayList arrayList3 = new ArrayList(C41064g.m123540y(listM275883c, 10));
                    for (ShoppingSortAndFilterSection.Field field : listM275883c) {
                        arrayList3.add(new ShoppingSortAndFilterSection.Field(field.get__typename(), field.getShoppingSortAndFilterField(), field.getShoppingMutexField()));
                    }
                    shoppingSortAndFilterSection = new ShoppingSortAndFilterSection(title, arrayList3);
                } else if (t14 instanceof ShoppingSortAndFilters.SortSection) {
                    ShoppingSortAndFilters.SortSection sortSection = (ShoppingSortAndFilters.SortSection) t14;
                    String title2 = sortSection.getShoppingSortAndFilterSection().getTitle();
                    List<ShoppingSortAndFilterSection.Field> listM275883c2 = sortSection.getShoppingSortAndFilterSection().m275883c();
                    ArrayList arrayList4 = new ArrayList(C41064g.m123540y(listM275883c2, 10));
                    for (ShoppingSortAndFilterSection.Field field2 : listM275883c2) {
                        arrayList4.add(new ShoppingSortAndFilterSection.Field(field2.get__typename(), field2.getShoppingSortAndFilterField(), field2.getShoppingMutexField()));
                    }
                    shoppingSortAndFilterSection = new ShoppingSortAndFilterSection(title2, arrayList4);
                } else {
                    shoppingSortAndFilterSection = null;
                }
                if (shoppingSortAndFilterSection != null) {
                    arrayList2.add(shoppingSortAndFilterSection);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: g */
    public static final AbstractC32855r0.a m97583g(ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger, boolean z14) {
        C62959d c62959d;
        UiSecondaryButton uiSecondaryButton;
        UiSecondaryButton.Analytics1 analytics;
        UiSecondaryButton uiSecondaryButton2;
        UiSecondaryButton.Icon icon;
        UiSecondaryButton uiSecondaryButton3;
        UiSecondaryButton uiSecondaryButton4;
        UiSecondaryButton uiSecondaryButton5;
        ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterCenteredSheetAIContainer onShoppingSortAndFilterCenteredSheetAIContainer = shoppingSortAndFilterButtonTrigger.getContainer().getOnShoppingSortAndFilterCenteredSheetAIContainer();
        ClientSideAnalytics clientSideAnalytics = null;
        if (onShoppingSortAndFilterCenteredSheetAIContainer == null) {
            return null;
        }
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction = onShoppingSortAndFilterCenteredSheetAIContainer.getRevealAction();
        String primary = (revealAction == null || (uiSecondaryButton5 = revealAction.getUiSecondaryButton()) == null) ? null : uiSecondaryButton5.getPrimary();
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction2 = onShoppingSortAndFilterCenteredSheetAIContainer.getRevealAction();
        boolean z15 = false;
        if (revealAction2 != null && (uiSecondaryButton4 = revealAction2.getUiSecondaryButton()) != null && !uiSecondaryButton4.getDisabled()) {
            z15 = true;
        }
        boolean z16 = z15;
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction3 = onShoppingSortAndFilterCenteredSheetAIContainer.getRevealAction();
        String accessibility = (revealAction3 == null || (uiSecondaryButton3 = revealAction3.getUiSecondaryButton()) == null) ? null : uiSecondaryButton3.getAccessibility();
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction4 = onShoppingSortAndFilterCenteredSheetAIContainer.getRevealAction();
        if (revealAction4 == null || (uiSecondaryButton2 = revealAction4.getUiSecondaryButton()) == null || (icon = uiSecondaryButton2.getIcon()) == null) {
            c62959d = null;
        } else {
            String token = icon.getIcon().getToken();
            uh1 size = icon.getIcon().getSize();
            if (size == null) {
                size = uh1.SMALL;
            }
            c62959d = new C62959d(token, null, size, null, null, null, 58, null);
        }
        AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
        ShoppingSortAndFilterButtonTrigger.Toolbar toolbar = onShoppingSortAndFilterCenteredSheetAIContainer.getToolbar();
        UiToolbar uiToolbar = toolbar != null ? toolbar.getUiToolbar() : null;
        ShoppingSortAndFilterButtonTrigger.SuggestionTitle suggestionTitle = onShoppingSortAndFilterCenteredSheetAIContainer.getSuggestionTitle();
        List<ShoppingSortAndFilterButtonTrigger.Suggestion> listM275694d = onShoppingSortAndFilterCenteredSheetAIContainer.m275694d();
        ShoppingSortAndFilterButtonTrigger.TextInput textInput = onShoppingSortAndFilterCenteredSheetAIContainer.getTextInput();
        ShoppingSortAndFilterButtonTrigger.ApplyAction applyAction = onShoppingSortAndFilterCenteredSheetAIContainer.getApplyAction();
        ShoppingSortAndFilterButtonTrigger.RevealAction1 revealAction5 = onShoppingSortAndFilterCenteredSheetAIContainer.getRevealAction();
        if (revealAction5 != null && (uiSecondaryButton = revealAction5.getUiSecondaryButton()) != null && (analytics = uiSecondaryButton.getAnalytics()) != null) {
            clientSideAnalytics = analytics.getClientSideAnalytics();
        }
        return new AbstractC32855r0.a(str, z16, cVar, new AbstractC32881x0.a(uiToolbar, suggestionTitle, listM275694d, textInput, applyAction, z14, new AbstractC32873v0.b(clientSideAnalytics)), accessibility, c62959d);
    }

    /* renamed from: h */
    public static final AbstractC32855r0.c m97584h(ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger) {
        ShoppingSortAndFilterButtonTrigger.RevealAction revealAction;
        ShoppingSortAndFilterButtonTrigger.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer = shoppingSortAndFilterButtonTrigger.getContainer().getOnShoppingSortAndFilterDialogContainer();
        if (onShoppingSortAndFilterDialogContainer == null || (revealAction = onShoppingSortAndFilterDialogContainer.getRevealAction()) == null) {
            return null;
        }
        String primary = revealAction.getUiFloatingActionButton().getPrimary();
        if (primary == null) {
            primary = "";
        }
        String accessibility = revealAction.getUiFloatingActionButton().getAccessibility();
        String str = accessibility != null ? accessibility : "";
        ShoppingSortAndFilterButtonTrigger.Analytics analytics = revealAction.getAnalytics();
        return new AbstractC32855r0.c(primary, true, new AbstractC32881x0.b(new AbstractC32873v0.b(analytics != null ? analytics.getClientSideAnalytics() : null)), str);
    }

    /* renamed from: i */
    public static final List<AbstractC32855r0> m97585i(@NotNull QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters, boolean z14, AbstractC32855r0 abstractC32855r0) {
        boolean z15;
        Intrinsics.checkNotNullParameter(quickAccessFiltersOnShoppingSortAndFilters, "<this>");
        ArrayList arrayList = new ArrayList();
        List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> listM276159b = quickAccessFiltersOnShoppingSortAndFilters.m276159b();
        if (listM276159b != null) {
            z15 = false;
            int i14 = 0;
            for (Object obj : listM276159b) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter quickAccessFilter = (QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter) obj;
                ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter = quickAccessFilter.getShoppingSortAndFilterQuickFilter();
                if (shoppingSortAndFilterQuickFilter != null) {
                    AbstractC32855r0 abstractC32855r0M97586j = m97586j(shoppingSortAndFilterQuickFilter, i14, quickAccessFiltersOnShoppingSortAndFilters.getShoppingSortAndFilterFooter());
                    if (Intrinsics.m123810e(abstractC32855r0M97586j.getId(), "AllFilters") && abstractC32855r0 != null) {
                        z15 = true;
                        abstractC32855r0M97586j = abstractC32855r0;
                    }
                    arrayList.add(abstractC32855r0M97586j);
                }
                ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter = quickAccessFilter.getShoppingSortAndFilterToggleFilter();
                if (shoppingSortAndFilterToggleFilter != null) {
                    m97578b(shoppingSortAndFilterToggleFilter, arrayList);
                }
                ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger = quickAccessFilter.getShoppingSortAndFilterButtonTrigger();
                if (shoppingSortAndFilterButtonTrigger != null) {
                    m97577a(shoppingSortAndFilterButtonTrigger, arrayList, z14);
                }
                i14 = i15;
            }
        } else {
            z15 = false;
        }
        if (!z15 && abstractC32855r0 != null) {
            arrayList.add(0, abstractC32855r0);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    /* renamed from: j */
    public static final AbstractC32855r0.d m97586j(ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter, int i14, ShoppingSortAndFilterFooter shoppingSortAndFilterFooter) {
        EgdsPillCommonFields.Icon icon;
        Icon icon2;
        EgdsPillCommonFields egdsPillCommonFields;
        EgdsBasicTriggerPill.SelectAnalytics selectAnalytics;
        EgdsPill egdsPill;
        ShoppingQuickAccessFilterFields.FilterPill filterPill = shoppingSortAndFilterQuickFilter.getShoppingQuickAccessFilterFields().getFilterPill();
        C62959d c62959dM195969j = null;
        EgdsBasicTriggerPill egdsBasicTriggerPill = (filterPill == null || (egdsPill = filterPill.getEgdsPill()) == null) ? null : egdsPill.getEgdsBasicTriggerPill();
        EgdsPillCommonFields egdsPillCommonFields2 = egdsBasicTriggerPill != null ? egdsBasicTriggerPill.getEgdsPillCommonFields() : null;
        String primary = egdsPillCommonFields2 != null ? egdsPillCommonFields2.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        boolean selected = egdsPillCommonFields2 != null ? egdsPillCommonFields2.getSelected() : false;
        ShoppingSortAndFilterQuickFilter.Toolbar toolbar = shoppingSortAndFilterQuickFilter.getToolbar();
        UiToolbar uiToolbar = toolbar != null ? toolbar.getUiToolbar() : null;
        List<ShoppingSortAndFilterQuickFilter.Field> listM275615a = shoppingSortAndFilterQuickFilter.m275615a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM275615a, 10));
        Iterator<T> it = listM275615a.iterator();
        while (it.hasNext()) {
            arrayList.add((ShoppingSortAndFilterQuickFilter.Field) it.next());
        }
        AbstractC32881x0.c cVar = new AbstractC32881x0.c(uiToolbar, C32861s1.m97542a0(arrayList), new AbstractC32873v0.b((egdsBasicTriggerPill == null || (selectAnalytics = egdsBasicTriggerPill.getSelectAnalytics()) == null) ? null : selectAnalytics.getClientSideAnalytics()), shoppingSortAndFilterFooter, Integer.valueOf(i14), (egdsBasicTriggerPill == null || (egdsPillCommonFields = egdsBasicTriggerPill.getEgdsPillCommonFields()) == null) ? null : egdsPillCommonFields.getId());
        String accessibility = egdsPillCommonFields2 != null ? egdsPillCommonFields2.getAccessibility() : null;
        AbstractC87105b.c cVar2 = AbstractC87105b.c.f360156b;
        String id4 = egdsPillCommonFields2 != null ? egdsPillCommonFields2.getId() : null;
        if (egdsPillCommonFields2 != null && (icon = egdsPillCommonFields2.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
            c62959dM195969j = C62963h.m195969j(icon2, null, null, 3, null);
        }
        return new AbstractC32855r0.d(str, selected, cVar2, cVar, accessibility, id4, c62959dM195969j);
    }

    /* renamed from: k */
    public static final AbstractC32855r0.e m97587k(ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter) {
        EgdsBasicPill egdsBasicPill;
        ShoppingSortAndFilterToggleFilter.FilterPill filterPill = shoppingSortAndFilterToggleFilter.getFilterPill();
        EgdsPillCommonFields egdsPillCommonFields = (filterPill == null || (egdsBasicPill = filterPill.getEgdsBasicPill()) == null) ? null : egdsBasicPill.getEgdsPillCommonFields();
        ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption onShoppingSelectableFilterOption = shoppingSortAndFilterToggleFilter.getOption().getOnShoppingSelectableFilterOption();
        if (onShoppingSelectableFilterOption == null) {
            return null;
        }
        String primary = egdsPillCommonFields != null ? egdsPillCommonFields.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        return new AbstractC32855r0.e(primary, egdsPillCommonFields != null ? egdsPillCommonFields.getSelected() : false, new AbstractC32881x0.d(onShoppingSelectableFilterOption.getId(), onShoppingSelectableFilterOption.getValue(), new AbstractC32873v0.a(onShoppingSelectableFilterOption.getSelectAnalytics().getClientSideAnalytics(), onShoppingSelectableFilterOption.getDeselectAnalytics().getClientSideAnalytics())), egdsPillCommonFields != null ? egdsPillCommonFields.getAccessibility() : null, AbstractC87105b.b.f360155b, null, 32, null);
    }

    /* renamed from: l */
    public static final List<AbstractC32855r0> m97588l(@NotNull ShoppingSortAndFilters shoppingSortAndFilters, boolean z14) {
        Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "<this>");
        AbstractC32855r0 abstractC32855r0M97581e = m97581e(shoppingSortAndFilters, z14);
        QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters = shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters();
        List<ShoppingSortAndFilters.TnlField> listM275033j = shoppingSortAndFilters.m275033j();
        Object obj = null;
        if (listM275033j != null) {
            Iterator<T> it = listM275033j.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.m123810e(((ShoppingSortAndFilters.TnlField) next).getKey(), "ai_search_beta_message")) {
                    obj = next;
                    break;
                }
            }
            obj = (ShoppingSortAndFilters.TnlField) obj;
        }
        return m97585i(quickAccessFiltersOnShoppingSortAndFilters, obj != null, abstractC32855r0M97581e);
    }

    /* renamed from: m */
    public static /* synthetic */ List m97589m(ShoppingSortAndFilters shoppingSortAndFilters, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = true;
        }
        return m97588l(shoppingSortAndFilters, z14);
    }

    /* renamed from: n */
    public static final AbstractC32855r0.e m97590n(ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter) {
        EgdsPillCommonFields.Icon icon;
        Icon icon2;
        EgdsBasicRemovablePill egdsBasicRemovablePill;
        EgdsBasicRemovablePill.RemoveAnalytics removeAnalytics;
        EgdsPillCommonFields.Icon icon3;
        Icon icon4;
        EgdsBasicRemovablePill egdsBasicRemovablePill2;
        EgdsBasicRemovablePill.RemoveAnalytics removeAnalytics2;
        EgdsBasicRemovablePill egdsBasicRemovablePill3;
        ShoppingSortAndFilterToggleFilter.FilterPill filterPill = shoppingSortAndFilterToggleFilter.getFilterPill();
        C62959d c62959dM195969j = null;
        EgdsPillCommonFields egdsPillCommonFields = (filterPill == null || (egdsBasicRemovablePill3 = filterPill.getEgdsBasicRemovablePill()) == null) ? null : egdsBasicRemovablePill3.getEgdsPillCommonFields();
        ShoppingSortAndFilterToggleFilter.OnShoppingRangeFilterOption onShoppingRangeFilterOption = shoppingSortAndFilterToggleFilter.getOption().getOnShoppingRangeFilterOption();
        if (onShoppingRangeFilterOption != null) {
            String primary = egdsPillCommonFields != null ? egdsPillCommonFields.getPrimary() : null;
            if (primary == null) {
                primary = "";
            }
            boolean selected = egdsPillCommonFields != null ? egdsPillCommonFields.getSelected() : false;
            String id4 = onShoppingRangeFilterOption.getId();
            String id5 = onShoppingRangeFilterOption.getSelected().getRangeValue().getId();
            ShoppingSortAndFilterToggleFilter.FilterPill filterPill2 = shoppingSortAndFilterToggleFilter.getFilterPill();
            AbstractC32881x0.d dVar = new AbstractC32881x0.d(id4, id5, new AbstractC32873v0.a(null, (filterPill2 == null || (egdsBasicRemovablePill2 = filterPill2.getEgdsBasicRemovablePill()) == null || (removeAnalytics2 = egdsBasicRemovablePill2.getRemoveAnalytics()) == null) ? null : removeAnalytics2.getClientSideAnalytics(), 1, null));
            String accessibility = egdsPillCommonFields != null ? egdsPillCommonFields.getAccessibility() : null;
            AbstractC87105b.a aVar = AbstractC87105b.a.f360154b;
            if (egdsPillCommonFields != null && (icon3 = egdsPillCommonFields.getIcon()) != null && (icon4 = icon3.getIcon()) != null) {
                c62959dM195969j = C62963h.m195969j(icon4, null, null, 3, null);
            }
            return new AbstractC32855r0.e(primary, selected, dVar, accessibility, aVar, c62959dM195969j);
        }
        ShoppingSortAndFilterToggleFilter.OnShoppingSelectableFilterOption onShoppingSelectableFilterOption = shoppingSortAndFilterToggleFilter.getOption().getOnShoppingSelectableFilterOption();
        if (onShoppingSelectableFilterOption == null) {
            return null;
        }
        String primary2 = egdsPillCommonFields != null ? egdsPillCommonFields.getPrimary() : null;
        if (primary2 == null) {
            primary2 = "";
        }
        boolean selected2 = egdsPillCommonFields != null ? egdsPillCommonFields.getSelected() : false;
        String id6 = onShoppingSelectableFilterOption.getId();
        String value = onShoppingSelectableFilterOption.getValue();
        ShoppingSortAndFilterToggleFilter.FilterPill filterPill3 = shoppingSortAndFilterToggleFilter.getFilterPill();
        AbstractC32881x0.d dVar2 = new AbstractC32881x0.d(id6, value, new AbstractC32873v0.a(null, (filterPill3 == null || (egdsBasicRemovablePill = filterPill3.getEgdsBasicRemovablePill()) == null || (removeAnalytics = egdsBasicRemovablePill.getRemoveAnalytics()) == null) ? null : removeAnalytics.getClientSideAnalytics(), 1, null));
        String accessibility2 = egdsPillCommonFields != null ? egdsPillCommonFields.getAccessibility() : null;
        AbstractC87105b.a aVar2 = AbstractC87105b.a.f360154b;
        if (egdsPillCommonFields != null && (icon = egdsPillCommonFields.getIcon()) != null && (icon2 = icon.getIcon()) != null) {
            c62959dM195969j = C62963h.m195969j(icon2, null, null, 3, null);
        }
        return new AbstractC32855r0.e(primary2, selected2, dVar2, accessibility2, aVar2, c62959dM195969j);
    }
}
