package pd2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import cd2.AbstractC7918j1;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uq4;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCard;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: LodgingPropertyListingFooterView.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001az\u0010\u0013\u001a\u00020\u00102\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aj\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00002\u0006\u0010\b\u001a\u00020\u00072!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0011H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aj\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00002\u0006\u0010\u001b\u001a\u00020\u001a2!\u0010\u000f\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\u000b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00100\u0011H\u0001¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"", "Lpd2/b;", "footerActions", "Loy/c1$u0;", "shoppingJoinListContainer", "Loy/c1$t0;", "shoppingInvokeFunctionParams", "", "isCompactCardView", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcd2/j1;", "Lkotlin/ParameterName;", "name", "interaction", "", "Lkotlin/Function0;", "cardClickAction", "s", "(Ljava/util/List;Loy/c1$u0;Ljava/util/List;ZLandroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "footerAction", "j", "(Lpd2/b;Loy/c1$u0;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "actionId", "Ltz2/v;", "tracker", "u", "(Ljava/lang/String;Loy/c1$u0;Ljava/util/List;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pd2.n */
/* loaded from: classes19.dex */
public final class C59948n {
    /* JADX WARN: Removed duplicated region for block: B:196:0x04e1  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187308j(@org.jetbrains.annotations.NotNull final pd2.InterfaceC59936b r27, final p497oy.LodgingCard.ShoppingJoinListContainer r28, final java.util.List<p497oy.LodgingCard.ShoppingInvokeFunctionParam> r29, final boolean r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34) {
        /*
            Method dump skipped, instructions count: 1496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pd2.C59948n.m187308j(pd2.b, oy.c1$u0, java.util.List, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: k */
    public static final Unit m187309k(InterfaceC59936b interfaceC59936b, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, InterfaceC74590v interfaceC74590v, Function1 function1, Function0 function0) {
        String actionId = ((ShoppingButton) interfaceC59936b).getActionId();
        if (actionId != null) {
            m187319u(actionId, shoppingJoinListContainer, list, interfaceC74590v, function1, function0);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m187310l(InterfaceC59936b interfaceC59936b, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, InterfaceC74590v interfaceC74590v, Function1 function1, Function0 function0) {
        m187319u(((ShoppingLinkContent) interfaceC59936b).getShoppingLink().getActionId(), shoppingJoinListContainer, list, interfaceC74590v, function1, function0);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m187311m(InterfaceC59936b interfaceC59936b, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, boolean z14, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187308j(interfaceC59936b, shoppingJoinListContainer, list, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m187312n(InterfaceC59936b interfaceC59936b, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, boolean z14, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187308j(interfaceC59936b, shoppingJoinListContainer, list, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m187313o(Function1 function1, Action action, uq4 uq4Var) {
        function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.INSTANCE.m107156a(new HttpURI(action.getResource()), uq4Var.getRawValue())));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m187314p(Function1 function1, Action action, uq4 uq4Var) {
        function1.invoke(new AbstractC7918j1.r(InterfaceC35840b.INSTANCE.m107156a(new HttpURI(action.getResource()), uq4Var.getRawValue())));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m187315q(InterfaceC59936b interfaceC59936b, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, String.valueOf(((ShoppingButton) interfaceC59936b).getAccessibility()));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m187316r(InterfaceC59936b interfaceC59936b, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list, boolean z14, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m187308j(interfaceC59936b, shoppingJoinListContainer, list, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01ce  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0105  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m187317s(@org.jetbrains.annotations.NotNull final java.util.List<? extends pd2.InterfaceC59936b> r18, final p497oy.LodgingCard.ShoppingJoinListContainer r19, final java.util.List<p497oy.LodgingCard.ShoppingInvokeFunctionParam> r20, final boolean r21, androidx.compose.p019ui.Modifier r22, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super cd2.AbstractC7918j1, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pd2.C59948n.m187317s(java.util.List, oy.c1$u0, java.util.List, boolean, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m187318t(List list, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List list2, boolean z14, Modifier modifier, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m187317s(list, shoppingJoinListContainer, list2, z14, modifier, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m187319u(@NotNull String actionId, LodgingCard.ShoppingJoinListContainer shoppingJoinListContainer, List<LodgingCard.ShoppingInvokeFunctionParam> list, @NotNull InterfaceC74590v tracker, @NotNull Function1<? super AbstractC7918j1, Unit> interaction, @NotNull Function0<Unit> cardClickAction) {
        LodgingCard.Action action;
        LodgingCard.Action action2;
        LodgingCard.Action action3;
        Object next;
        uq4 target;
        LodgingCard.Resource1 resource;
        String value;
        LodgingCard.Analytics2 analytics;
        List<LodgingCard.Action> listM183125a;
        Object next2;
        List<LodgingCard.Action> listM183125a2;
        Object next3;
        List<LodgingCard.Action> listM183125a3;
        Object next4;
        Intrinsics.checkNotNullParameter(actionId, "actionId");
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(cardClickAction, "cardClickAction");
        clientSideAnalytics = null;
        ClientSideAnalytics clientSideAnalytics = null;
        if (shoppingJoinListContainer == null || (listM183125a3 = shoppingJoinListContainer.m183125a()) == null) {
            action = null;
        } else {
            Iterator<T> it = listM183125a3.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next4 = null;
                    break;
                }
                next4 = it.next();
                LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI = ((LodgingCard.Action) next4).getOnShoppingNavigateToURI();
                if (Intrinsics.m123810e(onShoppingNavigateToURI != null ? onShoppingNavigateToURI.getActionId() : null, actionId)) {
                    break;
                }
            }
            action = (LodgingCard.Action) next4;
        }
        if (shoppingJoinListContainer == null || (listM183125a2 = shoppingJoinListContainer.m183125a()) == null) {
            action2 = null;
        } else {
            Iterator<T> it4 = listM183125a2.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it4.next();
                LodgingCard.OnShoppingScrollsToView onShoppingScrollsToView = ((LodgingCard.Action) next3).getOnShoppingScrollsToView();
                if (Intrinsics.m123810e(onShoppingScrollsToView != null ? onShoppingScrollsToView.getActionId() : null, actionId)) {
                    break;
                }
            }
            action2 = (LodgingCard.Action) next3;
        }
        if (shoppingJoinListContainer == null || (listM183125a = shoppingJoinListContainer.m183125a()) == null) {
            action3 = null;
        } else {
            Iterator<T> it5 = listM183125a.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it5.next();
                LodgingCard.OnShoppingInvokeFunction onShoppingInvokeFunction = ((LodgingCard.Action) next2).getOnShoppingInvokeFunction();
                if (Intrinsics.m123810e(onShoppingInvokeFunction != null ? onShoppingInvokeFunction.getActionId() : null, actionId)) {
                    break;
                }
            }
            action3 = (LodgingCard.Action) next2;
        }
        if (action != null) {
            LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI2 = action.getOnShoppingNavigateToURI();
            if (onShoppingNavigateToURI2 != null && (analytics = onShoppingNavigateToURI2.getAnalytics()) != null) {
                clientSideAnalytics = analytics.getClientSideAnalytics();
            }
            C68042r.m213549l(tracker, clientSideAnalytics);
            LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI3 = action.getOnShoppingNavigateToURI();
            if (onShoppingNavigateToURI3 == null || (target = onShoppingNavigateToURI3.getTarget()) == null) {
                target = uq4.f202408i;
            }
            LodgingCard.OnShoppingNavigateToURI onShoppingNavigateToURI4 = action.getOnShoppingNavigateToURI();
            if (onShoppingNavigateToURI4 == null || (resource = onShoppingNavigateToURI4.getResource()) == null || (value = resource.getValue()) == null) {
                return;
            }
            interaction.invoke(new AbstractC7918j1.r(InterfaceC35840b.INSTANCE.m107156a(new HttpURI(value), target.getRawValue())));
            return;
        }
        if (action2 != null) {
            interaction.invoke(AbstractC7918j1.n0.f40623c);
            return;
        }
        if (action3 == null) {
            cardClickAction.invoke();
            return;
        }
        LodgingCard.OnShoppingInvokeFunction onShoppingInvokeFunction2 = action3.getOnShoppingInvokeFunction();
        if (onShoppingInvokeFunction2 == null || list == null) {
            return;
        }
        Iterator<T> it6 = list.iterator();
        while (true) {
            if (!it6.hasNext()) {
                next = null;
                break;
            } else {
                next = it6.next();
                if (Intrinsics.m123810e(((LodgingCard.ShoppingInvokeFunctionParam) next).getOnShoppingProductCardFunctionParametersContainers().getParamsId(), onShoppingInvokeFunction2.getParamsId())) {
                    break;
                }
            }
        }
        LodgingCard.ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (LodgingCard.ShoppingInvokeFunctionParam) next;
        if (shoppingInvokeFunctionParam != null) {
            String referrerId = onShoppingInvokeFunction2.getAnalytics().getClientSideAnalytics().getReferrerId();
            String linkName = onShoppingInvokeFunction2.getAnalytics().getClientSideAnalytics().getLinkName();
            vr0 eventType = onShoppingInvokeFunction2.getAnalytics().getClientSideAnalytics().getEventType();
            InterfaceC74590v.a.m234672f(tracker, referrerId, linkName, eventType != null ? eventType.getRawValue() : null, null, 8, null);
            interaction.invoke(new AbstractC7918j1.q(onShoppingInvokeFunction2.getName(), shoppingInvokeFunctionParam.getOnShoppingProductCardFunctionParametersContainers().m183084a()));
        }
    }
}
