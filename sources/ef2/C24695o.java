package ef2;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material.C2738f2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ff2.C27085a;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62201c;
import rz2.C66903q;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListItem;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: TotalPriceOnboardingBottomSheet.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a/\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a'\u0010\u000b\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a3\u0010\u0010\u001a\u00020\u0005*\u00020\r2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001d\u0010\u0012\u001a\u00020\u0005*\u00020\r2\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0018²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002"}, m122960d2 = {"Lef2/a;", "tnlFields", "", "isDarkTheme", "Lkotlin/Function0;", "", "onDismissRequest", "m", "(Lef2/a;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/material/f2;", "modalBottomSheetState", "p", "(Lef2/a;Landroidx/compose/material/f2;ZLandroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/q;", "Lxv3/o0;", "scope", "s", "(Landroidx/compose/foundation/layout/q;Lef2/a;Landroidx/compose/material/f2;Lxv3/o0;ZLandroidx/compose/runtime/a;I)V", "C", "(Landroidx/compose/foundation/layout/q;Lef2/a;Landroidx/compose/runtime/a;I)V", "z", "(Lef2/a;Landroidx/compose/runtime/a;I)V", "Lcq1/z;", "fullScreenDialogHelper", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ef2.o */
/* loaded from: classes19.dex */
public final class C24695o {

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetKt$TotalPriceOnboardingBottomSheet$1$1", m123675f = "TotalPriceOnboardingBottomSheet.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ef2.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88154d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f88155e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f88156f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C2738f2 c2738f2, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f88155e = c2738f2;
            this.f88156f = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f88155e, this.f88156f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f88154d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (!this.f88155e.m10812l()) {
                this.f88156f.invoke();
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetKt$TotalPriceOnboardingBottomSheet$2$1$1", m123675f = "TotalPriceOnboardingBottomSheet.kt", m123676l = {101}, m123677m = "invokeSuspend")
    /* renamed from: ef2.o$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88157d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f88158e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f88159f;

        /* renamed from: g */
        public final /* synthetic */ Context f88160g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f88158e = c2738f2;
            this.f88159f = interfaceC74590v;
            this.f88160g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f88158e, this.f88159f, this.f88160g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f88157d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f88158e;
                this.f88157d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC74590v.a.m234668b(this.f88159f, C27085a.m80405d("closed"), null, 2, null);
            C24696p.f88178a.m73029e(this.f88160g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ef2.o$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TotalPriceBottomSheetTnlFields f88161d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f88162e;

        /* renamed from: f */
        public final /* synthetic */ boolean f88163f;

        public c(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, C2738f2 c2738f2, boolean z14) {
            this.f88161d = totalPriceBottomSheetTnlFields;
            this.f88162e = c2738f2;
            this.f88163f = z14;
        }

        /* renamed from: a */
        public final void m73022a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1037855646, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheet.<anonymous> (TotalPriceOnboardingBottomSheet.kt:108)");
            }
            C24695o.m73011p(this.f88161d, this.f88162e, this.f88163f, interfaceC3048a, C2738f2.f14586e << 3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m73022a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetKt$TotalPriceOnboardingBottomSheetContent$1$1$1", m123675f = "TotalPriceOnboardingBottomSheet.kt", m123676l = {148}, m123677m = "invokeSuspend")
    /* renamed from: ef2.o$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88164d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f88165e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f88166f;

        /* renamed from: g */
        public final /* synthetic */ Context f88167g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f88165e = c2738f2;
            this.f88166f = interfaceC74590v;
            this.f88167g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f88165e, this.f88166f, this.f88167g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f88164d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f88165e;
                this.f88164d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC74590v.a.m234668b(this.f88166f, C27085a.m80405d("closed"), null, 2, null);
            C24696p.f88178a.m73029e(this.f88167g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ef2.o$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f88168d;

        /* renamed from: e */
        public final /* synthetic */ TotalPriceBottomSheetTnlFields f88169e;

        /* renamed from: f */
        public final /* synthetic */ C2738f2 f88170f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f88171g;

        /* renamed from: h */
        public final /* synthetic */ boolean f88172h;

        public e(InterfaceC74590v interfaceC74590v, TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, boolean z14) {
            this.f88168d = interfaceC74590v;
            this.f88169e = totalPriceBottomSheetTnlFields;
            this.f88170f = c2738f2;
            this.f88171g = interfaceC84103o0;
            this.f88172h = z14;
        }

        /* renamed from: a */
        public final void m73023a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1674418253, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetContent.<anonymous> (TotalPriceOnboardingBottomSheet.kt:132)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
            TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields = this.f88169e;
            C2738f2 c2738f2 = this.f88170f;
            InterfaceC84103o0 interfaceC84103o0 = this.f88171g;
            boolean z14 = this.f88172h;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048a, 48);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C24695o.m73014s(C2044s.f10280a, totalPriceBottomSheetTnlFields, c2738f2, interfaceC84103o0, z14, interfaceC3048a, 6 | (C2738f2.f14586e << 6));
            interfaceC3048a.mo12244l();
            InterfaceC74590v.a.m234668b(this.f88168d, C27085a.m80407f(), null, 2, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m73023a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetKt$TotalPriceOnboardingContent$3$2$1$1", m123675f = "TotalPriceOnboardingBottomSheet.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: ef2.o$f */
    public static final class f extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f88173d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f88174e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f88175f;

        /* renamed from: g */
        public final /* synthetic */ Context f88176g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context, Continuation<? super f> continuation) {
            super(2, continuation);
            this.f88174e = c2738f2;
            this.f88175f = interfaceC74590v;
            this.f88176g = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new f(this.f88174e, this.f88175f, this.f88176g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f88173d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f88174e;
                this.f88173d = 1;
                if (c2738f2.m10810j(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            InterfaceC74590v.a.m234668b(this.f88175f, C27085a.m80405d("got_it"), null, 2, null);
            C24696p.f88178a.m73029e(this.f88176g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((f) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TotalPriceOnboardingBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ef2.o$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TotalPriceBottomSheetTnlFields f88177d;

        public g(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields) {
            this.f88177d = totalPriceBottomSheetTnlFields;
        }

        /* renamed from: a */
        public final void m73024a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(494667011, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TotalPriceOnboardingBottomSheet.kt:246)");
            }
            C24695o.m73021z(this.f88177d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m73024a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m72992A(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String learnMoreHeader = totalPriceBottomSheetTnlFields != null ? totalPriceBottomSheetTnlFields.getLearnMoreHeader() : null;
        if (learnMoreHeader == null) {
            learnMoreHeader = "";
        }
        C77035t.m241632d0(semantics, learnMoreHeader);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m72993B(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m73021z(totalPriceBottomSheetTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m72994C(@NotNull final InterfaceC2039q interfaceC2039q, final TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1261634601);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(totalPriceBottomSheetTnlFields) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 17) == 16 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1261634601, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingText (TotalPriceOnboardingBottomSheet.kt:256)");
            }
            String header = totalPriceBottomSheetTnlFields != null ? totalPriceBottomSheetTnlFields.getHeader() : null;
            if (header == null) {
                header = "";
            }
            C18400a1.m45686b(header, AbstractC52077e.m.f208271b, null, null, false, null, null, 0, interfaceC3048aMo12172C, AbstractC52077e.m.f208280k << 3, 252);
            String subText = totalPriceBottomSheetTnlFields != null ? totalPriceBottomSheetTnlFields.getSubText() : null;
            C18400a1.m45686b(subText == null ? "" : subText, AbstractC52077e.b.f208165b, null, null, false, null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, AbstractC52077e.b.f208174k << 3, 124);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ef2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24695o.m72995D(interfaceC2039q, totalPriceBottomSheetTnlFields, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m72995D(InterfaceC2039q interfaceC2039q, TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m72994C(interfaceC2039q, totalPriceBottomSheetTnlFields, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0182  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73008m(@org.jetbrains.annotations.NotNull final ef2.TotalPriceBottomSheetTnlFields r16, boolean r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ef2.C24695o.m73008m(ef2.a, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m73009n(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context) {
        C84086k.m264625d(interfaceC84103o0, null, null, new b(c2738f2, interfaceC74590v, context, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m73010o(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73008m(totalPriceBottomSheetTnlFields, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m73011p(@NotNull TotalPriceBottomSheetTnlFields tnlFields, @NotNull C2738f2 c2738f2, boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields;
        final boolean z15;
        final C2738f2 modalBottomSheetState = c2738f2;
        Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-347394263);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tnlFields) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            totalPriceBottomSheetTnlFields = tnlFields;
            z15 = z14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-347394263, i16, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingBottomSheetContent (TotalPriceOnboardingBottomSheet.kt:123)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(969982749);
            boolean zMo12203Q = ((i16 & 112) == 32 || ((i16 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ef2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24695o.m73012q(coroutineScope, modalBottomSheetState, tracking, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0 function0 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            totalPriceBottomSheetTnlFields = tnlFields;
            z15 = z14;
            C87004d.m273024e(new AbstractC7990d.f("", function0, null, null, null, null, true, C76975c.m241308e(1674418253, true, new e(tracking, tnlFields, modalBottomSheetState, coroutineScope, z14), interfaceC3048aMo12172C, 54), 60, null), C3519q2.m15206a(Modifier.INSTANCE, "Total Price Bottom Sheet Tag"), c2738f2, true, false, false, null, interfaceC3048aMo12172C, 224304 | AbstractC7990d.f.f41048q | (C2738f2.f14586e << 6) | ((i16 << 3) & 896), 64);
            modalBottomSheetState = c2738f2;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ef2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24695o.m73013r(totalPriceBottomSheetTnlFields, modalBottomSheetState, z15, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m73012q(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context) {
        C84086k.m264625d(interfaceC84103o0, null, null, new d(c2738f2, interfaceC74590v, context, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m73013r(TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, C2738f2 c2738f2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73011p(totalPriceBottomSheetTnlFields, c2738f2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object, kotlin.jvm.internal.DefaultConstructorMarker, xb3.c] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* renamed from: s */
    public static final void m73014s(@NotNull final InterfaceC2039q interfaceC2039q, @NotNull final TotalPriceBottomSheetTnlFields tnlFields, @NotNull final C2738f2 modalBottomSheetState, @NotNull final InterfaceC84103o0 scope, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC74590v interfaceC74590v;
        C2008g c2008g;
        InterfaceC53449i1 interfaceC53449i1;
        ?? r64;
        Modifier.Companion companion;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(interfaceC2039q, "<this>");
        Intrinsics.checkNotNullParameter(tnlFields, "tnlFields");
        Intrinsics.checkNotNullParameter(modalBottomSheetState, "modalBottomSheetState");
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1164051931);
        if ((i14 & 48) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tnlFields) ? 32 : 16) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(modalBottomSheetState) : interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(scope) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9361) == 9360 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1164051931, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingContent (TotalPriceOnboardingBottomSheet.kt:173)");
            }
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1741968254);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(new C20520z(), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1741965325);
            m73020y(interfaceC53449i12).m59846d(interfaceC3048aMo12172C, C20520z.f70476c);
            interfaceC3048aMo12172C.mo12262r();
            String darkUrl = z14 ? tnlFields.getDarkUrl() : tnlFields.getUrl();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            C2008g c2008g2 = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g2.m7426g();
            InterfaceC3070c.Companion companion4 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion4.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion5 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion5.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion5.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion5.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion5.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion5.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(227173936);
            if (darkUrl == null) {
                i16 = i15;
                companion = companion3;
                interfaceC74590v = tracking;
                c2008g = c2008g2;
                interfaceC53449i1 = interfaceC53449i12;
                r64 = 0;
            } else {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(darkUrl, false, null, false, 14, null);
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                AbstractC62205g.SizeValue sizeValue = new AbstractC62205g.SizeValue(c18518c.m48199L4(interfaceC3048aMo12172C, i17), c18518c.m48199L4(interfaceC3048aMo12172C, i17), null);
                interfaceC74590v = tracking;
                c2008g = c2008g2;
                interfaceC53449i1 = interfaceC53449i12;
                r64 = 0;
                companion = companion3;
                i16 = i15;
                C18399a0.m45666b(remote, C3519q2.m15206a(companion3, z14 ? "Total Price Bottom Sheet Dark Image Tag" : "Total Price Bottom Sheet Image Tag"), null, sizeValue, null, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1572864, 0, 8116);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C18518c c18518c2 = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c2.m48517z5(interfaceC3048aMo12172C, i18)), companion4.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier.Companion companion6 = companion;
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion6);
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
            int i19 = i16 & 112;
            m72994C(C2044s.f10280a, tnlFields, interfaceC3048aMo12172C, 6 | i19);
            C2049t1.m7612a(C1998d1.m7352o(companion6, 0.0f, c18518c2.m48152F5(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            EnumC82438h enumC82438h = EnumC82438h.f340254h;
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(enumC82438h);
            String buttonPrimaryLabel = tnlFields.getButtonPrimaryLabel();
            Modifier modifierM7573h = C2043r1.m7573h(companion6, 0.0f, 1, r64);
            interfaceC3048aMo12172C.mo12271u(227221591);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ef2.i
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24695o.m73015t((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7573h, false, (Function1) objMo12199O2, 1, r64);
            interfaceC3048aMo12172C.mo12271u(227208639);
            final InterfaceC74590v interfaceC74590v2 = interfaceC74590v;
            boolean zMo12203Q = ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(modalBottomSheetState))) | interfaceC3048aMo12172C.mo12203Q(scope) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) | interfaceC3048aMo12172C.mo12203Q(context);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ef2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24695o.m73016u(scope, modalBottomSheetState, interfaceC74590v2, context);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45618g(primary, (Function0) objMo12199O3, modifierM241498f, null, buttonPrimaryLabel, null, false, false, false, null, interfaceC3048a3, 6, 1000);
            interfaceC3048a3.mo12271u(227227258);
            Object objMo12199O4 = interfaceC3048a3.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = new Function1() { // from class: ef2.k
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24695o.m73017v((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O4);
            }
            interfaceC3048a3.mo12262r();
            Modifier modifierM241498f2 = C77028m.m241498f(companion6, false, (Function1) objMo12199O4, 1, r64);
            AbstractC82441k.Tertiary tertiary = new AbstractC82441k.Tertiary(enumC82438h, r64, 2, r64);
            String learnMoreLabel = tnlFields.getLearnMoreLabel();
            interfaceC3048a3.mo12271u(227234992);
            boolean zMo12203Q2 = interfaceC3048a3.mo12203Q(interfaceC74590v2) | (i19 == 32);
            Object objMo12199O5 = interfaceC3048a3.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion2.m12453a()) {
                final InterfaceC53449i1 interfaceC53449i13 = interfaceC53449i1;
                objMo12199O5 = new Function0() { // from class: ef2.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24695o.m73018w(interfaceC74590v2, interfaceC53449i13, tnlFields);
                    }
                };
                interfaceC3048a3.mo12187I(objMo12199O5);
            }
            interfaceC3048a3.mo12262r();
            interfaceC3048a2 = interfaceC3048a3;
            EGDSButtonKt.m45618g(tertiary, (Function0) objMo12199O5, modifierM241498f2, null, learnMoreLabel, null, false, false, false, null, interfaceC3048a2, 6, 1000);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ef2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24695o.m73019x(interfaceC2039q, tnlFields, modalBottomSheetState, scope, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m73015t(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "Total Price Bottom Sheet Button Tag");
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m73016u(InterfaceC84103o0 interfaceC84103o0, C2738f2 c2738f2, InterfaceC74590v interfaceC74590v, Context context) {
        C84086k.m264625d(interfaceC84103o0, null, null, new f(c2738f2, interfaceC74590v, context, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m73017v(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241666u0(semantics, "Total Price Bottom Sheet Learn More Button Tag");
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m73018w(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields) {
        InterfaceC74590v.a.m234668b(interfaceC74590v, C27085a.m80406e(), null, 2, null);
        m73020y(interfaceC53449i1).m59848h(new FullScreenDialogData(null, null, null, null, null, null, C76975c.m241306c(494667011, true, new g(totalPriceBottomSheetTnlFields)), 0, null, 447, null));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m73019x(InterfaceC2039q interfaceC2039q, TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, C2738f2 c2738f2, InterfaceC84103o0 interfaceC84103o0, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m73014s(interfaceC2039q, totalPriceBottomSheetTnlFields, c2738f2, interfaceC84103o0, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final C20520z m73020y(InterfaceC53449i1<C20520z> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: z */
    public static final void m73021z(final TotalPriceBottomSheetTnlFields totalPriceBottomSheetTnlFields, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Triple<String, String, String> tripleM72986d;
        Triple<String, String, String> tripleM72986d2;
        Triple<String, String, String> tripleM72986d3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1862679005);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(totalPriceBottomSheetTnlFields) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1862679005, i15, -1, "com.eg.shareduicomponents.lodging.propertyListing.totalprice.TotalPriceOnboardingLearnMoreFullSheet (TotalPriceOnboardingBottomSheet.kt:269)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-1193637240);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ef2.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24695o.m72992A(totalPriceBottomSheetTnlFields, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifierM7348k, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48461s5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            AbstractC75457i.List1 list1 = new AbstractC75457i.List1(false, 1, null);
            String strM122988d = (totalPriceBottomSheetTnlFields == null || (tripleM72986d3 = totalPriceBottomSheetTnlFields.m72986d()) == null) ? null : tripleM72986d3.m122988d();
            if (strM122988d == null) {
                strM122988d = "";
            }
            EGDSListItem eGDSListItem = new EGDSListItem(strM122988d, null, 2, null);
            String strM122989e = (totalPriceBottomSheetTnlFields == null || (tripleM72986d2 = totalPriceBottomSheetTnlFields.m72986d()) == null) ? null : tripleM72986d2.m122989e();
            if (strM122989e == null) {
                strM122989e = "";
            }
            EGDSListItem eGDSListItem2 = new EGDSListItem(strM122989e, null, 2, null);
            String strM122990f = (totalPriceBottomSheetTnlFields == null || (tripleM72986d = totalPriceBottomSheetTnlFields.m72986d()) == null) ? null : tripleM72986d.m122990f();
            C18412c0.m45799e(list1, new AbstractC75458j.a(C41063f.m123530q(eGDSListItem, eGDSListItem2, new EGDSListItem(strM122990f != null ? strM122990f : "", null, 2, null))), null, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ef2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24695o.m72993B(totalPriceBottomSheetTnlFields, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
