package com.expedia.bookings.androidcommon.merch;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.MerchAction;
import com.expedia.bookings.androidcommon.merch.MerchHeroBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.MerchItem;
import com.expediagroup.egds.tokens.C18518c;
import im1.C34934j;
import im1.InterfaceC34928d;
import im1.MerchTileVO;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;

/* compiled from: MerchHeroBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J9\u0010\u0006\u001a\u00020\n*\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\n0\tH\u0014¢\u0006\u0004\b\u0006\u0010\f¨\u0006\r"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/merch/MerchHeroBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;", "<init>", "()V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/bookings/androidcommon/uilistitem/MerchItem;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MerchHeroBlockComposer extends AbstractLazyBlockComposer<MerchItem> {
    public static final int $stable = 0;

    /* compiled from: MerchHeroBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.merch.MerchHeroBlockComposer$block$1 */
    public static final class C103631 implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ MerchItem $block;
        final /* synthetic */ Function1<Object, Unit> $onAction;

        public C103631(MerchItem merchItem, Function1<Object, Unit> function1) {
            this.$block = merchItem;
            this.$onAction = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1(MerchItem merchItem, Function1 function1) {
            InterfaceC34928d action = merchItem.getTile().getAction();
            if (action != null) {
                function1.invoke(new MerchAction(action, true));
            }
            return Unit.f159932a;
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
                C3049b.m12472S(-2089348439, i14, -1, "com.expedia.bookings.androidcommon.merch.MerchHeroBlockComposer.block.<anonymous> (MerchHeroBlockComposer.kt:22)");
            }
            MerchTileVO tile = this.$block.getTile();
            interfaceC3048a.mo12271u(-2124972928);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$block) | interfaceC3048a.mo12268t(this.$onAction);
            final MerchItem merchItem = this.$block;
            final Function1<Object, Unit> function1 = this.$onAction;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.merch.b
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MerchHeroBlockComposer.C103631.invoke$lambda$2$lambda$1(merchItem, function1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            float f14 = 0;
            C34934j.m104448i(tile, (Function0) objMo12199O, C1998d1.m7352o(Modifier.INSTANCE, C42759h.m134762p(f14), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), C42759h.m134762p(f14), 0.0f, 8, null), null, Integer.valueOf(C10001R.drawable.bg_itin_placeholder_cloud), interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public /* bridge */ /* synthetic */ void block(InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1) {
        block(interfaceC2252x, (MerchItem) block, obj, (Function1<Object, Unit>) function1);
    }

    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull MerchItem block, Object obj, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(-2089348439, true, new C103631(block, onAction)), 2, null);
    }
}
