package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.Action;
import com.expedia.bookings.apollographql.type.UILinkTarget;
import com.expedia.search.p140ui.blockcomposer.DealsEntryBlockComposer;
import com.expedia.search.p141vo.DealsEntryPointItem;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import vw1.C78476g;
import vw1.DealsEntryCardData;

/* compiled from: DealsEntryBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u0006\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/DealsEntryBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/search/vo/DealsEntryPointItem;", "<init>", "()V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/search/vo/DealsEntryPointItem;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class DealsEntryBlockComposer extends AbstractLazyBlockComposer<DealsEntryPointItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (DealsEntryPointItem) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final DealsEntryPointItem block, Object obj, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(499151667, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.DealsEntryBlockComposer.block.1

            /* compiled from: DealsEntryBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.search.ui.blockcomposer.DealsEntryBlockComposer$block$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ DealsEntryPointItem $block;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(DealsEntryPointItem dealsEntryPointItem, Function1<Object, Unit> function1) {
                    this.$block = dealsEntryPointItem;
                    this.$onAction = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    function1.invoke(new Action("", it, UILinkTarget.EXTERNAL.getRawValue(), null, ""));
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
                        C3049b.m12472S(162753243, i14, -1, "com.expedia.search.ui.blockcomposer.DealsEntryBlockComposer.block.<anonymous>.<anonymous> (DealsEntryBlockComposer.kt:24)");
                    }
                    DealsEntryCardData card = this.$block.getCard();
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null);
                    interfaceC3048a.mo12271u(37515399);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DealsEntryBlockComposer.C178391.AnonymousClass1.invoke$lambda$1$lambda$0(function1, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C78476g.m246366l(card, modifierM7352o, (Function1) objMo12199O, interfaceC3048a, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }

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
                    C3049b.m12472S(499151667, i14, -1, "com.expedia.search.ui.blockcomposer.DealsEntryBlockComposer.block.<anonymous> (DealsEntryBlockComposer.kt:23)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(162753243, true, new AnonymousClass1(block, onAction), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 2, null);
    }
}
