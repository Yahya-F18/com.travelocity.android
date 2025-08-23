package com.expedia.bookings.androidcommon.merch;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.MerchAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import im1.C34934j;
import im1.InterfaceC34928d;
import im1.MerchTileVO;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: MerchCampaignsBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u0006\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlock;", "<init>", "()V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/bookings/androidcommon/merch/MerchCampaignsBlock;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MerchCampaignsBlockComposer extends AbstractLazyBlockComposer<MerchCampaignsBlock> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object block$lambda$0(MerchItem it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (MerchCampaignsBlock) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final MerchCampaignsBlock block, Object obj, @NotNull final Function1<Object, Unit> onAction) {
        InterfaceC2252x interfaceC2252x2;
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        String title = block.getTitle();
        if (title == null || StringsKt.m130339n0(title)) {
            interfaceC2252x2 = interfaceC2252x;
        } else {
            interfaceC2252x2 = interfaceC2252x;
            InterfaceC2252x.m8447f(interfaceC2252x2, block.getId(), null, C76975c.m241306c(1244008297, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer.block.1
                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                    invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(item, "$this$item");
                    if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1244008297, i14, -1, "com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer.block.<anonymous> (MerchCampaignsBlockComposer.kt:25)");
                    }
                    String title2 = block.getTitle();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    C2711a4.m10603b(title2, C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48493w5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 8, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C21574e.f74567a.m63401c(interfaceC3048a, C21574e.f74568b).getH3(), interfaceC3048a, 0, 0, 65532);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 2, null);
        }
        final List<MerchItem> tiles = block.getTiles();
        final Function1 function1 = new Function1() { // from class: com.expedia.bookings.androidcommon.merch.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return MerchCampaignsBlockComposer.block$lambda$0((MerchItem) obj2);
            }
        };
        final MerchCampaignsBlockComposer$block$$inlined$items$default$1 merchCampaignsBlockComposer$block$$inlined$items$default$1 = new Function1() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer$block$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(MerchItem merchItem) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                return invoke((MerchItem) obj2);
            }
        };
        interfaceC2252x2.mo7967j(tiles.size(), new Function1<Integer, Object>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer$block$$inlined$items$default$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            @NotNull
            public final Object invoke(int i14) {
                return function1.invoke(tiles.get(i14));
            }
        }, new Function1<Integer, Object>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer$block$$inlined$items$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i14) {
                return merchCampaignsBlockComposer$block$$inlined$items$default$1.invoke(tiles.get(i14));
            }
        }, C76975c.m241306c(-632812321, true, new Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer$block$$inlined$items$default$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
                return Unit.f159932a;
            }

            public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                int i16;
                if ((i15 & 6) == 0) {
                    i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
                } else {
                    i16 = i15;
                }
                if ((i15 & 48) == 0) {
                    i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                }
                if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
                }
                final MerchItem merchItem = (MerchItem) tiles.get(i14);
                interfaceC3048a.mo12271u(-146038192);
                MerchTileVO tile = merchItem.getTile();
                interfaceC3048a.mo12271u(549480730);
                boolean zMo12268t = interfaceC3048a.mo12268t(merchItem) | interfaceC3048a.mo12268t(onAction);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final Function1 function12 = onAction;
                    objMo12199O = new Function0<Unit>() { // from class: com.expedia.bookings.androidcommon.merch.MerchCampaignsBlockComposer$block$3$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f159932a;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            InterfaceC34928d action = merchItem.getTile().getAction();
                            if (action != null) {
                                function12.invoke(new MerchAction(action, false));
                            }
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C34934j.m104448i(tile, (Function0) objMo12199O, C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i17), c18518c.m48120B5(interfaceC3048a, i17), c18518c.m48144E5(interfaceC3048a, i17), 0.0f, 8, null), null, Integer.valueOf(C10001R.drawable.bg_itin_placeholder_cloud), interfaceC3048a, 0, 8);
                interfaceC3048a.mo12262r();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
