package com.expedia.bookings.storefront.priceinsight;

import android.content.Context;
import com.expedia.bookings.androidcommon.action.PriceInsightAction;
import com.expedia.bookings.androidcommon.action.PriceInsightActionType;
import com.expedia.bookings.androidcommon.uilistitem.InsightCardContentItem;
import com.expedia.bookings.extensions.MiscExtensionsKt;
import com.expedia.bookings.repo.priceinsight.PriceInsightRepoHandler;
import jl2.AbstractC37071a;
import jl2.PriceInsightLivePriceContent;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: PriceInsightActionHandler.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001b\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u001f\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandlerImpl;", "Lcom/expedia/bookings/storefront/priceinsight/PriceInsightActionHandler;", "Lxv3/o0;", "scope", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "priceInsightRepoHandler", "<init>", "(Lxv3/o0;Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;)V", "Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;", "data", "", "updatePISeenMutation", "(Lcom/expedia/bookings/androidcommon/uilistitem/InsightCardContentItem;)V", "refreshPILivePrices", "()V", "Landroid/content/Context;", "context", "Lcom/expedia/bookings/androidcommon/action/PriceInsightAction;", "action", "handlePriceInsightAction", "(Landroid/content/Context;Lcom/expedia/bookings/androidcommon/action/PriceInsightAction;)V", "Lxv3/o0;", "Lcom/expedia/bookings/repo/priceinsight/PriceInsightRepoHandler;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PriceInsightActionHandlerImpl implements PriceInsightActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final PriceInsightRepoHandler priceInsightRepoHandler;

    @NotNull
    private final InterfaceC84103o0 scope;

    /* compiled from: PriceInsightActionHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PriceInsightActionType.values().length];
            try {
                iArr[PriceInsightActionType.CARD_LOADED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PriceInsightActionType.CARD_SWIPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public PriceInsightActionHandlerImpl(@NotNull InterfaceC84103o0 scope, @NotNull PriceInsightRepoHandler priceInsightRepoHandler) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(priceInsightRepoHandler, "priceInsightRepoHandler");
        this.scope = scope;
        this.priceInsightRepoHandler = priceInsightRepoHandler;
    }

    private final void refreshPILivePrices() {
        this.priceInsightRepoHandler.providePILivePrices(this.scope, false);
    }

    private final void updatePISeenMutation(InsightCardContentItem data) {
        PriceInsightLivePriceContent priceInsightLivePriceItem;
        this.priceInsightRepoHandler.trackDisplayAnalytics(data.getDisplayAnalytics());
        AbstractC37071a content = data.getContent();
        AbstractC37071a.PriceInsightsCardContent priceInsightsCardContent = content instanceof AbstractC37071a.PriceInsightsCardContent ? (AbstractC37071a.PriceInsightsCardContent) content : null;
        if (priceInsightsCardContent == null || (priceInsightLivePriceItem = priceInsightsCardContent.getPriceInsightLivePriceItem()) == null) {
            return;
        }
        this.priceInsightRepoHandler.updateLastSeenPrice(this.scope, priceInsightLivePriceItem);
    }

    @Override // com.expedia.bookings.storefront.priceinsight.PriceInsightActionHandler
    public void handlePriceInsightAction(@NotNull Context context, @NotNull PriceInsightAction action) {
        Unit unit;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        int i14 = WhenMappings.$EnumSwitchMapping$0[action.getActionType().ordinal()];
        if (i14 == 1) {
            updatePISeenMutation(action.getData());
            unit = Unit.f159932a;
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            updatePISeenMutation(action.getData());
            refreshPILivePrices();
            unit = Unit.f159932a;
        }
        MiscExtensionsKt.getExhaustive(unit);
    }
}
