package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.DiscoveryCollectionCarouselItem;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45795p2;
import m02.InterfaceC45772k;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.PageContextInput;
import md0.s73;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xp1.C83579g;

/* compiled from: DiscoveryCollectionCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/DiscoveryCollectionCarouselBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/DiscoveryCollectionCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class DiscoveryCollectionCarouselBlockComposer extends AbstractBlockComposer<DiscoveryCollectionCarouselItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((DiscoveryCollectionCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final DiscoveryCollectionCarouselItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1639508077);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1639508077, i14, -1, "com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer.Content (DiscoveryCollectionCarouselBlockComposer.kt:38)");
        }
        s73 lob = block.getLob();
        if (lob == null) {
            lob = s73.f199656n;
        }
        C83579g.m263434e(lob, block.isFnFVersion(), C76975c.m241308e(1961867940, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer.Content.1

            /* compiled from: DiscoveryCollectionCarouselBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ DiscoveryCollectionCarouselItem $block;
                final /* synthetic */ Modifier $modifier;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem, Modifier modifier, Function1<Object, Unit> function1) {
                    this.$block = discoveryCollectionCarouselItem;
                    this.$modifier = modifier;
                    this.$onAction = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem, boolean z14) {
                    DiscoveryCollectionCarouselBlockComposerKt.onLoaded(function1, z14, discoveryCollectionCarouselItem.getTemplateComponentId());
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(Function1 function1, DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem, AbstractC7318s action) {
                    Intrinsics.checkNotNullParameter(action, "action");
                    DiscoveryCollectionCarouselBlockComposerKt.onDiscoveryAction(action, function1, discoveryCollectionCarouselItem.getTemplateComponentId());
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
                        C3049b.m12472S(888890444, i14, -1, "com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer.Content.<anonymous>.<anonymous> (DiscoveryCollectionCarouselBlockComposer.kt:44)");
                    }
                    String collectionId = this.$block.getCollectionId();
                    CollectionPaginationContextInput paginationContext = this.$block.getStyle().getPaginationContext();
                    AbstractC46506w0<PageContextInput> pageContext = this.$block.getStyle().getPageContext();
                    AbstractC46506w0<Boolean> hideHeaderTitle = this.$block.getStyle().getHideHeaderTitle();
                    AbstractC46506w0<Boolean> hideHeaderSubtitle = this.$block.getStyle().getHideHeaderSubtitle();
                    AbstractC46506w0<Boolean> hideHeaderDescription = this.$block.getStyle().getHideHeaderDescription();
                    AbstractC46506w0<Boolean> hideSummary = this.$block.getStyle().getHideSummary();
                    AbstractC46506w0<Boolean> hideTermsAndConditions = this.$block.getStyle().getHideTermsAndConditions();
                    Modifier modifierWithStyle = DiscoveryCollectionCarouselBlockComposerKt.withStyle(this.$modifier, this.$block.getStyle());
                    String str = "Collection Carousel " + this.$block.getCollectionId();
                    InterfaceC45772k interfaceC45772kConvertStyle = DiscoveryCollectionCarouselBlockComposerKt.convertStyle(this.$block.getStyle(), interfaceC3048a, 0);
                    interfaceC3048a.mo12271u(-1214634394);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$block);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    final DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem = this.$block;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.l
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DiscoveryCollectionCarouselBlockComposer.C100941.AnonymousClass1.invoke$lambda$1$lambda$0(function1, discoveryCollectionCarouselItem, ((Boolean) obj).booleanValue());
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function12 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(-1214639283);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction) | interfaceC3048a.mo12268t(this.$block);
                    final Function1<Object, Unit> function13 = this.$onAction;
                    final DiscoveryCollectionCarouselItem discoveryCollectionCarouselItem2 = this.$block;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.m
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return DiscoveryCollectionCarouselBlockComposer.C100941.AnonymousClass1.invoke$lambda$3$lambda$2(function13, discoveryCollectionCarouselItem2, (AbstractC7318s) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C45795p2.m144275b(null, collectionId, hideHeaderTitle, hideHeaderSubtitle, hideHeaderDescription, hideSummary, hideTermsAndConditions, paginationContext, pageContext, null, null, null, false, null, null, null, modifierWithStyle, str, MJExtensionShareKt.SHARE_PAGE_ID, interfaceC45772kConvertStyle, function12, (Function1) objMo12199O2, interfaceC3048a, 0, 100663296, 0, 65025);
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
                    C3049b.m12472S(1961867940, i15, -1, "com.expedia.bookings.androidcommon.composer.DiscoveryCollectionCarouselBlockComposer.Content.<anonymous> (DiscoveryCollectionCarouselBlockComposer.kt:43)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(888890444, true, new AnonymousClass1(block, modifier, onAction), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 384);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
