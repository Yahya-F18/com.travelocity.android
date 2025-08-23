package kotlin;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.List;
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
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p378kc.AffiliatesGenerateVideoUploadUrlSuccessResponse;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import p378kc.AffiliatesVideoUploadingScreenFragment;
import qq1.C62931l;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliateUploadVideoUploadingScreen.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aC\u0010\r\u001a\u00020\f2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0007¢\u0006\u0004\b\r\u0010\u000e\u001a!\u0010\u0011\u001a\u00020\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0017\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Landroid/graphics/Bitmap;", "thumbnail", "Landroid/net/Uri;", "selectedVideoUri", "", "fileName", "Lrj1/a;", "value", "Lkc/lw;", "successResponseFragment", "", "isOfTypeMov", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/Bitmap;Landroid/net/Uri;Ljava/lang/String;Lrj1/a;Lkc/lw;ZLandroidx/compose/runtime/a;I)V", "Lkc/sw;", "uploadingScreenFragment", "e", "(Lkc/sw;Lrj1/a;Landroidx/compose/runtime/a;I)V", "Lkc/kd;", "generateUrlSuccessResponse", "Ltz2/v;", "tracking", "g", "(Lkc/kd;Ltz2/v;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.r1 */
/* loaded from: classes18.dex */
public final class C65574r1 {
    /* renamed from: c */
    public static final void m205111c(final Bitmap bitmap, final Uri uri, @NotNull final String fileName, @NotNull final AffiliateUploadVideo value, @NotNull final AffiliatesVideoUploadSuccessResponseFragment successResponseFragment, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        Bitmap bitmap2;
        int i15;
        boolean z15;
        int i16;
        int i17;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1705472115);
        if ((i14 & 6) == 0) {
            bitmap2 = bitmap;
            i15 = (interfaceC3048aMo12172C.mo12203Q(bitmap2) ? 4 : 2) | i14;
        } else {
            bitmap2 = bitmap;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(fileName) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(value) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 131072 : 65536;
        } else {
            z15 = z14;
        }
        int i18 = i15;
        if ((74899 & i18) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1705472115, i18, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoUploadingScreen (AffiliateUploadVideoUploadingScreen.kt:40)");
            }
            AffiliatesVideoUploadingScreenFragment affiliatesVideoUploadingScreenFragment = successResponseFragment.getUploadingScreen().getAffiliatesVideoUploadingScreenFragment();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i19 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i19));
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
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
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, 0);
            C65507d0.m204873B0(bitmap2, value.getIsLoading(), z15, successResponseFragment, interfaceC3048aMo12172C, (i18 & 14) | ((i18 >> 9) & 896) | ((i18 >> 3) & 7168));
            interfaceC3048aMo12172C.mo12271u(192733615);
            if (uri == null) {
                i17 = 0;
                i16 = i19;
            } else {
                i16 = i19;
                i17 = 0;
                C18465v0.m46468a(fileName, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(c2044s.mo7548c(C3519q2.m15206a(companion, "uploadVideoVideoUri"), companion2.m12804g()), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i19), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, ((i18 >> 6) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48493w5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, i17);
            m205113e(affiliatesVideoUploadingScreenFragment, value, interfaceC3048aMo12172C, (i18 >> 6) & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65574r1.m205112d(bitmap, uri, fileName, value, successResponseFragment, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m205112d(Bitmap bitmap, Uri uri, String str, AffiliateUploadVideo affiliateUploadVideo, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205111c(bitmap, uri, str, affiliateUploadVideo, affiliatesVideoUploadSuccessResponseFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m205113e(final AffiliatesVideoUploadingScreenFragment affiliatesVideoUploadingScreenFragment, @NotNull final AffiliateUploadVideo value, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        List<AffiliatesVideoUploadingScreenFragment.Description> listM119341b;
        AffiliatesVideoUploadingScreenFragment.Description description;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliatesVideoUploadingScreenFragment.Heading heading;
        AffiliatesSpannableText affiliatesSpannableText2;
        List<AffiliatesSpannableText.InlineContent> listM119443b2;
        AffiliatesSpannableText.InlineContent inlineContent2;
        AffiliatesText affiliatesText2;
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(439324014);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesVideoUploadingScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(value) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(439324014, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.UploadingSection (AffiliateUploadVideoUploadingScreen.kt:67)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String text = null;
            String text2 = (affiliatesVideoUploadingScreenFragment == null || (heading = affiliatesVideoUploadingScreenFragment.getHeading()) == null || (affiliatesSpannableText2 = heading.getAffiliatesSpannableText()) == null || (listM119443b2 = affiliatesSpannableText2.m119443b()) == null || (inlineContent2 = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b2, 0)) == null || (affiliatesText2 = inlineContent2.getAffiliatesText()) == null) ? null : affiliatesText2.getText();
            if (text2 == null) {
                text2 = "";
            }
            if (affiliatesVideoUploadingScreenFragment != null && (listM119341b = affiliatesVideoUploadingScreenFragment.m119341b()) != null && (description = (AffiliatesVideoUploadingScreenFragment.Description) CollectionsKt.m123365x0(listM119341b, 0)) != null && (affiliatesSpannableText = description.getAffiliatesSpannableText()) != null && (listM119443b = affiliatesSpannableText.m119443b()) != null && (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) != null && (affiliatesText = inlineContent.getAffiliatesText()) != null) {
                text = affiliatesText.getText();
            }
            String str = text == null ? "" : text;
            C2008g c2008g = C2008g.f10113a;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2008g.f fVarM7434o = c2008g.m7434o(c18518c.m48128C5(interfaceC3048aMo12172C, i16));
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            String str2 = str;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            if (value.getGenerateVideoUploadUrlSuccessResponse() != null) {
                m205115g(value.getGenerateVideoUploadUrlSuccessResponse(), interfaceC74590vM234673a);
            }
            C62931l.m195906b(C1998d1.m7352o(C3519q2.m15206a(companion, "uploadVideoUploadingViewHeading"), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), new EgdsHeading(text2, um0.f202303j), null, null, C33519j.INSTANCE.m99525a(), interfaceC3048aMo12172C, 0, 12);
            C18465v0.m46468a(str2, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), c2044s.mo7548c(C3519q2.m15206a(companion, "uploadVideoUploadingViewText"), companion2.m12804g()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.q1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65574r1.m205114f(affiliatesVideoUploadingScreenFragment, value, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m205114f(AffiliatesVideoUploadingScreenFragment affiliatesVideoUploadingScreenFragment, AffiliateUploadVideo affiliateUploadVideo, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205113e(affiliatesVideoUploadingScreenFragment, affiliateUploadVideo, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m205115g(AffiliatesGenerateVideoUploadUrlSuccessResponse affiliatesGenerateVideoUploadUrlSuccessResponse, InterfaceC74590v interfaceC74590v) {
        AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;
        AffiliatesGenerateVideoUploadUrlSuccessResponse.ImpressionAnalytic impressionAnalytic = (AffiliatesGenerateVideoUploadUrlSuccessResponse.ImpressionAnalytic) CollectionsKt.firstOrNull(affiliatesGenerateVideoUploadUrlSuccessResponse.m118233a());
        if (impressionAnalytic == null || (affiliatesImpressionAnalyticEvent = impressionAnalytic.getAffiliatesImpressionAnalyticEvent()) == null) {
            return;
        }
        C75879b.m237784c(interfaceC74590v, affiliatesImpressionAnalyticEvent);
    }
}
