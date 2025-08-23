package kotlin;

import android.content.Context;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C36841l3;
import kotlin.C90434f;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lk1.C44156b;
import lk1.InterfaceC44157c;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesCreateTagForm;
import p658v0.C76975c;
import rz2.C66903q;
import tz2.AbstractC74583o;

/* compiled from: AffiliateUtils.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001aA\u0010\r\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcq1/j;", "bottomSheetDialogHelper", "Lkc/l9;", "createTagForm", "Lmd0/s7;", "clientContext", "Ljj1/b4;", "affiliateViewModel", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "Lmd0/u40;", "context", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcq1/j;Lkc/l9;Lmd0/s7;Ljj1/b4;Lmd0/v9;Lmd0/u40;)V", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.l3 */
/* loaded from: classes18.dex */
public final class C36841l3 {

    /* compiled from: AffiliateUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jj1.l3$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AffiliatesCreateTagForm f141556d;

        /* renamed from: e */
        public final /* synthetic */ C20475j f141557e;

        /* renamed from: f */
        public final /* synthetic */ AffiliatesClientContextInput f141558f;

        /* renamed from: g */
        public final /* synthetic */ ContextInput f141559g;

        /* renamed from: h */
        public final /* synthetic */ AffiliatesCreateLinkRequestInput f141560h;

        /* renamed from: i */
        public final /* synthetic */ C36723b4 f141561i;

        public a(AffiliatesCreateTagForm affiliatesCreateTagForm, C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4) {
            this.f141556d = affiliatesCreateTagForm;
            this.f141557e = c20475j;
            this.f141558f = affiliatesClientContextInput;
            this.f141559g = contextInput;
            this.f141560h = affiliatesCreateLinkRequestInput;
            this.f141561i = c36723b4;
        }

        /* renamed from: i */
        public static final Unit m110330i(C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4) {
            C36734c3.f141119a.m109923i(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, true, false);
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m110331k(C20475j c20475j, AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, C36723b4 c36723b4, C36825ja c36825ja, InterfaceC44157c interfaceC44157c, Context context, AbstractC74583o abstractC74583o) {
            c20475j.m59708g();
            C36734c3.f141119a.m109926p(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, true, false, c36825ja, interfaceC44157c, context, abstractC74583o);
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m110332h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-414157083, i14, -1, "com.eg.shareduicomponents.affiliate.showAffiliateTagFormBottomSheet.<anonymous> (AffiliateUtils.kt:244)");
            }
            final C36825ja c36825ja = new C36825ja();
            final InterfaceC44157c interfaceC44157c = (InterfaceC44157c) interfaceC3048a.mo12231e(C44156b.m138993c());
            final Context context = (Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            final AbstractC74583o abstractC74583o = (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M());
            AffiliatesCreateTagForm affiliatesCreateTagForm = this.f141556d;
            if (affiliatesCreateTagForm != null) {
                final C20475j c20475j = this.f141557e;
                final AffiliatesClientContextInput affiliatesClientContextInput = this.f141558f;
                final ContextInput contextInput = this.f141559g;
                final AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.f141560h;
                final C36723b4 c36723b4 = this.f141561i;
                interfaceC3048a.mo12271u(1001046083);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(c20475j) | interfaceC3048a.mo12203Q(affiliatesClientContextInput) | interfaceC3048a.mo12203Q(contextInput) | interfaceC3048a.mo12203Q(affiliatesCreateLinkRequestInput) | interfaceC3048a.mo12203Q(c36723b4);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj = new Function0() { // from class: jj1.j3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36841l3.a.m110330i(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4);
                        }
                    };
                    interfaceC3048a.mo12187I(obj);
                    objMo12199O = obj;
                }
                Function0 function0 = (Function0) objMo12199O;
                interfaceC3048a.mo12262r();
                interfaceC3048a.mo12271u(1001064361);
                boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c20475j) | interfaceC3048a.mo12203Q(affiliatesClientContextInput) | interfaceC3048a.mo12203Q(contextInput) | interfaceC3048a.mo12203Q(affiliatesCreateLinkRequestInput) | interfaceC3048a.mo12203Q(c36723b4) | interfaceC3048a.mo12268t(c36825ja) | interfaceC3048a.mo12203Q(interfaceC44157c) | interfaceC3048a.mo12203Q(context) | interfaceC3048a.mo12203Q(abstractC74583o);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    Object obj2 = new Function0() { // from class: jj1.k3
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C36841l3.a.m110331k(c20475j, affiliatesClientContextInput, contextInput, affiliatesCreateLinkRequestInput, c36723b4, c36825ja, interfaceC44157c, context, abstractC74583o);
                        }
                    };
                    interfaceC3048a.mo12187I(obj2);
                    objMo12199O2 = obj2;
                }
                interfaceC3048a.mo12262r();
                C90434f.m194612g(function0, (Function0) objMo12199O2, affiliatesCreateTagForm, affiliatesClientContextInput, affiliatesCreateLinkRequestInput, c36723b4, c20475j, interfaceC3048a, C20475j.f70343e << 18);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m110332h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: a */
    public static final void m110327a(@NotNull C20475j bottomSheetDialogHelper, AffiliatesCreateTagForm affiliatesCreateTagForm, @NotNull AffiliatesClientContextInput clientContext, @NotNull C36723b4 affiliateViewModel, @NotNull AffiliatesCreateLinkRequestInput request, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(clientContext, "clientContext");
        Intrinsics.checkNotNullParameter(affiliateViewModel, "affiliateViewModel");
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(context, "context");
        C20475j.m59705i(bottomSheetDialogHelper, new BottomSheetDialogData(null, C76975c.m241306c(-414157083, true, new a(affiliatesCreateTagForm, bottomSheetDialogHelper, clientContext, context, request, affiliateViewModel)), 0, 5, null), false, false, 2, null);
    }
}
