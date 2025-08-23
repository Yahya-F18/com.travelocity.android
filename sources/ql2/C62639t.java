package ql2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p825zx.ShoppingInvokeFunction;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingNavigateToURI;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import p825zx.ShoppingScrollsToView;

/* compiled from: ShoppingProductJoinListContainerExtensions.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\u0007\u001a\u00020\u0006*\u00020\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a\u001d\u0010\u000b\u001a\u0004\u0018\u00010\n*\u00020\u00032\b\u0010\t\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001b\u0010\u000e\u001a\u0004\u0018\u00010\r*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0011\u0010\u0010\u001a\u00020\u0006*\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001b\u0010\u0013\u001a\u0004\u0018\u00010\u0012*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0011\u0010\u0015\u001a\u00020\u0006*\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001b\u0010\u0018\u001a\u0004\u0018\u00010\u0017*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lzx/k0;", "", "actionId", "Lzx/t;", "e", "(Lzx/k0;Ljava/lang/String;)Lzx/t;", "Lke/l;", "b", "(Lzx/t;)Lke/l;", "joinListContainer", "Lzx/d0;", "g", "(Lzx/t;Lzx/k0;)Lzx/d0;", "Lzx/w;", PhoneLaunchActivity.TAG, "(Lzx/k0;Ljava/lang/String;)Lzx/w;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lzx/w;)Lke/l;", "Lzx/p;", "d", "(Lzx/k0;Ljava/lang/String;)Lzx/p;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lzx/p;)Lke/l;", "Lzx/s0;", "h", "(Lzx/k0;Ljava/lang/String;)Lzx/s0;", "product_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ql2.t */
/* loaded from: classes2.dex */
public final class C62639t {
    @NotNull
    /* renamed from: a */
    public static final ClientSideAnalytics m194950a(@NotNull ShoppingInvokeFunction shoppingInvokeFunction) {
        Intrinsics.checkNotNullParameter(shoppingInvokeFunction, "<this>");
        return shoppingInvokeFunction.getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: b */
    public static final ClientSideAnalytics m194951b(@NotNull ShoppingNavigateToOverlay shoppingNavigateToOverlay) {
        Intrinsics.checkNotNullParameter(shoppingNavigateToOverlay, "<this>");
        return shoppingNavigateToOverlay.getAnalytics().getClientSideAnalytics();
    }

    @NotNull
    /* renamed from: c */
    public static final ClientSideAnalytics m194952c(@NotNull ShoppingNavigateToURI shoppingNavigateToURI) {
        Intrinsics.checkNotNullParameter(shoppingNavigateToURI, "<this>");
        return shoppingNavigateToURI.getAnalytics().getClientSideAnalytics();
    }

    /* renamed from: d */
    public static final ShoppingInvokeFunction m194953d(@NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer, @NotNull String actionId) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingInvokeFunction onShoppingInvokeFunction;
        ShoppingInvokeFunction shoppingInvokeFunction;
        Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingProductJoinListContainer.m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingInvokeFunction onShoppingInvokeFunction2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingInvokeFunction();
                if (Intrinsics.m123810e(actionId, (onShoppingInvokeFunction2 == null || (shoppingInvokeFunction = onShoppingInvokeFunction2.getShoppingInvokeFunction()) == null) ? null : shoppingInvokeFunction.getActionId())) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Action action = (ShoppingProductJoinListContainer.Action) next;
            if (action != null && (onShoppingInvokeFunction = action.getOnShoppingInvokeFunction()) != null) {
                return onShoppingInvokeFunction.getShoppingInvokeFunction();
            }
        }
        return null;
    }

    /* renamed from: e */
    public static final ShoppingNavigateToOverlay m194954e(@NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer, @NotNull String actionId) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;
        ShoppingNavigateToOverlay shoppingNavigateToOverlay;
        Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingProductJoinListContainer.m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToOverlay();
                if (Intrinsics.m123810e(actionId, (onShoppingNavigateToOverlay2 == null || (shoppingNavigateToOverlay = onShoppingNavigateToOverlay2.getShoppingNavigateToOverlay()) == null) ? null : shoppingNavigateToOverlay.getActionId())) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Action action = (ShoppingProductJoinListContainer.Action) next;
            if (action != null && (onShoppingNavigateToOverlay = action.getOnShoppingNavigateToOverlay()) != null) {
                return onShoppingNavigateToOverlay.getShoppingNavigateToOverlay();
            }
        }
        return null;
    }

    /* renamed from: f */
    public static final ShoppingNavigateToURI m194955f(@NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer, @NotNull String actionId) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI;
        ShoppingNavigateToURI shoppingNavigateToURI;
        Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingProductJoinListContainer.m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingNavigateToURI onShoppingNavigateToURI2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToURI();
                if (Intrinsics.m123810e(actionId, (onShoppingNavigateToURI2 == null || (shoppingNavigateToURI = onShoppingNavigateToURI2.getShoppingNavigateToURI()) == null) ? null : shoppingNavigateToURI.getActionId())) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Action action = (ShoppingProductJoinListContainer.Action) next;
            if (action != null && (onShoppingNavigateToURI = action.getOnShoppingNavigateToURI()) != null) {
                return onShoppingNavigateToURI.getShoppingNavigateToURI();
            }
        }
        return null;
    }

    /* renamed from: g */
    public static final ShoppingOverlayContainer m194956g(@NotNull ShoppingNavigateToOverlay shoppingNavigateToOverlay, ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
        List<ShoppingProductJoinListContainer.Overlay> listM279275b;
        Object next;
        Intrinsics.checkNotNullParameter(shoppingNavigateToOverlay, "<this>");
        if (shoppingProductJoinListContainer != null && (listM279275b = shoppingProductJoinListContainer.m279275b()) != null) {
            Iterator<T> it = listM279275b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(shoppingNavigateToOverlay.getOverlayId(), ((ShoppingProductJoinListContainer.Overlay) next).getShoppingOverlayContainer().getOverlayId())) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Overlay overlay = (ShoppingProductJoinListContainer.Overlay) next;
            if (overlay != null) {
                return overlay.getShoppingOverlayContainer();
            }
        }
        return null;
    }

    /* renamed from: h */
    public static final ShoppingScrollsToView m194957h(@NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer, @NotNull String actionId) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingScrollsToView onShoppingScrollsToView;
        ShoppingScrollsToView shoppingScrollsToView;
        Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "<this>");
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingProductJoinListContainer.m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingScrollsToView onShoppingScrollsToView2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingScrollsToView();
                if (Intrinsics.m123810e(actionId, (onShoppingScrollsToView2 == null || (shoppingScrollsToView = onShoppingScrollsToView2.getShoppingScrollsToView()) == null) ? null : shoppingScrollsToView.getActionId())) {
                    break;
                }
            }
            ShoppingProductJoinListContainer.Action action = (ShoppingProductJoinListContainer.Action) next;
            if (action != null && (onShoppingScrollsToView = action.getOnShoppingScrollsToView()) != null) {
                return onShoppingScrollsToView.getShoppingScrollsToView();
            }
        }
        return null;
    }
}
