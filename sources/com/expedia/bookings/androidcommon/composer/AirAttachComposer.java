package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.AirAttachCardItem;
import db2.C21539c;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import rr1.AbstractC65899b;

/* compiled from: AirAttachComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/AirAttachComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/AirAttachCardItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class AirAttachComposer extends AbstractBlockComposer<AirAttachCardItem> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$1$lambda$0(Function1 function1, AirAttachCardItem airAttachCardItem) {
        function1.invoke(airAttachCardItem.getAction());
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$3$lambda$2(Function1 function1, AirAttachCardItem airAttachCardItem) {
        function1.invoke(airAttachCardItem.getAction());
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((AirAttachCardItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final AirAttachCardItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1473493464);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1473493464, i14, -1, "com.expedia.bookings.androidcommon.composer.AirAttachComposer.Content (AirAttachComposer.kt:17)");
        }
        AbstractC65899b graphic = block.getGraphic();
        String text = block.getText();
        interfaceC3048a.mo12271u(452304679);
        int i15 = (i14 & 7168) ^ 3072;
        int i16 = (i14 & 14) ^ 6;
        boolean z14 = ((i15 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | ((i16 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.d
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirAttachComposer.Content$lambda$1$lambda$0(onAction, block);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        Function0 function0 = (Function0) objMo12199O;
        interfaceC3048a.mo12262r();
        String linkText = block.getLinkText();
        String title = block.getTitle();
        interfaceC3048a.mo12271u(452310023);
        boolean z15 = ((i15 > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | ((i16 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new Function0() { // from class: com.expedia.bookings.androidcommon.composer.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return AirAttachComposer.Content$lambda$3$lambda$2(onAction, block);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C21539c.m63270c(graphic, text, function0, modifier, linkText, title, (Function0) objMo12199O2, interfaceC3048a, (i14 << 6) & 7168, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
