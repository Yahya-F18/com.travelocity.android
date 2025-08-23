package com.expedia.cars.utils;

import com.expedia.cars.data.details.Action;
import ke.UiLinkAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.EnumC47048bv;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarUtils.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lke/s3;", "Lcom/expedia/cars/data/details/Action;", "toAction", "(Lke/s3;)Lcom/expedia/cars/data/details/Action;", "cars_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CarUtilsKt {
    @NotNull
    public static final Action toAction(@NotNull UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "<this>");
        return new Action(null, EnumC47048bv.f188802G, AnalyticsExtensionsKt.toCarAnalytics(uiLinkAction.getAnalytics().getClientSideAnalytics()));
    }
}
