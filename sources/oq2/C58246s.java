package oq2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.gestures.C1945w;
import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.foundation.gestures.InterfaceC1949y;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.onetrust.otpublishers.headless.Public.OTUIDisplayReason.OTUIDisplayReasonCode;
import com.p063eg.shareduicomponents.common.C9064R;
import db3.C21575f;
import db3.C21585p;
import du3.C23268a;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C76878a;
import kotlin.C76914j;
import kotlin.C76926m;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import oq2.C58246s;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42766o;
import p396l2.InterfaceC42755d;
import p607t1.C71330i;
import p658v0.C76975c;
import pc3.EnumC59867a;
import qr1.C62963h;
import rz2.C66903q;
import sc3.EGDSLayoutContext;
import sq2.C69565c;
import tz2.InterfaceC74575g;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;
import xv3.C84086k;
import xv3.C84143y0;
import xv3.InterfaceC84103o0;

/* compiled from: ShareBanner.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\n\u001ai\u0010\f\u001a\u00020\u00072\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b\f\u0010\r\u001aM\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001ac\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aN\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0082@¢\u0006\u0004\b\u001a\u0010\u001b\u001aM\u0010\u001c\u001a\u00020\u00072\u0006\u0010\u000f\u001a\u00020\u000e2\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u00120\u00102\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001aa\u0010 \u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b \u0010!\u001a;\u0010$\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010#\u001a\u00020\"2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b$\u0010%\u001a%\u0010(\u001a\u00020\u00072\u0006\u0010'\u001a\u00020&2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b(\u0010)\u001a'\u0010,\u001a\u00020\u00072\u0006\u0010*\u001a\u00020&2\u0006\u0010+\u001a\u00020&2\u0006\u0010\u001f\u001a\u00020\u001eH\u0007¢\u0006\u0004\b,\u0010-\u001a-\u0010.\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Loq2/a;", "data", "Loq2/u;", "socialShareButtonBannerData", "Lkotlin/Function0;", "", "onShareSheetOpened", "onShareSheetDismissed", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "action", "w", "(Landroidx/compose/ui/Modifier;Loq2/a;Loq2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lxv3/o0;", "scope", "Lv/a;", "", "Lv/m;", "offsetY", "alpha", "u", "(Lxv3/o0;Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "content", "q", "(Landroidx/compose/ui/Modifier;Lxv3/o0;Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "S", "(Lxv3/o0;Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "R", "(Lxv3/o0;Lv/a;Lv/a;Lkotlin/jvm/functions/Function0;)V", "Loq2/b;", "helper", "D", "(Loq2/a;Loq2/b;Loq2/u;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lxb3/h;", "buttonSize", "H", "(Loq2/u;Lxb3/h;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "trailingIconToken", "L", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "textHeader", "textSubHeader", "J", "(Ljava/lang/String;Ljava/lang/String;Loq2/b;Landroidx/compose/runtime/a;I)V", "A", "(Loq2/a;Loq2/b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oq2.s */
/* loaded from: classes2.dex */
public final class C58246s {

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$BoxWithAnimationToDismissBanner$2$1$1", m123675f = "ShareBanner.kt", m123676l = {170, 175}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public float f231651d;

        /* renamed from: e */
        public int f231652e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f231653f;

        /* renamed from: g */
        public final /* synthetic */ float f231654g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Float, C76926m> f231655h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C76878a<Float, C76926m> c76878a, float f14, C76878a<Float, C76926m> c76878a2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f231653f = c76878a;
            this.f231654g = f14;
            this.f231655h = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f231653f, this.f231654g, this.f231655h, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0063, code lost:
        
            if (r7.m240829u(r1, r6) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r6.f231652e
                r2 = 0
                r3 = 2
                r4 = 1
                if (r1 == 0) goto L21
                if (r1 == r4) goto L1b
                if (r1 != r3) goto L13
                kotlin.ResultKt.m122984b(r7)
                goto L66
            L13:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L1b:
                float r1 = r6.f231651d
                kotlin.ResultKt.m122984b(r7)
                goto L48
            L21:
                kotlin.ResultKt.m122984b(r7)
                v.a<java.lang.Float, v.m> r7 = r6.f231653f
                java.lang.Object r7 = r7.m240822n()
                java.lang.Number r7 = (java.lang.Number) r7
                float r7 = r7.floatValue()
                float r1 = r6.f231654g
                float r1 = r1 + r7
                v.a<java.lang.Float, v.m> r7 = r6.f231653f
                float r5 = kotlin.ranges.C41123b.m123973k(r1, r2)
                java.lang.Float r5 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r5)
                r6.f231651d = r1
                r6.f231652e = r4
                java.lang.Object r7 = r7.m240829u(r5, r6)
                if (r7 != r0) goto L48
                goto L65
            L48:
                r7 = -40
                float r7 = (float) r7
                float r1 = r1 - r7
                r4 = -1013579776(0xffffffffc3960000, float:-300.0)
                float r4 = r4 - r7
                float r1 = r1 / r4
                v.a<java.lang.Float, v.m> r7 = r6.f231655h
                r4 = 1065353216(0x3f800000, float:1.0)
                float r1 = kotlin.ranges.C41123b.m123978p(r1, r2, r4)
                float r4 = r4 - r1
                java.lang.Float r1 = kotlin.coroutines.jvm.internal.Boxing.m123671c(r4)
                r6.f231652e = r3
                java.lang.Object r6 = r7.m240829u(r1, r6)
                if (r6 != r0) goto L66
            L65:
                return r0
            L66:
                kotlin.Unit r6 = kotlin.Unit.f159932a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: oq2.C58246s.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"Lxv3/o0;", "", "it", "", "<anonymous>", "(Lxv3/o0;F)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$BoxWithAnimationToDismissBanner$3$1", m123675f = "ShareBanner.kt", m123676l = {179}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$b */
    public static final class b extends SuspendLambda implements Function3<InterfaceC84103o0, Float, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231656d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f231657e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f231658f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f231659g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f231660h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function0, Continuation<? super b> continuation) {
            super(3, continuation);
            this.f231657e = interfaceC84103o0;
            this.f231658f = c76878a;
            this.f231659g = c76878a2;
            this.f231660h = function0;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object invoke(InterfaceC84103o0 interfaceC84103o0, Float f14, Continuation<? super Unit> continuation) {
            return invoke(interfaceC84103o0, f14.floatValue(), continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231656d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = this.f231657e;
                C76878a<Float, C76926m> c76878a = this.f231658f;
                C76878a<Float, C76926m> c76878a2 = this.f231659g;
                Function0<Unit> function0 = this.f231660h;
                this.f231656d = 1;
                if (C58246s.m182176S(interfaceC84103o0, c76878a, c76878a2, function0, this) == objM68194g) {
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

        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, float f14, Continuation<? super Unit> continuation) {
            return new b(this.f231657e, this.f231658f, this.f231659g, this.f231660h, continuation).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$DismissBannerAutomatically$1$1", m123675f = "ShareBanner.kt", m123676l = {141}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231661d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f231662e;

        /* renamed from: f */
        public final /* synthetic */ C76878a<Float, C76926m> f231663f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f231664g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f231665h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f231662e = interfaceC84103o0;
            this.f231663f = c76878a;
            this.f231664g = c76878a2;
            this.f231665h = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f231662e, this.f231663f, this.f231664g, this.f231665h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231661d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                this.f231661d = 1;
                if (C84143y0.m264760b(4000L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            C58246s.m182175R(this.f231662e, this.f231663f, this.f231664g, this.f231665h);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oq2.s$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ShareBannerData f231666d;

        /* renamed from: e */
        public final /* synthetic */ SocialShareButtonBannerData f231667e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f231668f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f231669g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC84103o0 f231670h;

        /* renamed from: i */
        public final /* synthetic */ C76878a<Float, C76926m> f231671i;

        /* renamed from: j */
        public final /* synthetic */ C76878a<Float, C76926m> f231672j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f231673k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f231674l;

        /* compiled from: ShareBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: oq2.s$d$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ShareBannerData f231675d;

            /* renamed from: e */
            public final /* synthetic */ SocialShareButtonBannerData f231676e;

            /* renamed from: f */
            public final /* synthetic */ Function0<Unit> f231677f;

            /* renamed from: g */
            public final /* synthetic */ Function0<Unit> f231678g;

            /* renamed from: h */
            public final /* synthetic */ InterfaceC84103o0 f231679h;

            /* renamed from: i */
            public final /* synthetic */ C76878a<Float, C76926m> f231680i;

            /* renamed from: j */
            public final /* synthetic */ C76878a<Float, C76926m> f231681j;

            /* renamed from: k */
            public final /* synthetic */ Function0<Unit> f231682k;

            /* renamed from: l */
            public final /* synthetic */ Function0<Unit> f231683l;

            public a(ShareBannerData shareBannerData, SocialShareButtonBannerData socialShareButtonBannerData, Function0<Unit> function0, Function0<Unit> function02, InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function03, Function0<Unit> function04) {
                this.f231675d = shareBannerData;
                this.f231676e = socialShareButtonBannerData;
                this.f231677f = function0;
                this.f231678g = function02;
                this.f231679h = interfaceC84103o0;
                this.f231680i = c76878a;
                this.f231681j = c76878a2;
                this.f231682k = function03;
                this.f231683l = function04;
            }

            /* renamed from: h */
            public static final Unit m182205h(InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, C76878a c76878a2, Function0 function0) {
                C58246s.m182175R(interfaceC84103o0, c76878a, c76878a2, function0);
                return Unit.f159932a;
            }

            /* renamed from: g */
            public final void m182206g(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(745305165, i14, -1, "com.eg.shareduicomponents.share.ShareBanner.<anonymous>.<anonymous> (ShareBanner.kt:100)");
                }
                Modifier modifierM6778d = C1882e.m6778d(C3080h.m12843a(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "SHARE_BANNER"), 0.0f, 1, null), C2329e.m8720d(C18518c.f60317a.m48115B0(interfaceC3048a, C18518c.f60318b))), C18516a.f60310a.m47415a4(interfaceC3048a, C18516a.f60311b), null, 2, null);
                ShareBannerData shareBannerData = this.f231675d;
                SocialShareButtonBannerData socialShareButtonBannerData = this.f231676e;
                Function0<Unit> function0 = this.f231677f;
                Function0<Unit> function02 = this.f231678g;
                final InterfaceC84103o0 interfaceC84103o0 = this.f231679h;
                final C76878a<Float, C76926m> c76878a = this.f231680i;
                final C76878a<Float, C76926m> c76878a2 = this.f231681j;
                final Function0<Unit> function03 = this.f231682k;
                Function0<Unit> function04 = this.f231683l;
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM6778d);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                C2024l c2024l = C2024l.f10204a;
                C58229b c58229b = new C58229b(((EGDSLayoutContext) interfaceC3048a.mo12231e(C21585p.m63424e())).getWindowWidthSizeClass(), null);
                interfaceC3048a.mo12271u(525726446);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC84103o0) | interfaceC3048a.mo12203Q(c76878a) | interfaceC3048a.mo12203Q(c76878a2) | interfaceC3048a.mo12268t(function03);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: oq2.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C58246s.d.a.m182205h(interfaceC84103o0, c76878a, c76878a2, function03);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C58246s.m182161D(shareBannerData, c58229b, socialShareButtonBannerData, function0, function02, (Function0) objMo12199O, function04, interfaceC3048a, AbstractC52073a.f208120e << 3);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m182206g(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public d(ShareBannerData shareBannerData, SocialShareButtonBannerData socialShareButtonBannerData, Function0<Unit> function0, Function0<Unit> function02, InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function03, Function0<Unit> function04) {
            this.f231666d = shareBannerData;
            this.f231667e = socialShareButtonBannerData;
            this.f231668f = function0;
            this.f231669g = function02;
            this.f231670h = interfaceC84103o0;
            this.f231671i = c76878a;
            this.f231672j = c76878a2;
            this.f231673k = function03;
            this.f231674l = function04;
        }

        /* renamed from: a */
        public final void m182203a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1183875481, i14, -1, "com.eg.shareduicomponents.share.ShareBanner.<anonymous> (ShareBanner.kt:99)");
            }
            C21575f.m63405d(null, C76975c.m241308e(745305165, true, new a(this.f231666d, this.f231667e, this.f231668f, this.f231669g, this.f231670h, this.f231671i, this.f231672j, this.f231673k, this.f231674l), interfaceC3048a, 54), interfaceC3048a, 48, 1);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m182203a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDismissBanner$1", m123675f = "ShareBanner.kt", m123676l = {254}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231684d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC84103o0 f231685e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f231686f;

        /* renamed from: g */
        public final /* synthetic */ C76878a<Float, C76926m> f231687g;

        /* renamed from: h */
        public final /* synthetic */ C76878a<Float, C76926m> f231688h;

        /* compiled from: ShareBanner.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDismissBanner$1$1", m123675f = "ShareBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: oq2.s$e$a */
        public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f231689d;

            /* renamed from: e */
            public /* synthetic */ Object f231690e;

            /* renamed from: f */
            public final /* synthetic */ C76878a<Float, C76926m> f231691f;

            /* renamed from: g */
            public final /* synthetic */ C76878a<Float, C76926m> f231692g;

            /* compiled from: ShareBanner.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDismissBanner$1$1$1", m123675f = "ShareBanner.kt", m123676l = {234}, m123677m = "invokeSuspend")
            /* renamed from: oq2.s$e$a$a, reason: collision with other inner class name */
            public static final class C90036a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f231693d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<Float, C76926m> f231694e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C90036a(C76878a<Float, C76926m> c76878a, Continuation<? super C90036a> continuation) {
                    super(2, continuation);
                    this.f231694e = c76878a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new C90036a(this.f231694e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f231693d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<Float, C76926m> c76878a = this.f231694e;
                        Float fM123671c = Boxing.m123671c(-300.0f);
                        C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, C76927m0.m241044f(), 2, null);
                        this.f231693d = 1;
                        if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
                    return ((C90036a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
                }
            }

            /* compiled from: ShareBanner.kt */
            @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
            @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDismissBanner$1$1$2", m123675f = "ShareBanner.kt", m123676l = {244}, m123677m = "invokeSuspend")
            /* renamed from: oq2.s$e$a$b */
            public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

                /* renamed from: d */
                public int f231695d;

                /* renamed from: e */
                public final /* synthetic */ C76878a<Float, C76926m> f231696e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(C76878a<Float, C76926m> c76878a, Continuation<? super b> continuation) {
                    super(2, continuation);
                    this.f231696e = c76878a;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                    return new b(this.f231696e, continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object objM68194g = C23268a.m68194g();
                    int i14 = this.f231695d;
                    if (i14 == 0) {
                        ResultKt.m122984b(obj);
                        C76878a<Float, C76926m> c76878a = this.f231696e;
                        Float fM123671c = Boxing.m123671c(0.0f);
                        C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, C76927m0.m241044f(), 2, null);
                        this.f231695d = 1;
                        if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f231691f = c76878a;
                this.f231692g = c76878a2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f231691f, this.f231692g, continuation);
                aVar.f231690e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f231689d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f231690e;
                C84086k.m264625d(interfaceC84103o0, null, null, new C90036a(this.f231691f, null), 3, null);
                C84086k.m264625d(interfaceC84103o0, null, null, new b(this.f231692g, null), 3, null);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
                return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(InterfaceC84103o0 interfaceC84103o0, Function0<Unit> function0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f231685e = interfaceC84103o0;
            this.f231686f = function0;
            this.f231687g = c76878a;
            this.f231688h = c76878a2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f231685e, this.f231686f, this.f231687g, this.f231688h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231684d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C84086k.m264625d(this.f231685e, null, null, new a(this.f231687g, this.f231688h, null), 3, null);
                this.f231684d = 1;
                if (C84143y0.m264760b(200L, this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            this.f231686f.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt", m123675f = "ShareBanner.kt", m123676l = {217}, m123677m = "onDragStopped")
    /* renamed from: oq2.s$f */
    public static final class f extends ContinuationImpl {

        /* renamed from: d */
        public Object f231697d;

        /* renamed from: e */
        public /* synthetic */ Object f231698e;

        /* renamed from: f */
        public int f231699f;

        public f(Continuation<? super f> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            this.f231698e = obj;
            this.f231699f |= Integer.MIN_VALUE;
            return C58246s.m182176S(null, null, null, null, this);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDragStopped$2", m123675f = "ShareBanner.kt", m123676l = {200}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$g */
    public static final class g extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231700d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f231701e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(C76878a<Float, C76926m> c76878a, Continuation<? super g> continuation) {
            super(2, continuation);
            this.f231701e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new g(this.f231701e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231700d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f231701e;
                Float fM123671c = Boxing.m123671c(-300.0f);
                C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, C76927m0.m241044f(), 2, null);
                this.f231700d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            return ((g) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDragStopped$3", m123675f = "ShareBanner.kt", m123676l = {OTUIDisplayReasonCode.UIShownCode.PC_SHOWN_MOVED_REGION}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231702d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f231703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(C76878a<Float, C76926m> c76878a, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f231703e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f231703e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231702d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f231703e;
                Float fM123671c = Boxing.m123671c(0.0f);
                C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, C76927m0.m241044f(), 2, null);
                this.f231702d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDragStopped$4", m123675f = "ShareBanner.kt", m123676l = {PhoneLaunchActivity.RequestCodeConstants.LEARN_MORE_ABOUT_LOYALTY_REQUEST_CODE}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$i */
    public static final class i extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231704d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f231705e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C76878a<Float, C76926m> c76878a, Continuation<? super i> continuation) {
            super(2, continuation);
            this.f231705e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new i(this.f231705e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231704d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f231705e;
                Float fM123671c = Boxing.m123671c(0.0f);
                C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, null, 6, null);
                this.f231704d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            return ((i) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShareBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.ShareBannerKt$onDragStopped$5", m123675f = "ShareBanner.kt", m123676l = {221}, m123677m = "invokeSuspend")
    /* renamed from: oq2.s$j */
    public static final class j extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f231706d;

        /* renamed from: e */
        public final /* synthetic */ C76878a<Float, C76926m> f231707e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C76878a<Float, C76926m> c76878a, Continuation<? super j> continuation) {
            super(2, continuation);
            this.f231707e = c76878a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new j(this.f231707e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f231706d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C76878a<Float, C76926m> c76878a = this.f231707e;
                Float fM123671c = Boxing.m123671c(1.0f);
                C76969y1 c76969y1M240974n = C76914j.m240974n(1000, 0, null, 6, null);
                this.f231706d = 1;
                if (C76878a.m240813g(c76878a, fM123671c, c76969y1M240974n, null, null, this, 12, null) == objM68194g) {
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
            return ((j) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final void m182158A(@NotNull final ShareBannerData data, @NotNull final C58229b helper, @NotNull final Function0<Unit> action, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(helper, "helper");
        Intrinsics.checkNotNullParameter(action, "action");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2026101675);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(helper) : interfaceC3048aMo12172C.mo12203Q(helper) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(action) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2026101675, i15, -1, "com.eg.shareduicomponents.share.ShareBannerButton (ShareBanner.kt:386)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "SHARE_BUTTON");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(helper.getButtonSize()), null, data.getTextShareButton(), false, false, false, null, 122, null);
            interfaceC3048aMo12172C.mo12271u(-1293515846);
            boolean z14 = (i15 & 896) == 256;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oq2.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58246s.m182159B(action);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182160C(data, helper, action, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m182159B(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m182160C(ShareBannerData shareBannerData, C58229b c58229b, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182158A(shareBannerData, c58229b, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m182161D(final ShareBannerData shareBannerData, final C58229b c58229b, final SocialShareButtonBannerData socialShareButtonBannerData, final Function0<Unit> function0, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function05;
        Unit unit;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-646050347);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(shareBannerData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c58229b) : interfaceC3048aMo12172C.mo12203Q(c58229b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(socialShareButtonBannerData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function05 = function02;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function05) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function05 = function02;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-646050347, i16, -1, "com.eg.shareduicomponents.share.ShareBannerRow (ShareBanner.kt:267)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7349l(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48144E5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7424e(), companion2.m12806i(), interfaceC3048aMo12172C, 54);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM7563G = C2043r1.m7563G(companion, null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            String trailingIconToken = shareBannerData.getTrailingIconToken();
            interfaceC3048aMo12172C.mo12271u(-888879863);
            boolean z14 = (458752 & i16) == 131072;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oq2.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58246s.m182162E(function03);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            m182169L(trailingIconToken, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7565I(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), companion2.m12804g(), false, 2, null), 0.0f, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 11, null);
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            String textHeader = shareBannerData.getTextHeader();
            String textSubHeader = shareBannerData.getTextSubHeader();
            int i18 = AbstractC52073a.f208120e;
            m182167J(textHeader, textSubHeader, c58229b, interfaceC3048aMo12172C, (i18 << 6) | ((i16 << 3) & 896));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7563G2 = C2043r1.m7563G(companion, null, false, 3, null);
            InterfaceC3321k0 interfaceC3321k0M7207h3 = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a4 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i4 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f4 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7563G2);
            Function0<InterfaceC3377c> function0M14357a4 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a4);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a4 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC3321k0M7207h3, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a4, interfaceC53486rMo12239i4, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b4 = companion3.m14358b();
            if (interfaceC3048aM167455a4.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a4.mo12199O(), Integer.valueOf(iM167445a4))) {
                interfaceC3048aM167455a4.mo12187I(Integer.valueOf(iM167445a4));
                interfaceC3048aM167455a4.mo12235g(Integer.valueOf(iM167445a4), function2M14358b4);
            }
            C53451i3.m167457c(interfaceC3048aM167455a4, modifierM12883f4, companion3.m14362f());
            interfaceC3048aMo12172C.mo12271u(-888863348);
            if (socialShareButtonBannerData == null) {
                unit = null;
            } else {
                int i19 = i16 >> 3;
                m182165H(socialShareButtonBannerData, c58229b.getButtonSize(), function0, function05, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i19 & 896) | (i19 & 7168));
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-888864155);
            if (unit == null) {
                interfaceC3048aMo12172C.mo12271u(-888851228);
                boolean z15 = (3670016 & i16) == 1048576;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: oq2.q
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C58246s.m182163F(function04);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m182158A(shareBannerData, c58229b, (Function0) objMo12199O2, interfaceC3048aMo12172C, (i16 & 14) | (i18 << 3) | (i16 & 112));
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.r
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182164G(shareBannerData, c58229b, socialShareButtonBannerData, function0, function02, function03, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m182162E(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m182163F(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m182164G(ShareBannerData shareBannerData, C58229b c58229b, SocialShareButtonBannerData socialShareButtonBannerData, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182161D(shareBannerData, c58229b, socialShareButtonBannerData, function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m182165H(SocialShareButtonBannerData socialShareButtonBannerData, final EnumC82438h enumC82438h, final Function0<Unit> function0, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        SocialShareButtonBannerData socialShareButtonBannerData2;
        int i15;
        EnumC82438h enumC82438h2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1909407798);
        if ((i14 & 6) == 0) {
            socialShareButtonBannerData2 = socialShareButtonBannerData;
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialShareButtonBannerData2) ? 4 : 2) | i14;
        } else {
            socialShareButtonBannerData2 = socialShareButtonBannerData;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            enumC82438h2 = enumC82438h;
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC82438h2) ? 32 : 16;
        } else {
            enumC82438h2 = enumC82438h;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1909407798, i15, -1, "com.eg.shareduicomponents.share.SocialShareButtonBanner (ShareBanner.kt:316)");
            }
            AbstractC46506w0 abstractC46506w0M146518b = socialShareButtonBannerData2.getSocialShareActionArgument().getShareType() == null ? AbstractC46506w0.a.f186573b : AbstractC46506w0.INSTANCE.m146518b(socialShareButtonBannerData2.getSocialShareActionArgument().getShareType());
            int i16 = ((i15 << 9) & 57344) | 384;
            int i17 = i15 << 12;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C69565c.m217260b(socialShareButtonBannerData2.getStrategy(), socialShareButtonBannerData2.m182208b(), null, abstractC46506w0M146518b, ((InterfaceC74575g) interfaceC3048aMo12172C.mo12231e(C66903q.m209712K())).contextInput(), null, null, null, false, null, null, null, C3519q2.m15206a(Modifier.INSTANCE, "SOCIAL_SHARE_BUTTON_BANNER"), socialShareButtonBannerData2.getSocialShareActionArgument(), enumC82438h2, socialShareButtonBannerData2.getControlLoadingWithSpinner(), function0, function02, interfaceC3048a2, 0, i16 | (3670016 & i17) | (i17 & 29360128), 4068);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final SocialShareButtonBannerData socialShareButtonBannerData3 = socialShareButtonBannerData2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182166I(socialShareButtonBannerData3, enumC82438h, function0, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m182166I(SocialShareButtonBannerData socialShareButtonBannerData, EnumC82438h enumC82438h, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182165H(socialShareButtonBannerData, enumC82438h, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m182167J(@NotNull String textHeader, @NotNull String textSubHeader, @NotNull final C58229b helper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str;
        final String str2;
        Intrinsics.checkNotNullParameter(textHeader, "textHeader");
        Intrinsics.checkNotNullParameter(textSubHeader, "textSubHeader");
        Intrinsics.checkNotNullParameter(helper, "helper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1231674810);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(textHeader) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(textSubHeader) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(helper) : interfaceC3048aMo12172C.mo12203Q(helper) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str = textHeader;
            str2 = textSubHeader;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1231674810, i16, -1, "com.eg.shareduicomponents.share.TextsShareBanner (ShareBanner.kt:361)");
            }
            InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
            C2008g.f fVarM7423d = C2008g.f10113a.m7423d();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7423d, bVarM12808k, interfaceC3048aMo12172C, 54);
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
            Modifier modifierM15206a = C3519q2.m15206a(companion, "TEXT_HEADER");
            AbstractC52073a textStyleHeader = helper.getTextStyleHeader();
            int i17 = AbstractC52073a.f208120e;
            C18465v0.m46468a(textHeader, textStyleHeader, modifierM15206a, 0, 0, null, interfaceC3048aMo12172C, (i16 & 14) | 384 | (i17 << 3), 56);
            str = textHeader;
            str2 = textSubHeader;
            C18465v0.m46468a(str2, helper.getTextStyleSubHeader(), C3519q2.m15206a(companion, "TEXT_SUB_HEADER"), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 3) & 14) | 384 | (i17 << 3), 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182168K(str, str2, helper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m182168K(String str, String str2, C58229b c58229b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182167J(str, str2, c58229b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m182169L(final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1279271891);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1279271891, i15, -1, "com.eg.shareduicomponents.share.TrailingIconShareBanner (ShareBanner.kt:341)");
            }
            Integer numM195972m = C62963h.m195972m(str, "icon__", interfaceC3048aMo12172C, (i15 & 14) | 48, 0);
            int iIntValue = numM195972m != null ? numM195972m.intValue() : C18515R.drawable.icon__close;
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1451061996);
            boolean z14 = (i15 & 112) == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oq2.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C58246s.m182170M(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            C18470y.m46503d(iIntValue, EnumC59867a.f237977h, modifierM8471d, C71330i.m223057b(C9064R.string.close_share_banner_button_accessibility, interfaceC3048aMo12172C, 0), C18516a.f60310a.m47433am(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182171N(str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m182170M(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m182171N(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182169L(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final void m182175R(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function0) {
        C84086k.m264625d(interfaceC84103o0, null, null, new e(interfaceC84103o0, function0, c76878a, c76878a2, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /* renamed from: S */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object m182176S(xv3.InterfaceC84103o0 r19, kotlin.C76878a<java.lang.Float, kotlin.C76926m> r20, kotlin.C76878a<java.lang.Float, kotlin.C76926m> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.coroutines.Continuation<? super kotlin.Unit> r23) {
        /*
            r0 = r20
            r1 = r21
            r2 = r23
            boolean r3 = r2 instanceof oq2.C58246s.f
            if (r3 == 0) goto L19
            r3 = r2
            oq2.s$f r3 = (oq2.C58246s.f) r3
            int r4 = r3.f231699f
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.f231699f = r4
            goto L1e
        L19:
            oq2.s$f r3 = new oq2.s$f
            r3.<init>(r2)
        L1e:
            java.lang.Object r2 = r3.f231698e
            java.lang.Object r4 = du3.C23268a.m68194g()
            int r5 = r3.f231699f
            r6 = 1
            if (r5 == 0) goto L3b
            if (r5 != r6) goto L33
            java.lang.Object r0 = r3.f231697d
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            kotlin.ResultKt.m122984b(r2)
            goto L7e
        L33:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L3b:
            kotlin.ResultKt.m122984b(r2)
            java.lang.Object r2 = r0.m240822n()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r5 = -1027080192(0xffffffffc2c80000, float:-100.0)
            int r2 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            r5 = 0
            if (r2 >= 0) goto L82
            oq2.s$g r10 = new oq2.s$g
            r10.<init>(r0, r5)
            r11 = 3
            r12 = 0
            r8 = 0
            r9 = 0
            r7 = r19
            xv3.C84078i.m264603d(r7, r8, r9, r10, r11, r12)
            oq2.s$h r0 = new oq2.s$h
            r0.<init>(r1, r5)
            r17 = 3
            r18 = 0
            r14 = 0
            r15 = 0
            r13 = r19
            r16 = r0
            xv3.C84078i.m264603d(r13, r14, r15, r16, r17, r18)
            r0 = r22
            r3.f231697d = r0
            r3.f231699f = r6
            r1 = 200(0xc8, double:9.9E-322)
            java.lang.Object r1 = xv3.C84143y0.m264760b(r1, r3)
            if (r1 != r4) goto L7e
            return r4
        L7e:
            r0.invoke()
            goto L9e
        L82:
            oq2.s$i r2 = new oq2.s$i
            r2.<init>(r0, r5)
            r17 = 3
            r18 = 0
            r14 = 0
            r15 = 0
            r13 = r19
            r16 = r2
            xv3.C84078i.m264603d(r13, r14, r15, r16, r17, r18)
            oq2.s$j r0 = new oq2.s$j
            r0.<init>(r1, r5)
            r16 = r0
            xv3.C84078i.m264603d(r13, r14, r15, r16, r17, r18)
        L9e:
            kotlin.Unit r0 = kotlin.Unit.f159932a
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: oq2.C58246s.m182176S(xv3.o0, v.a, v.a, kotlin.jvm.functions.Function0, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* renamed from: q */
    public static final void m182193q(final Modifier modifier, final InterfaceC84103o0 interfaceC84103o0, final C76878a<Float, C76926m> c76878a, final C76878a<Float, C76926m> c76878a2, final Function0<Unit> function0, final Function2<? super InterfaceC3048a, ? super Integer, Unit> function2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1268410652);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a2) : interfaceC3048aMo12172C.mo12203Q(c76878a2) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function2) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1268410652, i16, -1, "com.eg.shareduicomponents.share.BoxWithAnimationToDismissBanner (ShareBanner.kt:158)");
            }
            Modifier modifierM7563G = C2043r1.m7563G(modifier, null, false, 3, null);
            interfaceC3048aMo12172C.mo12271u(-1376233216);
            int i17 = i16 & 896;
            boolean z14 = i17 == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a));
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oq2.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58246s.m182194r(c76878a, (InterfaceC42755d) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM12816a = C3073a.m12816a(C2066z0.m7642c(modifierM7563G, (Function1) objMo12199O), c76878a2.m240822n().floatValue());
            EnumC1906c0 enumC1906c0 = EnumC1906c0.Vertical;
            interfaceC3048aMo12172C.mo12271u(-1376226234);
            int i18 = i16 & 7168;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i17 == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a))) | (i18 == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a2)));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oq2.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C58246s.m182195s(interfaceC84103o0, c76878a, c76878a2, ((Float) obj).floatValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC1949y interfaceC1949yM7118i = C1945w.m7118i((Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12271u(-1376208624);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | (i17 == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a))) | (i18 == 2048 || ((i16 & 4096) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a2))) | ((57344 & i16) == 16384);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                b bVar = new b(interfaceC84103o0, c76878a, c76878a2, function0, null);
                interfaceC3048aMo12172C.mo12187I(bVar);
                objMo12199O3 = bVar;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7117h = C1945w.m7117h(modifierM12816a, interfaceC1949yM7118i, enumC1906c0, false, null, false, null, (Function3) objMo12199O3, false, 188, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7117h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            function2.invoke(interfaceC3048aMo12172C, Integer.valueOf((i16 >> 15) & 14));
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182196t(modifier, interfaceC84103o0, c76878a, c76878a2, function0, function2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final C42765n m182194r(C76878a c76878a, InterfaceC42755d offset) {
        Intrinsics.checkNotNullParameter(offset, "$this$offset");
        return C42765n.m134802b(C42766o.m134819a(0, (int) ((Number) c76878a.m240822n()).floatValue()));
    }

    /* renamed from: s */
    public static final Unit m182195s(InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, C76878a c76878a2, float f14) {
        C84086k.m264625d(interfaceC84103o0, null, null, new a(c76878a, f14, c76878a2, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m182196t(Modifier modifier, InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, C76878a c76878a2, Function0 function0, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182193q(modifier, interfaceC84103o0, c76878a, c76878a2, function0, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m182197u(InterfaceC84103o0 interfaceC84103o0, C76878a<Float, C76926m> c76878a, C76878a<Float, C76926m> c76878a2, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC84103o0 interfaceC84103o02;
        C76878a<Float, C76926m> c76878a3;
        C76878a<Float, C76926m> c76878a4;
        Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(776067285);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a) : interfaceC3048aMo12172C.mo12203Q(c76878a) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(c76878a2) : interfaceC3048aMo12172C.mo12203Q(c76878a2) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC84103o02 = interfaceC84103o0;
            c76878a3 = c76878a;
            c76878a4 = c76878a2;
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(776067285, i15, -1, "com.eg.shareduicomponents.share.DismissBannerAutomatically (ShareBanner.kt:138)");
            }
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(874780111);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC84103o0) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a))) | ((i15 & 896) == 256 || ((i15 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(c76878a2))) | ((i15 & 7168) == 2048);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                interfaceC84103o02 = interfaceC84103o0;
                c76878a3 = c76878a;
                c76878a4 = c76878a2;
                function02 = function0;
                c cVar = new c(interfaceC84103o02, c76878a3, c76878a4, function02, null);
                interfaceC3048aMo12172C.mo12187I(cVar);
                objMo12199O = cVar;
            } else {
                interfaceC84103o02 = interfaceC84103o0;
                c76878a3 = c76878a;
                c76878a4 = c76878a2;
                function02 = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function0<Unit> function03 = function02;
            final C76878a<Float, C76926m> c76878a5 = c76878a4;
            final C76878a<Float, C76926m> c76878a6 = c76878a3;
            final InterfaceC84103o0 interfaceC84103o03 = interfaceC84103o02;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oq2.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C58246s.m182198v(interfaceC84103o03, c76878a6, c76878a5, function03, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m182198v(InterfaceC84103o0 interfaceC84103o0, C76878a c76878a, C76878a c76878a2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m182197u(interfaceC84103o0, c76878a, c76878a2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:119:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0127  */
    @android.annotation.SuppressLint({"UnusedBoxWithConstraintsScope"})
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m182199w(androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final oq2.ShareBannerData r20, oq2.SocialShareButtonBannerData r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r24, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 551
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: oq2.C58246s.m182199w(androidx.compose.ui.Modifier, oq2.a, oq2.u, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m182200x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m182201y() {
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m182202z(Modifier modifier, ShareBannerData shareBannerData, SocialShareButtonBannerData socialShareButtonBannerData, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m182199w(modifier, shareBannerData, socialShareButtonBannerData, function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
