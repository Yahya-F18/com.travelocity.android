package tw2;

import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import bb3.C6305f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import java.util.List;
import kd3.AbstractC40124b;
import kd3.EGDSTab;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ot2.C58344j;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import s72.C68042r;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uc0.SharedUIAndroid_TripListTabsQuery;
import uz2.AbstractC76863d;
import wc0.TripsUIListTabs;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripListTabs.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aW\u0010\f\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001a?\u0010\u0012\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\b0\u0006H\u0001¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0016²\u0006\f\u0010\u0015\u001a\u00020\u00148\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Luc0/a$b;", "state", "Lkotlin/Function1;", "", "", "onError", "", "selectedTabContent", "e", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ltw2/i;", "tripListTabsViewModel", "Lwc0/a;", "tabs", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ltw2/i;Lwc0/a;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/a;II)V", "Ltw2/b;", "selectedTab", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: tw2.g */
/* loaded from: classes2.dex */
public final class C74316g {

    /* compiled from: TripListTabs.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripListTabs.TripListTabsKt$TripListTabs$3$1", m123675f = "TripListTabs.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: tw2.g$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f300245d;

        /* renamed from: e */
        public final /* synthetic */ C74318i f300246e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIListTabs f300247f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<SelectedTab> f300248g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f300249h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C74318i c74318i, TripsUIListTabs tripsUIListTabs, InterfaceC53426d3<SelectedTab> interfaceC53426d3, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f300246e = c74318i;
            this.f300247f = tripsUIListTabs;
            this.f300248g = interfaceC53426d3;
            this.f300249h = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f300246e, this.f300247f, this.f300248g, this.f300249h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f300245d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f300246e.m234109o3(this.f300247f);
            TripsUIListTabs.Tab tab = (TripsUIListTabs.Tab) CollectionsKt.m123365x0(this.f300247f.m249522b(), C74316g.m234095h(this.f300248g).getIndex());
            if (tab != null) {
                C84037a.m264406c(this.f300249h, C74317h.m234104d(tab), null, 2, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripListTabs.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tw2.g$b */
    public static final class b implements Function4<InterfaceC1804c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f300250d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f300250d = function3;
        }

        /* renamed from: a */
        public final void m234100a(InterfaceC1804c AnimatedContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2136072499, i15, -1, "com.eg.shareduicomponents.trips.tripListTabs.TripListTabs.<anonymous> (TripListTabs.kt:101)");
            }
            this.f300250d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m234100a(interfaceC1804c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m234092e(Modifier modifier, @NotNull final InterfaceC53426d3<? extends AbstractC76863d<SharedUIAndroid_TripListTabsQuery.Data>> state, Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3, @NotNull final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> selectedTabContent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        final Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function32;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(selectedTabContent, "selectedTabContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1585608283);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(state) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(selectedTabContent) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            function32 = function3;
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier;
            Function3<? super Throwable, ? super InterfaceC3048a, ? super Integer, Unit> function3M234084a = i18 != 0 ? C74310a.f300224a.m234084a() : function3;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1585608283, i16, -1, "com.eg.shareduicomponents.trips.tripListTabs.TripListTabs (TripListTabs.kt:41)");
            }
            AbstractC76863d<SharedUIAndroid_TripListTabsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(1066790666);
                SharedUIAndroid_TripListTabsQuery.TripListTabs tripListTabs = ((SharedUIAndroid_TripListTabsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getTripListTabs();
                TripsUIListTabs tripsUIListTabs = tripListTabs != null ? tripListTabs.getTripsUIListTabs() : null;
                if (tripsUIListTabs != null) {
                    m234093f(modifier3, null, tripsUIListTabs, selectedTabContent, interfaceC3048aMo12172C, i16 & 7182, 2);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(1067078563);
                function3M234084a.invoke(((AbstractC76863d.Error) value).getThrowable(), interfaceC3048aMo12172C, Integer.valueOf((i16 >> 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1067143570);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
            function32 = function3M234084a;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tw2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74316g.m234094g(modifier2, state, function32, selectedTabContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final void m234093f(Modifier modifier, C74318i c74318i, @NotNull final TripsUIListTabs tabs, @NotNull final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> selectedTabContent, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        C74318i c74318i2;
        int i17;
        Modifier modifier3;
        final C74318i c74318i3;
        final InterfaceC53426d3 interfaceC53426d3;
        Object aVar;
        int i18;
        final C74318i c74318i4;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(selectedTabContent, "selectedTabContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(106491735);
        int i19 = i15 & 1;
        if (i19 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            if ((i15 & 2) == 0) {
                c74318i2 = c74318i;
                int i24 = interfaceC3048aMo12172C.mo12203Q(c74318i2) ? 32 : 16;
                i16 |= i24;
            } else {
                c74318i2 = c74318i;
            }
            i16 |= i24;
        } else {
            c74318i2 = c74318i;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tabs) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(selectedTabContent) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier4 = modifier2;
            c74318i4 = c74318i2;
        } else {
            interfaceC3048aMo12172C.mo12207S();
            if ((i14 & 1) == 0 || interfaceC3048aMo12172C.mo12259q()) {
                Modifier modifier5 = i19 != 0 ? Modifier.INSTANCE : modifier2;
                if ((i15 & 2) != 0) {
                    interfaceC3048aMo12172C.mo12197N(1729797275);
                    InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
                    if (interfaceC4101i1M258235a == null) {
                        throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                    }
                    AbstractC78835a defaultViewModelCreationExtras = interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b;
                    i17 = 6;
                    AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C74318i.class), interfaceC4101i1M258235a, null, null, defaultViewModelCreationExtras, interfaceC3048aMo12172C, 0, 0);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    interfaceC3048aMo12172C.mo12221Z();
                    c74318i2 = (C74318i) abstractC4086d1M258242e;
                    i16 &= -113;
                } else {
                    i17 = 6;
                }
                modifier3 = modifier5;
                c74318i3 = c74318i2;
            } else {
                interfaceC3048aMo12172C.mo12256p();
                if ((i15 & 2) != 0) {
                    i16 &= -113;
                }
                modifier3 = modifier2;
                c74318i3 = c74318i2;
                i17 = 6;
            }
            interfaceC3048aMo12172C.mo12189J();
            if (C3049b.m12463J()) {
                C3049b.m12472S(106491735, i16, -1, "com.eg.shareduicomponents.trips.tripListTabs.TripListTabs (TripListTabs.kt:67)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c74318i3.getSelectedTab(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(2112646722);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c74318i3) | interfaceC3048aMo12172C.mo12203Q(tabs) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M242495c) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                int i25 = i17;
                interfaceC53426d3 = interfaceC53426d3M242495c;
                i18 = i25;
                aVar = new a(c74318i3, tabs, interfaceC53426d3, interfaceC74590vM234673a, null);
                interfaceC3048aMo12172C.mo12187I(aVar);
            } else {
                int i26 = i17;
                interfaceC53426d3 = interfaceC53426d3M242495c;
                aVar = objMo12199O;
                i18 = i26;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) aVar, interfaceC3048aMo12172C, i18);
            Modifier modifierM15206a = C3519q2.m15206a(modifier3, "TripListTabs");
            AbstractC40124b.f fVar = AbstractC40124b.f.f156122f;
            List<EGDSTab> listM234107g = C74317h.m234107g(tabs);
            int index = m234095h(interfaceC53426d3).getIndex();
            interfaceC3048aMo12172C.mo12271u(2112660421);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) | interfaceC3048aMo12172C.mo12203Q(c74318i3) | interfaceC3048aMo12172C.mo12203Q(tabs) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: tw2.d
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74316g.m234096i(c74318i3, tabs, interfaceC74590vM234673a, interfaceC53426d3, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifier6 = modifier3;
            InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
            C6305f.m27639c(fVar, listM234107g, index, modifierM15206a, 0.0f, (Function1) objMo12199O2, interfaceC3048a2, AbstractC40124b.f.f156124h, 16);
            int index2 = m234095h(interfaceC53426d3).getIndex();
            String name = m234095h(interfaceC53426d3).getName();
            Integer numValueOf = Integer.valueOf(index2);
            interfaceC3048a2.mo12271u(2112673347);
            Object objMo12199O3 = interfaceC3048a2.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function1() { // from class: tw2.e
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C74316g.m234097j((InterfaceC1809e) obj);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O3);
            }
            interfaceC3048a2.mo12262r();
            C1802b.m6341a(numValueOf, null, (Function1) objMo12199O3, null, name, null, C76975c.m241308e(-2136072499, true, new b(selectedTabContent), interfaceC3048a2, 54), interfaceC3048a2, 1573248, 42);
            interfaceC3048aMo12172C = interfaceC3048a2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            c74318i4 = c74318i3;
            modifier4 = modifier6;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: tw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C74316g.m234098k(modifier4, c74318i4, tabs, selectedTabContent, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m234094g(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, Function3 function3, Function3 function32, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234092e(modifier, interfaceC53426d3, function3, function32, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final SelectedTab m234095h(InterfaceC53426d3<SelectedTab> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: i */
    public static final Unit m234096i(C74318i c74318i, TripsUIListTabs tripsUIListTabs, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, int i14) {
        if (i14 != m234095h(interfaceC53426d3).getIndex()) {
            c74318i.m234110p3(i14, tripsUIListTabs);
            C68042r.m213549l(interfaceC74590v, C74317h.m234103c(tripsUIListTabs.m249522b().get(i14)));
            C84037a.m264406c(interfaceC74590v, C74317h.m234104d(tripsUIListTabs.m249522b().get(i14)), null, 2, null);
        }
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: j */
    public static final C1827n m234097j(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return ((Number) AnimatedContent.mo6314b()).intValue() > ((Number) AnimatedContent.mo6316d()).intValue() ? C58344j.f232175a.m182588g() : C58344j.f232175a.m182589j();
    }

    /* renamed from: k */
    public static final Unit m234098k(Modifier modifier, C74318i c74318i, TripsUIListTabs tripsUIListTabs, Function3 function3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m234093f(modifier, c74318i, tripsUIListTabs, function3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
