package er1;

import android.content.res.Resources;
import android.icu.util.Currency;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.pager.C2275a0;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.focus.C3143y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18445n0;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.clickstream.serde.Key;
import com.p063eg.shareduicomponents.common.C9064R;
import du3.C23268a;
import er1.C25543v;
import fr1.C27919b;
import fr1.C27920c;
import fr1.EnumC27918a;
import io.ably.lib.transport.Defaults;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import jr3.C37921a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import ma3.C46541d;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import nc3.EGDSExpandoListItem;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import yq1.C85917e;
import yq1.DynamicMapEventMetadata;

/* compiled from: PlaceOfInterestCard.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\u001aG\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0017\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b\u0010\u0010\u0011\u001a#\u0010\u0016\u001a\u00020\t2\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a'\u0010 \u001a\u00020\t2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d2\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b \u0010!\u001a\u0017\u0010#\u001a\u00020\t2\u0006\u0010\"\u001a\u00020\u0006H\u0003¢\u0006\u0004\b#\u0010$\u001a\u0017\u0010%\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b%\u0010&\"\u0014\u0010)\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(\"\u0014\u0010+\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(\"\u0014\u0010-\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010(\"\u0014\u0010/\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b.\u0010(\"\u0014\u00101\u001a\u00020\u00128CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u0010(¨\u00063²\u0006\u000e\u00102\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lyq1/b;", "eventingMetadata", "Ler1/d;", "placeOfInterest", "", "isLoading", "Lkotlin/Function0;", "", "onCloseClick", "x", "(Landroidx/compose/ui/Modifier;Lyq1/b;Ler1/d;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "H", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", Key.METADATA, "E", "(Landroidx/compose/ui/Modifier;Ler1/d;Lyq1/b;Landroidx/compose/runtime/a;I)V", "", "type", "", "priceLevel", "N", "(Ljava/lang/String;Ljava/lang/Integer;Landroidx/compose/runtime/a;I)V", "", "rating", "numberOfRatings", "K", "(FILandroidx/compose/runtime/a;I)V", "", "Ler1/c;", "openingHours", "q", "(Ljava/util/List;Lyq1/b;Landroidx/compose/runtime/a;I)V", "addExtraSpace", Defaults.ABLY_VERSION_PARAM, "(ZLandroidx/compose/runtime/a;I)V", "c0", "(I)Ljava/lang/String;", "a0", "(Landroidx/compose/runtime/a;I)Ljava/lang/String;", "openingHoursTitle", "b0", "ratingAccessibility", "Z", "cardLoadingAccessibility", "X", "cardCloseAccessibility", "Y", "cardImageAccessibility", "expanded", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: er1.v */
/* loaded from: classes18.dex */
public final class C25543v {

    /* compiled from: PlaceOfInterestCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: er1.v$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f92118d;

        /* renamed from: e */
        public final /* synthetic */ DynamicMapEventMetadata f92119e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f92120f;

        public a(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f92118d = interfaceC74590v;
            this.f92119e = dynamicMapEventMetadata;
            this.f92120f = interfaceC53449i1;
        }

        /* renamed from: h */
        public static final Unit m75796h(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC53449i1 interfaceC53449i1) {
            C25543v.m75787s(interfaceC53449i1, !C25543v.m75786r(interfaceC53449i1));
            if (C25543v.m75786r(interfaceC53449i1)) {
                C27919b.m83115c(interfaceC74590v, dynamicMapEventMetadata);
            } else {
                C27919b.m83114b(interfaceC74590v, dynamicMapEventMetadata);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m75797g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(474129257, i14, -1, "com.eg.shareduicomponents.common.map.poicard.HoursOfOperationContent.<anonymous> (PlaceOfInterestCard.kt:339)");
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(C25543v.m75767a0(interfaceC3048a, 0), EnumC72105i.f289075f, false, false, 0.0f, 0, null, 124, null);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "place_of_interest_card_hours_of_operation");
            interfaceC3048a.mo12271u(-880417343);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f92118d) | interfaceC3048a.mo12268t(this.f92119e);
            final InterfaceC74590v interfaceC74590v = this.f92118d;
            final DynamicMapEventMetadata dynamicMapEventMetadata = this.f92119e;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f92120f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: er1.u
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25543v.a.m75796h(interfaceC74590v, dynamicMapEventMetadata, interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048a, AbstractC72106j.c.f289105k | 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75797g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PlaceOfInterestCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: er1.v$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<HoursOfOperation> f92121d;

        public b(List<HoursOfOperation> list) {
            this.f92121d = list;
        }

        /* renamed from: a */
        public final void m75798a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1677353878, i14, -1, "com.eg.shareduicomponents.common.map.poicard.HoursOfOperationContent.<anonymous> (PlaceOfInterestCard.kt:353)");
            }
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48469t5(interfaceC3048a2, C18518c.f60318b));
            List<HoursOfOperation> list = this.f92121d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, companion);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a2.mo12271u(-853516292);
            for (HoursOfOperation hoursOfOperation : list) {
                Modifier.Companion companion3 = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion3, 0.0f, 1, null);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.a.f10122a.m7440d(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 6);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a2, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
                if (interfaceC3048a2.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a2.mo12250n();
                if (interfaceC3048a2.getInserting()) {
                    interfaceC3048a2.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048a2.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                String day = hoursOfOperation.getDay();
                AbstractC52073a.b bVar = new AbstractC52073a.b(null, null, 0, null, 15, null);
                Modifier modifierM15206a = C3519q2.m15206a(companion3, "place_of_interest_card_hours_of_operation_day");
                int i15 = AbstractC52073a.b.f208126f;
                C18465v0.m46468a(day, bVar, modifierM15206a, 0, 0, null, interfaceC3048a2, (i15 << 3) | 384, 56);
                interfaceC3048a2 = interfaceC3048a;
                C18465v0.m46468a(hoursOfOperation.getHours(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(companion3, "place_of_interest_card_hours_of_operation_hours"), 0, 0, null, interfaceC3048a2, (i15 << 3) | 384, 56);
                interfaceC3048a.mo12244l();
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75798a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PlaceOfInterestCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardKt$PlaceOfInterestCard$2$2$2$1", m123675f = "PlaceOfInterestCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: er1.v$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92122d;

        /* renamed from: e */
        public final /* synthetic */ DynamicMapEventMetadata f92123e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f92124f;

        /* renamed from: g */
        public final /* synthetic */ PlaceOfInterest f92125g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC74590v interfaceC74590v, PlaceOfInterest placeOfInterest, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f92123e = dynamicMapEventMetadata;
            this.f92124f = interfaceC74590v;
            this.f92125g = placeOfInterest;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f92123e, this.f92124f, this.f92125g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92122d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f92123e;
            if (dynamicMapEventMetadata != null) {
                InterfaceC74590v interfaceC74590v = this.f92124f;
                PlaceOfInterest placeOfInterest = this.f92125g;
                C85917e.m269753h(interfaceC74590v, dynamicMapEventMetadata, placeOfInterest.getId(), true, placeOfInterest.m75739i());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: PlaceOfInterestCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: er1.v$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PlaceOfInterest f92126d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f92127e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f92128f;

        /* renamed from: g */
        public final /* synthetic */ DynamicMapEventMetadata f92129g;

        /* renamed from: h */
        public final /* synthetic */ EnumC27918a f92130h;

        /* compiled from: PlaceOfInterestCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: er1.v$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PagerState f92131d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f92132e;

            /* renamed from: f */
            public final /* synthetic */ DynamicMapEventMetadata f92133f;

            /* renamed from: g */
            public final /* synthetic */ PlaceOfInterest f92134g;

            /* renamed from: h */
            public final /* synthetic */ String f92135h;

            /* compiled from: PlaceOfInterestCard.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: er1.v$d$a$a, reason: collision with other inner class name */
            public static final class C89666a implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ PlaceOfInterest f92136d;

                /* renamed from: e */
                public final /* synthetic */ String f92137e;

                public C89666a(PlaceOfInterest placeOfInterest, String str) {
                    this.f92136d = placeOfInterest;
                    this.f92137e = str;
                }

                /* renamed from: a */
                public final void m75803a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    InterfaceC3048a interfaceC3048a2;
                    int i16;
                    if ((i15 & 6) == 0) {
                        interfaceC3048a2 = interfaceC3048a;
                        i16 = i15 | (interfaceC3048a2.mo12283y(i14) ? 4 : 2);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                        i16 = i15;
                    }
                    if ((i16 & 19) == 18 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(978810659, i16, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardData.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlaceOfInterestCard.kt:229)");
                    }
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(Modifier.INSTANCE, C42759h.m134762p(200)), "place_of_interest_card_image");
                    String string = this.f92136d.m75732b().get(i14).toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    C18399a0.m45666b(new AbstractC62206h.Remote(string, false, null, false, 14, null), modifierM15206a, this.f92137e, null, EnumC62199a.f247568e, null, EnumC62201c.f247587e, 0, false, null, null, null, null, interfaceC3048a2, 1597488, 0, 8104);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    m75803a(num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }
            }

            public a(PagerState pagerState, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, PlaceOfInterest placeOfInterest, String str) {
                this.f92131d = pagerState;
                this.f92132e = interfaceC74590v;
                this.f92133f = dynamicMapEventMetadata;
                this.f92134g = placeOfInterest;
                this.f92135h = str;
            }

            /* renamed from: h */
            public static final Unit m75801h(InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, PlaceOfInterest placeOfInterest, int i14) {
                C27919b.m83113a(interfaceC74590v, dynamicMapEventMetadata, placeOfInterest.getId(), placeOfInterest.m75732b(), i14);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m75802g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1108706059, i14, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardData.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlaceOfInterestCard.kt:218)");
                }
                PagerState pagerState = this.f92131d;
                interfaceC3048a.mo12271u(-1945209431);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f92132e) | interfaceC3048a.mo12268t(this.f92133f) | interfaceC3048a.mo12203Q(this.f92134g);
                final InterfaceC74590v interfaceC74590v = this.f92132e;
                final DynamicMapEventMetadata dynamicMapEventMetadata = this.f92133f;
                final PlaceOfInterest placeOfInterest = this.f92134g;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: er1.w
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25543v.d.a.m75801h(interfaceC74590v, dynamicMapEventMetadata, placeOfInterest, ((Integer) obj).intValue());
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C46541d.m146633a(null, pagerState, null, false, false, false, false, null, (Function1) objMo12199O, null, C76975c.m241308e(978810659, true, new C89666a(this.f92134g, this.f92135h), interfaceC3048a, 54), interfaceC3048a, 0, 6, 765);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m75802g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* compiled from: PlaceOfInterestCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: er1.v$d$b */
        public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ PlaceOfInterest f92138d;

            /* renamed from: e */
            public final /* synthetic */ EnumC27918a f92139e;

            /* renamed from: f */
            public final /* synthetic */ DynamicMapEventMetadata f92140f;

            public b(PlaceOfInterest placeOfInterest, EnumC27918a enumC27918a, DynamicMapEventMetadata dynamicMapEventMetadata) {
                this.f92138d = placeOfInterest;
                this.f92139e = enumC27918a;
                this.f92140f = dynamicMapEventMetadata;
            }

            /* renamed from: a */
            public final void m75804a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1708843888, i14, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardData.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PlaceOfInterestCard.kt:243)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7350m = C1998d1.m7350m(companion, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
                PlaceOfInterest placeOfInterest = this.f92138d;
                EnumC27918a enumC27918a = this.f92139e;
                DynamicMapEventMetadata dynamicMapEventMetadata = this.f92140f;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
                String name = placeOfInterest.getName();
                interfaceC3048a.mo12271u(-1730114420);
                if (name != null) {
                    C18400a1.m45686b(placeOfInterest.getName(), AbstractC52077e.g.f208213b, C3519q2.m15206a(companion, "place_of_interest_card_name"), null, false, null, null, 0, interfaceC3048a, (AbstractC52077e.g.f208222k << 3) | 384, 248);
                    C25543v.m75790v(enumC27918a == EnumC27918a.f103349d, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1730096645);
                if (placeOfInterest.getType() != null || placeOfInterest.getPriceLevel() != null) {
                    C25543v.m75753N(placeOfInterest.getType(), placeOfInterest.getPriceLevel(), interfaceC3048a, 0);
                    C25543v.m75790v(enumC27918a == EnumC27918a.f103350e, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1730084685);
                if (placeOfInterest.getRating() != null && placeOfInterest.getNumberOfRatings() != null) {
                    C25543v.m75750K(placeOfInterest.getRating().floatValue(), placeOfInterest.getNumberOfRatings().intValue(), interfaceC3048a, 0);
                    C25543v.m75790v(enumC27918a == EnumC27918a.f103351f, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(-1730068725);
                if (placeOfInterest.m75735e() != null && (!r0.isEmpty())) {
                    C25543v.m75785q(placeOfInterest.m75735e(), dynamicMapEventMetadata, interfaceC3048a, 0);
                }
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
                m75804a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(PlaceOfInterest placeOfInterest, PagerState pagerState, InterfaceC74590v interfaceC74590v, DynamicMapEventMetadata dynamicMapEventMetadata, EnumC27918a enumC27918a) {
            this.f92126d = placeOfInterest;
            this.f92127e = pagerState;
            this.f92128f = interfaceC74590v;
            this.f92129g = dynamicMapEventMetadata;
            this.f92130h = enumC27918a;
        }

        /* renamed from: a */
        public final void m75799a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(566048168, i14, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardData.<anonymous>.<anonymous> (PlaceOfInterestCard.kt:209)");
            }
            PlaceOfInterest placeOfInterest = this.f92126d;
            PagerState pagerState = this.f92127e;
            InterfaceC74590v interfaceC74590v = this.f92128f;
            DynamicMapEventMetadata dynamicMapEventMetadata = this.f92129g;
            EnumC27918a enumC27918a = this.f92130h;
            Modifier.Companion companion = Modifier.INSTANCE;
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
            interfaceC3048a.mo12271u(1978684451);
            if (placeOfInterest.m75732b() != null && (!r2.isEmpty())) {
                C37921a c37921aM113653e = C37921a.m113653e(C25543v.m75764Y(interfaceC3048a, 0));
                String name = placeOfInterest.getName();
                if (name == null) {
                    name = "";
                }
                C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(-1108706059, true, new a(pagerState, interfaceC74590v, dynamicMapEventMetadata, placeOfInterest, c37921aM113653e.m113662l("name", name).m113657b().toString()), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            }
            interfaceC3048a.mo12262r();
            C18436j.m46011a(new EGDSCardContent(false, null, C76975c.m241308e(1708843888, true, new b(placeOfInterest, enumC27918a, dynamicMapEventMetadata), interfaceC3048a, 54), 2, null), null, interfaceC3048a, EGDSCardContent.f272734d, 2);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m75799a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m75740A(C3143y c3143y, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c3143y.m13095g();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m75741B(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 2.0f);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m75742C(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 1.0f);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m75743D(Modifier modifier, DynamicMapEventMetadata dynamicMapEventMetadata, PlaceOfInterest placeOfInterest, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75792x(modifier, dynamicMapEventMetadata, placeOfInterest, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m75744E(final Modifier modifier, final PlaceOfInterest placeOfInterest, final DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1162638896);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(placeOfInterest) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dynamicMapEventMetadata) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1162638896, i15, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardData (PlaceOfInterestCard.kt:198)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            EnumC27918a enumC27918aM83116a = C27920c.m83116a(placeOfInterest);
            interfaceC3048aMo12172C.mo12271u(609732752);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(placeOfInterest);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: er1.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C25543v.m75745F(placeOfInterest));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(566048168, true, new d(placeOfInterest, C2275a0.m8532k(0, 0.0f, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 3), tracking, dynamicMapEventMetadata, enumC27918aM83116a), interfaceC3048aMo12172C, 54), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C3519q2.m15206a(C2043r1.m7573h(modifier, 0.0f, 1, null), "place_of_interest_card"), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75746G(modifier, placeOfInterest, dynamicMapEventMetadata, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final int m75745F(PlaceOfInterest placeOfInterest) {
        List<Uri> listM75732b = placeOfInterest.m75732b();
        if (listM75732b != null) {
            return listM75732b.size();
        }
        return 0;
    }

    /* renamed from: G */
    public static final Unit m75746G(Modifier modifier, PlaceOfInterest placeOfInterest, DynamicMapEventMetadata dynamicMapEventMetadata, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75744E(modifier, placeOfInterest, dynamicMapEventMetadata, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m75747H(final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1311569578);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1311569578, i15, -1, "com.eg.shareduicomponents.common.map.poicard.PlaceOfInterestCardLoading (PlaceOfInterestCard.kt:141)");
            }
            final String strM75765Z = m75765Z(interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(modifier, 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(2241818);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM75765Z);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: er1.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25543v.m75748I(strM75765Z, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C25522a.f92063a.m75720e(), 2, null), null, null, null, null, false, false, WebSocketProtocol.PAYLOAD_SHORT, null), C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O, 1, null), null, interfaceC3048aMo12172C, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75749J(modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m75748I(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        C77035t.m241666u0(semantics, "place_of_interest_card");
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m75749J(Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m75747H(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m75750K(final float f14, final int i14, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(568910190);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(568910190, i16, -1, "com.eg.shareduicomponents.common.map.poicard.RatingContent (PlaceOfInterestCard.kt:299)");
            }
            String str = String.format("%.1f", Arrays.copyOf(new Object[]{Float.valueOf(f14)}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            final String string = C37921a.m113653e(m75769b0(interfaceC3048aMo12172C, 0)).m113662l("rating", str).m113661k("num_ratings", i14).m113657b().toString();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-1079565064);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(string);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: er1.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25543v.m75751L(string, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241495c = C77028m.m241495c(companion, (Function1) objMo12199O);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241495c);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "place_of_interest_card_rating_text");
            int i17 = AbstractC52073a.c.f208127f;
            C18465v0.m46468a(str, cVar, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 384, 56);
            C18445n0.m46170a(f14, C3519q2.m15206a(companion, "place_of_interest_card_rating"), false, null, interfaceC3048aMo12172C, (i16 & 14) | 48, 12);
            C18465v0.m46468a("(" + i14 + ")", new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(companion, "place_of_interest_card_number_of_ratings"), 0, 0, null, interfaceC3048aMo12172C, (i17 << 3) | 384, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75752M(f14, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m75751L(String str, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str);
        C77035t.m241666u0(clearAndSetSemantics, "place_of_interest_card_rating_container");
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m75752M(float f14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m75750K(f14, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m75753N(final String str, final Integer num, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String strM75771c0;
        String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-953532426);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-953532426, i15, -1, "com.eg.shareduicomponents.common.map.poicard.TypeAndPriceLevelContent (PlaceOfInterestCard.kt:283)");
            }
            if (num == null) {
                Intrinsics.m123812g(str);
                str2 = str;
            } else {
                if (str == null) {
                    strM75771c0 = m75771c0(num.intValue());
                } else {
                    strM75771c0 = str + "   •   " + m75771c0(num.intValue());
                }
                str2 = strM75771c0;
            }
            C18465v0.m46468a(str2, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(Modifier.INSTANCE, "place_of_interest_card_type_and_price_level"), 0, 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 384, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75754O(str, num, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m75754O(String str, Integer num, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75753N(str, num, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @JvmName
    /* renamed from: X */
    public static final String m75763X(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-2019975361);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2019975361, i14, -1, "com.eg.shareduicomponents.common.map.poicard.<get-cardCloseAccessibility> (PlaceOfInterestCard.kt:410)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.place_of_interest_card_close_accessibility, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @JvmName
    /* renamed from: Y */
    public static final String m75764Y(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(248765317);
        if (C3049b.m12463J()) {
            C3049b.m12472S(248765317, i14, -1, "com.eg.shareduicomponents.common.map.poicard.<get-cardImageAccessibility> (PlaceOfInterestCard.kt:413)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.place_of_interest_card_image_accessibility, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @JvmName
    /* renamed from: Z */
    public static final String m75765Z(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-727151033);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-727151033, i14, -1, "com.eg.shareduicomponents.common.map.poicard.<get-cardLoadingAccessibility> (PlaceOfInterestCard.kt:407)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.place_of_interest_card_loading_accessibility, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @JvmName
    /* renamed from: a0 */
    public static final String m75767a0(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(1160701799);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1160701799, i14, -1, "com.eg.shareduicomponents.common.map.poicard.<get-openingHoursTitle> (PlaceOfInterestCard.kt:401)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.place_of_interest_hours_of_operation, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @JvmName
    /* renamed from: b0 */
    public static final String m75769b0(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-232858585);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-232858585, i14, -1, "com.eg.shareduicomponents.common.map.poicard.<get-ratingAccessibility> (PlaceOfInterestCard.kt:404)");
        }
        String strM223057b = C71330i.m223057b(C9064R.string.place_of_interest_rating_accessibility, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return strM223057b;
    }

    @NotNull
    /* renamed from: c0 */
    public static final String m75771c0(int i14) {
        String symbol = Currency.getInstance(Locale.getDefault()).getSymbol();
        return symbol == null ? "" : C41405k.m130403F(symbol, i14 + 1);
    }

    /* renamed from: q */
    public static final void m75785q(final List<HoursOfOperation> list, final DynamicMapEventMetadata dynamicMapEventMetadata, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-833470107);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(dynamicMapEventMetadata) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-833470107, i15, -1, "com.eg.shareduicomponents.common.map.poicard.HoursOfOperationContent (PlaceOfInterestCard.kt:329)");
            }
            interfaceC3048aMo12172C.mo12271u(-472439087);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(474129257, true, new a(tracking, dynamicMapEventMetadata, interfaceC53449i1), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-1677353878, true, new b(list), interfaceC3048aMo12172C, 54);
            boolean zM75786r = m75786r(interfaceC53449i1);
            interfaceC3048aMo12172C.mo12271u(-472364416);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: er1.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25543v.m75788t(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM75786r, (Function1) objMo12199O2)), modifierM7352o, false, false, false, interfaceC3048aMo12172C, 3456, 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75789u(list, dynamicMapEventMetadata, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final boolean m75786r(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: s */
    public static final void m75787s(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: t */
    public static final Unit m75788t(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m75787s(interfaceC53449i1, z14);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m75789u(List list, DynamicMapEventMetadata dynamicMapEventMetadata, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75785q(list, dynamicMapEventMetadata, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m75790v(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1573169795);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1573169795, i15, -1, "com.eg.shareduicomponents.common.map.poicard.LastVisibleElementSpacer (PlaceOfInterestCard.kt:383)");
            }
            if (z14) {
                C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: er1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25543v.m75791w(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m75791w(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m75790v(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x02fc  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0309  */
    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0183  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01b9  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m75792x(androidx.compose.p019ui.Modifier r21, yq1.DynamicMapEventMetadata r22, er1.PlaceOfInterest r23, final boolean r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 794
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: er1.C25543v.m75792x(androidx.compose.ui.Modifier, yq1.b, er1.d, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final Unit m75793y(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m75794z(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241600E0(semantics, 0.0f);
        return Unit.f159932a;
    }
}
