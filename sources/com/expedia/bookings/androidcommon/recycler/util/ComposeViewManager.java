package com.expedia.bookings.androidcommon.recycler.util;

import androidx.compose.material.C2840y1;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.p019ui.platform.InterfaceC3552y2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: ComposeViewManager.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/recycler/util/ComposeViewManager;", "", "<init>", "()V", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Lkotlin/Function0;", "", "content", "setComposableContent", "(Landroidx/compose/ui/platform/ComposeView;Lkotlin/jvm/functions/Function2;)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ComposeViewManager {
    public static final int $stable = 0;

    @NotNull
    public static final ComposeViewManager INSTANCE = new ComposeViewManager();

    private ComposeViewManager() {
    }

    public final void setComposableContent(@NotNull ComposeView composeView, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content) {
        Intrinsics.checkNotNullParameter(composeView, "composeView");
        Intrinsics.checkNotNullParameter(content, "content");
        composeView.setViewCompositionStrategy(InterfaceC3552y2.d.f19893b);
        composeView.setContent(C76975c.m241306c(-1317934116, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.recycler.util.ComposeViewManager$setComposableContent$1$1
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
                    C3049b.m12472S(-1317934116, i14, -1, "com.expedia.bookings.androidcommon.recycler.util.ComposeViewManager.setComposableContent.<anonymous>.<anonymous> (ComposeViewManager.kt:19)");
                }
                final Function2<InterfaceC3048a, Integer, Unit> function2 = content;
                C2840y1.m11355a(null, null, null, C76975c.m241308e(805249712, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.recycler.util.ComposeViewManager$setComposableContent$1$1.1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(805249712, i15, -1, "com.expedia.bookings.androidcommon.recycler.util.ComposeViewManager.setComposableContent.<anonymous>.<anonymous>.<anonymous> (ComposeViewManager.kt:20)");
                        }
                        function2.invoke(interfaceC3048a2, 0);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 3072, 7);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
