package kotlin;

import android.content.res.Configuration;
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
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import gd3.EGDSIconSpotlightAttributes;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.Mark;
import ko2.C41022c;
import ko2.C41027h;
import ko2.EnumC41023d;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.uh1;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p415lq.UIGraphicFragment;
import p658v0.C76975c;
import pc3.EnumC59868b;
import q30.UILinkActionFragment;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EGDSImageRoundCorner;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import qc3.EnumC62202d;
import qc3.EnumC62203e;
import qr1.C62963h;
import qr1.C62970o;
import qr1.C62974s;
import re.EGDSOverlayButtonFragment;
import re.LoyaltyEgdsStandardLinkFragment;
import re.OnboardingButtonElementFragment;
import re.OneKeyClientSideAnalyticsFragment;
import re.OneKeyUIPrimaryButton;
import re.OneKeyUniversalOnboardingBrandAssetCollection;
import re.OneKeyUniversalOnboardingButton;
import re.OneKeyUniversalOnboardingButtonAction;
import re.OneKeyUniversalOnboardingButtonFragment;
import re.OneKeyUniversalOnboardingLinkFragment;
import re.OneKeyUniversalOnboardingOperationAction;
import re.OneKeyUniversalOnboardingPerkFragment;
import re.OneKeyUniversalOnboardingWelcomeScreen;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;

/* compiled from: OneKeyWelcomeScreenComponents.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a5\u0010\t\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u001f\u0010\u000b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a%\u0010\u0012\u001a\u00020\u00032\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u0010\u0011\u001a\u00020\u0010H\u0007¢\u0006\u0004\b\u0012\u0010\u0013\u001am\u0010\u001d\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0018\u001a\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001aK\u0010\"\u001a\u00020\u00032\u0006\u0010 \u001a\u00020\u001f2\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010!\u001a\u00020\u001f2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0003¢\u0006\u0004\b\"\u0010#\u001a5\u0010%\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b%\u0010\n\u001a%\u0010(\u001a\u00020\u00032\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\r2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b(\u0010)\u001a\u001f\u0010+\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020*2\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b+\u0010,¨\u0006-"}, m122960d2 = {"Lre/o70;", "data", "Lkotlin/Function0;", "", "onDismissIconClicked", "Ltz2/v;", "tracking", "Lko2/d;", "layoutType", "E", "(Lre/o70;Lkotlin/jvm/functions/Function0;Ltz2/v;Lko2/d;Landroidx/compose/runtime/a;I)V", "z", "(Lre/o70;Lko2/d;Landroidx/compose/runtime/a;I)V", "", "Lre/w50$b;", "brandList", "Landroidx/compose/ui/Modifier;", "modifier", "o", "(Ljava/util/List;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;I)V", "onPrimaryButtonClicked", "onTermsAndConditionsCLicked", "onPrivacyStatementCLicked", "Ljo2/h1;", "onboardingOperationService", "onMutationError", "Ln0/i1;", "", "buttonEnabledState", "B", "(Lre/o70;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljo2/h1;Lkotlin/jvm/functions/Function0;Ltz2/v;Ln0/i1;Landroidx/compose/runtime/a;I)V", "", "termsAndConditionsText", "privacyStatementText", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lre/o70;Ltz2/v;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "onLearnMoreLinkCLicked", "H", "Lre/o70$f;", "perks", "x", "(Ljava/util/List;Lko2/d;Landroidx/compose/runtime/a;I)V", "Lre/l70;", Defaults.ABLY_VERSION_PARAM, "(Lre/l70;Lko2/d;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jo2.w1 */
/* loaded from: classes2.dex */
public final class C37712w1 {

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0002\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", "invoke", "(Ljava/lang/Object;)Ljava/lang/Void;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: jo2.w1$a */
    public static final class a extends Lambda implements Function1 {

        /* renamed from: d */
        public static final a f144657d = new a();

        public a() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Object obj) {
            return invoke((OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo) obj);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Void invoke(OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo brandLogo) {
            return null;
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: jo2.w1$b */
    public static final class b extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ Function1 f144658d;

        /* renamed from: e */
        public final /* synthetic */ List f144659e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Function1 function1, List list) {
            super(1);
            this.f144658d = function1;
            this.f144659e = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return this.f144658d.invoke(this.f144659e.get(i14));
        }
    }

    /* compiled from: LazyDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/c;", "", "it", "", "invoke", "(Landroidx/compose/foundation/lazy/c;ILandroidx/compose/runtime/a;I)V", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: jo2.w1$c */
    public static final class c extends Lambda implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f144660d;

        /* renamed from: e */
        public final /* synthetic */ List f144661e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, List list2) {
            super(4);
            this.f144660d = list;
            this.f144661e = list2;
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            invoke(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }

        public final void invoke(@NotNull InterfaceC2082c interfaceC2082c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            int i16;
            String description;
            Mark mark;
            Mark mark2;
            Mark.Url url;
            HttpURI httpURI;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2082c) ? 4 : 2);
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
            OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo brandLogo = (OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo) this.f144660d.get(i14);
            interfaceC3048a.mo12271u(1359571055);
            List list = this.f144661e;
            UIGraphicFragment.OnMark onMark = ((OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo) list.get(list.indexOf(brandLogo))).getUIGraphicFragment().getOnMark();
            String value = (onMark == null || (mark2 = onMark.getMark()) == null || (url = mark2.getUrl()) == null || (httpURI = url.getHttpURI()) == null) ? null : httpURI.getValue();
            interfaceC3048a.mo12271u(1429333862);
            if (value != null) {
                AbstractC62206h.Remote remote = new AbstractC62206h.Remote(value, false, null, false, 12, null);
                List list2 = this.f144661e;
                UIGraphicFragment.OnMark onMark2 = ((OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo) list2.get(list2.indexOf(brandLogo))).getUIGraphicFragment().getOnMark();
                if (onMark2 == null || (mark = onMark2.getMark()) == null || (description = mark.getDescription()) == null) {
                    description = "";
                }
                String str = description;
                EnumC62201c enumC62201c = EnumC62201c.f247586d;
                EnumC62199a enumC62199a = EnumC62199a.f247576m;
                C18518c c18518c = C18518c.f60317a;
                int i17 = C18518c.f60318b;
                C18399a0.m45666b(remote, null, str, new AbstractC62205g.SizeValue(c18518c.m48239Q4(interfaceC3048a, i17), c18518c.m48127C4(interfaceC3048a, i17), null), enumC62199a, null, enumC62201c, 0, false, null, null, null, null, interfaceC3048a, 1597440, 0, 8098);
                C2049t1.m7612a(C2043r1.m7557A(Modifier.INSTANCE, c18518c.m48128C5(interfaceC3048a, i17)), interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* renamed from: A */
    public static final Unit m112740A(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112775z(oneKeyUniversalOnboardingWelcomeScreen, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m112741B(@NotNull final OneKeyUniversalOnboardingWelcomeScreen data, @NotNull final Function0<Unit> onPrimaryButtonClicked, @NotNull final Function0<Unit> onTermsAndConditionsCLicked, @NotNull final Function0<Unit> onPrivacyStatementCLicked, @NotNull final C37667h1 onboardingOperationService, @NotNull final Function0<Unit> onMutationError, @NotNull final InterfaceC74590v tracking, @NotNull final InterfaceC53449i1<Boolean> buttonEnabledState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object obj;
        C18518c c18518c;
        InterfaceC3048a interfaceC3048a2;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;
        OneKeyUniversalOnboardingLinkFragment.Link link;
        LoyaltyEgdsStandardLinkFragment loyaltyEgdsStandardLinkFragment;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment2;
        OneKeyUniversalOnboardingLinkFragment.Link link2;
        LoyaltyEgdsStandardLinkFragment loyaltyEgdsStandardLinkFragment2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onTermsAndConditionsCLicked, "onTermsAndConditionsCLicked");
        Intrinsics.checkNotNullParameter(onPrivacyStatementCLicked, "onPrivacyStatementCLicked");
        Intrinsics.checkNotNullParameter(onboardingOperationService, "onboardingOperationService");
        Intrinsics.checkNotNullParameter(onMutationError, "onMutationError");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(buttonEnabledState, "buttonEnabledState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1584361394);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onTermsAndConditionsCLicked) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onPrivacyStatementCLicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onboardingOperationService) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onMutationError) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(buttonEnabledState) ? 8388608 : 4194304;
        }
        if ((4793491 & i15) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1584361394, i15, -1, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenFooterSection (OneKeyWelcomeScreenComponents.kt:214)");
            }
            OneKeyUniversalOnboardingWelcomeScreen.TermsAndConditionsLink termsAndConditionsLink = data.getTermsAndConditionsLink();
            String primary = null;
            String text = (termsAndConditionsLink == null || (oneKeyUniversalOnboardingLinkFragment2 = termsAndConditionsLink.getOneKeyUniversalOnboardingLinkFragment()) == null || (link2 = oneKeyUniversalOnboardingLinkFragment2.getLink()) == null || (loyaltyEgdsStandardLinkFragment2 = link2.getLoyaltyEgdsStandardLinkFragment()) == null) ? null : loyaltyEgdsStandardLinkFragment2.getText();
            String str = text == null ? "" : text;
            OneKeyUniversalOnboardingWelcomeScreen.PrivacyLink privacyLink = data.getPrivacyLink();
            String text2 = (privacyLink == null || (oneKeyUniversalOnboardingLinkFragment = privacyLink.getOneKeyUniversalOnboardingLinkFragment()) == null || (link = oneKeyUniversalOnboardingLinkFragment.getLink()) == null || (loyaltyEgdsStandardLinkFragment = link.getLoyaltyEgdsStandardLinkFragment()) == null) ? null : loyaltyEgdsStandardLinkFragment.getText();
            String str2 = text2 == null ? "" : text2;
            String consentText = data.getConsentText();
            String str3 = consentText == null ? "" : consentText;
            OneKeyUIPrimaryButton oneKeyUIPrimaryButton = data.getPrimaryButton().getOneKeyUniversalOnboardingButton().getButton().getOneKeyUIPrimaryButton();
            if (oneKeyUIPrimaryButton != null) {
                primary = oneKeyUIPrimaryButton.getPrimary();
            }
            boolean zBooleanValue = buttonEnabledState.getValue().booleanValue();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c2 = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c2.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c2.m48144E5(interfaceC3048aMo12172C, i16), c18518c2.m48128C5(interfaceC3048aMo12172C, i16), 2, null), "WelcomeScreenPrimaryButton");
            interfaceC3048aMo12172C.mo12271u(-1097064899);
            boolean zMo12203Q = ((i15 & 458752) == 131072) | ((29360128 & i15) == 8388608) | interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(onboardingOperationService) | ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                c18518c = c18518c2;
                obj = new Function0() { // from class: jo2.i1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37712w1.m112742C(buttonEnabledState, data, onboardingOperationService, onMutationError, onPrimaryButtonClicked, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
            } else {
                obj = objMo12199O;
                c18518c = c18518c2;
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = i15;
            C41027h.m122895c(modifierM15206a, primary, zBooleanValue, (Function0) obj, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18465v0.m46468a(str3, new AbstractC52073a.b(EnumC52076d.f208148e, null, C33519j.INSTANCE.m99525a(), null, 10, null), C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 2, null), "WelcomeScreenConsentText"), 0, 0, null, interfaceC3048a2, AbstractC52073a.b.f208126f << 3, 56);
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048a2, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i18 = (i17 >> 3) & 112;
            int i19 = i17 << 6;
            m112767r(str, onTermsAndConditionsCLicked, data, tracking, str2, onPrivacyStatementCLicked, interfaceC3048a2, i18 | (i19 & 896) | ((i17 >> 9) & 7168) | (i19 & 458752));
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C37712w1.m112743D(data, onPrimaryButtonClicked, onTermsAndConditionsCLicked, onPrivacyStatementCLicked, onboardingOperationService, onMutationError, tracking, buttonEnabledState, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m112742C(InterfaceC53449i1 interfaceC53449i1, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, C37667h1 c37667h1, Function0 function0, Function0 function02, InterfaceC74590v interfaceC74590v) {
        String referrerId;
        String linkName;
        OneKeyUIPrimaryButton.Analytics analytics;
        OneKeyUniversalOnboardingButtonAction oneKeyUniversalOnboardingButtonAction;
        OneKeyUniversalOnboardingOperationAction oneKeyUniversalOnboardingOperationAction;
        interfaceC53449i1.setValue(Boolean.FALSE);
        OneKeyUniversalOnboardingButton.Action action = oneKeyUniversalOnboardingWelcomeScreen.getPrimaryButton().getOneKeyUniversalOnboardingButton().getAction();
        OneKeyClientSideAnalyticsFragment oneKeyClientSideAnalyticsFragment = null;
        String actionType = (action == null || (oneKeyUniversalOnboardingButtonAction = action.getOneKeyUniversalOnboardingButtonAction()) == null || (oneKeyUniversalOnboardingOperationAction = oneKeyUniversalOnboardingButtonAction.getOneKeyUniversalOnboardingOperationAction()) == null) ? null : oneKeyUniversalOnboardingOperationAction.getActionType();
        if (actionType != null) {
            c37667h1.m112702f(actionType, function0, function02);
        } else {
            function02.invoke();
        }
        OneKeyUIPrimaryButton oneKeyUIPrimaryButton = oneKeyUniversalOnboardingWelcomeScreen.getPrimaryButton().getOneKeyUniversalOnboardingButton().getButton().getOneKeyUIPrimaryButton();
        if (oneKeyUIPrimaryButton != null && (analytics = oneKeyUIPrimaryButton.getAnalytics()) != null) {
            oneKeyClientSideAnalyticsFragment = analytics.getOneKeyClientSideAnalyticsFragment();
        }
        String str = "";
        if (oneKeyClientSideAnalyticsFragment == null || (referrerId = oneKeyClientSideAnalyticsFragment.getReferrerId()) == null) {
            referrerId = "";
        }
        if (oneKeyClientSideAnalyticsFragment != null && (linkName = oneKeyClientSideAnalyticsFragment.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m112743D(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, Function0 function02, Function0 function03, C37667h1 c37667h1, Function0 function04, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112741B(oneKeyUniversalOnboardingWelcomeScreen, function0, function02, function03, c37667h1, function04, interfaceC74590v, interfaceC53449i1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m112744E(@NotNull OneKeyUniversalOnboardingWelcomeScreen data, @NotNull final Function0<Unit> onDismissIconClicked, @NotNull final InterfaceC74590v tracking, @NotNull final EnumC41023d layoutType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen;
        OneKeyUniversalOnboardingBrandAssetCollection oneKeyUniversalOnboardingBrandAssetCollection;
        OneKeyUniversalOnboardingButtonFragment oneKeyUniversalOnboardingButtonFragment;
        OneKeyUniversalOnboardingButtonFragment.Button button;
        OnboardingButtonElementFragment onboardingButtonElementFragment;
        OnboardingButtonElementFragment.OnEGDSOverlayButton onEGDSOverlayButton;
        EGDSOverlayButtonFragment eGDSOverlayButtonFragment;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismissIconClicked, "onDismissIconClicked");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-387177194);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismissIconClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(layoutType) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            oneKeyUniversalOnboardingWelcomeScreen = data;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-387177194, i15, -1, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenHeaderSection (OneKeyWelcomeScreenComponents.kt:67)");
            }
            OneKeyUniversalOnboardingWelcomeScreen.DismissButton dismissButton = data.getDismissButton();
            EGDSOverlayButtonFragment.Icon icon = (dismissButton == null || (oneKeyUniversalOnboardingButtonFragment = dismissButton.getOneKeyUniversalOnboardingButtonFragment()) == null || (button = oneKeyUniversalOnboardingButtonFragment.getButton()) == null || (onboardingButtonElementFragment = button.getOnboardingButtonElementFragment()) == null || (onEGDSOverlayButton = onboardingButtonElementFragment.getOnEGDSOverlayButton()) == null || (eGDSOverlayButtonFragment = onEGDSOverlayButton.getEGDSOverlayButtonFragment()) == null) ? null : eGDSOverlayButtonFragment.getIcon();
            OneKeyUniversalOnboardingWelcomeScreen.BrandAssets brandAssets = data.getBrandAssets();
            List<OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo> listM203566b = (brandAssets == null || (oneKeyUniversalOnboardingBrandAssetCollection = brandAssets.getOneKeyUniversalOnboardingBrandAssetCollection()) == null) ? null : oneKeyUniversalOnboardingBrandAssetCollection.m203566b();
            if (listM203566b == null) {
                listM203566b = C41063f.m123527n();
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "WelcomeScreenImage");
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(data.getHeroImage().getUrl(), false, null, false, 14, null);
            String description = data.getHeroImage().getDescription();
            EGDSImageRoundCorner eGDSImageRoundCorner = new EGDSImageRoundCorner(EnumC62203e.f247606g, C41062e.m123518e(EnumC62202d.f247593d));
            EGDSOverlayButtonFragment.Icon icon2 = icon;
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            EnumC41023d enumC41023d = EnumC41023d.f159817f;
            List<OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo> list = listM203566b;
            int i16 = i15;
            C18399a0.m45666b(remote, modifierM15206a, description, fillMaxWidth, layoutType == enumC41023d ? EnumC62199a.f247576m : EnumC62199a.f247575l, eGDSImageRoundCorner, enumC62201c, 0, false, null, null, null, null, interfaceC3048aMo12172C, 1769520, 0, 8064);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12812o());
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierMo7508d, c18518c.m48143E4(interfaceC3048aMo12172C, i17), c18518c.m48127C4(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 12, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(727361992);
            if (icon2 != null) {
                final EGDSOverlayButtonFragment.Analytics analytics = data.getDismissButton().getOneKeyUniversalOnboardingButtonFragment().getButton().getOnboardingButtonElementFragment().getOnEGDSOverlayButton().getEGDSOverlayButtonFragment().getAnalytics();
                Modifier modifierM15206a2 = C3519q2.m15206a(companion, "WelcomeScreenDismissIcon");
                interfaceC3048aMo12172C.mo12271u(-145085900);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12268t(analytics) | ((i16 & 112) == 32);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jo2.q1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37712w1.m112745F(tracking, analytics, onDismissIconClicked);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C41022c.m122885c(modifierM15206a2, (Function0) objMo12199O, icon2.getDescription(), interfaceC3048aMo12172C, 6, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7573h = C2043r1.m7573h(c2024l.mo7508d(companion, companion2.m12799b()), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(727400329);
            if (layoutType != enumC41023d) {
                oneKeyUniversalOnboardingWelcomeScreen = data;
                m112775z(oneKeyUniversalOnboardingWelcomeScreen, layoutType, interfaceC3048aMo12172C, (i16 & 14) | ((i16 >> 6) & 112));
            } else {
                oneKeyUniversalOnboardingWelcomeScreen = data;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(727404275);
            if (!list.isEmpty()) {
                m112764o(list, C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "WelcomeScreenBrandLogos"), interfaceC3048aMo12172C, 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen2 = oneKeyUniversalOnboardingWelcomeScreen;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112746G(oneKeyUniversalOnboardingWelcomeScreen2, onDismissIconClicked, tracking, layoutType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m112745F(InterfaceC74590v interfaceC74590v, EGDSOverlayButtonFragment.Analytics analytics, Function0 function0) {
        String referrerId;
        String linkName;
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m112746G(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112744E(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final void m112747H(@NotNull final OneKeyUniversalOnboardingWelcomeScreen data, @NotNull final Function0<Unit> onLearnMoreLinkCLicked, @NotNull InterfaceC74590v interfaceC74590v, @NotNull final EnumC41023d layoutType, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        float fM48152F5;
        InterfaceC3048a interfaceC3048a2;
        final InterfaceC74590v tracking = interfaceC74590v;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onLearnMoreLinkCLicked, "onLearnMoreLinkCLicked");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1322184434);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLearnMoreLinkCLicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(layoutType) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1322184434, i15, -1, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenMiddleSection (OneKeyWelcomeScreenComponents.kt:352)");
            }
            List<OneKeyUniversalOnboardingWelcomeScreen.Perk> listM202029g = data.m202029g();
            String text = data.getLearnMoreLink().getOneKeyUniversalOnboardingLinkFragment().getLink().getLoyaltyEgdsStandardLinkFragment().getText();
            EnumC41023d enumC41023d = EnumC41023d.f159815d;
            AbstractC52073a fVar = layoutType == enumC41023d ? new AbstractC52073a.f(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null) : new AbstractC52073a.g(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99525a(), null, 10, null);
            if (layoutType == EnumC41023d.f159817f) {
                interfaceC3048aMo12172C.mo12271u(781076983);
                m112775z(data, layoutType, interfaceC3048aMo12172C, (i15 & 14) | ((i15 >> 6) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(781131295);
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12262r();
            }
            int i16 = i15;
            String title = data.getTitle();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "WelcomeScreenTitle");
            if (layoutType == enumC41023d) {
                interfaceC3048aMo12172C.mo12271u(-667527708);
                fM48152F5 = C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b);
            } else {
                interfaceC3048aMo12172C.mo12271u(-667526876);
                fM48152F5 = C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b);
            }
            interfaceC3048aMo12172C.mo12262r();
            float f14 = fM48152F5;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            C18465v0.m46468a(title, fVar, C2043r1.m7573h(C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), f14, 2, null), 0.0f, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            interfaceC3048aMo12172C.mo12271u(-667521953);
            if (!listM202029g.isEmpty()) {
                m112773x(listM202029g, layoutType, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            Modifier modifierM15206a2 = C3519q2.m15206a(C2043r1.m7573h(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i17), 0.0f, 10, null), 0.0f, 1, null), "WelcomeScreenLearnMoreLink");
            interfaceC3048aMo12172C.mo12271u(-398757077);
            tracking = interfaceC74590v;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(data) | ((i16 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jo2.o1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37712w1.m112748I(onLearnMoreLinkCLicked, data, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C41027h.m122897e(modifierM15206a2, text, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112749J(data, onLearnMoreLinkCLicked, tracking, layoutType, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: I */
    public static final Unit m112748I(Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        UILinkActionFragment.Analytics analytics = oneKeyUniversalOnboardingWelcomeScreen.getLearnMoreLink().getOneKeyUniversalOnboardingLinkFragment().getLink().getLoyaltyEgdsStandardLinkFragment().getAction().getUILinkActionFragment().getAnalytics();
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(analytics.getLinkName(), analytics.getReferrerId(), vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final Unit m112749J(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112747H(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m112764o(@NotNull final List<OneKeyUniversalOnboardingBrandAssetCollection.BrandLogo> brandList, @NotNull final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(brandList, "brandList");
        Intrinsics.checkNotNullParameter(modifier, "modifier");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2026202849);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(brandList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2026202849, i15, -1, "com.eg.shareduicomponents.rowonboarding.BrandLogoList (OneKeyWelcomeScreenComponents.kt:175)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM7351n = C1998d1.m7351n(modifier, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48152F5(interfaceC3048aMo12172C, i16));
            C2008g.f fVarM7421b = C2008g.f10113a.m7421b();
            interfaceC3048aMo12172C.mo12271u(-338677851);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(brandList);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: jo2.j1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C37712w1.m112765p(brandList, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM7351n, null, null, false, fVarM7421b, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 24576, 238);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112766q(brandList, modifier, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m112765p(List list, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        LazyRow.mo7967j(list.size(), null, new b(a.f144657d, list), C76975c.m241306c(-632812321, true, new c(list, list)));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m112766q(List list, Modifier modifier, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112764o(list, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m112767r(final String str, final Function0<Unit> function0, final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, final InterfaceC74590v interfaceC74590v, final String str2, final Function0<Unit> function02, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String str3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-2114064688);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingWelcomeScreen) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            str3 = str2;
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            str3 = str2;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2114064688, i15, -1, "com.eg.shareduicomponents.rowonboarding.FooterLinkSection (OneKeyWelcomeScreenComponents.kt:294)");
            }
            EnumC72105i enumC72105i = EnumC72105i.f289075f;
            AbstractC72106j.c cVar = new AbstractC72106j.c(str, enumC72105i, false, false, 0.0f, 0, str, 60, null);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), 2, null), "WelcomeScreenTermsAndConditions");
            interfaceC3048aMo12172C.mo12271u(1749747162);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingWelcomeScreen) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: jo2.s1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37712w1.m112768s(function0, oneKeyUniversalOnboardingWelcomeScreen, interfaceC74590v);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            int i17 = AbstractC72106j.c.f289105k;
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048aMo12172C, i17, 8);
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "WelcomeScreenPrivacyStatement");
            AbstractC72106j.c cVar2 = new AbstractC72106j.c(str3, enumC72105i, false, false, 0.0f, 0, str2, 60, null);
            interfaceC3048aMo12172C.mo12271u(1749784493);
            boolean zMo12203Q2 = ((i15 & 458752) == 131072) | interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingWelcomeScreen) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: jo2.t1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C37712w1.m112769t(function02, oneKeyUniversalOnboardingWelcomeScreen, interfaceC74590v);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18409b0.m45711a(cVar2, modifierM15206a2, (Function0) objMo12199O2, false, interfaceC3048aMo12172C, i17 | 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112770u(str, function0, oneKeyUniversalOnboardingWelcomeScreen, interfaceC74590v, str2, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m112768s(Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, InterfaceC74590v interfaceC74590v) {
        String referrerId;
        String linkName;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;
        OneKeyUniversalOnboardingLinkFragment.Link link;
        LoyaltyEgdsStandardLinkFragment loyaltyEgdsStandardLinkFragment;
        LoyaltyEgdsStandardLinkFragment.Action action;
        UILinkActionFragment uILinkActionFragment;
        function0.invoke();
        OneKeyUniversalOnboardingWelcomeScreen.TermsAndConditionsLink termsAndConditionsLink = oneKeyUniversalOnboardingWelcomeScreen.getTermsAndConditionsLink();
        UILinkActionFragment.Analytics analytics = (termsAndConditionsLink == null || (oneKeyUniversalOnboardingLinkFragment = termsAndConditionsLink.getOneKeyUniversalOnboardingLinkFragment()) == null || (link = oneKeyUniversalOnboardingLinkFragment.getLink()) == null || (loyaltyEgdsStandardLinkFragment = link.getLoyaltyEgdsStandardLinkFragment()) == null || (action = loyaltyEgdsStandardLinkFragment.getAction()) == null || (uILinkActionFragment = action.getUILinkActionFragment()) == null) ? null : uILinkActionFragment.getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m112769t(Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, InterfaceC74590v interfaceC74590v) {
        String referrerId;
        String linkName;
        OneKeyUniversalOnboardingLinkFragment oneKeyUniversalOnboardingLinkFragment;
        OneKeyUniversalOnboardingLinkFragment.Link link;
        LoyaltyEgdsStandardLinkFragment loyaltyEgdsStandardLinkFragment;
        LoyaltyEgdsStandardLinkFragment.Action action;
        UILinkActionFragment uILinkActionFragment;
        function0.invoke();
        OneKeyUniversalOnboardingWelcomeScreen.PrivacyLink privacyLink = oneKeyUniversalOnboardingWelcomeScreen.getPrivacyLink();
        UILinkActionFragment.Analytics analytics = (privacyLink == null || (oneKeyUniversalOnboardingLinkFragment = privacyLink.getOneKeyUniversalOnboardingLinkFragment()) == null || (link = oneKeyUniversalOnboardingLinkFragment.getLink()) == null || (loyaltyEgdsStandardLinkFragment = link.getLoyaltyEgdsStandardLinkFragment()) == null || (action = loyaltyEgdsStandardLinkFragment.getAction()) == null || (uILinkActionFragment = action.getUILinkActionFragment()) == null) ? null : uILinkActionFragment.getAnalytics();
        String str = "";
        if (analytics == null || (referrerId = analytics.getReferrerId()) == null) {
            referrerId = "";
        }
        if (analytics != null && (linkName = analytics.getLinkName()) != null) {
            str = linkName;
        }
        C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(str, referrerId, vr0.f205000g));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m112770u(String str, Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, InterfaceC74590v interfaceC74590v, String str2, Function0 function02, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112767r(str, function0, oneKeyUniversalOnboardingWelcomeScreen, interfaceC74590v, str2, function02, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m112771v(final OneKeyUniversalOnboardingPerkFragment oneKeyUniversalOnboardingPerkFragment, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1535573479);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingPerkFragment) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1535573479, i15, -1, "com.eg.shareduicomponents.rowonboarding.IconText (OneKeyWelcomeScreenComponents.kt:454)");
            }
            float f14 = ((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).fontScale;
            EnumC41023d enumC41023d2 = EnumC41023d.f159815d;
            AbstractC52073a cVar = enumC41023d == enumC41023d2 ? new AbstractC52073a.c(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null) : new AbstractC52073a.d(EnumC52076d.f208149f, null, C33519j.INSTANCE.m99530f(), null, 10, null);
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            OneKeyUniversalOnboardingPerkFragment.Icon icon = oneKeyUniversalOnboardingPerkFragment.getIcon();
            Icon icon2 = icon != null ? icon.getIcon() : null;
            interfaceC3048aMo12172C.mo12271u(162274731);
            if (icon2 != null) {
                Integer numM195972m = C62963h.m195972m(icon2.getToken(), "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(162275171);
                if (numM195972m == null) {
                    numM195972m = C62963h.m195972m("icon__onekey", null, interfaceC3048aMo12172C, 6, 1);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(162278472);
                if (numM195972m != null && (f14 < 1.7f || enumC41023d != enumC41023d2)) {
                    EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = new EGDSIconSpotlightAttributes(numM195972m.intValue(), true, icon2.getDescription(), EnumC59868b.f237987i);
                    Modifier modifierM15206a = C3519q2.m15206a(companion, "IconTextIcon " + oneKeyUniversalOnboardingPerkFragment.getDescription());
                    C18518c c18518c = C18518c.f60317a;
                    int i16 = C18518c.f60318b;
                    C18472z.m46564b(eGDSIconSpotlightAttributes, C1998d1.m7348k(modifierM15206a, c18518c.m48469t5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0, 0);
                    C2049t1.m7612a(C2043r1.m7557A(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(oneKeyUniversalOnboardingPerkFragment.getDescription(), cVar, C3519q2.m15206a(companion, "IconTextText " + oneKeyUniversalOnboardingPerkFragment.getDescription()), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f208120e << 3, 56);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.m1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112772w(oneKeyUniversalOnboardingPerkFragment, enumC41023d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m112772w(OneKeyUniversalOnboardingPerkFragment oneKeyUniversalOnboardingPerkFragment, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112771v(oneKeyUniversalOnboardingPerkFragment, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m112773x(final List<OneKeyUniversalOnboardingWelcomeScreen.Perk> list, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14) {
        float fM48128C5;
        float fM48128C52;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(234864348);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(234864348, i15, -1, "com.eg.shareduicomponents.rowonboarding.ShowPerks (OneKeyWelcomeScreenComponents.kt:421)");
            }
            InterfaceC3070c.b bVarM12808k = InterfaceC3070c.INSTANCE.m12808k();
            Modifier.Companion companion = Modifier.INSTANCE;
            if (enumC41023d == EnumC41023d.f159815d) {
                interfaceC3048aMo12172C.mo12271u(-112085065);
                fM48128C5 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-112019593);
                fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                interfaceC3048aMo12172C.mo12262r();
            }
            float f14 = fM48128C5;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), f14, 2, null), "WelcomeScreenPerks");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), bVarM12808k, interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            interfaceC3048aMo12172C.mo12271u(964393738);
            int i17 = 0;
            for (Object obj : list) {
                int i18 = i17 + 1;
                if (i17 < 0) {
                    C41063f.m123537x();
                }
                m112771v(((OneKeyUniversalOnboardingWelcomeScreen.Perk) obj).getOneKeyUniversalOnboardingPerkFragment(), enumC41023d, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12271u(964399401);
                if (i17 < list.size() - 1) {
                    Modifier.Companion companion3 = Modifier.INSTANCE;
                    if (enumC41023d == EnumC41023d.f159815d) {
                        interfaceC3048aMo12172C.mo12271u(-2128301994);
                        fM48128C52 = C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b);
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-2128301162);
                        fM48128C52 = C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C2049t1.m7612a(C2043r1.m7574i(companion3, fM48128C52), interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = i18;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.l1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C37712w1.m112774y(list, enumC41023d, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m112774y(List list, EnumC41023d enumC41023d, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m112773x(list, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m112775z(final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        OneKeyUniversalOnboardingBrandAssetCollection oneKeyUniversalOnboardingBrandAssetCollection;
        OneKeyUniversalOnboardingBrandAssetCollection.AlternateTitleImage alternateTitleImage;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnMark onMark;
        Mark mark;
        OneKeyUniversalOnboardingBrandAssetCollection oneKeyUniversalOnboardingBrandAssetCollection2;
        OneKeyUniversalOnboardingBrandAssetCollection.TitleImage titleImage;
        UIGraphicFragment uIGraphicFragment2;
        UIGraphicFragment.OnMark onMark2;
        Mark mark2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(791519339);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingWelcomeScreen) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(791519339, i15, -1, "com.eg.shareduicomponents.rowonboarding.ShowTitleImage (OneKeyWelcomeScreenComponents.kt:143)");
            }
            boolean zM10476a = C2654u.m10476a(interfaceC3048aMo12172C, 0);
            OneKeyUniversalOnboardingWelcomeScreen.BrandAssets brandAssets = oneKeyUniversalOnboardingWelcomeScreen.getBrandAssets();
            C62970o c62970oM195998i = (brandAssets == null || (oneKeyUniversalOnboardingBrandAssetCollection2 = brandAssets.getOneKeyUniversalOnboardingBrandAssetCollection()) == null || (titleImage = oneKeyUniversalOnboardingBrandAssetCollection2.getTitleImage()) == null || (uIGraphicFragment2 = titleImage.getUIGraphicFragment()) == null || (onMark2 = uIGraphicFragment2.getOnMark()) == null || (mark2 = onMark2.getMark()) == null) ? null : C62974s.m195998i(mark2, uh1.XLARGE);
            OneKeyUniversalOnboardingWelcomeScreen.BrandAssets brandAssets2 = oneKeyUniversalOnboardingWelcomeScreen.getBrandAssets();
            C62970o c62970oM195998i2 = (brandAssets2 == null || (oneKeyUniversalOnboardingBrandAssetCollection = brandAssets2.getOneKeyUniversalOnboardingBrandAssetCollection()) == null || (alternateTitleImage = oneKeyUniversalOnboardingBrandAssetCollection.getAlternateTitleImage()) == null || (uIGraphicFragment = alternateTitleImage.getUIGraphicFragment()) == null || (onMark = uIGraphicFragment.getOnMark()) == null || (mark = onMark.getMark()) == null) ? null : C62974s.m195998i(mark, uh1.XLARGE);
            if (!zM10476a && enumC41023d == EnumC41023d.f159817f && c62970oM195998i2 != null) {
                c62970oM195998i = c62970oM195998i2;
            }
            if (c62970oM195998i != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7573h = C2043r1.m7573h(companion, 0.0f, 1, null);
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C62974s.m195993d(C3519q2.m15206a(C2043r1.m7574i(modifierM7573h, c18518c.m48460s4(interfaceC3048aMo12172C, i16)), "WelcomeScreenTitleImage"), c62970oM195998i, null, false, null, null, interfaceC3048aMo12172C, C62970o.f251191d << 3, 60);
                C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48152F5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.v1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37712w1.m112740A(oneKeyUniversalOnboardingWelcomeScreen, enumC41023d, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
