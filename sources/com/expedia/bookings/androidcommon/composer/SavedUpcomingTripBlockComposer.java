package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.SavedUpComingCarouselClickAction;
import com.expedia.bookings.androidcommon.composer.SavedUpcomingTripBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItem;
import com.expedia.bookings.androidcommon.uilistitem.SavedUpcomingTripItemKt;
import eb2.AbstractC24458p;
import hb2.C31736k;
import hz2.C33416e;
import java.util.List;
import java.util.Map;
import kb2.TripsHomeCardVM;
import kotlin.C90423g0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SavedUpcomingTripBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/SavedUpcomingTripBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/SavedUpcomingTripItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class SavedUpcomingTripBlockComposer extends AbstractBlockComposer<SavedUpcomingTripItem> {
    public static final int $stable = 0;

    /* compiled from: SavedUpcomingTripBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.composer.SavedUpcomingTripBlockComposer$Content$1 */
    public static final class C101091 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ SavedUpcomingTripItem $block;
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C101091(SavedUpcomingTripItem savedUpcomingTripItem, Modifier modifier, Function1<Object, Unit> function1) {
            this.$block = savedUpcomingTripItem;
            this.$modifier = modifier;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(Function1 function1, TripsHomeCardVM it) {
            Intrinsics.checkNotNullParameter(it, "it");
            AbstractC24458p.LinkAction cardClickAction = it.getCardClickAction();
            if (cardClickAction != null) {
                function1.invoke(new SavedUpComingCarouselClickAction(cardClickAction.getUri().getValue(), SavedUpcomingTripItemKt.getSDUIAnalytics(it), true));
            }
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$5$lambda$4(SavedUpcomingTripItem savedUpcomingTripItem, Function1 function1) {
            String moreInfoLink = savedUpcomingTripItem.getMoreInfoLink();
            if (moreInfoLink != null) {
                function1.invoke(new SavedUpComingCarouselClickAction(moreInfoLink, savedUpcomingTripItem.getSeeAllTripClickAnalytics(), false, 4, null));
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
                C3049b.m12472S(156232057, i14, -1, "com.expedia.bookings.androidcommon.composer.SavedUpcomingTripBlockComposer.Content.<anonymous> (SavedUpcomingTripBlockComposer.kt:26)");
            }
            String heading = this.$block.getHeading();
            List<TripsHomeCardVM> itemList = this.$block.getItemList();
            String moreInfoText = this.$block.getMoreInfoText();
            Modifier modifier = this.$modifier;
            interfaceC3048a.mo12271u(1358577851);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
            final Function1<Object, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SavedUpcomingTripBlockComposer.C101091.invoke$lambda$2$lambda$1(function1, (TripsHomeCardVM) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1358592058);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
            final SavedUpcomingTripItem savedUpcomingTripItem = this.$block;
            final Function1<Object, Unit> function13 = this.$onAction;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.m0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SavedUpcomingTripBlockComposer.C101091.invoke$lambda$5$lambda$4(savedUpcomingTripItem, function13);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C31736k.m94205d(modifier, heading, itemList, moreInfoText, function12, (Function0) objMo12199O2, null, interfaceC3048a, 0, 64);
            List<TripsHomeCardVM> itemList2 = this.$block.getItemList();
            interfaceC3048a.mo12271u(1358600458);
            boolean zMo12268t3 = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$block);
            Function1<Object, Unit> function14 = this.$onAction;
            SavedUpcomingTripItem savedUpcomingTripItem2 = this.$block;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new SavedUpcomingTripBlockComposer$Content$1$3$1(function14, savedUpcomingTripItem2, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(itemList2, (Function2) objMo12199O3, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((SavedUpcomingTripItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull SavedUpcomingTripItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(2086177825);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2086177825, i14, -1, "com.expedia.bookings.androidcommon.composer.SavedUpcomingTripBlockComposer.Content (SavedUpcomingTripBlockComposer.kt:24)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(156232057, true, new C101091(block, modifier, onAction), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
