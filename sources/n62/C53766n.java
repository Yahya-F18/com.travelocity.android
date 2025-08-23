package n62;

import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import d52.C21270a;
import du3.C23268a;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p356jr.FlightsMerchHubAncillaryAvailFailure;
import p62.PostAncillaryErrorDialogModel;
import p658v0.C76975c;
import pc3.EnumC59868b;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: PostAncillaryErrorDialog.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lp62/d;", "postAncillaryErrorDialogData", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp62/d;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: n62.n */
/* loaded from: classes19.dex */
public final class C53766n {

    /* compiled from: PostAncillaryErrorDialog.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: n62.n$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PostAncillaryErrorDialogModel f215464d;

        public a(PostAncillaryErrorDialogModel postAncillaryErrorDialogModel) {
            this.f215464d = postAncillaryErrorDialogModel;
        }

        /* renamed from: a */
        public final void m168514a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-276442145, i14, -1, "com.eg.shareduicomponents.flights.postancillary.FlightsPostAncillaryErrorDialog.<anonymous> (PostAncillaryErrorDialog.kt:40)");
            }
            String errorTitle = this.f215464d.getErrorTitle();
            String errorText = this.f215464d.getErrorText();
            String errorButtonLabel = this.f215464d.getErrorButtonLabel();
            Function0<Unit> function0M186557d = this.f215464d.m186557d();
            String errorSecondaryButtonLabel = this.f215464d.getErrorSecondaryButtonLabel();
            Function0<Unit> function0M186559f = this.f215464d.m186559f();
            FlightsMerchHubAncillaryAvailFailure.OnIcon onIcon = this.f215464d.getIcon().getOnIcon();
            String title = onIcon != null ? onIcon.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String str = title;
            FlightsMerchHubAncillaryAvailFailure.OnIcon onIcon2 = this.f215464d.getIcon().getOnIcon();
            String id4 = onIcon2 != null ? onIcon2.getId() : null;
            interfaceC3048a.mo12271u(-1454923513);
            Integer numM195972m = id4 != null ? C62963h.m195972m(id4, null, interfaceC3048a, 0, 1) : null;
            interfaceC3048a.mo12262r();
            C53782v.m168530h(errorTitle, errorText, errorButtonLabel, errorSecondaryButtonLabel, numM195972m != null ? numM195972m.intValue() : 0, str, null, EnumC59868b.f237986h, function0M186557d, function0M186559f, interfaceC3048a, 12582912, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m168514a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PostAncillaryErrorDialog.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.postancillary.PostAncillaryErrorDialogKt$FlightsPostAncillaryErrorDialog$onDismiss$1", m123675f = "PostAncillaryErrorDialog.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: n62.n$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f215465d;

        /* renamed from: e */
        public final /* synthetic */ PostAncillaryErrorDialogModel f215466e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(PostAncillaryErrorDialogModel postAncillaryErrorDialogModel, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f215466e = postAncillaryErrorDialogModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f215466e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f215465d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f215466e.m186555b().put(this.f215466e.getDialogId(), Boxing.m123669a(false));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: c */
    public static final void m168510c(@NotNull final PostAncillaryErrorDialogModel postAncillaryErrorDialogData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(postAncillaryErrorDialogData, "postAncillaryErrorDialogData");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2034641271);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2034641271, i15, -1, "com.eg.shareduicomponents.flights.postancillary.FlightsPostAncillaryErrorDialog (PostAncillaryErrorDialog.kt:24)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            if (Intrinsics.m123810e(postAncillaryErrorDialogData.m186555b().get(postAncillaryErrorDialogData.getDialogId()), Boolean.TRUE)) {
                interfaceC3048aMo12172C.mo12271u(-1998773687);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(postAncillaryErrorDialogData) | interfaceC3048aMo12172C.mo12203Q(coroutineScope);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: n62.l
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C53766n.m168511d(tracking, postAncillaryErrorDialogData, coroutineScope);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C87004d.m273023d(new AbstractC7990d.b((Function0) objMo12199O2, null, false, C76975c.m241308e(-276442145, true, new a(postAncillaryErrorDialogData), interfaceC3048aMo12172C, 54), 6, null), null, C2733e2.m10779j(EnumC2743g2.HalfExpanded, null, null, false, interfaceC3048aMo12172C, 6, 14), false, null, interfaceC3048aMo12172C, AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 26);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: n62.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C53766n.m168512e(postAncillaryErrorDialogData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m168511d(InterfaceC74590v interfaceC74590v, PostAncillaryErrorDialogModel postAncillaryErrorDialogModel, InterfaceC84103o0 interfaceC84103o0) {
        m168513f(interfaceC74590v, postAncillaryErrorDialogModel, interfaceC84103o0);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m168512e(PostAncillaryErrorDialogModel postAncillaryErrorDialogModel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m168510c(postAncillaryErrorDialogModel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m168513f(InterfaceC74590v interfaceC74590v, PostAncillaryErrorDialogModel postAncillaryErrorDialogModel, InterfaceC84103o0 interfaceC84103o0) {
        C68042r.m213549l(interfaceC74590v, C21270a.m62458a(postAncillaryErrorDialogModel.getDismissAnalytics()));
        C84086k.m264625d(interfaceC84103o0, null, null, new b(postAncillaryErrorDialogModel, null), 3, null);
    }
}
