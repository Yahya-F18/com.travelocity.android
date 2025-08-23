package com.expedia.bookings.androidcommon.globalnav;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.EnableLocationAccessAction;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV2Item;
import com.expedia.bookings.androidcommon.uilistitem.WarmStartNameItem;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: GlobalNavHeaderV2BlockComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/globalnav/GlobalNavHeaderV2BlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV2Item;", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "loyaltyOneKeyCashConfigFactory", "<init>", "(Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/GlobalNavHeaderV2Item;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/globalnav/LoyaltyOneKeyCashConfigFactory;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class GlobalNavHeaderV2BlockComposer extends AbstractBlockComposer<GlobalNavHeaderV2Item> {
    public static final int $stable = 0;

    @NotNull
    private final LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory;

    public GlobalNavHeaderV2BlockComposer(@NotNull LoyaltyOneKeyCashConfigFactory loyaltyOneKeyCashConfigFactory) {
        Intrinsics.checkNotNullParameter(loyaltyOneKeyCashConfigFactory, "loyaltyOneKeyCashConfigFactory");
        this.loyaltyOneKeyCashConfigFactory = loyaltyOneKeyCashConfigFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2$lambda$1(GlobalNavHeaderV2Item globalNavHeaderV2Item, Function1 function1) {
        StorefrontAction action;
        WarmStartNameItem warmStartNameItem = globalNavHeaderV2Item.getWarmStartNameItem();
        if (warmStartNameItem != null && (action = warmStartNameItem.getAction()) != null) {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$5$lambda$4(GlobalNavHeaderV2Item globalNavHeaderV2Item, Function1 function1) {
        StorefrontAction signInAction;
        WarmStartNameItem warmStartNameItem = globalNavHeaderV2Item.getWarmStartNameItem();
        if (warmStartNameItem != null && (signInAction = warmStartNameItem.getSignInAction()) != null) {
            function1.invoke(signInAction);
        }
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$7$lambda$6(Function1 function1) {
        function1.invoke(EnableLocationAccessAction.INSTANCE);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((GlobalNavHeaderV2Item) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(@org.jetbrains.annotations.NotNull final com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV2Item r18, @org.jetbrains.annotations.NotNull androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, ? extends java.lang.Object> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<java.lang.Object, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, int r23) {
        /*
            Method dump skipped, instructions count: 350
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.expedia.bookings.androidcommon.globalnav.GlobalNavHeaderV2BlockComposer.Content(com.expedia.bookings.androidcommon.uilistitem.GlobalNavHeaderV2Item, androidx.compose.ui.Modifier, java.util.Map, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }
}
