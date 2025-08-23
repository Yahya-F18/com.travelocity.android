package wz1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c02.AbstractC7318s;
import ge.EgdsImageLinkCard;
import jo.DiscoveryClientSideAnalytics;
import ke.ClientSideAnalytics;
import ke.Image;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import zz1.DiscoveryCardsProperties;

/* compiled from: ImageLinkCard.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001as\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\n0\rH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001aM\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\b\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0000¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lge/s4;", "cardData", "Lzz1/w;", "cardsProperties", "", "pageIndex", "tabIndex", "Lkotlin/Function0;", "", "onImageLoaded", "onImageError", "Lkotlin/Function1;", "Lc02/s;", "interaction", "g", "(Landroidx/compose/ui/Modifier;Lge/s4;Lzz1/w;ILjava/lang/Integer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "m", "(Landroidx/compose/ui/Modifier;Lge/s4;Ljava/lang/Integer;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lke/l;", "Ljo/c3;", "p", "(Lke/l;)Ljo/c3;", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wz1.o1 */
/* loaded from: classes19.dex */
public final class C81191o1 {

    /* compiled from: ImageLinkCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wz1.o1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f335263d;

        /* renamed from: e */
        public final /* synthetic */ EgdsImageLinkCard f335264e;

        /* renamed from: f */
        public final /* synthetic */ Integer f335265f;

        /* renamed from: g */
        public final /* synthetic */ int f335266g;

        /* renamed from: h */
        public final /* synthetic */ Function0<Unit> f335267h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f335268i;

        public a(Modifier modifier, EgdsImageLinkCard egdsImageLinkCard, Integer num, int i14, Function0<Unit> function0, Function0<Unit> function02) {
            this.f335263d = modifier;
            this.f335264e = egdsImageLinkCard;
            this.f335265f = num;
            this.f335266g = i14;
            this.f335267h = function0;
            this.f335268i = function02;
        }

        /* renamed from: a */
        public final void m256706a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1999916180, i14, -1, "com.eg.shareduicomponents.discovery.attach.ImageLinkCard.<anonymous> (ImageLinkCard.kt:83)");
            }
            C81191o1.m256702m(this.f335263d, this.f335264e, this.f335265f, this.f335266g, this.f335267h, this.f335268i, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m256706a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0130  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01ee  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x021e  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x02c9  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x030d  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0124  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256696g(androidx.compose.p019ui.Modifier r33, @org.jetbrains.annotations.NotNull final ge.EgdsImageLinkCard r34, @org.jetbrains.annotations.NotNull final zz1.DiscoveryCardsProperties r35, int r36, java.lang.Integer r37, kotlin.jvm.functions.Function0<kotlin.Unit> r38, kotlin.jvm.functions.Function0<kotlin.Unit> r39, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super c02.AbstractC7318s, kotlin.Unit> r40, androidx.compose.runtime.InterfaceC3048a r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 796
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz1.C81191o1.m256696g(androidx.compose.ui.Modifier, ge.s4, zz1.w, int, java.lang.Integer, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m256697h() {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m256698i(Modifier modifier, EgdsImageLinkCard egdsImageLinkCard, DiscoveryCardsProperties discoveryCardsProperties, int i14, Integer num, Function0 function0, Function0 function02, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m256696g(modifier, egdsImageLinkCard, discoveryCardsProperties, i14, num, function0, function02, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m256699j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m256700k(Image image, Function1 function1, int i14) {
        ClientSideAnalytics clientSideAnalytics;
        Image.ThumbnailClickAnalytics thumbnailClickAnalytics = image.getThumbnailClickAnalytics();
        if (thumbnailClickAnalytics != null && (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) != null) {
            function1.invoke(new AbstractC7318s.l(m256705p(clientSideAnalytics), i14));
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m256701l(Function1 function1, UiLinkAction uiLinkAction) {
        function1.invoke(new AbstractC7318s.s(uiLinkAction));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0330  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256702m(final androidx.compose.p019ui.Modifier r37, final ge.EgdsImageLinkCard r38, final java.lang.Integer r39, int r40, final kotlin.jvm.functions.Function0<kotlin.Unit> r41, final kotlin.jvm.functions.Function0<kotlin.Unit> r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44) {
        /*
            Method dump skipped, instructions count: 926
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wz1.C81191o1.m256702m(androidx.compose.ui.Modifier, ge.s4, java.lang.Integer, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: n */
    public static final Unit m256703n(Modifier modifier, EgdsImageLinkCard egdsImageLinkCard, Integer num, int i14, Function0 function0, Function0 function02, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256702m(modifier, egdsImageLinkCard, num, i14, function0, function02, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: p */
    public static final DiscoveryClientSideAnalytics m256705p(@NotNull ClientSideAnalytics clientSideAnalytics) {
        Intrinsics.checkNotNullParameter(clientSideAnalytics, "<this>");
        return new DiscoveryClientSideAnalytics(clientSideAnalytics.getEventType(), clientSideAnalytics.getLinkName(), clientSideAnalytics.getReferrerId(), C41063f.m123527n(), C41063f.m123527n());
    }
}
