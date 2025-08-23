package vn1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.shareduicomponents.checkout.common.MessageModuleLinkClickEvent;
import java.util.List;
import jm1.C37256n;
import jm1.EnumC37216d;
import jm1.EnumC37260o0;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.af2;
import md0.sf2;
import md0.xx1;
import p740xh.MessageModuleData;
import tn1.C73781d;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import un1.C76095c;
import wb3.AbstractC79138a;
import wb3.EGDSBannerLink;

/* compiled from: MessageComponent.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a«\u0001\u0010\u0016\u001a\u00020\u00102\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2%\b\u0002\u0010\u0011\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f2%\b\u0002\u0010\u0012\u001a\u001f\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\f2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u009b\u0001\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2'\b\u0002\u0010\u0011\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2'\b\u0002\u0010\u0012\u001a!\u0012\u0015\u0012\u0013\u0018\u00010\u0004¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00100\f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Lxh/v;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "", "checkoutSessionId", "Ljm1/o0;", "origin", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lmd0/af2;", "notificationLocation", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "url", "", "onPrimaryLinkClick", "onSecondaryLinkClick", "Ljm1/d;", "signal", "reasonUrn", "g", "(Lxh/v;Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljm1/o0;Lmd0/xx1;Lmd0/af2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ljm1/d;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Ltz2/u;", "logger", "Lmd0/sf2;", "type", "Lwb3/a;", "l", "(Lxh/v;Ljava/lang/String;Lmd0/xx1;Lmd0/af2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Ltz2/v;Ltz2/u;Lmd0/sf2;)Lwb3/a;", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vn1.h0 */
/* loaded from: classes18.dex */
public final class C78091h0 {
    /* JADX WARN: Removed duplicated region for block: B:107:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0181  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:210:0x036b  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x045c  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x046f  */
    /* JADX WARN: Removed duplicated region for block: B:241:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0121  */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v6 */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m245352g(final p740xh.MessageModuleData r33, androidx.compose.p019ui.Modifier r34, @org.jetbrains.annotations.NotNull final java.lang.String r35, jm1.EnumC37260o0 r36, @org.jetbrains.annotations.NotNull final md0.xx1 r37, @org.jetbrains.annotations.NotNull final md0.af2 r38, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r39, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r40, jm1.EnumC37216d r41, java.lang.String r42, androidx.compose.runtime.InterfaceC3048a r43, final int r44, final int r45) {
        /*
            Method dump skipped, instructions count: 1156
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vn1.C78091h0.m245352g(xh.v, androidx.compose.ui.Modifier, java.lang.String, jm1.o0, md0.xx1, md0.af2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, jm1.d, java.lang.String, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m245353h(String str) {
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m245354i(MessageModuleData messageModuleData, Modifier modifier, String str, EnumC37260o0 enumC37260o0, xx1 xx1Var, af2 af2Var, Function1 function1, Function1 function12, EnumC37216d enumC37216d, String str2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m245352g(messageModuleData, modifier, str, enumC37260o0, xx1Var, af2Var, function1, function12, enumC37216d, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m245355j(String str) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m245356k(MessageModuleData messageModuleData, String str, InterfaceC74590v interfaceC74590v, EnumC37216d enumC37216d, EnumC37260o0 enumC37260o0, xx1 xx1Var, String str2) {
        C73781d.m232622c(messageModuleData, str, interfaceC74590v, enumC37216d, enumC37260o0, xx1Var, str2);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final AbstractC79138a m245357l(MessageModuleData messageModuleData, final String str, final xx1 xx1Var, final af2 af2Var, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final sf2 sf2Var) {
        MessageModuleData.Link link;
        MessageModuleData.Uri uri;
        Uri uri2;
        MessageModuleData.Link link2;
        MessageModuleData.Link link3;
        MessageModuleData.Uri uri3;
        Uri uri4;
        MessageModuleData.Link link4;
        List<MessageModuleData.Link> listM261902c = messageModuleData.m261902c();
        final String text = (listM261902c == null || (link4 = (MessageModuleData.Link) CollectionsKt.firstOrNull(listM261902c)) == null) ? null : link4.getText();
        List<MessageModuleData.Link> listM261902c2 = messageModuleData.m261902c();
        final String value = (listM261902c2 == null || (link3 = (MessageModuleData.Link) CollectionsKt.firstOrNull(listM261902c2)) == null || (uri3 = link3.getUri()) == null || (uri4 = uri3.getUri()) == null) ? null : uri4.getValue();
        List<MessageModuleData.Link> listM261902c3 = messageModuleData.m261902c();
        final String text2 = (listM261902c3 == null || (link2 = (MessageModuleData.Link) CollectionsKt.m123365x0(listM261902c3, 1)) == null) ? null : link2.getText();
        List<MessageModuleData.Link> listM261902c4 = messageModuleData.m261902c();
        final String value2 = (listM261902c4 == null || (link = (MessageModuleData.Link) CollectionsKt.m123365x0(listM261902c4, 1)) == null || (uri = link.getUri()) == null || (uri2 = uri.getUri()) == null) ? null : uri2.getValue();
        EGDSBannerLink eGDSBannerLink = (text == null || text.length() == 0 || value == null || value.length() == 0) ? null : new EGDSBannerLink(text, new Function0() { // from class: vn1.f0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78091h0.m245358m(text, str, interfaceC74590v, sf2Var, xx1Var, interfaceC74589u, value, function1);
            }
        });
        EGDSBannerLink eGDSBannerLink2 = (text2 == null || text2.length() == 0 || value2 == null || value2.length() == 0) ? null : new EGDSBannerLink(text2, new Function0() { // from class: vn1.g0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78091h0.m245359n(text2, str, interfaceC74590v, sf2Var, xx1Var, interfaceC74589u, af2Var, value2, function12);
            }
        });
        if (eGDSBannerLink != null && eGDSBannerLink2 != null) {
            return new AbstractC79138a.HorizontalLinks(eGDSBannerLink, eGDSBannerLink2);
        }
        if (eGDSBannerLink == null || eGDSBannerLink2 != null) {
            return null;
        }
        return new AbstractC79138a.Link(eGDSBannerLink);
    }

    /* renamed from: m */
    public static final Unit m245358m(String str, String str2, InterfaceC74590v interfaceC74590v, sf2 sf2Var, xx1 xx1Var, InterfaceC74589u interfaceC74589u, String str3, Function1 function1) {
        C73781d.m232623d(str, str2, interfaceC74590v, sf2Var, xx1Var);
        C37256n.f143137a.m111428d(interfaceC74589u, new MessageModuleLinkClickEvent(GrowthMobileProviderImpl.MESSAGE, C76095c.m238221b(null, false, null, null, 15, null), null, str2, xx1Var, str3, 4, null));
        function1.invoke(str3);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m245359n(String str, String str2, InterfaceC74590v interfaceC74590v, sf2 sf2Var, xx1 xx1Var, InterfaceC74589u interfaceC74589u, af2 af2Var, String str3, Function1 function1) {
        C73781d.m232623d(str, str2, interfaceC74590v, sf2Var, xx1Var);
        C37256n.f143137a.m111428d(interfaceC74589u, new MessageModuleLinkClickEvent(GrowthMobileProviderImpl.MESSAGE, C76095c.m238221b(af2Var.toString(), false, null, null, 14, null), null, str2, xx1Var, str3, 4, null));
        function1.invoke(str3);
        return Unit.f159932a;
    }
}
