package sq2;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21585p;
import db3.EGDSColorTheme;
import du3.C23268a;
import eh1.C24758a;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.C20502s;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53426d3;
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
import ma.AbstractC46506w0;
import md0.sk3;
import md0.xx1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p607t1.C71326e;
import pc3.EnumC59867a;
import rq2.C65876c;
import sb3.AbstractC68185j;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;
import xv3.InterfaceC84103o0;
import zz2.C89025f;

/* compiled from: SocialShareButton.kt */
@Metadata(m122959d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0087\u0001\u0010\u0015\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0012\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aa\u0010\u001b\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u000e\b\u0002\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a1\u0010\u001e\u001a\u00020\u00122\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0007¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010 \u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0003¢\u0006\u0004\b \u0010!\u001aU\u0010#\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\"2\u000e\b\u0002\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0003¢\u0006\u0004\b#\u0010$\u001a-\u0010%\u001a\u00020\u00122\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\u0006\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b%\u0010&\u001a3\u0010(\u001a\u00020\u00122\u0006\u0010\b\u001a\u00020\u00072\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u00112\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0003¢\u0006\u0004\b(\u0010)\u001a7\u0010,\u001a\u00020\u00122\f\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000b0*2\u0006\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0003¢\u0006\u0004\b,\u0010-\u001a/\u0010.\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\"2\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0003¢\u0006\u0004\b.\u0010/\u001a3\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004H\u0003¢\u0006\u0004\b1\u00102¨\u00067²\u0006\u000e\u00103\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00105\u001a\u0002048\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00106\u001a\u00020\u000f8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lmd0/sk3;", "strategy", "Lma/w0;", "", "pageId", "Lsq2/d;", "socialShareActionArgument", "Ln0/d3;", "Luz2/d;", "Ll20/b$f;", "state", "Lxb3/h;", "buttonSize", "", "controlLoadingWithSpinner", "Lkotlin/Function0;", "", "onShareSheetOpened", "onShareSheetDismissed", "a0", "(Landroidx/compose/ui/Modifier;Lmd0/sk3;Lma/w0;Lsq2/d;Ln0/d3;Lxb3/h;ZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lsq2/i0;", "data", "onClick", "onCallShareSheet", "A", "(Landroidx/compose/ui/Modifier;Lsq2/i0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "onclick", "K", "(Landroidx/compose/ui/Modifier;Lsq2/i0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Q", "(Landroidx/compose/ui/Modifier;ZLxb3/h;Landroidx/compose/runtime/a;I)V", "Lsq2/g;", "e0", "(Landroidx/compose/ui/Modifier;Lsq2/g;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lmd0/sk3;Lma/w0;Landroidx/compose/runtime/a;II)V", "O", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lsq2/i0;Landroidx/compose/runtime/a;I)V", "onDismiss", "Y", "(Lsq2/d;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Luz2/d$a;", "result", "y", "(Luz2/d$a;Lmd0/sk3;Lma/w0;Landroidx/compose/runtime/a;II)V", "w", "(Lsq2/g;Lmd0/sk3;Lma/w0;Landroidx/compose/runtime/a;I)V", "", "h0", "(Lmd0/sk3;Lma/w0;Landroidx/compose/runtime/a;I)Ljava/util/Map;", "showSocialShareSheet", "", "size", "needsMeasure", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sq2.h0 */
/* loaded from: classes2.dex */
public final class C69576h0 {

    /* compiled from: SocialShareButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.socialShareButton.SocialShareButtonKt$ShareButton$5$1", m123675f = "SocialShareButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sq2.h0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278897d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f278898e;

        /* renamed from: f */
        public final /* synthetic */ SocialShareData f278899f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, SocialShareData socialShareData, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f278898e = interfaceC74590v;
            this.f278899f = socialShareData;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f278898e, this.f278899f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f278897d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C69581k.INSTANCE.m217373a(this.f278898e, this.f278899f.getImpressionAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: SocialShareButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.share.socialShareButton.SocialShareButtonKt$ShareButton$7$1", m123675f = "SocialShareButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: sq2.h0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f278900d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f278901e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function0<Unit> function0, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f278901e = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f278901e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f278900d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f278901e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x020e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x0339  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:163:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0167  */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217280A(androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final sq2.SocialShareData r33, kotlin.jvm.functions.Function0<kotlin.Unit> r34, kotlin.jvm.functions.Function0<kotlin.Unit> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 852
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69576h0.m217280A(androidx.compose.ui.Modifier, sq2.i0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m217281B() {
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m217282C() {
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final boolean m217283D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final void m217284E(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: F */
    public static final Unit m217285F(Function0 function0, InterfaceC74590v interfaceC74590v, SocialShareData socialShareData, InterfaceC53449i1 interfaceC53449i1) {
        function0.invoke();
        C69581k.INSTANCE.m217373a(interfaceC74590v, socialShareData.getClickAnalytics());
        m217284E(interfaceC53449i1, !m217283D(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m217286G(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        function0.invoke();
        m217284E(interfaceC53449i1, !m217283D(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m217287H(Modifier modifier, SocialShareData socialShareData, Function0 function0, Function0 function02, Function0 function03, Function0 function04, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217280A(modifier, socialShareData, function0, function02, function03, function04, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m217288I() {
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m217289J() {
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:69:? A[RETURN, SYNTHETIC] */
    /* renamed from: K */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217290K(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final sq2.SocialShareData r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 309
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69576h0.m217290K(androidx.compose.ui.Modifier, sq2.i0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: L */
    public static final Unit m217291L() {
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m217292M(InterfaceC74590v interfaceC74590v, SocialShareData socialShareData, Function0 function0) {
        C69581k.INSTANCE.m217373a(interfaceC74590v, socialShareData.getClickAnalytics());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m217293N(Modifier modifier, SocialShareData socialShareData, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m217290K(modifier, socialShareData, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m217294O(final Modifier modifier, final Function0<Unit> function0, final SocialShareData socialShareData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-323503052);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(socialShareData) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-323503052, i15, -1, "com.eg.shareduicomponents.share.socialShareButton.ShareIconOnlyButton (SocialShareButton.kt:219)");
            }
            EGDSColorTheme eGDSColorTheme = (EGDSColorTheme) interfaceC3048aMo12172C.mo12231e(C21585p.m63423d());
            Color iconBackgroundColor = socialShareData.getIconBackgroundColor();
            long value = iconBackgroundColor != null ? iconBackgroundColor.getValue() : eGDSColorTheme.getSurfaceLowElevation();
            Color iconTint = socialShareData.getIconTint();
            long value2 = iconTint != null ? iconTint.getValue() : eGDSColorTheme.getPrimary();
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            Modifier modifierM15206a = C3519q2.m15206a(modifier, "SOCIAL_SHARE_ICON_ONLY");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM8471d = C2258n.m8471d(C3080h.m12843a(C1882e.m6777c(C2043r1.m7580o(modifierM15206a, C42759h.m134762p(c18518c.m48204M1(interfaceC3048aMo12172C, i16) * C24758a.m73459a(interfaceC3048aMo12172C, 0))), value, C2329e.m8720d(c18518c.m48196L1(interfaceC3048aMo12172C, i16))), C2329e.m8720d(c18518c.m48196L1(interfaceC3048aMo12172C, i16))), false, null, null, function0, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM8471d);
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
            Integer drawable = socialShareData.getIconType().getDrawable();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18470y.m46502c(C71326e.m223049c(drawable != null ? drawable.intValue() : C18515R.drawable.icon__share, interfaceC3048aMo12172C, 0), EnumC59867a.f237977h, value2, null, null, interfaceC3048a2, 48, 24);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sq2.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69576h0.m217295P(modifier, function0, socialShareData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: P */
    public static final Unit m217295P(Modifier modifier, Function0 function0, SocialShareData socialShareData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217294O(modifier, function0, socialShareData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final void m217296Q(final Modifier modifier, final boolean z14, final EnumC82438h enumC82438h, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC53449i1 interfaceC53449i1;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1578823809);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC82438h) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1578823809, i15, -1, "com.eg.shareduicomponents.share.socialShareButton.ShowLoading (SocialShareButton.kt:164)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-1808051996);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                if (objMo12199O == companion.m12453a()) {
                    objMo12199O = C53513x2.m167685f(0, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1808050105);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == companion.m12453a()) {
                    objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1808048328);
                if (m217299T(interfaceC53449i13)) {
                    Modifier.Companion companion2 = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(-1808044776);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function1() { // from class: sq2.r
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C69576h0.m217301V(interfaceC53449i12, interfaceC53449i13, (InterfaceC3348w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    Modifier modifierM14150a = C3343t0.m14150a(companion2, (Function1) objMo12199O3);
                    AbstractC82441k.Primary primary = new AbstractC82441k.Primary(enumC82438h == null ? EnumC82438h.f340253g : enumC82438h);
                    interfaceC3048aMo12172C.mo12271u(-1808034712);
                    Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O4 == companion.m12453a()) {
                        objMo12199O4 = new Function0() { // from class: sq2.s
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C69576h0.m217302W();
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    interfaceC53449i1 = interfaceC53449i12;
                    i16 = 0;
                    EGDSButtonKt.m45619h(primary, (Function0) objMo12199O4, modifierM14150a, null, "Measurable button", null, false, false, false, null, "", interfaceC3048aMo12172C, 25008, 6, 1000);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                } else {
                    interfaceC53449i1 = interfaceC53449i12;
                    i16 = 0;
                }
                interfaceC3048aMo12172C.mo12262r();
                C18422e0.m45866b(AbstractC68185j.e.f272781i, C2043r1.m7574i(modifier, C20502s.m59796c(m217297R(interfaceC53449i1), (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g()), interfaceC3048aMo12172C, i16, i16)), null, interfaceC3048aMo12172C, AbstractC68185j.e.f272782j, 4);
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sq2.t
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69576h0.m217303X(modifier, z14, enumC82438h, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: R */
    public static final int m217297R(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: S */
    public static final void m217298S(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: T */
    public static final boolean m217299T(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: U */
    public static final void m217300U(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: V */
    public static final Unit m217301V(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m217298S(interfaceC53449i1, C42769r.m134845f(it.mo14052b()));
        m217300U(interfaceC53449i12, false);
        return Unit.f159932a;
    }

    /* renamed from: W */
    public static final Unit m217302W() {
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m217303X(Modifier modifier, boolean z14, EnumC82438h enumC82438h, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m217296Q(modifier, z14, enumC82438h, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final void m217304Y(final SocialShareActionArgument socialShareActionArgument, Function0<Unit> function0, Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final Function0<Unit> function03 = function0;
        final Function0<Unit> function04 = function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(127667067);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialShareActionArgument) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function03) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(127667067, i15, -1, "com.eg.shareduicomponents.share.socialShareButton.ShowSocialShareActionBottomSheet (SocialShareButton.kt:248)");
            }
            AbstractC46506w0 abstractC46506w0M146518b = socialShareActionArgument.getShareType() == null ? AbstractC46506w0.a.f186573b : AbstractC46506w0.INSTANCE.m146518b(socialShareActionArgument.getShareType());
            xx1 lineOfBusiness = socialShareActionArgument.getLineOfBusiness();
            sk3 strategy = socialShareActionArgument.getStrategy();
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            String optionalPageId = socialShareActionArgument.getOptionalPageId();
            if (optionalPageId == null) {
                optionalPageId = "";
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C65876c.m206783b(lineOfBusiness, socialShareActionArgument.getSharedDestinationData(), null, strategy, companion.m146518b(optionalPageId), null, abstractC46506w0M146518b, null, null, null, false, null, null, null, socialShareActionArgument.getExtraData(), function0, function02, interfaceC3048a2, 0, (i15 << 12) & 4128768, 16292);
            function03 = function0;
            function04 = function02;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sq2.f0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69576h0.m217305Z(socialShareActionArgument, function03, function04, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: Z */
    public static final Unit m217305Z(SocialShareActionArgument socialShareActionArgument, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217304Y(socialShareActionArgument, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0277  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011d  */
    /* renamed from: a0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217307a0(androidx.compose.p019ui.Modifier r20, @org.jetbrains.annotations.NotNull final md0.sk3 r21, ma.AbstractC46506w0<java.lang.String> r22, final sq2.SocialShareActionArgument r23, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<l20.SocialShareButtonQuery.Data>> r24, xb3.EnumC82438h r25, boolean r26, kotlin.jvm.functions.Function0<kotlin.Unit> r27, kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 647
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69576h0.m217307a0(androidx.compose.ui.Modifier, md0.sk3, ma.w0, sq2.d, n0.d3, xb3.h, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: b0 */
    public static final Unit m217309b0() {
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m217311c0() {
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m217313d0(Modifier modifier, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, SocialShareActionArgument socialShareActionArgument, InterfaceC53426d3 interfaceC53426d3, EnumC82438h enumC82438h, boolean z14, Function0 function0, Function0 function02, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217307a0(modifier, sk3Var, abstractC46506w0, socialShareActionArgument, interfaceC53426d3, enumC82438h, z14, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:92:? A[RETURN, SYNTHETIC] */
    /* renamed from: e0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217315e0(final androidx.compose.p019ui.Modifier r17, final sq2.SocialShareButtonData r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, final kotlin.jvm.functions.Function0<kotlin.Unit> r20, final md0.sk3 r21, final ma.AbstractC46506w0<java.lang.String> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69576h0.m217315e0(androidx.compose.ui.Modifier, sq2.g, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, md0.sk3, ma.w0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f0 */
    public static final Unit m217317f0() {
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final Unit m217319g0(Modifier modifier, SocialShareButtonData socialShareButtonData, Function0 function0, Function0 function02, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217315e0(modifier, socialShareButtonData, function0, function02, sk3Var, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h0 */
    public static final Map<String, String> m217321h0(sk3 sk3Var, AbstractC46506w0<String> abstractC46506w0, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-859159715);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-859159715, i14, -1, "com.eg.shareduicomponents.share.socialShareButton.getAdditionalLogData (SocialShareButton.kt:299)");
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("strategy", sk3Var.name());
        String strM146515a = abstractC46506w0.m146515a();
        if (strM146515a == null) {
            strM146515a = "";
        }
        linkedHashMap.put("pageId", strM146515a);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return linkedHashMap;
    }

    /* renamed from: w */
    public static final void m217336w(final SocialShareButtonData socialShareButtonData, final sk3 sk3Var, final AbstractC46506w0<String> abstractC46506w0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2031771349);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(socialShareButtonData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sk3Var) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(abstractC46506w0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2031771349, i15, -1, "com.eg.shareduicomponents.share.socialShareButton.LogSuccessServerResponseWithError (SocialShareButton.kt:284)");
            }
            SocialShareButtonErrorAnalyticsData clientSideErrorToast = socialShareButtonData.getClientSideErrorToast();
            if (clientSideErrorToast != null) {
                C89025f.m279683f("SocialShareButton", clientSideErrorToast.getText(), null, m217321h0(sk3Var, abstractC46506w0, interfaceC3048aMo12172C, (i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT), interfaceC3048aMo12172C, 6, 4);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: sq2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C69576h0.m217337x(socialShareButtonData, sk3Var, abstractC46506w0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m217337x(SocialShareButtonData socialShareButtonData, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m217336w(socialShareButtonData, sk3Var, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b7  */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217338y(final uz2.AbstractC76863d.Error<l20.SocialShareButtonQuery.Data> r8, final md0.sk3 r9, ma.AbstractC46506w0<java.lang.String> r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12, final int r13) {
        /*
            Method dump skipped, instructions count: 206
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq2.C69576h0.m217338y(uz2.d$a, md0.sk3, ma.w0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: z */
    public static final Unit m217339z(AbstractC76863d.Error error, sk3 sk3Var, AbstractC46506w0 abstractC46506w0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217338y(error, sk3Var, abstractC46506w0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
