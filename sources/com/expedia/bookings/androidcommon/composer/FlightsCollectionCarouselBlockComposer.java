package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.CollectionTabCarouselUIConfiguration;
import com.expedia.bookings.androidcommon.action.FlightsCollectionCarouselAction;
import com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.FlightsCollectionCarouselItem;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45803r2;
import m02.InterfaceC45785n0;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.s73;
import n02.InterfaceC53526a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xp1.C83579g;

/* compiled from: FlightsCollectionCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/FlightsCollectionCarouselBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/FlightsCollectionCarouselItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/FlightsCollectionCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FlightsCollectionCarouselBlockComposer extends AbstractBlockComposer<FlightsCollectionCarouselItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((FlightsCollectionCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final FlightsCollectionCarouselItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(290807820);
        if (C3049b.m12463J()) {
            C3049b.m12472S(290807820, i14, -1, "com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer.Content (FlightsCollectionCarouselBlockComposer.kt:26)");
        }
        C83579g.m263434e(s73.f199653k, block.isFnFVersion(), C76975c.m241308e(800449501, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer.Content.1

            /* compiled from: FlightsCollectionCarouselBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ FlightsCollectionCarouselItem $block;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(FlightsCollectionCarouselItem flightsCollectionCarouselItem, Function1<Object, Unit> function1) {
                    this.$block = flightsCollectionCarouselItem;
                    this.$onAction = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, InterfaceC53526a it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    function1.invoke(new FlightsCollectionCarouselAction.Analytics(it));
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(Function1 function1, InterfaceC45785n0 it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    function1.invoke(new FlightsCollectionCarouselAction.Interaction(it));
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
                        C3049b.m12472S(629926789, i14, -1, "com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer.Content.<anonymous>.<anonymous> (FlightsCollectionCarouselBlockComposer.kt:32)");
                    }
                    String collectionId = this.$block.getCollectionId();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0.a aVarM146517a = companion.m146517a();
                    CollectionPaginationContextInput collectionPaginationContextInput = new CollectionPaginationContextInput(null, null, null, 7, null);
                    AbstractC46506w0.Present presentM146518b = companion.m146518b(Integer.valueOf(this.$block.getCollectionGroupsPageSize()));
                    AbstractC46506w0.Present presentM146518b2 = companion.m146518b(Integer.valueOf(this.$block.getCollectionItemsPerGroupPageSize()));
                    Boolean bool = Boolean.TRUE;
                    AbstractC46506w0.Present presentM146518b3 = companion.m146518b(bool);
                    AbstractC46506w0.Present presentM146518b4 = companion.m146518b(bool);
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    Modifier modifierM7352o = C1998d1.m7352o(companion2, 0.0f, c18518c.m48247R4(interfaceC3048a, i15), 0.0f, 0.0f, 13, null);
                    CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfigurationM26337a = CollectionTabCarouselUIConfiguration.INSTANCE.m26337a(c18518c.m48247R4(interfaceC3048a, i15), null, c18518c.m48144E5(interfaceC3048a, i15), false, interfaceC3048a, 24576, 10);
                    interfaceC3048a.mo12271u(1138116413);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FlightsCollectionCarouselBlockComposer.C100961.AnonymousClass1.invoke$lambda$1$lambda$0(function1, (InterfaceC53526a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function12 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1138119563);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function13 = this.$onAction;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.o
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return FlightsCollectionCarouselBlockComposer.C100961.AnonymousClass1.invoke$lambda$3$lambda$2(function13, (InterfaceC45785n0) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C45803r2.m144285b(null, collectionId, collectionPaginationContextInput, aVarM146517a, presentM146518b, presentM146518b2, null, presentM146518b4, presentM146518b3, null, null, null, null, null, false, null, null, null, modifierM7352o, collectionTabCarouselUIConfigurationM26337a, function12, (Function1) objMo12199O2, interfaceC3048a, 0, CollectionTabCarouselUIConfiguration.f30796f << 27, 0, 261697);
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
                    C3049b.m12472S(800449501, i15, -1, "com.expedia.bookings.androidcommon.composer.FlightsCollectionCarouselBlockComposer.Content.<anonymous> (FlightsCollectionCarouselBlockComposer.kt:31)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(629926789, true, new AnonymousClass1(block, onAction), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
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
