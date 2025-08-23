package com.expedia.bookings.androidcommon.engagement;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.engagement.EgMagazineBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.EgMagazineItem;
import com.expedia.bookings.utils.navigation.INavUtilsWrapper;
import hz2.C33416e;
import j12.C35978m0;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: EgMagazineBlockComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0013\b\u0007\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/engagement/EgMagazineBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/EgMagazineItem;", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "navUtils", "<init>", "(Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/EgMagazineItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/utils/navigation/INavUtilsWrapper;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class EgMagazineBlockComposer extends AbstractBlockComposer<EgMagazineItem> {
    public static final int $stable = 0;

    @NotNull
    private final INavUtilsWrapper navUtils;

    /* compiled from: EgMagazineBlockComposer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.androidcommon.engagement.EgMagazineBlockComposer$Content$1 */
    public static final class C101861 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Modifier $modifier;
        final /* synthetic */ EgMagazineBlockComposer this$0;

        public C101861(Modifier modifier, EgMagazineBlockComposer egMagazineBlockComposer) {
            this.$modifier = modifier;
            this.this$0 = egMagazineBlockComposer;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(EgMagazineBlockComposer egMagazineBlockComposer, Context context, String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            INavUtilsWrapper.DefaultImpls.startWebViewActivity$default(egMagazineBlockComposer.navUtils, context, it, false, 4, null);
            return Unit.f159932a;
        }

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
                C3049b.m12472S(455296576, i14, -1, "com.expedia.bookings.androidcommon.engagement.EgMagazineBlockComposer.Content.<anonymous> (EgMagazineBlockComposer.kt:26)");
            }
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier modifier = this.$modifier;
            interfaceC3048a.mo12271u(793245931);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12203Q(context);
            final EgMagazineBlockComposer egMagazineBlockComposer = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.engagement.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return EgMagazineBlockComposer.C101861.invoke$lambda$1$lambda$0(egMagazineBlockComposer, context, (String) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C35978m0.m107657b(null, null, null, null, null, false, null, null, null, null, modifier, (Function1) objMo12199O, interfaceC3048a, 0, 0, 1023);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public EgMagazineBlockComposer(@NotNull INavUtilsWrapper navUtils) {
        Intrinsics.checkNotNullParameter(navUtils, "navUtils");
        this.navUtils = navUtils;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((EgMagazineItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull EgMagazineItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1832020840);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1832020840, i14, -1, "com.expedia.bookings.androidcommon.engagement.EgMagazineBlockComposer.Content (EgMagazineBlockComposer.kt:24)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(455296576, true, new C101861(modifier, this), interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
