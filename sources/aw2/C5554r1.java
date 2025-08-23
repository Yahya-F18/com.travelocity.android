package aw2;

import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import aw2.C5554r1;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import e60.TripsItemCardMedia;
import e60.TripsUICanceledItemCard;
import ge.EgdsHeading;
import ge.EgdsStandardBadge;
import hw2.C33236w;
import hw2.InterfaceC33205b;
import iq1.C35325f;
import iw2.C35696j;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kb3.EnumC39133a;
import ke.ClientSideImpressionEventAnalytics;
import ke.HttpURI;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md0.uq4;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qq1.C62928j;
import qq1.C62931l;
import s72.C68042r;
import t50.TripsUIEnrichedSecondary;
import tz2.InterfaceC74590v;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xv3.InterfaceC84103o0;

/* compiled from: TripsUICanceledItemCard.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Le60/r0;", "tripsUICanceledItemCard", "Lwt2/b;", "navigator", "", "o", "(Le60/r0;Lwt2/b;Landroidx/compose/runtime/a;II)V", "h", "(Le60/r0;Landroidx/compose/runtime/a;I)V", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: aw2.r1 */
/* loaded from: classes2.dex */
public final class C5554r1 {

    /* compiled from: TripsUICanceledItemCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.TripsUICanceledItemCardKt$TripsUICanceledItemsCard$1$1", m123675f = "TripsUICanceledItemCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: aw2.r1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29644d;

        /* renamed from: e */
        public final /* synthetic */ TripsUICanceledItemCard f29645e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f29646f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f29645e = tripsUICanceledItemCard;
            this.f29646f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f29645e, this.f29646f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29644d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            TripsUICanceledItemCard.Analytics analytics = this.f29645e.getAnalytics();
            ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = analytics != null ? analytics.getClientSideImpressionEventAnalytics() : null;
            if (clientSideImpressionEventAnalytics != null) {
                InterfaceC74590v.a.m234672f(this.f29646f, clientSideImpressionEventAnalytics.getReferrerId(), clientSideImpressionEventAnalytics.getLinkName(), vr0.f205001h.getRawValue(), null, 8, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUICanceledItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: aw2.r1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUICanceledItemCard f29647d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f29648e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC80867b f29649f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f29650g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f29651h;

        /* compiled from: TripsUICanceledItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.r1$b$a */
        public static final class a implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public static final a f29652d = new a();

            /* renamed from: a */
            public final void m25506a(InterfaceC77038w clearAndSetSemantics) {
                Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
                C77035t.m241675z(clearAndSetSemantics);
                C77035t.m241666u0(clearAndSetSemantics, "gallery-media-image-tag");
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                m25506a(interfaceC77038w);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUICanceledItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.r1$b$b, reason: collision with other inner class name */
        public static final class C89289b implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f29653d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC33205b f29654e;

            /* renamed from: f */
            public final /* synthetic */ C3662g f29655f;

            public C89289b(C3662g c3662g, InterfaceC33205b interfaceC33205b, C3662g c3662g2) {
                this.f29653d = c3662g;
                this.f29654e = interfaceC33205b;
                this.f29655f = c3662g2;
            }

            /* renamed from: a */
            public final void m25507a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), this.f29653d.getStart(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getStart(), this.f29654e != null ? this.f29655f.getEnd() : constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
                constrainAs.m15655v(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m25507a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUICanceledItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.r1$b$c */
        public static final class c implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public static final c f29656d = new c();

            /* renamed from: a */
            public final void m25508a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
                InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m25508a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: TripsUICanceledItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.r1$b$d */
        public static final class d implements Function1<C3660f, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3662g f29657d;

            public d(C3662g c3662g) {
                this.f29657d = c3662g;
            }

            /* renamed from: a */
            public final void m25509a(C3660f constrainAs) {
                Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
                constrainAs.m15651q(constrainAs.getParent().getStart(), this.f29657d.getTop(), this.f29657d.getStart(), this.f29657d.getBottom(), (16128 & 16) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 32) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 64) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 128) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 256) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 512) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 1024) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 2048) != 0 ? C42759h.m134762p(0) : 0.0f, (16128 & 4096) != 0 ? 0.5f : 0.0f, (16128 & Segment.SIZE) != 0 ? 0.5f : 0.0f);
                constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15785a());
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
                m25509a(c3660f);
                return Unit.f159932a;
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: aw2.r1$b$e */
        public static final class e extends Lambda implements Function1<InterfaceC77038w, Unit> {

            /* renamed from: d */
            public final /* synthetic */ C3673l0 f29658d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(C3673l0 c3673l0) {
                super(1);
                this.f29658d = c3673l0;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
                invoke2(interfaceC77038w);
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull InterfaceC77038w semantics) {
                Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
                C3679o0.m15752a(semantics, this.f29658d);
            }
        }

        /* compiled from: ConstraintLayout.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: aw2.r1$b$f */
        public static final class f extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ int f29659d;

            /* renamed from: e */
            public final /* synthetic */ ConstraintLayoutScope f29660e;

            /* renamed from: f */
            public final /* synthetic */ Function0 f29661f;

            /* renamed from: g */
            public final /* synthetic */ TripsUICanceledItemCard f29662g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f29663h;

            /* renamed from: i */
            public final /* synthetic */ C20475j f29664i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
                super(2);
                this.f29660e = constraintLayoutScope;
                this.f29661f = function0;
                this.f29662g = tripsUICanceledItemCard;
                this.f29663h = interfaceC84103o0;
                this.f29664i = c20475j;
                this.f29659d = i14;
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC33205b interfaceC33205b;
                float fM48120B5;
                TripsItemCardMedia tripsItemCardMedia;
                if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                int helpersHashCode = this.f29660e.getHelpersHashCode();
                this.f29660e.mo15579m();
                ConstraintLayoutScope constraintLayoutScope = this.f29660e;
                interfaceC3048a.mo12271u(-103162528);
                ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
                C3662g c3662gM15583a = c3648aM15582q.m15583a();
                C3662g c3662gM15584b = c3648aM15582q.m15584b();
                C3662g c3662gM15585c = c3648aM15582q.m15585c();
                TripsUICanceledItemCard.Media media = this.f29662g.getMedia();
                InterfaceC33205b interfaceC33205bM98359a = (media == null || (tripsItemCardMedia = media.getTripsItemCardMedia()) == null) ? null : InterfaceC33205b.INSTANCE.m98359a(tripsItemCardMedia);
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM6657c = FocusableKt.m6657c(companion, true, null, 2, null);
                interfaceC3048a.mo12271u(-1527338180);
                boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new d(c3662gM15584b);
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6657c, c3662gM15583a, (Function1) objMo12199O);
                interfaceC3048a.mo12271u(-1527323564);
                if (interfaceC33205bM98359a == null) {
                    interfaceC33205b = interfaceC33205bM98359a;
                } else if (interfaceC33205bM98359a instanceof InterfaceC33205b.CardGallery) {
                    interfaceC3048a.mo12271u(-528420110);
                    C33236w.m98398M(interfaceC33205bM98359a, modifierM15580o, false, interfaceC3048a, 0, 4);
                    interfaceC33205b = interfaceC33205bM98359a;
                    interfaceC3048a.mo12262r();
                } else {
                    interfaceC33205b = interfaceC33205bM98359a;
                    if (interfaceC33205b instanceof InterfaceC33205b.CardImage) {
                        interfaceC3048a.mo12271u(-528411876);
                        Image image = ((InterfaceC33205b.CardImage) interfaceC33205b).getImage();
                        interfaceC3048a.mo12271u(-528405648);
                        Object objMo12199O2 = interfaceC3048a.mo12199O();
                        if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = a.f29652d;
                            interfaceC3048a.mo12187I(objMo12199O2);
                        }
                        interfaceC3048a.mo12262r();
                        C33236w.m98403R(image, C77028m.m241495c(modifierM15580o, (Function1) objMo12199O2), false, interfaceC3048a, 0, 4);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-528394904);
                        interfaceC3048a.mo12262r();
                    }
                }
                interfaceC3048a.mo12262r();
                if (interfaceC33205b == null) {
                    interfaceC3048a.mo12271u(-1527290066);
                    fM48120B5 = C18518c.f60317a.m48461s5(interfaceC3048a, C18518c.f60318b);
                } else {
                    interfaceC3048a.mo12271u(-1527289234);
                    fM48120B5 = C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b);
                }
                interfaceC3048a.mo12262r();
                float f14 = fM48120B5;
                interfaceC3048a.mo12271u(-1527284377);
                boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15585c) | interfaceC3048a.mo12203Q(interfaceC33205b) | interfaceC3048a.mo12268t(c3662gM15583a);
                Object objMo12199O3 = interfaceC3048a.mo12199O();
                if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O3 = new C89289b(c3662gM15585c, interfaceC33205b, c3662gM15583a);
                    interfaceC3048a.mo12187I(objMo12199O3);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM7352o = C1998d1.m7352o(constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O3), f14, 0.0f, 0.0f, 0.0f, 14, null);
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12805h(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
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
                C5554r1.m25491h(this.f29662g, interfaceC3048a, 0);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12271u(-1527262146);
                Object objMo12199O4 = interfaceC3048a.mo12199O();
                if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O4 = c.f29656d;
                    interfaceC3048a.mo12187I(objMo12199O4);
                }
                interfaceC3048a.mo12262r();
                Modifier modifierM15580o2 = constraintLayoutScope.m15580o(companion, c3662gM15585c, (Function1) objMo12199O4);
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12809l(), interfaceC3048a, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                InterfaceC84103o0 interfaceC84103o0 = this.f29663h;
                C20475j c20475j = this.f29664i;
                TripsUICanceledItemCard.Menu menu = this.f29662g.getMenu();
                C35696j.m106767e(interfaceC84103o0, c20475j, menu != null ? menu.getTripsUIItemCardMenu() : null, interfaceC3048a, C20475j.f70343e << 3);
                interfaceC3048a.mo12244l();
                interfaceC3048a.mo12262r();
                if (this.f29660e.getHelpersHashCode() != helpersHashCode) {
                    this.f29661f.invoke();
                }
            }
        }

        public b(TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b, InterfaceC84103o0 interfaceC84103o0, C20475j c20475j) {
            this.f29647d = tripsUICanceledItemCard;
            this.f29648e = interfaceC74590v;
            this.f29649f = interfaceC80867b;
            this.f29650g = interfaceC84103o0;
            this.f29651h = c20475j;
        }

        /* renamed from: i */
        public static final Unit m25503i(TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC74590v interfaceC74590v, InterfaceC80867b interfaceC80867b) {
            UiLinkAction uiLinkAction = tripsUICanceledItemCard.getCancelledCardAction().getUiLinkAction();
            if (uiLinkAction != null) {
                HttpURI httpURI = uiLinkAction.getResource().getUri().getHttpURI();
                String value = httpURI != null ? httpURI.getValue() : null;
                uq4 target = uiLinkAction.getTarget();
                if (value != null && value.length() != 0) {
                    C68042r.m213549l(interfaceC74590v, tripsUICanceledItemCard.getCancelledCardAction().getUiLinkAction().getAnalytics().getClientSideAnalytics());
                    interfaceC80867b.navigate(new InterfaceC80868c.e(value, C80871f.m255876g(target), false, false, false, 28, null));
                }
            }
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m25504k(TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC77038w semantics) {
            String accessibility;
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            UiLinkAction uiLinkAction = tripsUICanceledItemCard.getCancelledCardAction().getUiLinkAction();
            if (uiLinkAction != null && (accessibility = uiLinkAction.getAccessibility()) != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
            C77035t.m241600E0(semantics, 1.0f);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m25505h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1107064960, i14, -1, "com.eg.shareduicomponents.trips.tripItems.TripsUICanceledItemsCard.<anonymous> (TripsUICanceledItemCard.kt:100)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-988655839);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f29647d) | interfaceC3048a.mo12203Q(this.f29648e) | interfaceC3048a.mo12203Q(this.f29649f);
            final TripsUICanceledItemCard tripsUICanceledItemCard = this.f29647d;
            final InterfaceC74590v interfaceC74590v = this.f29648e;
            final InterfaceC80867b interfaceC80867b = this.f29649f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: aw2.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5554r1.b.m25503i(tripsUICanceledItemCard, interfaceC74590v, interfaceC80867b);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            interfaceC3048a.mo12271u(-988622814);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f29647d);
            final TripsUICanceledItemCard tripsUICanceledItemCard2 = this.f29647d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: aw2.t1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5554r1.b.m25504k(tripsUICanceledItemCard2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM8471d, false, (Function1) objMo12199O2, 1, null);
            TripsUICanceledItemCard tripsUICanceledItemCard3 = this.f29647d;
            InterfaceC84103o0 interfaceC84103o0 = this.f29650g;
            C20475j c20475j = this.f29651h;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7348k = C1998d1.m7348k(C2043r1.m7573h(companion, 0.0f, 1, null), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O3 == companion3.m12453a()) {
                objMo12199O3 = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O3;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion3.m12453a()) {
                objMo12199O4 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O4;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (objMo12199O5 == companion3.m12453a()) {
                objMo12199O5 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O5, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7348k, false, new e(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new f(constraintLayoutScope, 0, pairM15574j.m122968b(), tripsUICanceledItemCard3, interfaceC84103o0, c20475j)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m25505h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m25491h(final TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1552140925);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUICanceledItemCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1552140925, i15, -1, "com.eg.shareduicomponents.trips.tripItems.CardBody (TripsUICanceledItemCard.kt:211)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TripsUICanceledItemCard.Badge badge = tripsUICanceledItemCard.getBadge();
            EgdsStandardBadge egdsStandardBadge = badge != null ? badge.getEgdsStandardBadge() : null;
            interfaceC3048aMo12172C.mo12271u(-2121237294);
            if (egdsStandardBadge != null) {
                interfaceC3048aMo12172C.mo12271u(-471016987);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: aw2.l1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5554r1.m25495l((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C35325f.m105605c(C3519q2.m15206a(C77028m.m241497e(companion, true, (Function1) objMo12199O), "canceled"), egdsStandardBadge, null, interfaceC3048aMo12172C, 0, 4);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                C2049t1.m7612a(C2043r1.m7587v(companion, C42759h.m134762p(1)), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-2121225050);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion3 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion3.m12453a()) {
                objMo12199O2 = new Function1() { // from class: aw2.m1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C5554r1.m25496m((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C62931l.m195906b(C77028m.m241497e(companion, true, (Function1) objMo12199O2), new EgdsHeading(tripsUICanceledItemCard.getPrimary(), um0.f202305l), EnumC39133a.f151750h, null, 0, interfaceC3048aMo12172C, 384, 24);
            float f14 = 1;
            C2049t1.m7612a(C2043r1.m7587v(companion, C42759h.m134762p(f14)), interfaceC3048aMo12172C, 6);
            TripsUICanceledItemCard.Logo logo = tripsUICanceledItemCard.getLogo();
            final Image image = logo != null ? logo.getImage() : null;
            interfaceC3048aMo12172C.mo12271u(-2121214572);
            if (image != null) {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(image.m120543g(), false, null, false, 12, null);
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                Modifier modifierM15206a = C3519q2.m15206a(companion, "logo");
                interfaceC3048aMo12172C.mo12271u(-470989608);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(image);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion3.m12453a()) {
                    objMo12199O3 = new Function1() { // from class: aw2.n1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5554r1.m25492i(image, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                interfaceC3048aMo12172C.mo12262r();
                Modifier modifierM241498f = C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O3, 1, null);
                EnumC62199a enumC62199a = EnumC62199a.f247576m;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                C18399a0.m45666b(remote, modifierM241498f, null, new AbstractC62205g.SizeValue(c18518c.m48191K4(interfaceC3048aMo12172C, i16), c18518c.m48295X4(interfaceC3048aMo12172C, i16), null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8100);
                interfaceC3048aMo12172C = interfaceC3048a2;
                C2049t1.m7612a(C2043r1.m7587v(companion, C42759h.m134762p(f14)), interfaceC3048aMo12172C, 6);
            }
            interfaceC3048aMo12172C.mo12262r();
            List<TripsUICanceledItemCard.EnrichedSecondary> listM71369e = tripsUICanceledItemCard.m71369e();
            interfaceC3048aMo12172C.mo12271u(-2121190502);
            if (listM71369e != null) {
                List<TripsUICanceledItemCard.EnrichedSecondary> list = listM71369e;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    TripsUIEnrichedSecondary tripsUIEnrichedSecondary = ((TripsUICanceledItemCard.EnrichedSecondary) it.next()).getTripsUIEnrichedSecondary();
                    if (tripsUIEnrichedSecondary.getEgdsGraphicText() != null) {
                        interfaceC3048aMo12172C.mo12271u(-1715189531);
                        Modifier.Companion companion4 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-470966299);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new Function1() { // from class: aw2.o1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5554r1.m25493j((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C62928j.m195884k(C3519q2.m15206a(C77028m.m241497e(companion4, true, (Function1) objMo12199O4), "graphicText"), 0.0f, tripsUIEnrichedSecondary.getEgdsGraphicText(), null, null, interfaceC3048aMo12172C, 0, 26);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (tripsUIEnrichedSecondary.getEgdsPlainText() != null) {
                        interfaceC3048aMo12172C.mo12271u(-1714817438);
                        Modifier.Companion companion5 = Modifier.INSTANCE;
                        interfaceC3048aMo12172C.mo12271u(-470954651);
                        Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new Function1() { // from class: aw2.p1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C5554r1.m25494k((InterfaceC77038w) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                        C18465v0.m46468a(tripsUIEnrichedSecondary.getEgdsPlainText().getText(), new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C3519q2.m15206a(C77028m.m241497e(companion5, true, (Function1) objMo12199O5), "egdsText"), 0, 0, null, interfaceC3048a3, AbstractC52073a.c.f208127f << 3, 56);
                        interfaceC3048aMo12172C = interfaceC3048a3;
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1714375905);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                    arrayList.add(Unit.f159932a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: aw2.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5554r1.m25497n(tripsUICanceledItemCard, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m25492i(Image image, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, image.m120541e());
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m25493j(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m25494k(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m25495l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m25496m(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m25497n(TripsUICanceledItemCard tripsUICanceledItemCard, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m25491h(tripsUICanceledItemCard, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016a  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25498o(@org.jetbrains.annotations.NotNull final e60.TripsUICanceledItemCard r25, wt2.InterfaceC80867b r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 381
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: aw2.C5554r1.m25498o(e60.r0, wt2.b, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m25499p(TripsUICanceledItemCard tripsUICanceledItemCard, InterfaceC80867b interfaceC80867b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25498o(tripsUICanceledItemCard, interfaceC80867b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
