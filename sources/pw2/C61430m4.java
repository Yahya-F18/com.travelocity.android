package pw2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import tv2.AbstractC74249l0;
import tv2.C74255o0;
import u90.TripsUIItineraryAIRecommendationsActionSwitch;
import u90.TripsUIItineraryBuilderPreferencesSelectionAction;
import u90.TripsUIItineraryBuilderRecommendationsErrorCard;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUIItineraryBuilderPreferencesErrorCard.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\"\u0018\u0010\n\u001a\u00020\u0007*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\"\u001a\u0010\u000e\u001a\u0004\u0018\u00010\u000b*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r\"\u001a\u0010\u0012\u001a\u0004\u0018\u00010\u000f*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Lu90/f3;", "card", "", "preferencesSet", "", "b", "(Lu90/f3;ZLandroidx/compose/runtime/a;I)V", "Lke/n;", PhoneLaunchActivity.TAG, "(Lu90/f3;)Lke/n;", "analytics", "Lu90/c1;", "h", "(Lu90/f3;)Lu90/c1;", "recommendationsSwitch", "Lu90/z1;", "g", "(Lu90/f3;)Lu90/z1;", "preferencesSwitch", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.m4 */
/* loaded from: classes2.dex */
public final class C61430m4 {

    /* compiled from: TripsUIItineraryBuilderPreferencesErrorCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderPreferencesErrorCardKt$TripsUIItineraryBuilderPreferencesErrorCard$1$1", m123675f = "TripsUIItineraryBuilderPreferencesErrorCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: pw2.m4$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f244291d;

        /* renamed from: e */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244292e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f244292e = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f244292e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f244291d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f244292e.invoke(C41062e.m123518e(C74255o0.f300043a));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIItineraryBuilderPreferencesErrorCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.m4$b */
    public static final class b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryBuilderRecommendationsErrorCard f244293d;

        /* renamed from: e */
        public final /* synthetic */ boolean f244294e;

        /* renamed from: f */
        public final /* synthetic */ Function1<List<? extends AbstractC74249l0<?>>, Unit> f244295f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard, boolean z14, Function1<? super List<? extends AbstractC74249l0<?>>, Unit> function1) {
            this.f244293d = tripsUIItineraryBuilderRecommendationsErrorCard;
            this.f244294e = z14;
            this.f244295f = function1;
        }

        /* renamed from: a */
        public final void m191911a(InterfaceC2006f1 contentPadding, InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2;
            Intrinsics.checkNotNullParameter(contentPadding, "contentPadding");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(contentPadding) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1601723024, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderPreferencesErrorCard.<anonymous> (TripsUIItineraryBuilderPreferencesErrorCard.kt:30)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(companion, contentPadding);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard = this.f244293d;
            boolean z14 = this.f244294e;
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1 = this.f244295f;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C61416k4.m191877s(tripsUIItineraryBuilderRecommendationsErrorCard.getGraphic().getUIGraphicFragment(), interfaceC3048a, 0);
            C2049t1.m7612a(C2043r1.m7569d(C2043r1.m7587v(companion, C18518c.f60317a.m48143E4(interfaceC3048a, C18518c.f60318b)), 0.0f, 1, null), interfaceC3048a, 0);
            TripsUIItineraryAIRecommendationsActionSwitch tripsUIItineraryAIRecommendationsActionSwitchM191910h = C61430m4.m191910h(tripsUIItineraryBuilderRecommendationsErrorCard);
            interfaceC3048a.mo12271u(1078367906);
            if (tripsUIItineraryAIRecommendationsActionSwitchM191910h == null) {
                interfaceC3048a2 = interfaceC3048a;
            } else {
                C61469s4.m192013f(c2038p1, tripsUIItineraryAIRecommendationsActionSwitchM191910h.getSwitch().getEgdsStandardSwitch(), tripsUIItineraryAIRecommendationsActionSwitchM191910h.getPrimer().getTripsUICreateTripItineraryTemplatePrimer(), tripsUIItineraryAIRecommendationsActionSwitchM191910h.getErrorToast().getTripsUIToast(), z14, function1, interfaceC3048a, 6);
                z14 = z14;
                function1 = function1;
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a2.mo12262r();
            TripsUIItineraryBuilderPreferencesSelectionAction tripsUIItineraryBuilderPreferencesSelectionActionM191909g = C61430m4.m191909g(tripsUIItineraryBuilderRecommendationsErrorCard);
            interfaceC3048a2.mo12271u(1078382279);
            if (tripsUIItineraryBuilderPreferencesSelectionActionM191909g != null) {
                C61342a0.m191613n(c2038p1, tripsUIItineraryBuilderPreferencesSelectionActionM191909g.getSwitch().getEgdsStandardSwitch(), tripsUIItineraryBuilderPreferencesSelectionActionM191909g.getSheet().getTripsUIItineraryBuilderPreferencesSheet(), z14, function1, interfaceC3048a2, 6);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m191911a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: b */
    public static final void m191904b(@NotNull final TripsUIItineraryBuilderRecommendationsErrorCard card, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(card, "card");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1910321246);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(card) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1910321246, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIItineraryBuilderPreferencesErrorCard (TripsUIItineraryBuilderPreferencesErrorCard.kt:21)");
            }
            Function1<List<? extends AbstractC74249l0<?>>, Unit> function1M191857B = C61416k4.m191857B(interfaceC3048aMo12172C, 0);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1442166905);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(function1M191857B);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(function1M191857B, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C61416k4.m191873o(C3519q2.m15206a(Modifier.INSTANCE, "TripsUIItineraryBuilderPreferencesErrorCard"), m191908f(card), C76975c.m241308e(-1601723024, true, new b(card, z14, function1M191857B), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 390, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.l4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61430m4.m191905c(card, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m191905c(TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m191904b(tripsUIItineraryBuilderRecommendationsErrorCard, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final ClientSideImpressionEventAnalytics m191908f(TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard) {
        return tripsUIItineraryBuilderRecommendationsErrorCard.getImpressionAnalytics().getClientSideImpressionEventAnalytics();
    }

    /* renamed from: g */
    public static final TripsUIItineraryBuilderPreferencesSelectionAction m191909g(TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard) {
        return tripsUIItineraryBuilderRecommendationsErrorCard.getAction().getTripsUIItineraryBuilderRecommendationsErrorAction().getTripsUIItineraryBuilderPreferencesSelectionAction();
    }

    /* renamed from: h */
    public static final TripsUIItineraryAIRecommendationsActionSwitch m191910h(TripsUIItineraryBuilderRecommendationsErrorCard tripsUIItineraryBuilderRecommendationsErrorCard) {
        return tripsUIItineraryBuilderRecommendationsErrorCard.getAction().getTripsUIItineraryBuilderRecommendationsErrorAction().getTripsUIItineraryAIRecommendationsActionSwitch();
    }
}
