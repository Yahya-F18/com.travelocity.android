package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.androidcommon.action.DestinationRecommendationAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.RecentlyViewedPropertiesV2Item;
import com.expedia.bookings.androidcommon.util.ScreenSizeBorderRatioByPage;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import fo.DiscoveryRecentActivityModuleQuery;
import hz2.C33416e;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45828y1;
import md0.s73;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p02.DiscoveryModuleProperties;
import p02.InterfaceC59147a;
import p396l2.C42759h;
import p658v0.C76975c;
import uz2.AbstractC76863d;
import xp1.C83579g;
import zz1.DiscoveryCardsProperties;

/* compiled from: RecentlyViewedV2BlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0012²\u0006\u0018\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/RecentlyViewedV2BlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/RecentlyViewedPropertiesV2Item;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "rememberedOnAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class RecentlyViewedV2BlockComposer extends AbstractBlockComposer<RecentlyViewedPropertiesV2Item> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Object, Unit> Content$lambda$0(InterfaceC53426d3<? extends Function1<Object, Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((RecentlyViewedPropertiesV2Item) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final RecentlyViewedPropertiesV2Item block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM6778d;
        float fM48461s5;
        long jM47776nh;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1386713566);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1386713566, i14, -1, "com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer.Content (RecentlyViewedV2BlockComposer.kt:39)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(onAction, interfaceC3048a, (i14 >> 9) & 14);
        interfaceC3048a.mo12271u(-1522270821);
        int i15 = i14 & 14;
        boolean zMo12268t = (((i15 ^ 6) > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new RecentlyViewedV2BlockComposer$Content$1$1(block, interfaceC53426d3M167631r, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(block, (Function2) objMo12199O, interfaceC3048a, i15);
        interfaceC3048a.mo12271u(-1522254892);
        if (block.isFnFVersion()) {
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(54839728);
                jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(54924079);
                jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            modifierM6778d = C1882e.m6778d(companion, jM47776nh, null, 2, null);
        } else {
            modifierM6778d = Modifier.INSTANCE;
        }
        interfaceC3048a.mo12262r();
        Modifier modifierThen = modifierM6778d.then(modifier);
        if (block.isFnFVersion()) {
            interfaceC3048a.mo12271u(-1522240884);
            fM48461s5 = C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(-1522240052);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        final Modifier modifierM7352o = C1998d1.m7352o(modifierThen, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, fM48461s5, 5, null);
        C83579g.m263434e(s73.f199654l, block.isFnFVersion(), C76975c.m241308e(1899154925, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer.Content.2

            /* compiled from: RecentlyViewedV2BlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer$Content$2$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ RecentlyViewedPropertiesV2Item $block;
                final /* synthetic */ Modifier $finalModifier;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, Function1<Object, Unit> function1, Modifier modifier) {
                    this.$block = recentlyViewedPropertiesV2Item;
                    this.$onAction = function1;
                    this.$finalModifier = modifier;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$2$lambda$1(Function1 function1, RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item, AbstractC7318s action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    function1.invoke(new DestinationRecommendationAction(action));
                    String templateComponentId = recentlyViewedPropertiesV2Item.getTemplateComponentId();
                    if (templateComponentId != null && (action instanceof AbstractC7318s.j)) {
                        function1.invoke(new TemplateComponentAdaptexSuccessAction(templateComponentId));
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
                        C3049b.m12472S(1951064389, i14, -1, "com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer.Content.<anonymous>.<anonymous> (RecentlyViewedV2BlockComposer.kt:75)");
                    }
                    AbstractC76863d<DiscoveryRecentActivityModuleQuery.Data> data = this.$block.getData();
                    DiscoveryModuleProperties discoveryModuleProperties = new DiscoveryModuleProperties(this.$block.isFnFVersion() ? new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null) : new AbstractC52073a.e(EnumC52076d.f208149f, null, 0, null, 14, null), null, null, false, ScreenSizeBorderRatioByPage.HOME.getBorderRatio(), C42759h.m134760k(C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), InterfaceC59147a.a.f235200a, 14, null);
                    DiscoveryCardsProperties cardProperties = this.$block.getCardProperties();
                    interfaceC3048a.mo12271u(1669489766);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$block);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    final RecentlyViewedPropertiesV2Item recentlyViewedPropertiesV2Item = this.$block;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.f0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return RecentlyViewedV2BlockComposer.C101082.AnonymousClass1.invoke$lambda$2$lambda$1(function1, recentlyViewedPropertiesV2Item, (AbstractC7318s) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C45828y1.m144347d(data, cardProperties, (Function1) objMo12199O, this.$finalModifier, discoveryModuleProperties, null, interfaceC3048a, AbstractC76863d.f311893d | (DiscoveryCardsProperties.f368057o << 3) | (DiscoveryModuleProperties.f235206h << 12), 32);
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

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i16) {
                if ((i16 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1899154925, i16, -1, "com.expedia.bookings.androidcommon.composer.RecentlyViewedV2BlockComposer.Content.<anonymous> (RecentlyViewedV2BlockComposer.kt:74)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(1951064389, true, new AnonymousClass1(block, onAction, modifierM7352o), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
