package dt2;

import android.content.Context;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21575f;
import dt2.C23131h;
import du3.C23268a;
import ke.UiLinkAction;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;
import pc3.EnumC59867a;
import rz2.C66903q;
import s72.C68036l;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import wt2.C80871f;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;
import xv3.InterfaceC84103o0;

/* compiled from: TripsCollapsingAttachSavingsBanner.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ldt2/f;", "data", "", "b", "(Ldt2/f;Landroidx/compose/runtime/a;I)V", "", "timeLeft", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: dt2.h */
/* loaded from: classes2.dex */
public final class C23131h {

    /* compiled from: TripsCollapsingAttachSavingsBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBannerKt$TripsCollapsingAttachSavingsBanner$1$1", m123675f = "TripsCollapsingAttachSavingsBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: dt2.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f80610d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f80611e;

        /* renamed from: f */
        public final /* synthetic */ TripsCollapsingAttachSavingsBannerData f80612f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f80611e = interfaceC74590v;
            this.f80612f = tripsCollapsingAttachSavingsBannerData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f80611e, this.f80612f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f80610d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234672f(this.f80611e, this.f80612f.getImpressionAnalytics().getReferrerId(), this.f80612f.getImpressionAnalytics().getLinkName(), this.f80612f.getImpressionAnalytics().getEvent(), null, 8, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsCollapsingAttachSavingsBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: dt2.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsCollapsingAttachSavingsBannerData f80613d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC80867b f80614e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f80615f;

        /* renamed from: g */
        public final /* synthetic */ Context f80616g;

        /* compiled from: TripsCollapsingAttachSavingsBanner.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBannerKt$TripsCollapsingAttachSavingsBanner$2$1$1", m123675f = "TripsCollapsingAttachSavingsBanner.kt", m123676l = {60}, m123677m = "invokeSuspend")
        /* renamed from: dt2.h$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f80617d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f80618e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53434f1 f80619f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f80618e = interfaceC53449i1;
                this.f80619f = interfaceC53434f1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f80618e, this.f80619f, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0022  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
            /* JADX WARN: Removed duplicated region for block: B:17:0x004d  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x002a -> B:14:0x002d). Please report as a decompilation issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(java.lang.Object r6) {
                /*
                    r5 = this;
                    java.lang.Object r0 = du3.C23268a.m68194g()
                    int r1 = r5.f80617d
                    r2 = 1
                    if (r1 == 0) goto L17
                    if (r1 != r2) goto Lf
                    kotlin.ResultKt.m122984b(r6)
                    goto L2d
                Lf:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L17:
                    kotlin.ResultKt.m122984b(r6)
                L1a:
                    n0.f1 r6 = r5.f80619f
                    int r6 = dt2.C23131h.b.m67779h(r6)
                    if (r6 <= 0) goto L4d
                    r5.f80617d = r2
                    r3 = 1000(0x3e8, double:4.94E-321)
                    java.lang.Object r6 = xv3.C84143y0.m264760b(r3, r5)
                    if (r6 != r0) goto L2d
                    return r0
                L2d:
                    n0.f1 r6 = r5.f80619f
                    int r6 = dt2.C23131h.b.m67779h(r6)
                    n0.f1 r1 = r5.f80619f
                    int r6 = r6 + (-1)
                    dt2.C23131h.b.m67780i(r1, r6)
                    n0.f1 r6 = r5.f80619f
                    int r6 = dt2.C23131h.b.m67779h(r6)
                    if (r6 != 0) goto L1a
                    n0.i1<java.lang.Boolean> r6 = r5.f80618e
                    r1 = 0
                    java.lang.Boolean r1 = kotlin.coroutines.jvm.internal.Boxing.m123669a(r1)
                    r6.setValue(r1)
                    goto L1a
                L4d:
                    kotlin.Unit r5 = kotlin.Unit.f159932a
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: dt2.C23131h.b.a.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* compiled from: TripsCollapsingAttachSavingsBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: dt2.h$b$b, reason: collision with other inner class name */
        public static final class C89640b implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ Context f80620d;

            /* renamed from: e */
            public final /* synthetic */ TripsCollapsingAttachSavingsBannerData f80621e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f80622f;

            /* compiled from: TripsCollapsingAttachSavingsBanner.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: dt2.h$b$b$a */
            public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ TripsCollapsingAttachSavingsBannerData f80623d;

                /* renamed from: e */
                public final /* synthetic */ Context f80624e;

                public a(TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, Context context) {
                    this.f80623d = tripsCollapsingAttachSavingsBannerData;
                    this.f80624e = context;
                }

                /* renamed from: a */
                public final void m67787a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                    Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(234733331, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBanner.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsCollapsingAttachSavingsBanner.kt:93)");
                    }
                    TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData = this.f80623d;
                    Context context = this.f80624e;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a, 0);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                    C2038p1 c2038p1 = C2038p1.f10238a;
                    C18465v0.m46468a(tripsCollapsingAttachSavingsBannerData.getPrimary(), new AbstractC52073a.b(null, null, 0, null, 15, null), C3519q2.m15206a(C1998d1.m7350m(companion, C18518c.f60317a.m48112A5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), "CollapsingBannerPrimaryTestTag"), 0, 0, null, interfaceC3048a, AbstractC52073a.b.f208126f << 3, 56);
                    C18470y.m46500a(C68036l.m213517a(context, tripsCollapsingAttachSavingsBannerData.getEndIcon()), EnumC59867a.f237975f, C3519q2.m15206a(companion, "CollapsingBannerTrailingIconTestTag"), tripsCollapsingAttachSavingsBannerData.getEndIconContentDescription(), null, interfaceC3048a, 432, 16);
                    interfaceC3048a.mo12244l();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function3
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                    m67787a(interfaceC1813g, interfaceC3048a, num.intValue());
                    return Unit.f159932a;
                }
            }

            public C89640b(Context context, TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, InterfaceC53449i1<Boolean> interfaceC53449i1) {
                this.f80620d = context;
                this.f80621e = tripsCollapsingAttachSavingsBannerData;
                this.f80622f = interfaceC53449i1;
            }

            /* renamed from: a */
            public final void m67786a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1154847959, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBanner.<anonymous>.<anonymous> (TripsCollapsingAttachSavingsBanner.kt:81)");
                }
                int iM213517a = C68036l.m213517a(this.f80620d, this.f80621e.getStartIcon());
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7348k = C1998d1.m7348k(companion, C18518c.f60317a.m48517z5(interfaceC3048a, C18518c.f60318b));
                TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData = this.f80621e;
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f80622f;
                Context context = this.f80620d;
                C2008g.e eVarM7426g = C2008g.f10113a.m7426g();
                InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7348k);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                C18470y.m46500a(iM213517a, EnumC59867a.f237977h, C3519q2.m15206a(companion, "CollapsingBannerLeadingIconTestTag"), tripsCollapsingAttachSavingsBannerData.getStartIconContentDescription(), null, interfaceC3048a, 432, 16);
                C1811f.m6365e(c2038p1, interfaceC53449i1.getValue().booleanValue(), c2038p1.mo7513c(companion, companion2.m12806i()), null, null, null, C76975c.m241308e(234733331, true, new a(tripsCollapsingAttachSavingsBannerData, context), interfaceC3048a, 54), interfaceC3048a, 1572870, 28);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m67786a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public b(TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, InterfaceC80867b interfaceC80867b, InterfaceC74590v interfaceC74590v, Context context) {
            this.f80613d = tripsCollapsingAttachSavingsBannerData;
            this.f80614e = interfaceC80867b;
            this.f80615f = interfaceC74590v;
            this.f80616g = context;
        }

        /* renamed from: m */
        public static final InterfaceC53449i1 m67781m() {
            return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
        }

        /* renamed from: n */
        public static final int m67782n(InterfaceC53434f1 interfaceC53434f1) {
            return interfaceC53434f1.getIntValue();
        }

        /* renamed from: r */
        public static final void m67783r(InterfaceC53434f1 interfaceC53434f1, int i14) {
            interfaceC53434f1.setIntValue(i14);
        }

        /* renamed from: v */
        public static final Unit m67784v(InterfaceC53449i1 interfaceC53449i1, TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, InterfaceC80867b interfaceC80867b, InterfaceC74590v interfaceC74590v, InterfaceC53434f1 interfaceC53434f1) {
            InterfaceC80868c interfaceC80868cM255877h;
            if (((Boolean) interfaceC53449i1.getValue()).booleanValue()) {
                UiLinkAction link = tripsCollapsingAttachSavingsBannerData.getLink();
                if (link != null && (interfaceC80868cM255877h = C80871f.m255877h(link)) != null) {
                    interfaceC80867b.navigate(interfaceC80868cM255877h);
                }
            } else {
                interfaceC53449i1.setValue(Boolean.TRUE);
                m67783r(interfaceC53434f1, tripsCollapsingAttachSavingsBannerData.getCollapseDelaySeconds());
                InterfaceC74590v.a.m234672f(interfaceC74590v, tripsCollapsingAttachSavingsBannerData.getImpressionAnalytics().getReferrerId() + ".Expanded", null, null, null, 14, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m67785k(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        /* renamed from: k */
        public final void m67785k(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1547566357, i14, -1, "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBanner.<anonymous> (TripsCollapsingAttachSavingsBanner.kt:54)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048a.mo12271u(-1262800728);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: dt2.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23131h.b.m67781m();
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
            interfaceC3048a.mo12271u(-1262799127);
            TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData = this.f80613d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(tripsCollapsingAttachSavingsBannerData.getCollapseDelaySeconds());
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048a.mo12262r();
            Integer numValueOf = Integer.valueOf(m67782n(interfaceC53434f1));
            interfaceC3048a.mo12271u(-1262796064);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC53449i1);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new a(interfaceC53449i1, interfaceC53434f1, null);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C90423g0.m167427g(numValueOf, (Function2) objMo12199O3, interfaceC3048a, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "CollapsingBannerTestTag");
            EnumC68178c enumC68178c = EnumC68178c.f272727d;
            interfaceC3048a.mo12271u(-1262783985);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(interfaceC53449i1) | interfaceC3048a.mo12203Q(this.f80613d) | interfaceC3048a.mo12203Q(this.f80614e) | interfaceC3048a.mo12203Q(this.f80615f);
            final TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData2 = this.f80613d;
            final InterfaceC80867b interfaceC80867b = this.f80614e;
            final InterfaceC74590v interfaceC74590v = this.f80615f;
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O4 == companion.m12453a()) {
                Object obj = new Function0() { // from class: dt2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C23131h.b.m67784v(interfaceC53449i1, tripsCollapsingAttachSavingsBannerData2, interfaceC80867b, interfaceC74590v, interfaceC53434f1);
                    }
                };
                interfaceC3048a.mo12187I(obj);
                objMo12199O4 = obj;
            }
            interfaceC3048a.mo12262r();
            C18436j.m46020j(false, modifierM15206a, (Function0) objMo12199O4, null, enumC68178c, false, false, false, null, null, C76975c.m241308e(1154847959, true, new C89640b(this.f80616g, this.f80613d, interfaceC53449i1), interfaceC3048a, 54), interfaceC3048a, 24630, 6, 1000);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: b */
    public static final void m67775b(@NotNull final TripsCollapsingAttachSavingsBannerData data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1342524769);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1342524769, i15, -1, "com.eg.shareduicomponents.trips.attach.TripsCollapsingAttachSavingsBanner (TripsCollapsingAttachSavingsBanner.kt:42)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC80867b interfaceC80867b = (InterfaceC80867b) interfaceC3048aMo12172C.mo12231e(C80871f.m255875f());
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1138579790);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(data);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(tracking, data, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C21575f.m63405d(data.getTheme(), C76975c.m241308e(1547566357, true, new b(data, interfaceC80867b, tracking, context), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: dt2.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C23131h.m67776c(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: c */
    public static final Unit m67776c(TripsCollapsingAttachSavingsBannerData tripsCollapsingAttachSavingsBannerData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m67775b(tripsCollapsingAttachSavingsBannerData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
