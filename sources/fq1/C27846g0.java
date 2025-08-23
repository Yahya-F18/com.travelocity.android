package fq1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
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
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.material3.C3017z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.airbnb.lottie.C8619h;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import dd3.AbstractC21638a;
import dd3.AbstractC21640c;
import dd3.AbstractC21644g;
import du3.C23268a;
import fq1.C27846g0;
import ge.EgdsStylizedText;
import java.util.UUID;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import n20.AppGrowthSheetQuery;
import nr1.AnalyticsStreamEvent;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import p307i2.C33519j;
import p607t1.C71323b;
import p804z9.C86932a;
import p804z9.C86936e;
import p804z9.C86946o;
import p804z9.InterfaceC86937f;
import p804z9.InterfaceC86940i;
import p804z9.InterfaceC86942k;
import pc3.EnumC59867a;
import qq1.C62919e0;
import qr1.C62963h;
import rz2.C66903q;
import sq2.SocialShareActionArgument;
import sq2.SocialShareData;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.C84086k;
import xv3.InterfaceC84103o0;
import zz2.C89025f;

/* compiled from: AppGrowthSheet.kt */
@Metadata(m122959d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\u001aI\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u000f\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001a;\u0010\u0011\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\u0010\u000e\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a?\u0010\u0019\u001a\u00020\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a?\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a7\u0010!\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u001d2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b!\u0010\"\u001a\u0019\u0010$\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010#H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0019\u0010'\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010&H\u0003¢\u0006\u0004\b'\u0010(\u001aK\u0010,\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010)2\b\u0010*\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010+\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b,\u0010-\u001a\u000f\u0010.\u001a\u00020\tH\u0003¢\u0006\u0004\b.\u0010/\u001a!\u00103\u001a\u00020\t2\b\u00101\u001a\u0004\u0018\u0001002\u0006\u00102\u001a\u00020\u001eH\u0003¢\u0006\u0004\b3\u00104\u001a\u001f\u00106\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u00105\u001a\u00020\u001eH\u0003¢\u0006\u0004\b6\u00107\u001a\u001d\u0010:\u001a\u00020\t2\f\u00109\u001a\b\u0012\u0004\u0012\u00020\u000408H\u0003¢\u0006\u0004\b:\u0010;\u001a\u0019\u0010<\u001a\u00020\t2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0004H\u0003¢\u0006\u0004\b<\u0010=¨\u0006B²\u0006\u000e\u0010?\u001a\u0004\u0018\u00010>8\nX\u008a\u0084\u0002²\u0006\f\u0010A\u001a\u00020@8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Ln0/d3;", "Luz2/d;", "Ln20/a$c;", "state", "Lsq2/d;", "socialShareActionArgument", "Lkotlin/Function0;", "", "onClose", "C", "(Landroidx/compose/ui/Modifier;Ln0/d3;Lsq2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lfq1/d;", "data", "L", "(Landroidx/compose/ui/Modifier;Lfq1/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "g0", "(Landroidx/compose/ui/Modifier;Ln20/a$c;Lsq2/d;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "coroutineScope", "Landroidx/compose/material3/z0;", "sheetState", "Lfq1/k0;", "vm", "O", "(Lxv3/o0;Landroidx/compose/material3/z0;Lfq1/d;Lfq1/k0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "y", "(Landroidx/compose/material3/z0;Lfq1/d;Lxv3/o0;Lfq1/k0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lfq1/f;", "", "pageName", "closeSheet", "Z", "(Lfq1/f;Ljava/lang/String;Lfq1/k0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lfq1/h;", "T", "(Lfq1/h;Landroidx/compose/runtime/a;I)V", "Lfq1/b;", "X", "(Lfq1/b;Landroidx/compose/runtime/a;I)V", "Lfq1/a;", "onCloseAnalyticsPayLoad", "hideAppGrowthSheet", "F", "(Lfq1/a;Ljava/lang/String;Lfq1/k0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "R", "(Landroidx/compose/runtime/a;I)V", "Lge/c9;", TextNodeElement.JSON_PROPERTY_TEXT, "testTag", "V", "(Lge/c9;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "url", "i0", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Luz2/d$a;", "result", "c0", "(Luz2/d$a;Landroidx/compose/runtime/a;I)V", "e0", "(Ln20/a$c;Landroidx/compose/runtime/a;I)V", "Lcom/airbnb/lottie/h;", "composition", "", "preloaderProgress", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fq1.g0 */
/* loaded from: classes18.dex */
public final class C27846g0 {

    /* compiled from: AppGrowthSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetKt$AppGrowthBodyElements$1$1$1$1", m123675f = "AppGrowthSheet.kt", m123676l = {263}, m123677m = "invokeSuspend")
    /* renamed from: fq1.g0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103089d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f103090e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3017z0 c3017z0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f103090e = c3017z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f103090e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f103089d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3017z0 c3017z0 = this.f103090e;
                this.f103089d = 1;
                if (c3017z0.m12143j(this) == objM68194g) {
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

    /* compiled from: AppGrowthSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fq1.g0$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AppGrowthSheetData f103091d;

        /* renamed from: e */
        public final /* synthetic */ String f103092e;

        /* renamed from: f */
        public final /* synthetic */ C27854k0 f103093f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f103094g;

        /* renamed from: h */
        public final /* synthetic */ C3017z0 f103095h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f103096i;

        /* compiled from: AppGrowthSheet.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetKt$AppGrowthSheetComponent$2$1$1$1", m123675f = "AppGrowthSheet.kt", m123676l = {159}, m123677m = "invokeSuspend")
        /* renamed from: fq1.g0$b$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f103097d;

            /* renamed from: e */
            public final /* synthetic */ C3017z0 f103098e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f103099f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C3017z0 c3017z0, Function0<Unit> function0, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f103098e = c3017z0;
                this.f103099f = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new a(this.f103098e, this.f103099f, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object objM68194g = C23268a.m68194g();
                int i14 = this.f103097d;
                if (i14 == 0) {
                    ResultKt.m122984b(obj);
                    C3017z0 c3017z0 = this.f103098e;
                    this.f103097d = 1;
                    if (c3017z0.m12143j(this) == objM68194g) {
                        return objM68194g;
                    }
                } else {
                    if (i14 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    ResultKt.m122984b(obj);
                }
                this.f103099f.invoke();
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        public b(AppGrowthSheetData appGrowthSheetData, String str, C27854k0 c27854k0, InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, Function0<Unit> function0) {
            this.f103091d = appGrowthSheetData;
            this.f103092e = str;
            this.f103093f = c27854k0;
            this.f103094g = interfaceC84103o0;
            this.f103095h = c3017z0;
            this.f103096i = function0;
        }

        /* renamed from: h */
        public static final Unit m83024h(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, Function0 function0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new a(c3017z0, function0, null), 3, null);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m83025g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2037507127, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetComponent.<anonymous> (AppGrowthSheet.kt:152)");
            }
            AppGrowthSheetData appGrowthSheetData = this.f103091d;
            AppGrowthSheetGeneralData generalData = appGrowthSheetData != null ? appGrowthSheetData.getGeneralData() : null;
            String str = this.f103092e;
            C27854k0 c27854k0 = this.f103093f;
            interfaceC3048a.mo12271u(1500229152);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f103094g) | interfaceC3048a.mo12268t(this.f103095h) | interfaceC3048a.mo12268t(this.f103096i);
            final InterfaceC84103o0 interfaceC84103o0 = this.f103094g;
            final C3017z0 c3017z0 = this.f103095h;
            final Function0<Unit> function0 = this.f103096i;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fq1.h0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27846g0.b.m83024h(interfaceC84103o0, c3017z0, function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C27846g0.m82982Z(generalData, str, c27854k0, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m83025g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AppGrowthSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fq1.g0$c */
    public static final class c implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC84103o0 f103100d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f103101e;

        /* renamed from: f */
        public final /* synthetic */ AppGrowthSheetData f103102f;

        /* renamed from: g */
        public final /* synthetic */ C27854k0 f103103g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f103104h;

        public c(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, AppGrowthSheetData appGrowthSheetData, C27854k0 c27854k0, Function0<Unit> function0) {
            this.f103100d = interfaceC84103o0;
            this.f103101e = c3017z0;
            this.f103102f = appGrowthSheetData;
            this.f103103g = c27854k0;
            this.f103104h = function0;
        }

        /* renamed from: a */
        public final void m83026a(InterfaceC2039q ModalBottomSheet, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(831248759, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetComponent.<anonymous> (AppGrowthSheet.kt:164)");
            }
            C27846g0.m82971O(this.f103100d, this.f103101e, this.f103102f, this.f103103g, this.f103104h, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m83026a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AppGrowthSheet.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetKt$AppGrowthSheetComponent$4$1", m123675f = "AppGrowthSheet.kt", m123676l = {175}, m123677m = "invokeSuspend")
    /* renamed from: fq1.g0$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f103105d;

        /* renamed from: e */
        public final /* synthetic */ C3017z0 f103106e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3017z0 c3017z0, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f103106e = c3017z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f103106e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f103105d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C3017z0 c3017z0 = this.f103106e;
                this.f103105d = 1;
                if (c3017z0.m12148o(this) == objM68194g) {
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m82957A(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m82958B(C3017z0 c3017z0, AppGrowthSheetData appGrowthSheetData, InterfaceC84103o0 interfaceC84103o0, C27854k0 c27854k0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m83021y(c3017z0, appGrowthSheetData, interfaceC84103o0, c27854k0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:83:? A[RETURN, SYNTHETIC] */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82959C(androidx.compose.p019ui.Modifier r13, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<n20.AppGrowthSheetQuery.Data>> r14, sq2.SocialShareActionArgument r15, kotlin.jvm.functions.Function0<kotlin.Unit> r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) {
        /*
            Method dump skipped, instructions count: 319
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq1.C27846g0.m82959C(androidx.compose.ui.Modifier, n0.d3, sq2.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m82960D() {
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m82961E(Modifier modifier, InterfaceC53426d3 interfaceC53426d3, SocialShareActionArgument socialShareActionArgument, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82959C(modifier, interfaceC53426d3, socialShareActionArgument, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x022a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0230  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01a2  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82962F(final fq1.AppGrowthSheetActionsData r23, final java.lang.String r24, final fq1.C27854k0 r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 732
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq1.C27846g0.m82962F(fq1.a, java.lang.String, fq1.k0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: G */
    public static final Unit m82963G() {
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m82964H() {
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m82965I(C27854k0 c27854k0, InterfaceC74590v interfaceC74590v, SocialShareData socialShareData, String str) {
        c27854k0.m83043q3(interfaceC74590v, socialShareData.getClickAnalyticsPayLoad(), str);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m82966J(C27854k0 c27854k0, InterfaceC74590v interfaceC74590v, String str, String str2, Function0 function0, Function0 function02) {
        c27854k0.m83041o3(interfaceC74590v, str, str2);
        function0.invoke();
        function02.invoke();
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m82967K(AppGrowthSheetActionsData appGrowthSheetActionsData, String str, C27854k0 c27854k0, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m82962F(appGrowthSheetActionsData, str, c27854k0, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01c1  */
    /* JADX WARN: Removed duplicated region for block: B:87:? A[RETURN, SYNTHETIC] */
    /* renamed from: L */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82968L(androidx.compose.p019ui.Modifier r30, @org.jetbrains.annotations.NotNull final fq1.AppGrowthSheetData r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 457
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq1.C27846g0.m82968L(androidx.compose.ui.Modifier, fq1.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: M */
    public static final Unit m82969M() {
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m82970N(Modifier modifier, AppGrowthSheetData appGrowthSheetData, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82968L(modifier, appGrowthSheetData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m82971O(final InterfaceC84103o0 interfaceC84103o0, final C3017z0 c3017z0, final AppGrowthSheetData appGrowthSheetData, final C27854k0 c27854k0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Function0<Unit> function02;
        AppGrowthSheetActionsData actions;
        SocialShareData primaryCTA;
        SocialShareActionArgument socialShareActionArgument;
        AppGrowthSheetGeneralData generalData;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1648043742);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c3017z0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(appGrowthSheetData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(c27854k0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function02 = function0;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1648043742, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetElements (AppGrowthSheet.kt:204)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            interfaceC3048aMo12172C.mo12271u(-1630162576);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = UUID.randomUUID().toString();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            String str = (String) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Intrinsics.m123812g(str);
            final AnalyticsStreamEvent impressionAnalyticsWithPayload = (appGrowthSheetData == null || (generalData = appGrowthSheetData.getGeneralData()) == null) ? null : generalData.getImpressionAnalyticsWithPayload();
            interfaceC3048aMo12172C.mo12271u(-1630158168);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1630156536);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            InterfaceC53434f1 interfaceC53434f12 = (InterfaceC53434f1) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            final String optionalPageId = (appGrowthSheetData == null || (actions = appGrowthSheetData.getActions()) == null || (primaryCTA = actions.getPrimaryCTA()) == null || (socialShareActionArgument = primaryCTA.getSocialShareActionArgument()) == null) ? null : socialShareActionArgument.getOptionalPageId();
            if (optionalPageId == null) {
                optionalPageId = "";
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47102O3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            ComposableSize composableSize = new ComposableSize(interfaceC53434f12.getIntValue(), interfaceC53434f1.getIntValue());
            interfaceC3048aMo12172C.mo12271u(-1630140291);
            int i16 = i15 & 7168;
            boolean zMo12203Q = (i16 == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(impressionAnalyticsWithPayload) | interfaceC3048aMo12172C.mo12268t(optionalPageId);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: fq1.d0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27846g0.m82972P(c27854k0, tracking, impressionAnalyticsWithPayload, optionalPageId);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM7573h, str, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM245735z);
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
            m83021y(c3017z0, appGrowthSheetData, interfaceC84103o0, c27854k0, function02, interfaceC3048aMo12172C, ((i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | ((i15 << 6) & 896) | i16 | (57344 & i15));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82973Q(interfaceC84103o0, c3017z0, appGrowthSheetData, c27854k0, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m82972P(C27854k0 c27854k0, InterfaceC74590v interfaceC74590v, AnalyticsStreamEvent analyticsStreamEvent, String str) {
        c27854k0.m83042p3(interfaceC74590v, analyticsStreamEvent != null ? analyticsStreamEvent.getAnalyticsPayload() : null, str);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m82973Q(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0, AppGrowthSheetData appGrowthSheetData, C27854k0 c27854k0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m82971O(interfaceC84103o0, c3017z0, appGrowthSheetData, c27854k0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m82974R(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1024963998);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1024963998, i14, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetFooter (AppGrowthSheet.kt:441)");
            }
            C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82975S(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m82975S(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82974R(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0176  */
    /* renamed from: T */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82976T(final fq1.AppGrowthSheetHeaderMediaData r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22) {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq1.C27846g0.m82976T(fq1.h, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: U */
    public static final Unit m82977U(AppGrowthSheetHeaderMediaData appGrowthSheetHeaderMediaData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82976T(appGrowthSheetHeaderMediaData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v9, types: [md3.a] */
    /* renamed from: V */
    public static final void m82978V(final EgdsStylizedText egdsStylizedText, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        ?? M195863j;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(405555745);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(egdsStylizedText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(405555745, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetText (AppGrowthSheet.kt:449)");
            }
            AbstractC52073a.d dVar = (egdsStylizedText == null || (M195863j = C62919e0.m195863j(egdsStylizedText, null, C33519j.INSTANCE.m99525a(), 1, null)) == 0) ? new AbstractC52073a.d(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null) : M195863j;
            String text = egdsStylizedText != null ? egdsStylizedText.getText() : null;
            if (text != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18465v0.m46468a(text, dVar, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 8, null), str), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82979W(egdsStylizedText, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: W */
    public static final Unit m82979W(EgdsStylizedText egdsStylizedText, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82978V(egdsStylizedText, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final void m82980X(final AppGrowthSheetBodyData appGrowthSheetBodyData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(195379878);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(appGrowthSheetBodyData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(195379878, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthSheetTitleSubtitle (AppGrowthSheet.kt:369)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            EgdsStylizedText title = appGrowthSheetBodyData != null ? appGrowthSheetBodyData.getTitle() : null;
            interfaceC3048aMo12172C.mo12271u(-109463352);
            if (title != null) {
                m82978V(title, "AppGrowthSheetTitle", interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            EgdsStylizedText subTitle = appGrowthSheetBodyData != null ? appGrowthSheetBodyData.getSubTitle() : null;
            interfaceC3048aMo12172C.mo12271u(-109458165);
            if (subTitle != null) {
                m82978V(subTitle, "AppGrowthSheetSubTitle", interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82981Y(appGrowthSheetBodyData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Y */
    public static final Unit m82981Y(AppGrowthSheetBodyData appGrowthSheetBodyData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82980X(appGrowthSheetBodyData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: Z */
    public static final void m82982Z(final AppGrowthSheetGeneralData appGrowthSheetGeneralData, final String str, final C27854k0 c27854k0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        C27854k0 c27854k02;
        final Function0<Unit> function02;
        boolean z14;
        Integer numM195972m;
        AppGrowthSheetButton closeButton;
        Icon icon;
        AnalyticsStreamEvent onCloseAnalyticsWithPayload;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-55325501);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(appGrowthSheetGeneralData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            c27854k02 = c27854k0;
            i15 |= interfaceC3048aMo12172C.mo12268t(c27854k02) ? 256 : 128;
        } else {
            c27854k02 = c27854k0;
        }
        if ((i14 & 3072) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        } else {
            function02 = function0;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-55325501, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.HeaderIcon (AppGrowthSheet.kt:279)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            final String analyticsPayload = (appGrowthSheetGeneralData == null || (onCloseAnalyticsWithPayload = appGrowthSheetGeneralData.getOnCloseAnalyticsWithPayload()) == null) ? null : onCloseAnalyticsWithPayload.getAnalyticsPayload();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6778d = C1882e.m6778d(C2043r1.m7573h(companion, 0.0f, 1, null), C18516a.f60310a.m47102O3(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6778d);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String token = (appGrowthSheetGeneralData == null || (closeButton = appGrowthSheetGeneralData.getCloseButton()) == null || (icon = closeButton.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048aMo12172C.mo12271u(-1622203381);
            if (token == null) {
                numM195972m = null;
                z14 = false;
            } else {
                z14 = false;
                numM195972m = C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1622201264);
            if (numM195972m != null) {
                long jM223039a = C71323b.m223039a(C18515R.color.light_1__primary, interfaceC3048aMo12172C, z14 ? 1 : 0);
                String accessibility = appGrowthSheetGeneralData.getCloseButton().getAccessibility();
                if (accessibility == null) {
                    accessibility = "";
                }
                String str2 = accessibility;
                EnumC59867a enumC59867a = EnumC59867a.f237977h;
                Modifier modifierM15206a = C3519q2.m15206a(FocusableKt.m6657c(companion, z14, null, 3, null), "sheetCloseButton");
                interfaceC3048aMo12172C.mo12271u(750994646);
                int i16 = ((i15 & 7168) == 2048 ? (char) 1 : z14 ? 1 : 0) | ((i15 & 896) == 256 ? (char) 1 : z14 ? 1 : 0) | (interfaceC3048aMo12172C.mo12203Q(tracking) ? 1 : 0) | (interfaceC3048aMo12172C.mo12268t(analyticsPayload) ? 1 : 0);
                boolean z15 = z14;
                if ((i15 & 112) == 32) {
                    z15 = 1;
                }
                int i17 = i16 | z15;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (i17 != 0 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    final C27854k0 c27854k03 = c27854k02;
                    Function0 function03 = new Function0() { // from class: fq1.f0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C27846g0.m82984a0(function02, c27854k03, tracking, analyticsPayload, str);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function03);
                    objMo12199O = function03;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18470y.m46503d(numM195972m.intValue(), enumC59867a, C1998d1.m7348k(C2258n.m8471d(modifierM15206a, false, null, null, (Function0) objMo12199O, 7, null), C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), str2, jM223039a, interfaceC3048aMo12172C, 48, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82986b0(appGrowthSheetGeneralData, str, c27854k0, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m82984a0(Function0 function0, C27854k0 c27854k0, InterfaceC74590v interfaceC74590v, String str, String str2) {
        function0.invoke();
        c27854k0.m83044r3(interfaceC74590v, str, str2);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m82986b0(AppGrowthSheetGeneralData appGrowthSheetGeneralData, String str, C27854k0 c27854k0, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82982Z(appGrowthSheetGeneralData, str, c27854k0, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m82988c0(AbstractC76863d.Error<AppGrowthSheetQuery.Data> error, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final AbstractC76863d.Error<AppGrowthSheetQuery.Data> error2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1365043687);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(error) : interfaceC3048aMo12172C.mo12203Q(error) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            error2 = error;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1365043687, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.LogAppGrowthSheetQueryError (AppGrowthSheet.kt:507)");
            }
            error2 = error;
            C89025f.m279684g("AppGrowthSheet", error2, null, C41077t.m123590j(), interfaceC3048aMo12172C, (AbstractC76863d.Error.f311897j << 3) | 3078 | ((i15 << 3) & 112), 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82990d0(error2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final Unit m82990d0(AbstractC76863d.Error error, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82988c0(error, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m82992e0(final AppGrowthSheetQuery.Data data, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-950663791);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-950663791, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.LogAppGrowthSheetQueryErrorWithData (AppGrowthSheet.kt:518)");
            }
            if (data == null) {
                C89025f.m279683f("AppGrowthSheet", "AppGrowthSheetQuery.Data received is null", null, C41076s.m123584f(TuplesKt.m122991a("AppGrowthSheetQuery.Data Received", "AppGrowthSheetQuery.Data received is null")), interfaceC3048aMo12172C, 3126, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82994f0(data, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m82994f0(AppGrowthSheetQuery.Data data, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m82992e0(data, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c7  */
    /* renamed from: g0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m82996g0(androidx.compose.p019ui.Modifier r12, final n20.AppGrowthSheetQuery.Data r13, final sq2.SocialShareActionArgument r14, final kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.runtime.InterfaceC3048a r16, final int r17, final int r18) {
        /*
            Method dump skipped, instructions count: 223
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fq1.C27846g0.m82996g0(androidx.compose.ui.Modifier, n20.a$c, sq2.d, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h0 */
    public static final Unit m82998h0(Modifier modifier, AppGrowthSheetQuery.Data data, SocialShareActionArgument socialShareActionArgument, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m82996g0(modifier, data, socialShareActionArgument, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: i0 */
    public static final void m83000i0(final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1116718232);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1116718232, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.RenderAnimation (AppGrowthSheet.kt:475)");
            }
            InterfaceC86940i interfaceC86940iM272911r = C86946o.m272911r(InterfaceC86942k.f.m272878a(InterfaceC86942k.f.m272879b(str)), null, null, null, null, null, interfaceC3048aMo12172C, 0, 62);
            InterfaceC86937f interfaceC86937fM272778c = C86932a.m272778c(m83002j0(interfaceC86940iM272911r), true, false, false, null, 0.0f, 3, null, false, false, interfaceC3048aMo12172C, 1572912, 956);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (m83004k0(interfaceC86937fM272778c) <= 0.0f || m83004k0(interfaceC86937fM272778c) > 1.0f) {
                interfaceC3048aMo12172C.mo12271u(-541363214);
                Modifier modifierM15206a = C3519q2.m15206a(modifier, "AppGrowthSheetLottieAnimationLoading");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18449p0.m46232b(false, AbstractC21644g.a.f74852b, modifierM15206a, 0, false, null, new AbstractC21640c.Rounded(c18518c.m48112A5(interfaceC3048aMo12172C, i16), null), new AbstractC21638a.SizeValue(c18518c.m48207M4(interfaceC3048aMo12172C, i16), c18518c.m48207M4(interfaceC3048aMo12172C, i16), null), C27856l0.f103125a.m83045a(), interfaceC3048aMo12172C, (AbstractC21644g.a.f74853c << 3) | 100663302 | (AbstractC21640c.Rounded.f74835c << 18) | (AbstractC21638a.SizeValue.f74827c << 21), 56);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-540923324);
                Modifier modifierM15206a2 = C3519q2.m15206a(modifier, "AppGrowthSheetLottieAnimation");
                C18518c c18518c2 = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C86936e.m272833a(m83002j0(interfaceC86940iM272911r), C2043r1.m7574i(C2043r1.m7557A(modifierM15206a2, c18518c2.m48207M4(interfaceC3048aMo12172C, i17)), c18518c2.m48207M4(interfaceC3048aMo12172C, i17)), false, false, null, 0.0f, 0, false, false, false, null, false, false, null, null, null, false, null, interfaceC3048aMo12172C, 0, 0, 262140);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m83006l0(modifier, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j0 */
    public static final C8619h m83002j0(InterfaceC86940i interfaceC86940i) {
        return interfaceC86940i.getValue();
    }

    /* renamed from: k0 */
    public static final float m83004k0(InterfaceC86937f interfaceC86937f) {
        return interfaceC86937f.getValue().floatValue();
    }

    /* renamed from: l0 */
    public static final Unit m83006l0(Modifier modifier, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m83000i0(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m83021y(final C3017z0 c3017z0, final AppGrowthSheetData appGrowthSheetData, final InterfaceC84103o0 interfaceC84103o0, final C27854k0 c27854k0, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        C27854k0 c27854k02;
        AppGrowthSheetGeneralData generalData;
        AnalyticsStreamEvent onCloseAnalyticsWithPayload;
        AppGrowthSheetHeaderData header;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-760051049);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(c3017z0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(appGrowthSheetData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            c27854k02 = c27854k0;
            i15 |= interfaceC3048aMo12172C.mo12268t(c27854k02) ? 2048 : 1024;
        } else {
            c27854k02 = c27854k0;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-760051049, i15, -1, "com.eg.shareduicomponents.common.composable.appgrowthsheet.AppGrowthBodyElements (AppGrowthSheet.kt:247)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48509y5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            m82976T((appGrowthSheetData == null || (header = appGrowthSheetData.getHeader()) == null) ? null : header.getMedia(), interfaceC3048aMo12172C, 0);
            m82980X(appGrowthSheetData != null ? appGrowthSheetData.getBody() : null, interfaceC3048aMo12172C, 0);
            AppGrowthSheetActionsData actions = appGrowthSheetData != null ? appGrowthSheetData.getActions() : null;
            String analyticsPayload = (appGrowthSheetData == null || (generalData = appGrowthSheetData.getGeneralData()) == null || (onCloseAnalyticsWithPayload = generalData.getOnCloseAnalyticsWithPayload()) == null) ? null : onCloseAnalyticsWithPayload.getAnalyticsPayload();
            if (analyticsPayload == null) {
                analyticsPayload = "";
            }
            interfaceC3048aMo12172C.mo12271u(1240100694);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((i15 & 14) == 4);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: fq1.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27846g0.m83022z(interfaceC84103o0, c3017z0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function02 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1240104951);
            boolean z14 = (57344 & i15) == 16384;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fq1.l
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C27846g0.m82957A(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m82962F(actions, analyticsPayload, c27854k02, function02, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i15 >> 3) & 896, 0);
            m82974R(interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fq1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C27846g0.m82958B(c3017z0, appGrowthSheetData, interfaceC84103o0, c27854k0, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m83022z(InterfaceC84103o0 interfaceC84103o0, C3017z0 c3017z0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c3017z0, null), 3, null);
        return Unit.f159932a;
    }
}
