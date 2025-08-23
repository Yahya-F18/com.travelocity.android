package com.p063eg.shareduicomponents.pricesummary;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p307i2.C33520k;
import p825zx.ShoppingNavigateToOverlay;
import p825zx.ShoppingOverlayContainer;
import p825zx.ShoppingProductJoinListContainer;
import sy.PropertyUnitCategorization;

/* compiled from: PriceSummaryExtensions.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0006\u001a\u00020\u0001*\u00020\u0005H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a%\u0010\f\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\u0001H\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u0004\u0018\u00010\u0011*\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001f\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\u000e2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lcom/eg/shareduicomponents/pricesummary/l3;", "", PhoneLaunchActivity.TAG, "(Lcom/eg/shareduicomponents/pricesummary/l3;)Z", "e", "Lcom/eg/shareduicomponents/pricesummary/c;", "d", "(Lcom/eg/shareduicomponents/pricesummary/c;)Z", "Li2/j;", OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT, "hasClickAction", "Lmd3/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/eg/shareduicomponents/pricesummary/l3;IZ)Lmd3/a;", "Lsy/np$k0;", "", "actionId", "Lzx/t;", "b", "(Lsy/np$k0;Ljava/lang/String;)Lzx/t;", "overlayId", "Lzx/d0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lsy/np$k0;Ljava/lang/String;)Lzx/d0;", "pricing_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: com.eg.shareduicomponents.pricesummary.d */
/* loaded from: classes2.dex */
public final class C9349d {
    @NotNull
    /* renamed from: a */
    public static final AbstractC52073a m36794a(@NotNull SecondaryMessage getSecondaryMessageStyle, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(getSecondaryMessageStyle, "$this$getSecondaryMessageStyle");
        return (C41405k.m130398A(getSecondaryMessageStyle.getStyling(), "INFORMATIVE", true) || z14) ? new AbstractC52073a.b(null, null, i14, C33520k.INSTANCE.m99541d(), 3, null) : C41405k.m130398A(getSecondaryMessageStyle.getStyling(), "EMPHASIS", true) ? new AbstractC52073a.c(EnumC52076d.f208150g, null, i14, null, 10, null) : C41405k.m130398A(getSecondaryMessageStyle.getStyling(), "STRONG", true) ? new AbstractC52073a.b(EnumC52076d.f208150g, null, i14, null, 10, null) : C41405k.m130398A(getSecondaryMessageStyle.getStyling(), "POSITIVE", true) ? new AbstractC52073a.b(null, EnumC52075c.f208136g, i14, null, 9, null) : new AbstractC52073a.b(null, null, i14, null, 11, null);
    }

    /* renamed from: b */
    public static final ShoppingNavigateToOverlay m36795b(@NotNull PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, String str) {
        Object next;
        ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay;
        ShoppingNavigateToOverlay shoppingNavigateToOverlay;
        Intrinsics.checkNotNullParameter(shoppingJoinListContainer, "<this>");
        List<ShoppingProductJoinListContainer.Action> listM279274a = shoppingJoinListContainer.getShoppingProductJoinListContainer().m279274a();
        if (listM279274a != null) {
            Iterator<T> it = listM279274a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                ShoppingProductJoinListContainer.OnShoppingNavigateToOverlay onShoppingNavigateToOverlay2 = ((ShoppingProductJoinListContainer.Action) next).getOnShoppingNavigateToOverlay();
                if (Intrinsics.m123810e((onShoppingNavigateToOverlay2 == null || (shoppingNavigateToOverlay = onShoppingNavigateToOverlay2.getShoppingNavigateToOverlay()) == null) ? null : shoppingNavigateToOverlay.getActionId(), str)) {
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

    /* renamed from: c */
    public static final ShoppingOverlayContainer m36796c(@NotNull PropertyUnitCategorization.ShoppingJoinListContainer shoppingJoinListContainer, String str) {
        Object next;
        Intrinsics.checkNotNullParameter(shoppingJoinListContainer, "<this>");
        List<ShoppingProductJoinListContainer.Overlay> listM279275b = shoppingJoinListContainer.getShoppingProductJoinListContainer().m279275b();
        if (listM279275b != null) {
            Iterator<T> it = listM279275b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((ShoppingProductJoinListContainer.Overlay) next).getShoppingOverlayContainer().getOverlayId(), str)) {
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

    /* renamed from: d */
    public static final boolean m36797d(@NotNull PriceSummaryData priceSummaryData) {
        Intrinsics.checkNotNullParameter(priceSummaryData, "<this>");
        List<SecondaryMessage> listM36776m = priceSummaryData.m36776m();
        if ((listM36776m instanceof Collection) && listM36776m.isEmpty()) {
            return false;
        }
        Iterator<T> it = listM36776m.iterator();
        while (it.hasNext()) {
            if (m36798e((SecondaryMessage) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: e */
    public static final boolean m36798e(@NotNull SecondaryMessage secondaryMessage) {
        Intrinsics.checkNotNullParameter(secondaryMessage, "<this>");
        return m36799f(secondaryMessage) && secondaryMessage.getBeforeLead();
    }

    /* renamed from: f */
    public static final boolean m36799f(@NotNull SecondaryMessage secondaryMessage) {
        Intrinsics.checkNotNullParameter(secondaryMessage, "<this>");
        return C41405k.m130398A(secondaryMessage.getStyling(), "INFORMATIVE", true);
    }
}
