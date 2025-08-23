package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.PickUpWhereYouLeftOffHeaderItem;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import md0.s73;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import xp1.C83579g;

/* compiled from: PickUpWhereYouLeftOffHeaderBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0017¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/PickUpWhereYouLeftOffHeaderBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/PickUpWhereYouLeftOffHeaderItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PickUpWhereYouLeftOffHeaderBlockComposer extends AbstractBlockComposer<PickUpWhereYouLeftOffHeaderItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((PickUpWhereYouLeftOffHeaderItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final PickUpWhereYouLeftOffHeaderItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1517532148);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1517532148, i14, -1, "com.expedia.bookings.androidcommon.composer.PickUpWhereYouLeftOffHeaderBlockComposer.Content (PickUpWhereYouLeftOffHeaderBlockComposer.kt:28)");
        }
        C83579g.m263434e(block.getLob(), block.getLob() != s73.f199656n, C76975c.m241308e(2083843869, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.PickUpWhereYouLeftOffHeaderBlockComposer.Content.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                invoke(interfaceC3048a2, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                long jM47776nh;
                if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                    interfaceC3048a2.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(2083843869, i15, -1, "com.expedia.bookings.androidcommon.composer.PickUpWhereYouLeftOffHeaderBlockComposer.Content.<anonymous> (PickUpWhereYouLeftOffHeaderBlockComposer.kt:33)");
                }
                if (block.getShouldDisplay()) {
                    Modifier.Companion companion = Modifier.INSTANCE;
                    if (C2654u.m10476a(interfaceC3048a2, 0)) {
                        interfaceC3048a2.mo12271u(732153784);
                        jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a2, C18516a.f60311b);
                        interfaceC3048a2.mo12262r();
                    } else {
                        interfaceC3048a2.mo12271u(732261943);
                        jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a2, C18516a.f60311b);
                        interfaceC3048a2.mo12262r();
                    }
                    C18400a1.m45685a(C1998d1.m7352o(C1882e.m6778d(companion, jM47776nh, null, 2, null), 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a2, C18518c.f60318b), 0.0f, 0.0f, 13, null).then(modifier), new EGDSTypographyAttributes(C71330i.m223057b(C10001R.string.fnf_puwylo_header, interfaceC3048a2, 0), null, false, null, null, 0, 62, null), AbstractC52077e.m.f208271b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.m.f208280k << 6), 0);
                }
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 384);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
