package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.CloseAbandonedCheckoutAction;
import com.expedia.bookings.androidcommon.action.DeepLinkAction;
import com.expedia.bookings.androidcommon.action.HomePrepareCheckoutNavigationAction;
import com.expedia.bookings.androidcommon.action.LoadFinishBookingLivePriceAction;
import com.expedia.bookings.androidcommon.action.PrepareCheckoutAction;
import com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.AbandonedCheckoutItem;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import ss.AbandonedCheckoutPriceDetailsQuery;
import u62.AbstractC74871b;
import u62.C74884h0;
import u62.C74889k;
import u62.EnumC74869a;
import u62.PrepareCheckoutState;
import us.HomeCard;
import xp1.C83579g;

/* compiled from: AbandonedCheckoutBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J+\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\fJ7\u0010\u0011\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012JG\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\b0\u00162\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t0\u0007H\u0015¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/AbandonedCheckoutBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;", "<init>", "()V", "Lu62/b;", "fybV2Action", "Lkotlin/Function1;", "", "", "onAction", "handleAction", "(Lu62/b;Lkotlin/jvm/functions/Function1;)V", "", "resource", "Lke/l;", "clientSideAnalytics", "handleClickAction", "(Ljava/lang/String;Lke/l;Lkotlin/jvm/functions/Function1;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "additionalContextArgs", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/AbandonedCheckoutItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AbandonedCheckoutBlockComposer extends AbstractBlockComposer<AbandonedCheckoutItem> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    @NoTestCoverageGenerated
    public final void handleAction(AbstractC74871b fybV2Action, Function1<Object, Unit> onAction) {
        if (fybV2Action instanceof AbstractC74871b.OnHybridCheckoutAction) {
            onAction.invoke(new PrepareCheckoutAction(((AbstractC74871b.OnHybridCheckoutAction) fybV2Action).getHomePrepareCheckoutAction()));
            return;
        }
        if (fybV2Action instanceof AbstractC74871b.OnClickAction) {
            AbstractC74871b.OnClickAction onClickAction = (AbstractC74871b.OnClickAction) fybV2Action;
            handleClickAction(onClickAction.getResource(), onClickAction.getClientSideAnalytics(), onAction);
        } else {
            if (fybV2Action instanceof AbstractC74871b.LoadingLivePrice) {
                onAction.invoke(new LoadFinishBookingLivePriceAction(((AbstractC74871b.LoadingLivePrice) fybV2Action).getItemId()));
                return;
            }
            if (fybV2Action instanceof AbstractC74871b.c) {
                onAction.invoke(CloseAbandonedCheckoutAction.INSTANCE);
            } else {
                if (!(fybV2Action instanceof AbstractC74871b.OnNavigationAction)) {
                    throw new NoWhenBranchMatchedException();
                }
                AbstractC74871b.OnNavigationAction onNavigationAction = (AbstractC74871b.OnNavigationAction) fybV2Action;
                onAction.invoke(new HomePrepareCheckoutNavigationAction(onNavigationAction.getPrepareCheckout(), onNavigationAction.getLineOfBusiness()));
            }
        }
    }

    @NoTestCoverageGenerated
    private final void handleClickAction(String resource, ClientSideAnalytics clientSideAnalytics, Function1<Object, Unit> onAction) {
        if (resource != null) {
            String linkName = clientSideAnalytics != null ? clientSideAnalytics.getLinkName() : null;
            if (linkName == null) {
                linkName = "";
            }
            String referrerId = clientSideAnalytics != null ? clientSideAnalytics.getReferrerId() : null;
            onAction.invoke(new DeepLinkAction(resource, new SDUIAnalytics(linkName, referrerId != null ? referrerId : "", SDUIAnalyticsKt.toSDUIEventType(clientSideAnalytics != null ? clientSideAnalytics.getEventType() : null), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null)));
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((AbandonedCheckoutItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final AbandonedCheckoutItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM6778d;
        float fM48461s5;
        long jM47776nh;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1218045129);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1218045129, i14, -1, "com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer.Content (AbandonedCheckoutBlockComposer.kt:36)");
        }
        interfaceC3048a.mo12271u(-1141669828);
        if (block.getIsFnFVersion()) {
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(-1031925176);
                jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-1031840825);
                jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            modifierM6778d = C1882e.m6778d(companion, jM47776nh, null, 2, null);
        } else {
            modifierM6778d = Modifier.INSTANCE;
        }
        interfaceC3048a.mo12262r();
        Modifier modifierThen = modifierM6778d.then(modifier);
        if (block.getShouldAddBottomPadding()) {
            interfaceC3048a.mo12271u(-1141656044);
            fM48461s5 = C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(-1141655212);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        final Modifier modifierM7352o = C1998d1.m7352o(modifierThen, 0.0f, 0.0f, 0.0f, fM48461s5, 7, null);
        C83579g.m263434e(s73.f199654l, block.getIsFnFVersion(), C76975c.m241308e(-1318469112, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer.Content.1

            /* compiled from: AbandonedCheckoutBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ AbandonedCheckoutItem $block;
                final /* synthetic */ Modifier $finalModifier;
                final /* synthetic */ Modifier $modifier;
                final /* synthetic */ Function1<Object, Unit> $onAction;
                final /* synthetic */ AbandonedCheckoutBlockComposer this$0;

                public AnonymousClass1(AbandonedCheckoutItem abandonedCheckoutItem, Modifier modifier, Function1<Object, Unit> function1, Modifier modifier2, AbandonedCheckoutBlockComposer abandonedCheckoutBlockComposer) {
                    this.$block = abandonedCheckoutItem;
                    this.$finalModifier = modifier;
                    this.$onAction = function1;
                    this.$modifier = modifier2;
                    this.this$0 = abandonedCheckoutBlockComposer;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String resource, ClientSideAnalytics clientSideAnalytics) {
                    Intrinsics.checkNotNullParameter(resource, "resource");
                    Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
                    function1.invoke(new DeepLinkAction(resource, new SDUIAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(clientSideAnalytics.getEventType()), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null)));
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(Function1 function1) {
                    function1.invoke(CloseAbandonedCheckoutAction.INSTANCE);
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$5$lambda$4(AbandonedCheckoutBlockComposer abandonedCheckoutBlockComposer, Function1 function1, AbstractC74871b it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    abandonedCheckoutBlockComposer.handleAction(it, function1);
                    return Unit.f159932a;
                }

                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                    String str;
                    if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-1051049552, i14, -1, "com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer.Content.<anonymous>.<anonymous> (AbandonedCheckoutBlockComposer.kt:57)");
                    }
                    if (this.$block.getSupportedFeatures() == null) {
                        interfaceC3048a.mo12271u(-1496567836);
                        HomeCard card = this.$block.getCard();
                        String heading = this.$block.getHeading();
                        str = heading != null ? heading : "";
                        boolean isFnFVersion = this.$block.getIsFnFVersion();
                        String str2 = str;
                        Modifier modifier = this.$finalModifier;
                        interfaceC3048a.mo12271u(-186816732);
                        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                        final Function1<Object, Unit> function1 = this.$onAction;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function2() { // from class: com.expedia.bookings.androidcommon.composer.a
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return AbandonedCheckoutBlockComposer.C100891.AnonymousClass1.invoke$lambda$1$lambda$0(function1, (String) obj, (ClientSideAnalytics) obj2);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function2 function2 = (Function2) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-186797401);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction);
                        final Function1<Object, Unit> function12 = this.$onAction;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.b
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return AbandonedCheckoutBlockComposer.C100891.AnonymousClass1.invoke$lambda$3$lambda$2(function12);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C74889k.m235218c(card, str2, modifier, isFnFVersion, function2, (Function0) objMo12199O2, interfaceC3048a, 0, 0);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1495536683);
                        HomeCard card2 = this.$block.getCard();
                        String heading2 = this.$block.getHeading();
                        str = heading2 != null ? heading2 : "";
                        String abandonedCheckoutId = this.$block.getAbandonedCheckoutId();
                        AbandonedCheckoutPriceDetailsQuery.AbandonedCheckoutPriceDetails abandonedCheckoutPriceDetails = this.$block.getAbandonedCheckoutPriceDetails();
                        boolean isErrorState = this.$block.getIsErrorState();
                        EnumC74869a supportedFeatures = this.$block.getSupportedFeatures();
                        PrepareCheckoutState prepareCheckoutState = this.$block.getPrepareCheckoutState();
                        Modifier modifier2 = this.$modifier;
                        interfaceC3048a.mo12271u(-186772365);
                        boolean zMo12268t3 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
                        final AbandonedCheckoutBlockComposer abandonedCheckoutBlockComposer = this.this$0;
                        final Function1<Object, Unit> function13 = this.$onAction;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.c
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AbandonedCheckoutBlockComposer.C100891.AnonymousClass1.invoke$lambda$5$lambda$4(abandonedCheckoutBlockComposer, function13, (AbstractC74871b) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a.mo12262r();
                        C74884h0.m235166M(modifier2, card2, str, abandonedCheckoutId, isErrorState, abandonedCheckoutPriceDetails, supportedFeatures, prepareCheckoutState, (Function1) objMo12199O3, interfaceC3048a, PrepareCheckoutState.f302777c << 21, 0);
                        interfaceC3048a.mo12262r();
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1318469112, i15, -1, "com.expedia.bookings.androidcommon.composer.AbandonedCheckoutBlockComposer.Content.<anonymous> (AbandonedCheckoutBlockComposer.kt:56)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(-1051049552, true, new AnonymousClass1(block, modifierM7352o, onAction, modifier, this), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 390);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
