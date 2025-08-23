package com.expedia.packages.common.udp.handler.flight;

import android.content.Context;
import hk2.AbstractC32327f;
import kotlin.C20520z;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74590v;

/* compiled from: ChangeFareInteractionHandler.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JC\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/packages/common/udp/handler/flight/ChangeFareInteractionHandler;", "", "Lhk2/f$a;", "interaction", "Landroid/content/Context;", "context", "Lcq1/z;", "dialogHelper", "Ltz2/v;", "tracking", "Lkotlin/Function1;", "Lcom/expedia/packages/common/udp/handler/flight/FlightCardCallbackEvents;", "", "actionCallback", "handleInteraction", "(Lhk2/f$a;Landroid/content/Context;Lcq1/z;Ltz2/v;Lkotlin/jvm/functions/Function1;)V", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public interface ChangeFareInteractionHandler {
    void handleInteraction(@NotNull AbstractC32327f.ChangeFareInteraction interaction, @NotNull Context context, @NotNull C20520z dialogHelper, @NotNull InterfaceC74590v tracking, @NotNull Function1<? super FlightCardCallbackEvents, Unit> actionCallback);
}
