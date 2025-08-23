package com.expedia.flights.results.recyclerView.viewHolders;

import android.content.Context;
import android.net.Uri;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1817i;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.android.design.extensions.ContextExtensionsKt;
import com.expedia.bookings.androidcommon.navigation.DeepLinkIntentFactory;
import com.expedia.bookings.data.flights.FlightSearchCriteriaExtKt;
import com.expedia.bookings.utils.theme.AppThemeKt;
import com.expedia.flights.data.PackageCrossSellState;
import com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder;
import com.expedia.flights.results.tracking.FlightsResultsTracking;
import h32.AbstractC31281d;
import h32.C31288g0;
import hz2.C33416e;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C76914j;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.MultiItemSearchContextInput;
import md0.xx0;
import md0.za0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p714wr.MultiItemFlightCrossSellPrimer;
import p727x4.C81550a;
import rz2.C66903q;

/* compiled from: PackageCrossSellBannerViewHolder.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ%\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0019R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/flights/results/recyclerView/viewHolders/PackageCrossSellBannerViewHolder;", "Lcom/expedia/flights/results/recyclerView/viewHolders/FlightsResultsViewHolder;", "Landroidx/compose/ui/platform/ComposeView;", "root", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "flightsResultsTracking", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "deepLinkIntentFactory", "<init>", "(Landroidx/compose/ui/platform/ComposeView;Lcom/expedia/flights/results/tracking/FlightsResultsTracking;Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;)V", "Lmd0/nd2;", "searchContext", "Lma/w0;", "Lmd0/za0;", "crossSellProductType", "", "CrossSellBannerVisibility", "(Lmd0/nd2;Lma/w0;Landroidx/compose/runtime/a;I)V", "", "data", "bind", "(Ljava/lang/Object;)V", "CrossSellBannerContent$flights_release", "(Ljava/lang/Object;Landroidx/compose/runtime/a;I)V", "CrossSellBannerContent", "Landroidx/compose/ui/platform/ComposeView;", "Lcom/expedia/flights/results/tracking/FlightsResultsTracking;", "Lcom/expedia/bookings/androidcommon/navigation/DeepLinkIntentFactory;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class PackageCrossSellBannerViewHolder extends FlightsResultsViewHolder {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkIntentFactory deepLinkIntentFactory;

    @NotNull
    private final FlightsResultsTracking flightsResultsTracking;

    @NotNull
    private final ComposeView root;

    /* compiled from: PackageCrossSellBannerViewHolder.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder$CrossSellBannerVisibility$1 */
    public static final class C149991 implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Context $context;
        final /* synthetic */ AbstractC46506w0<za0> $crossSellProductType;
        final /* synthetic */ MultiItemSearchContextInput $searchContext;
        final /* synthetic */ PackageCrossSellBannerViewHolder this$0;

        /* JADX WARN: Multi-variable type inference failed */
        public C149991(MultiItemSearchContextInput multiItemSearchContextInput, AbstractC46506w0<? extends za0> abstractC46506w0, Context context, PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder) {
            this.$searchContext = multiItemSearchContextInput;
            this.$crossSellProductType = abstractC46506w0;
            this.$context = context;
            this.this$0 = packageCrossSellBannerViewHolder;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(Context context, PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder, AbstractC31281d it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (!(it instanceof AbstractC31281d.a)) {
                throw new NoWhenBranchMatchedException();
            }
            DeepLinkIntentFactory deepLinkIntentFactory = packageCrossSellBannerViewHolder.deepLinkIntentFactory;
            Uri uri = Uri.parse(((AbstractC31281d.a) it).getAction().getResource().getValue());
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            context.startActivity(DeepLinkIntentFactory.DefaultImpls.create$default(deepLinkIntentFactory, context, uri, false, false, false, false, 56, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(912254437, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.CrossSellBannerVisibility.<anonymous> (PackageCrossSellBannerViewHolder.kt:94)");
            }
            MultiItemSearchContextInput multiItemSearchContextInput = this.$searchContext;
            AbstractC46506w0<za0> abstractC46506w0 = this.$crossSellProductType;
            Modifier modifierM6414b = C1817i.m6414b(Modifier.INSTANCE, null, null, 3, null);
            interfaceC3048a.mo12271u(-352398848);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.$context) | interfaceC3048a.mo12203Q(this.this$0);
            final Context context = this.$context;
            final PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder = this.this$0;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.flights.results.recyclerView.viewHolders.d1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PackageCrossSellBannerViewHolder.C149991.invoke$lambda$1$lambda$0(context, packageCrossSellBannerViewHolder, (AbstractC31281d) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C31288g0.m93278b(null, multiItemSearchContextInput, null, abstractC46506w0, null, null, null, false, null, null, null, modifierM6414b, (Function1) objMo12199O, interfaceC3048a, 0, 0, 2037);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PackageCrossSellBannerViewHolder(@NotNull ComposeView root, @NotNull FlightsResultsTracking flightsResultsTracking, @NotNull DeepLinkIntentFactory deepLinkIntentFactory) {
        super(root);
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(flightsResultsTracking, "flightsResultsTracking");
        Intrinsics.checkNotNullParameter(deepLinkIntentFactory, "deepLinkIntentFactory");
        this.root = root;
        this.flightsResultsTracking = flightsResultsTracking;
        this.deepLinkIntentFactory = deepLinkIntentFactory;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CrossSellBannerContent$lambda$6(PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder, Object obj, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packageCrossSellBannerViewHolder.CrossSellBannerContent$flights_release(obj, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    private final void CrossSellBannerVisibility(final MultiItemSearchContextInput multiItemSearchContextInput, final AbstractC46506w0<? extends za0> abstractC46506w0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1154192829);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(multiItemSearchContextInput) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1154192829, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.CrossSellBannerVisibility (PackageCrossSellBannerViewHolder.kt:87)");
            }
            C1811f.m6367g(true, null, C1836s.m6522o(C76914j.m240974n(300, 0, null, 6, null), 0.0f, 2, null), C1836s.m6524q(C76914j.m240974n(300, 0, null, 6, null), 0.0f, 2, null), null, C76975c.m241308e(912254437, true, new C149991(multiItemSearchContextInput, abstractC46506w0, (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), this), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 200070, 18);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.c1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageCrossSellBannerViewHolder.CrossSellBannerVisibility$lambda$7(this.f52239d, multiItemSearchContextInput, abstractC46506w0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CrossSellBannerVisibility$lambda$7(PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder, MultiItemSearchContextInput multiItemSearchContextInput, AbstractC46506w0 abstractC46506w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        packageCrossSellBannerViewHolder.CrossSellBannerVisibility(multiItemSearchContextInput, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    public final void CrossSellBannerContent$flights_release(@NotNull final Object data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ArrayList arrayList;
        String rawValue;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-139367929);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(this) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-139367929, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.CrossSellBannerContent (PackageCrossSellBannerViewHolder.kt:54)");
            }
            if (data instanceof PackageCrossSellState) {
                PackageCrossSellState packageCrossSellState = (PackageCrossSellState) data;
                if (packageCrossSellState.getAction() != null) {
                    interfaceC3048aMo12172C.mo12271u(1246949452);
                    boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(packageCrossSellState);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = packageCrossSellState.getAction().getMultiItemFlightCrossSellPrimer().getMultiItemFlightCrossSellPrimer();
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    MultiItemFlightCrossSellPrimer multiItemFlightCrossSellPrimer = (MultiItemFlightCrossSellPrimer) objMo12199O;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1246954629);
                    boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(multiItemFlightCrossSellPrimer);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = multiItemFlightCrossSellPrimer.getMultiItemSearchContext().getOnMultiItemSearchContext();
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    MultiItemFlightCrossSellPrimer.OnMultiItemSearchContext onMultiItemSearchContext = (MultiItemFlightCrossSellPrimer.OnMultiItemSearchContext) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1246959524);
                    boolean zMo12268t3 = interfaceC3048aMo12172C.mo12268t(onMultiItemSearchContext);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    za0 za0VarM163296a = null;
                    if (zMo12268t3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
                        List<MultiItemFlightCrossSellPrimer.Flight> listM255108b = onMultiItemSearchContext.m255108b();
                        if (listM255108b != null) {
                            List<MultiItemFlightCrossSellPrimer.Flight> list = listM255108b;
                            arrayList = new ArrayList(C41064g.m123540y(list, 10));
                            Iterator<T> it = list.iterator();
                            while (it.hasNext()) {
                                arrayList.add(FlightSearchCriteriaExtKt.map(((MultiItemFlightCrossSellPrimer.Flight) it.next()).getFlightSearchCriteria()));
                            }
                        } else {
                            arrayList = null;
                        }
                        Object multiItemSearchContextInput = new MultiItemSearchContextInput(null, companion.m146519c(arrayList), null, null, 13, null);
                        interfaceC3048aMo12172C.mo12187I(multiItemSearchContextInput);
                        objMo12199O3 = multiItemSearchContextInput;
                    }
                    MultiItemSearchContextInput multiItemSearchContextInput2 = (MultiItemSearchContextInput) objMo12199O3;
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC3048aMo12172C.mo12271u(1246971501);
                    boolean zMo12268t4 = interfaceC3048aMo12172C.mo12268t(multiItemFlightCrossSellPrimer);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12268t4 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                        AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
                        xx0 flightCrossSellProductType = multiItemFlightCrossSellPrimer.getFlightCrossSellProductType();
                        if (flightCrossSellProductType != null && (rawValue = flightCrossSellProductType.getRawValue()) != null) {
                            za0VarM163296a = za0.INSTANCE.m163296a(rawValue);
                        }
                        objMo12199O4 = companion2.m146519c(za0VarM163296a);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    CrossSellBannerVisibility(multiItemSearchContextInput2, (AbstractC46506w0) objMo12199O4, interfaceC3048aMo12172C, (i15 << 3) & 896);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.flights.results.recyclerView.viewHolders.b1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PackageCrossSellBannerViewHolder.CrossSellBannerContent$lambda$6(this.f52228d, data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @Override // com.expedia.flights.results.recyclerView.viewHolders.FlightsResultsViewHolder
    public void bind(@NotNull final Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.root.setContent(C76975c.m241306c(-413833371, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.1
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
                    C3049b.m12472S(-413833371, i14, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.<anonymous> (PackageCrossSellBannerViewHolder.kt:38)");
                }
                final PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder = PackageCrossSellBannerViewHolder.this;
                final Object obj = data;
                AppThemeKt.AppTheme(C76975c.m241308e(-67303920, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.1.1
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
                            C3049b.m12472S(-67303920, i15, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.<anonymous>.<anonymous> (PackageCrossSellBannerViewHolder.kt:39)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder2 = packageCrossSellBannerViewHolder;
                        final Object obj2 = obj;
                        c33416e.m99020b(C76975c.m241308e(200115640, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(200115640, i16, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.<anonymous>.<anonymous>.<anonymous> (PackageCrossSellBannerViewHolder.kt:40)");
                                }
                                Context context = packageCrossSellBannerViewHolder2.root.getContext();
                                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                                C53504v1[] c53504v1Arr = {C81550a.f337110a.m258236b(ContextExtensionsKt.getParentActivity(context)), C66903q.m209722U().m167645d(packageCrossSellBannerViewHolder2.flightsResultsTracking)};
                                final PackageCrossSellBannerViewHolder packageCrossSellBannerViewHolder3 = packageCrossSellBannerViewHolder2;
                                final Object obj3 = obj2;
                                C53482q.m167586b(c53504v1Arr, C76975c.m241308e(790915320, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.1.1.1.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a4, Integer num) {
                                        invoke(interfaceC3048a4, num.intValue());
                                        return Unit.f159932a;
                                    }

                                    public final void invoke(InterfaceC3048a interfaceC3048a4, int i17) {
                                        if ((i17 & 3) == 2 && interfaceC3048a4.mo12229d()) {
                                            interfaceC3048a4.mo12256p();
                                            return;
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(790915320, i17, -1, "com.expedia.flights.results.recyclerView.viewHolders.PackageCrossSellBannerViewHolder.bind.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PackageCrossSellBannerViewHolder.kt:45)");
                                        }
                                        packageCrossSellBannerViewHolder3.CrossSellBannerContent$flights_release(obj3, interfaceC3048a4, 0);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                    }
                                }, interfaceC3048a3, 54), interfaceC3048a3, C53504v1.f214261i | 48);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
    }
}
