package com.expedia.bookings.androidcommon.composer;

import ak1.C1245a;
import ak1.InterfaceC1248d;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer;
import com.expedia.bookings.androidcommon.template.block.Block;
import com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer;
import com.expedia.bookings.androidcommon.tracking.TravelShopTracking;
import com.expedia.bookings.androidcommon.uilistitem.DestinationTravelShopItem;
import hz2.C33416e;
import iz2.InterfaceC35841c;
import java.util.Map;
import jy1.C38439e;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import p412ln.TravelShopCollectionsQuery;
import p658v0.C76975c;
import rz2.C66903q;
import uz2.AbstractC76863d;

/* compiled from: TravelShopBlockComposer.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006JG\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u000f0\u000eH\u0015¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/composer/TravelShopBlockComposer;", "Lcom/expedia/bookings/androidcommon/template/block/composer/AbstractBlockComposer;", "Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;", "Lcom/expedia/bookings/androidcommon/tracking/TravelShopTracking;", "travelShopTracking", "<init>", "(Lcom/expedia/bookings/androidcommon/tracking/TravelShopTracking;)V", "block", "Landroidx/compose/ui/Modifier;", "modifier", "", "", "", "additionalContextArgs", "Lkotlin/Function1;", "", "onAction", "Content", "(Lcom/expedia/bookings/androidcommon/uilistitem/DestinationTravelShopItem;Landroidx/compose/ui/Modifier;Ljava/util/Map;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lcom/expedia/bookings/androidcommon/tracking/TravelShopTracking;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelShopBlockComposer extends AbstractBlockComposer<DestinationTravelShopItem> {
    public static final int $stable = 0;

    @NotNull
    private final TravelShopTracking travelShopTracking;

    public TravelShopBlockComposer(@NotNull TravelShopTracking travelShopTracking) {
        Intrinsics.checkNotNullParameter(travelShopTracking, "travelShopTracking");
        this.travelShopTracking = travelShopTracking;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.composer.AbstractBlockComposer
    public /* bridge */ /* synthetic */ void Content(Block block, Modifier modifier, Map map, Function1 function1, InterfaceC3048a interfaceC3048a, int i14) {
        Content((DestinationTravelShopItem) block, modifier, (Map<String, ? extends Object>) map, (Function1<Object, Unit>) function1, interfaceC3048a, i14);
    }

    public void Content(@NotNull final DestinationTravelShopItem block, @NotNull final Modifier modifier, @NotNull Map<String, ? extends Object> additionalContextArgs, @NotNull Function1<Object, Unit> onAction, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(block, "block");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        Intrinsics.checkNotNullParameter(additionalContextArgs, "additionalContextArgs");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        interfaceC3048a.mo12271u(1121736615);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1121736615, i14, -1, "com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer.Content (TravelShopBlockComposer.kt:26)");
        }
        C33416e.f126056a.m99020b(C76975c.m241308e(1636827903, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer.Content.1

            /* compiled from: TravelShopBlockComposer.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer$Content$1$1, reason: invalid class name */
            public static final class AnonymousClass1 implements Function2<InterfaceC3048a, Integer, Unit> {
                final /* synthetic */ DestinationTravelShopItem $block;
                final /* synthetic */ Modifier $modifier;

                public AnonymousClass1(DestinationTravelShopItem destinationTravelShopItem, Modifier modifier) {
                    this.$block = destinationTravelShopItem;
                    this.$modifier = modifier;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$1$lambda$0(InterfaceC1248d interfaceC1248d, String it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    interfaceC1248d.mo3800a(HttpUrl.INSTANCE.get(it).encodedPath());
                    return Unit.f159932a;
                }

                /* JADX INFO: Access modifiers changed from: private */
                public static final Unit invoke$lambda$3$lambda$2(InterfaceC35841c it) {
                    Intrinsics.checkNotNullParameter(it, "it");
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
                        C3049b.m12472S(-1906985025, i14, -1, "com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer.Content.<anonymous>.<anonymous> (TravelShopBlockComposer.kt:31)");
                    }
                    final InterfaceC1248d<String> interfaceC1248dM3799a = C1245a.m3799a(interfaceC3048a, 0);
                    AbstractC76863d<TravelShopCollectionsQuery.Data> data = this.$block.getData();
                    boolean canShowLink = this.$block.getCanShowLink();
                    Modifier modifier = this.$modifier;
                    interfaceC3048a.mo12271u(1035465402);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC1248dM3799a);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.x0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TravelShopBlockComposer.C101111.AnonymousClass1.invoke$lambda$1$lambda$0(interfaceC1248dM3799a, (String) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    Function1 function1 = (Function1) objMo12199O;
                    interfaceC3048a.mo12262r();
                    interfaceC3048a.mo12271u(1035468443);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: com.expedia.bookings.androidcommon.composer.y0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return TravelShopBlockComposer.C101111.AnonymousClass1.invoke$lambda$3$lambda$2((InterfaceC35841c) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    C38439e.m114989b(data, modifier, null, function1, (Function1) objMo12199O2, Boolean.valueOf(canShowLink), interfaceC3048a, AbstractC76863d.f311893d | 24576, 4);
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
                    C3049b.m12472S(1636827903, i15, -1, "com.expedia.bookings.androidcommon.composer.TravelShopBlockComposer.Content.<anonymous> (TravelShopBlockComposer.kt:28)");
                }
                C53482q.m167585a(C66903q.m209722U().m167645d(TravelShopBlockComposer.this.travelShopTracking), C76975c.m241308e(-1906985025, true, new AnonymousClass1(block, modifier), interfaceC3048a2, 54), interfaceC3048a2, C53504v1.f214261i | 48);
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
