package bw1;

import android.content.res.Resources;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw1.C5475c;
import bw1.C7144r;
import bw1.InterfaceC7127a;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.cars.utils.ReqResponseLog;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.p063eg.shareduicomponents.customerprofile.C9139R;
import dw1.C23584b;
import dw1.C23593k;
import dw1.CommunicationPreferencesMessagingCardData;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsParagraph;
import ge.EgdsStandardMessagingCard;
import hm.BrandComponentsQuery;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import jm.CommunicationPreferencesAction;
import jm.CommunicationPreferencesBrandComponent;
import jm.CommunicationPreferencesMessagingCard;
import jm.CommunicationPreferencesOptionsComponent;
import jm.UniversalProfileBrandComponentResponse;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C88643b;
import kotlin.C88657f1;
import kotlin.C88668j0;
import kotlin.C88673l;
import kotlin.C88676m;
import kotlin.C88693r1;
import kotlin.C90465s0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.io0;
import md0.u30;
import md3.AbstractC52077e;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qq1.C62940u;
import qr1.C62963h;
import rz2.C66903q;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tm.UniversalProfileCommunicationPreferencesManageEmailAction;
import tm.UniversalProfileHeading;
import tm.UniversalProfileRedirectAction;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;

/* compiled from: BrandPreferences.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\u001a5\u0010\t\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a\u001f\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u001f\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u001b\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a!\u0010\u001f\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b\u001f\u0010 \u001a7\u0010%\u001a\u00020\b2\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\"\u001a\u00020!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\b0#H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020'2\b\b\u0002\u0010\u0018\u001a\u00020\u0017H\u0003¢\u0006\u0004\b)\u0010*\u001a\u001b\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00190+2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b,\u0010-\u001a\u001b\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00190+2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b.\u0010-¨\u00060²\u0006\u000e\u0010/\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhm/a$b;", "state", "Lbw1/b;", "actionHandler", "Liz2/c;", "forceRefresh", "", "q", "(Ln0/d3;Lbw1/b;Liz2/c;Landroidx/compose/runtime/a;II)V", "Ljm/m0;", ReqResponseLog.KEY_RESPONSE, "p", "(Ljm/m0;Lbw1/b;Landroidx/compose/runtime/a;I)V", "Ljm/d;", "communicationPreferencesBrandComponent", "D", "(Ljm/d;Lbw1/b;Landroidx/compose/runtime/a;I)V", "", "title", "L", "(Ljava/lang/String;Lbw1/b;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "Ljm/u;", "card", "A", "(Landroidx/compose/ui/Modifier;Ljm/u;Lbw1/b;Landroidx/compose/runtime/a;II)V", "Ltm/j8;", "heading", "J", "(Ltm/j8;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "isDisabled", "Lkotlin/Function0;", "onClick", "x", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lge/b8;", "messageBanner", "H", "(Lge/b8;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "", "T", "(Ljm/d;)Ljava/util/List;", "S", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw1.r */
/* loaded from: classes18.dex */
public final class C7144r {

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.r$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
        public a(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.r$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
        public b(Object obj) {
            super(0, obj, InterfaceC35841c.class, "invoke", "invoke()V", 0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ((InterfaceC35841c) this.receiver).invoke();
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.r$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardMessagingCard f37207d;

        public c(EgdsStandardMessagingCard egdsStandardMessagingCard) {
            this.f37207d = egdsStandardMessagingCard;
        }

        /* renamed from: a */
        public final void m30344a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-900464167, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandPreferences.kt:177)");
            }
            C7144r.m30305H(this.f37207d, C3519q2.m15206a(C1998d1.m7350m(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 1, null), "BrandPreferencesMessageBanner"), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m30344a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.r$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileHeading f37208d;

        public d(UniversalProfileHeading universalProfileHeading) {
            this.f37208d = universalProfileHeading;
        }

        /* renamed from: a */
        public final void m30345a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1656414844, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandPreferences.kt:187)");
            }
            C7144r.m30307J(this.f37208d, C3519q2.m15206a(Modifier.INSTANCE, "BrandPreferencesBookingsHeader"), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m30345a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw1.r$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileHeading f37209d;

        public e(UniversalProfileHeading universalProfileHeading) {
            this.f37209d = universalProfileHeading;
        }

        /* renamed from: a */
        public final void m30346a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1589180451, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BrandPreferences.kt:202)");
            }
            C7144r.m30307J(this.f37209d, C3519q2.m15206a(Modifier.INSTANCE, "BrandPreferencesShoppingHeader"), interfaceC3048a, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m30346a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bw1.r$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationPreferencesBrandComponent.ManageEmailPreferences f37210d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7128b f37211e;

        public f(CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences, InterfaceC7128b interfaceC7128b) {
            this.f37210d = manageEmailPreferences;
            this.f37211e = interfaceC7128b;
        }

        /* renamed from: h */
        public static final Unit m30348h(InterfaceC7128b interfaceC7128b, CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences) {
            String url;
            UniversalProfileCommunicationPreferencesManageEmailAction universalProfileCommunicationPreferencesManageEmailAction = manageEmailPreferences.getUniversalProfileStandardLinkManageEmail().getAction().getUniversalProfileCommunicationPreferencesManageEmailAction();
            if (universalProfileCommunicationPreferencesManageEmailAction == null || (url = universalProfileCommunicationPreferencesManageEmailAction.getUrl()) == null) {
                url = "";
            }
            interfaceC7128b.handle(new InterfaceC7127a.OpenWebView(url, u30.f201971n));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m30349g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(174743258, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection.<anonymous>.<anonymous>.<anonymous> (BrandPreferences.kt:216)");
            }
            final CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences = this.f37210d;
            if (manageEmailPreferences != null) {
                final InterfaceC7128b interfaceC7128b = this.f37211e;
                Modifier modifierM7352o = C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "ManageEmailPreferencesText"), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                String text = manageEmailPreferences.getUniversalProfileStandardLinkManageEmail().getText();
                boolean disabled = manageEmailPreferences.getUniversalProfileStandardLinkManageEmail().getDisabled();
                interfaceC3048a.mo12271u(-1861742154);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC7128b) | interfaceC3048a.mo12268t(manageEmailPreferences);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bw1.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7144r.f.m30348h(interfaceC7128b, manageEmailPreferences);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C7144r.m30341x(modifierM7352o, text, disabled, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m30349g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bw1.r$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement f37212d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7128b f37213e;

        public g(CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement, InterfaceC7128b interfaceC7128b) {
            this.f37212d = commPrefsPrivacyStatement;
            this.f37213e = interfaceC7128b;
        }

        /* renamed from: h */
        public static final Unit m30351h(InterfaceC7128b interfaceC7128b, CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement) {
            UniversalProfileRedirectAction universalProfileRedirectAction = commPrefsPrivacyStatement.getUniversalProfileStandardLink().getAction().getUniversalProfileRedirectAction();
            interfaceC7128b.handle(new InterfaceC7127a.OpenWebView(String.valueOf(universalProfileRedirectAction != null ? universalProfileRedirectAction.getLink() : null), u30.f201977t));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m30352g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1492345853, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection.<anonymous>.<anonymous>.<anonymous> (BrandPreferences.kt:235)");
            }
            final CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement = this.f37212d;
            if (commPrefsPrivacyStatement != null) {
                final InterfaceC7128b interfaceC7128b = this.f37213e;
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "PrivacyStatementText");
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 0.0f, c18518c.m48493w5(interfaceC3048a, i15), 5, null);
                String text = commPrefsPrivacyStatement.getUniversalProfileStandardLink().getText();
                boolean disabled = commPrefsPrivacyStatement.getUniversalProfileStandardLink().getDisabled();
                interfaceC3048a.mo12271u(-1861710381);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC7128b) | interfaceC3048a.mo12203Q(commPrefsPrivacyStatement);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: bw1.t
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7144r.g.m30351h(interfaceC7128b, commPrefsPrivacyStatement);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C7144r.m30341x(modifierM7352o, text, disabled, (Function0) objMo12199O, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m30352g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: bw1.r$h */
    public static final class h extends Lambda implements Function1 {

        /* renamed from: d */
        public static final h f37214d = new h();

        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((CommunicationPreferencesMessagingCard) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: bw1.r$i */
    public static final class i extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f37215d;

        /* renamed from: e */
        public final /* synthetic */ List f37216e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(Function1 function1, List list) {
            super(1);
            this.f37215d = function1;
            this.f37216e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f37215d.invoke(this.f37216e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: bw1.r$j */
    public static final class j extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f37217d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7128b f37218e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(List list, InterfaceC7128b interfaceC7128b) {
            super(4);
            this.f37217d = list;
            this.f37218e = interfaceC7128b;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard = (CommunicationPreferencesMessagingCard) this.f37217d.get(i14);
            interfaceC3048a.mo12271u(-578369180);
            C7144r.m30298A(C3519q2.m15206a(Modifier.INSTANCE, "BrandPreferencesBookingCard"), communicationPreferencesMessagingCard, this.f37218e, interfaceC3048a, 6, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: bw1.r$k */
    public static final class k extends Lambda implements Function1 {

        /* renamed from: d */
        public static final k f37219d = new k();

        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((CommunicationPreferencesMessagingCard) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: bw1.r$l */
    public static final class l extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f37220d;

        /* renamed from: e */
        public final /* synthetic */ List f37221e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(Function1 function1, List list) {
            super(1);
            this.f37220d = function1;
            this.f37221e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f37220d.invoke(this.f37221e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: bw1.r$m */
    public static final class m extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f37222d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC7128b f37223e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(List list, InterfaceC7128b interfaceC7128b) {
            super(4);
            this.f37222d = list;
            this.f37223e = interfaceC7128b;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            if ((i15 & 6) == 0) {
                i16 = (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2) | i15;
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-632812321, i16, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:152)");
            }
            CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard = (CommunicationPreferencesMessagingCard) this.f37222d.get(i14);
            interfaceC3048a.mo12271u(-577784861);
            C7144r.m30298A(C3519q2.m15206a(Modifier.INSTANCE, "BrandPreferencesShoppingCard"), communicationPreferencesMessagingCard, this.f37223e, interfaceC3048a, 6, 0);
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: BrandPreferences.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bw1.r$n */
    public static final class n implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardMessagingCard f37224d;

        public n(EgdsStandardMessagingCard egdsStandardMessagingCard) {
            this.f37224d = egdsStandardMessagingCard;
        }

        /* renamed from: a */
        public final void m30353a(InterfaceC2006f1 padding, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            EgdsStandardMessagingCard.OnIcon onIcon;
            Intrinsics.checkNotNullParameter(padding, "padding");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(padding) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(684407324, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesMessageBanner.<anonymous> (BrandPreferences.kt:339)");
            }
            Modifier modifierM7347j = C1998d1.m7347j(Modifier.INSTANCE, padding);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b));
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            EgdsStandardMessagingCard egdsStandardMessagingCard = this.f37224d;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7347j);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            EgdsStandardMessagingCard.Graphic graphic = egdsStandardMessagingCard.getGraphic();
            Icon icon = (graphic == null || (onIcon = graphic.getOnIcon()) == null) ? null : onIcon.getIcon();
            String id4 = icon != null ? icon.getId() : null;
            interfaceC3048a.mo12271u(25672293);
            Integer numM195972m = id4 == null ? null : C62963h.m195972m(id4, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(25673442);
            if (numM195972m != null) {
                C18472z.m46564b(new EGDSIconSpotlightAttributes(numM195972m.intValue(), false, icon.getDescription(), null, 8, null), null, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            C62940u.m195924b(null, null, true, null, null, 0, new EgdsParagraph(egdsStandardMessagingCard.getMessage(), io0.f193082h), interfaceC3048a, 384, 59);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m30353a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final void m30298A(Modifier modifier, final CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard, final InterfaceC7128b interfaceC7128b, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final Modifier modifier2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-60393254);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(communicationPreferencesMessagingCard) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC7128b) : interfaceC3048aMo12172C.mo12203Q(interfaceC7128b) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            Modifier modifier3 = modifier;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-60393254, i16, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCard (BrandPreferences.kt:277)");
            }
            CommunicationPreferencesMessagingCardData communicationPreferencesMessagingCardDataM69329a = C23584b.m69329a(communicationPreferencesMessagingCard.getCard().getEgdsStandardMessagingCard());
            interfaceC3048aMo12172C.mo12271u(-1713900448);
            boolean zMo12203Q = ((i16 & 896) == 256 || ((i16 & 512) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC7128b))) | interfaceC3048aMo12172C.mo12203Q(communicationPreferencesMessagingCard);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bw1.e
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7144r.m30299B(interfaceC7128b, communicationPreferencesMessagingCard);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C23593k.m69341l(communicationPreferencesMessagingCardDataM69329a, modifier3, (Function0) objMo12199O, interfaceC3048aMo12172C, (i16 << 3) & 112, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30300C(modifier2, communicationPreferencesMessagingCard, interfaceC7128b, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: B */
    public static final Unit m30299B(InterfaceC7128b interfaceC7128b, CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard) {
        CommunicationPreferencesAction communicationPreferencesAction;
        CommunicationPreferencesMessagingCard.Action action = communicationPreferencesMessagingCard.getAction();
        String redirectUrl = (action == null || (communicationPreferencesAction = action.getCommunicationPreferencesAction()) == null) ? null : communicationPreferencesAction.getRedirectUrl();
        if (redirectUrl == null) {
            redirectUrl = "";
        }
        interfaceC7128b.handle(new InterfaceC7127a.RoutingAction(redirectUrl, communicationPreferencesMessagingCard.getType(), communicationPreferencesMessagingCard.getCommPrefsBrandExperienceType()));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m30300C(Modifier modifier, CommunicationPreferencesMessagingCard communicationPreferencesMessagingCard, InterfaceC7128b interfaceC7128b, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30298A(modifier, communicationPreferencesMessagingCard, interfaceC7128b, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final void m30301D(final CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent, final InterfaceC7128b interfaceC7128b, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        CommunicationPreferencesOptionsComponent.Heading heading;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent2;
        CommunicationPreferencesOptionsComponent.Heading heading2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(832935150);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(communicationPreferencesBrandComponent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC7128b) : interfaceC3048aMo12172C.mo12203Q(interfaceC7128b) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(832935150, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesCardSection (BrandPreferences.kt:156)");
            }
            final CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement = communicationPreferencesBrandComponent.getCommPrefsPrivacyStatement();
            final CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences = communicationPreferencesBrandComponent.getManageEmailPreferences();
            CommunicationPreferencesBrandComponent.MessageBanner messageBanner = communicationPreferencesBrandComponent.getMessageBanner();
            EgdsStandardMessagingCard egdsStandardMessagingCard = messageBanner != null ? messageBanner.getEgdsStandardMessagingCard() : null;
            CommunicationPreferencesBrandComponent.Bookings bookings = communicationPreferencesBrandComponent.getBookings();
            UniversalProfileHeading universalProfileHeading = (bookings == null || (communicationPreferencesOptionsComponent2 = bookings.getCommunicationPreferencesOptionsComponent()) == null || (heading2 = communicationPreferencesOptionsComponent2.getHeading()) == null) ? null : heading2.getUniversalProfileHeading();
            CommunicationPreferencesBrandComponent.Shoppings shoppings = communicationPreferencesBrandComponent.getShoppings();
            UniversalProfileHeading universalProfileHeading2 = (shoppings == null || (communicationPreferencesOptionsComponent = shoppings.getCommunicationPreferencesOptionsComponent()) == null || (heading = communicationPreferencesOptionsComponent.getHeading()) == null) ? null : heading.getUniversalProfileHeading();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(-496818091);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: bw1.l
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7144r.m30302E((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), "BrandPreferencesLazyColumn");
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16));
            interfaceC3048aMo12172C.mo12271u(-496804868);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(egdsStandardMessagingCard) | interfaceC3048aMo12172C.mo12268t(universalProfileHeading) | interfaceC3048aMo12172C.mo12203Q(communicationPreferencesBrandComponent) | ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC7128b))) | interfaceC3048aMo12172C.mo12268t(universalProfileHeading2) | interfaceC3048aMo12172C.mo12268t(manageEmailPreferences) | interfaceC3048aMo12172C.mo12203Q(commPrefsPrivacyStatement);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                final EgdsStandardMessagingCard egdsStandardMessagingCard2 = egdsStandardMessagingCard;
                final UniversalProfileHeading universalProfileHeading3 = universalProfileHeading;
                final UniversalProfileHeading universalProfileHeading4 = universalProfileHeading2;
                Function1 function1 = new Function1() { // from class: bw1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C7144r.m30303F(egdsStandardMessagingCard2, universalProfileHeading3, communicationPreferencesBrandComponent, universalProfileHeading4, interfaceC7128b, manageEmailPreferences, commPrefsPrivacyStatement, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function1);
                objMo12199O2 = function1;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2080b.m7739a(modifierM7352o, null, null, false, fVarM7434o, null, null, false, (Function1) objMo12199O2, interfaceC3048a2, 0, 238);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30304G(communicationPreferencesBrandComponent, interfaceC7128b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: E */
    public static final Unit m30302E(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(0, 0));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m30303F(EgdsStandardMessagingCard egdsStandardMessagingCard, UniversalProfileHeading universalProfileHeading, CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent, UniversalProfileHeading universalProfileHeading2, InterfaceC7128b interfaceC7128b, CommunicationPreferencesBrandComponent.ManageEmailPreferences manageEmailPreferences, CommunicationPreferencesBrandComponent.CommPrefsPrivacyStatement commPrefsPrivacyStatement, InterfaceC2252x LazyColumn) {
        InterfaceC2252x interfaceC2252x;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (egdsStandardMessagingCard != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-900464167, true, new c(egdsStandardMessagingCard)), 3, null);
        }
        if (universalProfileHeading != null) {
            interfaceC2252x = LazyColumn;
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(-1656414844, true, new d(universalProfileHeading)), 3, null);
        } else {
            interfaceC2252x = LazyColumn;
        }
        List<CommunicationPreferencesMessagingCard> listM30316S = m30316S(communicationPreferencesBrandComponent);
        interfaceC2252x.mo7967j(listM30316S.size(), null, new i(h.f37214d, listM30316S), C76975c.m241306c(-632812321, true, new j(listM30316S, interfaceC7128b)));
        if (universalProfileHeading2 != null) {
            InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(1589180451, true, new e(universalProfileHeading2)), 3, null);
        }
        List<CommunicationPreferencesMessagingCard> listM30317T = m30317T(communicationPreferencesBrandComponent);
        interfaceC2252x.mo7967j(listM30317T.size(), null, new l(k.f37219d, listM30317T), C76975c.m241306c(-632812321, true, new m(listM30317T, interfaceC7128b)));
        InterfaceC2252x.m8447f(interfaceC2252x, null, null, C76975c.m241306c(174743258, true, new f(manageEmailPreferences, interfaceC7128b)), 3, null);
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1492345853, true, new g(commPrefsPrivacyStatement, interfaceC7128b)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m30304G(CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent, InterfaceC7128b interfaceC7128b, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m30301D(communicationPreferencesBrandComponent, interfaceC7128b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* renamed from: H */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m30305H(final ge.EgdsStandardMessagingCard r19, androidx.compose.p019ui.Modifier r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            r0 = r19
            r1 = r22
            r2 = r23
            r3 = 1183492894(0x468aab1e, float:17749.559)
            r4 = r21
            androidx.compose.runtime.a r15 = r4.mo12172C(r3)
            r4 = r2 & 1
            if (r4 == 0) goto L16
            r4 = r1 | 6
            goto L26
        L16:
            r4 = r1 & 6
            if (r4 != 0) goto L25
            boolean r4 = r15.mo12203Q(r0)
            if (r4 == 0) goto L22
            r4 = 4
            goto L23
        L22:
            r4 = 2
        L23:
            r4 = r4 | r1
            goto L26
        L25:
            r4 = r1
        L26:
            r5 = r2 & 2
            if (r5 == 0) goto L2f
            r4 = r4 | 48
        L2c:
            r6 = r20
            goto L41
        L2f:
            r6 = r1 & 48
            if (r6 != 0) goto L2c
            r6 = r20
            boolean r7 = r15.mo12268t(r6)
            if (r7 == 0) goto L3e
            r7 = 32
            goto L40
        L3e:
            r7 = 16
        L40:
            r4 = r4 | r7
        L41:
            r7 = r4 & 19
            r8 = 18
            if (r7 != r8) goto L53
            boolean r7 = r15.mo12229d()
            if (r7 != 0) goto L4e
            goto L53
        L4e:
            r15.mo12256p()
            r5 = r6
            goto L95
        L53:
            if (r5 == 0) goto L58
            androidx.compose.ui.Modifier$Companion r5 = androidx.compose.p019ui.Modifier.INSTANCE
            goto L59
        L58:
            r5 = r6
        L59:
            boolean r6 = androidx.compose.runtime.C3049b.m12463J()
            if (r6 == 0) goto L65
            r6 = -1
            java.lang.String r7 = "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesMessageBanner (BrandPreferences.kt:332)"
            androidx.compose.runtime.C3049b.m12472S(r3, r4, r6, r7)
        L65:
            sb3.b r7 = sb3.EnumC68177b.f272714f
            sb3.c r8 = sb3.EnumC68178c.f272727d
            bw1.r$n r3 = new bw1.r$n
            r3.<init>(r0)
            r6 = 54
            r9 = 684407324(0x28cb3a1c, float:2.2562728E-14)
            r10 = 1
            v0.a r14 = p658v0.C76975c.m241308e(r9, r10, r3, r15, r6)
            r3 = r4 & 112(0x70, float:1.57E-43)
            r3 = r3 | 27654(0x6c06, float:3.8752E-41)
            r17 = 6
            r18 = 996(0x3e4, float:1.396E-42)
            r4 = 1
            r6 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r16 = r3
            com.expediagroup.egds.components.core.composables.C18436j.m46020j(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18)
            boolean r3 = androidx.compose.runtime.C3049b.m12463J()
            if (r3 == 0) goto L95
            androidx.compose.runtime.C3049b.m12471R()
        L95:
            n0.i2 r3 = r15.mo12181F()
            if (r3 == 0) goto La3
            bw1.d r4 = new bw1.d
            r4.<init>()
            r3.mo12535a(r4)
        La3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: bw1.C7144r.m30305H(ge.b8, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: I */
    public static final Unit m30306I(EgdsStandardMessagingCard egdsStandardMessagingCard, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30305H(egdsStandardMessagingCard, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m30307J(UniversalProfileHeading universalProfileHeading, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final UniversalProfileHeading universalProfileHeading2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2099226305);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(universalProfileHeading) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            universalProfileHeading2 = universalProfileHeading;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2099226305, i16, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesSectionHeader (BrandPreferences.kt:298)");
            }
            universalProfileHeading2 = universalProfileHeading;
            C88657f1.m278549i(universalProfileHeading2, C1998d1.m7350m(modifier, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 1, null), AbstractC52077e.g.f208213b, null, null, interfaceC3048aMo12172C, (i16 & 14) | (AbstractC52077e.g.f208222k << 6), 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.q
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30308K(universalProfileHeading2, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: K */
    public static final Unit m30308K(UniversalProfileHeading universalProfileHeading, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30307J(universalProfileHeading, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final void m30309L(String str, final InterfaceC7128b interfaceC7128b, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1259700577);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC7128b) : interfaceC3048aMo12172C.mo12203Q(interfaceC7128b) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1259700577, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesToolbar (BrandPreferences.kt:260)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217475e;
            boolean z14 = false;
            String strM223057b = C71330i.m223057b(C9139R.string.back_button, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BrandPreferencesToolbar");
            interfaceC3048aMo12172C.mo12271u(504441887);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC7128b))) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bw1.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7144r.m30310M(interfaceC7128b);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C88668j0.m278594b(enumC54971t, strM223057b, (Function0) objMo12199O, str2, modifierM15206a, interfaceC3048aMo12172C, ((i15 << 9) & 7168) | 24582, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30311N(str2, interfaceC7128b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: M */
    public static final Unit m30310M(InterfaceC7128b interfaceC7128b) {
        interfaceC7128b.handle(InterfaceC7127a.a.f37154a);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m30311N(String str, InterfaceC7128b interfaceC7128b, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m30309L(str, interfaceC7128b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: S */
    public static final List<CommunicationPreferencesMessagingCard> m30316S(@NotNull CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent) {
        ArrayList arrayList;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        List<CommunicationPreferencesOptionsComponent.Option> listM111319b;
        Intrinsics.checkNotNullParameter(communicationPreferencesBrandComponent, "communicationPreferencesBrandComponent");
        CommunicationPreferencesBrandComponent.Bookings bookings = communicationPreferencesBrandComponent.getBookings();
        if (bookings == null || (communicationPreferencesOptionsComponent = bookings.getCommunicationPreferencesOptionsComponent()) == null || (listM111319b = communicationPreferencesOptionsComponent.m111319b()) == null) {
            arrayList = null;
        } else {
            List<CommunicationPreferencesOptionsComponent.Option> list = listM111319b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CommunicationPreferencesOptionsComponent.Option) it.next()).getCommunicationPreferencesMessagingCard());
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    @NotNull
    /* renamed from: T */
    public static final List<CommunicationPreferencesMessagingCard> m30317T(@NotNull CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent) {
        ArrayList arrayList;
        CommunicationPreferencesOptionsComponent communicationPreferencesOptionsComponent;
        List<CommunicationPreferencesOptionsComponent.Option> listM111319b;
        Intrinsics.checkNotNullParameter(communicationPreferencesBrandComponent, "communicationPreferencesBrandComponent");
        CommunicationPreferencesBrandComponent.Shoppings shoppings = communicationPreferencesBrandComponent.getShoppings();
        if (shoppings == null || (communicationPreferencesOptionsComponent = shoppings.getCommunicationPreferencesOptionsComponent()) == null || (listM111319b = communicationPreferencesOptionsComponent.m111319b()) == null) {
            arrayList = null;
        } else {
            List<CommunicationPreferencesOptionsComponent.Option> list = listM111319b;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((CommunicationPreferencesOptionsComponent.Option) it.next()).getCommunicationPreferencesMessagingCard());
            }
        }
        return arrayList == null ? C41063f.m123527n() : arrayList;
    }

    /* renamed from: p */
    public static final void m30333p(@NotNull final UniversalProfileBrandComponentResponse response, @NotNull final InterfaceC7128b actionHandler, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(458031810);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(response) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(458031810, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferences (BrandPreferences.kt:130)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7571f, 0.0f, 0.0f, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i16)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            CommunicationPreferencesBrandComponent communicationPreferencesBrandComponent = response.getCommunicationBrandPreferences().getCommunicationPreferencesBrandComponent();
            int i17 = i15 & 112;
            m30309L(communicationPreferencesBrandComponent.getTitle(), actionHandler, interfaceC3048aMo12172C, i17);
            m30301D(communicationPreferencesBrandComponent, actionHandler, interfaceC3048aMo12172C, i17);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30335r(response, actionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final void m30334q(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<BrandComponentsQuery.Data>> state, @NotNull final InterfaceC7128b actionHandler, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(actionHandler, "actionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1486939781);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(actionHandler) : interfaceC3048aMo12172C.mo12203Q(actionHandler) ? 32 : 16;
        }
        int i17 = i15 & 4;
        if (i17 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 256 : 128;
        }
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC35841c = C88676m.f366843a;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1486939781, i16, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferences (BrandPreferences.kt:75)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            AbstractC76863d<BrandComponentsQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                interfaceC3048aMo12172C.mo12271u(2028934485);
                UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse = ((BrandComponentsQuery.Data) ((AbstractC76863d.Success) value).mo240752a()).getUniversalProfile().getTravelerInformation().getUniversalProfileBrandComponentResponse();
                if (universalProfileBrandComponentResponse != null) {
                    interfaceC3048aMo12172C.mo12271u(2029087749);
                    C88643b.m278530f(C5475c.m25240c(universalProfileBrandComponentResponse), tracking);
                    m30333p(universalProfileBrandComponentResponse, actionHandler, interfaceC3048aMo12172C, i16 & 112);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(2029308004);
                    interfaceC3048aMo12172C.mo12271u(1728034617);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new a(interfaceC35841c);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C88693r1.m278635g("User Account Communications", tracking, (Function0) ((KFunction) objMo12199O), interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048aMo12172C.mo12271u(2029560220);
                C88673l.m278597b(null, interfaceC3048aMo12172C, 0, 1);
                interfaceC3048aMo12172C.mo12262r();
            } else if (value instanceof AbstractC76863d.Error) {
                interfaceC3048aMo12172C.mo12271u(2029647981);
                if (((AbstractC76863d.Error) value).getThrowable() instanceof ApolloNetworkException) {
                    interfaceC3048aMo12172C.mo12271u(2029699379);
                    interfaceC3048aMo12172C.mo12271u(1728043078);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
                    if (objMo12199O2 == companion.m12453a()) {
                        objMo12199O2 = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O2;
                    interfaceC3048aMo12172C.mo12262r();
                    if (m30336s(interfaceC53449i1)) {
                        interfaceC3048aMo12172C.mo12271u(1728052521);
                        boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                            objMo12199O3 = new Function0() { // from class: bw1.c
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C7144r.m30338u(interfaceC35841c, interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        Function0 function0 = (Function0) objMo12199O3;
                        interfaceC3048aMo12172C.mo12262r();
                        interfaceC3048aMo12172C.mo12271u(1728048599);
                        Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                        if (objMo12199O4 == companion.m12453a()) {
                            objMo12199O4 = new Function0() { // from class: bw1.i
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return C7144r.m30339v(interfaceC53449i1);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        C90465s0.m278640b(function0, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(2030213700);
                    interfaceC3048aMo12172C.mo12271u(1728063833);
                    boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
                    Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q3 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O5 = new b(interfaceC35841c);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C88693r1.m278635g("User Account Communications", tracking, (Function0) ((KFunction) objMo12199O5), interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                }
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(2030449083);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        final InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30340w(state, actionHandler, interfaceC35841c2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m30335r(UniversalProfileBrandComponentResponse universalProfileBrandComponentResponse, InterfaceC7128b interfaceC7128b, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m30333p(universalProfileBrandComponentResponse, interfaceC7128b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final boolean m30336s(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: t */
    public static final void m30337t(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: u */
    public static final Unit m30338u(InterfaceC35841c interfaceC35841c, InterfaceC53449i1 interfaceC53449i1) {
        m30337t(interfaceC53449i1, false);
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m30339v(InterfaceC53449i1 interfaceC53449i1) {
        m30337t(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m30340w(InterfaceC53426d3 interfaceC53426d3, InterfaceC7128b interfaceC7128b, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m30334q(interfaceC53426d3, interfaceC7128b, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m30341x(Modifier modifier, final String str, final boolean z14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        Modifier modifier2;
        int i16;
        String str2;
        final Modifier modifier3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1260120170);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2) | i14;
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
            str2 = str;
        } else {
            str2 = str;
            if ((i14 & 48) == 0) {
                i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
            }
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier3 = modifier2;
        } else {
            Modifier modifier4 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1260120170, i16, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.brandpreferences.BrandPreferencesBottomText (BrandPreferences.kt:312)");
            }
            AbstractC72106j.c cVar = new AbstractC72106j.c(str2, EnumC72105i.f289077h, false, !z14, 0.0f, 0, str, 52, null);
            interfaceC3048aMo12172C.mo12271u(-1375175266);
            boolean z15 = (i16 & 7168) == 2048;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: bw1.g
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C7144r.m30342y(function0);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar, modifier4, (Function0) objMo12199O, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | ((i16 << 3) & 112), 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier3 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: bw1.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7144r.m30343z(modifier3, str, z14, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m30342y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m30343z(Modifier modifier, String str, boolean z14, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m30341x(modifier, str, z14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
