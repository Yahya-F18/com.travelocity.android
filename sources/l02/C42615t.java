package l02;

import android.content.Context;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.fdo.presentation.FlightDetailSideSheetViewModelImpl;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p396l2.C42769r;
import p469o9.C57178i;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoveryLoopedGalleryWithImagesPrefetching.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\u001au\u0010\u0011\u001a\u00020\u000e2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0014\u0010\b\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00072,\u0010\u0010\u001a(\u0012\u0004\u0012\u00020\n\u0012\u0013\u0012\u00110\u0003¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0004\u0012\u00020\u000e0\t¢\u0006\u0002\b\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001f\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\"²\u0006\u000e\u0010\u001d\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010\u001e\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010 \u001a\u00020\u001f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "lazyRowModifier", "", "pageCount", "", "singleCardIdentifier", "Lkotlin/Function1;", "getURL", "Lkotlin/Function2;", "Landroidx/compose/foundation/layout/k;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "Lkotlin/ExtensionFunctionType;", "pageContent", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;ILjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", "Landroid/content/Context;", "context", "Lg9/e;", "imageLoader", "url", Defaults.ABLY_VERSION_PARAM, "(Landroid/content/Context;Lg9/e;Ljava/lang/String;)V", "Lo9/i;", "u", "(Landroid/content/Context;Ljava/lang/String;)Lo9/i;", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "", "isShown", FlightDetailSideSheetViewModelImpl.FLIGHT_DETAIL_SELECTED_INDEX, "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.t */
/* loaded from: classes19.dex */
public final class C42615t {

    /* compiled from: DiscoveryLoopedGalleryWithImagesPrefetching.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.mediaItem.DiscoveryLoopedGalleryWithImagesPrefetchingKt$DiscoveryLoopedGalleryWithImagesPrefetching$4$1", m123675f = "DiscoveryLoopedGalleryWithImagesPrefetching.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l02.t$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f169883d;

        /* renamed from: e */
        public final /* synthetic */ int f169884e;

        /* renamed from: f */
        public final /* synthetic */ Function1<Integer, String> f169885f;

        /* renamed from: g */
        public final /* synthetic */ Context f169886g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC29139e f169887h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f169888i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC53434f1 f169889j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(int i14, Function1<? super Integer, String> function1, Context context, InterfaceC29139e interfaceC29139e, InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC53434f1 interfaceC53434f1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f169884e = i14;
            this.f169885f = function1;
            this.f169886g = context;
            this.f169887h = interfaceC29139e;
            this.f169888i = interfaceC53449i1;
            this.f169889j = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f169884e, this.f169885f, this.f169886g, this.f169887h, this.f169888i, this.f169889j, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f169883d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            if (this.f169884e < 2 || !C42615t.m134268p(this.f169888i)) {
                return Unit.f159932a;
            }
            Function1<Integer, String> function1 = this.f169885f;
            int iM134259g = C42615t.m134259g(this.f169889j) + 1;
            int i14 = this.f169884e;
            int i15 = iM134259g % i14;
            String strInvoke = function1.invoke(Boxing.m123672d(i15 + (i14 & (((i15 ^ i14) & ((-i15) | i15)) >> 31))));
            Function1<Integer, String> function12 = this.f169885f;
            int iM134259g2 = C42615t.m134259g(this.f169889j) - 1;
            int i16 = this.f169884e;
            int i17 = (iM134259g2 + i16) % i16;
            String strInvoke2 = function12.invoke(Boxing.m123672d(i17 + (i16 & (((i17 ^ i16) & ((-i17) | i17)) >> 31))));
            if (Intrinsics.m123810e(strInvoke2, strInvoke)) {
                strInvoke2 = null;
            }
            C42615t.m134274v(this.f169886g, this.f169887h, strInvoke);
            C42615t.m134274v(this.f169886g, this.f169887h, strInvoke2);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0246  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x026a  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:121:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014b  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0189  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01f9  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134257e(androidx.compose.p019ui.Modifier r28, @org.jetbrains.annotations.NotNull final androidx.compose.p019ui.Modifier r29, final int r30, @org.jetbrains.annotations.NotNull final java.lang.String r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, java.lang.String> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) {
        /*
            Method dump skipped, instructions count: 691
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l02.C42615t.m134257e(androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, int, java.lang.String, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final int m134258f(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: g */
    public static final int m134259g(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: h */
    public static final void m134260h(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: i */
    public static final Unit m134261i(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m134265m(interfaceC53434f1, C42769r.m134846g(it.mo14052b()));
        m134267o(interfaceC53434f12, C42769r.m134845f(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m134262j(InterfaceC53449i1 interfaceC53449i1) {
        m134269q(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m134263k(InterfaceC53434f1 interfaceC53434f1, int i14) {
        m134260h(interfaceC53434f1, i14);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m134264l(Modifier modifier, Modifier modifier2, int i14, String str, Function1 function1, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134257e(modifier, modifier2, i14, str, function1, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m134265m(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: n */
    public static final int m134266n(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: o */
    public static final void m134267o(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: p */
    public static final boolean m134268p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m134269q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final C57178i m134273u(Context context, String str) {
        return new C57178i.a(context).m178255d(str).m178252a();
    }

    /* renamed from: v */
    public static final void m134274v(Context context, InterfaceC29139e interfaceC29139e, String str) {
        C57178i c57178iM134273u;
        if (str == null || (c57178iM134273u = m134273u(context, str)) == null) {
            return;
        }
        if (interfaceC29139e == null) {
            interfaceC29139e = C29135a.m86713a(context);
        }
        interfaceC29139e.mo86755b(c57178iM134273u);
    }
}
