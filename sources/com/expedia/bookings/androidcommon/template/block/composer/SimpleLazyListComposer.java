package com.expedia.bookings.androidcommon.template.block.composer;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SimpleLazyListComposer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0017\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004¢\u0006\u0004\b\u0006\u0010\u0007J9\u0010\t\u001a\u00020\r*\u00020\b2\u0006\u0010\t\u001a\u00028\u00002\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0014¢\u0006\u0004\b\t\u0010\u000fR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/template/block/composer/SimpleLazyListComposer;", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "B", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractLazyBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "blockComposer", "<init>", "(Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;)V", "Landroidx/compose/foundation/lazy/x;", "block", "", "screenContext", "Lkotlin/Function1;", "", "onAction", "(Landroidx/compose/foundation/lazy/x;Lcom/expedia/bookings/androidcommon/template/block/Block;Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)V", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class SimpleLazyListComposer<B extends Block> extends AbstractLazyBlockComposer<B> {
    public static final int $stable = 0;

    @NotNull
    private final AbstractBlockComposer<B> blockComposer;

    public SimpleLazyListComposer(@NotNull AbstractBlockComposer<B> blockComposer) {
        Intrinsics.checkNotNullParameter(blockComposer, "blockComposer");
        this.blockComposer = blockComposer;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractLazyBlockComposer
    public void block(@NotNull InterfaceC2252x interfaceC2252x, @NotNull final B block, Object obj, @NotNull final Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interfaceC2252x, "<this>");
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC2252x.m8447f(interfaceC2252x, block.getId(), null, C76975c.m241306c(1343959427, true, new Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit>(this) { // from class: com.expedia.bookings.androidcommon.template.block.composer.SimpleLazyListComposer.block.1
            final /* synthetic */ SimpleLazyListComposer<B> this$0;

            {
                this.this$0 = this;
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
                    C3049b.m12472S(1343959427, i14, -1, "com.expedia.bookings.androidcommon.template.block.composer.SimpleLazyListComposer.block.<anonymous> (SimpleLazyListComposer.kt:12)");
                }
                ((SimpleLazyListComposer) this.this$0).blockComposer.BlockContent(block, Modifier.INSTANCE, C41077t.m123590j(), onAction, interfaceC3048a, 432);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 2, null);
    }
}
