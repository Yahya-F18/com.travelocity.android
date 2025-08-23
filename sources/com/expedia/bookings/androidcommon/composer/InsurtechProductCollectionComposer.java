package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5629u0;
import com.expedia.bookings.androidcommon.action.InsurtechPostPurchaseAction;
import com.expedia.bookings.androidcommon.action.InsurtechPostPurchaseCardInteraction;
import com.expedia.bookings.androidcommon.composer.InsurtechProductCollectionComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.InsuranceProductCollectionCarousel;
import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalyticsKt;
import com.expedia.bookings.data.sdui.SDUIClickstreamAnalytics;
import hz2.C33416e;
import java.util.List;
import java.util.Map;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import kotlin.C53493s2;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qa2.C62167p;

/* compiled from: InsurtechProductCollectionComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/InsurtechProductCollectionComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/InsuranceProductCollectionCarousel;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class InsurtechProductCollectionComposer extends AbstractBlockComposer<InsuranceProductCollectionCarousel> {
    public static final int $stable = 0;

    /* compiled from: InsurtechProductCollectionComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.composer.InsurtechProductCollectionComposer$Content$1 */
    public static final class C100971 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ InsuranceProductCollectionCarousel $block;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C100971(InsuranceProductCollectionCarousel insuranceProductCollectionCarousel, Modifier modifier, Function1<Object, Unit> function1) {
            this.$block = insuranceProductCollectionCarousel;
            this.$modifier = modifier;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            HttpURI httpURI = it.getResource().getUri().getHttpURI();
            String value = httpURI != null ? httpURI.getValue() : null;
            ClientSideAnalytics clientSideAnalytics = it.getAnalytics().getClientSideAnalytics();
            if (value != null) {
                function1.invoke(new InsurtechPostPurchaseAction(new InsurtechPostPurchaseCardInteraction.OnCardClick(value, new SDUIAnalytics(clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), SDUIAnalyticsKt.toSDUIEventType(clientSideAnalytics.getEventType()), (String) null, (List) null, (SDUIClickstreamAnalytics) null, 56, (DefaultConstructorMarker) null))));
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-293717491, i14, -1, "com.expedia.bookings.androidcommon.composer.InsurtechProductCollectionComposer.Content.<anonymous> (InsurtechProductCollectionComposer.kt:26)");
            }
            InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(C5629u0.m25784a(this.$block.getState().getValue()), null, interfaceC3048a, 0, 1);
            Modifier modifier = this.$modifier;
            interfaceC3048a.mo12271u(-451541695);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<Object, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return InsurtechProductCollectionComposer.C100971.invoke$lambda$2$lambda$1(function1, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C62167p.m193673s(interfaceC53426d3M167615b, modifier, (Function1) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((InsuranceProductCollectionCarousel) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull InsuranceProductCollectionCarousel block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(407982181);
        if (C3049b.m12463J()) {
            C3049b.m12472S(407982181, i14, -1, "com.expedia.bookings.androidcommon.composer.InsurtechProductCollectionComposer.Content (InsurtechProductCollectionComposer.kt:24)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(-293717491, true, new C100971(block, modifier, onAction), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
