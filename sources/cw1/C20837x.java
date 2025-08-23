package cw1;

import a03.C0083j;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.components.core.composables.C18432h;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import cw1.C20837x;
import ew1.InterfaceC25851a;
import ew1.InterfaceC25852b;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import jm.CommunicationPreferencesChannelSelectionForm;
import jm.CommunicationPreferencesURI;
import jm.CommunicationPreferencesUiBanner;
import jm.CommunicationPreferencesUiLinkAction;
import jm.UniversalProfileCategoryChannelButton;
import jm.UniversalProfileCategoryChannelsResponse;
import jm.UniversalProfileCommunicationPreferencesCheckBoxComponent;
import jm.UniversalProfileFormSubmitConfirmationDialog;
import ke.ClientSideAnalytics;
import ke.SelfReferencedURI;
import ke.UiBanner;
import kotlin.C53512x1;
import kotlin.C88668j0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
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
import md0.ContextInput;
import md0.ey4;
import md0.kl0;
import md0.m30;
import nd3.EnumC54971t;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77017b;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p689w1.EnumC78664a;
import qr1.C62963h;
import s72.C68042r;
import sb3.Option;
import tm.UniversalProfileHeading;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CommunicationPreferencesCategoryForm.kt */
@Metadata(m122959d1 = {"\u0000\u0088\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a=\u0010\u000b\u001a\u00020\n2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a9\u0010\u0013\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001b\u0010\u0019\u001a\u00020\u00182\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001b\u001a\u00020\u0016¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u001f\u0010!\u001a\u00020\n2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0003¢\u0006\u0004\b!\u0010\"\u001a%\u0010'\u001a\u00020\n2\u0006\u0010$\u001a\u00020#2\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\n0%H\u0003¢\u0006\u0004\b'\u0010(\u001a+\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010*\u001a\u00020)2\b\u0010,\u001a\u0004\u0018\u00010+2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b.\u0010/¨\u00062²\u0006\u000e\u00101\u001a\u0002008\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lhm/c$b;", "state", "Lew1/b;", "actionHandler", "Lmd0/ey4;", "subExperience", "Liz2/c;", "forceRefresh", "", "x", "(Ln0/d3;Lew1/b;Lmd0/ey4;Liz2/c;Landroidx/compose/runtime/a;II)V", "Ljm/t0;", "universalProfileCategoryChannelsResponse", "La03/j;", "sharedUIMutationsViewModel", "Lmd0/u40;", "context", "m", "(Ljm/t0;Lew1/b;La03/j;Lmd0/u40;Lmd0/ey4;Landroidx/compose/runtime/a;II)V", "", "Ljm/l$a;", "channelOptions", "Lcw1/a;", "H", "(Ljava/util/List;)Lcw1/a;", "channelOption", "Lmd0/m30;", "I", "(Ljm/l$a;)Lmd0/m30;", "", "title", "s", "(Ljava/lang/String;Lew1/b;Landroidx/compose/runtime/a;I)V", "Ljm/p0;", "updateButton", "Lkotlin/Function0;", "onClick", Defaults.ABLY_VERSION_PARAM, "(Ljm/p0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "tracking", "Ljm/i0;", "uiLinkAction", "Lwb3/a;", "F", "(Ltz2/v;Ljm/i0;Lew1/b;)Lwb3/a;", "", "networkUnavailable", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw1.x */
/* loaded from: classes18.dex */
public final class C20837x {

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UiBanner f71794d;

        public a(UiBanner uiBanner) {
            this.f71794d = uiBanner;
        }

        /* renamed from: a */
        public final void m60931a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Icon icon;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(745712981, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.CategoryFormContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationPreferencesCategoryForm.kt:205)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "communicationPreferencesCategoryFormUiBanner");
            AbstractC79142e bVar = Intrinsics.m123810e(this.f71794d.getFullWidth(), Boolean.TRUE) ? AbstractC79142e.a.f325978b : new AbstractC79142e.b(EnumC79139b.f325966e);
            String heading = this.f71794d.getHeading();
            String message = this.f71794d.getMessage();
            UiBanner.Icon icon2 = this.f71794d.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(1985116295);
            Integer numM195972m = token != null ? C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0) : null;
            interfaceC3048a.mo12262r();
            C18432h.m45947j(modifierM15206a, bVar, heading, message, numM195972m, null, null, interfaceC3048a, (AbstractC79142e.f325977a << 3) | 6, 96);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m60931a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ CommunicationPreferencesUiBanner f71795d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f71796e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC25852b f71797f;

        public b(CommunicationPreferencesUiBanner communicationPreferencesUiBanner, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b) {
            this.f71795d = communicationPreferencesUiBanner;
            this.f71796e = interfaceC74590v;
            this.f71797f = interfaceC25852b;
        }

        /* renamed from: a */
        public final void m60932a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Icon icon;
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(729689724, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.CategoryFormContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationPreferencesCategoryForm.kt:225)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "communicationPreferencesCategoryFormUiBanner");
            AbstractC79142e bVar = Intrinsics.m123810e(this.f71795d.getFullWidth(), Boolean.TRUE) ? AbstractC79142e.a.f325978b : new AbstractC79142e.b(EnumC79139b.f325966e);
            String heading = this.f71795d.getHeading();
            String message = this.f71795d.getMessage();
            CommunicationPreferencesUiBanner.Icon icon2 = this.f71795d.getIcon();
            String token = (icon2 == null || (icon = icon2.getIcon()) == null) ? null : icon.getToken();
            interfaceC3048a.mo12271u(682728454);
            Integer numM195972m = token == null ? null : C62963h.m195972m(token, "icon__", interfaceC3048a, 48, 0);
            interfaceC3048a.mo12262r();
            InterfaceC74590v interfaceC74590v = this.f71796e;
            CommunicationPreferencesUiBanner.Action action = (CommunicationPreferencesUiBanner.Action) CollectionsKt.firstOrNull(this.f71795d.m111100a());
            C18432h.m45947j(modifierM15206a, bVar, heading, message, numM195972m, C20837x.m60901F(interfaceC74590v, action != null ? action.getCommunicationPreferencesUiLinkAction() : null, this.f71797f), null, interfaceC3048a, (AbstractC79142e.f325977a << 3) | 6, 64);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m60932a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$c */
    public /* synthetic */ class c extends FunctionReferenceImpl implements Function2<EnumC78664a, CommunicationPreferencesChannelSelectionForm.ChannelOption, Unit> {
        public c(Object obj) {
            super(2, obj, C20805f0.class, "onCheckChanged", "onCheckChanged(Landroidx/compose/ui/state/ToggleableState;Lcom/bex/graphqlmodels/spinner/communicationPreferences/fragment/CommunicationPreferencesChannelSelectionForm$ChannelOption;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(EnumC78664a enumC78664a, CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption) {
            m60933r(enumC78664a, channelOption);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m60933r(EnumC78664a p04, CommunicationPreferencesChannelSelectionForm.ChannelOption p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            ((C20805f0) this.receiver).m60831E3(p04, p14);
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$d */
    public static final class d implements Function1<Option, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20805f0 f71798d;

        public d(C20805f0 c20805f0) {
            this.f71798d = c20805f0;
        }

        /* renamed from: a */
        public final void m60934a(Option result) {
            Intrinsics.checkNotNullParameter(result, "result");
            this.f71798d.m60843u3().setValue(result);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Option option) {
            m60934a(option);
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$e */
    public static final class e implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20805f0 f71799d;

        public e(C20805f0 c20805f0) {
            this.f71799d = c20805f0;
        }

        /* renamed from: a */
        public final void m60935a(String it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f71799d.m60845w3().setValue(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            m60935a(str);
            return Unit.f159932a;
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: cw1.x$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ UniversalProfileCategoryChannelsResponse f71800d;

        /* renamed from: e */
        public final /* synthetic */ C20805f0 f71801e;

        public f(UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse, C20805f0 c20805f0) {
            this.f71800d = universalProfileCategoryChannelsResponse;
            this.f71801e = c20805f0;
        }

        /* renamed from: h */
        public static final Unit m60937h(C20805f0 c20805f0) {
            c20805f0.m60835I3();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m60938g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(79330189, i14, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.CategoryFormContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CommunicationPreferencesCategoryForm.kt:271)");
            }
            UniversalProfileCategoryChannelButton universalProfileCategoryChannelButton = this.f71800d.getUpdateButton().getUniversalProfileCategoryChannelButton();
            interfaceC3048a.mo12271u(-1363604410);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f71801e);
            final C20805f0 c20805f0 = this.f71801e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cw1.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20837x.f.m60937h(c20805f0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C20837x.m60926v(universalProfileCategoryChannelButton, (Function0) objMo12199O, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m60938g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: cw1.x$g */
    public static final class g extends Lambda implements Function1 {

        /* renamed from: d */
        public static final g f71802d = new g();

        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((UniversalProfileCategoryChannelsResponse.CategoryChannel) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(UniversalProfileCategoryChannelsResponse.CategoryChannel categoryChannel) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: cw1.x$h */
    public static final class h extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f71803d;

        /* renamed from: e */
        public final /* synthetic */ List f71804e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function1 function1, List list) {
            super(1);
            this.f71803d = function1;
            this.f71804e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f71803d.invoke(this.f71804e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: cw1.x$i */
    public static final class i extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f71805d;

        /* renamed from: e */
        public final /* synthetic */ C20805f0 f71806e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List list, C20805f0 c20805f0) {
            super(4);
            this.f71805d = list;
            this.f71806e = c20805f0;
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
            UniversalProfileCategoryChannelsResponse.CategoryChannel categoryChannel = (UniversalProfileCategoryChannelsResponse.CategoryChannel) this.f71805d.get(i14);
            interfaceC3048a.mo12271u(676588993);
            interfaceC3048a.mo12271u(-1363647374);
            CommunicationPreferencesChannelSelectionForm communicationPreferencesChannelSelectionForm = categoryChannel.getCommunicationPreferencesChannelSelectionForm();
            UniversalProfileHeading universalProfileHeading = communicationPreferencesChannelSelectionForm.getHeading().getUniversalProfileHeading();
            SMSFormData sMSFormData = new SMSFormData(this.f71806e.m60843u3().getValue(), this.f71806e.m60845w3().getValue());
            List<CommunicationPreferencesChannelSelectionForm.ChannelOption> listM111171a = communicationPreferencesChannelSelectionForm.m111171a();
            interfaceC3048a.mo12271u(1985188103);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f71806e);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(this.f71806e);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Function2 function2 = (Function2) ((KFunction) objMo12199O);
            interfaceC3048a.mo12271u(1985190692);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(this.f71806e);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new d(this.f71806e);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            Function1 function1 = (Function1) objMo12199O2;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(1985196142);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(this.f71806e);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new e(this.f71806e);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C20814k.m60875r(null, universalProfileHeading, sMSFormData, listM111171a, function2, function1, (Function1) objMo12199O3, this.f71806e.m60846x3(), interfaceC3048a, 0, 1);
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$j */
    public /* synthetic */ class j extends FunctionReferenceImpl implements Function0<Unit> {
        public j(Object obj) {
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

    /* compiled from: CommunicationPreferencesCategoryForm.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw1.x$k */
    public /* synthetic */ class k extends FunctionReferenceImpl implements Function0<Unit> {
        public k(Object obj) {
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

    /* renamed from: A */
    public static final Unit m60896A(InterfaceC35841c interfaceC35841c, InterfaceC53449i1 interfaceC53449i1) {
        m60930z(interfaceC53449i1, false);
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m60897B(InterfaceC53449i1 interfaceC53449i1) {
        m60930z(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m60898C(InterfaceC53426d3 interfaceC53426d3, InterfaceC25852b interfaceC25852b, ey4 ey4Var, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m60928x(interfaceC53426d3, interfaceC25852b, ey4Var, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final AbstractC79138a m60901F(final InterfaceC74590v interfaceC74590v, CommunicationPreferencesUiLinkAction communicationPreferencesUiLinkAction, final InterfaceC25852b interfaceC25852b) {
        CommunicationPreferencesUiLinkAction.Analytics analytics;
        CommunicationPreferencesUiLinkAction.Resource resource;
        CommunicationPreferencesURI communicationPreferencesURI;
        SelfReferencedURI selfReferencedURI;
        String fragment = (communicationPreferencesUiLinkAction == null || (resource = communicationPreferencesUiLinkAction.getResource()) == null || (communicationPreferencesURI = resource.getCommunicationPreferencesURI()) == null || (selfReferencedURI = communicationPreferencesURI.getSelfReferencedURI()) == null) ? null : selfReferencedURI.getFragment();
        final ClientSideAnalytics clientSideAnalytics = (communicationPreferencesUiLinkAction == null || (analytics = communicationPreferencesUiLinkAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics();
        if (fragment == null || fragment.length() == 0) {
            return null;
        }
        return new AbstractC79138a.Link(new EGDSBannerLink(fragment, new Function0() { // from class: cw1.v
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C20837x.m60902G(interfaceC25852b, clientSideAnalytics, interfaceC74590v);
            }
        }));
    }

    /* renamed from: G */
    public static final Unit m60902G(InterfaceC25852b interfaceC25852b, ClientSideAnalytics clientSideAnalytics, InterfaceC74590v interfaceC74590v) {
        interfaceC25852b.handle(InterfaceC25851a.c.f93592a);
        if (clientSideAnalytics != null) {
            C68042r.m213549l(interfaceC74590v, clientSideAnalytics);
        }
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: H */
    public static final ChannelData m60903H(@NotNull List<CommunicationPreferencesChannelSelectionForm.ChannelOption> channelOptions) {
        UniversalProfileCommunicationPreferencesCheckBoxComponent universalProfileCommunicationPreferencesCheckBoxComponent;
        Intrinsics.checkNotNullParameter(channelOptions, "channelOptions");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = channelOptions.iterator();
        while (it.hasNext()) {
            m30 m30VarM60904I = m60904I((CommunicationPreferencesChannelSelectionForm.ChannelOption) it.next());
            if (m30VarM60904I != null) {
                arrayList.add(m30VarM60904I);
            }
        }
        CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption = (CommunicationPreferencesChannelSelectionForm.ChannelOption) CollectionsKt.m123365x0(channelOptions, 0);
        return new ChannelData((channelOption == null || (universalProfileCommunicationPreferencesCheckBoxComponent = channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent()) == null) ? null : universalProfileCommunicationPreferencesCheckBoxComponent.getCategoryType(), arrayList);
    }

    /* renamed from: I */
    public static final m30 m60904I(@NotNull CommunicationPreferencesChannelSelectionForm.ChannelOption channelOption) {
        Intrinsics.checkNotNullParameter(channelOption, "channelOption");
        if (Intrinsics.m123810e(channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent().getUniversalProfileBasicCheckBox().getCommPreferenceBasicCheckBox().getInput().getEgdsBasicCheckBox().getState().getRawValue(), kl0.f194392g.getRawValue())) {
            return channelOption.getUniversalProfileCommunicationPreferencesCheckBoxComponent().getChannelType();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x043a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x016b  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60917m(@org.jetbrains.annotations.NotNull final jm.UniversalProfileCategoryChannelsResponse r29, @org.jetbrains.annotations.NotNull final ew1.InterfaceC25852b r30, @org.jetbrains.annotations.NotNull final a03.C0083j r31, @org.jetbrains.annotations.NotNull final md0.ContextInput r32, md0.ey4 r33, androidx.compose.runtime.InterfaceC3048a r34, final int r35, final int r36) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1111
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw1.C20837x.m60917m(jm.t0, ew1.b, a03.j, md0.u40, md0.ey4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final String m60918n() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: o */
    public static final AbstractC4086d1 m60919o(ContextInput contextInput, InterfaceC25852b interfaceC25852b, C0083j c0083j, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v) {
        return new C20805f0(contextInput, interfaceC25852b, c0083j, interfaceC74589u, interfaceC74590v);
    }

    /* renamed from: p */
    public static final Unit m60920p(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241626a0(semantics, new C77017b(0, 0));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m60921q(C20805f0 c20805f0, UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse, UniversalProfileFormSubmitConfirmationDialog universalProfileFormSubmitConfirmationDialog, InterfaceC74590v interfaceC74590v, InterfaceC25852b interfaceC25852b, InterfaceC2252x LazyColumn) {
        UniversalProfileFormSubmitConfirmationDialog.PushDeviceSettings pushDeviceSettings;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        UiBanner value = c20805f0.m60844v3().getValue();
        if (value != null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(745712981, true, new a(value)), 3, null);
        } else {
            CommunicationPreferencesUiBanner communicationPreferencesUiBanner = (universalProfileFormSubmitConfirmationDialog == null || (pushDeviceSettings = universalProfileFormSubmitConfirmationDialog.getPushDeviceSettings()) == null) ? null : pushDeviceSettings.getCommunicationPreferencesUiBanner();
            if (communicationPreferencesUiBanner != null) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(729689724, true, new b(communicationPreferencesUiBanner, interfaceC74590v, interfaceC25852b)), 3, null);
            }
        }
        List<UniversalProfileCategoryChannelsResponse.CategoryChannel> listM111259a = universalProfileCategoryChannelsResponse.m111259a();
        LazyColumn.mo7967j(listM111259a.size(), null, new h(g.f71802d, listM111259a), C76975c.m241306c(-632812321, true, new i(listM111259a, c20805f0)));
        InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(79330189, true, new f(universalProfileCategoryChannelsResponse, c20805f0)), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m60922r(UniversalProfileCategoryChannelsResponse universalProfileCategoryChannelsResponse, InterfaceC25852b interfaceC25852b, C0083j c0083j, ContextInput contextInput, ey4 ey4Var, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m60917m(universalProfileCategoryChannelsResponse, interfaceC25852b, c0083j, contextInput, ey4Var, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m60923s(String str, final InterfaceC25852b interfaceC25852b, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-945958307);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC25852b) : interfaceC3048aMo12172C.mo12203Q(interfaceC25852b) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-945958307, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.CategoryFormToolbar (CommunicationPreferencesCategoryForm.kt:319)");
            }
            EnumC54971t enumC54971t = EnumC54971t.f217476f;
            boolean z14 = false;
            String strM223057b = C71330i.m223057b(C18376R.string.accessibility_close_button, interfaceC3048aMo12172C, 0);
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "headingToolbar");
            interfaceC3048aMo12172C.mo12271u(-1389575864);
            if ((i15 & 112) == 32 || ((i15 & 64) != 0 && interfaceC3048aMo12172C.mo12203Q(interfaceC25852b))) {
                z14 = true;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: cw1.w
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C20837x.m60924t(interfaceC25852b);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cw1.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20837x.m60925u(str2, interfaceC25852b, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m60924t(InterfaceC25852b interfaceC25852b) {
        interfaceC25852b.handle(InterfaceC25851a.b.f93591a);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m60925u(String str, InterfaceC25852b interfaceC25852b, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m60923s(str, interfaceC25852b, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m60926v(final UniversalProfileCategoryChannelButton universalProfileCategoryChannelButton, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(126495985);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(universalProfileCategoryChannelButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(126495985, i15, -1, "com.eg.shareduicomponents.customerprofile.communicationpreferences.categoryform.CategoryFormUpdateButton (CommunicationPreferencesCategoryForm.kt:335)");
            }
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340254h), null, universalProfileCategoryChannelButton.getButton().getEgdsButton().getPrimary(), false, false, false, null, 122, null), function0, C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), 0.0f, 1, null), "updateButton"), null, interfaceC3048aMo12172C, i15 & 112, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cw1.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20837x.m60927w(universalProfileCategoryChannelButton, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m60927w(UniversalProfileCategoryChannelButton universalProfileCategoryChannelButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60926v(universalProfileCategoryChannelButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:110:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0142  */
    /* renamed from: x */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60928x(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<hm.UniversalProfileCommsPrefsCategoryFormQuery.Data>> r13, @org.jetbrains.annotations.NotNull final ew1.InterfaceC25852b r14, @org.jetbrains.annotations.NotNull final md0.ey4 r15, iz2.InterfaceC35841c r16, androidx.compose.runtime.InterfaceC3048a r17, final int r18, final int r19) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 579
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw1.C20837x.m60928x(n0.d3, ew1.b, md0.ey4, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: y */
    public static final boolean m60929y(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: z */
    public static final void m60930z(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }
}
