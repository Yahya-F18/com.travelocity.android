package com.expedia.bookings.androidcommon.template.block.composer;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import com.expedia.bookings.androidcommon.template.block.Block;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J=\u0010\u0006\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH\u0016¢\u0006\u0004\b\u0006\u0010\u000eJ;\u0010\u0006\u001a\u00020\f*\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u00002\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\f0\u000bH$¢\u0006\u0004\b\u0006\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "T", "Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "<init>", "()V", "block", "Landroidx/compose/foundation/lazy/x;", "scope", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Lcom/expedia/bookings/androidcommon/template/block/Block;Landroidx/compose/foundation/lazy/x;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/bookings/androidcommon/template/block/Block;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public abstract class AbstractLazyBlockComposer<T extends Block> implements LazyBlockComposer {
    public static final int $stable = 0;

    public static /* synthetic */ void block$default(AbstractLazyBlockComposer abstractLazyBlockComposer, InterfaceC2252x interfaceC2252x, Block block, Object obj, Function1 function1, int i14, Object obj2) {
        if (obj2 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: block");
        }
        if ((i14 & 2) != 0) {
            obj = null;
        }
        abstractLazyBlockComposer.block(interfaceC2252x, (InterfaceC2252x) block, obj, (Function1<Object, Unit>) function1);
    }

    public abstract void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull T t14, Object obj, @NotNull Function1<Object, Unit> function1);

    @Override // com.expedia.bookings.androidcommon.template.block.composer.LazyBlockComposer
    public void block(@NotNull Block block, @NotNull InterfaceC2252x scope, Object screenContext, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        block(scope, (InterfaceC2252x) block, screenContext, onAction);
    }
}
