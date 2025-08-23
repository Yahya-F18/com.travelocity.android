package sq1;

import android.content.res.Resources;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.composables.C18412c0;
import com.expediagroup.egds.tokens.C18515R;
import java.util.Locale;
import ke.ClientSideAnalytics;
import kf3.EnumC40412a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90405f;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import s72.C68042r;
import sq1.C69559g;
import tz2.InterfaceC74590v;
import uc3.AbstractC75457i;
import uc3.AbstractC75458j;
import uc3.EGDSListAttributes;
import xb3.AbstractC82436f;
import z20.AdTransparencyButton;

/* compiled from: FeaturedBadge.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\tH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lsq1/a;", "featuredBadgeData", "Landroidx/compose/ui/Modifier;", "modifier", "", "e", "(Lsq1/a;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lsq1/h;", "sheet", "Lkotlin/Function0;", "onClose", "i", "(Lsq1/h;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lz20/a;", "Lkf3/a;", "l", "(Lz20/a;)Lkf3/a;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sq1.g */
/* loaded from: classes18.dex */
public final class C69559g {

    /* compiled from: FeaturedBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: sq1.g$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f278802d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f278803e;

        /* renamed from: f */
        public final /* synthetic */ FeaturedBadgeData f278804f;

        /* renamed from: g */
        public final /* synthetic */ Modifier f278805g;

        /* renamed from: h */
        public final /* synthetic */ AdTransparencyButton f278806h;

        /* renamed from: i */
        public final /* synthetic */ String f278807i;

        /* renamed from: j */
        public final /* synthetic */ boolean f278808j;

        public a(InterfaceC53449i1<Boolean> interfaceC53449i1, InterfaceC74590v interfaceC74590v, FeaturedBadgeData featuredBadgeData, Modifier modifier, AdTransparencyButton adTransparencyButton, String str, boolean z14) {
            this.f278802d = interfaceC53449i1;
            this.f278803e = interfaceC74590v;
            this.f278804f = featuredBadgeData;
            this.f278805g = modifier;
            this.f278806h = adTransparencyButton;
            this.f278807i = str;
            this.f278808j = z14;
        }

        /* renamed from: h */
        public static final Unit m217250h(InterfaceC53449i1 interfaceC53449i1, InterfaceC74590v interfaceC74590v, FeaturedBadgeData featuredBadgeData) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            C68042r.m213549l(interfaceC74590v, featuredBadgeData.getClickAnalytics());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m217251g(InterfaceC3048a interfaceC3048a, int i14) {
            String id4;
            Icon icon;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1721514955, i14, -1, "com.eg.shareduicomponents.common.composable.featuredBadge.FeaturedBadge.<anonymous>.<anonymous> (FeaturedBadge.kt:40)");
            }
            interfaceC3048a.mo12271u(198397152);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f278802d) | interfaceC3048a.mo12203Q(this.f278803e) | interfaceC3048a.mo12203Q(this.f278804f);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f278802d;
            final InterfaceC74590v interfaceC74590v = this.f278803e;
            final FeaturedBadgeData featuredBadgeData = this.f278804f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: sq1.f
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C69559g.a.m217250h(interfaceC53449i1, interfaceC74590v, featuredBadgeData);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(this.f278805g, "FeaturedBadge");
            int i15 = C18515R.drawable.icon__info;
            AdTransparencyButton.Icon icon2 = this.f278806h.getIcon();
            if (icon2 == null || (icon = icon2.getIcon()) == null || (id4 = icon.getId()) == null) {
                id4 = "info";
            }
            C90405f.m80421n(function0, modifierM15206a, new AbstractC82436f.Trailing(i15, id4), this.f278807i, false, !this.f278808j, null, C69559g.m217248l(this.f278804f.getAdTransparencyButton()), interfaceC3048a, 0, 80);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m217251g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FeaturedBadge.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sq1.g$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ FeaturedBadgeSheetData f278809d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f278810e;

        public b(FeaturedBadgeSheetData featuredBadgeSheetData, Modifier modifier) {
            this.f278809d = featuredBadgeSheetData;
            this.f278810e = modifier;
        }

        /* renamed from: a */
        public final void m217252a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1138278557, i14, -1, "com.eg.shareduicomponents.common.composable.featuredBadge.FeaturedBadgeFullSheet.<anonymous> (FeaturedBadge.kt:87)");
            }
            AbstractC75458j content = this.f278809d.getContent();
            if (content != null) {
                C18412c0.m45797c(new EGDSListAttributes(new AbstractC75457i.List2(false, 1, null), content), C3519q2.m15206a(this.f278810e, "FeaturedBadgeFullSheetContent"), interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m217252a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:61:? A[RETURN, SYNTHETIC] */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217241e(@org.jetbrains.annotations.NotNull sq1.FeaturedBadgeData r18, androidx.compose.p019ui.Modifier r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq1.C69559g.m217241e(sq1.a, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final InterfaceC53449i1 m217242f() {
        return C53513x2.m167685f(Boolean.FALSE, null, 2, null);
    }

    /* renamed from: g */
    public static final Unit m217243g(InterfaceC53449i1 interfaceC53449i1, FeaturedBadgeData featuredBadgeData, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(Boolean.FALSE);
        ClientSideAnalytics closeAnalytics = featuredBadgeData.getSheetData().getCloseAnalytics();
        if (closeAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, closeAnalytics);
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m217244h(FeaturedBadgeData featuredBadgeData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217241e(featuredBadgeData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m217245i(@org.jetbrains.annotations.NotNull final sq1.FeaturedBadgeSheetData r17, androidx.compose.p019ui.Modifier r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) {
        /*
            Method dump skipped, instructions count: 246
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sq1.C69559g.m217245i(sq1.h, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m217246j(FeaturedBadgeSheetData featuredBadgeSheetData, Modifier modifier, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m217245i(featuredBadgeSheetData, modifier, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final EnumC40412a m217248l(AdTransparencyButton adTransparencyButton) {
        String lowerCase;
        String size = adTransparencyButton.getSize();
        if (size != null) {
            lowerCase = size.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return Intrinsics.m123810e(lowerCase, "large") ? EnumC40412a.f157233o : EnumC40412a.f157232n;
    }
}
