package ig2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.pricesummary.AbstractC9428u1;
import com.p063eg.shareduicomponents.pricesummary.C9373h3;
import com.p063eg.shareduicomponents.pricesummary.EnumC9432v1;
import com.p063eg.shareduicomponents.pricesummary.EnumC9444y1;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryActionPatternObject;
import com.p063eg.shareduicomponents.pricesummary.PriceSummaryV2Config;
import du3.C23268a;
import ig2.C34472v7;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lg2.C43974a;
import md0.vr0;
import ni2.C55186f;
import ni2.C55212s;
import ni2.LodgingEnrichedMessageData;
import p497oy.AdditionalFeesSection;
import p497oy.Badge;
import p658v0.C76975c;
import sy.LodgingCategorizedUnit;
import sy.Offer;
import sy.PropertyUnit;
import sy.PropertyUnitCategorization;
import sy.RatePlan;
import tz2.InterfaceC74590v;
import vp1.C78193g;
import xv3.InterfaceC84103o0;

/* compiled from: RoomAddonsBottomSheet.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aE\u0010\n\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\bH\u0007¢\u0006\u0004\b\n\u0010\u000b\u001aA\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aY\u0010\u0017\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\u000e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a+\u0010\u001e\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u001b\u001a\u00020\u00022\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aS\u0010#\u001a\u00020\u00062\b\b\u0002\u0010\u0011\u001a\u00020\u00102\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0016\u001a\u00020\u00022\b\b\u0002\u0010\"\u001a\u00020\u00022\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lig2/j7;", "viewModel", "", "isLoyaltyActive", "Lkotlin/Function1;", "Lig2/x6;", "", "reserveButtonHandler", "Lkotlin/Function0;", "reserveDismissDialog", Defaults.ABLY_VERSION_PARAM, "(Lig2/j7;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "", "buttonLabel", "z", "(Lig2/j7;ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "ratePlanViewModel", "", "Lsy/i4$y;", "tnlFields", "isLargeReserveCTA", "o", "(Landroidx/compose/ui/Modifier;Lig2/j7;Ljava/lang/String;Ljava/util/List;ZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Lsy/ca;", "offer", "isRightPriceAligned", "Lcom/eg/shareduicomponents/pricesummary/b;", "actionPattern", "q", "(Lsy/ca;ZLcom/eg/shareduicomponents/pricesummary/b;Landroidx/compose/runtime/a;I)V", "Lsy/mp$q;", "ratePlan", "showReassuranceMessage", "l", "(Landroidx/compose/ui/Modifier;Lsy/mp$q;ZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ig2.v7 */
/* loaded from: classes19.dex */
public final class C34472v7 {

    /* compiled from: RoomAddonsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.v7$a */
    public static final class a implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f131169d;

        /* renamed from: e */
        public final /* synthetic */ RatePlan f131170e;

        /* renamed from: f */
        public final /* synthetic */ Offer f131171f;

        /* renamed from: g */
        public final /* synthetic */ PriceSummaryActionPatternObject f131172g;

        public a(boolean z14, RatePlan ratePlan, Offer offer, PriceSummaryActionPatternObject priceSummaryActionPatternObject) {
            this.f131169d = z14;
            this.f131170e = ratePlan;
            this.f131171f = offer;
            this.f131172g = priceSummaryActionPatternObject;
        }

        /* renamed from: a */
        public final void m102713a(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            RatePlan.Badge badge;
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-803681206, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceDetailsSectionTopRow.<anonymous>.<anonymous> (RoomAddonsBottomSheet.kt:247)");
            }
            interfaceC3048a.mo12271u(-1404540871);
            Badge badge2 = null;
            if (!this.f131169d) {
                RatePlan ratePlan = this.f131170e;
                RatePlan.LoyaltyMessage loyaltyMessage = ratePlan != null ? ratePlan.getLoyaltyMessage() : null;
                if (loyaltyMessage != null) {
                    C55212s.m171806o(C55186f.m171760d(loyaltyMessage.getLodgingEnrichedMessage(), null, null, 0, null, 15, null), null, null, 0.0f, null, false, interfaceC3048a, LodgingEnrichedMessageData.f218456h, 62);
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                }
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3070c interfaceC3070cM12803f = this.f131169d ? InterfaceC3070c.INSTANCE.m12803f() : InterfaceC3070c.INSTANCE.m12805h();
            RatePlan ratePlan2 = this.f131170e;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12803f, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            if (ratePlan2 != null && (badge = ratePlan2.getBadge()) != null) {
                badge2 = badge.getBadge();
            }
            C34459u5.m102629e(badge2, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            C34472v7.m102703q(this.f131171f, this.f131169d, this.f131172g, interfaceC3048a, PriceSummaryActionPatternObject.f45717c << 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102713a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoomAddonsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.v7$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Offer f131173d;

        /* renamed from: e */
        public final /* synthetic */ List<LodgingCategorizedUnit.TnlField> f131174e;

        /* renamed from: f */
        public final /* synthetic */ boolean f131175f;

        /* renamed from: g */
        public final /* synthetic */ RatePlan f131176g;

        /* renamed from: h */
        public final /* synthetic */ String f131177h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f131178i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Offer offer, List<LodgingCategorizedUnit.TnlField> list, boolean z14, RatePlan ratePlan, String str, Function1<? super AbstractC34493x6, Unit> function1) {
            this.f131173d = offer;
            this.f131174e = list;
            this.f131175f = z14;
            this.f131176g = ratePlan;
            this.f131177h = str;
            this.f131178i = function1;
        }

        /* renamed from: a */
        public final void m102714a(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, int i14) {
            Offer.Availability availability;
            Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1401276711, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceDetailsSectionTopRow.<anonymous>.<anonymous> (RoomAddonsBottomSheet.kt:269)");
            }
            Offer offer = this.f131173d;
            C34404p5.m102316f((offer == null || (availability = offer.getAvailability()) == null) ? null : availability.getScarcityMessage(), this.f131174e, null, interfaceC3048a, 0, 4);
            if (!this.f131175f) {
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b)), interfaceC3048a, 0);
                C34372m6.m102278x(this.f131176g, this.f131177h, null, false, false, this.f131178i, null, interfaceC3048a, 0, 92);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m102714a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoomAddonsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ig2.v7$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<AdditionalFeesSection> f131179d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f131180e;

        public c(List<AdditionalFeesSection> list, C20475j c20475j) {
            this.f131179d = list;
            this.f131180e = c20475j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m102716h(C20475j c20475j) {
            c20475j.m59708g();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m102717g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(263737628, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceSummarySection.<anonymous>.<anonymous>.<anonymous> (RoomAddonsBottomSheet.kt:333)");
            }
            List<AdditionalFeesSection> list = this.f131179d;
            interfaceC3048a.mo12271u(-976800178);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f131180e);
            final C20475j c20475j = this.f131180e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ig2.w7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C34472v7.c.m102716h(c20475j);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C78193g.m245594i(list, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102717g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: RoomAddonsBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomAddonsBottomSheetKt$RoomAddonsBottomSheet$2$1", m123675f = "RoomAddonsBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ig2.v7$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f131181d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f131182e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f131183f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f131182e = c2738f2;
            this.f131183f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f131182e, this.f131183f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f131181d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f131182e.m10805e() == EnumC2743g2.Hidden) {
                this.f131183f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RoomAddonsBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ig2.v7$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C34337j7 f131184d;

        /* renamed from: e */
        public final /* synthetic */ boolean f131185e;

        /* renamed from: f */
        public final /* synthetic */ Function1<AbstractC34493x6, Unit> f131186f;

        /* JADX WARN: Multi-variable type inference failed */
        public e(C34337j7 c34337j7, boolean z14, Function1<? super AbstractC34493x6, Unit> function1) {
            this.f131184d = c34337j7;
            this.f131185e = z14;
            this.f131186f = function1;
        }

        /* renamed from: a */
        public final void m102718a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1498116547, i14, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.RoomAddonsBottomSheet.<anonymous> (RoomAddonsBottomSheet.kt:103)");
            }
            C34472v7.m102712z(this.f131184d, this.f131185e, null, this.f131186f, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m102718a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m102685A(C34337j7 c34337j7, boolean z14, String str, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102712z(c34337j7, z14, str, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01d1  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:124:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x016c  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102698l(androidx.compose.p019ui.Modifier r29, final sy.PropertyUnit.RatePlan r30, final boolean r31, boolean r32, boolean r33, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34472v7.m102698l(androidx.compose.ui.Modifier, sy.mp$q, boolean, boolean, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Modifier m102699m(float f14, Modifier applyWhen) {
        Intrinsics.checkNotNullParameter(applyWhen, "$this$applyWhen");
        return C1998d1.m7352o(applyWhen, 0.0f, 0.0f, 0.0f, f14, 7, null);
    }

    /* renamed from: n */
    public static final Unit m102700n(Modifier modifier, PropertyUnit.RatePlan ratePlan, boolean z14, boolean z15, boolean z16, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102698l(modifier, ratePlan, z14, z15, z16, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01c4  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102701o(androidx.compose.p019ui.Modifier r27, ig2.C34337j7 r28, final java.lang.String r29, final java.util.List<sy.LodgingCategorizedUnit.TnlField> r30, boolean r31, final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 1035
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34472v7.m102701o(androidx.compose.ui.Modifier, ig2.j7, java.lang.String, java.util.List, boolean, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m102702p(Modifier modifier, C34337j7 c34337j7, String str, List list, boolean z14, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102701o(modifier, c34337j7, str, list, z14, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m102703q(final Offer offer, final boolean z14, final PriceSummaryActionPatternObject priceSummaryActionPatternObject, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1598187483);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(offer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(priceSummaryActionPatternObject) : interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1598187483, i15, -1, "com.eg.shareduicomponents.lodging.propertydetails.propertyUnitCategorization.PriceSummarySection (RoomAddonsBottomSheet.kt:312)");
            }
            if (offer == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ig2.s7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C34472v7.m102704r(offer, z14, priceSummaryActionPatternObject, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            interfaceC3048aMo12172C.mo12271u(-811817887);
            final C20475j c20475j = new C20475j();
            c20475j.m59707d(interfaceC3048aMo12172C, C20475j.f70343e);
            interfaceC3048aMo12172C.mo12262r();
            PriceSummaryV2Config priceSummaryV2Config = new PriceSummaryV2Config(EnumC9432v1.f46060e, z14 ? EnumC9444y1.f46095e : EnumC9444y1.f46094d, false, null, null, false, 60, null);
            interfaceC3048aMo12172C.mo12271u(-811808572);
            boolean zMo12203Q = ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(priceSummaryActionPatternObject))) | interfaceC3048aMo12172C.mo12203Q(c20475j);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ig2.t7
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C34472v7.m102705s(priceSummaryActionPatternObject, c20475j, (AbstractC9428u1) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C9373h3.m36875s0(offer, priceSummaryV2Config, null, (Function1) objMo12199O, interfaceC3048aMo12172C, (i15 & 14) | (PriceSummaryV2Config.f46072g << 3), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ig2.u7
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34472v7.m102707u(offer, z14, priceSummaryActionPatternObject, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m102704r(Offer offer, boolean z14, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102703q(offer, z14, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m102705s(PriceSummaryActionPatternObject priceSummaryActionPatternObject, final C20475j c20475j, AbstractC9428u1 action) {
        PropertyUnitCategorization.ShoppingJoinListContainer joinListContainer;
        List<AdditionalFeesSection> listM138274b;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof AbstractC9428u1.HandleActionId) {
            if (priceSummaryActionPatternObject == null || (joinListContainer = priceSummaryActionPatternObject.getJoinListContainer()) == null || (listM138274b = C43974a.m138274b(joinListContainer, ((AbstractC9428u1.HandleActionId) action).getActionId(), priceSummaryActionPatternObject.m36756a())) == null) {
                return Unit.f159932a;
            }
            C20475j.m59705i(c20475j, new BottomSheetDialogData(new Function0() { // from class: ig2.l7
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C34472v7.m102706t(c20475j);
                }
            }, C76975c.m241306c(263737628, true, new c(listM138274b, c20475j)), 0, 4, null), false, false, 6, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m102706t(C20475j c20475j) {
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m102707u(Offer offer, boolean z14, PriceSummaryActionPatternObject priceSummaryActionPatternObject, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m102703q(offer, z14, priceSummaryActionPatternObject, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102708v(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r27, boolean r28, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r29, kotlin.jvm.functions.Function0<kotlin.Unit> r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34472v7.m102708v(ig2.j7, boolean, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m102709w() {
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m102710x(InterfaceC74590v interfaceC74590v, Function0 function0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "HOT.HIS.AddOnsDrawer.Close", null, vr0.f205000g.getRawValue(), null, 10, null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m102711y(C34337j7 c34337j7, boolean z14, Function1 function1, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m102708v(c34337j7, z14, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x03b3  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:125:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0223  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x02ce  */
    /* renamed from: z */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m102712z(@org.jetbrains.annotations.NotNull final ig2.C34337j7 r36, boolean r37, java.lang.String r38, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ig2.AbstractC34493x6, kotlin.Unit> r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42) {
        /*
            Method dump skipped, instructions count: 976
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ig2.C34472v7.m102712z(ig2.j7, boolean, java.lang.String, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }
}
