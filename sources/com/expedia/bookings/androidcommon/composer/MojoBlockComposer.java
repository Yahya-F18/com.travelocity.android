package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.MojoAction;
import com.expedia.bookings.androidcommon.mojo.ConstantsKt;
import com.expedia.bookings.androidcommon.mojo.MJRootViewKt;
import com.expedia.bookings.androidcommon.mojo.utils.MojoUtilsKt;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Map;
import kotlin.C53493s2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xp1.C83579g;

/* compiled from: MojoBlockComposer.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0007\u0010\bJG\u0010\u0012\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\r0\u000b2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000fH\u0015¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015²\u0006\u0018\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u000f8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/MojoBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "<init>", "()V", "block", "", "shouldAddBottomPadding", "(Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;)Z", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "rememberedOnAction", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class MojoBlockComposer extends AbstractBlockComposer<MojoItem> {
    public static final int $stable = 0;

    /* JADX INFO: Access modifiers changed from: private */
    public static final Function1<Object, Unit> Content$lambda$0(InterfaceC53426d3<? extends Function1<Object, Unit>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Content$lambda$2$lambda$1(Function1 function1, MojoItem mojoItem, Object action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof MojoAction) {
            function1.invoke(MojoAction.copy$default((MojoAction) action, null, null, mojoItem.getTemplateComponentId(), null, 11, null));
        } else {
            function1.invoke(action);
        }
        return Unit.f159932a;
    }

    private final boolean shouldAddBottomPadding(MojoItem block) {
        return block.getLob() != s73.f199654l || Intrinsics.m123810e(block.getShouldAddBottomPadding(), Boolean.TRUE);
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((MojoItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final MojoItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Modifier modifierM6778d;
        float fM48461s5;
        long jM47776nh;
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1238289834);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1238289834, i14, -1, "com.expedia.bookings.androidcommon.composer.MojoBlockComposer.Content (MojoBlockComposer.kt:31)");
        }
        InterfaceC53426d3 interfaceC53426d3M167631r = C53493s2.m167631r(onAction, interfaceC3048a, (i14 >> 9) & 14);
        interfaceC3048a.mo12271u(1679744700);
        int i15 = i14 & 14;
        int i16 = i15 ^ 6;
        boolean z14 = ((((i14 & 7168) ^ 3072) > 2048 && interfaceC3048a.mo12268t(onAction)) || (i14 & 3072) == 2048) | ((i16 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.r
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return MojoBlockComposer.Content$lambda$2$lambda$1(onAction, block, obj);
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final Function1 function1 = (Function1) objMo12199O;
        interfaceC3048a.mo12262r();
        interfaceC3048a.mo12271u(1679752875);
        boolean zMo12268t = ((i16 > 4 && interfaceC3048a.mo12268t(block)) || (i14 & 6) == 4) | interfaceC3048a.mo12268t(interfaceC53426d3M167631r);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O2 = new MojoBlockComposer$Content$1$1(block, interfaceC53426d3M167631r, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(block, (Function2) objMo12199O2, interfaceC3048a, i15);
        interfaceC3048a.mo12271u(1679761384);
        if (block.isFnFVersion() && MojoUtilsKt.isRecentSearchesPlacement(block.getId())) {
            Modifier.Companion companion = Modifier.INSTANCE;
            if (C2654u.m10476a(interfaceC3048a, 0)) {
                interfaceC3048a.mo12271u(533133583);
                jM47776nh = C18516a.f60310a.m47711l5(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(533217934);
                jM47776nh = C18516a.f60310a.m47776nh(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            }
            modifierM6778d = C1882e.m6778d(companion, jM47776nh, null, 2, null);
        } else {
            modifierM6778d = Modifier.INSTANCE;
        }
        interfaceC3048a.mo12262r();
        Modifier modifierThen = modifierM6778d.then(modifier);
        float fDefaultInnerSpacing = ConstantsKt.defaultInnerSpacing(interfaceC3048a, 0);
        float fDefaultInnerSpacing2 = ConstantsKt.defaultInnerSpacing(interfaceC3048a, 0);
        float fDefaultInnerSpacing3 = ConstantsKt.defaultInnerSpacing(interfaceC3048a, 0);
        if (MojoUtilsKt.isRecentSearchesPlacement(block.getId()) && block.isFnFVersion() && shouldAddBottomPadding(block)) {
            interfaceC3048a.mo12271u(1679785613);
            fM48461s5 = C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b);
        } else {
            interfaceC3048a.mo12271u(1679786445);
            fM48461s5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
        }
        interfaceC3048a.mo12262r();
        final Modifier modifierM7351n = C1998d1.m7351n(modifierThen, fDefaultInnerSpacing2, fDefaultInnerSpacing, fDefaultInnerSpacing3, fM48461s5);
        if (block.getElement() != null) {
            s73 lob = block.getLob();
            if (lob == null) {
                lob = s73.f199656n;
            }
            C83579g.m263434e(lob, block.isFnFVersion(), C76975c.m241308e(-662518082, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.MojoBlockComposer.Content.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i17) {
                    if ((i17 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-662518082, i17, -1, "com.expedia.bookings.androidcommon.composer.MojoBlockComposer.Content.<anonymous> (MojoBlockComposer.kt:76)");
                    }
                    MJRootViewKt.MJRootView(C41062e.m123518e(block.getElement()), modifierM7351n, function1, interfaceC3048a2, 0, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), interfaceC3048a, 384);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
