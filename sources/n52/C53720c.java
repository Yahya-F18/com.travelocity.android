package n52;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2022k0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import du3.C23268a;
import ge.EgdsStandardBadge;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import p307i2.C33519j;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsJourneyHeaderInformation;
import qq1.C62927i0;
import s72.C68042r;
import tz2.InterfaceC74590v;
import vb3.EnumC77608b;
import xv3.InterfaceC84103o0;

/* compiled from: FlightsJourneyHeaderInformation.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a=\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", Element.JSON_PROPERTY_KEY, "Lwr/f9;", "data", "Lkotlin/Function0;", "", "action", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;ILwr/f9;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n52.c */
/* loaded from: classes19.dex */
public final class C53720c {

    /* compiled from: FlightsJourneyHeaderInformation.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: n52.c$a */
    public static final class a implements Function3<InterfaceC2022k0, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsJourneyHeaderInformation f215191d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f215192e;

        public a(FlightsJourneyHeaderInformation flightsJourneyHeaderInformation, Function0<Unit> function0) {
            this.f215191d = flightsJourneyHeaderInformation;
            this.f215192e = function0;
        }

        /* renamed from: a */
        public final void m168381a(InterfaceC2022k0 FlowRow, InterfaceC3048a interfaceC3048a, int i14) {
            ArrayList arrayList;
            Unit unit;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Intrinsics.checkNotNullParameter(FlowRow, "$this$FlowRow");
            if ((i14 & 17) == 16 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-30434234, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsJourneyHeaderInformation.FlightsJourneyHeaderInformation.<anonymous>.<anonymous> (FlightsJourneyHeaderInformation.kt:60)");
            }
            interfaceC3048a2.mo12271u(-672756594);
            List<FlightsJourneyHeaderInformation.HeaderInformation> listM0 = CollectionsKt.m123343m0(this.f215191d.m254163b(), 1);
            Function0<Unit> function0 = this.f215192e;
            ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM0, 10));
            for (FlightsJourneyHeaderInformation.HeaderInformation headerInformation : listM0) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
                C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a2, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7563G);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2044s c2044s = C2044s.f10280a;
                C62927i0.m195871c(C3519q2.m15206a(companion, "FlightsDetailsAndFaresSections"), headerInformation.getEgdsTextWrapper(), um0.f202305l, function0, null, 0, 0, new AbstractC52073a.c(null, null, C33519j.INSTANCE.m99527c(), null, 11, null), companion2.m12809l(), interfaceC3048a, (AbstractC52073a.c.f208127f << 21) | 100663686, 112);
                interfaceC3048a2 = interfaceC3048a;
                interfaceC3048a2.mo12244l();
                arrayList2.add(Unit.f159932a);
            }
            interfaceC3048a2.mo12262r();
            List<FlightsJourneyHeaderInformation.JourneyHeaderInformation> listM254164c = this.f215191d.m254164c();
            if (listM254164c != null) {
                List<FlightsJourneyHeaderInformation.JourneyHeaderInformation> list = listM254164c;
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    List<FlightsJourneyHeaderInformation.Badge> listM254171a = ((FlightsJourneyHeaderInformation.JourneyHeaderInformation) it.next()).m254171a();
                    interfaceC3048a2.mo12271u(-672732168);
                    if (listM254171a == null) {
                        arrayList = null;
                    } else {
                        List<FlightsJourneyHeaderInformation.Badge> list2 = listM254171a;
                        arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                        Iterator<T> it4 = list2.iterator();
                        while (it4.hasNext()) {
                            EgdsStandardBadge egdsStandardBadge = ((FlightsJourneyHeaderInformation.Badge) it4.next()).getEgdsBadge().getEgdsStandardBadge();
                            interfaceC3048a2.mo12271u(1788266719);
                            if (egdsStandardBadge == null) {
                                unit = null;
                            } else {
                                C35325f.m105605c(C3519q2.m15206a(Modifier.INSTANCE, "Sustainability-Badge"), egdsStandardBadge, EnumC77608b.f316456j, interfaceC3048a2, 390, 0);
                                unit = Unit.f159932a;
                            }
                            interfaceC3048a.mo12262r();
                            arrayList.add(unit);
                            interfaceC3048a2 = interfaceC3048a;
                        }
                    }
                    interfaceC3048a.mo12262r();
                    arrayList3.add(arrayList);
                    interfaceC3048a2 = interfaceC3048a;
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2022k0 interfaceC2022k0, InterfaceC3048a interfaceC3048a, Integer num) {
            m168381a(interfaceC2022k0, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsJourneyHeaderInformation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDetailsAndFares.flightsJourneyHeaderInformation.FlightsJourneyHeaderInformationKt$FlightsJourneyHeaderInformation$1$3$1", m123675f = "FlightsJourneyHeaderInformation.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: n52.c$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215193d;

        /* renamed from: e */
        public final /* synthetic */ FlightsJourneyHeaderInformation f215194e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f215195f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FlightsJourneyHeaderInformation flightsJourneyHeaderInformation, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f215194e = flightsJourneyHeaderInformation;
            this.f215195f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f215194e, this.f215195f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215193d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsJourneyHeaderInformation.DisplayAnalytic> listM254162a = this.f215194e.m254162a();
            if (listM254162a != null) {
                InterfaceC74590v interfaceC74590v = this.f215195f;
                Iterator<T> it = listM254162a.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, ((FlightsJourneyHeaderInformation.DisplayAnalytic) it.next()).getClientSideAnalytics());
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m168378c(androidx.compose.p019ui.Modifier r28, int r29, @org.jetbrains.annotations.NotNull final p714wr.FlightsJourneyHeaderInformation r30, kotlin.jvm.functions.Function0<kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 612
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: n52.C53720c.m168378c(androidx.compose.ui.Modifier, int, wr.f9, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m168379d(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241667v(semantics);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m168380e(Modifier modifier, int i14, FlightsJourneyHeaderInformation flightsJourneyHeaderInformation, Function0 function0, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m168378c(modifier, i14, flightsJourneyHeaderInformation, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
