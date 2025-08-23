package coil.compose;

import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.InterfaceC3450c3;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p226f1.InterfaceC26244f;
import p265g9.InterfaceC29139e;
import p275h1.AbstractC31158c;
import p396l2.C42753b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p469o9.C57178i;
import p509p9.AbstractC59710c;
import p509p9.C59708a;
import p509p9.C59718k;
import p509p9.InterfaceC59717j;
import p509p9.Size;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;

/* compiled from: AsyncImage.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aÛ\u0001\u0010\u001e\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0016\b\u0002\u0010\u000f\u001a\u0010\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u001a\u009d\u0001\u0010#\u001a\u00020\u000e2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0014\b\u0002\u0010!\u001a\u000e\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020 0\f2\u0016\b\u0002\u0010\"\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\u000e\u0018\u00010\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b#\u0010$\u001aK\u0010&\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0001¢\u0006\u0004\b&\u0010'\u001a\u001f\u0010*\u001a\u00020(2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b*\u0010+\u001a\u001d\u0010,\u001a\u00020\u0006*\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0003¢\u0006\u0004\b,\u0010-\u001a\u001b\u00100\u001a\u0004\u0018\u00010/*\u00020.H\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b0\u00101\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u00062"}, m122960d2 = {"", "model", "", "contentDescription", "Lg9/e;", "imageLoader", "Landroidx/compose/ui/Modifier;", "modifier", "Lh1/c;", "placeholder", "error", "fallback", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c$c;", "", "onLoading", "Lcoil/compose/AsyncImagePainter$c$d;", "onSuccess", "Lcoil/compose/AsyncImagePainter$c$b;", "onError", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "b", "(Ljava/lang/Object;Ljava/lang/String;Lg9/e;Landroidx/compose/ui/Modifier;Lh1/c;Lh1/c;Lh1/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;III)V", "Lcoil/compose/AsyncImagePainter$c;", "transform", "onState", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/String;Lg9/e;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;III)V", PlaceTypes.PAINTER, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lh1/c;Ljava/lang/String;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;Landroidx/compose/runtime/a;I)V", "Lo9/i;", ReqResponseLog.KEY_REQUEST, "g", "(Lo9/i;Landroidx/compose/ui/layout/l;Landroidx/compose/runtime/a;I)Lo9/i;", "e", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;)Landroidx/compose/ui/Modifier;", "Ll2/b;", "Lp9/i;", PhoneLaunchActivity.TAG, "(J)Lp9/i;", "coil-compose-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes12.dex */
public final class AsyncImageKt {

    /* compiled from: AsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.AsyncImageKt$a */
    public static final class C8486a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43209d;

        /* renamed from: e */
        public final /* synthetic */ String f43210e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC29139e f43211f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f43212g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC31158c f43213h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC31158c f43214i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC31158c f43215j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Loading, Unit> f43216k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> f43217l;

        /* renamed from: m */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> f43218m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3070c f43219n;

        /* renamed from: o */
        public final /* synthetic */ InterfaceC3323l f43220o;

        /* renamed from: p */
        public final /* synthetic */ float f43221p;

        /* renamed from: q */
        public final /* synthetic */ C3186j0 f43222q;

        /* renamed from: r */
        public final /* synthetic */ int f43223r;

        /* renamed from: s */
        public final /* synthetic */ int f43224s;

        /* renamed from: t */
        public final /* synthetic */ int f43225t;

        /* renamed from: u */
        public final /* synthetic */ int f43226u;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C8486a(Object obj, String str, InterfaceC29139e interfaceC29139e, Modifier modifier, AbstractC31158c abstractC31158c, AbstractC31158c abstractC31158c2, AbstractC31158c abstractC31158c3, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15, int i16, int i17) {
            super(2);
            this.f43209d = obj;
            this.f43210e = str;
            this.f43211f = interfaceC29139e;
            this.f43212g = modifier;
            this.f43213h = abstractC31158c;
            this.f43214i = abstractC31158c2;
            this.f43215j = abstractC31158c3;
            this.f43216k = function1;
            this.f43217l = function12;
            this.f43218m = function13;
            this.f43219n = interfaceC3070c;
            this.f43220o = interfaceC3323l;
            this.f43221p = f14;
            this.f43222q = c3186j0;
            this.f43223r = i14;
            this.f43224s = i15;
            this.f43225t = i16;
            this.f43226u = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AsyncImageKt.m34500b(this.f43209d, this.f43210e, this.f43211f, this.f43212g, this.f43213h, this.f43214i, this.f43215j, this.f43216k, this.f43217l, this.f43218m, this.f43219n, this.f43220o, this.f43221p, this.f43222q, this.f43223r, interfaceC3048a, C53512x1.m167679a(this.f43224s | 1), C53512x1.m167679a(this.f43225t), this.f43226u);
        }
    }

    /* compiled from: AsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.AsyncImageKt$b */
    public static final class C8487b extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43227d;

        /* renamed from: e */
        public final /* synthetic */ String f43228e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC29139e f43229f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f43230g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, AsyncImagePainter.AbstractC8493c> f43231h;

        /* renamed from: i */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, Unit> f43232i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3070c f43233j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC3323l f43234k;

        /* renamed from: l */
        public final /* synthetic */ float f43235l;

        /* renamed from: m */
        public final /* synthetic */ C3186j0 f43236m;

        /* renamed from: n */
        public final /* synthetic */ int f43237n;

        /* renamed from: o */
        public final /* synthetic */ int f43238o;

        /* renamed from: p */
        public final /* synthetic */ int f43239p;

        /* renamed from: q */
        public final /* synthetic */ int f43240q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C8487b(Object obj, String str, InterfaceC29139e interfaceC29139e, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15, int i16, int i17) {
            super(2);
            this.f43227d = obj;
            this.f43228e = str;
            this.f43229f = interfaceC29139e;
            this.f43230g = modifier;
            this.f43231h = function1;
            this.f43232i = function12;
            this.f43233j = interfaceC3070c;
            this.f43234k = interfaceC3323l;
            this.f43235l = f14;
            this.f43236m = c3186j0;
            this.f43237n = i14;
            this.f43238o = i15;
            this.f43239p = i16;
            this.f43240q = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AsyncImageKt.m34499a(this.f43227d, this.f43228e, this.f43229f, this.f43230g, this.f43231h, this.f43232i, this.f43233j, this.f43234k, this.f43235l, this.f43236m, this.f43237n, interfaceC3048a, C53512x1.m167679a(this.f43238o | 1), C53512x1.m167679a(this.f43239p), this.f43240q);
        }
    }

    /* compiled from: Composables.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: coil.compose.AsyncImageKt$c */
    public static final class C8488c extends Lambda implements Function0<InterfaceC3377c> {

        /* renamed from: d */
        public final /* synthetic */ Function0 f43241d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8488c(Function0 function0) {
            super(0);
            this.f43241d = function0;
        }

        /* JADX WARN: Type inference failed for: r0v2, types: [androidx.compose.ui.node.c, java.lang.Object] */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final InterfaceC3377c invoke() {
            return this.f43241d.invoke();
        }
    }

    /* compiled from: AsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.AsyncImageKt$d */
    public static final class C8489d extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f43242d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC31158c f43243e;

        /* renamed from: f */
        public final /* synthetic */ String f43244f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC3070c f43245g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3323l f43246h;

        /* renamed from: i */
        public final /* synthetic */ float f43247i;

        /* renamed from: j */
        public final /* synthetic */ C3186j0 f43248j;

        /* renamed from: k */
        public final /* synthetic */ int f43249k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8489d(Modifier modifier, AbstractC31158c abstractC31158c, String str, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14) {
            super(2);
            this.f43242d = modifier;
            this.f43243e = abstractC31158c;
            this.f43244f = str;
            this.f43245g = interfaceC3070c;
            this.f43246h = interfaceC3323l;
            this.f43247i = f14;
            this.f43248j = c3186j0;
            this.f43249k = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            AsyncImageKt.m34501c(this.f43242d, this.f43243e, this.f43244f, this.f43245g, this.f43246h, this.f43247i, this.f43248j, interfaceC3048a, C53512x1.m167679a(this.f43249k | 1));
        }
    }

    /* compiled from: AsyncImage.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lv1/w;", "", "invoke", "(Lv1/w;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: coil.compose.AsyncImageKt$e */
    public static final class C8490e extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f43250d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C8490e(String str) {
            super(1);
            this.f43250d = str;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w interfaceC77038w) {
            C77035t.m241632d0(interfaceC77038w, this.f43250d);
            C77035t.m241654o0(interfaceC77038w, C77024i.INSTANCE.m241448d());
        }
    }

    /* renamed from: a */
    public static final void m34499a(Object obj, String str, @NotNull InterfaceC29139e interfaceC29139e, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        int iM77897b;
        int i18;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2030202961);
        Modifier modifier2 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1M34538a = (i17 & 16) != 0 ? AsyncImagePainter.INSTANCE.m34538a() : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function13 = (i17 & 32) != 0 ? null : function12;
        InterfaceC3070c interfaceC3070cM12802e = (i17 & 64) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i17 & 128) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i17 & 256) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i17 & 512) != 0 ? null : c3186j0;
        if ((i17 & 1024) != 0) {
            i18 = i16 & (-15);
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
        } else {
            iM77897b = i14;
            i18 = i16;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2030202961, i15, i18, "coil.compose.AsyncImage (AsyncImage.kt:116)");
        }
        C57178i c57178iM34505g = m34505g(C8513l.m34598e(obj, interfaceC3048aMo12172C, 8), interfaceC3323lM14107e, interfaceC3048aMo12172C, 8 | ((i15 >> 18) & 112));
        int i19 = i15 >> 6;
        int i24 = i15 >> 9;
        int i25 = i24 & 57344;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function14 = function1M34538a;
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function15 = function13;
        InterfaceC3323l interfaceC3323l2 = interfaceC3323lM14107e;
        int i26 = iM77897b;
        AsyncImagePainter asyncImagePainterM34558d = C8501a.m34558d(c57178iM34505g, interfaceC29139e, function14, function15, interfaceC3323l2, i26, interfaceC3048aMo12172C, ((i18 << 15) & 458752) | (i19 & 7168) | (i19 & 896) | 72 | i25, 0);
        InterfaceC59717j sizeResolver = c57178iM34505g.getSizeResolver();
        m34501c(sizeResolver instanceof ConstraintsSizeResolver ? modifier2.then((Modifier) sizeResolver) : modifier2, asyncImagePainterM34558d, str, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, interfaceC3048aMo12172C, (i24 & 7168) | ((i15 << 3) & 896) | i25 | (i24 & 458752) | (3670016 & i24));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new C8487b(obj, str, interfaceC29139e, modifier2, function1M34538a, function13, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, iM77897b, i15, i16, i17));
    }

    /* renamed from: b */
    public static final void m34500b(Object obj, String str, @NotNull InterfaceC29139e interfaceC29139e, Modifier modifier, AbstractC31158c abstractC31158c, AbstractC31158c abstractC31158c2, AbstractC31158c abstractC31158c3, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        AbstractC31158c abstractC31158c4;
        int i18;
        int iM77897b;
        int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-245964807);
        Modifier modifier2 = (i17 & 8) != 0 ? Modifier.INSTANCE : modifier;
        AbstractC31158c abstractC31158c5 = (i17 & 16) != 0 ? null : abstractC31158c;
        AbstractC31158c abstractC31158c6 = (i17 & 32) != 0 ? null : abstractC31158c2;
        if ((i17 & 64) != 0) {
            i18 = i15 & (-3670017);
            abstractC31158c4 = abstractC31158c6;
        } else {
            abstractC31158c4 = abstractC31158c3;
            i18 = i15;
        }
        Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function14 = (i17 & 128) != 0 ? null : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function15 = (i17 & 256) != 0 ? null : function12;
        Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function16 = (i17 & 512) != 0 ? null : function13;
        InterfaceC3070c interfaceC3070cM12802e = (i17 & 1024) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i17 & 2048) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i17 & 4096) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i17 & Segment.SIZE) == 0 ? c3186j0 : null;
        if ((i17 & Http2.INITIAL_MAX_FRAME_SIZE) != 0) {
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
            i19 = i16 & (-57345);
        } else {
            iM77897b = i14;
            i19 = i16;
        }
        C3186j0 c3186j03 = c3186j02;
        if (C3049b.m12463J()) {
            C3049b.m12472S(-245964807, i18, i19, "coil.compose.AsyncImage (AsyncImage.kt:62)");
        }
        AbstractC31158c abstractC31158c7 = abstractC31158c4;
        int i24 = i19;
        int i25 = (i18 & 112) | 520 | (i18 & 7168);
        int i26 = i24 << 18;
        AbstractC31158c abstractC31158c8 = abstractC31158c6;
        Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function17 = function14;
        Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function18 = function15;
        Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function19 = function16;
        InterfaceC3070c interfaceC3070c2 = interfaceC3070cM12802e;
        InterfaceC3323l interfaceC3323l2 = interfaceC3323lM14107e;
        float f16 = f15;
        int i27 = iM77897b;
        AbstractC31158c abstractC31158c9 = abstractC31158c5;
        Modifier modifier3 = modifier2;
        m34499a(obj, str, interfaceC29139e, modifier3, C8513l.m34601h(abstractC31158c5, abstractC31158c6, abstractC31158c7), C8513l.m34597d(function14, function15, function16), interfaceC3070c2, interfaceC3323l2, f16, c3186j03, i27, interfaceC3048aMo12172C, i25 | (i26 & 3670016) | (i26 & 29360128) | (i26 & 234881024) | (i26 & 1879048192), (i24 >> 12) & 14, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new C8486a(obj, str, interfaceC29139e, modifier3, abstractC31158c9, abstractC31158c8, abstractC31158c7, function17, function18, function19, interfaceC3070c2, interfaceC3323l2, f16, c3186j03, i27, i15, i16, i17));
    }

    /* renamed from: c */
    public static final void m34501c(@NotNull Modifier modifier, @NotNull AbstractC31158c abstractC31158c, String str, @NotNull InterfaceC3070c interfaceC3070c, @NotNull InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, InterfaceC3048a interfaceC3048a, int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(10290533);
        if (C3049b.m12463J()) {
            i15 = i14;
            C3049b.m12472S(10290533, i15, -1, "coil.compose.Content (AsyncImage.kt:154)");
        } else {
            i15 = i14;
        }
        Modifier modifierThen = C3080h.m12844b(m34503e(modifier, str)).then(new ContentPainterModifier(abstractC31158c, interfaceC3070c, interfaceC3323l, f14, c3186j0));
        AsyncImageKt$Content$1 asyncImageKt$Content$1 = new InterfaceC3321k0() { // from class: coil.compose.AsyncImageKt$Content$1
            @Override // androidx.compose.p019ui.layout.InterfaceC3321k0
            @NotNull
            /* renamed from: c */
            public final InterfaceC3324l0 mo6306c(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull List<? extends InterfaceC3318j0> list, long j14) {
                return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134729n(j14), C42753b.m134728m(j14), null, C8485a.f43208d, 4, null);
            }

            /* compiled from: AsyncImage.kt */
            @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
            /* renamed from: coil.compose.AsyncImageKt$Content$1$a */
            public static final class C8485a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

                /* renamed from: d */
                public static final C8485a f43208d = new C8485a();

                public C8485a() {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                    m34506a(aVar);
                    return Unit.f159932a;
                }

                /* renamed from: a */
                public final void m34506a(@NotNull AbstractC3298c1.a aVar) {
                }
            }
        };
        interfaceC3048aMo12172C.mo12197N(544976794);
        InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
        EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
        InterfaceC3450c3 interfaceC3450c3 = (InterfaceC3450c3) interfaceC3048aMo12172C.mo12231e(C3448c1.m14939t());
        Modifier modifierM12884g = C3093f.m12884g(interfaceC3048aMo12172C, modifierThen);
        InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
        Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
        interfaceC3048aMo12172C.mo12197N(1405779621);
        if (interfaceC3048aMo12172C.mo12178E() == null) {
            C53447i.m167447c();
        }
        interfaceC3048aMo12172C.mo12250n();
        if (interfaceC3048aMo12172C.getInserting()) {
            interfaceC3048aMo12172C.mo12213V(new C8488c(function0M14357a));
        } else {
            interfaceC3048aMo12172C.mo12241j();
        }
        InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
        C53451i3.m167457c(interfaceC3048aM167455a, asyncImageKt$Content$1, companion.m14361e());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion.m14359c());
        C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion.m14360d());
        C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3450c3, companion.m14364h());
        C53451i3.m167457c(interfaceC3048aM167455a, modifierM12884g, companion.m14362f());
        interfaceC3048aMo12172C.mo12244l();
        interfaceC3048aMo12172C.mo12221Z();
        interfaceC3048aMo12172C.mo12221Z();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new C8489d(modifier, abstractC31158c, str, interfaceC3070c, interfaceC3323l, f14, c3186j0, i15));
    }

    /* renamed from: e */
    public static final Modifier m34503e(Modifier modifier, String str) {
        return str != null ? C77028m.m241498f(modifier, false, new C8490e(str), 1, null) : modifier;
    }

    /* renamed from: f */
    public static final Size m34504f(long j14) {
        if (C42753b.m134731p(j14)) {
            return null;
        }
        return new Size(C42753b.m134723h(j14) ? C59708a.m186672a(C42753b.m134727l(j14)) : AbstractC59710c.b.f237215a, C42753b.m134722g(j14) ? C59708a.m186672a(C42753b.m134726k(j14)) : AbstractC59710c.b.f237215a);
    }

    @NotNull
    /* renamed from: g */
    public static final C57178i m34505g(@NotNull C57178i c57178i, @NotNull InterfaceC3323l interfaceC3323l, InterfaceC3048a interfaceC3048a, int i14) {
        InterfaceC59717j interfaceC59717jM186682a;
        interfaceC3048a.mo12197N(402368983);
        if (C3049b.m12463J()) {
            C3049b.m12472S(402368983, i14, -1, "coil.compose.updateRequest (AsyncImage.kt:181)");
        }
        if (c57178i.getDefined().getSizeResolver() == null) {
            if (Intrinsics.m123810e(interfaceC3323l, InterfaceC3323l.INSTANCE.m14109g())) {
                interfaceC59717jM186682a = C59718k.m186682a(Size.f237228d);
            } else {
                interfaceC3048a.mo12197N(-492369756);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new ConstraintsSizeResolver();
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12221Z();
                interfaceC59717jM186682a = (InterfaceC59717j) objMo12199O;
            }
            c57178i = C57178i.m178206R(c57178i, null, 1, null).m178277z(interfaceC59717jM186682a).m178252a();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12221Z();
        return c57178i;
    }
}
