package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.ReferAFriendClickAction;
import com.expedia.bookings.androidcommon.action.ReferFriendImpressionAnalyticsAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.NavigateToReferAFriendAction;
import com.expedia.bookings.androidcommon.uilistitem.ReferAFriendTileItem;
import com.expedia.bookings.androidcommon.uilistitem.ReferFriendCardItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.EnumC48249hn;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import rz2.C66892f0;
import sb3.EnumC68177b;
import zn2.C88068c;

/* compiled from: ReferFriendCardItemBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/ReferFriendCardItemBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/ReferFriendCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ReferFriendCardItemBlockComposer extends AbstractBlockComposer<ReferFriendCardItem> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2$lambda$1(Function1 function1, ReferAFriendTileItem referAFriendTileItem) {
        function1.invoke(new ReferAFriendClickAction(referAFriendTileItem.getAction()));
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((ReferFriendCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull ReferFriendCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1345332921);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1345332921, i14, -1, "com.expedia.bookings.androidcommon.composer.ReferFriendCardItemBlockComposer.Content (ReferFriendCardItemBlockComposer.kt:32)");
        }
        final ReferAFriendTileItem tile = block.getTile();
        NavigateToReferAFriendAction clickAnalytics = tile.getClickAnalytics();
        if (clickAnalytics != null) {
            onAction.invoke(new ReferFriendImpressionAnalyticsAction(clickAnalytics));
        }
        Pair pairM122991a = block.getShowBackgroundAccent50() ? TuplesKt.m122991a(Boolean.FALSE, EnumC68177b.f272722n) : TuplesKt.m122991a(Boolean.TRUE, EnumC68177b.f272713e);
        boolean zBooleanValue = ((Boolean) pairM122991a.m122967a()).booleanValue();
        EnumC68177b enumC68177b = (EnumC68177b) pairM122991a.m122968b();
        if (block.getShouldUseShareUIBanner()) {
            interfaceC3048a.mo12271u(-127978295);
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SHARE_UI_RAF_BANNER");
            ContextInput contextInputM209675E = C66892f0.m209675E(interfaceC3048a, 0);
            EnumC48249hn enumC48249hn = EnumC48249hn.f192382g;
            interfaceC3048a.mo12271u(1242807350);
            boolean zMo12268t = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | interfaceC3048a.mo12268t(tile);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.g0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ReferFriendCardItemBlockComposer.Content$lambda$2$lambda$1(onAction, tile);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C88068c.m277171b(enumC48249hn, contextInputM209675E, null, null, null, false, null, null, null, modifierM15206a, zBooleanValue, enumC68177b, (Function0) objMo12199O, interfaceC3048a, 6, 0, 508);
            interfaceC3048a.mo12262r();
        } else {
            interfaceC3048a.mo12271u(-127606171);
            ReferFriendCardItemBlockComposerKt.UseSharedUIMessagingCard(block, modifier, zBooleanValue, enumC68177b, onAction, interfaceC3048a, (i14 & WebSocketProtocol.PAYLOAD_SHORT) | ((i14 << 3) & 57344));
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
