package pw2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3685s;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import np0.Event;
import np0.TripItemPresented;
import org.jetbrains.annotations.NotNull;
import ot2.C58339e;
import p307i2.C33529t;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pw2.C61431m5;
import re.IconFragment;
import s72.C68036l;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import u90.TripsUIItineraryBuilderHeadingCard;
import u90.TripsUIItineraryItem;
import u90.TripsUIItinerarySection;
import u90.TripsUIItinerarySuccessResponse;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIItinerarySuccessComponent.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a_\u0010\u000e\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aY\u0010\u0014\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00072\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\r\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0014\u0010\u0015\u001aA\u0010\u0017\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\t0\u00062\u0006\u0010\u0016\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00192\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007\u0012\u0004\u0012\u00020\t0\u0006H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u000f\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0013\u0010!\u001a\u00020 *\u00020\u001fH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006%²\u0006\u000e\u0010#\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010$\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "isFullScreen", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function1;", "", "Ltv2/l0;", "", "onSignals", "Lu90/c6;", "tripsUIItinerarySuccessResponse", "preferencesSet", "D", "(Landroidx/compose/ui/Modifier;Ljava/lang/Boolean;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function1;Lu90/c6;ZLandroidx/compose/runtime/a;II)V", "Lu90/h1;", "card", "Lu90/x5;", "sections", "p", "(Landroidx/compose/ui/Modifier;Lu90/h1;Ljava/util/List;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "section", "x", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lu90/x5;Landroidx/compose/runtime/a;II)V", "Lu90/x5$a;", "s", "(Lu90/x5$a;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/constraintlayout/compose/n;", "J", "()Landroidx/constraintlayout/compose/n;", "Lk50/c;", "Lnp0/b;", "Q", "(Lk50/c;)Lnp0/b;", "showExternalRestaurant", "isReplayCardVisible", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.m5 */
/* loaded from: classes2.dex */
public final class C61431m5 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.m5$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f244296d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f244297e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f244298f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f244297e = c3673l0;
            this.f244298f = function2;
            this.f244296d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f244297e.m15715g(interfaceC3048a, 8);
                this.f244298f.invoke(interfaceC3048a, Integer.valueOf((this.f244296d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.m5$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f244299d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f244299d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f244299d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.m5$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f244300d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f244301e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f244302f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f244301e = c3673l0;
            this.f244302f = function2;
            this.f244300d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f244301e.m15715g(interfaceC3048a, 8);
                this.f244302f.invoke(interfaceC3048a, Integer.valueOf((this.f244300d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.m5$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f244303d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3673l0 c3673l0) {
            super(1);
            this.f244303d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f244303d);
        }
    }

    /* compiled from: TripsUIItinerarySuccessComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.m5$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItinerarySection.SectionItem f244304d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f244305e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f244306f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f244307g;

        /* renamed from: h */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244308h;

        /* compiled from: TripsUIItinerarySuccessComponent.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItinerarySuccessComponentKt$TripsUIItinerarySectionCard$2$3$1$1", m123675f = "TripsUIItinerarySuccessComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: pw2.m5$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f244309d;

            /* renamed from: e */
            public final /* synthetic */ TripsUIItineraryItem f244310e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC74590v f244311f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TripsUIItineraryItem tripsUIItineraryItem, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f244310e = tripsUIItineraryItem;
                this.f244311f = interfaceC74590v;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f244310e, this.f244311f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f244309d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                TripsUIItineraryItem.ClickstreamAnalytics clickstreamAnalytics = this.f244310e.getClickstreamAnalytics();
                TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics = clickstreamAnalytics != null ? clickstreamAnalytics.getTripsUIClickstreamAnalytics() : null;
                if (tripsUIClickstreamAnalytics != null) {
                    this.f244311f.track(C61431m5.m191928Q(tripsUIClickstreamAnalytics), tripsUIClickstreamAnalytics.getPayload());
                }
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public e(TripsUIItinerarySection.SectionItem sectionItem, C20475j c20475j, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f244304d = sectionItem;
            this.f244305e = c20475j;
            this.f244306f = interfaceC53449i1;
            this.f244307g = interfaceC74590v;
            this.f244308h = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m191957i(InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241675z(semantics);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m191958k(InterfaceC53449i1 interfaceC53449i1) {
            C61431m5.m191950v(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m191959h(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3070c.c cVar;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1758351511, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItinerarySectionCard.<anonymous> (TripsUIItinerarySuccessComponent.kt:283)");
            }
            TripsUIItineraryItem tripsUIItineraryItem = this.f244304d.getTripsUIItinerarySectionItem().getTripsUIItineraryItem();
            if (tripsUIItineraryItem == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                    return;
                }
                return;
            }
            interfaceC3048a.mo12271u(340696019);
            IconFragment iconFragmentM191745i = C61364d1.m191745i(tripsUIItineraryItem);
            int iM213517a = C68036l.m213517a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragmentM191745i.getToken());
            EnumC59867a enumC59867a = EnumC59867a.f237977h;
            String description = iconFragmentM191745i.getDescription();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C3352y.m14165b(companion, "TripItineraryTimelineIcon"), "TripItineraryTimelineIcon");
            interfaceC3048a.mo12271u(-636943049);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.n5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61431m5.e.m191957i((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18470y.m46500a(iM213517a, enumC59867a, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), description, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            String title = tripsUIItineraryItem.getTitle();
            AbstractC52073a.c cVar2 = new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null);
            int iM99605c = C33529t.INSTANCE.m99605c();
            Modifier modifierM14165b = C3352y.m14165b(companion, "TripItineraryTimelineTitle");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18465v0.m46468a(title, cVar2, C3519q2.m15206a(C1998d1.m7352o(modifierM14165b, c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), "TripItineraryTimelineTitle"), iM99605c, 0, null, interfaceC3048a, (AbstractC52073a.c.f208127f << 3) | 3072, 48);
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            Modifier modifierM7352o = C1998d1.m7352o(C3352y.m14165b(companion, "TripItineraryThreeDotMenu"), c18518c.m48112A5(interfaceC3048a2, i15), 0.0f, 0.0f, 0.0f, 14, null);
            C20475j c20475j = this.f244305e;
            TripsUIItineraryItem.Menu menu = tripsUIItineraryItem.getMenu();
            C61428m2.m191891e(modifierM7352o, null, c20475j, menu != null ? menu.getTripsUIItineraryCardMenu() : null, interfaceC3048a2, C20475j.f70343e << 6, 2);
            Modifier modifierM15206a2 = C3519q2.m15206a(C1998d1.m7352o(C3352y.m14165b(companion, "TripsUIItineraryCard"), c18518c.m48112A5(interfaceC3048a2, i15), c18518c.m48120B5(interfaceC3048a2, i15), 0.0f, 0.0f, 12, null), "TripsUIItineraryCard");
            interfaceC3048a2.mo12271u(340745665);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f244306f;
            Object objMo12199O2 = interfaceC3048a2.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: pw2.o5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C61431m5.e.m191958k(interfaceC53449i1);
                    }
                };
                interfaceC3048a2.mo12187I(objMo12199O2);
            }
            interfaceC3048a2.mo12262r();
            Modifier modifierM182576b = C58339e.m182576b(modifierM15206a2, null, (Function0) objMo12199O2, 1, null);
            TripsUIItinerarySection.SectionItem sectionItem = this.f244304d;
            InterfaceC74590v interfaceC74590v = this.f244307g;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f244308h;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f244306f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM182576b);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048a2.mo12271u(-636904156);
            if (C61431m5.m191949u(interfaceC53449i12)) {
                interfaceC3048a2.mo12271u(-636902357);
                boolean zMo12203Q = interfaceC3048a2.mo12203Q(tripsUIItineraryItem) | interfaceC3048a2.mo12203Q(interfaceC74590v);
                Object objMo12199O3 = interfaceC3048a2.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                    cVar = null;
                    objMo12199O3 = new a(tripsUIItineraryItem, interfaceC74590v, null);
                    interfaceC3048a2.mo12187I(objMo12199O3);
                } else {
                    cVar = null;
                }
                interfaceC3048a2.mo12262r();
                C90423g0.m167427g(sectionItem, (Function2) objMo12199O3, interfaceC3048a2, 0);
                C61493w4.m192029c(sectionItem, C2043r1.m7573h(C2043r1.m7561E(companion, cVar, false, 3, cVar), 0.0f, 1, cVar), function1, null, interfaceC3048a, 48, 8);
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            C2809s0.m11172a(C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7557A(C3352y.m14165b(companion, "TripItineraryTimelineLine"), c18518c.m48396k4(interfaceC3048a2, i15)), 0.0f, c18518c.m48120B5(interfaceC3048a2, i15), 0.0f, 0.0f, 13, null), "TripItineraryTimelineLine"), C18516a.f60310a.m47042Ll(interfaceC3048a2, C18516a.f60311b), 0.0f, 0.0f, interfaceC3048a2, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m191959h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m191912A(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: B */
    public static final Unit m191913B(InterfaceC53449i1 interfaceC53449i1) {
        m191912A(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m191914C(Modifier modifier, Function1 function1, TripsUIItinerarySection tripsUIItinerarySection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m191952x(modifier, function1, tripsUIItinerarySection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x023b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:137:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0134  */
    @kotlin.Deprecated
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191915D(androidx.compose.p019ui.Modifier r32, java.lang.Boolean r33, androidx.compose.foundation.ScrollState r34, kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final u90.TripsUIItinerarySuccessResponse r36, final boolean r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 759
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61431m5.m191915D(androidx.compose.ui.Modifier, java.lang.Boolean, androidx.compose.foundation.ScrollState, kotlin.jvm.functions.Function1, u90.c6, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: E */
    public static final Unit m191916E(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m191917F(Modifier modifier, Boolean bool, ScrollState scrollState, Function1 function1, TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m191915D(modifier, bool, scrollState, function1, tripsUIItinerarySuccessResponse, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final InterfaceC3676n m191921J() {
        return ConstraintLayoutKt.m15565a(new Function1() { // from class: pw2.l5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191922K((C3685s) obj);
            }
        });
    }

    /* renamed from: K */
    public static final Unit m191922K(C3685s ConstraintSet) {
        Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
        final C3662g c3662gM15778p = ConstraintSet.m15778p("TripItineraryTimelineIcon");
        final C3662g c3662gM15778p2 = ConstraintSet.m15778p("TripItineraryTimelineTitle");
        final C3662g c3662gM15778p3 = ConstraintSet.m15778p("TripItineraryThreeDotMenu");
        C3662g c3662gM15778p4 = ConstraintSet.m15778p("TripItineraryTimelineLine");
        final C3662g c3662gM15778p5 = ConstraintSet.m15778p("TripsUIItineraryCard");
        ConstraintSet.m15777o(c3662gM15778p, new Function1() { // from class: pw2.y4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191923L(c3662gM15778p2, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p2, new Function1() { // from class: pw2.z4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191924M(c3662gM15778p, c3662gM15778p3, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p3, new Function1() { // from class: pw2.a5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191925N(c3662gM15778p2, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p5, new Function1() { // from class: pw2.b5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191926O(c3662gM15778p2, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p4, new Function1() { // from class: pw2.c5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C61431m5.m191927P(c3662gM15778p5, c3662gM15778p, (C3660f) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m191923L(C3662g c3662g, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m191924M(C3662g c3662g, C3662g c3662g2, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), c3662g.getEnd(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), c3662g2.getStart(), 0.0f, 0.0f, 6, null);
        constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m191925N(C3662g c3662g, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m191926O(C3662g c3662g, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m191927P(C3662g c3662g, C3662g c3662g2, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), c3662g2.getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), c3662g2.getEnd(), 0.0f, 0.0f, 6, null);
        constrain.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final TripItemPresented m191928Q(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new TripItemPresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x010e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01ca  */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191944p(androidx.compose.p019ui.Modifier r25, final u90.TripsUIItineraryBuilderHeadingCard r26, @org.jetbrains.annotations.NotNull final java.util.List<u90.TripsUIItinerarySection> r27, kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r28, final boolean r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61431m5.m191944p(androidx.compose.ui.Modifier, u90.h1, java.util.List, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m191945q(Modifier modifier, TripsUIItineraryBuilderHeadingCard tripsUIItineraryBuilderHeadingCard, List list, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191944p(modifier, tripsUIItineraryBuilderHeadingCard, list, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m191946r(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[RETURN, SYNTHETIC] */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191947s(@org.jetbrains.annotations.NotNull final u90.TripsUIItinerarySection.SectionItem r18, androidx.compose.p019ui.Modifier r19, kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 676
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61431m5.m191947s(u90.x5$a, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m191948t(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final boolean m191949u(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: v */
    public static final void m191950v(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: w */
    public static final Unit m191951w(TripsUIItinerarySection.SectionItem sectionItem, Modifier modifier, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m191947s(sectionItem, modifier, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0338  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:115:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x01ba  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m191952x(androidx.compose.p019ui.Modifier r34, kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final u90.TripsUIItinerarySection r36, androidx.compose.runtime.InterfaceC3048a r37, final int r38, final int r39) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 848
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61431m5.m191952x(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, u90.x5, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m191953y(List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final boolean m191954z(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }
}
