package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorActionFactory;
import com.expedia.bookings.androidcommon.searchentry.ProductSelectorMapper;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.search.p140ui.blockcomposer.LobSelectorBlockComposer;
import com.expedia.search.p141vo.LobSelectorBlock;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import dq2.C22978l;
import dq2.ProductSelectorGridList;
import kotlin.AbstractC88164e;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C90464g;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ld3.GridContext;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s10.ProductSelectorQuery;

/* compiled from: LobSelectorBlockComposer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ9\u0010\n\u001a\u00020\u000e*\u00020\t2\u0006\u0010\n\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u000e0\rH\u0014¢\u0006\u0004\b\n\u0010\u0010R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0011R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/LobSelectorBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/search/vo/LobSelectorBlock;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "actionFactory", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;", "productSelectorMapper", "<init>", "(Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;)V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/search/vo/LobSelectorBlock;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorActionFactory;", "Lcom/expedia/bookings/androidcommon/searchentry/ProductSelectorMapper;", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class LobSelectorBlockComposer extends AbstractLazyBlockComposer<LobSelectorBlock> {
    public static final int $stable = 8;

    @NotNull
    private final ProductSelectorActionFactory actionFactory;

    @NotNull
    private final ProductSelectorMapper productSelectorMapper;

    public LobSelectorBlockComposer(@NotNull ProductSelectorActionFactory actionFactory, @NotNull ProductSelectorMapper productSelectorMapper) {
        Intrinsics.checkNotNullParameter(actionFactory, "actionFactory");
        Intrinsics.checkNotNullParameter(productSelectorMapper, "productSelectorMapper");
        this.actionFactory = actionFactory;
        this.productSelectorMapper = productSelectorMapper;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (LobSelectorBlock) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final LobSelectorBlock block, Object obj, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(395753134, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer.block.1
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
                    C3049b.m12472S(395753134, i14, -1, "com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer.block.<anonymous> (LobSelectorBlockComposer.kt:33)");
                }
                if (!(block instanceof LobSelectorBlock.LobSelectorBlockData)) {
                    throw new NoWhenBranchMatchedException();
                }
                C53504v1<GridContext> c53504v1M167645d = C21585p.m63428i().m167645d(new GridContext(3, 0, 0.0f, C18518c.f60317a.m48231P4(interfaceC3048a, C18518c.f60318b), 6, null));
                final LobSelectorBlockComposer lobSelectorBlockComposer = this;
                final LobSelectorBlock lobSelectorBlock = block;
                final Function1<Object, Unit> function1 = onAction;
                C53482q.m167585a(c53504v1M167645d, C76975c.m241308e(-1612948250, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer.block.1.1

                    /* compiled from: LobSelectorBlockComposer.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer$block$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C895651 implements Function3<AbstractC88164e, InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ LobSelectorBlock $block;
                        final /* synthetic */ Function1<Object, Unit> $onAction;
                        final /* synthetic */ LobSelectorBlockComposer this$0;

                        public C895651(LobSelectorBlockComposer lobSelectorBlockComposer, LobSelectorBlock lobSelectorBlock, Function1<Object, Unit> function1) {
                            this.this$0 = lobSelectorBlockComposer;
                            this.$block = lobSelectorBlock;
                            this.$onAction = function1;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(Function1 function1, LobSelectorBlockComposer lobSelectorBlockComposer, s73 it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            function1.invoke(lobSelectorBlockComposer.actionFactory.lobAction(it));
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(AbstractC88164e abstractC88164e, InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(abstractC88164e, interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(AbstractC88164e result, InterfaceC3048a interfaceC3048a, int i14) {
                            int i15;
                            Intrinsics.checkNotNullParameter(result, "result");
                            if ((i14 & 6) == 0) {
                                i15 = i14 | ((i14 & 8) == 0 ? interfaceC3048a.mo12268t(result) : interfaceC3048a.mo12203Q(result) ? 4 : 2);
                            } else {
                                i15 = i14;
                            }
                            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(1973595811, i15, -1, "com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer.block.<anonymous>.<anonymous>.<anonymous> (LobSelectorBlockComposer.kt:43)");
                            }
                            ProductSelectorQuery.ProductSelector data = result.getData();
                            ProductSelectorGridList productSelectorGridListMapToGridList = data != null ? this.this$0.productSelectorMapper.mapToGridList(data, true) : null;
                            LobSelectorBlock lobSelectorBlock = this.$block;
                            final Function1<Object, Unit> function1 = this.$onAction;
                            final LobSelectorBlockComposer lobSelectorBlockComposer = this.this$0;
                            Modifier.Companion companion = Modifier.INSTANCE;
                            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                            if (interfaceC3048a.mo12178E() == null) {
                                C53447i.m167447c();
                            }
                            interfaceC3048a.mo12250n();
                            if (interfaceC3048a.mo12169B()) {
                                interfaceC3048a.mo12213V(function0M14357a);
                            } else {
                                interfaceC3048a.mo12241j();
                            }
                            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                            }
                            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                            C2044s c2044s = C2044s.f10280a;
                            Modifier modifierM7350m = C1998d1.m7350m(companion, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                            if (result instanceof AbstractC88164e.b) {
                                productSelectorGridListMapToGridList = new ProductSelectorGridList(null);
                            } else if (productSelectorGridListMapToGridList == null) {
                                productSelectorGridListMapToGridList = ((LobSelectorBlock.LobSelectorBlockData) lobSelectorBlock).getProductSelectorGridList();
                            }
                            interfaceC3048a.mo12271u(-1820394289);
                            boolean zMo12268t = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(lobSelectorBlockComposer);
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.search.ui.blockcomposer.l
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return LobSelectorBlockComposer.C178421.AnonymousClass1.C895651.invoke$lambda$3$lambda$2$lambda$1(function1, lobSelectorBlockComposer, (s73) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C22978l.m67316e(modifierM7350m, productSelectorGridListMapToGridList, (Function1) objMo12199O, interfaceC3048a, 0);
                            interfaceC3048a.mo12244l();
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
                            C3049b.m12472S(-1612948250, i15, -1, "com.expedia.search.ui.blockcomposer.LobSelectorBlockComposer.block.<anonymous>.<anonymous> (LobSelectorBlockComposer.kt:41)");
                        }
                        C90464g.m277437b(C76975c.m241308e(1973595811, true, new C895651(lobSelectorBlockComposer, lobSelectorBlock, function1), interfaceC3048a2, 54), null, null, interfaceC3048a2, 6, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 2, null);
    }
}
