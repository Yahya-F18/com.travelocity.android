package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.DestinationRecommendationItem;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import m02.C45819v2;
import md0.DiscoveryPersonalizedModuleListContextInput;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p02.InterfaceC59147a;
import p396l2.C42759h;
import p658v0.C76975c;
import wt2.C80866a;
import zz1.DiscoveryCardsProperties;

/* compiled from: DestinationRecommendationsBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/DestinationRecommendationsBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationRecommendationItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/DestinationRecommendationItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DestinationRecommendationsBlockComposer extends AbstractBlockComposer<DestinationRecommendationItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((DestinationRecommendationItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final DestinationRecommendationItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-701873296);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-701873296, i14, -1, "com.expedia.bookings.androidcommon.composer.DestinationRecommendationsBlockComposer.Content (DestinationRecommendationsBlockComposer.kt:26)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(-1286266168, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.DestinationRecommendationsBlockComposer.Content.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1286266168, i15, -1, "com.expedia.bookings.androidcommon.composer.DestinationRecommendationsBlockComposer.Content.<anonymous> (DestinationRecommendationsBlockComposer.kt:28)");
                }
                nh0 cardContentSize = block.getCardContentSize();
                DiscoveryPersonalizedModuleListContextInput personalizedContext = block.getPersonalizedContext();
                Modifier modifier2 = modifier;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifier2, 0.0f, c18518c.m48144E5(interfaceC3048a2, i16), 0.0f, 0.0f, 13, null);
                DiscoveryModuleProperties discoveryModuleProperties = new DiscoveryModuleProperties(null, null, null, false, null, C42759h.m134760k(c18518c.m48144E5(interfaceC3048a2, i16)), InterfaceC59147a.c.f235202a, 31, null);
                Object[] objArr = 0 == true ? 1 : 0;
                Object[] objArr2 = 0 == true ? 1 : 0;
                C45819v2.m144341b(cardContentSize, null, personalizedContext, null, null, null, null, null, false, null, null, null, modifierM7352o, C80866a.f334067a, new DiscoveryCardsProperties(nh0.f196374h, objArr, null, objArr2, null, false, null, false, null, false, null, InterfaceC3070c.INSTANCE.m12808k(), null, false, 14334, null), discoveryModuleProperties, interfaceC3048a2, 0, (C80866a.f334068b << 9) | (DiscoveryCardsProperties.f368057o << 12) | (DiscoveryModuleProperties.f235206h << 15), 4090);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
