package kotlin;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18450q;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsButton;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliateVideoUploadButton;
import p378kc.AffiliateVideoUploadDialog;
import p378kc.AffiliatesBackAction;
import p378kc.AffiliatesCloseAction;
import p378kc.AffiliatesNavigationBarFragment;
import p378kc.AffiliatesNavigationButtonFragment;
import p378kc.AffiliatesShowDialogAction;
import p378kc.AffiliatesSpannableText;
import p378kc.AffiliatesSubmitVideoSuccessResponse;
import p378kc.AffiliatesText;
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

/* compiled from: AffiliateUploadVideoHeader.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\u001aW\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0013\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001a5\u0010\u0015\u001a\u00020\u000b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0015\u0010\u0014\u001a\u001d\u0010\u0016\u001a\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001d\u0010\u0018\u001a\u00020\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001c\u001a1\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001f¨\u0006\"²\u0006\u000e\u0010 \u001a\u00020\u00028\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010!\u001a\u00020\u00028\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lrj1/l3;", "screen", "", "showBackIcon", "Lkc/lw;", "successResponseFragment", "Lkc/mr;", "submitVideoSuccessResponse", "", "navigationTitle", "Lkotlin/Function0;", "", "resetState", "onDismiss", "H", "(Lrj1/l3;ZLkc/lw;Lkc/mr;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lkc/s0;", "affiliatesDialog", "toggleDialogVisibility", "C", "(Lkc/s0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "x", "u", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "r", "Ltz2/v;", "tracking", "R", "(Lkc/lw;Ltz2/v;)V", "S", "T", "(Lrj1/l3;Lkc/lw;Lkc/mr;Ltz2/v;)V", "showKeepOrChangeVideoDialog", "showResumeOrCancelUploadDialog", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.h1 */
/* loaded from: classes18.dex */
public final class C65528h1 {
    /* renamed from: A */
    public static final Unit m205010A() {
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m205011B(AffiliateVideoUploadDialog affiliateVideoUploadDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205053x(affiliateVideoUploadDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m205012C(final AffiliateVideoUploadDialog affiliateVideoUploadDialog, @NotNull final Function0<Unit> toggleDialogVisibility, @NotNull final Function0<Unit> resetState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Action action;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton2;
        AffiliateVideoUploadButton.Action action2;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton2;
        AffiliateVideoUploadButton affiliateVideoUploadButton3;
        AffiliateVideoUploadButton.Button button;
        EgdsButton egdsButton;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton2;
        AffiliateVideoUploadButton affiliateVideoUploadButton4;
        AffiliateVideoUploadButton.Button button2;
        EgdsButton egdsButton2;
        List<AffiliateVideoUploadDialog.Content> listM119225a;
        AffiliateVideoUploadDialog.Content content;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        Intrinsics.checkNotNullParameter(toggleDialogVisibility, "toggleDialogVisibility");
        Intrinsics.checkNotNullParameter(resetState, "resetState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-261652940);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliateVideoUploadDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(toggleDialogVisibility) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(resetState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-261652940, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.ResumeOrCancelUploadVideoDialog (AffiliateUploadVideoHeader.kt:114)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final AffiliatesBackAction affiliatesBackAction = null;
            String title = affiliateVideoUploadDialog != null ? affiliateVideoUploadDialog.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String text = (affiliateVideoUploadDialog == null || (listM119225a = affiliateVideoUploadDialog.m119225a()) == null || (content = (AffiliateVideoUploadDialog.Content) CollectionsKt.m123365x0(listM119225a, 0)) == null || (affiliatesSpannableText = content.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            String primary = (affiliateVideoUploadDialog == null || (primaryButton2 = affiliateVideoUploadDialog.getPrimaryButton()) == null || (affiliateVideoUploadButton4 = primaryButton2.getAffiliateVideoUploadButton()) == null || (button2 = affiliateVideoUploadButton4.getButton()) == null || (egdsButton2 = button2.getEgdsButton()) == null) ? null : egdsButton2.getPrimary();
            String str = primary == null ? "" : primary;
            String primary2 = (affiliateVideoUploadDialog == null || (secondaryButton2 = affiliateVideoUploadDialog.getSecondaryButton()) == null || (affiliateVideoUploadButton3 = secondaryButton2.getAffiliateVideoUploadButton()) == null || (button = affiliateVideoUploadButton3.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary2 == null) {
                primary2 = "";
            }
            final AffiliatesCloseAction affiliatesCloseAction = (affiliateVideoUploadDialog == null || (primaryButton = affiliateVideoUploadDialog.getPrimaryButton()) == null || (affiliateVideoUploadButton2 = primaryButton.getAffiliateVideoUploadButton()) == null || (action2 = affiliateVideoUploadButton2.getAction()) == null) ? null : action2.getAffiliatesCloseAction();
            if (affiliateVideoUploadDialog != null && (secondaryButton = affiliateVideoUploadDialog.getSecondaryButton()) != null && (affiliateVideoUploadButton = secondaryButton.getAffiliateVideoUploadButton()) != null && (action = affiliateVideoUploadButton.getAction()) != null) {
                affiliatesBackAction = action.getAffiliatesBackAction();
            }
            String str2 = text != null ? text : "";
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            interfaceC3048aMo12172C.mo12271u(133150113);
            int i16 = i15 & 112;
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(affiliatesCloseAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205013D(toggleDialogVisibility, affiliatesCloseAction, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(str, false, (Function0) objMo12199O, 2, null);
            interfaceC3048aMo12172C.mo12271u(133159872);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(affiliatesBackAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: rj1.t0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205014E(resetState, toggleDialogVisibility, affiliatesBackAction, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(primary2, false, (Function0) objMo12199O2, 2, null)};
            interfaceC3048aMo12172C.mo12271u(133167331);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: rj1.u0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205015F();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(title, str2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65528h1.m205016G(affiliateVideoUploadDialog, toggleDialogVisibility, resetState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m205013D(Function0 function0, AffiliatesCloseAction affiliatesCloseAction, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        if (affiliatesCloseAction != null) {
            C75879b.m237866y(interfaceC74590v, affiliatesCloseAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m205014E(Function0 function0, Function0 function02, AffiliatesBackAction affiliatesBackAction, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        function02.invoke();
        if (affiliatesBackAction != null) {
            C75879b.m237824m(interfaceC74590v, affiliatesBackAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m205015F() {
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m205016G(AffiliateVideoUploadDialog affiliateVideoUploadDialog, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205012C(affiliateVideoUploadDialog, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m205017H(@NotNull final EnumC65550l3 screen, final boolean z14, @NotNull final AffiliatesVideoUploadSuccessResponseFragment successResponseFragment, final AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, final String str, @NotNull final Function0<Unit> resetState, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final InterfaceC53449i1 interfaceC53449i1;
        final InterfaceC53449i1 interfaceC53449i12;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(screen, "screen");
        Intrinsics.checkNotNullParameter(successResponseFragment, "successResponseFragment");
        Intrinsics.checkNotNullParameter(resetState, "resetState");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2097400547);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(screen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(successResponseFragment) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesSubmitVideoSuccessResponse) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(resetState) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2097400547, i16, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.SubmitTravelVideoHeader (AffiliateUploadVideoHeader.kt:49)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(-1195717919);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1195715455);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i14 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7574i(C2043r1.m7573h(companion2, 0.0f, 1, null), C18518c.f60317a.m48185J6(interfaceC3048aMo12172C, C18518c.f60318b)), "uploadVideoHeader");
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
            Modifier modifierMo7508d = c2024l.mo7508d(companion2, companion3.m12805h());
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), companion3.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierMo7508d);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion4.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion4.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-193464477);
                interfaceC3048aMo12172C.mo12271u(686496756);
                boolean zMo12203Q = ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(successResponseFragment) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O3 == companion.m12453a()) {
                    Function0 function0 = new Function0() { // from class: rj1.z0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65528h1.m205019J(screen, successResponseFragment, interfaceC74590vM234673a, interfaceC53449i13, interfaceC53449i14);
                        }
                    };
                    interfaceC53449i1 = interfaceC53449i13;
                    interfaceC3048aMo12172C.mo12187I(function0);
                    objMo12199O3 = function0;
                } else {
                    interfaceC53449i1 = interfaceC53449i13;
                }
                interfaceC3048aMo12172C.mo12262r();
                m205047r((Function0) objMo12199O3, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
                interfaceC53449i12 = interfaceC53449i14;
            } else {
                interfaceC53449i1 = interfaceC53449i13;
                interfaceC3048aMo12172C.mo12271u(-192954155);
                interfaceC3048aMo12172C.mo12271u(686513249);
                boolean zMo12203Q2 = ((3670016 & i16) == 1048576) | ((i16 & 14) == 4) | interfaceC3048aMo12172C.mo12203Q(successResponseFragment) | interfaceC3048aMo12172C.mo12203Q(affiliatesSubmitVideoSuccessResponse) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O4 == companion.m12453a()) {
                    interfaceC53449i12 = interfaceC53449i14;
                    Function0 function02 = new Function0() { // from class: rj1.a1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65528h1.m205020K(onDismiss, screen, successResponseFragment, affiliatesSubmitVideoSuccessResponse, interfaceC74590vM234673a);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(function02);
                    objMo12199O4 = function02;
                } else {
                    interfaceC53449i12 = interfaceC53449i14;
                }
                interfaceC3048aMo12172C.mo12262r();
                m205050u((Function0) objMo12199O4, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            C18465v0.m46468a(str == null ? "" : str, new AbstractC52073a.d(EnumC52076d.f208149f, null, 0, null, 14, null), c2024l.mo7508d(companion2, companion3.m12802e()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 56);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12271u(-1195667559);
            if (m205018I(interfaceC53449i1)) {
                AffiliateVideoUploadDialog affiliateVideoUploadDialog = successResponseFragment.getSubmitVideoScreen().getAffiliatesSubmitVideoScreenFragment().getDiscardDialog().getAffiliateVideoUploadDialog();
                interfaceC3048a2.mo12271u(-1195659738);
                Object objMo12199O5 = interfaceC3048a2.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: rj1.b1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65528h1.m205021L(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O5);
                }
                interfaceC3048a2.mo12262r();
                m205053x(affiliateVideoUploadDialog, (Function0) objMo12199O5, resetState, interfaceC3048a2, ((i16 >> 9) & 896) | 48);
            }
            interfaceC3048a2.mo12262r();
            if (m205025P(interfaceC53449i12)) {
                AffiliateVideoUploadDialog affiliateVideoUploadDialog2 = successResponseFragment.getUploadingScreen().getAffiliatesVideoUploadingScreenFragment().getCancelUploadDialog().getAffiliateVideoUploadDialog();
                interfaceC3048a2.mo12271u(-1195647959);
                Object objMo12199O6 = interfaceC3048a2.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: rj1.c1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C65528h1.m205022M(interfaceC53449i12);
                        }
                    };
                    interfaceC3048a2.mo12187I(objMo12199O6);
                }
                interfaceC3048a2.mo12262r();
                m205012C(affiliateVideoUploadDialog2, (Function0) objMo12199O6, resetState, interfaceC3048a2, ((i16 >> 9) & 896) | 48);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65528h1.m205023N(screen, z14, successResponseFragment, affiliatesSubmitVideoSuccessResponse, str, resetState, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final boolean m205018I(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: J */
    public static final Unit m205019J(EnumC65550l3 enumC65550l3, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12) {
        if (enumC65550l3 == EnumC65550l3.f262636e) {
            m205024O(interfaceC53449i1, true);
            m205027R(affiliatesVideoUploadSuccessResponseFragment, interfaceC74590v);
        } else if (enumC65550l3 == EnumC65550l3.f262637f) {
            m205026Q(interfaceC53449i12, true);
            m205028S(affiliatesVideoUploadSuccessResponseFragment, interfaceC74590v);
        }
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m205020K(Function0 function0, EnumC65550l3 enumC65550l3, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        m205029T(enumC65550l3, affiliatesVideoUploadSuccessResponseFragment, affiliatesSubmitVideoSuccessResponse, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m205021L(InterfaceC53449i1 interfaceC53449i1) {
        m205024O(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m205022M(InterfaceC53449i1 interfaceC53449i1) {
        m205026Q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m205023N(EnumC65550l3 enumC65550l3, boolean z14, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, String str, Function0 function0, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205017H(enumC65550l3, z14, affiliatesVideoUploadSuccessResponseFragment, affiliatesSubmitVideoSuccessResponse, str, function0, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: O */
    public static final void m205024O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final boolean m205025P(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: Q */
    public static final void m205026Q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: R */
    public static final void m205027R(AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, InterfaceC74590v interfaceC74590v) {
        AffiliatesNavigationButtonFragment affiliatesNavigationButtonFragment;
        AffiliatesNavigationButtonFragment.Action action;
        AffiliatesShowDialogAction affiliatesShowDialogAction;
        AffiliatesNavigationBarFragment.LeadingButton leadingButton = affiliatesVideoUploadSuccessResponseFragment.getSubmitVideoScreen().getAffiliatesSubmitVideoScreenFragment().getNavigationBar().getAffiliatesNavigationBarFragment().getLeadingButton();
        if (leadingButton == null || (affiliatesNavigationButtonFragment = leadingButton.getAffiliatesNavigationButtonFragment()) == null || (action = affiliatesNavigationButtonFragment.getAction()) == null || (affiliatesShowDialogAction = action.getAffiliatesShowDialogAction()) == null) {
            return;
        }
        C75879b.m237840q(interfaceC74590v, affiliatesShowDialogAction);
    }

    /* renamed from: S */
    public static final void m205028S(AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, InterfaceC74590v interfaceC74590v) {
        AffiliatesNavigationButtonFragment affiliatesNavigationButtonFragment;
        AffiliatesNavigationButtonFragment.Action action;
        AffiliatesShowDialogAction affiliatesShowDialogAction;
        AffiliatesNavigationBarFragment.LeadingButton leadingButton = affiliatesVideoUploadSuccessResponseFragment.getUploadingScreen().getAffiliatesVideoUploadingScreenFragment().getNavigationBar().getAffiliatesNavigationBarFragment().getLeadingButton();
        if (leadingButton == null || (affiliatesNavigationButtonFragment = leadingButton.getAffiliatesNavigationButtonFragment()) == null || (action = affiliatesNavigationButtonFragment.getAction()) == null || (affiliatesShowDialogAction = action.getAffiliatesShowDialogAction()) == null) {
            return;
        }
        C75879b.m237840q(interfaceC74590v, affiliatesShowDialogAction);
    }

    /* renamed from: T */
    public static final void m205029T(EnumC65550l3 enumC65550l3, AffiliatesVideoUploadSuccessResponseFragment affiliatesVideoUploadSuccessResponseFragment, AffiliatesSubmitVideoSuccessResponse affiliatesSubmitVideoSuccessResponse, InterfaceC74590v interfaceC74590v) {
        AffiliatesSubmitVideoSuccessResponse.NavigationBar navigationBar;
        AffiliatesNavigationBarFragment affiliatesNavigationBarFragment;
        AffiliatesNavigationBarFragment.LeadingButton leadingButton;
        AffiliatesNavigationButtonFragment affiliatesNavigationButtonFragment;
        AffiliatesNavigationButtonFragment.Action action;
        AffiliatesCloseAction affiliatesCloseAction;
        AffiliatesNavigationButtonFragment affiliatesNavigationButtonFragment2;
        AffiliatesNavigationButtonFragment.Action action2;
        AffiliatesCloseAction affiliatesCloseAction2;
        if (enumC65550l3 == EnumC65550l3.f262635d) {
            AffiliatesNavigationBarFragment.LeadingButton leadingButton2 = affiliatesVideoUploadSuccessResponseFragment.getHomeScreen().getAffiliatesVideoUploadHomeScreenFragment().getNavigationBar().getAffiliatesNavigationBarFragment().getLeadingButton();
            if (leadingButton2 == null || (affiliatesNavigationButtonFragment2 = leadingButton2.getAffiliatesNavigationButtonFragment()) == null || (action2 = affiliatesNavigationButtonFragment2.getAction()) == null || (affiliatesCloseAction2 = action2.getAffiliatesCloseAction()) == null) {
                return;
            }
            C75879b.m237836p(interfaceC74590v, affiliatesCloseAction2);
            return;
        }
        if (enumC65550l3 != EnumC65550l3.f262638g || affiliatesSubmitVideoSuccessResponse == null || (navigationBar = affiliatesSubmitVideoSuccessResponse.getNavigationBar()) == null || (affiliatesNavigationBarFragment = navigationBar.getAffiliatesNavigationBarFragment()) == null || (leadingButton = affiliatesNavigationBarFragment.getLeadingButton()) == null || (affiliatesNavigationButtonFragment = leadingButton.getAffiliatesNavigationButtonFragment()) == null || (action = affiliatesNavigationButtonFragment.getAction()) == null || (affiliatesCloseAction = action.getAffiliatesCloseAction()) == null) {
            return;
        }
        C75879b.m237836p(interfaceC74590v, affiliatesCloseAction);
    }

    /* renamed from: r */
    public static final void m205047r(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(841161610);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(841161610, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.BackButton (AffiliateUploadVideoHeader.kt:215)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoBack");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__arrow_back, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-399783072);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.w0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205048s(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.x0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65528h1.m205049t(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m205048s(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m205049t(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205047r(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m205050u(@NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1372844853);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372844853, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.CloseButton (AffiliateUploadVideoHeader.kt:200)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "uploadVideoClose");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340257k, null, 2, null), new AbstractC82436f.IconOnly(C18515R.drawable.icon__close, null, 2, null), null, false, false, false, null, 124, null);
            interfaceC3048aMo12172C.mo12271u(-979874974);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205051v(onDismiss);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65528h1.m205052w(onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m205051v(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m205052w(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m205050u(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m205053x(final AffiliateVideoUploadDialog affiliateVideoUploadDialog, @NotNull final Function0<Unit> toggleDialogVisibility, @NotNull final Function0<Unit> resetState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton;
        AffiliateVideoUploadButton.Action action;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton;
        AffiliateVideoUploadButton affiliateVideoUploadButton2;
        AffiliateVideoUploadButton.Action action2;
        AffiliateVideoUploadDialog.SecondaryButton secondaryButton2;
        AffiliateVideoUploadButton affiliateVideoUploadButton3;
        AffiliateVideoUploadButton.Button button;
        EgdsButton egdsButton;
        AffiliateVideoUploadDialog.PrimaryButton primaryButton2;
        AffiliateVideoUploadButton affiliateVideoUploadButton4;
        AffiliateVideoUploadButton.Button button2;
        EgdsButton egdsButton2;
        List<AffiliateVideoUploadDialog.Content> listM119225a;
        AffiliateVideoUploadDialog.Content content;
        AffiliatesSpannableText affiliatesSpannableText;
        List<AffiliatesSpannableText.InlineContent> listM119443b;
        AffiliatesSpannableText.InlineContent inlineContent;
        AffiliatesText affiliatesText;
        Intrinsics.checkNotNullParameter(toggleDialogVisibility, "toggleDialogVisibility");
        Intrinsics.checkNotNullParameter(resetState, "resetState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(859061415);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliateVideoUploadDialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(toggleDialogVisibility) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(resetState) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(859061415, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateSubmitVideo.KeepOrChangeVideoDialog (AffiliateUploadVideoHeader.kt:159)");
            }
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            final AffiliatesBackAction affiliatesBackAction = null;
            String title = affiliateVideoUploadDialog != null ? affiliateVideoUploadDialog.getTitle() : null;
            if (title == null) {
                title = "";
            }
            String text = (affiliateVideoUploadDialog == null || (listM119225a = affiliateVideoUploadDialog.m119225a()) == null || (content = (AffiliateVideoUploadDialog.Content) CollectionsKt.m123365x0(listM119225a, 0)) == null || (affiliatesSpannableText = content.getAffiliatesSpannableText()) == null || (listM119443b = affiliatesSpannableText.m119443b()) == null || (inlineContent = (AffiliatesSpannableText.InlineContent) CollectionsKt.m123365x0(listM119443b, 0)) == null || (affiliatesText = inlineContent.getAffiliatesText()) == null) ? null : affiliatesText.getText();
            String primary = (affiliateVideoUploadDialog == null || (primaryButton2 = affiliateVideoUploadDialog.getPrimaryButton()) == null || (affiliateVideoUploadButton4 = primaryButton2.getAffiliateVideoUploadButton()) == null || (button2 = affiliateVideoUploadButton4.getButton()) == null || (egdsButton2 = button2.getEgdsButton()) == null) ? null : egdsButton2.getPrimary();
            String str = primary == null ? "" : primary;
            String primary2 = (affiliateVideoUploadDialog == null || (secondaryButton2 = affiliateVideoUploadDialog.getSecondaryButton()) == null || (affiliateVideoUploadButton3 = secondaryButton2.getAffiliateVideoUploadButton()) == null || (button = affiliateVideoUploadButton3.getButton()) == null || (egdsButton = button.getEgdsButton()) == null) ? null : egdsButton.getPrimary();
            if (primary2 == null) {
                primary2 = "";
            }
            final AffiliatesCloseAction affiliatesCloseAction = (affiliateVideoUploadDialog == null || (primaryButton = affiliateVideoUploadDialog.getPrimaryButton()) == null || (affiliateVideoUploadButton2 = primaryButton.getAffiliateVideoUploadButton()) == null || (action2 = affiliateVideoUploadButton2.getAction()) == null) ? null : action2.getAffiliatesCloseAction();
            if (affiliateVideoUploadDialog != null && (secondaryButton = affiliateVideoUploadDialog.getSecondaryButton()) != null && (affiliateVideoUploadButton = secondaryButton.getAffiliateVideoUploadButton()) != null && (action = affiliateVideoUploadButton.getAction()) != null) {
                affiliatesBackAction = action.getAffiliatesBackAction();
            }
            String str2 = text != null ? text : "";
            EnumC46643c enumC46643c = EnumC46643c.f187443d;
            interfaceC3048aMo12172C.mo12271u(-1961308716);
            int i16 = i15 & 112;
            boolean zMo12203Q = (i16 == 32) | interfaceC3048aMo12172C.mo12203Q(affiliatesCloseAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: rj1.e1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205054y(toggleDialogVisibility, affiliatesCloseAction, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(str, false, (Function0) objMo12199O, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1961298957);
            boolean zMo12203Q2 = (i16 == 32) | ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(affiliatesBackAction) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: rj1.f1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205055z(toggleDialogVisibility, resetState, affiliatesBackAction, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = {eGDSDialogButtonAttributes, new EGDSDialogButtonAttributes(primary2, false, (Function0) objMo12199O2, 2, null)};
            interfaceC3048aMo12172C.mo12271u(-1961291498);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new Function0() { // from class: rj1.g1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C65528h1.m205010A();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18450q.m46267d(title, str2, enumC46643c, eGDSDialogButtonAttributesArr, (Function0) objMo12199O3, interfaceC3048aMo12172C, (EGDSDialogButtonAttributes.f187439d << 9) | 24960);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rj1.r0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C65528h1.m205011B(affiliateVideoUploadDialog, toggleDialogVisibility, resetState, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m205054y(Function0 function0, AffiliatesCloseAction affiliatesCloseAction, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        if (affiliatesCloseAction != null) {
            C75879b.m237854u(interfaceC74590v, affiliatesCloseAction);
        }
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m205055z(Function0 function0, Function0 function02, AffiliatesBackAction affiliatesBackAction, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        function02.invoke();
        if (affiliatesBackAction != null) {
            C75879b.m237828n(interfaceC74590v, affiliatesBackAction);
        }
        return Unit.f159932a;
    }
}
