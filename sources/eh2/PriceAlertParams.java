package eh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sy.LodgingPriceInsight;
import vb2.InterfaceC77553f;
import wb2.InterfaceC79132l;
import xb2.AbstractC82429a;
import zk2.InterfaceC87968d;

/* compiled from: RangeIndicator.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001BY\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b \u0010\u0015R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010&\u001a\u0004\b$\u0010'R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R#\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b(\u0010.R\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00108\u0006¢\u0006\f\n\u0004\b*\u0010/\u001a\u0004\b,\u00100¨\u00061"}, m122960d2 = {"Leh2/c;", "", "Lsy/k8$a;", "card", "Lwb2/l;", "lodgingPriceAlertsViewModel", "", "currentPrice", "Lvb2/f;", "lodgingPriceAlertsActionHandler", "Lzk2/d;", "permissionHandler", "Lkotlin/Function1;", "Lxb2/a;", "", "onAction", "Lkotlin/Function0;", "onPriceAlertsClick", "<init>", "(Lsy/k8$a;Lwb2/l;Ljava/lang/String;Lvb2/f;Lzk2/d;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/k8$a;", "()Lsy/k8$a;", "b", "Lwb2/l;", "d", "()Lwb2/l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "Lvb2/f;", "()Lvb2/f;", "e", "Lzk2/d;", "g", "()Lzk2/d;", PhoneLaunchActivity.TAG, "Lkotlin/jvm/functions/Function1;", "()Lkotlin/jvm/functions/Function1;", "Lkotlin/jvm/functions/Function0;", "()Lkotlin/jvm/functions/Function0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eh2.c, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class PriceAlertParams {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final LodgingPriceInsight.Card card;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final InterfaceC79132l lodgingPriceAlertsViewModel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String currentPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final InterfaceC77553f lodgingPriceAlertsActionHandler;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC87968d permissionHandler;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function1<AbstractC82429a, Unit> onAction;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final Function0<Unit> onPriceAlertsClick;

    /* JADX WARN: Multi-variable type inference failed */
    public PriceAlertParams(@NotNull LodgingPriceInsight.Card card, InterfaceC79132l interfaceC79132l, String str, InterfaceC77553f interfaceC77553f, @NotNull InterfaceC87968d permissionHandler, @NotNull Function1<? super AbstractC82429a, Unit> onAction, @NotNull Function0<Unit> onPriceAlertsClick) {
        Intrinsics.checkNotNullParameter(card, "card");
        Intrinsics.checkNotNullParameter(permissionHandler, "permissionHandler");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        Intrinsics.checkNotNullParameter(onPriceAlertsClick, "onPriceAlertsClick");
        this.card = card;
        this.lodgingPriceAlertsViewModel = interfaceC79132l;
        this.currentPrice = str;
        this.lodgingPriceAlertsActionHandler = interfaceC77553f;
        this.permissionHandler = permissionHandler;
        this.onAction = onAction;
        this.onPriceAlertsClick = onPriceAlertsClick;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final LodgingPriceInsight.Card getCard() {
        return this.card;
    }

    /* renamed from: b, reason: from getter */
    public final String getCurrentPrice() {
        return this.currentPrice;
    }

    /* renamed from: c, reason: from getter */
    public final InterfaceC77553f getLodgingPriceAlertsActionHandler() {
        return this.lodgingPriceAlertsActionHandler;
    }

    /* renamed from: d, reason: from getter */
    public final InterfaceC79132l getLodgingPriceAlertsViewModel() {
        return this.lodgingPriceAlertsViewModel;
    }

    @NotNull
    /* renamed from: e */
    public final Function1<AbstractC82429a, Unit> m73472e() {
        return this.onAction;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceAlertParams)) {
            return false;
        }
        PriceAlertParams priceAlertParams = (PriceAlertParams) other;
        return Intrinsics.m123810e(this.card, priceAlertParams.card) && Intrinsics.m123810e(this.lodgingPriceAlertsViewModel, priceAlertParams.lodgingPriceAlertsViewModel) && Intrinsics.m123810e(this.currentPrice, priceAlertParams.currentPrice) && Intrinsics.m123810e(this.lodgingPriceAlertsActionHandler, priceAlertParams.lodgingPriceAlertsActionHandler) && Intrinsics.m123810e(this.permissionHandler, priceAlertParams.permissionHandler) && Intrinsics.m123810e(this.onAction, priceAlertParams.onAction) && Intrinsics.m123810e(this.onPriceAlertsClick, priceAlertParams.onPriceAlertsClick);
    }

    @NotNull
    /* renamed from: f */
    public final Function0<Unit> m73473f() {
        return this.onPriceAlertsClick;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final InterfaceC87968d getPermissionHandler() {
        return this.permissionHandler;
    }

    public int hashCode() {
        int iHashCode = this.card.hashCode() * 31;
        InterfaceC79132l interfaceC79132l = this.lodgingPriceAlertsViewModel;
        int iHashCode2 = (iHashCode + (interfaceC79132l == null ? 0 : interfaceC79132l.hashCode())) * 31;
        String str = this.currentPrice;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        InterfaceC77553f interfaceC77553f = this.lodgingPriceAlertsActionHandler;
        return ((((((iHashCode3 + (interfaceC77553f != null ? interfaceC77553f.hashCode() : 0)) * 31) + this.permissionHandler.hashCode()) * 31) + this.onAction.hashCode()) * 31) + this.onPriceAlertsClick.hashCode();
    }

    @NotNull
    public String toString() {
        return "PriceAlertParams(card=" + this.card + ", lodgingPriceAlertsViewModel=" + this.lodgingPriceAlertsViewModel + ", currentPrice=" + this.currentPrice + ", lodgingPriceAlertsActionHandler=" + this.lodgingPriceAlertsActionHandler + ", permissionHandler=" + this.permissionHandler + ", onAction=" + this.onAction + ", onPriceAlertsClick=" + this.onPriceAlertsClick + ")";
    }
}
