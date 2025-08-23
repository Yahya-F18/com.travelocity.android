package com.expedia.bookings.androidcommon.template.block.composer;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001BC\b\u0007\u0012\u001f\u0010\u0006\u001a\u001b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0002\b\u0005\u0012\u0017\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0002\b\u0005¢\u0006\u0004\b\t\u0010\nJ=\u0010\u000b\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00110\u0010H\u0016¢\u0006\u0004\b\u000b\u0010\u0013R-\u0010\u0006\u001a\u001b\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0014R%\u0010\b\u001a\u0013\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0002¢\u0006\u0002\b\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposerImpl;", "Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "", "Ljava/lang/Class;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "Lkotlin/jvm/JvmSuppressWildcards;", "creators", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "viewTypeMap", "<init>", "(Ljava/util/Map;Ljava/util/Map;)V", "block", "Landroidx/compose/foundation/lazy/x;", "scope", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Lcom/expedia/bookings/androidcommon/template/block/Block;Landroidx/compose/foundation/lazy/x;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Ljava/util/Map;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class LazyBlockComposerImpl implements LazyBlockComposer {
    public static final int $stable = 8;

    @NotNull
    private final Map<Class<? extends Block>, LazyBlockComposer> creators;

    @NotNull
    private final Map<BlockViewType, LazyBlockComposer> viewTypeMap;

    public LazyBlockComposerImpl(@NotNull Map<Class<? extends Block>, LazyBlockComposer> creators, @NotNull Map<BlockViewType, LazyBlockComposer> viewTypeMap) {
        Intrinsics.checkNotNullParameter(creators, "creators");
        Intrinsics.checkNotNullParameter(viewTypeMap, "viewTypeMap");
        this.creators = creators;
        this.viewTypeMap = viewTypeMap;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer
    public void block(@NotNull Block block, @NotNull InterfaceC2252x scope, Object screenContext, @NotNull Function1<Object, Unit> onAction) {
        LazyBlockComposer lazyBlockComposer;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        BlockViewType blockViewType = block.getBlockViewType();
        if (blockViewType == null || (lazyBlockComposer = this.viewTypeMap.get(blockViewType)) == null) {
            lazyBlockComposer = this.creators.get(block.getClass());
        }
        if (lazyBlockComposer != null) {
            lazyBlockComposer.block(block, scope, screenContext, onAction);
        }
    }
}
