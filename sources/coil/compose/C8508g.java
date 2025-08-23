package coil.compose;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3186j0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.AsyncImagePainter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import p226f1.InterfaceC26244f;

/* compiled from: SingletonAsyncImage.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0095\u0001\u0010\u0015\u001a\u00020\t2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u00062\u0016\b\u0002\u0010\n\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\t\u0018\u00010\u00062\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b\u0019¨\u0006\u0017"}, m122960d2 = {"", "model", "", "contentDescription", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lcoil/compose/AsyncImagePainter$c;", "transform", "", "onState", "Landroidx/compose/ui/c;", "alignment", "Landroidx/compose/ui/layout/l;", "contentScale", "", "alpha", "Landroidx/compose/ui/graphics/j0;", "colorFilter", "Landroidx/compose/ui/graphics/u0;", "filterQuality", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/c;Landroidx/compose/ui/layout/l;FLandroidx/compose/ui/graphics/j0;ILandroidx/compose/runtime/a;II)V", "coil-compose-singleton_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: coil.compose.g */
/* loaded from: classes12.dex */
public final class C8508g {

    /* compiled from: SingletonAsyncImage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: coil.compose.g$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Object f43325d;

        /* renamed from: e */
        public final /* synthetic */ String f43326e;

        /* renamed from: f */
        public final /* synthetic */ Modifier f43327f;

        /* renamed from: g */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, AsyncImagePainter.AbstractC8493c> f43328g;

        /* renamed from: h */
        public final /* synthetic */ Function1<AsyncImagePainter.AbstractC8493c, Unit> f43329h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC3070c f43330i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC3323l f43331j;

        /* renamed from: k */
        public final /* synthetic */ float f43332k;

        /* renamed from: l */
        public final /* synthetic */ C3186j0 f43333l;

        /* renamed from: m */
        public final /* synthetic */ int f43334m;

        /* renamed from: n */
        public final /* synthetic */ int f43335n;

        /* renamed from: o */
        public final /* synthetic */ int f43336o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Object obj, String str, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, int i15, int i16) {
            super(2);
            this.f43325d = obj;
            this.f43326e = str;
            this.f43327f = modifier;
            this.f43328g = function1;
            this.f43329h = function12;
            this.f43330i = interfaceC3070c;
            this.f43331j = interfaceC3323l;
            this.f43332k = f14;
            this.f43333l = c3186j0;
            this.f43334m = i14;
            this.f43335n = i15;
            this.f43336o = i16;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C8508g.m34585a(this.f43325d, this.f43326e, this.f43327f, this.f43328g, this.f43329h, this.f43330i, this.f43331j, this.f43332k, this.f43333l, this.f43334m, interfaceC3048a, C53512x1.m167679a(this.f43335n | 1), this.f43336o);
        }
    }

    /* renamed from: a */
    public static final void m34585a(Object obj, String str, Modifier modifier, Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1, Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function12, InterfaceC3070c interfaceC3070c, InterfaceC3323l interfaceC3323l, float f14, C3186j0 c3186j0, int i14, InterfaceC3048a interfaceC3048a, int i15, int i16) {
        int i17;
        Function1<? super AsyncImagePainter.AbstractC8493c, ? extends AsyncImagePainter.AbstractC8493c> function1M34538a;
        int i18;
        int iM77897b;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-941517612);
        Modifier modifier2 = (i16 & 4) != 0 ? Modifier.INSTANCE : modifier;
        if ((i16 & 8) != 0) {
            i17 = i15;
            function1M34538a = AsyncImagePainter.INSTANCE.m34538a();
            i18 = i17 & (-7169);
        } else {
            i17 = i15;
            function1M34538a = function1;
            i18 = i17;
        }
        Function1<? super AsyncImagePainter.AbstractC8493c, Unit> function13 = (i16 & 16) != 0 ? null : function12;
        InterfaceC3070c interfaceC3070cM12802e = (i16 & 32) != 0 ? InterfaceC3070c.INSTANCE.m12802e() : interfaceC3070c;
        InterfaceC3323l interfaceC3323lM14107e = (i16 & 64) != 0 ? InterfaceC3323l.INSTANCE.m14107e() : interfaceC3323l;
        float f15 = (i16 & 128) != 0 ? 1.0f : f14;
        C3186j0 c3186j02 = (i16 & 256) != 0 ? null : c3186j0;
        if ((i16 & 512) != 0) {
            i18 &= -1879048193;
            iM77897b = InterfaceC26244f.INSTANCE.m77897b();
        } else {
            iM77897b = i14;
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(-941517612, i18, -1, "coil.compose.AsyncImage (SingletonAsyncImage.kt:99)");
        }
        int i19 = i18 << 3;
        AsyncImageKt.m34499a(obj, str, C8505d.m34577c(C8506e.m34579a(), interfaceC3048aMo12172C, 6), modifier2, function1M34538a, function13, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, iM77897b, interfaceC3048aMo12172C, (i18 & 112) | 520 | (i19 & 7168) | (57344 & i19) | (458752 & i19) | (3670016 & i19) | (29360128 & i19) | (234881024 & i19) | (i19 & 1879048192), (i18 >> 27) & 14, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F == null) {
            return;
        }
        interfaceC53450i2Mo12181F.mo12535a(new a(obj, str, modifier2, function1M34538a, function13, interfaceC3070cM12802e, interfaceC3323lM14107e, f15, c3186j02, iM77897b, i17, i16));
    }
}
