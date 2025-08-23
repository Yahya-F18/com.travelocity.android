package d12;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import com.google.android.play.core.appupdate.InterfaceC19118b;
import d12.C21099z;
import du3.C23268a;
import e12.AppUpgradeButton;
import e12.RecommendedUpdateBannerModel;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.AbstractC52077e;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p307i2.C33519j;
import p396l2.C42769r;
import p658v0.C76975c;
import tz2.InterfaceC74590v;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: RecommendedUpdateBanner.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\u001a'\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a7\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a-\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0017\u0010\u0016\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u0000H\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a%\u0010\u001a\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Le12/c;", "data", "Lkotlin/Function0;", "", "onBannerClosed", "p", "(Le12/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "scope", "Landroidx/compose/material/f2;", "modalBottomSheetState", "Ltz2/v;", "tracking", "Lcom/google/android/play/core/appupdate/b;", "appUpdateManager", "k", "(Le12/c;Lxv3/o0;Landroidx/compose/material/f2;Ltz2/v;Lcom/google/android/play/core/appupdate/b;Landroidx/compose/runtime/a;I)V", "onClickNotNowButton", "Landroidx/compose/ui/Modifier;", "modifier", "y", "(Le12/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "s", "(Le12/c;Landroidx/compose/runtime/a;I)V", "w", "onClickCloseIcon", "u", "(Le12/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: d12.z */
/* loaded from: classes19.dex */
public final class C21099z {

    /* compiled from: RecommendedUpdateBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBannerKt$RecommendedBannerSheet$1$1$1$1", m123675f = "RecommendedUpdateBanner.kt", m123676l = {116}, m123677m = "invokeSuspend")
    /* renamed from: d12.z$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72867d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f72868e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f72868e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f72868e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72867d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f72868e;
                this.f72867d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RecommendedUpdateBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBannerKt$RecommendedBannerSheet$1$2$1$1", m123675f = "RecommendedUpdateBanner.kt", m123676l = {TripsIconAnimationConstants.RingAnimation.ANIMATION_ROTATION_DURATION}, m123677m = "invokeSuspend")
    /* renamed from: d12.z$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72869d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f72870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f72870e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f72870e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72869d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f72870e;
                this.f72869d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RecommendedUpdateBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBannerKt$RecommendedBannerSheet$1$3$1$1", m123675f = "RecommendedUpdateBanner.kt", m123676l = {134}, m123677m = "invokeSuspend")
    /* renamed from: d12.z$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72871d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f72872e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C2738f2 c2738f2, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f72872e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f72872e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f72871d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f72872e;
                this.f72871d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RecommendedUpdateBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBannerKt$RecommendedUpdateBanner$2$1", m123675f = "RecommendedUpdateBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: d12.z$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f72873d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f72874e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f72875f;

        /* renamed from: g */
        public final /* synthetic */ RecommendedUpdateBannerModel f72876g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f72877h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, RecommendedUpdateBannerModel recommendedUpdateBannerModel, Function0<Unit> function0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f72874e = c2738f2;
            this.f72875f = interfaceC74590v;
            this.f72876g = recommendedUpdateBannerModel;
            this.f72877h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f72874e, this.f72875f, this.f72876g, this.f72877h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f72873d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f72874e.m10805e() == EnumC2743g2.Hidden) {
                this.f72875f.track(C21072a.m61980a("recommended_upgrade_dismiss"), this.f72876g.getCloseIconClickAnalytics());
                this.f72877h.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: RecommendedUpdateBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: d12.z$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ RecommendedUpdateBannerModel f72878d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Integer> f72879e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Integer> f72880f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f72881g;

        /* renamed from: h */
        public final /* synthetic */ C2738f2 f72882h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC84103o0 f72883i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC19118b f72884j;

        /* compiled from: RecommendedUpdateBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: d12.z$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ RecommendedUpdateBannerModel f72885d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC84103o0 f72886e;

            /* renamed from: f */
            public final /* synthetic */ C2738f2 f72887f;

            /* renamed from: g */
            public final /* synthetic */ InterfaceC74590v f72888g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC19118b f72889h;

            public a(RecommendedUpdateBannerModel recommendedUpdateBannerModel, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, InterfaceC19118b interfaceC19118b) {
                this.f72885d = recommendedUpdateBannerModel;
                this.f72886e = interfaceC84103o0;
                this.f72887f = c2738f2;
                this.f72888g = interfaceC74590v;
                this.f72889h = interfaceC19118b;
            }

            /* renamed from: a */
            public final void m62051a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-424579833, i14, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBanner.<anonymous>.<anonymous> (RecommendedUpdateBanner.kt:96)");
                }
                C21099z.m62030k(this.f72885d, this.f72886e, this.f72887f, this.f72888g, this.f72889h, interfaceC3048a, C2738f2.f14586e << 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m62051a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public e(RecommendedUpdateBannerModel recommendedUpdateBannerModel, InterfaceC53449i1<Integer> interfaceC53449i1, InterfaceC53449i1<Integer> interfaceC53449i12, InterfaceC74590v interfaceC74590v, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, InterfaceC19118b interfaceC19118b) {
            this.f72878d = recommendedUpdateBannerModel;
            this.f72879e = interfaceC53449i1;
            this.f72880f = interfaceC53449i12;
            this.f72881g = interfaceC74590v;
            this.f72882h = c2738f2;
            this.f72883i = interfaceC84103o0;
            this.f72884j = interfaceC19118b;
        }

        /* renamed from: i */
        public static final Unit m62048i(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layout) {
            Intrinsics.checkNotNullParameter(layout, "layout");
            interfaceC53449i1.setValue(Integer.valueOf(C42769r.m134845f(layout.mo14052b())));
            interfaceC53449i12.setValue(Integer.valueOf(C42769r.m134846g(layout.mo14052b())));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m62049k(InterfaceC74590v interfaceC74590v, RecommendedUpdateBannerModel recommendedUpdateBannerModel) {
            interfaceC74590v.track(C21072a.m61981b("recommended_upgrade"), recommendedUpdateBannerModel.getOnShowScreenAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m62050h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1830424082, i14, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBanner.<anonymous> (RecommendedUpdateBanner.kt:72)");
            }
            Modifier modifierM6657c = FocusableKt.m6657c(Modifier.INSTANCE, false, null, 3, null);
            interfaceC3048a.mo12271u(-357159993);
            final InterfaceC53449i1<Integer> interfaceC53449i1 = this.f72879e;
            final InterfaceC53449i1<Integer> interfaceC53449i12 = this.f72880f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function1() { // from class: d12.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21099z.e.m62048i(interfaceC53449i1, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(modifierM6657c, (Function1) objMo12199O);
            String onShowScreenAnalytics = this.f72878d.getOnShowScreenAnalytics();
            ComposableSize composableSize = new ComposableSize(this.f72879e.getValue().intValue(), this.f72880f.getValue().intValue());
            interfaceC3048a.mo12271u(-357145479);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f72881g) | interfaceC3048a.mo12268t(this.f72878d);
            final InterfaceC74590v interfaceC74590v = this.f72881g;
            final RecommendedUpdateBannerModel recommendedUpdateBannerModel = this.f72878d;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: d12.b0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21099z.e.m62049k(interfaceC74590v, recommendedUpdateBannerModel);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(-424579833, true, new a(this.f72878d, this.f72883i, this.f72882h, this.f72881g, this.f72884j), interfaceC3048a, 54)), C3519q2.m15206a(C78233p.m245735z(modifierM14150a, onShowScreenAnalytics, composableSize, false, false, false, null, (Function0) objMo12199O2, 60, null), "RecommendedUpdateBottomSheet"), this.f72882h, false, true, false, null, interfaceC3048a, AbstractC7990d.c.f41033d | 24576 | (C2738f2.f14586e << 6), 104);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m62050h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: k */
    public static final void m62030k(RecommendedUpdateBannerModel recommendedUpdateBannerModel, final InterfaceC84103o0 interfaceC84103o0, final C2738f2 c2738f2, final InterfaceC74590v interfaceC74590v, final InterfaceC19118b interfaceC19118b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final RecommendedUpdateBannerModel recommendedUpdateBannerModel2 = recommendedUpdateBannerModel;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1014242342);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recommendedUpdateBannerModel2) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c2738f2) : interfaceC3048aMo12172C.mo12203Q(c2738f2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC19118b) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1014242342, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedBannerSheet (RecommendedUpdateBanner.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7561E = C2043r1.m7561E(companion, null, false, 3, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7561E);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(112055595);
            int i16 = i15 & 896;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2)));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: d12.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21099z.m62032m(interfaceC84103o0, c2738f2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15 & 14;
            m62040u(recommendedUpdateBannerModel2, (Function0) objMo12199O, interfaceC3048aMo12172C, i17);
            m62042w(recommendedUpdateBannerModel2, interfaceC3048aMo12172C, i17);
            m62038s(recommendedUpdateBannerModel2, interfaceC3048aMo12172C, i17);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), 0.0f, 1, null);
            AppUpgradeButton buttonAppUpgrade = recommendedUpdateBannerModel2.getButtonAppUpgrade();
            interfaceC3048aMo12172C.mo12271u(112067403);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2)));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: d12.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21099z.m62033n(interfaceC84103o0, c2738f2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21085l.m61995k(modifierM7573h, 0, buttonAppUpgrade, interfaceC19118b, (Function0) objMo12199O2, "recommended_upgrade_accepted", interfaceC74590v, interfaceC3048aMo12172C, ((i15 >> 3) & 7168) | 196656 | ((i15 << 9) & 3670016), 0);
            interfaceC3048aMo12172C.mo12271u(112078631);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i16 == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c2738f2)));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: d12.t
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C21099z.m62031l(interfaceC84103o0, c2738f2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            recommendedUpdateBannerModel2 = recommendedUpdateBannerModel;
            m62044y(recommendedUpdateBannerModel2, (Function0) objMo12199O3, C1998d1.m7352o(c2044s.mo7548c(C3519q2.m15206a(companion, "RecommendedUpdateNotNowButton"), companion2.m12804g()), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i18), 5, null), interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21099z.m62034o(recommendedUpdateBannerModel2, interfaceC84103o0, c2738f2, interfaceC74590v, interfaceC19118b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m62031l(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m62032m(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m62033n(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m62034o(RecommendedUpdateBannerModel recommendedUpdateBannerModel, InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, InterfaceC19118b interfaceC19118b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62030k(recommendedUpdateBannerModel, interfaceC84103o0, c2738f2, interfaceC74590v, interfaceC19118b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m62035p(@org.jetbrains.annotations.NotNull e12.RecommendedUpdateBannerModel r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 423
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: d12.C21099z.m62035p(e12.c, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m62036q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m62037r(RecommendedUpdateBannerModel recommendedUpdateBannerModel, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m62035p(recommendedUpdateBannerModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m62038s(final RecommendedUpdateBannerModel recommendedUpdateBannerModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-294220280);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recommendedUpdateBannerModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-294220280, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateBody (RecommendedUpdateBanner.kt:164)");
            }
            String body = recommendedUpdateBannerModel.getBody();
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "RecommendedUpdateBody"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18465v0.m46468a(body, cVar, C1998d1.m7349l(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16)), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21099z.m62039t(recommendedUpdateBannerModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m62039t(RecommendedUpdateBannerModel recommendedUpdateBannerModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62038s(recommendedUpdateBannerModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m62040u(final RecommendedUpdateBannerModel recommendedUpdateBannerModel, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(50006200);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recommendedUpdateBannerModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(50006200, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateCloseButton (RecommendedUpdateBanner.kt:204)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "RecommendedUpdateCloseButton");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, false, false, false, recommendedUpdateBannerModel.getCloseIconClickContentDescription(), 60, null), function0, C1998d1.m7352o(modifierM15206a, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), null, interfaceC3048aMo12172C, i15 & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21099z.m62041v(recommendedUpdateBannerModel, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m62041v(RecommendedUpdateBannerModel recommendedUpdateBannerModel, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62040u(recommendedUpdateBannerModel, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m62042w(final RecommendedUpdateBannerModel recommendedUpdateBannerModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-566179021);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recommendedUpdateBannerModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-566179021, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateHeader (RecommendedUpdateBanner.kt:182)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "RecommendedUpdateHeader"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C18400a1.m45685a(C1998d1.m7352o(modifierM7573h, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), new EGDSTypographyAttributes(recommendedUpdateBannerModel.getHeader(), null, false, null, null, C33519j.INSTANCE.m99525a(), 30, null), AbstractC52077e.e.f208193b, interfaceC3048aMo12172C, (AbstractC52077e.e.f208202k << 6) | (EGDSTypographyAttributes.f58720g << 3), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21099z.m62043x(recommendedUpdateBannerModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m62043x(RecommendedUpdateBannerModel recommendedUpdateBannerModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62042w(recommendedUpdateBannerModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m62044y(final RecommendedUpdateBannerModel recommendedUpdateBannerModel, final Function0<Unit> function0, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1227436688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(recommendedUpdateBannerModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1227436688, i15, -1, "com.eg.shareduicomponents.engagement.appstartup.RecommendedUpdateNotNowButton (RecommendedUpdateBanner.kt:151)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340253g, null, 2, null), null, recommendedUpdateBannerModel.getButtonNotNow(), false, false, false, recommendedUpdateBannerModel.getButtonNotNowContentDescription(), 58, null), function0, modifier, null, interfaceC3048aMo12172C, i15 & 1008, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: d12.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21099z.m62045z(recommendedUpdateBannerModel, function0, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m62045z(RecommendedUpdateBannerModel recommendedUpdateBannerModel, Function0 function0, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m62044y(recommendedUpdateBannerModel, function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
