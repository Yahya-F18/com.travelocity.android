package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.ManagedBannerAction;
import com.expedia.bookings.androidcommon.action.ManagedBannerInteraction;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.ManagedBannerItem;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import li2.C44050f;
import li2.InterfaceC44046b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;

/* compiled from: ManagedBannerItemBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/ManagedBannerItemBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/ManagedBannerItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/ManagedBannerItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ManagedBannerItemBlockComposer extends AbstractBlockComposer<ManagedBannerItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((ManagedBannerItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull ManagedBannerItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(230966256);
        if (C3049b.m12463J()) {
            C3049b.m12472S(230966256, i14, -1, "com.expedia.bookings.androidcommon.composer.ManagedBannerItemBlockComposer.Content (ManagedBannerItemBlockComposer.kt:23)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(317721928, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.ManagedBannerItemBlockComposer.Content.1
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
                    C3049b.m12472S(317721928, i15, -1, "com.expedia.bookings.androidcommon.composer.ManagedBannerItemBlockComposer.Content.<anonymous> (ManagedBannerItemBlockComposer.kt:25)");
                }
                final Function1<Object, Unit> function1 = onAction;
                InterfaceC44046b interfaceC44046b = new InterfaceC44046b() { // from class: com.expedia.bookings.androidcommon.composer.ManagedBannerItemBlockComposer.Content.1.1
                    @Override // li2.InterfaceC44046b
                    public void onButtonClicked(String uri) {
                        function1.invoke(new ManagedBannerAction(new ManagedBannerInteraction.OnButtonClick(uri)));
                    }

                    @Override // li2.InterfaceC44046b
                    public void onError(Throwable e14, InterfaceC3048a interfaceC3048a3, int i16) {
                        Intrinsics.checkNotNullParameter(e14, "e");
                        interfaceC3048a3.mo12271u(680823761);
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(680823761, i16, -1, "com.expedia.bookings.androidcommon.composer.ManagedBannerItemBlockComposer.Content.<anonymous>.<no name provided>.onError (ManagedBannerItemBlockComposer.kt:37)");
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                        interfaceC3048a3.mo12262r();
                    }

                    @Override // li2.InterfaceC44046b
                    public void onLinkClicked(String uri) {
                        function1.invoke(new ManagedBannerAction(new ManagedBannerInteraction.OnLinkClick(uri)));
                    }
                };
                C44050f.m138465e(modifier, "signin-banner_after-wizard", new UISPrimePageIdentity(10, "U", "App.Home"), null, null, interfaceC44046b, null, interfaceC3048a2, (UISPrimePageIdentity.f272094d << 6) | 48, 88);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
