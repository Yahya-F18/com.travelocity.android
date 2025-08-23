package com.expedia.packages.psr.sortAndFilter.utils;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import ge.EgdsBasicPill;
import ge.EgdsBasicTriggerPill;
import ge.EgdsPill;
import ge.EgdsPillCommonFields;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC32855r0;
import kotlin.AbstractC32873v0;
import kotlin.AbstractC32881x0;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.dl3;
import org.jetbrains.annotations.NotNull;
import p813zj.QuickAccessFiltersOnShoppingSortAndFilters;
import p813zj.ShoppingQuickAccessFilterFields;
import p813zj.ShoppingSortAndFilterButtonTrigger;
import p813zj.ShoppingSortAndFilterFooter;
import p813zj.ShoppingSortAndFilterQuickFilter;
import p813zj.ShoppingSortAndFilterSection;
import p813zj.ShoppingSortAndFilterToggleFilter;
import p813zj.ShoppingSortAndFilters;
import p813zj.UiFloatingActionButton;
import p813zj.UiToolbar;
import qr1.C62963h;
import zc3.AbstractC87105b;

/* compiled from: SortAndFiltersGraphExtension.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0001*\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0013\u0010\n\u001a\u0004\u0018\u00010\t*\u00020\b¢\u0006\u0004\b\n\u0010\u000b\u001a!\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0015*\u00020\u0014¢\u0006\u0004\b\u0012\u0010\u0016\u001a\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0001*\b\u0012\u0004\u0012\u00020\u00170\u0001H\u0000¢\u0006\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lzj/cb;", "", "Lhr2/r0;", "toQuickAccessFilters", "(Lzj/cb;)Ljava/util/List;", "Lzj/v3;", "toQuickAccessData", "(Lzj/v3;)Ljava/util/List;", "Lzj/m8;", "Lhr2/r0$c;", "toQuickAccessButtonPill", "(Lzj/m8;)Lhr2/r0$c;", "Lzj/la;", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "Lzj/fa;", "footer", "Lhr2/r0$d;", "toQuickAccessFilterPill", "(Lzj/la;ILzj/fa;)Lhr2/r0$d;", "Lzj/sa;", "Lhr2/r0$e;", "(Lzj/sa;)Lhr2/r0$e;", "Lzj/la$a;", "Lzj/pa;", "toSections", "(Ljava/util/List;)Ljava/util/List;", "packages_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class SortAndFiltersGraphExtensionKt {
    public static final AbstractC32855r0.c toQuickAccessButtonPill(@NotNull ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger) {
        ShoppingSortAndFilterButtonTrigger.RevealAction revealAction;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterButtonTrigger, "<this>");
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

    public static final List<AbstractC32855r0> toQuickAccessData(@NotNull QuickAccessFiltersOnShoppingSortAndFilters quickAccessFiltersOnShoppingSortAndFilters) {
        AbstractC32855r0.c quickAccessButtonPill;
        AbstractC32855r0.e quickAccessFilterPill;
        Object next;
        QuickAccessFiltersOnShoppingSortAndFilters.OnShoppingSortAndFilterDialogContainer onShoppingSortAndFilterDialogContainer;
        QuickAccessFiltersOnShoppingSortAndFilters.RevealAction revealAction;
        Icon icon;
        Intrinsics.checkNotNullParameter(quickAccessFiltersOnShoppingSortAndFilters, "<this>");
        ArrayList arrayList = new ArrayList();
        List<QuickAccessFiltersOnShoppingSortAndFilters.Container> listM276158a = quickAccessFiltersOnShoppingSortAndFilters.m276158a();
        int i14 = 0;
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
                UiFloatingActionButton uiFloatingActionButton = revealAction.getUiFloatingActionButton();
                List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> listM276159b = quickAccessFiltersOnShoppingSortAndFilters.m276159b();
                if (listM276159b != null && !listM276159b.isEmpty()) {
                    String primary = uiFloatingActionButton.getPrimary();
                    if (primary == null) {
                        primary = "";
                    }
                    String str = primary;
                    Integer badge = uiFloatingActionButton.getBadge();
                    boolean z14 = (badge != null ? badge.intValue() : 0) > 0;
                    AbstractC87105b.c cVar = AbstractC87105b.c.f360156b;
                    QuickAccessFiltersOnShoppingSortAndFilters.Analytics analytics = revealAction.getAnalytics();
                    AbstractC32881x0.b bVar = new AbstractC32881x0.b(new AbstractC32873v0.b(analytics != null ? analytics.getClientSideAnalytics() : null));
                    String accessibility = uiFloatingActionButton.getAccessibility();
                    UiFloatingActionButton.Icon icon2 = uiFloatingActionButton.getIcon();
                    arrayList.add(new AbstractC32855r0.b(str, z14, cVar, bVar, accessibility, (icon2 == null || (icon = icon2.getIcon()) == null) ? null : C62963h.m195969j(icon, null, null, 3, null)));
                }
            }
        }
        List<QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter> listM276159b2 = quickAccessFiltersOnShoppingSortAndFilters.m276159b();
        if (listM276159b2 != null) {
            for (Object obj : listM276159b2) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter quickAccessFilter = (QuickAccessFiltersOnShoppingSortAndFilters.QuickAccessFilter) obj;
                ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter = quickAccessFilter.getShoppingSortAndFilterQuickFilter();
                if (shoppingSortAndFilterQuickFilter != null) {
                    arrayList.add(toQuickAccessFilterPill(shoppingSortAndFilterQuickFilter, i14, quickAccessFiltersOnShoppingSortAndFilters.getShoppingSortAndFilterFooter()));
                }
                ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter = quickAccessFilter.getShoppingSortAndFilterToggleFilter();
                if (shoppingSortAndFilterToggleFilter != null && (quickAccessFilterPill = toQuickAccessFilterPill(shoppingSortAndFilterToggleFilter)) != null) {
                    arrayList.add(quickAccessFilterPill);
                }
                ShoppingSortAndFilterButtonTrigger shoppingSortAndFilterButtonTrigger = quickAccessFilter.getShoppingSortAndFilterButtonTrigger();
                if (shoppingSortAndFilterButtonTrigger != null && (quickAccessButtonPill = toQuickAccessButtonPill(shoppingSortAndFilterButtonTrigger)) != null) {
                    arrayList.add(quickAccessButtonPill);
                }
                i14 = i15;
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }

    @NotNull
    public static final AbstractC32855r0.d toQuickAccessFilterPill(@NotNull ShoppingSortAndFilterQuickFilter shoppingSortAndFilterQuickFilter, int i14, @NotNull ShoppingSortAndFilterFooter footer) {
        EgdsBasicTriggerPill.SelectAnalytics selectAnalytics;
        EgdsPill egdsPill;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterQuickFilter, "<this>");
        Intrinsics.checkNotNullParameter(footer, "footer");
        ShoppingQuickAccessFilterFields.FilterPill filterPill = shoppingSortAndFilterQuickFilter.getShoppingQuickAccessFilterFields().getFilterPill();
        EgdsBasicTriggerPill egdsBasicTriggerPill = (filterPill == null || (egdsPill = filterPill.getEgdsPill()) == null) ? null : egdsPill.getEgdsBasicTriggerPill();
        EgdsPillCommonFields egdsPillCommonFields = egdsBasicTriggerPill != null ? egdsBasicTriggerPill.getEgdsPillCommonFields() : null;
        String primary = egdsPillCommonFields != null ? egdsPillCommonFields.getPrimary() : null;
        if (primary == null) {
            primary = "";
        }
        String str = primary;
        boolean selected = egdsPillCommonFields != null ? egdsPillCommonFields.getSelected() : false;
        ShoppingSortAndFilterQuickFilter.Toolbar toolbar = shoppingSortAndFilterQuickFilter.getToolbar();
        UiToolbar uiToolbar = toolbar != null ? toolbar.getUiToolbar() : null;
        List<ShoppingSortAndFilterQuickFilter.Field> listM275615a = shoppingSortAndFilterQuickFilter.m275615a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM275615a, 10));
        Iterator<T> it = listM275615a.iterator();
        while (it.hasNext()) {
            arrayList.add((ShoppingSortAndFilterQuickFilter.Field) it.next());
        }
        return new AbstractC32855r0.d(str, selected, AbstractC87105b.c.f360156b, new AbstractC32881x0.c(uiToolbar, toSections(arrayList), new AbstractC32873v0.b((egdsBasicTriggerPill == null || (selectAnalytics = egdsBasicTriggerPill.getSelectAnalytics()) == null) ? null : selectAnalytics.getClientSideAnalytics()), footer, Integer.valueOf(i14), null, 32, null), egdsPillCommonFields != null ? egdsPillCommonFields.getAccessibility() : null, null, null, 96, null);
    }

    public static final List<AbstractC32855r0> toQuickAccessFilters(@NotNull ShoppingSortAndFilters shoppingSortAndFilters) {
        Intrinsics.checkNotNullParameter(shoppingSortAndFilters, "<this>");
        return toQuickAccessData(shoppingSortAndFilters.getQuickAccessFiltersOnShoppingSortAndFilters());
    }

    @NotNull
    public static final List<ShoppingSortAndFilterSection> toSections(@NotNull List<ShoppingSortAndFilterQuickFilter.Field> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        List<ShoppingSortAndFilterQuickFilter.Field> list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        for (ShoppingSortAndFilterQuickFilter.Field field : list2) {
            arrayList.add(new ShoppingSortAndFilterSection.Field("", field.getShoppingSortAndFilterField(), field.getShoppingMutexField()));
        }
        return C41062e.m123518e(new ShoppingSortAndFilterSection(null, arrayList));
    }

    public static final AbstractC32855r0.e toQuickAccessFilterPill(@NotNull ShoppingSortAndFilterToggleFilter shoppingSortAndFilterToggleFilter) {
        EgdsBasicPill egdsBasicPill;
        Intrinsics.checkNotNullParameter(shoppingSortAndFilterToggleFilter, "<this>");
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
}
