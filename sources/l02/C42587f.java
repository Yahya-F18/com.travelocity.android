package l02;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.UUID;
import jo.DiscoveryCard;
import jo.DiscoveryClientSideAnalytics;
import jo.DiscoveryUILinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;

/* compiled from: DiscoveryCardMedia.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u008e\u0001\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2#\b\u0002\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\t¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\f0\u000f2\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\f\u0010\u0019\u001a\u00020\u00188\nX\u008a\u0084\u0002"}, m122960d2 = {"Ljo/b2;", "cardData", "Lqc3/f;", "imageCorner", "Landroidx/compose/ui/Modifier;", "modifier", "imageModifier", "Lqc3/a;", "defaultAspectRatio", "", "pageIndex", "Lkotlin/Function0;", "", "onImageLoaded", "onImageError", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onImageShown", "", "shouldFocusIndividualComponents", "e", "(Ljo/b2;Lqc3/f;Landroidx/compose/ui/Modifier;Landroidx/compose/ui/Modifier;Lqc3/a;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "", "uniqueKey", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l02.f */
/* loaded from: classes19.dex */
public final class C42587f {
    /* JADX WARN: Removed duplicated region for block: B:108:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01bc  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01f1  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x027b  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0360  */
    /* JADX WARN: Removed duplicated region for block: B:202:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134182e(@org.jetbrains.annotations.NotNull final jo.DiscoveryCard r29, @org.jetbrains.annotations.NotNull final qc3.EGDSImageRoundCorner r30, androidx.compose.p019ui.Modifier r31, androidx.compose.p019ui.Modifier r32, @org.jetbrains.annotations.NotNull final qc3.EnumC62199a r33, final int r34, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r35, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r36, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r37, boolean r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) {
        /*
            Method dump skipped, instructions count: 886
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l02.C42587f.m134182e(jo.b2, qc3.f, androidx.compose.ui.Modifier, androidx.compose.ui.Modifier, qc3.a, int, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m134183f(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m134184g(DiscoveryCard discoveryCard, EGDSImageRoundCorner eGDSImageRoundCorner, Modifier modifier, Modifier modifier2, EnumC62199a enumC62199a, int i14, Function0 function0, Function0 function02, Function1 function1, boolean z14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134182e(discoveryCard, eGDSImageRoundCorner, modifier, modifier2, enumC62199a, i14, function0, function02, function1, z14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final String m134185h(DiscoveryCard discoveryCard) {
        DiscoveryCard.CardAction cardAction;
        DiscoveryUILinkAction discoveryUILinkAction;
        DiscoveryUILinkAction.Analytics analytics;
        DiscoveryClientSideAnalytics discoveryClientSideAnalytics;
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard = discoveryCard.getOnGenericDiscoveryCard();
        String referrerId = null;
        String id4 = onGenericDiscoveryCard != null ? onGenericDiscoveryCard.getId() : null;
        if (id4 == null || id4.length() == 0) {
            id4 = null;
        }
        if (id4 != null) {
            return id4;
        }
        DiscoveryCard.OnGenericDiscoveryCard onGenericDiscoveryCard2 = discoveryCard.getOnGenericDiscoveryCard();
        if (onGenericDiscoveryCard2 != null && (cardAction = onGenericDiscoveryCard2.getCardAction()) != null && (discoveryUILinkAction = cardAction.getDiscoveryUILinkAction()) != null && (analytics = discoveryUILinkAction.getAnalytics()) != null && (discoveryClientSideAnalytics = analytics.getDiscoveryClientSideAnalytics()) != null) {
            referrerId = discoveryClientSideAnalytics.getReferrerId();
        }
        if (referrerId != null) {
            return referrerId;
        }
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: i */
    public static final String m134186i(InterfaceC53426d3<String> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: j */
    public static final Unit m134187j(Function1 function1) {
        function1.invoke(0);
        return Unit.f159932a;
    }
}
