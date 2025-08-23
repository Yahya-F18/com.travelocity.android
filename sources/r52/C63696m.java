package r52;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.io0;
import md0.um0;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p760y0.SnapshotStateMap;
import r52.C63696m;
import s72.C68026b;
import s72.C68027c;
import xv3.InterfaceC84103o0;
import za3.C87005e;

/* compiled from: FlightsDialogV2.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a?\u0010\n\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a+\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0003¢\u0006\u0004\b\u000e\u0010\u000f\u001a;\u0010\u0015\u001a\u00020\b2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Ly0/x;", "", "", "dialogState", "Lr52/g;", "data", "Lkotlin/Function1;", "", "", "dialogButtonClick", "k", "(Ly0/x;Lr52/g;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lr52/b;", "dialogFooterData", PhoneLaunchActivity.TAG, "(Lr52/b;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "Lr52/c;", "dialogButtonList", "Landroidx/compose/ui/Modifier;", "modifier", "h", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: r52.m */
/* loaded from: classes19.dex */
public final class C63696m {

    /* compiled from: FlightsDialogV2.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.internal.flightsDialog.FlightsDialogV2Kt$FlightsActionDialog$1$1", m123675f = "FlightsDialogV2.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: r52.m$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f254126d;

        /* renamed from: e */
        public final /* synthetic */ FlightsDialogData f254127e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(FlightsDialogData flightsDialogData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f254127e = flightsDialogData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f254127e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f254126d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f254127e.getFlightsDialogContent().getFlightsDialogAnalytics().m198270b().invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsDialogV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: r52.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FlightsDialogData f254128d;

        /* renamed from: e */
        public final /* synthetic */ Function1<Integer, Unit> f254129e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(FlightsDialogData flightsDialogData, Function1<? super Integer, Unit> function1) {
            this.f254128d = flightsDialogData;
            this.f254129e = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m198288h(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241667v(semantics);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m198289g(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            int i15;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(979041870, i14, -1, "com.eg.shareduicomponents.flights.internal.flightsDialog.FlightsActionDialog.<anonymous> (FlightsDialogV2.kt:53)");
            }
            FlightsDialogData flightsDialogData = this.f254128d;
            Function1<Integer, Unit> function1 = this.f254129e;
            Modifier.Companion companion = Modifier.INSTANCE;
            boolean z14 = false;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(2140314749);
            for (FlightsActionDialogContentData flightsActionDialogContentData : flightsDialogData.getFlightsDialogContent().m198262a()) {
                String heading = flightsActionDialogContentData.getHeading();
                interfaceC3048a.mo12271u(2140315646);
                if (heading != null) {
                    AbstractC52077e abstractC52077eM213495a = C68026b.m213495a(um0.f202304k);
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(-1910163167);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: r52.n
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C63696m.b.m198288h((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C18400a1.m45686b(heading, abstractC52077eM213495a, C77028m.m241498f(companion3, z14, (Function1) objMo12199O, 1, null), null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 248);
                    C2049t1.m7612a(C2043r1.m7574i(companion3, C18518c.f60317a.m48132D1(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(2140330072);
                if (!flightsActionDialogContentData.m198268b().isEmpty()) {
                    Iterator<T> it = flightsActionDialogContentData.m198268b().iterator();
                    while (it.hasNext()) {
                        C18400a1.m45686b((String) it.next(), C68027c.m213496a(io0.f193082h), null, null, false, null, null, 0, interfaceC3048a, AbstractC52077e.f208154a << 3, 252);
                        C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48108A1(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                    }
                }
                interfaceC3048a.mo12262r();
                z14 = false;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(2140346749);
            if (flightsDialogData.getFlightsDialogContent().getShouldShowDivider()) {
                Modifier.Companion companion4 = Modifier.INSTANCE;
                C18452r.m46347a(C2043r1.m7573h(companion4, 0.0f, 1, null), interfaceC3048a, 6);
                i15 = 0;
                C2049t1.m7612a(C2043r1.m7574i(companion4, C18518c.f60317a.m48108A1(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
            } else {
                i15 = 0;
            }
            interfaceC3048a.mo12262r();
            C63696m.m198278f(flightsDialogData.getFlightsDialogContent().getDialogFooterData(), function1, interfaceC3048a, i15);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m198289g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsDialogV2.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: r52.m$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f254130a;

        static {
            int[] iArr = new int[EnumC63684a.values().length];
            try {
                iArr[EnumC63684a.f254092e.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC63684a.f254091d.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f254130a = iArr;
        }
    }

    /* renamed from: f */
    public static final void m198278f(final DialogFooterData dialogFooterData, Function1<? super Integer, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function1<? super Integer, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-703536689);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogFooterData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-703536689, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDialog.DialogFooterV2 (FlightsDialogV2.kt:95)");
            }
            int i16 = c.f254130a[dialogFooterData.getButtonAlignment().ordinal()];
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(849005339);
                InterfaceC3070c.Companion companion = InterfaceC3070c.INSTANCE;
                InterfaceC3070c.c cVarM12806i = companion.m12806i();
                C2008g.e eVarM7435p = C2008g.f10113a.m7435p(C18518c.f60317a.m48513z1(interfaceC3048aMo12172C, C18518c.f60318b), companion.m12804g());
                Modifier.Companion companion2 = Modifier.INSTANCE;
                Modifier modifierM15206a = C3519q2.m15206a(companion2, "InlineButtons");
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7435p, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                function12 = function1;
                m198280h(dialogFooterData.m198260b(), function12, C2038p1.f10238a.mo7511a(companion2, 1.0f, true), interfaceC3048aMo12172C, i15 & 112, 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048aMo12172C.mo12271u(-2050824597);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(849669421);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                Modifier.Companion companion4 = Modifier.INSTANCE;
                Modifier modifierM15206a2 = C3519q2.m15206a(companion4, "StackedButtons");
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12804g, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a2);
                InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion5.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion5.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion5.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion5.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion5.m14362f());
                C2044s c2044s = C2044s.f10280a;
                function12 = function1;
                m198280h(dialogFooterData.m198260b(), function12, C2043r1.m7573h(companion4, 0.0f, 1, null), interfaceC3048aMo12172C, (i15 & 112) | 384, 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r52.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63696m.m198279g(dialogFooterData, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m198279g(DialogFooterData dialogFooterData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m198278f(dialogFooterData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m198280h(final java.util.List<r52.FlightDialogButton> r14, final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r15, androidx.compose.p019ui.Modifier r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 241
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: r52.C63696m.m198280h(java.util.List, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m198281i(List list, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m198280h(list, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m198282j(Function1 function1, int i14) {
        function1.invoke(Integer.valueOf(i14));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m198283k(@NotNull final SnapshotStateMap<String, Boolean> dialogState, @NotNull final FlightsDialogData data, @NotNull final Function1<? super Integer, Unit> dialogButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(dialogState, "dialogState");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(dialogButtonClick, "dialogButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-869201132);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(dialogState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(data) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(dialogButtonClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-869201132, i15, -1, "com.eg.shareduicomponents.flights.internal.flightsDialog.FlightsActionDialog (FlightsDialogV2.kt:40)");
            }
            final String dialogId = data.getDialogId();
            Boolean bool = dialogState.get(dialogId);
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.m123810e(bool, bool2)) {
                interfaceC3048aMo12172C.mo12271u(479642055);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new a(data, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(bool2, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                EnumC7989c sheetSize = data.getFlightsDialogContent().getSheetSize();
                int i17 = i15;
                AbstractC7990d.c cVar = new AbstractC7990d.c(false, C76975c.m241308e(979041870, true, new b(data, dialogButtonClick), interfaceC3048aMo12172C, 54), 1, null);
                interfaceC3048aMo12172C.mo12271u(479647551);
                boolean zMo12268t = (i16 == 32) | ((i17 & 14) == 4) | interfaceC3048aMo12172C.mo12268t(dialogId);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: r52.h
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63696m.m198284l(data, dialogState, dialogId);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87005e.m273033a(cVar, null, false, sheetSize, (Function0) objMo12199O2, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: r52.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63696m.m198285m(dialogState, data, dialogButtonClick, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m198284l(FlightsDialogData flightsDialogData, SnapshotStateMap snapshotStateMap, String str) {
        flightsDialogData.getFlightsDialogContent().getFlightsDialogAnalytics().m198269a().invoke();
        snapshotStateMap.put(str, Boolean.FALSE);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m198285m(SnapshotStateMap snapshotStateMap, FlightsDialogData flightsDialogData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m198283k(snapshotStateMap, flightsDialogData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
