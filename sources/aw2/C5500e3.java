package aw2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw2.C5500e3;
import aw2.InterfaceC5486c;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import e60.TripItemPricePrimer;
import e60.TripsPlannedItemCard;
import e60.TripsUIItemCardCommentActionCount;
import e60.TripsUIItemCardVoteActionCount;
import fv2.C28088b;
import fv2.InterfaceC28089c;
import fw2.C28410b1;
import ge.EgdsGraphicText;
import ge.EgdsStandardBadge;
import hw2.C33236w;
import hw2.InterfaceC33205b;
import iq1.C35325f;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import ke.ClientSideImpressionEventAnalytics;
import ke.Image;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lw2.C45537g1;
import md0.ec4;
import md0.vr0;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import ot2.C58339e;
import p307i2.C33529t;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pt2.C60974d;
import pt2.InterfaceC60972b;
import pz2.InterfaceC61717d;
import qq1.C62928j;
import s72.C68042r;
import t50.TripsTruncatedText;
import t50.TripsUIBadgeText;
import tv2.AbstractC74249l0;
import tz2.InterfaceC74590v;
import vj0.InterfaceC77835d;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xv3.InterfaceC84103o0;
import y40.TripsPlannedItemCardAction;
import zz2.C89027h;

/* compiled from: TripsUIPlannedItemCard.kt */
@Metadata(m122959d1 = {"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a!\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a!\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0013\u0010\u0012\u001a!\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0014\u0010\u0012\u001a!\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u0015\u0010\u0012\u001a!\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u0016\u0010\u0012\u001a\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00182\u0006\u0010\u0017\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u001f\u0010\u001e\u001a\u00020\u00042\u000e\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u001c\u0018\u00010\u001bH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u0017\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020 H\u0003¢\u0006\u0004\b\"\u0010#\u001a\u0017\u0010&\u001a\u00020\u00042\u0006\u0010%\u001a\u00020$H\u0001¢\u0006\u0004\b&\u0010'\u001a\u0017\u0010)\u001a\u00020\u00042\u0006\u0010!\u001a\u00020(H\u0001¢\u0006\u0004\b)\u0010*\u001a\u0011\u0010,\u001a\u00020 *\u00020+¢\u0006\u0004\b,\u0010-\"\u001a\u00101\u001a\u0004\u0018\u00010.*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b/\u00100\"\u0018\u00106\u001a\u000203*\u0002028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b4\u00105\"\u001a\u00109\u001a\u0004\u0018\u000103*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108\" \u0010>\u001a\u0004\u0018\u00010;*\b\u0012\u0004\u0012\u00020:0\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=\" \u0010B\u001a\u0004\u0018\u00010?*\b\u0012\u0004\u0012\u00020:0\u001b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b@\u0010A¨\u0006D²\u0006\u000e\u0010C\u001a\u00020\t8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010C\u001a\u00020\t8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Le60/e;", "tripsPlannedItemCard", "Lwt2/b;", "navigator", "", "q0", "(Le60/e;Lwt2/b;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "isImageOnLeft", "R", "(Le60/e;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "Lhw2/b;", "media", "e0", "(Lhw2/b;Landroidx/compose/ui/Modifier;ZLandroidx/compose/runtime/a;II)V", "J", "(Le60/e;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "T", "D", "W", "M", "card", "Lfv2/c;", "D0", "(Le60/e;Landroidx/compose/runtime/a;I)Lfv2/c;", "", "Le60/e$e;", "enrichedSecondaries", "a0", "(Ljava/util/List;Landroidx/compose/runtime/a;I)V", "Law2/c$d;", "secondaryText", "g0", "(Law2/c$d;Landroidx/compose/runtime/a;I)V", "Le60/a;", "primer", "o0", "(Le60/a;Landroidx/compose/runtime/a;I)V", "Law2/c$e;", "k0", "(Law2/c$e;Landroidx/compose/runtime/a;I)V", "Lt50/r0;", "H0", "(Lt50/r0;)Law2/c$d;", "Lpt2/b;", "E0", "(Le60/e;)Lpt2/b;", "tripsCardAction", "Lpt2/b$a;", "", "F0", "(Lpt2/b$a;)Ljava/lang/String;", "url", "C0", "(Le60/e;)Ljava/lang/String;", "itemId", "Le60/e$c;", "Le60/v1;", "B0", "(Ljava/util/List;)Le60/v1;", "commentActionCount", "Le60/z2;", "G0", "(Ljava/util/List;)Le60/z2;", "votesActionCount", "isSectionVisible", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.e3 */
/* loaded from: classes2.dex */
public final class C5500e3 {

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.e3$a */
    public static final class a implements Function4<InterfaceC2035o1, String, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC5486c.TripsTruncated f29524d;

        public a(InterfaceC5486c.TripsTruncated tripsTruncated) {
            this.f29524d = tripsTruncated;
        }

        /* renamed from: h */
        public static final Unit m25367h(InterfaceC5486c.TripsTruncated tripsTruncated, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = tripsTruncated.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m25368g(InterfaceC2035o1 EGDSGraphicText, String text, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(EGDSGraphicText, "$this$EGDSGraphicText");
            Intrinsics.checkNotNullParameter(text, "text");
            if ((i14 & 48) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(text) ? 32 : 16);
            } else {
                i15 = i14;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(738112311, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsTruncatedSecondaryText.<anonymous> (TripsUIPlannedItemCard.kt:501)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-833088599);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f29524d);
            final InterfaceC5486c.TripsTruncated tripsTruncated = this.f29524d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aw2.d3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5500e3.a.m25367h(tripsTruncated, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), C33529t.INSTANCE.m99604b(), 2, null, interfaceC3048a, ((i15 >> 3) & 14) | 27648 | (AbstractC52073a.c.f208127f << 3), 32);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2035o1 interfaceC2035o1, String str, InterfaceC3048a interfaceC3048a, Integer num) {
            m25368g(interfaceC2035o1, str, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.TripsUIPlannedItemCardKt$TripsUIPlannedItemCard$2$1", m123675f = "TripsUIPlannedItemCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aw2.e3$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29525d;

        /* renamed from: e */
        public final /* synthetic */ TripsPlannedItemCard f29526e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f29527f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f29526e = tripsPlannedItemCard;
            this.f29527f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f29526e, this.f29527f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29525d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripsPlannedItemCard.Analytics analytics = this.f29526e.getAnalytics();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = analytics != null ? analytics.getClientSideImpressionEventAnalytics() : null;
            if (clientSideImpressionEventAnalytics != null) {
                InterfaceC74590v.a.m234672f(this.f29527f, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), vr0.f205001h.getRawValue(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIPlannedItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.e3$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsPlannedItemCard f29528d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f29529e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC80867b f29530f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC61717d f29531g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC28089c f29532h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f29533i;

        /* compiled from: TripsUIPlannedItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.e3$c$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f29534a;

            static {
                int[] iArr = new int[ec4.values().length];
                try {
                    iArr[ec4.f190327g.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ec4.f190328h.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f29534a = iArr;
            }
        }

        public c(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC61717d interfaceC61717d, InterfaceC28089c interfaceC28089c, InterfaceC53449i1<Boolean> interfaceC53449i1) {
            this.f29528d = tripsPlannedItemCard;
            this.f29529e = interfaceC74590v;
            this.f29530f = interfaceC80867b;
            this.f29531g = interfaceC61717d;
            this.f29532h = interfaceC28089c;
            this.f29533i = interfaceC53449i1;
        }

        /* renamed from: k */
        public static final Unit m25372k(InterfaceC53449i1 interfaceC53449i1) {
            C5500e3.m25353t0(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: m */
        public static final Unit m25373m(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC61717d interfaceC61717d, InterfaceC28089c interfaceC28089c) {
            InterfaceC60972b interfaceC60972bM25289E0 = C5500e3.m25289E0(tripsPlannedItemCard);
            if (interfaceC60972bM25289E0 != null) {
                if (interfaceC60972bM25289E0 instanceof InterfaceC60972b.Link) {
                    InterfaceC60972b.Link link = (InterfaceC60972b.Link) interfaceC60972bM25289E0;
                    C68042r.m213549l(interfaceC74590v, link.getAnalytics());
                    interfaceC80867b.navigate(new InterfaceC80868c.e(C5500e3.m25291F0(link), C80871f.m255876g(link.getTarget()), false, interfaceC61717d.isVariant1(), false, 20, null));
                } else {
                    if (!(interfaceC60972bM25289E0 instanceof InterfaceC60972b.TripsViewPackage)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    if (interfaceC28089c != null) {
                        interfaceC28089c.execute();
                    }
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: n */
        public static final Unit m25374n(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC77038w semantics) {
            String accessibility;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            InterfaceC60972b interfaceC60972bM25289E0 = C5500e3.m25289E0(tripsPlannedItemCard);
            if (interfaceC60972bM25289E0 != null && (accessibility = interfaceC60972bM25289E0.getAccessibility()) != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241600E0(semantics, 1.0f);
            return Unit.f159932a;
        }

        /* renamed from: i */
        public final void m25375i(InterfaceC3048a interfaceC3048a, int i14) {
            TripsPlannedItemCard tripsPlannedItemCard;
            TripsPlannedItemCard.ContextualCardPrimer contextualCardPrimer;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1385957726, i14, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUIPlannedItemCard.<anonymous> (TripsUIPlannedItemCard.kt:150)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(1069053659);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f29528d) | interfaceC3048a.mo12203Q(this.f29529e) | interfaceC3048a.mo12203Q(this.f29530f) | interfaceC3048a.mo12203Q(this.f29531g) | interfaceC3048a.mo12203Q(this.f29532h);
            final TripsPlannedItemCard tripsPlannedItemCard2 = this.f29528d;
            final InterfaceC74590v interfaceC74590v = this.f29529e;
            final InterfaceC80867b interfaceC80867b = this.f29530f;
            final InterfaceC61717d interfaceC61717d = this.f29531g;
            final InterfaceC28089c interfaceC28089c = this.f29532h;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Object obj = new Function0() { // from class: aw2.f3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5500e3.c.m25373m(tripsPlannedItemCard2, interfaceC74590v, interfaceC80867b, interfaceC61717d, interfaceC28089c);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O = obj;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048a.mo12271u(1069086822);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f29528d);
            final TripsPlannedItemCard tripsPlannedItemCard3 = this.f29528d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: aw2.g3
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C5500e3.c.m25374n(tripsPlannedItemCard3, (InterfaceC77038w) obj2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
            TripsPlannedItemCard tripsPlannedItemCard4 = this.f29528d;
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f29533i;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EnumC2048t0 enumC2048t0 = EnumC2048t0.Max;
            Modifier modifierM7573h = C2043r1.m7573h(C2042r0.m7555a(companion, enumC2048t0), 0.0f, 1, null);
            InterfaceC3070c.b bVarM12808k = companion2.m12808k();
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), bVarM12808k, interfaceC3048a, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i15 = a.f29534a[tripsPlannedItemCard4.getMediaPosition().ordinal()];
            if (i15 != 1) {
                if (i15 != 2) {
                    interfaceC3048a.mo12271u(-2125418471);
                    interfaceC3048a.mo12262r();
                    Unit unit = Unit.f159932a;
                } else {
                    interfaceC3048a.mo12271u(-1464136200);
                    Modifier modifierM7573h2 = C2043r1.m7573h(companion, 0.0f, 1, null);
                    InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048a, 48);
                    int iM167445a3 = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048a, modifierM7573h2);
                    Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
                    if (interfaceC3048a.mo12178E() == null) {
                        C53447i.m167447c();
                    }
                    interfaceC3048a.mo12250n();
                    if (interfaceC3048a.getInserting()) {
                        interfaceC3048a.mo12213V(function0M14357a3);
                    } else {
                        interfaceC3048a.mo12241j();
                    }
                    InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048a);
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
                    if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                        interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                        interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
                    C5500e3.m25305R(tripsPlannedItemCard4, C2043r1.m7573h(companion, 0.0f, 1, null), false, interfaceC3048a, 432, 0);
                    tripsPlannedItemCard4 = tripsPlannedItemCard4;
                    interfaceC3048a.mo12244l();
                    interfaceC3048a.mo12262r();
                    Unit unit2 = Unit.f159932a;
                }
                tripsPlannedItemCard = tripsPlannedItemCard4;
            } else {
                interfaceC3048a.mo12271u(-1464923693);
                Modifier modifierM7348k = C1998d1.m7348k(C2042r0.m7555a(C2043r1.m7573h(companion, 0.0f, 1, null), enumC2048t0), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12806i(), interfaceC3048a, 48);
                int iM167445a4 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048a, modifierM7348k);
                Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a4);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
                if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                    interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                    interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
                }
                C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                tripsPlannedItemCard = tripsPlannedItemCard4;
                C5500e3.m25305R(tripsPlannedItemCard, C2043r1.m7569d(companion, 0.0f, 1, null), false, interfaceC3048a, 48, 4);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
                Unit unit3 = Unit.f159932a;
            }
            interfaceC3048a.mo12271u(-2125413392);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: aw2.h3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5500e3.c.m25372k(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM182576b = C58339e.m182576b(companion, null, (Function0) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a5 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i5 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f5 = C3093f.m12883f(interfaceC3048a, modifierM182576b);
            Function0<InterfaceC3377c> function0M14357a5 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a5);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a5 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a5, interfaceC53486rMo12239i5, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b5 = companion3.m14358b();
            if (interfaceC3048aM167455a5.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a5.mo12199O(), Integer.valueOf(iM167445a5))) {
                interfaceC3048aM167455a5.mo12187I(Integer.valueOf(iM167445a5));
                interfaceC3048aM167455a5.mo12235g(Integer.valueOf(iM167445a5), function2M14358b5);
            }
            C53451i3.m167457c(interfaceC3048aM167455a5, modifierM12883f5, companion3.m14362f());
            interfaceC3048a.mo12271u(173701640);
            if (C5500e3.m25351s0(interfaceC53449i1) && (contextualCardPrimer = tripsPlannedItemCard.getContextualCardPrimer()) != null) {
                C28410b1.m84693y(contextualCardPrimer.getTripsUIItemCardContextualContentPrimer().getItemId(), null, null, null, interfaceC3048a, 0, 14);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25375i(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: B0 */
    public static final TripsUIItemCardCommentActionCount m25283B0(List<TripsPlannedItemCard.CommentsAndVote> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TripsPlannedItemCard.CommentsAndVote) next).getTripsUIItemCardCommentActionCount() != null) {
                break;
            }
        }
        TripsPlannedItemCard.CommentsAndVote commentsAndVote = (TripsPlannedItemCard.CommentsAndVote) next;
        if (commentsAndVote != null) {
            return commentsAndVote.getTripsUIItemCardCommentActionCount();
        }
        return null;
    }

    /* renamed from: C0 */
    public static final String m25285C0(TripsPlannedItemCard tripsPlannedItemCard) {
        TripItemPricePrimer tripItemPricePrimer;
        TripsPlannedItemCard.ItemPricePrimer itemPricePrimer = tripsPlannedItemCard.getItemPricePrimer();
        if (itemPricePrimer == null || (tripItemPricePrimer = itemPricePrimer.getTripItemPricePrimer()) == null) {
            return null;
        }
        return tripItemPricePrimer.getItemId();
    }

    /* renamed from: D */
    public static final void m25286D(final TripsPlannedItemCard tripsPlannedItemCard, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        TripsPlannedItemCard.ItemPricePrimer itemPricePrimer;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1887890992);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsPlannedItemCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1887890992, i16, -1, "com.eg.shareduicomponents.trips.tripItems.PlannedItemCardActionSection (TripsUIPlannedItemCard.kt:329)");
            }
            String strM25285C0 = m25285C0(tripsPlannedItemCard);
            interfaceC3048aMo12172C.mo12271u(-1028043462);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(strM25285C0);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1028039498);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: aw2.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5500e3.m25292G((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O2, 1, null);
            interfaceC3048aMo12172C.mo12271u(-1028037642);
            boolean zMo12268t2 = interfaceC3048aMo12172C.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: aw2.l2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5500e3.m25294H(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM182576b = C58339e.m182576b(modifierM241498f, null, (Function0) objMo12199O3, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), InterfaceC3070c.INSTANCE.m12798a(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM182576b);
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
            List<TripsPlannedItemCard.CommentsAndVote> listM71106d = tripsPlannedItemCard.m71106d();
            interfaceC3048aMo12172C.mo12271u(-912433626);
            if (listM71106d != null) {
                C5506g.m25377b(C41062e.m123518e(new CommentsAndVote(m25283B0(listM71106d), m25293G0(listM71106d))), null, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-912421903);
            if (m25288E(interfaceC53449i1) && (itemPricePrimer = tripsPlannedItemCard.getItemPricePrimer()) != null) {
                m25343o0(itemPricePrimer.getTripItemPricePrimer(), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.v2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25296I(tripsPlannedItemCard, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D0 */
    public static final InterfaceC28089c m25287D0(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC3048a interfaceC3048a2;
        interfaceC3048a.mo12271u(-2104937622);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2104937622, i14, -1, "com.eg.shareduicomponents.trips.tripItems.getSelectPackageViewModel (TripsUIPlannedItemCard.kt:440)");
        }
        InterfaceC60972b interfaceC60972bM25289E0 = m25289E0(tripsPlannedItemCard);
        InterfaceC28089c interfaceC28089cM83631d = null;
        InterfaceC60972b.TripsViewPackage tripsViewPackage = interfaceC60972bM25289E0 instanceof InterfaceC60972b.TripsViewPackage ? (InterfaceC60972b.TripsViewPackage) interfaceC60972bM25289E0 : null;
        if (tripsViewPackage == null) {
            interfaceC3048a2 = interfaceC3048a;
        } else {
            interfaceC3048a2 = interfaceC3048a;
            interfaceC28089cM83631d = C28088b.m83631d(tripsViewPackage.getPrimer(), null, null, null, interfaceC3048a2, 0, 14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a2.mo12262r();
        return interfaceC28089cM83631d;
    }

    /* renamed from: E */
    public static final boolean m25288E(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E0 */
    public static final InterfaceC60972b m25289E0(TripsPlannedItemCard tripsPlannedItemCard) {
        TripsPlannedItemCardAction tripsPlannedItemCardAction = tripsPlannedItemCard.getPlannedCardAction().getTripsPlannedItemCardAction();
        return C60974d.m190422a(tripsPlannedItemCardAction.getUiLinkAction(), tripsPlannedItemCardAction.getTripsViewPackageAction());
    }

    /* renamed from: F */
    public static final void m25290F(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F0 */
    public static final String m25291F0(InterfaceC60972b.Link link) {
        return link.getResource().getUri().getValue();
    }

    /* renamed from: G */
    public static final Unit m25292G(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: G0 */
    public static final TripsUIItemCardVoteActionCount m25293G0(List<TripsPlannedItemCard.CommentsAndVote> list) {
        Object next;
        Iterator<T> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((TripsPlannedItemCard.CommentsAndVote) next).getTripsUIItemCardVoteActionCount() != null) {
                break;
            }
        }
        TripsPlannedItemCard.CommentsAndVote commentsAndVote = (TripsPlannedItemCard.CommentsAndVote) next;
        if (commentsAndVote != null) {
            return commentsAndVote.getTripsUIItemCardVoteActionCount();
        }
        return null;
    }

    /* renamed from: H */
    public static final Unit m25294H(InterfaceC53449i1 interfaceC53449i1) {
        m25290F(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H0 */
    public static final InterfaceC5486c.TripsTruncated m25295H0(@NotNull TripsTruncatedText tripsTruncatedText) {
        Intrinsics.checkNotNullParameter(tripsTruncatedText, "<this>");
        return tripsTruncatedText.getTruncatedTextGraphic() == null ? new InterfaceC5486c.TripsTruncated(null, tripsTruncatedText.getText(), tripsTruncatedText.getAccessibility(), 1, null) : new InterfaceC5486c.TripsTruncated(new EgdsGraphicText(tripsTruncatedText.getText(), new EgdsGraphicText.Graphic(tripsTruncatedText.getTruncatedTextGraphic().get__typename(), tripsTruncatedText.getTruncatedTextGraphic().getUIGraphicFragment()), null), null, tripsTruncatedText.getAccessibility(), 2, null);
    }

    /* renamed from: I */
    public static final Unit m25296I(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25286D(tripsPlannedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m25297J(final TripsPlannedItemCard tripsPlannedItemCard, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1898671034);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsPlannedItemCard) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1898671034, i16, -1, "com.eg.shareduicomponents.trips.tripItems.PlannedItemCardContent (TripsUIPlannedItemCard.kt:291)");
            }
            interfaceC3048aMo12172C.mo12271u(869379136);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: aw2.t2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5500e3.m25298K((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            int i18 = (i16 & 14) | 48;
            m25307T(tripsPlannedItemCard, C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048aMo12172C, i18, 0);
            m25286D(tripsPlannedItemCard, C2043r1.m7573h(companion2, 0.0f, 1, null), interfaceC3048aMo12172C, i18, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.u2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25299L(tripsPlannedItemCard, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m25298K(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m25299L(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25297J(tripsPlannedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x023e  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: M */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25300M(@org.jetbrains.annotations.NotNull final e60.TripsPlannedItemCard r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 600
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5500e3.m25300M(e60.e, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: N */
    public static final Unit m25301N(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final Unit m25302O(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, tripsPlannedItemCard.getPrimary());
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final Unit m25303P(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m25304Q(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25300M(tripsPlannedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:75:? A[RETURN, SYNTHETIC] */
    /* renamed from: R */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25305R(final e60.TripsPlannedItemCard r14, androidx.compose.p019ui.Modifier r15, boolean r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 284
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5500e3.m25305R(e60.e, androidx.compose.ui.Modifier, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: S */
    public static final Unit m25306S(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25305R(tripsPlannedItemCard, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25307T(final e60.TripsPlannedItemCard r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 315
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5500e3.m25307T(e60.e, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: U */
    public static final Unit m25308U(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, false);
        return Unit.f159932a;
    }

    /* renamed from: V */
    public static final Unit m25309V(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25307T(tripsPlannedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: W */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25310W(final e60.TripsPlannedItemCard r17, androidx.compose.p019ui.Modifier r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 431
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5500e3.m25310W(e60.e, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: X */
    public static final Unit m25311X(InterfaceC77835d interfaceC77835d, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        Iterator it = signals.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Map m25312Y(Long l14) {
        return C89027h.m279694a(l14);
    }

    /* renamed from: Z */
    public static final Unit m25313Z(TripsPlannedItemCard tripsPlannedItemCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25310W(tripsPlannedItemCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m25315a0(final List<TripsPlannedItemCard.EnrichedSecondary> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(149841242);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(149841242, i15, -1, "com.eg.shareduicomponents.trips.tripItems.Secondaries (TripsUIPlannedItemCard.kt:447)");
            }
            if (list != null) {
                List<TripsPlannedItemCard.EnrichedSecondary> list2 = list;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    InterfaceC5486c interfaceC5486cM25245a = InterfaceC5486c.INSTANCE.m25245a(((TripsPlannedItemCard.EnrichedSecondary) it.next()).getTripsUIEnrichedSecondary());
                    if (interfaceC5486cM25245a instanceof InterfaceC5486c.EGDSGraphic) {
                        interfaceC3048aMo12172C.mo12271u(-702288710);
                        Modifier.Companion companion = Modifier.INSTANCE;
                        C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12271u(-1546668896);
                        Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O = new Function1() { // from class: aw2.e2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5500e3.m25317b0((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C62928j.m195884k(C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "trips-secondary-graphic-text"), 0.0f, ((InterfaceC5486c.EGDSGraphic) interfaceC5486cM25245a).getGraphicText(), null, null, interfaceC3048aMo12172C, 0, 26);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (interfaceC5486cM25245a instanceof InterfaceC5486c.EGDSPlain) {
                        interfaceC3048aMo12172C.mo12271u(-701875201);
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-1546658016);
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: aw2.f2
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5500e3.m25319c0((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                        C18465v0.m46468a(((InterfaceC5486c.EGDSPlain) interfaceC5486cM25245a).getText(), new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C77028m.m241497e(companion2, true, (Function1) objMo12199O2), "trips-secondary-plain-text"), 0, 0, null, interfaceC3048a2, AbstractC52073a.c.f208127f << 3, 56);
                        interfaceC3048aMo12172C = interfaceC3048a2;
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (interfaceC5486cM25245a instanceof InterfaceC5486c.TripsTruncated) {
                        interfaceC3048aMo12172C.mo12271u(-701497869);
                        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                        m25327g0((InterfaceC5486c.TripsTruncated) interfaceC5486cM25245a, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (interfaceC5486cM25245a instanceof InterfaceC5486c.TripsUIBadgeText) {
                        interfaceC3048aMo12172C.mo12271u(-701291750);
                        C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                        m25335k0((InterfaceC5486c.TripsUIBadgeText) interfaceC5486cM25245a, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1546637982);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    C2049t1.m7612a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    arrayList.add(Unit.f159932a);
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.g2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25321d0(list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m25317b0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m25319c0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m25321d0(List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25315a0(list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m25323e0(@NotNull final InterfaceC33205b media, Modifier modifier, boolean z14, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Modifier modifier2;
        final Modifier modifier3;
        final boolean z15;
        Intrinsics.checkNotNullParameter(media, "media");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1231378563);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(media) : interfaceC3048aMo12172C.mo12203Q(media) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier;
            z15 = z14;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                z14 = true;
            }
            boolean z16 = z14;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1231378563, i16, -1, "com.eg.shareduicomponents.trips.tripItems.TripsItemCardMedia (TripsUIPlannedItemCard.kt:267)");
            }
            if ((media instanceof InterfaceC33205b.CardGallery) || (media instanceof InterfaceC33205b.CardGalleryImageCarousel)) {
                interfaceC3048aMo12172C.mo12271u(-1330067864);
                modifier2 = modifier;
                C33236w.m98398M(media, modifier2, z16, interfaceC3048aMo12172C, i16 & 1022, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (!(media instanceof InterfaceC33205b.CardImage)) {
                    interfaceC3048aMo12172C.mo12271u(1065469669);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(-1329839580);
                C33236w.m98403R(((InterfaceC33205b.CardImage) media).getImage(), C3519q2.m15206a(modifier, "gallery-media-image-tag"), z16, interfaceC3048aMo12172C, i16 & 896, 0);
                interfaceC3048aMo12172C.mo12262r();
                modifier2 = modifier;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier2;
            z15 = z16;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.s2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25325f0(media, modifier3, z15, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m25325f0(InterfaceC33205b interfaceC33205b, Modifier modifier, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25323e0(interfaceC33205b, modifier, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m25327g0(final InterfaceC5486c.TripsTruncated tripsTruncated, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-923130259);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsTruncated) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-923130259, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsTruncatedSecondaryText (TripsUIPlannedItemCard.kt:490)");
            }
            if (tripsTruncated.getGraphicText() != null) {
                interfaceC3048aMo12172C.mo12271u(-1524470461);
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1613394597);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: aw2.k2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5500e3.m25329h0((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C62928j.m195883j(C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "trips-truncated-text"), 0.0f, tripsTruncated.getGraphicText(), null, C76975c.m241308e(738112311, true, new a(tripsTruncated), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 24576, 10);
                interfaceC3048aMo12172C.mo12262r();
            } else if (tripsTruncated.getPlainText() != null) {
                interfaceC3048aMo12172C.mo12271u(-1523514514);
                String plainText = tripsTruncated.getPlainText();
                int iM99604b = C33529t.INSTANCE.m99604b();
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                Modifier.Companion companion2 = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(1613432506);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tripsTruncated);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: aw2.m2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5500e3.m25331i0(tripsTruncated, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46468a(plainText, cVar, C3519q2.m15206a(C77028m.m241497e(companion2, true, (Function1) objMo12199O2), "trips-truncated-text"), iM99604b, 2, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 27648, 32);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1522933884);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.n2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25333j0(tripsTruncated, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m25329h0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final Unit m25331i0(InterfaceC5486c.TripsTruncated tripsTruncated, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibility = tripsTruncated.getAccessibility();
        if (accessibility != null) {
            C77035t.m241632d0(semantics, accessibility);
        }
        return Unit.f159932a;
    }

    /* renamed from: j0 */
    public static final Unit m25333j0(InterfaceC5486c.TripsTruncated tripsTruncated, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25327g0(tripsTruncated, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final void m25335k0(@NotNull final InterfaceC5486c.TripsUIBadgeText secondaryText, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(secondaryText, "secondaryText");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(893135007);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(secondaryText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(893135007, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUIBadgeTextItem (TripsUIPlannedItemCard.kt:540)");
            }
            final String accessibility = secondaryText.getAccessibility();
            if (accessibility == null) {
                accessibility = "";
            }
            TripsUIBadgeText.Badge badge = secondaryText.getBadge();
            EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
            if (egdsStandardBadge != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C2038p1 c2038p1 = C2038p1.f10238a;
                interfaceC3048aMo12172C.mo12271u(-1524546329);
                boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(accessibility);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: aw2.h2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5500e3.m25337l0(accessibility, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C35325f.m105605c(C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "trips-reviews-text"), egdsStandardBadge, null, interfaceC3048aMo12172C, 0, 4);
                String text = secondaryText.getText();
                interfaceC3048aMo12172C.mo12271u(-1524538911);
                if (text != null) {
                    C2049t1.m7612a(C2043r1.m7587v(companion, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                    Modifier modifierMo7513c = c2038p1.mo7513c(companion, companion2.m12806i());
                    interfaceC3048aMo12172C.mo12271u(-818824845);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: aw2.i2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C5500e3.m25339m0((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18465v0.m46468a(text, new AbstractC52073a.c(null, null, 0, null, 15, null), C3519q2.m15206a(C77028m.m241497e(modifierMo7513c, true, (Function1) objMo12199O2), "trips-secondary-plain-text"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.j2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25341n0(secondaryText, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l0 */
    public static final Unit m25337l0(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: m0 */
    public static final Unit m25339m0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: n0 */
    public static final Unit m25341n0(InterfaceC5486c.TripsUIBadgeText tripsUIBadgeText, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25335k0(tripsUIBadgeText, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o0 */
    public static final void m25343o0(@NotNull final TripItemPricePrimer primer, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(primer, "primer");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(975762838);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(primer) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(975762838, i15, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUIItemPrice (TripsUIPlannedItemCard.kt:535)");
            }
            C45537g1.m143492b(null, primer.getItemId(), null, null, null, false, null, null, null, interfaceC3048aMo12172C, 0, 509);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.c3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5500e3.m25345p0(primer, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p0 */
    public static final Unit m25345p0(TripItemPricePrimer tripItemPricePrimer, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25343o0(tripItemPricePrimer, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0215  */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [java.lang.Object, kotlin.coroutines.Continuation, n0.r2] */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* renamed from: q0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25347q0(@org.jetbrains.annotations.NotNull final e60.TripsPlannedItemCard r27, wt2.InterfaceC80867b r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 552
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5500e3.m25347q0(e60.e, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r0 */
    public static final Unit m25349r0(TripsPlannedItemCard tripsPlannedItemCard, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25347q0(tripsPlannedItemCard, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s0 */
    public static final boolean m25351s0(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t0 */
    public static final void m25353t0(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u0 */
    public static final Unit m25355u0(InterfaceC28089c interfaceC28089c, TripsPlannedItemCard tripsPlannedItemCard) {
        InterfaceC60972b interfaceC60972bM25289E0 = m25289E0(tripsPlannedItemCard);
        interfaceC28089c.mo83636a(interfaceC60972bM25289E0 != null ? interfaceC60972bM25289E0.getAnalytics() : null);
        return Unit.f159932a;
    }

    /* renamed from: v0 */
    public static final Unit m25357v0(InterfaceC28089c interfaceC28089c) {
        interfaceC28089c.resetState();
        return Unit.f159932a;
    }
}
