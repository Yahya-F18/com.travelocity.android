package kotlin;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import java.util.List;
import ke.UiBanner;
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
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateVideoUploadButton;
import p378kc.AffiliatesGenerateVideoUploadUrlFailureResponse;
import p378kc.AffiliatesImpressionAnalyticEvent;
import p378kc.AffiliatesSubmitAction;
import p378kc.AffiliatesSubmitVideoFailureResponse;
import p378kc.AffiliatesSubmitVideoScreenFragment;
import p378kc.AffiliatesVideoContentGuidelinesFragment;
import p378kc.AffiliatesVideoUploadSuccessResponseFragment;
import rz2.C66903q;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uk1.C75879b;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: AffiliatesUploadVideoSubmitScreen.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aQ\u0010\u000f\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010\u001aC\u0010\u0011\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a9\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\t2\b\u0010\u0016\u001a\u0004\u0018\u00010\t2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001f\u0010\u001d\u001a\u00020\u00012\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010!\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lkotlin/Function0;", "", "onClickForSubmit", "Landroid/graphics/Bitmap;", "thumbnail", "Lrj1/a;", "value", "Landroid/net/Uri;", "selectedVideoUri", "", "fileName", "Lkc/lw;", "successResponseFragment", "", "isOfTypeMov", "e", "(Lkotlin/jvm/functions/Function0;Landroid/graphics/Bitmap;Lrj1/a;Landroid/net/Uri;Ljava/lang/String;Lkc/lw;ZLandroidx/compose/runtime/a;I)V", "j", "(Landroid/graphics/Bitmap;Landroid/net/Uri;Ljava/lang/String;Lkc/lw;Lrj1/a;ZLandroidx/compose/runtime/a;I)V", "Lkc/fr;", "submitVideoScreenFragment", "videoType", "dimensionsAsString", "g", "(Lkc/fr;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/fd;", "generateUrlFailureResponse", "Ltz2/v;", "tracking", "l", "(Lkc/fd;Ltz2/v;)V", "Lkc/ar;", "affiliateSubmitVideoFailureResponse", "m", "(Lkc/ar;Ltz2/v;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.y2, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90438y2 {
    /* renamed from: e */
    public static final void m205173e(@NotNull final Function0<Unit> onClickForSubmit, final Bitmap bitmap, @NotNull final AffiliateUploadVideo value, final Uri uri, @NotNull final String fileName, @NotNull final AffiliatesVideoUploadSuccessResponseFragment successResponseFragment, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Bitmap bitmap2;
        boolean z15;
        Intrinsics.checkNotNullParameter(onClickForSubmit, "onClickForSubmit");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-579465732);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onClickForSubmit) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            bitmap2 = bitmap;
            i15 |= interfaceC3048aMo12172C.mo12203Q(bitmap2) ? 32 : 16;
        } else {
            bitmap2 = bitmap;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(value) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(uri) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(fileName) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            z15 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            z15 = z14;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-579465732, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.AffiliatesUploadVideoSubmitScreen (AffiliatesUploadVideoSubmitScreen.kt:52)");
            }
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            String strM204988e = uri != null ? C65520f3.m204988e(context, uri) : null;
            String strM204987d = uri != null ? C65520f3.m204987d(context, uri, null, 4, null) : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7571f, 0.0f, 0.0f, 0.0f, c18518c.m48152F5(interfaceC3048aMo12172C, i17), 7, null);
            C2008g c2008g = C2008g.f10113a;
            String str = strM204987d;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            Modifier modifierM6667f = ScrollKt.m6667f(InterfaceC2039q.m7546b(C2044s.f10280a, C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 7, null), 1.0f, false, 2, null), ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1), false, null, false, 14, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM6667f);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C18452r.m46347a(C1882e.m6778d(companion, C18516a.f60310a.m47271Ug(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            int i18 = i16 >> 3;
            int i19 = i16 >> 6;
            m205178j(bitmap2, uri, fileName, successResponseFragment, value, z15, interfaceC3048aMo12172C, (i18 & 458752) | (i18 & 14) | (i19 & 112) | (i19 & 896) | (i19 & 7168) | (57344 & (i16 << 6)));
            interfaceC3048aMo12172C.mo12244l();
            m205175g(successResponseFragment.getSubmitVideoScreen().getAffiliatesSubmitVideoScreenFragment(), strM204988e, str, onClickForSubmit, interfaceC3048aMo12172C, (i16 << 9) & 7168);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.u2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90438y2.m205174f(onClickForSubmit, bitmap, value, uri, fileName, successResponseFragment, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m205174f(Function0 function0, Bitmap bitmap, AffiliateUploadVideo affiliateUploadVideo, Uri uri, String str, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205173e(function0, bitmap, affiliateUploadVideo, uri, str, affiliatesVideoUploadSuccessResponseFragment, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m205175g(@NotNull final AffiliatesSubmitVideoScreenFragment submitVideoScreenFragment, final String str, final String str2, @NotNull final Function0<Unit> onClickForSubmit, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        final String str4;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(submitVideoScreenFragment, "submitVideoScreenFragment");
        Intrinsics.checkNotNullParameter(onClickForSubmit, "onClickForSubmit");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-457501072);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(submitVideoScreenFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            str3 = str;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i14 & 384) == 0) {
            str4 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 256 : 128;
        } else {
            str4 = str2;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClickForSubmit) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-457501072, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.SubmitButton (AffiliatesUploadVideoSubmitScreen.kt:153)");
            }
            final AffiliateVideoUploadButton affiliateVideoUploadButton = submitVideoScreenFragment.getSubmitButton().getAffiliateVideoUploadButton();
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "uploadVideSubmitButton");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null), 0.0f, 1, null);
            AbstractC82441k.Primary primary = new AbstractC82441k.Primary(EnumC82438h.f340254h);
            AbstractC82436f.d dVar = AbstractC82436f.d.f340245d;
            String primary2 = affiliateVideoUploadButton.getButton().getEgdsButton().getPrimary();
            if (primary2 == null) {
                primary2 = "";
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(primary, dVar, primary2, false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048aMo12172C.mo12271u(-707303955);
            boolean zMo12203Q = ((i15 & 112) == 32) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(affiliateVideoUploadButton) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final String str5 = str3;
                Function0 function0 = new Function0() { // from class: rj1.v2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90438y2.m205176h(onClickForSubmit, affiliateVideoUploadButton, interfaceC74590vM234673a, str5, str4);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM7573h, null, interfaceC3048a2, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.w2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90438y2.m205177i(submitVideoScreenFragment, str, str2, onClickForSubmit, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m205176h(Function0 function0, AffiliateVideoUploadButton affiliateVideoUploadButton, InterfaceC74590v interfaceC74590v, String str, String str2) {
        function0.invoke();
        AffiliatesSubmitAction affiliatesSubmitAction = affiliateVideoUploadButton.getAction().getAffiliatesSubmitAction();
        if (affiliatesSubmitAction != null) {
            C75879b.m237869z(interfaceC74590v, affiliatesSubmitAction, str, str2);
        }
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m205177i(AffiliatesSubmitVideoScreenFragment affiliatesSubmitVideoScreenFragment, String str, String str2, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205175g(affiliatesSubmitVideoScreenFragment, str, str2, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m205178j(final Bitmap bitmap, final Uri uri, @NotNull final String fileName, @NotNull final AffiliatesVideoUploadSuccessResponseFragment successResponseFragment, @NotNull final AffiliateUploadVideo value, final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        Bitmap bitmap2;
        int i15;
        List<AffiliatesVideoContentGuidelinesFragment.Footer> list;
        C18518c c18518c;
        int i16;
        int i17;
        int i18;
        List<AffiliatesVideoContentGuidelinesFragment.Guideline> list2;
        C18518c c18518c2;
        int i19;
        List<AffiliatesVideoContentGuidelinesFragment.Guideline> list3;
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        Intrinsics.checkNotNullParameter(value, "value");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-72378985);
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
            i15 |= interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(value) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 131072 : 65536;
        }
        int i24 = i15;
        if ((74899 & i24) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-72378985, i24, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ThumbnailWithGuidelinesAndFooter (AffiliatesUploadVideoSubmitScreen.kt:94)");
            }
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            AffiliatesSubmitVideoScreenFragment affiliatesSubmitVideoScreenFragment = successResponseFragment.getSubmitVideoScreen().getAffiliatesSubmitVideoScreenFragment();
            List<AffiliatesVideoContentGuidelinesFragment.Footer> listM117399a = affiliatesSubmitVideoScreenFragment.getContentGuidelines().getAffiliatesVideoContentGuidelinesFragment().m117399a();
            List<AffiliatesVideoContentGuidelinesFragment.Guideline> listM117400b = affiliatesSubmitVideoScreenFragment.getContentGuidelines().getAffiliatesVideoContentGuidelinesFragment().m117400b();
            String thumbnailWarningText = successResponseFragment.getThumbnailWarningText();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c3 = C18518c.f60317a;
            int i25 = C18518c.f60318b;
            Modifier modifierM7348k = C1998d1.m7348k(companion, c18518c3.m48144E5(interfaceC3048aMo12172C, i25));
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
            UiBanner error = value.getError();
            interfaceC3048aMo12172C.mo12271u(480422549);
            if (error != null) {
                C65517f0.m204982b(error.getHeading(), error.getMessage(), interfaceC3048aMo12172C, 0);
                if (value.getGenerateVideoUploadUrlFailureResponse() != null) {
                    m205180l(value.getGenerateVideoUploadUrlFailureResponse(), interfaceC74590vM234673a);
                }
                if (value.getSubmitVideoFailureResponse() != null) {
                    m205181m(value.getSubmitVideoFailureResponse(), interfaceC74590vM234673a);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C1998d1.m7352o(companion, 0.0f, c18518c3.m48144E5(interfaceC3048aMo12172C, i25), 0.0f, 0.0f, 13, null), interfaceC3048aMo12172C, 0);
            C65507d0.m204873B0(bitmap2, value.getIsLoading(), z14, successResponseFragment, interfaceC3048aMo12172C, (i24 & 7168) | (i24 & 14) | ((i24 >> 9) & 896));
            interfaceC3048aMo12172C.mo12271u(480444390);
            if (z14) {
                i16 = i25;
                list = listM117399a;
                i17 = i24;
                i18 = 0;
                list2 = listM117400b;
                c18518c = c18518c3;
                C18465v0.m46468a(thumbnailWarningText, new AbstractC52073a.b(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(c2044s.mo7548c(C3519q2.m15206a(companion, "uploadVideoThumbnailWarningText"), companion2.m12804g()), 0.0f, c18518c3.m48120B5(interfaceC3048aMo12172C, i25), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.b.f208126f << 3, 56);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            } else {
                list = listM117399a;
                c18518c = c18518c3;
                i16 = i25;
                i17 = i24;
                i18 = 0;
                list2 = listM117400b;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(480458112);
            if (uri == null) {
                list3 = list2;
                c18518c2 = c18518c;
                i19 = i16;
            } else {
                InterfaceC3048a interfaceC3048a2 = interfaceC3048aMo12172C;
                c18518c2 = c18518c;
                i19 = i16;
                list3 = list2;
                C18465v0.m46468a(fileName, new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null), C1998d1.m7352o(c2044s.mo7548c(C3519q2.m15206a(companion, "uploadVideoVideoUri"), companion2.m12804g()), 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), 0, 0, null, interfaceC3048a2, ((i17 >> 6) & 14) | (AbstractC52073a.c.f208127f << 3), 56);
                interfaceC3048aMo12172C = interfaceC3048a2;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48144E5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, i18);
            C65565p0.m205094l(list3, interfaceC3048aMo12172C, i18);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c2.m48144E5(interfaceC3048aMo12172C, i19)), interfaceC3048aMo12172C, i18);
            C65565p0.m205092j(list, interfaceC3048aMo12172C, i18);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.x2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90438y2.m205179k(bitmap, uri, fileName, successResponseFragment, value, z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m205179k(Bitmap bitmap, Uri uri, String str, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, AffiliateUploadVideo affiliateUploadVideo, boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205178j(bitmap, uri, str, affiliatesVideoUploadSuccessResponseFragment, affiliateUploadVideo, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m205180l(AffiliatesGenerateVideoUploadUrlFailureResponse affiliatesGenerateVideoUploadUrlFailureResponse, InterfaceC74590v interfaceC74590v) {
        AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;
        AffiliatesGenerateVideoUploadUrlFailureResponse.ImpressionAnalytic impressionAnalytic = (AffiliatesGenerateVideoUploadUrlFailureResponse.ImpressionAnalytic) CollectionsKt.firstOrNull(affiliatesGenerateVideoUploadUrlFailureResponse.m117556c());
        if (impressionAnalytic == null || (affiliatesImpressionAnalyticEvent = impressionAnalytic.getAffiliatesImpressionAnalyticEvent()) == null) {
            return;
        }
        C75879b.m237780b(interfaceC74590v, affiliatesImpressionAnalyticEvent);
    }

    /* renamed from: m */
    public static final void m205181m(AffiliatesSubmitVideoFailureResponse affiliatesSubmitVideoFailureResponse, InterfaceC74590v interfaceC74590v) {
        AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;
        AffiliatesSubmitVideoFailureResponse.ImpressionAnalytic impressionAnalytic = (AffiliatesSubmitVideoFailureResponse.ImpressionAnalytic) CollectionsKt.firstOrNull(affiliatesSubmitVideoFailureResponse.m117009c());
        if (impressionAnalytic == null || (affiliatesImpressionAnalyticEvent = impressionAnalytic.getAffiliatesImpressionAnalyticEvent()) == null) {
            return;
        }
        C75879b.m237792e(interfaceC74590v, affiliatesImpressionAnalyticEvent);
    }
}
