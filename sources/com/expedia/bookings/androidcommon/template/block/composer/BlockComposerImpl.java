package com.expedia.bookings.androidcommon.template.block.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: BlockComposer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\"\b\u0007\u0012\u0017\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007JG\u0010\u0012\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u00022\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000fH\u0017¢\u0006\u0004\b\u0012\u0010\u0013R%\u0010\u0005\u001a\u0013\u0012\u0004\u0012\u00020\u0003\u0012\t\u0012\u00070\u0001¢\u0006\u0002\b\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposerImpl;", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "Lkotlin/jvm/JvmSuppressWildcards;", "viewTypeMap", "<init>", "(Ljava/util/Map;)V", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "BlockContent", "(Lcom/expedia/bookings/androidcommon/template/block/Block;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ljava/util/Map;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class BlockComposerImpl implements BlockComposer {
    public static final int $stable = 0;

    @NotNull
    private final Map<BlockViewType, BlockComposer> viewTypeMap;

    public BlockComposerImpl(@NotNull Map<BlockViewType, BlockComposer> viewTypeMap) {
        Intrinsics.checkNotNullParameter(viewTypeMap, "viewTypeMap");
        this.viewTypeMap = viewTypeMap;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.BlockComposer
    public void BlockContent(@NotNull Block block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1918167067);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1918167067, i14, -1, "com.expedia.bookings.androidcommon.template.block.composer.BlockComposerImpl.BlockContent (BlockComposer.kt:60)");
        }
        BlockViewType blockViewType = block.getBlockViewType();
        BlockComposer blockComposer = blockViewType != null ? this.viewTypeMap.get(blockViewType) : null;
        if (blockComposer == null) {
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            blockComposer.BlockContent(block, modifier, additionalContextArgs, onAction, interfaceC3048a2, i14 & 8190);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
    }
}
