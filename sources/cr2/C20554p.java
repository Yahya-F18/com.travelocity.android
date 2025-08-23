package cr2;

import ar2.AbstractC5120c;
import ar2.C5118a;
import ar2.InterfaceC5119b;
import ar2.SelectedFiltersSelection;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsBasicPill;
import ge.EgdsBasicRemovablePill;
import ge.EgdsPill;
import ge.EgdsPillCommonFields;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import md0.vk3;
import md0.xk3;
import org.jetbrains.annotations.NotNull;
import p813zj.ShoppingSelectedFilter;
import p813zj.ShoppingSelectedFiltersField;
import p813zj.SortAndFilterSignalEmitter;

/* compiled from: ShoppingSelectedFiltersFieldExtension.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aA\u0010\u0007\u001a\u0018\u0012\u0006\u0012\u0004\u0018\u00010\u0000\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00030\u0006*\u0004\u0018\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u001f\u0010\f\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u00002\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\f\u0010\r\u001a\u0017\u0010\u000e\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u001b\u0010\u0014\u001a\u00020\u0013*\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0015\u0010\u0017\u001a\u0004\u0018\u00010\u0010*\u00020\u0016H\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u0015\u0010\u001a\u001a\u0004\u0018\u00010\u0019*\u00020\u0016H\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u0015\u0010\u001c\u001a\u0004\u0018\u00010\u0011*\u00020\u0016H\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0015\u0010\u001f\u001a\u0004\u0018\u00010\u001e*\u00020\u0016H\u0000¢\u0006\u0004\b\u001f\u0010 \u001a\u0015\u0010!\u001a\u0004\u0018\u00010\u0019*\u00020\u0016H\u0000¢\u0006\u0004\b!\u0010\u001b\u001a\u0015\u0010\"\u001a\u0004\u0018\u00010\u0011*\u00020\u0016H\u0000¢\u0006\u0004\b\"\u0010\u001d\u001a\u0017\u0010$\u001a\u00020#2\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010&\u001a\u00020\u0011*\u00020\u0013H\u0000¢\u0006\u0004\b&\u0010'¨\u0006("}, m122960d2 = {"Lzj/x7;", "Lar2/b;", "action", "", "Lar2/c;", "prevSelections", "Lkotlin/Pair;", "k", "(Lzj/x7;Lar2/b;Ljava/util/List;)Lkotlin/Pair;", "shoppingSelected", "Lar2/i;", "selection", "l", "(Lzj/x7;Lar2/i;)Lzj/x7;", "d", "(Lzj/x7;)Lzj/x7;", "Lge/o0;", "", "id", "Lzj/x7$b;", "j", "(Lge/o0;Ljava/lang/String;)Lzj/x7$b;", "Lzj/m7;", "g", "(Lzj/m7;)Lge/o0;", "Lke/l;", "h", "(Lzj/m7;)Lke/l;", "i", "(Lzj/m7;)Ljava/lang/String;", "Lge/f0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzj/m7;)Lge/f0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lzj/m7$d;", "e", "(Ljava/lang/String;)Lzj/m7$d;", PhoneLaunchActivity.TAG, "(Lzj/x7$b;)Ljava/lang/String;", "sort-and-filter_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: cr2.p */
/* loaded from: classes2.dex */
public final class C20554p {
    /* renamed from: a */
    public static final EgdsBasicPill m60015a(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsPill egdsPill;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        ShoppingSelectedFilter.Filter filter = shoppingSelectedFilter.getFilter();
        if (filter == null || (egdsPill = filter.getEgdsPill()) == null) {
            return null;
        }
        return egdsPill.getEgdsBasicPill();
    }

    /* renamed from: b */
    public static final ClientSideAnalytics m60016b(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsBasicPill.SelectAnalytics selectAnalytics;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        EgdsBasicPill egdsBasicPillM60015a = m60015a(shoppingSelectedFilter);
        if (egdsBasicPillM60015a == null || (selectAnalytics = egdsBasicPillM60015a.getSelectAnalytics()) == null) {
            return null;
        }
        return selectAnalytics.getClientSideAnalytics();
    }

    /* renamed from: c */
    public static final String m60017c(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsPillCommonFields egdsPillCommonFields;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        EgdsBasicPill egdsBasicPillM60015a = m60015a(shoppingSelectedFilter);
        if (egdsBasicPillM60015a == null || (egdsPillCommonFields = egdsBasicPillM60015a.getEgdsPillCommonFields()) == null) {
            return null;
        }
        return egdsPillCommonFields.getPrimary();
    }

    /* renamed from: d */
    public static final ShoppingSelectedFiltersField m60018d(ShoppingSelectedFiltersField shoppingSelectedFiltersField) {
        return ShoppingSelectedFiltersField.m276328b(shoppingSelectedFiltersField, null, null, null, C41063f.m123527n(), null, 23, null);
    }

    @NotNull
    /* renamed from: e */
    public static final ShoppingSelectedFilter.Emitter m60019e(@NotNull String id4) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new ShoppingSelectedFilter.Emitter("", new SortAndFilterSignalEmitter(id4, xk3.f206184k, new SortAndFilterSignalEmitter.Payload("", null, new SortAndFilterSignalEmitter.OnSortAndFilterBasicFilterPayload(vk3.f204795h, id4))));
    }

    @NotNull
    /* renamed from: f */
    public static final String m60020f(@NotNull ShoppingSelectedFiltersField.ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsPill egdsPill;
        EgdsBasicRemovablePill egdsBasicRemovablePill;
        EgdsPillCommonFields egdsPillCommonFields;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        ShoppingSelectedFilter.Filter filter = shoppingSelectedFilter.getShoppingSelectedFilter().getFilter();
        String id4 = (filter == null || (egdsPill = filter.getEgdsPill()) == null || (egdsBasicRemovablePill = egdsPill.getEgdsBasicRemovablePill()) == null || (egdsPillCommonFields = egdsBasicRemovablePill.getEgdsPillCommonFields()) == null) ? null : egdsPillCommonFields.getId();
        return id4 == null ? "" : id4;
    }

    /* renamed from: g */
    public static final EgdsBasicRemovablePill m60021g(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsPill egdsPill;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        ShoppingSelectedFilter.Filter filter = shoppingSelectedFilter.getFilter();
        if (filter == null || (egdsPill = filter.getEgdsPill()) == null) {
            return null;
        }
        return egdsPill.getEgdsBasicRemovablePill();
    }

    /* renamed from: h */
    public static final ClientSideAnalytics m60022h(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsBasicRemovablePill.RemoveAnalytics removeAnalytics;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        EgdsBasicRemovablePill egdsBasicRemovablePillM60021g = m60021g(shoppingSelectedFilter);
        if (egdsBasicRemovablePillM60021g == null || (removeAnalytics = egdsBasicRemovablePillM60021g.getRemoveAnalytics()) == null) {
            return null;
        }
        return removeAnalytics.getClientSideAnalytics();
    }

    /* renamed from: i */
    public static final String m60023i(@NotNull ShoppingSelectedFilter shoppingSelectedFilter) {
        EgdsPillCommonFields egdsPillCommonFields;
        Intrinsics.checkNotNullParameter(shoppingSelectedFilter, "<this>");
        EgdsBasicRemovablePill egdsBasicRemovablePillM60021g = m60021g(shoppingSelectedFilter);
        if (egdsBasicRemovablePillM60021g == null || (egdsPillCommonFields = egdsBasicRemovablePillM60021g.getEgdsPillCommonFields()) == null) {
            return null;
        }
        return egdsPillCommonFields.getPrimary();
    }

    @NotNull
    /* renamed from: j */
    public static final ShoppingSelectedFiltersField.ShoppingSelectedFilter m60024j(@NotNull EgdsBasicRemovablePill egdsBasicRemovablePill, @NotNull String id4) {
        Intrinsics.checkNotNullParameter(egdsBasicRemovablePill, "<this>");
        Intrinsics.checkNotNullParameter(id4, "id");
        return new ShoppingSelectedFiltersField.ShoppingSelectedFilter("", new ShoppingSelectedFilter(new ShoppingSelectedFilter.Filter("", new EgdsPill("", null, egdsBasicRemovablePill, null)), null, C41062e.m123518e(m60019e(id4))));
    }

    @NotNull
    /* renamed from: k */
    public static final Pair<ShoppingSelectedFiltersField, List<AbstractC5120c>> m60025k(ShoppingSelectedFiltersField shoppingSelectedFiltersField, @NotNull InterfaceC5119b action, @NotNull List<? extends AbstractC5120c> prevSelections) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(prevSelections, "prevSelections");
        if (shoppingSelectedFiltersField != null) {
            AbstractC5120c selection = action.getSelection();
            if (selection instanceof C5118a) {
                shoppingSelectedFiltersField = m60018d(shoppingSelectedFiltersField);
                prevSelections = C41063f.m123527n();
            } else if (selection instanceof SelectedFiltersSelection) {
                shoppingSelectedFiltersField = m60026l(shoppingSelectedFiltersField, (SelectedFiltersSelection) selection);
            }
        } else {
            shoppingSelectedFiltersField = null;
        }
        return new Pair<>(shoppingSelectedFiltersField, prevSelections);
    }

    /* renamed from: l */
    public static final ShoppingSelectedFiltersField m60026l(ShoppingSelectedFiltersField shoppingSelectedFiltersField, SelectedFiltersSelection selectedFiltersSelection) {
        return ShoppingSelectedFiltersField.m276328b(shoppingSelectedFiltersField, null, null, null, selectedFiltersSelection.getField().m276332e(), null, 23, null);
    }
}
