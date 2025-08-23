package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import c02.EnumC7309j;
import c02.GuestRatingBadgeConfig;
import com.expedia.bookings.androidcommon.action.CollectionsAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexAttemptAction;
import com.expedia.bookings.androidcommon.action.TemplateComponentAdaptexSuccessAction;
import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import com.expedia.bookings.androidcommon.util.ScreenSizeBorderRatioByPage;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import m02.InterfaceC45772k;
import md0.nh0;
import p02.DiscoveryModuleProperties;
import p02.InterfaceC59147a;
import p396l2.C42759h;
import qc3.EnumC62199a;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import zz1.DiscoveryCardsProperties;

/* compiled from: DiscoveryCollectionCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u001b\u0010\u0003\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0002\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a5\u0010\u0010\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0014\u001a\u00020\f2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0003¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;", "style", "withStyle", "(Landroidx/compose/ui/Modifier;Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;)Landroidx/compose/ui/Modifier;", "Lm02/k;", "convertStyle", "(Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem$CollectionCarouselItemStyle;Landroidx/compose/runtime/a;I)Lm02/k;", "Lc02/s;", "action", "Lkotlin/Function1;", "", "", "onAction", "", "templateComponentId", "onDiscoveryAction", "(Lc02/s;Lkotlin/jvm/functions/Function1;Ljava/lang/String;)V", "", "success", "onLoaded", "(Lkotlin/jvm/functions/Function1;ZLjava/lang/String;)V", "AndroidCommon_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DiscoveryCollectionCarouselBlockComposerKt {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    @NoTestCoverageGenerated
    public static final InterfaceC45772k convertStyle(DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle collectionCarouselItemStyle, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC45772k bVar;
        interfaceC3048a.mo12271u(-66153023);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-66153023, i14, -1, "com.expedia.bookings.androidcommon.composer.convertStyle (DiscoveryCollectionCarouselBlockComposer.kt:81)");
        }
        if (collectionCarouselItemStyle instanceof DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery) {
            InterfaceC59147a.a aVar = InterfaceC59147a.a.f235200a;
            ScreenSizeBorderRatioByPage screenSizeBorderRatioByPage = ScreenSizeBorderRatioByPage.HOME;
            EnumC68178c enumC68178c = null;
            EnumC7309j enumC7309j = null;
            boolean z14 = false;
            boolean z15 = false;
            boolean z16 = false;
            InterfaceC3070c.b bVar2 = null;
            boolean z17 = false;
            Object[] objArr = 0 == true ? 1 : 0;
            Object[] objArr2 = 0 == true ? 1 : 0;
            bVar = new InterfaceC45772k.DISCOVERY(new DiscoveryCardsProperties(nh0.f196374h, EnumC68177b.f272713e, enumC68178c, enumC7309j, EnumC62199a.f247568e, z14, screenSizeBorderRatioByPage.getBorderRatio(), z15, objArr2, z16, new GuestRatingBadgeConfig(null, null, true, 3, null), bVar2, objArr, z17, 15276, null), new DiscoveryModuleProperties(null, null, null, false, screenSizeBorderRatioByPage.getBorderRatio(), C42759h.m134760k(C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b)), aVar, 15, null));
        } else {
            if (!(collectionCarouselItemStyle instanceof DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero)) {
                throw new NoWhenBranchMatchedException();
            }
            bVar = new InterfaceC45772k.HERO(((DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero) collectionCarouselItemStyle).getHeroCarouselProperties());
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return bVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NoTestCoverageGenerated
    public static final void onDiscoveryAction(AbstractC7318s abstractC7318s, Function1<Object, Unit> function1, String str) {
        function1.invoke(new CollectionsAction(abstractC7318s));
        if (str != null) {
            if ((abstractC7318s instanceof AbstractC7318s.j) || (abstractC7318s instanceof AbstractC7318s.i)) {
                function1.invoke(new TemplateComponentAdaptexSuccessAction(str));
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @NoTestCoverageGenerated
    public static final void onLoaded(Function1<Object, Unit> function1, boolean z14, String str) {
        if (str != null) {
            function1.invoke(new TemplateComponentAdaptexAttemptAction(str, z14));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Modifier withStyle(Modifier modifier, final DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle collectionCarouselItemStyle) {
        return C3093f.m12880c(modifier, null, new Function3<Modifier, InterfaceC3048a, Integer, Modifier>() { // from class: com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposerKt.withStyle.1
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier2, InterfaceC3048a interfaceC3048a, Integer num) {
                return invoke(modifier2, interfaceC3048a, num.intValue());
            }

            public final Modifier invoke(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(composed, "$this$composed");
                interfaceC3048a.mo12271u(-1226175129);
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1226175129, i14, -1, "com.expedia.bookings.androidcommon.composer.withStyle.<anonymous> (DiscoveryCollectionCarouselBlockComposer.kt:71)");
                }
                DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle collectionCarouselItemStyle2 = collectionCarouselItemStyle;
                if (!(collectionCarouselItemStyle2 instanceof DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Discovery)) {
                    if (!(collectionCarouselItemStyle2 instanceof DiscoveryCollectionCarouselItem.CollectionCarouselItemStyle.Hero)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    composed = C1998d1.m7350m(composed, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                interfaceC3048a.mo12262r();
                return composed;
            }
        }, 1, null);
    }
}
