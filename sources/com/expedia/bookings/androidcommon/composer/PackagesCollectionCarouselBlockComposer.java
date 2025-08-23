package com.expedia.bookings.androidcommon.composer;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import b02.CollectionTabCarouselUIConfiguration;
import com.expedia.bookings.androidcommon.action.PackagesCollectionCarouselAction;
import com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.PackagesCollectionCarouselItem;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m02.C45811t2;
import m02.InterfaceC45746d1;
import ma.AbstractC46506w0;
import md0.CollectionPaginationContextInput;
import md0.DestinationInput;
import md0.PageContextInput;
import md0.PrimaryPropertyCriteriaInput;
import md0.PropertySearchCriteriaInput;
import md0.s73;
import n02.InterfaceC53526a;
import na3.AbstractC53901a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import xp1.C83579g;

/* compiled from: PackagesCollectionCarouselBlockComposer.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0003\u0010\u0004JG\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\r0\fH\u0015¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/PackagesCollectionCarouselBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/PackagesCollectionCarouselItem;", "<init>", "()V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/PackagesCollectionCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PackagesCollectionCarouselBlockComposer extends AbstractBlockComposer<PackagesCollectionCarouselItem> {
    public static final int $stable = 0;

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((PackagesCollectionCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final PackagesCollectionCarouselItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(-1852597202);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1852597202, i14, -1, "com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer.Content (PackagesCollectionCarouselBlockComposer.kt:30)");
        }
        C83579g.m263434e(s73.f199655m, block.isFnFVersion(), C76975c.m241308e(-1826669891, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer.Content.1

            /* compiled from: PackagesCollectionCarouselBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ PackagesCollectionCarouselItem $block;
                final /* synthetic */ Modifier $modifier;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(PackagesCollectionCarouselItem packagesCollectionCarouselItem, Modifier modifier, Function1<Object, Unit> function1) {
                    this.$block = packagesCollectionCarouselItem;
                    this.$modifier = modifier;
                    this.$onAction = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(Function1 function1, InterfaceC53526a it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    function1.invoke(new PackagesCollectionCarouselAction.Analytics(it));
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(Function1 function1, InterfaceC45746d1 it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    function1.invoke(new PackagesCollectionCarouselAction.Interaction(it));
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
                        C3049b.m12472S(-922471915, i14, -1, "com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer.Content.<anonymous>.<anonymous> (PackagesCollectionCarouselBlockComposer.kt:36)");
                    }
                    String collectionId = this.$block.getCollectionId();
                    AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                    AbstractC46506w0.Present presentM146518b = companion.m146518b(Integer.valueOf(this.$block.getCollectionItemsPerGroupPageSize()));
                    AbstractC46506w0.Present presentM146518b2 = companion.m146518b(Integer.valueOf(this.$block.getCollectionGroupsPageSize()));
                    AbstractC46506w0.Present presentM146518b3 = companion.m146518b(Boolean.valueOf(this.$block.getHideCollectionHeaderSubTitle()));
                    CollectionPaginationContextInput collectionPaginationContextInput = new CollectionPaginationContextInput(companion.m146518b(100), null, companion.m146518b(80), 2, null);
                    AbstractC46506w0.a aVar = AbstractC46506w0.a.f186573b;
                    AbstractC46506w0.Present presentM146518b4 = companion.m146518b(new PageContextInput(null, null, companion.m146518b(new PropertySearchCriteriaInput(new PrimaryPropertyCriteriaInput(aVar, new DestinationInput(null, null, null, null, null, null, null, 127, null), aVar, C41063f.m123527n()), aVar)), 3, null));
                    CollectionTabCarouselUIConfiguration.Companion companion2 = CollectionTabCarouselUIConfiguration.INSTANCE;
                    C18518c c18518c = C18518c.f60317a;
                    int i15 = C18518c.f60318b;
                    CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfigurationM26337a = companion2.m26337a(c18518c.m48144E5(interfaceC3048a, i15), new AbstractC53901a.a(c18518c.m48247R4(interfaceC3048a, i15), null), c18518c.m48144E5(interfaceC3048a, i15), false, interfaceC3048a, (AbstractC53901a.a.f216054e << 3) | 27648, 0);
                    Modifier modifier = this.$modifier;
                    interfaceC3048a.mo12271u(564752890);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function1 = this.$onAction;
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.v
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCollectionCarouselBlockComposer.C101021.AnonymousClass1.invoke$lambda$1$lambda$0(function1, (InterfaceC53526a) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function12 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(564755456);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onAction);
                    final Function1<Object, Unit> function13 = this.$onAction;
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.w
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PackagesCollectionCarouselBlockComposer.C101021.AnonymousClass1.invoke$lambda$3$lambda$2(function13, (InterfaceC45746d1) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C45811t2.m144289b(collectionId, null, presentM146518b4, collectionPaginationContextInput, presentM146518b2, presentM146518b, presentM146518b3, null, null, null, false, null, null, null, modifier, collectionTabCarouselUIConfigurationM26337a, function12, (Function1) objMo12199O2, interfaceC3048a, 0, CollectionTabCarouselUIConfiguration.f30796f << 15, 16258);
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
                    C3049b.m12472S(-1826669891, i15, -1, "com.expedia.bookings.androidcommon.composer.PackagesCollectionCarouselBlockComposer.Content.<anonymous> (PackagesCollectionCarouselBlockComposer.kt:35)");
                }
                C33416e.f126056a.m99020b(C76975c.m241308e(-922471915, true, new AnonymousClass1(block, modifier, onAction), interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 390);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
