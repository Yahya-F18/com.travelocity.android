package com.expedia.bookings.androidcommon.sponsoredcontent.home.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.androidcommon.action.DestinationRecommendationAction;
import com.expedia.bookings.androidcommon.action.SponsoredContentComponentAction;
import com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.SponsoredContentMultiListingAdItem;
import es2.C25600c;
import hz2.C33416e;
import java.util.Map;
import js2.AbstractC37958f;
import js2.AbstractC37959g;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ks2.C41692c;
import ks2.EnumC41704o;
import ma.AbstractC46506w0;
import md0.MultiItemSearchContextInput;
import md0.SponsoredContentContextInput;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SponsoredContentMultiListingAdComposer.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0012\u001a\u00020\u00112\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u0013\u0010\u0014J+\u0010\u001a\u001a\u00020\r2\u0006\u0010\u0017\u001a\u00020\u00162\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001f\u001a\u00020\r2\u0006\u0010\u001c\u001a\u00020\u001b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0001¢\u0006\u0004\b\u001d\u0010\u001e¨\u0006\"²\u0006\u000e\u0010!\u001a\u00020 8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/sponsoredcontent/home/composer/SponsoredContentMultiListingAdComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/SponsoredContentMultiListingAdItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/SponsoredContentMultiListingAdItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lc02/s;", "discoveryInteraction", "handleDiscoveryInteraction$AndroidCommon_release", "(Lc02/s;Lkotlin/jvm/functions/Function1;)V", "handleDiscoveryInteraction", "Ljs2/f;", "action", "handleSponsoredContentActions$AndroidCommon_release", "(Ljs2/f;Lkotlin/jvm/functions/Function1;)V", "handleSponsoredContentActions", "Ljs2/g;", "interaction", "handleSponsoredContentInteraction$AndroidCommon_release", "(Ljs2/g;Lkotlin/jvm/functions/Function1;)V", "handleSponsoredContentInteraction", "", "isFirstCompositionCall", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class SponsoredContentMultiListingAdComposer extends AbstractBlockComposer<SponsoredContentMultiListingAdItem> {
    public static final int $stable = 0;

    private static final boolean Content$lambda$1(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Content$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((SponsoredContentMultiListingAdItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public final void handleDiscoveryInteraction$AndroidCommon_release(@NotNull AbstractC7318s discoveryInteraction, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(discoveryInteraction, "discoveryInteraction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        onAction.invoke(new DestinationRecommendationAction(discoveryInteraction));
    }

    public final void handleSponsoredContentActions$AndroidCommon_release(@NotNull AbstractC37958f action, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        onAction.invoke(new SponsoredContentComponentAction(null, action, null, 4, null));
    }

    public final void handleSponsoredContentInteraction$AndroidCommon_release(@NotNull AbstractC37959g interaction, @NotNull Function1<Object, Unit> onAction) {
        Intrinsics.checkNotNullParameter(interaction, "interaction");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        onAction.invoke(new SponsoredContentComponentAction(interaction, null, null, 4, null));
    }

    public void Content(@NotNull SponsoredContentMultiListingAdItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1180466738);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1180466738, i14, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer.Content (SponsoredContentMultiListingAdComposer.kt:37)");
        }
        interfaceC3048a.mo12271u(-823422778);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        Unit unit = Unit.f159932a;
        interfaceC3048a.mo12271u(-823420709);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new SponsoredContentMultiListingAdComposer$Content$1$1(interfaceC53449i1, null);
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048a, 6);
        if (Content$lambda$1(interfaceC53449i1)) {
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
        } else {
            C33416e.f126056a.m99020b(C76975c.m241308e(299242870, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer.Content.2

                /* compiled from: SponsoredContentMultiListingAdComposer.kt */
                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @SourceDebugExtension
                /* renamed from: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer$Content$2$1, reason: invalid class name */
                public static final class AnonymousClass1 implements Function3<Boolean, InterfaceC3048a, Integer, Unit> {
                    final /* synthetic */ Modifier $modifier;
                    final /* synthetic */ Function1<Object, Unit> $onAction;
                    final /* synthetic */ SponsoredContentMultiListingAdComposer this$0;

                    public AnonymousClass1(SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer, Function1<Object, Unit> function1, Modifier modifier) {
                        this.this$0 = sponsoredContentMultiListingAdComposer;
                        this.$onAction = function1;
                        this.$modifier = modifier;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$1$lambda$0(SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer, Function1 function1, AbstractC7318s interaction) {
                        Intrinsics.checkNotNullParameter(interaction, "interaction");
                        sponsoredContentMultiListingAdComposer.handleDiscoveryInteraction$AndroidCommon_release(interaction, function1);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$3$lambda$2(SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer, Function1 function1, AbstractC37958f action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        sponsoredContentMultiListingAdComposer.handleSponsoredContentActions$AndroidCommon_release(action, function1);
                        return Unit.f159932a;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    public static final Unit invoke$lambda$5$lambda$4(SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer, Function1 function1, AbstractC37959g action) {
                        Intrinsics.checkNotNullParameter(action, "action");
                        sponsoredContentMultiListingAdComposer.handleSponsoredContentInteraction$AndroidCommon_release(action, function1);
                        return Unit.f159932a;
                    }

                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, InterfaceC3048a interfaceC3048a, Integer num) {
                        invoke(bool.booleanValue(), interfaceC3048a, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
                        int i15;
                        if ((i14 & 6) == 0) {
                            i15 = i14 | (interfaceC3048a.mo12274v(z14) ? 4 : 2);
                        } else {
                            i15 = i14;
                        }
                        if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                            interfaceC3048a.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1627422318, i15, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer.Content.<anonymous>.<anonymous> (SponsoredContentMultiListingAdComposer.kt:54)");
                        }
                        SponsoredContentContextInput sponsoredContentContextInput = new SponsoredContentContextInput("App.LaunchScreen", "FBC", null, null, 12, null);
                        MultiItemSearchContextInput multiItemSearchContextInput = new MultiItemSearchContextInput(null, null, null, null, 15, null);
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        AbstractC46506w0.Present presentM146518b = companion.m146518b("featured_brand_carousel:home_page");
                        AbstractC46506w0.Present presentM146518b2 = companion.m146518b("App.LaunchScreen");
                        AbstractC46506w0.Present presentM146518b3 = companion.m146518b("2");
                        interfaceC3048a.mo12271u(-333102733);
                        boolean zMo12268t = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
                        final SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer = this.this$0;
                        final Function1<Object, Unit> function1 = this.$onAction;
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.e
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SponsoredContentMultiListingAdComposer.C105922.AnonymousClass1.invoke$lambda$1$lambda$0(sponsoredContentMultiListingAdComposer, function1, (AbstractC7318s) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function1 function12 = (Function1) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-333097652);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
                        final SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer2 = this.this$0;
                        final Function1<Object, Unit> function13 = this.$onAction;
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.f
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SponsoredContentMultiListingAdComposer.C105922.AnonymousClass1.invoke$lambda$3$lambda$2(sponsoredContentMultiListingAdComposer2, function13, (AbstractC37958f) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        Function1 function14 = (Function1) objMo12199O2;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(-333092624);
                        boolean zMo12268t3 = interfaceC3048a.mo12268t(this.this$0) | interfaceC3048a.mo12268t(this.$onAction);
                        final SponsoredContentMultiListingAdComposer sponsoredContentMultiListingAdComposer3 = this.this$0;
                        final Function1<Object, Unit> function15 = this.$onAction;
                        Object objMo12199O3 = interfaceC3048a.mo12199O();
                        if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.g
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return SponsoredContentMultiListingAdComposer.C105922.AnonymousClass1.invoke$lambda$5$lambda$4(sponsoredContentMultiListingAdComposer3, function15, (AbstractC37959g) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O3);
                        }
                        interfaceC3048a.mo12262r();
                        C25600c.m76128b(null, sponsoredContentContextInput, multiItemSearchContextInput, presentM146518b, presentM146518b2, presentM146518b3, null, null, null, null, false, null, null, null, z14, function12, function14, (Function1) objMo12199O3, this.$modifier, interfaceC3048a, 0, (i15 << 12) & 57344, 16321);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }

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
                        C3049b.m12472S(299242870, i15, -1, "com.expedia.bookings.androidcommon.sponsoredcontent.home.composer.SponsoredContentMultiListingAdComposer.Content.<anonymous> (SponsoredContentMultiListingAdComposer.kt:50)");
                    }
                    C41692c.m131410c(0.0f, true, EnumC41704o.f165737f, C76975c.m241308e(-1627422318, true, new AnonymousClass1(SponsoredContentMultiListingAdComposer.this, onAction, modifier), interfaceC3048a2, 54), interfaceC3048a2, 3504, 1);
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
}
