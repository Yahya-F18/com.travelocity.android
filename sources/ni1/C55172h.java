package ni1;

import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import du3.C23268a;
import jh1.DialogData;
import ke.ClientSideAnalytics;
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
import li1.LXOverviewDataHelper;
import md0.jc3;
import mi1.C52281i;
import mi1.C52283k;
import ni1.C55172h;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import qh1.PDPDataHelper;
import s72.C68042r;
import si1.C68775m;
import tz2.InterfaceC74590v;
import uh1.C75635f;
import vh1.C77779b;
import vi1.C77827b;
import xv3.InterfaceC84103o0;
import yh1.LXGalleryDataHelper;
import yi1.LXStaticDetailsDataHelper;
import zh1.C87354l;
import zh1.C87361s;
import zi1.C87472t;
import zi1.C87473u;

/* compiled from: ActivityDetailDialogComponent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001am\u0010\u0014\u001a\u00020\u00122\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0010\u001a\u00020\u000e2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001ak\u0010\u001a\u001a\u00020\u00122\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0014\u0010\u0019\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0018\u0012\u0004\u0012\u00020\u00120\u0017H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a=\u0010!\u001a\u00020\u00122\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u001e\u001a\u00020\u000e2\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b!\u0010\"¨\u0006$²\u0006\u000e\u0010\u001e\u001a\u00020\u000e8\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010#\u001a\u0004\u0018\u00010\u00188\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ljh1/c;", "data", "Lqh1/a;", "pdpDataHelper", "Lzh1/s;", "galleryViewModelFactory", "Lmi1/k;", "overviewViewModelFactory", "Lzi1/u;", "staticViewModelFactory", "Lvi1/b;", "reviewsViewModelFactory", "Lvh1/b;", "faqViewModelFactory", "", "isUDPCarousel", "isOptimisedUDPEnabled", "Lkotlin/Function0;", "", "onDismiss", "h", "(Ljh1/c;Lqh1/a;Lzh1/s;Lmi1/k;Lzi1/u;Lvi1/b;Lvh1/b;ZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onShowMoreReviewsClicked", "Lkotlin/Function1;", "Lke/l;", "onReviewCloseAnalyticsUpdate", "r", "(Lqh1/a;Lzh1/s;Lmi1/k;Lzi1/u;Lvh1/b;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "activityID", "showReviewComponent", "Lmd0/jc3;", "shoppingPath", "t", "(Ljava/lang/String;Lvi1/b;ZLmd0/jc3;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "reviewCloseAnalytics", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ni1.h */
/* loaded from: classes18.dex */
public final class C55172h {

    /* compiled from: ActivityDetailDialogComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.dialog.ActivityDetailDialogComponentKt$ActivityDetailDialogComponent$2$1", m123675f = "ActivityDetailDialogComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ni1.h$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f218420d;

        /* renamed from: e */
        public final /* synthetic */ DialogData f218421e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f218422f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(DialogData dialogData, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f218421e = dialogData;
            this.f218422f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f218421e, this.f218422f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f218420d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            DialogData dialogData = this.f218421e;
            if (dialogData != null) {
                C68042r.m213549l(this.f218422f, dialogData.getClientSideAnalytics());
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityDetailDialogComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ni1.h$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ PDPDataHelper f218423d;

        /* renamed from: e */
        public final /* synthetic */ C87361s f218424e;

        /* renamed from: f */
        public final /* synthetic */ C52283k f218425f;

        /* renamed from: g */
        public final /* synthetic */ C87473u f218426g;

        /* renamed from: h */
        public final /* synthetic */ C77779b f218427h;

        /* renamed from: i */
        public final /* synthetic */ boolean f218428i;

        /* renamed from: j */
        public final /* synthetic */ boolean f218429j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f218430k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC53449i1<ClientSideAnalytics> f218431l;

        public b(PDPDataHelper pDPDataHelper, C87361s c87361s, C52283k c52283k, C87473u c87473u, C77779b c77779b, boolean z14, boolean z15, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i12) {
            this.f218423d = pDPDataHelper;
            this.f218424e = c87361s;
            this.f218425f = c52283k;
            this.f218426g = c87473u;
            this.f218427h = c77779b;
            this.f218428i = z14;
            this.f218429j = z15;
            this.f218430k = interfaceC53449i1;
            this.f218431l = interfaceC53449i12;
        }

        /* renamed from: i */
        public static final Unit m171722i(InterfaceC53449i1 interfaceC53449i1) {
            C55172h.m171710o(interfaceC53449i1, true);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m171723k(InterfaceC53449i1 interfaceC53449i1, ClientSideAnalytics clientSideAnalytics) {
            C55172h.m171712q(interfaceC53449i1, clientSideAnalytics);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m171724h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-170282777, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.dialog.ActivityDetailDialogComponent.<anonymous> (ActivityDetailDialogComponent.kt:80)");
            }
            PDPDataHelper pDPDataHelper = this.f218423d;
            C87361s c87361s = this.f218424e;
            C52283k c52283k = this.f218425f;
            C87473u c87473u = this.f218426g;
            C77779b c77779b = this.f218427h;
            boolean z14 = this.f218428i;
            boolean z15 = this.f218429j;
            interfaceC3048a.mo12271u(1708862558);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f218430k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new Function0() { // from class: ni1.i
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55172h.b.m171722i(interfaceC53449i1);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1708865085);
            final InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i12 = this.f218431l;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ni1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C55172h.b.m171723k(interfaceC53449i12, (ClientSideAnalytics) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C55172h.m171713r(pDPDataHelper, c87361s, c52283k, c87473u, c77779b, z14, z15, function0, (Function1) objMo12199O2, interfaceC3048a, 113246208);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m171724h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityDetailDialogComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ni1.h$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C77827b f218432d;

        /* renamed from: e */
        public final /* synthetic */ String f218433e;

        /* renamed from: f */
        public final /* synthetic */ jc3 f218434f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f218435g;

        public c(C77827b c77827b, String str, jc3 jc3Var, Function0<Unit> function0) {
            this.f218432d = c77827b;
            this.f218433e = str;
            this.f218434f = jc3Var;
            this.f218435g = function0;
        }

        /* renamed from: h */
        public static final Unit m171726h(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m171727g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1121950181, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.dialog.ReviewComponent.<anonymous> (ActivityDetailDialogComponent.kt:161)");
            }
            C77827b c77827b = this.f218432d;
            String str = this.f218433e;
            jc3 jc3Var = this.f218434f;
            interfaceC3048a.mo12271u(1979203547);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f218435g);
            final Function0<Unit> function0 = this.f218435g;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: ni1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C55172h.c.m171726h(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C68775m.m214950n(c77827b, str, jc3Var, null, (Function0) objMo12199O, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m171727g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x0347  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:189:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m171703h(final jh1.DialogData r39, @org.jetbrains.annotations.NotNull final qh1.PDPDataHelper r40, @org.jetbrains.annotations.NotNull final zh1.C87361s r41, @org.jetbrains.annotations.NotNull final mi1.C52283k r42, @org.jetbrains.annotations.NotNull final zi1.C87473u r43, @org.jetbrains.annotations.NotNull final vi1.C77827b r44, @org.jetbrains.annotations.NotNull final vh1.C77779b r45, boolean r46, boolean r47, kotlin.jvm.functions.Function0<kotlin.Unit> r48, androidx.compose.runtime.InterfaceC3048a r49, final int r50, final int r51) {
        /*
            Method dump skipped, instructions count: 872
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ni1.C55172h.m171703h(jh1.c, qh1.a, zh1.s, mi1.k, zi1.u, vi1.b, vh1.b, boolean, boolean, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m171704i() {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m171705j(InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        C68042r.m213549l(interfaceC74590v, m171711p(interfaceC53449i1));
        m171710o(interfaceC53449i12, false);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m171706k(InterfaceC74590v interfaceC74590v, DialogData dialogData, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, dialogData != null ? dialogData.getCloseAnalytics() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m171707l(InterfaceC74590v interfaceC74590v, DialogData dialogData, Function0 function0) {
        C68042r.m213549l(interfaceC74590v, dialogData != null ? dialogData.getCloseAnalytics() : null);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m171708m(DialogData dialogData, PDPDataHelper pDPDataHelper, C87361s c87361s, C52283k c52283k, C87473u c87473u, C77827b c77827b, C77779b c77779b, boolean z14, boolean z15, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m171703h(dialogData, pDPDataHelper, c87361s, c52283k, c87473u, c77827b, c77779b, z14, z15, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final boolean m171709n(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: o */
    public static final void m171710o(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: p */
    public static final ClientSideAnalytics m171711p(InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: q */
    public static final void m171712q(InterfaceC53449i1<ClientSideAnalytics> interfaceC53449i1, ClientSideAnalytics clientSideAnalytics) {
        interfaceC53449i1.setValue(clientSideAnalytics);
    }

    /* renamed from: r */
    public static final void m171713r(final PDPDataHelper pDPDataHelper, final C87361s c87361s, final C52283k c52283k, final C87473u c87473u, final C77779b c77779b, final boolean z14, final boolean z15, final Function0<Unit> function0, final Function1<? super ClientSideAnalytics, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C52283k c52283k2;
        C87473u c87473u2;
        boolean z16;
        Function0<Unit> function02;
        Function1<? super ClientSideAnalytics, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-939816236);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pDPDataHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c87361s) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c52283k2 = c52283k;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c52283k2) ? 256 : 128;
        } else {
            c52283k2 = c52283k;
        }
        if ((i14 & 3072) == 0) {
            c87473u2 = c87473u;
            i15 |= interfaceC3048aMo12172C.mo12203Q(c87473u2) ? 2048 : 1024;
        } else {
            c87473u2 = c87473u;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c77779b) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            z16 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        } else {
            z16 = z14;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 8388608 : 4194304;
        } else {
            function02 = function0;
        }
        if ((100663296 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 67108864 : 33554432;
        } else {
            function12 = function1;
        }
        if ((38347923 & i15) == 38347922 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-939816236, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.dialog.ActivityDetailDialogSheetContent (ActivityDetailDialogComponent.kt:112)");
            }
            Modifier modifierM6667f = ScrollKt.m6667f(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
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
            int i16 = i15 << 3;
            C87354l.m274367v(new LXGalleryDataHelper(pDPDataHelper.getActivityId(), pDPDataHelper.getActivityDateRangeInput()), null, c87361s, interfaceC3048aMo12172C, i16 & 896, 2);
            int i17 = i15 >> 3;
            int i18 = i15 >> 6;
            C52283k c52283k3 = c52283k2;
            C52281i.m164399q(null, new LXOverviewDataHelper(pDPDataHelper.getActivityId(), null, pDPDataHelper.getShoppingPath(), 2, null), null, c52283k3, z16, function02, function12, interfaceC3048aMo12172C, (i16 & 7168) | (57344 & i17) | (458752 & i18) | (i18 & 3670016), 5);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C87472t.m274786d(null, new LXStaticDetailsDataHelper(pDPDataHelper.getActivityId(), pDPDataHelper.getActivityDateRangeInput()), c87473u2, interfaceC3048aMo12172C, i17 & 896, 1);
            interfaceC3048aMo12172C.mo12271u(1887920898);
            if (z15) {
                String activityId = pDPDataHelper.getActivityId();
                if (activityId == null) {
                    activityId = "";
                }
                C75635f.m236983n(activityId, c77779b, interfaceC3048aMo12172C, (i15 >> 9) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55172h.m171714s(pDPDataHelper, c87361s, c52283k, c87473u, c77779b, z14, z15, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m171714s(PDPDataHelper pDPDataHelper, C87361s c87361s, C52283k c52283k, C87473u c87473u, C77779b c77779b, boolean z14, boolean z15, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171713r(pDPDataHelper, c87361s, c52283k, c87473u, c77779b, z14, z15, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m171715t(@NotNull final String activityID, @NotNull final C77827b reviewsViewModelFactory, final boolean z14, @NotNull final jc3 shoppingPath, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(activityID, "activityID");
        Intrinsics.checkNotNullParameter(reviewsViewModelFactory, "reviewsViewModelFactory");
        Intrinsics.checkNotNullParameter(shoppingPath, "shoppingPath");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(150659033);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(activityID) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(reviewsViewModelFactory) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(shoppingPath) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(150659033, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.overview.presentation.dialog.ReviewComponent (ActivityDetailDialogComponent.kt:158)");
            }
            if (z14) {
                C9068b.m35798d(false, false, null, C76975c.m241308e(-1121950181, true, new c(reviewsViewModelFactory, activityID, shoppingPath, onDismiss), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 3072, 7);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ni1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C55172h.m171716u(activityID, reviewsViewModelFactory, z14, shoppingPath, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m171716u(String str, C77827b c77827b, boolean z14, jc3 jc3Var, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m171715t(str, c77827b, z14, jc3Var, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
