package com.expedia.search.p140ui.blockcomposer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.AppAction;
import com.expedia.bookings.androidcommon.sharedui.ButtonListItem;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.bookings.data.DrawableResource;
import com.expedia.search.p140ui.blockcomposer.RecentSearchesBlockComposer;
import com.expedia.search.p141vo.RecentSearchItem;
import com.expedia.search.p141vo.RecentSearchSubsection;
import com.expedia.search.p141vo.RecentSearchViewState;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21574e;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import pq1.C60875j;

/* compiled from: RecentSearchesBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u0006\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/search/ui/blockcomposer/RecentSearchesBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/search/vo/RecentSearchViewState;", "<init>", "()V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/search/vo/RecentSearchViewState;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes6.dex */
public final class RecentSearchesBlockComposer extends AbstractLazyBlockComposer<RecentSearchViewState> {
    public static final int $stable = 0;

    /* compiled from: RecentSearchesBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer$block$4 */
    public static final class C178464 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ RecentSearchViewState $block;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C178464(RecentSearchViewState recentSearchViewState, Function1<Object, Unit> function1) {
            this.$block = recentSearchViewState;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(RecentSearchViewState recentSearchViewState, Function1 function1) {
            AppAction action;
            ButtonListItem button = ((RecentSearchViewState.Message) recentSearchViewState).getDisplayMessage().getButton();
            if (button != null && (action = button.getAction()) != null) {
                function1.invoke(action);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            float fM48493w5;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-875440734, i14, -1, "com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.<anonymous> (RecentSearchesBlockComposer.kt:102)");
            }
            String heading = ((RecentSearchViewState.Message) this.$block).getDisplayMessage().getHeading();
            String message = ((RecentSearchViewState.Message) this.$block).getDisplayMessage().getMessage();
            DrawableResource.ResIdHolder icon = ((RecentSearchViewState.Message) this.$block).getDisplayMessage().getIcon();
            int id4 = icon != null ? icon.getId() : C18515R.drawable.icon__search;
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            String heading2 = ((RecentSearchViewState.Message) this.$block).getHeading();
            if (heading2 == null || StringsKt.m130339n0(heading2)) {
                interfaceC3048a.mo12271u(380894568);
                fM48493w5 = C18518c.f60317a.m48493w5(interfaceC3048a, C18518c.f60318b);
            } else {
                interfaceC3048a.mo12271u(380895431);
                fM48493w5 = C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b);
            }
            interfaceC3048a.mo12262r();
            float f14 = fM48493w5;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, c18518c.m48128C5(interfaceC3048a, i15), f14, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null);
            ButtonListItem button = ((RecentSearchViewState.Message) this.$block).getDisplayMessage().getButton();
            String text = button != null ? button.getText() : null;
            interfaceC3048a.mo12271u(380904276);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
            final RecentSearchViewState recentSearchViewState = this.$block;
            final Function1<Object, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.search.ui.blockcomposer.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RecentSearchesBlockComposer.C178464.invoke$lambda$1$lambda$0(recentSearchViewState, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            RecentSearchDisplayMessageKt.RecentSearchDisplayMessage(heading, message, modifierM7352o, id4, text, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (RecentSearchViewState) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final RecentSearchViewState block, Object obj, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        final String heading = block.getHeading();
        if (heading != null && !StringsKt.m130339n0(heading)) {
            InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(-1955786009, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.1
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
                        C3049b.m12472S(-1955786009, i14, -1, "com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.<anonymous> (RecentSearchesBlockComposer.kt:29)");
                    }
                    String str = heading;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    C2711a4.m10603b(str, C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i15), c18518c.m48493w5(interfaceC3048a, i15), c18518c.m48128C5(interfaceC3048a, i15), 0.0f, 8, null), 0.0f, 1, null), 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, C21574e.f74567a.m63401c(interfaceC3048a, C21574e.f74568b).getH4(), interfaceC3048a, 0, 0, 65532);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }), 2, null);
        }
        if (block instanceof RecentSearchViewState.Items) {
            int i14 = 0;
            for (Object obj2 : ((RecentSearchViewState.Items) block).getSubsections()) {
                int i15 = i14 + 1;
                if (i14 < 0) {
                    C41063f.m123537x();
                }
                RecentSearchSubsection recentSearchSubsection = (RecentSearchSubsection) obj2;
                String heading2 = recentSearchSubsection.getHeading();
                if (heading2 != null && !StringsKt.m130339n0(heading2)) {
                    InterfaceC2252x.m8447f(interfaceC2252x, recentSearchSubsection.getId(), null, C76975c.m241306c(-1969876768, true, new RecentSearchesBlockComposer$block$2$1(i14, recentSearchSubsection)), 2, null);
                }
                for (RecentSearchItem recentSearchItem : recentSearchSubsection.getItems()) {
                    InterfaceC2252x.m8447f(interfaceC2252x, recentSearchItem.getId(), null, C76975c.m241306c(1097355001, true, new RecentSearchesBlockComposer$block$2$2(recentSearchItem, onAction)), 2, null);
                }
                i14 = i15;
            }
            return;
        }
        if (!(block instanceof RecentSearchViewState.Loading)) {
            if (!(block instanceof RecentSearchViewState.Message)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC2252x.m8447f(interfaceC2252x, ((RecentSearchViewState.Message) block).getDisplayMessage().getId(), null, C76975c.m241306c(-875440734, true, new C178464(block, onAction)), 2, null);
            return;
        }
        RecentSearchViewState.Loading loading = (RecentSearchViewState.Loading) block;
        String heading3 = loading.getHeading();
        InterfaceC2252x.m8447f(interfaceC2252x, (heading3 == null || StringsKt.m130339n0(heading3)) ? loading.getId() : loading.getId() + "_loading", null, C76975c.m241306c(393229345, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC2082c, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i16) {
                Intrinsics.checkNotNullParameter(item, "$this$item");
                if ((i16 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(393229345, i16, -1, "com.expedia.search.ui.blockcomposer.RecentSearchesBlockComposer.block.<anonymous> (RecentSearchesBlockComposer.kt:90)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C60875j.m190236l(C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048a, i17), c18518c.m48493w5(interfaceC3048a, i17), c18518c.m48128C5(interfaceC3048a, i17), 0.0f, 8, null), null, null, null, 0.0f, 0.0f, false, ((RecentSearchViewState.Loading) block).getId(), interfaceC3048a, 0, WebSocketProtocol.PAYLOAD_SHORT);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 2, null);
    }
}
