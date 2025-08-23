package com.expedia.p125lx.searchresults.map;

import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.p125lx.common.LXHelperSource;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import sb3.EnumC68177b;
import sb3.EnumC68178c;

/* compiled from: ActivityMapDetailComponent.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class ActivityMapDetailComponentKt$ActivityCard$2$1$3 implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {
    final /* synthetic */ ActivityItem $activity;
    final /* synthetic */ String $approvedReviewCount;
    final /* synthetic */ String $buttonAccessibilityLabel;
    final /* synthetic */ LXHelperSource $lxHelperSource;
    final /* synthetic */ Function1<ActivityItem, Unit> $onActivityClick;

    /* JADX WARN: Multi-variable type inference failed */
    public ActivityMapDetailComponentKt$ActivityCard$2$1$3(ActivityItem activityItem, String str, String str2, Function1<? super ActivityItem, Unit> function1, LXHelperSource lXHelperSource) {
        this.$activity = activityItem;
        this.$approvedReviewCount = str;
        this.$buttonAccessibilityLabel = str2;
        this.$onActivityClick = function1;
        this.$lxHelperSource = lXHelperSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$1$lambda$0(ActivityItem activityItem, String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, CollectionsKt.m123302E0(C41063f.m123530q(activityItem.getDetailSection().getTitle(), activityItem.getPriceSection().getLockupPrice(), activityItem.getPriceSection().getTicketType(), str, str2), ". ", null, null, 0, null, null, 62, null));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit invoke$lambda$3$lambda$2(Function1 function1, ActivityItem activityItem) {
        function1.invoke(activityItem);
        return Unit.f159932a;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
        invoke(interfaceC1813g, interfaceC3048a, num.intValue());
        return Unit.f159932a;
    }

    public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        if (C3049b.m12463J()) {
            C3049b.m12472S(545060735, i14, -1, "com.expedia.lx.searchresults.map.ActivityCard.<anonymous>.<anonymous>.<anonymous> (ActivityMapDetailComponent.kt:83)");
        }
        Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7555a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), EnumC2048t0.Min), "ActivityCard");
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48215N4(interfaceC3048a, i15), c18518c.m48183J4(interfaceC3048a, i15), c18518c.m48215N4(interfaceC3048a, i15), 0.0f, 8, null);
        interfaceC3048a.mo12271u(712831659);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$activity) | interfaceC3048a.mo12268t(this.$approvedReviewCount) | interfaceC3048a.mo12268t(this.$buttonAccessibilityLabel);
        final ActivityItem activityItem = this.$activity;
        final String str = this.$approvedReviewCount;
        final String str2 = this.$buttonAccessibilityLabel;
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.lx.searchresults.map.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ActivityMapDetailComponentKt$ActivityCard$2$1$3.invoke$lambda$1$lambda$0(activityItem, str, str2, (InterfaceC77038w) obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Modifier modifierM241495c = C77028m.m241495c(modifierM7352o, (Function1) objMo12199O);
        EnumC68178c enumC68178c = EnumC68178c.f272728e;
        EnumC68177b enumC68177b = EnumC68177b.f272713e;
        interfaceC3048a.mo12271u(712851846);
        boolean zMo12268t = interfaceC3048a.mo12268t(this.$onActivityClick) | interfaceC3048a.mo12203Q(this.$activity);
        final Function1<ActivityItem, Unit> function1 = this.$onActivityClick;
        final ActivityItem activityItem2 = this.$activity;
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.lx.searchresults.map.p
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ActivityMapDetailComponentKt$ActivityCard$2$1$3.invoke$lambda$3$lambda$2(function1, activityItem2);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        final ActivityItem activityItem3 = this.$activity;
        final LXHelperSource lXHelperSource = this.$lxHelperSource;
        C18436j.m46020j(false, modifierM241495c, (Function0) objMo12199O2, enumC68177b, enumC68178c, false, false, false, null, null, C76975c.m241308e(-309637635, true, new Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.lx.searchresults.map.ActivityMapDetailComponentKt$ActivityCard$2$1$3.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC2006f1, interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a2, int i16) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i16 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-309637635, i16, -1, "com.expedia.lx.searchresults.map.ActivityCard.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityMapDetailComponent.kt:107)");
                }
                ActivityMapDetailComponentKt.ActivityCardContent(activityItem3, lXHelperSource, interfaceC3048a2, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 27654, 6, 992);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
    }
}
