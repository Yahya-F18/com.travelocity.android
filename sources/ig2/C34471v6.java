package ig2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingProductJoinListContainer;
import rf2.AbstractC65360e0;
import s72.C68042r;
import sy.PropertyUnit;
import tz2.InterfaceC74590v;

/* compiled from: PropertyUnitAction.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a9\u0010\t\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lsy/mp;", "", "actionId", "Lkotlin/Function1;", "Lrf2/e0;", "", "interaction", "Ltz2/v;", "tracking", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lsy/mp;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Ltz2/v;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ig2.v6 */
/* loaded from: classes19.dex */
public final class C34471v6 {
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public static final void m102684a(@NotNull PropertyUnit propertyUnit, @NotNull String actionId, @NotNull Function1<? super AbstractC65360e0, Unit> interaction, InterfaceC74590v interfaceC74590v) {
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI;
        ShoppingProductJoinListContainer shoppingProductJoinListContainer;
        List<ShoppingProductJoinListContainer.Action> listM279274a;
        ShoppingNavigateToURI shoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(propertyUnit, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        PropertyUnit.ShoppingJoinListContainer shoppingJoinListContainer = propertyUnit.getShoppingJoinListContainer();
        ShoppingProductJoinListContainer.Action action = null;
        if (shoppingJoinListContainer != null && (shoppingProductJoinListContainer = shoppingJoinListContainer.getShoppingProductJoinListContainer()) != null && (listM279274a = shoppingProductJoinListContainer.m279274a()) != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToURI();
                if (Intrinsics.m123810e((onShoppingNavigateToURI2 == null || (shoppingNavigateToURI = onShoppingNavigateToURI2.getShoppingNavigateToURI()) == null) ? null : shoppingNavigateToURI.getActionId(), actionId)) {
                    action = next;
                    break;
                }
            }
            action = action;
        }
        if (action != null && (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) != null) {
            if (interfaceC74590v != null) {
                C68042r.m213549l(interfaceC74590v, onShoppingNavigateToURI.getShoppingNavigateToURI().getAnalytics().getClientSideAnalytics());
            }
            interaction.invoke(new AbstractC65360e0.a(onShoppingNavigateToURI.getShoppingNavigateToURI().getResource().getValue()));
        }
        if (action != null) {
            action.getOnShoppingNavigateToOverlay();
        }
    }
}
