package im1;

import android.content.Context;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2711a4;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3323l;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import coil.compose.C8501a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import db3.C21585p;
import kotlin.AbstractC53500u1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p307i2.C33529t;
import p469o9.C57178i;
import p509p9.EnumC59715h;
import p607t1.C71327f;
import p659v1.C77024i;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.TextStyle;
import ta2.C72049a;
import va2.C77515b;
import va2.C77517d;
import va2.EnumC77514a;

/* compiled from: MerchandisingTile.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aG\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001ae\u0010\u0012\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a)\u0010\u0014\u001a\u00020\u00032\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u0010H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00170\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"Lim1/c;", "tile", "Lkotlin/Function0;", "", "onClick", "Landroidx/compose/ui/Modifier;", "modifier", "", "imagePlaceHolder", "imageFallback", "i", "(Lim1/c;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Ljava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", "", "title", "tagline", "imageUrl", "", "isHero", "j", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZLjava/lang/Integer;Ljava/lang/Integer;Landroidx/compose/runtime/a;II)V", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;ZLandroidx/compose/runtime/a;I)V", "Ln0/u1;", "Lim1/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "LocalMerchTileStyle", "incentives_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: im1.j */
/* loaded from: classes18.dex */
public final class C34934j {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<MerchandisingTilesStyle> f133147a = C53482q.m167588d(null, new Function0() { // from class: im1.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return C34934j.m104447h();
        }
    }, 1, null);

    /* compiled from: MerchandisingTile.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: im1.j$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f133148d;

        /* renamed from: e */
        public final /* synthetic */ String f133149e;

        /* renamed from: f */
        public final /* synthetic */ String f133150f;

        /* renamed from: g */
        public final /* synthetic */ boolean f133151g;

        /* renamed from: h */
        public final /* synthetic */ Integer f133152h;

        /* renamed from: i */
        public final /* synthetic */ Integer f133153i;

        public a(String str, String str2, String str3, boolean z14, Integer num, Integer num2) {
            this.f133148d = str;
            this.f133149e = str2;
            this.f133150f = str3;
            this.f133151g = z14;
            this.f133152h = num;
            this.f133153i = num2;
        }

        /* renamed from: a */
        public final void m104454a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1161358630, i14, -1, "com.eg.shareduicomponents.campaigns.recommendations.merchtile.MerchandisingTile.<anonymous> (MerchandisingTile.kt:305)");
            }
            C57178i.a aVar = new C57178i.a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            String str = this.f133148d;
            if (str == null) {
                str = "";
            }
            C57178i.a aVarM178255d = aVar.m178255d(str);
            Integer num = this.f133152h;
            Integer num2 = this.f133153i;
            if (num != null) {
                aVarM178255d.m178264m(num.intValue());
            }
            if (num2 != null) {
                aVarM178255d.m178260i(num2.intValue());
            }
            aVarM178255d.m178273v(EnumC59715h.FILL);
            aVarM178255d.m178254c(true);
            C57178i c57178iM178252a = aVarM178255d.m178252a();
            InterfaceC29139e interfaceC29139eM86713a = (InterfaceC29139e) interfaceC3048a.mo12231e(C21585p.m63429j());
            interfaceC3048a.mo12271u(-290255663);
            if (interfaceC29139eM86713a == null) {
                interfaceC29139eM86713a = C29135a.m86713a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()));
            }
            interfaceC3048a.mo12262r();
            ImageKt.m6659a(C8501a.m34558d(c57178iM178252a, interfaceC29139eM86713a, null, null, null, 0, interfaceC3048a, 0, 60), null, C77517d.m243247d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), C72049a.m224845b(AbstractC3154b0.INSTANCE, C77517d.m243245b(interfaceC3048a, 0)), 0.0f, 0, 6, null), null, InterfaceC3323l.INSTANCE.m14103a(), 0.0f, null, interfaceC3048a, 24624, 104);
            C34934j.m104445f(this.f133149e, this.f133150f, this.f133151g, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m104454a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: f */
    public static final void m104445f(final String str, String str2, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        final String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(400464427);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str3 = str2;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(400464427, i15, -1, "com.eg.shareduicomponents.campaigns.recommendations.merchtile.CampaignText (MerchandisingTile.kt:333)");
            }
            int i16 = z14 ? C18515R.dimen.spacing__6x : C18515R.dimen.scrim__bottom__spacing_inner_horiz;
            int i17 = z14 ? C18515R.dimen.spacing__6x : C18515R.dimen.scrim__bottom__spacing_inner_bottom;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7351n = C1998d1.m7351n(companion, C71327f.m223050a(i16, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.scrim__bottom__spacing_inner_top, interfaceC3048aMo12172C, 0), C71327f.m223050a(i16, interfaceC3048aMo12172C, 0), C71327f.m223050a(i17, interfaceC3048aMo12172C, 0));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7420a(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7351n);
            InterfaceC3377c.Companion aVar = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = aVar.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, aVar.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, aVar.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = aVar.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, aVar.m14362f());
            C2044s c2044s = C2044s.f10280a;
            TextStyle textStyleM243243b = C77515b.m243243b(z14 ? EnumC77514a.f316048f : EnumC77514a.f316049g, interfaceC3048aMo12172C, 0);
            C33529t.Companion companion2 = C33529t.INSTANCE;
            int i18 = i15;
            C2711a4.m10603b(str, null, 0L, 0L, null, null, null, 0L, null, null, 0L, companion2.m99604b(), false, 0, 0, null, textStyleM243243b, interfaceC3048aMo12172C, i15 & 14, 48, 63486);
            interfaceC3048aMo12172C.mo12271u(1275949415);
            if (str2 == null || StringsKt.m130339n0(str2)) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str3 = str2;
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                str3 = str2;
                C2711a4.m10603b(str3, C1998d1.m7352o(companion, 0.0f, C71327f.m223050a(C18515R.dimen.spacing__1x, interfaceC3048aMo12172C, 0), 0.0f, 0.0f, 13, null), 0L, 0L, null, null, null, 0L, null, null, 0L, companion2.m99604b(), false, 0, 0, null, C77515b.m243243b(EnumC77514a.f316050h, interfaceC3048aMo12172C, 6), interfaceC3048a2, (i18 >> 3) & 14, 48, 63484);
            }
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: im1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34934j.m104446g(str, str3, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m104446g(String str, String str2, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m104445f(str, str2, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final MerchandisingTilesStyle m104447h() {
        return MerchandisingTilesStyle.INSTANCE.m104455a();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104448i(@org.jetbrains.annotations.NotNull final im1.MerchTileVO r14, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r15, androidx.compose.p019ui.Modifier r16, java.lang.Integer r17, java.lang.Integer r18, androidx.compose.runtime.InterfaceC3048a r19, final int r20, final int r21) {
        /*
            Method dump skipped, instructions count: 264
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im1.C34934j.m104448i(im1.c, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, java.lang.Integer, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0175  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:120:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0111  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m104449j(final java.lang.String r23, final java.lang.String r24, final java.lang.String r25, final kotlin.jvm.functions.Function0<kotlin.Unit> r26, androidx.compose.p019ui.Modifier r27, boolean r28, java.lang.Integer r29, java.lang.Integer r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 461
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: im1.C34934j.m104449j(java.lang.String, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, java.lang.Integer, java.lang.Integer, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m104450k(MerchTileVO merchTileVO, Function0 function0, Modifier modifier, Integer num, Integer num2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104448i(merchTileVO, function0, modifier, num, num2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m104451l(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241445a());
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m104452m(String str, String str2, String str3, Function0 function0, Modifier modifier, boolean z14, Integer num, Integer num2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m104449j(str, str2, str3, function0, modifier, z14, num, num2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
