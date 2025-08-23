package coil.compose;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.bookings.launch.referral.landing.IdentifiersLandingPage;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Lambda;
import okio.Segment;
import p226f1.InterfaceC26244f;

/* compiled from: SingletonSubcomposeAsyncImage.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0098\u0002\u0010\u001e\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042!\b\u0002\u0010\u000b\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0002\b\n2!\b\u0002\u0010\r\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0002\b\n2!\b\u0002\u0010\u000f\u001a\u001b\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u0006¢\u0006\u0002\b\n2\u0016\b\u0002\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0016\b\u0002\u0010\u0012\u001a\u0010\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\t\u0018\u00010\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0019\u001a\u00020\u00182\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\b\b\u0002\u0010\u001d\u001a\u00020\u001cH\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006 "}, m122960d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function2;", "Lcoil/compose/k;", "Lcoil/compose/AsyncImagePainter$c$c;", "", "Lkotlin/ExtensionFunctionType;", IdentifiersLandingPage.TEST_TAG_LOADING, "Lcoil/compose/AsyncImagePainter$c$d;", "success", "Lcoil/compose/AsyncImagePainter$c$b;", "error", "Lkotlin/Function1;", "onLoading", "onSuccess", "onError", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/u0;", "filterQuality", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;III)V", "coil-compose-singleton_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.compose.i */
/* loaded from: classes12.dex */
public final class C8510i {

    /* compiled from: SingletonSubcomposeAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.i$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43337d;

        /* renamed from: e */
        public final /* synthetic */ String f43338e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f43339f;

        /* renamed from: g */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Loading, InterfaceC3048a, Integer, Unit> f43340g;

        /* renamed from: h */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Success, InterfaceC3048a, Integer, Unit> f43341h;

        /* renamed from: i */
        public final /* synthetic */ Function4<InterfaceC8512k, AsyncImagePainter.AbstractC8493c.Error, InterfaceC3048a, Integer, Unit> f43342i;

        /* renamed from: j */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Loading, Unit> f43343j;

        /* renamed from: k */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Success, Unit> f43344k;

        /* renamed from: l */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c.Error, Unit> f43345l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC3070c f43346m;

        /* renamed from: n */
        public final /* synthetic */ InterfaceC3323l f43347n;

        /* renamed from: o */
        public final /* synthetic */ float f43348o;

        /* renamed from: p */
        public final /* synthetic */ C3186j0 f43349p;

        /* renamed from: q */
        public final /* synthetic */ int f43350q;

        /* renamed from: r */
        public final /* synthetic */ int f43351r;

        /* renamed from: s */
        public final /* synthetic */ int f43352s;

        /* renamed from: t */
        public final /* synthetic */ int f43353t;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, String str, Modifier modifier, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15, int i16, int i17) {
            super(2);
            this.f43337d = obj;
            this.f43338e = str;
            this.f43339f = modifier;
            this.f43340g = function4;
            this.f43341h = function42;
            this.f43342i = function43;
            this.f43343j = function1;
            this.f43344k = function12;
            this.f43345l = function13;
            this.f43346m = interfaceC3070c;
            this.f43347n = interfaceC3323l;
            this.f43348o = f14;
            this.f43349p = c3186j0;
            this.f43350q = i14;
            this.f43351r = i15;
            this.f43352s = i16;
            this.f43353t = i17;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C8510i.m34587a(this.f43337d, this.f43338e, this.f43339f, this.f43340g, this.f43341h, this.f43342i, this.f43343j, this.f43344k, this.f43345l, this.f43346m, this.f43347n, this.f43348o, this.f43349p, this.f43350q, interfaceC3048a, C53512x1.m167679a(this.f43351r | 1), C53512x1.m167679a(this.f43352s), this.f43353t);
        }
    }

    /* renamed from: a */
    public static final void m34587a(Object obj, String str, Modifier modifier, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function4, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function42, Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function43, Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function1, Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function12, Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function13, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16, int i17) {
        int i18;
        int iM77897b;
        int i19;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1047090393);
        Modifier modifier2 = (i17 & 4) != 0 ? Modifier.INSTANCE : modifier;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Loading, ? super InterfaceC3048a, ? super Integer, Unit> function44 = (i17 & 8) != 0 ? null : function4;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Success, ? super InterfaceC3048a, ? super Integer, Unit> function45 = (i17 & 16) != 0 ? null : function42;
        Function4<? super InterfaceC8512k, ? super AsyncImagePainter.AbstractC8493c.Error, ? super InterfaceC3048a, ? super Integer, Unit> function46 = (i17 & 32) != 0 ? null : function43;
        Function1<? super AsyncImagePainter.AbstractC8493c.Loading, Unit> function14 = (i17 & 64) != 0 ? null : function1;
        Function1<? super AsyncImagePainter.AbstractC8493c.Success, Unit> function15 = (i17 & 128) != 0 ? null : function12;
        Function1<? super AsyncImagePainter.AbstractC8493c.Error, Unit> function16 = (i17 & 256) != 0 ? null : function13;
        InterfaceC3070c interfaceC3070cM12802e = (i17 & 512) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i17 & 1024) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i17 & 2048) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i17 & 4096) != 0 ? null : c3186j0;
        if ((i17 & Segment.SIZE) != 0) {
            i18 = i16;
            i19 = i18 & (-7169);
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
        } else {
            i18 = i16;
            iM77897b = i14;
            i19 = i18;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(1047090393, i15, i19, "coil.compose.SubcomposeAsyncImage (SingletonSubcomposeAsyncImage.kt:43)");
        }
        int i24 = i15 << 3;
        int i25 = (i15 & 112) | 520 | (i24 & 7168) | (i24 & 57344) | (458752 & i24) | (3670016 & i24) | (29360128 & i24) | (234881024 & i24) | (i24 & 1879048192);
        int i26 = i19 << 3;
        C8511j.m34588a(obj, str, C8505d.m34577c(C8506e.m34579a(), interfaceC3048aMo12172C, 6), modifier2, function44, function45, function46, function14, function15, function16, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, iM77897b, interfaceC3048aMo12172C, i25, ((i15 >> 27) & 14) | (i26 & 112) | (i26 & 896) | (i26 & 7168) | (i26 & 57344), 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(obj, str, modifier2, function44, function45, function46, function14, function15, function16, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, iM77897b, i15, i18, i17));
    }
}
