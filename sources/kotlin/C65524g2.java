package kotlin;

import android.content.Context;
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
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p163d.C21024h;
import p378kc.AffiliatesFileFormatValidation;
import p378kc.AffiliatesFileSizeValidation;
import p378kc.AffiliatesMultiValidationFailureErrorFragment;
import p378kc.AffiliatesVideoAspectRatioValidation;
import p378kc.AffiliatesVideoContentGuidelinesFragment;
import p378kc.AffiliatesVideoDimensionsValidation;
import p378kc.AffiliatesVideoLengthValidation;
import p378kc.AffiliatesVideoUploadHomeScreenFragment;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliatesUploadVideoHomeScreen.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001am\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0000\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010\r\u001a\u0004\u0018\u00010\f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00000\u00022\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a)\u0010\u001a\u001a\u00020\u000f2\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001a\u0010\u001b\u001a)\u0010\u001e\u001a\u00020\u000f2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\u001e\u0010\u001f\u001a)\u0010\"\u001a\u00020\u000f2\u0006\u0010!\u001a\u00020 2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b\"\u0010#\u001a)\u0010&\u001a\u00020\u000f2\u0006\u0010%\u001a\u00020$2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b&\u0010'\u001a)\u0010*\u001a\u00020\u000f2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b*\u0010+\u001a)\u0010.\u001a\u00020\u000f2\u0006\u0010-\u001a\u00020,2\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u0013\u001a\u0004\u0018\u00010\u0000H\u0002¢\u0006\u0004\b.\u0010/¨\u00060"}, m122960d2 = {"", "heading", "", "validationErrors", "Ld/h;", "Landroid/net/Uri;", "galleryLauncher", "Lkc/yv;", "homeScreenFragment", "Landroid/content/Context;", "context", "selectedVideoUri", "", "validationFailureFragment", "Lkotlin/Function0;", "", "resetValidationErrors", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ld/h;Lkc/yv;Landroid/content/Context;Landroid/net/Uri;Ljava/lang/Object;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "videoType", "e", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/Object;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "Lkc/yv$e;", "fragment", "Ltz2/v;", "tracking", "i", "(Lkc/yv$e;Ltz2/v;Ljava/lang/String;)V", "Lkc/sc;", "affiliatesFileSizeValidation", "h", "(Lkc/sc;Ltz2/v;Ljava/lang/String;)V", "Lkc/oc;", "affiliateFileFormatValidation", "g", "(Lkc/oc;Ltz2/v;Ljava/lang/String;)V", "Lkc/mv;", "affiliatesVideoLengthValidation", "l", "(Lkc/mv;Ltz2/v;Ljava/lang/String;)V", "Lkc/hv;", "affiliateVideoDimensionsValidation", "k", "(Lkc/hv;Ltz2/v;Ljava/lang/String;)V", "Lkc/zu;", "videoAspectRatioValidation", "j", "(Lkc/zu;Ltz2/v;Ljava/lang/String;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.g2 */
/* loaded from: classes18.dex */
public final class C65524g2 {
    /* renamed from: c */
    public static final void m204998c(@NotNull final String heading, @NotNull final List<String> validationErrors, @NotNull final C21024h<String, Uri> galleryLauncher, @NotNull final AffiliatesVideoUploadHomeScreenFragment homeScreenFragment, @NotNull final Context context, final Uri uri, final Object obj, @NotNull final Function0<Unit> resetValidationErrors, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj2;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
        Intrinsics.checkNotNullParameter(galleryLauncher, "galleryLauncher");
        Intrinsics.checkNotNullParameter(homeScreenFragment, "homeScreenFragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(resetValidationErrors, "resetValidationErrors");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1201895977);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(validationErrors) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(galleryLauncher) : interfaceC3048aMo12172C.mo12203Q(galleryLauncher) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(homeScreenFragment) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(context) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            obj2 = obj;
            i15 |= interfaceC3048aMo12172C.mo12203Q(obj2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            obj2 = obj;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(resetValidationErrors) ? 8388608 : 4194304;
        }
        int i16 = i15;
        if ((4793491 & i16) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1201895977, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoHomeScreen (AffiliatesUploadVideoHomeScreen.kt:33)");
            }
            List<AffiliatesVideoContentGuidelinesFragment.Guideline> listM117400b = homeScreenFragment.getContentGuidelines().getAffiliatesVideoContentGuidelinesFragment().m117400b();
            List<AffiliatesVideoContentGuidelinesFragment.Footer> listM117399a = homeScreenFragment.getContentGuidelines().getAffiliatesVideoContentGuidelinesFragment().m117399a();
            String strM204988e = uri != null ? C65520f3.m204988e(context, uri) : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17));
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7348k);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = i16 >> 12;
            m205000e(heading, validationErrors, obj2, strM204988e, interfaceC3048aMo12172C, (i16 & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896));
            int i19 = i16 >> 6;
            C65507d0.m204938p0(galleryLauncher, homeScreenFragment, context, resetValidationErrors, interfaceC3048aMo12172C, C21024h.f72527c | (i19 & 14) | (i19 & 112) | (i19 & 896) | (i18 & 7168));
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            C65565p0.m205094l(listM117400b, interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17)), interfaceC3048aMo12172C, 0);
            C65565p0.m205092j(listM117399a, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.e2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return C65524g2.m204999d(heading, validationErrors, galleryLauncher, homeScreenFragment, context, uri, obj, resetValidationErrors, i14, (InterfaceC3048a) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m204999d(String str, List list, C21024h c21024h, AffiliatesVideoUploadHomeScreenFragment affiliatesVideoUploadHomeScreenFragment, Context context, Uri uri, Object obj, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m204998c(str, list, c21024h, affiliatesVideoUploadHomeScreenFragment, context, uri, obj, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final void m205000e(@NotNull final String heading, @NotNull final List<String> validationErrors, final Object obj, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(validationErrors, "validationErrors");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1108198384);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(heading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(validationErrors) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(obj) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1108198384, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.RenderErrorBanner (AffiliatesUploadVideoHomeScreen.kt:62)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            if (!validationErrors.isEmpty()) {
                C65517f0.m204982b(heading, validationErrors.get(0), interfaceC3048aMo12172C, i15 & 14);
                if (obj != null) {
                    if (obj instanceof AffiliatesFileSizeValidation) {
                        m205003h((AffiliatesFileSizeValidation) obj, interfaceC74590vM234673a, str);
                    } else if (obj instanceof AffiliatesFileFormatValidation) {
                        m205002g((AffiliatesFileFormatValidation) obj, interfaceC74590vM234673a, str);
                    } else if (obj instanceof AffiliatesVideoLengthValidation) {
                        m205007l((AffiliatesVideoLengthValidation) obj, interfaceC74590vM234673a, str);
                    } else if (obj instanceof AffiliatesVideoDimensionsValidation) {
                        m205006k((AffiliatesVideoDimensionsValidation) obj, interfaceC74590vM234673a, str);
                    } else if (obj instanceof AffiliatesVideoAspectRatioValidation) {
                        m205005j((AffiliatesVideoAspectRatioValidation) obj, interfaceC74590vM234673a, str);
                    } else if (obj instanceof AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError) {
                        m205004i((AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError) obj, interfaceC74590vM234673a, str);
                    }
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.f2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C65524g2.m205001f(heading, validationErrors, obj, str, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m205001f(String str, List list, Object obj, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205000e(str, list, obj, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m205002g(AffiliatesFileFormatValidation affiliatesFileFormatValidation, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = affiliatesFileFormatValidation.m118753c().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesFileFormatValidation.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }

    /* renamed from: h */
    public static final void m205003h(AffiliatesFileSizeValidation affiliatesFileSizeValidation, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = affiliatesFileSizeValidation.m119281c().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesFileSizeValidation.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }

    /* renamed from: i */
    public static final void m205004i(AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError multiValidationFailureError, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = multiValidationFailureError.getAffiliatesMultiValidationFailureErrorFragment().m117094b().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesMultiValidationFailureErrorFragment.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }

    /* renamed from: j */
    public static final void m205005j(AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = affiliatesVideoAspectRatioValidation.m120363c().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesVideoAspectRatioValidation.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }

    /* renamed from: k */
    public static final void m205006k(AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = affiliatesVideoDimensionsValidation.m117889c().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesVideoDimensionsValidation.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }

    /* renamed from: l */
    public static final void m205007l(AffiliatesVideoLengthValidation affiliatesVideoLengthValidation, InterfaceC74590v interfaceC74590v, String str) {
        Iterator<T> it = affiliatesVideoLengthValidation.m118558d().iterator();
        while (it.hasNext()) {
            C75879b.m237701B(interfaceC74590v, ((AffiliatesVideoLengthValidation.ValidationFailureAnalytic) it.next()).getAffiliateAnalyticEvent(), str);
        }
    }
}
