package com.expedia.bookings.androidcommon.template.block.composer;

import androidx.compose.foundation.lazy.InterfaceC2252x;
import com.expedia.bookings.androidcommon.template.block.Block;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: LazyBlockComposer.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J?\u0010\u0003\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00012\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\b0\u0007H&¢\u0006\u0004\b\u0003\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/composer/LazyBlockComposer;", "", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "block", "Landroidx/compose/foundation/lazy/x;", "scope", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Lcom/expedia/bookings/androidcommon/template/block/Block;Landroidx/compose/foundation/lazy/x;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface LazyBlockComposer {

    /* compiled from: LazyBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class DefaultImpls {
        public static /* synthetic */ void block$default(LazyBlockComposer lazyBlockComposer, Block block, InterfaceC2252x interfaceC2252x, Object obj, Function1 function1, int i14, Object obj2) {
            if (obj2 != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: block");
            }
            if ((i14 & 4) != 0) {
                obj = null;
            }
            lazyBlockComposer.block(block, interfaceC2252x, obj, function1);
        }
    }

    void block(@NotNull Block block, @NotNull InterfaceC2252x scope, Object screenContext, @NotNull Function1<Object, Unit> onAction);
}
