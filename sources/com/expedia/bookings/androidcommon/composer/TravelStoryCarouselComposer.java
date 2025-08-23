package com.expedia.bookings.androidcommon.composer;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.action.StoriesCarouselAction;
import com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.tracking.TravelStoryTracking;
import com.expedia.bookings.androidcommon.uilistitem.TravelStoryCarouselItem;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Map;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C77051c0;
import kotlin.C77054d0;
import kotlin.EnumC77065h;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p353jl.TravelStoryCarouselQuery;
import p658v0.C76975c;
import rz2.C66903q;

/* compiled from: TravelStoryCarouselComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/TravelStoryCarouselComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/TravelStoryCarouselItem;", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "travelStoryTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/TravelStoryCarouselItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/tracking/TravelStoryTracking;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelStoryCarouselComposer extends AbstractBlockComposer<TravelStoryCarouselItem> {
    public static final int $stable = 0;

    @NotNull
    private final TravelStoryTracking travelStoryTracking;

    public TravelStoryCarouselComposer(@NotNull TravelStoryTracking travelStoryTracking) {
        Intrinsics.checkNotNullParameter(travelStoryTracking, "travelStoryTracking");
        this.travelStoryTracking = travelStoryTracking;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((TravelStoryCarouselItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull TravelStoryCarouselItem block, @NotNull Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull final Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1800414340);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1800414340, i14, -1, "com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer.Content (TravelStoryCarouselComposer.kt:28)");
        }
        final TravelStoryCarouselQuery.TravelStoryCarousel travelStoryCarousel = block.getData().getTravelStoryCarousel();
        Function0.m31516e(C76975c.m241308e(-1935691362, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer.Content.1

            /* compiled from: TravelStoryCarouselComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ TravelStoryCarouselQuery.TravelStoryCarousel $carousel;
                final /* synthetic */ Function1<Object, Unit> $onAction;

                public AnonymousClass1(TravelStoryCarouselQuery.TravelStoryCarousel travelStoryCarousel, Function1<Object, Unit> function1) {
                    this.$carousel = travelStoryCarousel;
                    this.$onAction = function1;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$4$lambda$1$lambda$0(Function1 function1, String videoId, int i14) {
                    Intrinsics.checkNotNullParameter(videoId, "videoId");
                    function1.invoke(new StoriesCarouselAction(videoId, i14, EnumC77065h.f313060f));
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$4$lambda$3$lambda$2(Function1 function1, TravelStoryCarouselQuery.TravelStoryCarousel travelStoryCarousel, String link) {
                    Intrinsics.checkNotNullParameter(link, "link");
                    function1.invoke(new StoriesCarouselAction(C77054d0.INSTANCE.m241744a(link), travelStoryCarousel.m110742a().size(), EnumC77065h.f313061g));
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
                        C3049b.m12472S(1975821918, i14, -1, "com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer.Content.<anonymous>.<anonymous> (TravelStoryCarouselComposer.kt:34)");
                    }
                    final TravelStoryCarouselQuery.TravelStoryCarousel travelStoryCarousel = this.$carousel;
                    if (travelStoryCarousel != null) {
                        final Function1<Object, Unit> function1 = this.$onAction;
                        InterfaceC2006f1 interfaceC2006f1M7338a = C1998d1.m7338a(C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b));
                        interfaceC3048a.mo12271u(1765013315);
                        boolean zMo12268t = interfaceC3048a.mo12268t(function1);
                        Object objMo12199O = interfaceC3048a.mo12199O();
                        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function2() { // from class: com.expedia.bookings.androidcommon.composer.z0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TravelStoryCarouselComposer.C101121.AnonymousClass1.invoke$lambda$4$lambda$1$lambda$0(function1, (String) obj, ((Integer) obj2).intValue());
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O);
                        }
                        Function2 function2 = (Function2) objMo12199O;
                        interfaceC3048a.mo12262r();
                        interfaceC3048a.mo12271u(1765026502);
                        boolean zMo12268t2 = interfaceC3048a.mo12268t(function1) | interfaceC3048a.mo12203Q(travelStoryCarousel);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.a1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TravelStoryCarouselComposer.C101121.AnonymousClass1.invoke$lambda$4$lambda$3$lambda$2(function1, travelStoryCarousel, (String) obj);
                                }
                            };
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C77051c0.m241703N(interfaceC2006f1M7338a, travelStoryCarousel, function2, (Function1) objMo12199O2, interfaceC3048a, TravelStoryCarouselQuery.TravelStoryCarousel.f142212g << 3, 0);
                    }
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
                    C3049b.m12472S(-1935691362, i15, -1, "com.expedia.bookings.androidcommon.composer.TravelStoryCarouselComposer.Content.<anonymous> (TravelStoryCarouselComposer.kt:31)");
                }
                C53482q.m167585a(C66903q.m209722U().m167645d(TravelStoryCarouselComposer.this.travelStoryTracking), C76975c.m241308e(1975821918, true, new AnonymousClass1(travelStoryCarousel, onAction), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }, interfaceC3048a, 54), interfaceC3048a, 6);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
    }
}
