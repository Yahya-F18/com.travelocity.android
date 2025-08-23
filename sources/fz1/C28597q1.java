package fz1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.InterfaceC3048a;
import ez1.DestinationWishList;
import ez1.WishListButton;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import p183dn.DestinationRecommendationAnalytics;
import p183dn.WishlistToast;
import p396l2.C42769r;
import tz2.InterfaceC74590v;

/* compiled from: WishlistDestinationEntryPoint.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a¸\u0001\u0010\u0014\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\u0016\b\u0002\u0010\u000b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u00062#\b\u0002\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\b0\u00062\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0016\b\u0002\u0010\u0013\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\b0\u0006H\u0007¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lez1/b;", "data", "Lly1/f0;", "externalAnalyticsData", "Lkotlin/Function1;", "", "", "onClickAddDestination", "onClickCard", "onClickSeeAll", "Ldn/g9;", "Lkotlin/ParameterName;", "name", "wishlistToast", "onDeleteDestination", "Lkotlin/Function0;", "onLoadingMutation", "deletedPlaceId", "i", "(Landroidx/compose/ui/Modifier;Lez1/b;Lly1/f0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz1.q1 */
/* loaded from: classes18.dex */
public final class C28597q1 {
    /* JADX WARN: Removed duplicated region for block: B:101:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0298  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x02f2  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0331  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x0374  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0379  */
    /* JADX WARN: Removed duplicated region for block: B:173:0x037c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x03f7  */
    /* JADX WARN: Removed duplicated region for block: B:185:0x03fc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0405  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x0476  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:216:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0121  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m85186i(androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final ez1.DestinationWishList r30, final ly1.ExternalDestinationAnalyticsData r31, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r34, kotlin.jvm.functions.Function1<? super p183dn.WishlistToast, kotlin.Unit> r35, kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 1177
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fz1.C28597q1.m85186i(androidx.compose.ui.Modifier, ez1.b, ly1.f0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m85187j(String str) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m85188k(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53434f1.setIntValue(C42769r.m134845f(it.mo14052b()));
        interfaceC53434f12.setIntValue(C42769r.m134846g(it.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m85189l(DestinationWishList destinationWishList, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        DestinationRecommendationAnalytics analytics = destinationWishList.getAnalytics();
        if (analytics != null) {
            C45622e0.m143640A1(interfaceC74590v, analytics, externalDestinationAnalyticsData);
        }
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m85190m(WishListButton wishListButton, Function1 function1, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        DestinationRecommendationAnalytics deeplinkAnalytics = wishListButton.getDeeplinkAnalytics();
        if (deeplinkAnalytics != null) {
            C45622e0.m143640A1(interfaceC74590v, deeplinkAnalytics, externalDestinationAnalyticsData);
        }
        function1.invoke(wishListButton.getDeeplinkAction());
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m85191n(Modifier modifier, DestinationWishList destinationWishList, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, Function1 function12, Function1 function13, Function1 function14, Function0 function0, Function1 function15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m85186i(modifier, destinationWishList, externalDestinationAnalyticsData, function1, function12, function13, function14, function0, function15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m85192o(WishlistToast it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m85193p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m85194q(String str) {
        return Unit.f159932a;
    }
}
