package com.expedia.bookings.utils.navigation;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.expedia.bookings.platformfeatures.LineOfBusiness;
import com.expedia.bookings.shoppingpath.ShoppingPathActivity;
import com.expedia.bookings.tnl.TnLEvaluator;
import com.expedia.shoppingnavigation.ShoppingNavigationActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormRouter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\"\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u0016R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouterImpl;", "Lcom/expedia/bookings/utils/navigation/SDUISearchFormRouter;", "tnLEvaluator", "Lcom/expedia/bookings/tnl/TnLEvaluator;", "<init>", "(Lcom/expedia/bookings/tnl/TnLEvaluator;)V", "getTnLEvaluator", "()Lcom/expedia/bookings/tnl/TnLEvaluator;", "goToSDUISearchForm", "", "context", "Landroid/content/Context;", "lob", "Lcom/expedia/bookings/platformfeatures/LineOfBusiness;", "animOptions", "Landroid/os/Bundle;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class SDUISearchFormRouterImpl implements SDUISearchFormRouter {
    public static final int $stable = 8;

    @NotNull
    private final TnLEvaluator tnLEvaluator;

    /* compiled from: SDUISearchFormRouter.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[LineOfBusiness.values().length];
            try {
                iArr[LineOfBusiness.CRUISE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public SDUISearchFormRouterImpl(@NotNull TnLEvaluator tnLEvaluator) {
        Intrinsics.checkNotNullParameter(tnLEvaluator, "tnLEvaluator");
        this.tnLEvaluator = tnLEvaluator;
    }

    @NotNull
    public final TnLEvaluator getTnLEvaluator() {
        return this.tnLEvaluator;
    }

    @Override // com.expedia.bookings.utils.navigation.SDUISearchFormRouter
    public void goToSDUISearchForm(@NotNull Context context, @NotNull LineOfBusiness lob, Bundle animOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intent intent = new Intent();
        if (WhenMappings.$EnumSwitchMapping$0[lob.ordinal()] == 1) {
            intent.setClass(context, ShoppingNavigationActivity.class);
            intent.putExtra(ShoppingNavigationActivity.PRODUCT_GRAPH_SHOPPING_KEY_LOB, LineOfBusiness.CRUISE);
        } else {
            intent.setClass(context, ShoppingPathActivity.class);
        }
        context.startActivity(intent, animOptions);
    }
}
