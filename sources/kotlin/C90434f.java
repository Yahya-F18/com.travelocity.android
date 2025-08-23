package kotlin;

import android.content.res.Configuration;
import androidx.compose.foundation.C2258n;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.InterfaceC3514p2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.C20475j;
import kotlin.C36723b4;
import kotlin.C36734c3;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90434f;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p317ic.CreateAffiliateTagMutation;
import p378kc.AffiliatesCreateAffiliateTagSuccessResponse;
import p378kc.AffiliatesCreateTagForm;
import p396l2.C42759h;
import p658v0.C76975c;
import p662v4.C77246a;
import rz2.C66892f0;
import rz2.C66903q;
import sk1.AffiliateTagModel;
import sk1.LodgingLinkSheetSuccessModel;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import za3.C87004d;

/* compiled from: AffiliateTagBottomSheet.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aU\u0010\u000e\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aO\u0010\u0012\u001a\u00020\u00012\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0017\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkotlin/Function0;", "", "onSheetClosed", "onViewStats", "Lkc/l9;", "createTagForm", "Lmd0/s7;", "clientContext", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Ljj1/b4;", "affiliateViewModel", "Lcq1/j;", "bottomSheetDialogHelper", "g", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkc/l9;Lmd0/s7;Lmd0/v9;Ljj1/b4;Lcq1/j;Landroidx/compose/runtime/a;I)V", "Lmd0/u40;", "context", "e", "(Lkc/l9;Lkotlin/jvm/functions/Function0;Lmd0/u40;Lmd0/s7;Lmd0/v9;Ljj1/b4;Lcq1/j;Landroidx/compose/runtime/a;I)V", "j", "(Ljj1/b4;Landroidx/compose/runtime/a;I)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qj1.f, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90434f {

    /* compiled from: AffiliateTagBottomSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qj1.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f248903d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f248904e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3514p2 f248905f;

        /* renamed from: g */
        public final /* synthetic */ AffiliatesCreateTagForm f248906g;

        /* renamed from: h */
        public final /* synthetic */ ContextInput f248907h;

        /* renamed from: i */
        public final /* synthetic */ AffiliatesClientContextInput f248908i;

        /* renamed from: j */
        public final /* synthetic */ AffiliatesCreateLinkRequestInput f248909j;

        /* renamed from: k */
        public final /* synthetic */ C36723b4 f248910k;

        /* renamed from: l */
        public final /* synthetic */ C20475j f248911l;

        public a(Function0<Unit> function0, Function0<Unit> function02, InterfaceC3514p2 interfaceC3514p2, AffiliatesCreateTagForm affiliatesCreateTagForm, ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, C20475j c20475j) {
            this.f248903d = function0;
            this.f248904e = function02;
            this.f248905f = interfaceC3514p2;
            this.f248906g = affiliatesCreateTagForm;
            this.f248907h = contextInput;
            this.f248908i = affiliatesClientContextInput;
            this.f248909j = affiliatesCreateLinkRequestInput;
            this.f248910k = c36723b4;
            this.f248911l = c20475j;
        }

        /* renamed from: h */
        public static final Unit m194619h(InterfaceC3514p2 interfaceC3514p2) {
            if (interfaceC3514p2 != null) {
                interfaceC3514p2.mo14995b();
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m194620g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(865082043, i14, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagBottomSheet.<anonymous> (AffiliateTagBottomSheet.kt:57)");
            }
            int i15 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenHeightDp;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(companion, C42759h.m134762p(i15 - C18518c.f60317a.m48509y5(interfaceC3048a, C18518c.f60318b))), 0.0f, 1, null), "bottom_sheet_column_test_tag");
            Function0<Unit> function0 = this.f248903d;
            Function0<Unit> function02 = this.f248904e;
            final InterfaceC3514p2 interfaceC3514p2 = this.f248905f;
            AffiliatesCreateTagForm affiliatesCreateTagForm = this.f248906g;
            ContextInput contextInput = this.f248907h;
            AffiliatesClientContextInput affiliatesClientContextInput = this.f248908i;
            AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.f248909j;
            C36723b4 c36723b4 = this.f248910k;
            C20475j c20475j = this.f248911l;
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C90436r.m194643d(function0, function02, interfaceC3048a, 0);
            interfaceC3048a.mo12271u(362160283);
            boolean zMo12268t = interfaceC3048a.mo12268t(interfaceC3514p2);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qj1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90434f.a.m194619h(interfaceC3514p2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM8471d = C2258n.m8471d(companion, false, null, null, (Function0) objMo12199O, 7, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM8471d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C90434f.m194610e(affiliatesCreateTagForm, function0, contextInput, affiliatesClientContextInput, affiliatesCreateLinkRequestInput, c36723b4, c20475j, interfaceC3048a, C20475j.f70343e << 18);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m194620g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m194610e(final AffiliatesCreateTagForm affiliatesCreateTagForm, final Function0<Unit> function0, final ContextInput contextInput, final AffiliatesClientContextInput affiliatesClientContextInput, final AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, final C36723b4 c36723b4, final C20475j c20475j, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function0<Unit> function02;
        ContextInput contextInput2;
        AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput2;
        int i16;
        InterfaceC53426d3 interfaceC53426d3;
        InterfaceC3048a interfaceC3048a2;
        AffiliatesCreateAffiliateTagSuccessResponse affiliatesCreateAffiliateTagSuccessResponse;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1853056858);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        } else {
            function02 = function0;
        }
        if ((i14 & 384) == 0) {
            contextInput2 = contextInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(contextInput2) ? 256 : 128;
        } else {
            contextInput2 = contextInput;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesClientContextInput) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            affiliatesCreateLinkRequestInput2 = affiliatesCreateLinkRequestInput;
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateLinkRequestInput2) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            affiliatesCreateLinkRequestInput2 = affiliatesCreateLinkRequestInput;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c36723b4) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (2097152 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(c20475j) : interfaceC3048aMo12172C.mo12203Q(c20475j) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1853056858, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateBottomSheetContent (AffiliateTagBottomSheet.kt:100)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(c36723b4.m109753B3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            interfaceC3048aMo12172C.mo12271u(-1096242513);
            if (affiliatesCreateTagForm == null) {
                interfaceC53426d3 = interfaceC53426d3M242495c;
                i16 = i15;
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                i16 = i15;
                C90435n.m194630j(function02, contextInput2, affiliatesCreateTagForm, affiliatesClientContextInput, interfaceC53426d3M242495c, c36723b4, affiliatesCreateLinkRequestInput2.m161056a(), interfaceC3048aMo12172C, ((i15 >> 3) & WebSocketProtocol.PAYLOAD_SHORT) | (i15 & 7168) | (458752 & i15));
                interfaceC53426d3 = interfaceC53426d3M242495c;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a2.mo12262r();
            m194615j(c36723b4, interfaceC3048a2, (i16 >> 15) & 14);
            if (((AffiliateTagModel) interfaceC53426d3.getValue()).getIsErrorGenerated()) {
                C62474b0.m194604k(interfaceC3048a2, 0);
            }
            if (((AffiliateTagModel) interfaceC53426d3.getValue()).getIsTaggedEnabled()) {
                CreateAffiliateTagMutation.CreateAffiliateTag response = ((AffiliateTagModel) interfaceC53426d3.getValue()).getResponse();
                if (response != null && (affiliatesCreateAffiliateTagSuccessResponse = response.getAffiliatesCreateAffiliateTagSuccessResponse()) != null) {
                    LodgingLinkSheetSuccessModel lodgingLinkSheetSuccessModelData = c36723b4.getLodgingLinkSheetSuccessModelData();
                    AffiliatesCreateAffiliateTagSuccessResponse.CustomLinkForm customLinkForm = affiliatesCreateAffiliateTagSuccessResponse.getCustomLinkForm();
                    lodgingLinkSheetSuccessModelData.m215909k(customLinkForm != null ? customLinkForm.getAffiliatesCustomLinkForm() : null);
                    c36723b4.getLodgingLinkSheetSuccessModelData().m215910l(affiliatesCreateAffiliateTagSuccessResponse.getSwitch().getAffiliatesSwitch());
                }
                C36734c3.f141119a.m109923i(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, true, true);
                ((AffiliateTagModel) interfaceC53426d3.getValue()).m215895k(false);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90434f.m194611f(affiliatesCreateTagForm, function0, contextInput, affiliatesClientContextInput, affiliatesCreateLinkRequestInput, c36723b4, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m194611f(AffiliatesCreateTagForm affiliatesCreateTagForm, Function0 function0, ContextInput contextInput, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194610e(affiliatesCreateTagForm, function0, contextInput, affiliatesClientContextInput, affiliatesCreateLinkRequestInput, c36723b4, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m194612g(@NotNull final Function0<Unit> onSheetClosed, @NotNull final Function0<Unit> onViewStats, final AffiliatesCreateTagForm affiliatesCreateTagForm, @NotNull final AffiliatesClientContextInput clientContext, @NotNull final AffiliatesCreateLinkRequestInput request, @NotNull final C36723b4 affiliateViewModel, @NotNull final C20475j bottomSheetDialogHelper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onSheetClosed, "onSheetClosed");
        Intrinsics.checkNotNullParameter(onViewStats, "onViewStats");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(539649240);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onSheetClosed) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onViewStats) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliatesCreateTagForm) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(clientContext) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(request) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (2097152 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(539649240, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagBottomSheet (AffiliateTagBottomSheet.kt:45)");
            }
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            interfaceC3048aMo12172C.mo12271u(-1989445804);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qj1.a
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Boolean.valueOf(C90434f.m194613h((EnumC2743g2) obj));
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87004d.m273024e(new AbstractC7990d.c(false, C76975c.m241308e(865082043, true, new a(onSheetClosed, onViewStats, (InterfaceC3514p2) interfaceC3048aMo12172C.mo12231e(C3448c1.m14936q()), affiliatesCreateTagForm, C66892f0.m209675E(interfaceC3048aMo12172C, 0), clientContext, request, affiliateViewModel, bottomSheetDialogHelper), interfaceC3048aMo12172C, 54)), C3519q2.m15206a(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), "bottom_sheet_test_tag"), C2733e2.m10779j(enumC2743g2, null, (Function1) objMo12199O, false, interfaceC3048aMo12172C, 3462, 2), false, false, false, null, interfaceC3048aMo12172C, AbstractC7990d.c.f41033d | 24624 | (C2738f2.f14586e << 6), 104);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90434f.m194614i(onSheetClosed, onViewStats, affiliatesCreateTagForm, clientContext, request, affiliateViewModel, bottomSheetDialogHelper, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final boolean m194613h(EnumC2743g2 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return false;
    }

    /* renamed from: i */
    public static final Unit m194614i(Function0 function0, Function0 function02, AffiliatesCreateTagForm affiliatesCreateTagForm, AffiliatesClientContextInput affiliatesClientContextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194612g(function0, function02, affiliatesCreateTagForm, affiliatesClientContextInput, affiliatesCreateLinkRequestInput, c36723b4, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m194615j(@NotNull final C36723b4 affiliateViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-217700881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(affiliateViewModel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-217700881, i15, -1, "com.eg.shareduicomponents.affiliate.affiliateCreateTag.AffiliateTagStateCollector (AffiliateTagBottomSheet.kt:143)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(affiliateViewModel.m109753B3(), null, null, null, interfaceC3048aMo12172C, 0, 7);
            if (((AffiliateTagModel) interfaceC53426d3M242495c.getValue()).getIsLoading()) {
                interfaceC3048aMo12172C.mo12271u(2134667608);
                C62495w.m194653b(interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (((AffiliateTagModel) interfaceC53426d3M242495c.getValue()).getResponse() != null) {
                interfaceC3048aMo12172C.mo12271u(761599540);
                InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
                CreateAffiliateTagMutation.CreateAffiliateTag response = ((AffiliateTagModel) interfaceC53426d3M242495c.getValue()).getResponse();
                if (response != null) {
                    affiliateViewModel.m109781X3(interfaceC74590vM234673a, response);
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2134917437);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qj1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90434f.m194616k(affiliateViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m194616k(C36723b4 c36723b4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m194615j(c36723b4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
