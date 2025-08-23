package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Iterator;
import java.util.List;
import kotlin.C36723b4;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p317ic.AffiliatesVideoUploadFormQuery;
import p378kc.AffiliatesErrorView;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesText;
import p378kc.AffiliatesVideoResponse;
import p378kc.AffiliatesVideoUploadFailureResponseFragment;
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;

/* compiled from: AffiliateUploadVideoHomeFullScreen.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a1\u0010\u0007\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0001¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lic/k$a;", "data", "Ljj1/b4;", "affiliateViewModel", "Lkotlin/Function0;", "", "onDismiss", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lic/k$a;Ljj1/b4;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.k1 */
/* loaded from: classes18.dex */
public final class C65543k1 {
    /* renamed from: c */
    public static final void m205065c(final AffiliatesVideoUploadFormQuery.AffiliatesVideo affiliatesVideo, @NotNull final C36723b4 affiliateViewModel, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        AffiliatesVideoResponse affiliatesVideoResponse;
        AffiliatesVideoResponse.AffiliatesVideoUploadForm affiliatesVideoUploadForm;
        AffiliatesVideoResponse affiliatesVideoResponse2;
        AffiliatesVideoResponse.AffiliatesVideoUploadForm affiliatesVideoUploadForm2;
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-218728683);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(affiliatesVideo) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(45909486);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: rj1.i1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65543k1.m205066d();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-218728683, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoResponseHandler (AffiliateUploadVideoHomeFullScreen.kt:84)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            String text = null;
            AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment = (affiliatesVideo == null || (affiliatesVideoResponse2 = affiliatesVideo.getAffiliatesVideoResponse()) == null || (affiliatesVideoUploadForm2 = affiliatesVideoResponse2.getAffiliatesVideoUploadForm()) == null) ? null : affiliatesVideoUploadForm2.getAffiliatesVideoUploadSuccessResponseFragment();
            interfaceC3048aMo12172C.mo12271u(45915165);
            if (affiliatesVideoUploadSuccessResponseFragment != null) {
                C65507d0.m204874C(affiliatesVideoUploadSuccessResponseFragment, affiliateViewModel, function0, interfaceC3048aMo12172C, i16 & 1008);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            AffiliatesVideoUploadFailureResponseFragment affiliatesVideoUploadFailureResponseFragment = (affiliatesVideo == null || (affiliatesVideoResponse = affiliatesVideo.getAffiliatesVideoResponse()) == null || (affiliatesVideoUploadForm = affiliatesVideoResponse.getAffiliatesVideoUploadForm()) == null) ? null : affiliatesVideoUploadForm.getAffiliatesVideoUploadFailureResponseFragment();
            if (affiliatesVideoUploadFailureResponseFragment != null) {
                AffiliatesErrorView.Message message = (AffiliatesErrorView.Message) CollectionsKt.m123365x0(affiliatesVideoUploadFailureResponseFragment.getErrorView().getAffiliatesErrorView().m117831c(), 0);
                if (message != null && (affiliatesSpannableText = message.getAffiliatesSpannableText()) != null && (listM119443b = affiliatesSpannableText.m119443b()) != null && (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) != null && (affiliatesText = inlineContent.getAffiliatesText()) != null) {
                    text = affiliatesText.getText();
                }
                C65509d2.m204966g(affiliatesVideoUploadFailureResponseFragment.getNavigationBar().getAffiliatesNavigationBarFragment(), text, function0, interfaceC3048aMo12172C, i16 & 896);
                Iterator<T> it = affiliatesVideoUploadFailureResponseFragment.m119472b().iterator();
                while (it.hasNext()) {
                    C75879b.m237848s(interfaceC74590vM234673a, ((AffiliatesVideoUploadFailureResponseFragment.ImpressionAnalytic) it.next()).getAffiliatesImpressionAnalyticEvent());
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final Function0<Unit> function02 = function0;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65543k1.m205067e(affiliatesVideo, affiliateViewModel, function02, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d */
    public static final Unit m205066d() {
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m205067e(AffiliatesVideoUploadFormQuery.AffiliatesVideo affiliatesVideo, C36723b4 c36723b4, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m205065c(affiliatesVideo, c36723b4, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
