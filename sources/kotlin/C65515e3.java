package kotlin;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import ke.UiBanner;
import kotlin.C36792h1;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.um0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p378kc.AffiliateButton;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesInlineLink;
import p378kc.AffiliatesNavigateAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesSubmitVideoSuccessResponse;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import p396l2.C42759h;
import pc3.EnumC59867a;
import qq1.C62931l;
import rz2.C66903q;
import s72.C68036l;
import tc3.AbstractC72106j;
import tc3.EnumC72099c;
import tc3.EnumC72105i;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliatesUploadVideoSuccessScreen.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a\u0017\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0015\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lkc/mr;", "submitVideoSuccessResponse", "Landroid/graphics/Bitmap;", "thumbnail", "", "fileName", "", "isOfTypeMov", "Lkc/lw;", "successResponseFragment", "Lkotlin/Function0;", "", "onContinue", PhoneLaunchActivity.TAG, "(Lkc/mr;Landroid/graphics/Bitmap;Ljava/lang/String;ZLkc/lw;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/mh;", "link", "k", "(Lkc/mh;Landroidx/compose/runtime/a;I)V", "Lke/h3;", "uiBanner", "i", "(Lke/h3;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.e3 */
/* loaded from: classes18.dex */
public final class C65515e3 {
    /* renamed from: f */
    public static final void m204973f(@NotNull final AffiliatesSubmitVideoSuccessResponse submitVideoSuccessResponse, final Bitmap bitmap, @NotNull final String fileName, final boolean z14, final AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, @NotNull final Function0<Unit> onContinue, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z15;
        AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment2;
        AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;
        AffiliatesText affiliatesText;
        Intrinsics.checkNotNullParameter(submitVideoSuccessResponse, "submitVideoSuccessResponse");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(onContinue, "onContinue");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1895278354);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(submitVideoSuccessResponse) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(bitmap) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(fileName) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 2048 : 1024;
        } else {
            z15 = z14;
        }
        if ((i14 & 24576) == 0) {
            affiliatesVideoUploadSuccessResponseFragment2 = affiliatesVideoUploadSuccessResponseFragment;
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadSuccessResponseFragment2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            affiliatesVideoUploadSuccessResponseFragment2 = affiliatesVideoUploadSuccessResponseFragment;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onContinue) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1895278354, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoSuccessScreen (AffiliatesUploadVideoSuccessScreen.kt:65)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliatesSpannableText.InlineContent inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(submitVideoSuccessResponse.getHeading().getAffiliatesSpannableText().m119443b(), 0);
            String text = (inlineContent == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            if (text == null) {
                text = "";
            }
            String primary = submitVideoSuccessResponse.getContinueButton().getAffiliateButton().getButton().getEgdsButton().getPrimary();
            final AffiliateButton affiliateButton = submitVideoSuccessResponse.getContinueButton().getAffiliateButton();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7569d(C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), 0.0f, 1, null), "uploadVideoSuccessScreen");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = i16 >> 3;
            C65507d0.m204873B0(bitmap, false, z15, affiliatesVideoUploadSuccessResponseFragment2, interfaceC3048aMo12172C, (i18 & 7168) | (i18 & 14) | 48 | (i18 & 896));
            C18465v0.m46468a(fileName, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(c2044s.mo7548c(companion, companion2.m12804g()), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            C62931l.m195906b(C1998d1.m7352o(companion, 0.0f, c18518c.m48493w5(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null), new EgdsHeading(text, um0.f202303j), null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, 0, 12);
            m204976i(submitVideoSuccessResponse.getVideoStatus().getUiBanner(), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C1998d1.m7348k(companion, C42759h.m134762p(c18518c.m48493w5(interfaceC3048aMo12172C, i17) + c18518c.m48485v5(interfaceC3048aMo12172C, i17))), interfaceC3048aMo12172C, 0);
            Modifier modifierM7573h = C2043r1.m7573h(c2044s.mo7548c(companion, companion2.m12804g()), 0.0f, 1, null);
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), AbstractC82436f.d.f340245d, primary, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-756292554);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliateButton) | ((458752 & i16) == 131072) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.z2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65515e3.m204974g(onContinue, affiliateButton, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7573h, null, interfaceC3048aMo12172C, 0, 8);
            m204978k(submitVideoSuccessResponse.getViewVideosLink().getAffiliatesInlineLink(), interfaceC3048aMo12172C, 0);
            AffiliatesSubmitVideoSuccessResponse.ImpressionAnalytic impressionAnalytic = (AffiliatesSubmitVideoSuccessResponse.ImpressionAnalytic) CollectionsKt.firstOrNull(submitVideoSuccessResponse.m118517c());
            if (impressionAnalytic != null && (affiliatesImpressionAnalyticEvent = impressionAnalytic.getAffiliatesImpressionAnalyticEvent()) != null) {
                C75879b.m237796f(interfaceC74590vM234673a, affiliatesImpressionAnalyticEvent);
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.a3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65515e3.m204975h(submitVideoSuccessResponse, bitmap, fileName, z14, affiliatesVideoUploadSuccessResponseFragment, onContinue, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m204974g(Function0 function0, AffiliateButton affiliateButton, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        AffiliatesNavigateAction affiliatesNavigateAction = affiliateButton.getAction().getAffiliatesButtonAction().getAffiliatesNavigateAction();
        if (affiliatesNavigateAction != null) {
            C75879b.m237788d(interfaceC74590v, affiliatesNavigateAction, "Affiliate Video Upload");
        }
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m204975h(AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, Bitmap bitmap, String str, boolean z14, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204973f(affiliatesSubmitVideoSuccessResponse, bitmap, str, z14, affiliatesVideoUploadSuccessResponseFragment, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m204976i(final UiBanner uiBanner, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        long jM47544f;
        Modifier.Companion companion;
        Icon icon;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1192525193);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(uiBanner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1192525193, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.VideoStatus (AffiliatesUploadVideoSuccessScreen.kt:157)");
            }
            UiBanner.Icon icon2 = uiBanner.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(-72029918);
                jM47544f = C18516a.f60310a.m47657j5(interfaceC3048aMo12172C, C18516a.f60311b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-72028993);
                jM47544f = C18516a.f60310a.m47544f(interfaceC3048aMo12172C, C18516a.f60311b);
            }
            interfaceC3048aMo12172C.mo12262r();
            long j14 = jM47544f;
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1882e.m6778d(C3080h.m12843a(C2043r1.m7573h(C1998d1.m7352o(companion2, 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0.0f, 1, null), C2329e.m8720d(c18518c.m48112A5(interfaceC3048aMo12172C, i16))), j14, null, 2, null), "uploadVideoStatus");
            InterfaceC3070c.Companion companion3 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion3.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7348k = C1998d1.m7348k(companion2, c18518c.m48120B5(interfaceC3048aMo12172C, i16));
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion3.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            Function0<InterfaceC3377c> function0M14357a2 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, companion2);
            Function0<InterfaceC3377c> function0M14357a3 = companion4.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion4.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Context applicationContext = ((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            C18470y.m46500a(C68036l.m213517a(applicationContext, C36792h1.m110213u(token, interfaceC3048aMo12172C, 0)), EnumC59867a.f237975f, null, null, Integer.valueOf(EnumC52075c.f208142m.getColor()), interfaceC3048aMo12172C, 48, 12);
            String heading = uiBanner.getHeading();
            interfaceC3048aMo12172C.mo12271u(266660319);
            if (heading == null) {
                companion = companion2;
            } else {
                companion = companion2;
                C62931l.m195906b(C1998d1.m7352o(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 0.0f, 14, null), new EgdsHeading(heading, um0.f202305l), null, null, 0, interfaceC3048aMo12172C, 0, 28);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            C18465v0.m46468a(uiBanner.getMessage(), new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(companion, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.d3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65515e3.m204977j(uiBanner, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m204977j(UiBanner uiBanner, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204976i(uiBanner, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m204978k(final AffiliatesInlineLink affiliatesInlineLink, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-470549596);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesInlineLink) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-470549596, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ViewVideosLink (AffiliatesUploadVideoSuccessScreen.kt:126)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), "uploadVideoViewVideoLink");
            AbstractC72106j.d dVar = new AbstractC72106j.d(affiliatesInlineLink.getText(), EnumC72105i.f289077h, false, true, C18515R.drawable.icon__open_in_new, null, EnumC72099c.f289051e, 36, null);
            interfaceC3048aMo12172C.mo12271u(-762881890);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(affiliatesInlineLink) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.b3
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65515e3.m204980m(affiliatesInlineLink, context, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(dVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.d.f289106l, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.c3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65515e3.m204979l(affiliatesInlineLink, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m204979l(AffiliatesInlineLink affiliatesInlineLink, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204978k(affiliatesInlineLink, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m204980m(AffiliatesInlineLink affiliatesInlineLink, Context context, InterfaceC74590v interfaceC74590v) {
        AffiliatesNavigateAction affiliatesNavigateAction = affiliatesInlineLink.getAction().getAffiliatesNavigateAction();
        String destination = affiliatesNavigateAction != null ? affiliatesNavigateAction.getDestination() : null;
        if (destination != null) {
            context.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(destination)));
        }
        AffiliatesNavigateAction affiliatesNavigateAction2 = affiliatesInlineLink.getAction().getAffiliatesNavigateAction();
        if (affiliatesNavigateAction2 != null) {
            C75879b.m237710E(interfaceC74590v, affiliatesNavigateAction2, "Affiliate Video Upload");
        }
        return Unit.f159932a;
    }
}
