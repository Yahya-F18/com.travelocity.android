package ki2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.cars.utils.CarConstants;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18430g0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.components.core.composables.C18472z;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.C9098x;
import gd3.EGDSIconSpotlightAttributes;
import ge.EgdsHeading;
import ge.EgdsParagraph;
import ge.EgdsSpannableText;
import ge.EgdsStandardLink;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UITertiaryButton;
import ke.UiLinkAction;
import ke.UiPrimaryButton;
import ke.UiSecondaryButton;
import ki2.C40525p;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import li2.InterfaceC44046b;
import md0.uh1;
import md0.vh1;
import md0.vr0;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p293hj.ManagedBannerContentQuery;
import p307i2.C33519j;
import p351jj.BannerCallToActionsFragment;
import p351jj.BannerClickActionsFragment;
import p351jj.BannerEGDSUnorderedListFragment;
import p374k8.C38858c;
import p659v1.C77024i;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import pc3.EnumC59868b;
import qq1.C62940u;
import qr1.C62963h;
import re.EgdsPlainTextFragment;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: CommonComponents.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a/\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\u000e\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\t2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001ag\u0010\u001a\u001a\u00020\u00052\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\u00102\b\b\u0002\u0010\u0015\u001a\u00020\u00122\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0017\u0018\u00010\u00162\u0014\b\u0002\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u001a\u0010\u001b\u001aK\u0010%\u001a\u00020\u00052\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"2\b\u0010$\u001a\u0004\u0018\u00010\u001cH\u0001¢\u0006\u0004\b%\u0010&\u001a=\u0010*\u001a\u00020\u00052\b\u0010\u001f\u001a\u0004\u0018\u00010\u001c2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020(2\b\u0010!\u001a\u0004\u0018\u00010 2\b\u0010#\u001a\u0004\u0018\u00010\"H\u0003¢\u0006\u0004\b*\u0010+\u001a=\u00104\u001a\u00020\u00052\u0006\u0010-\u001a\u00020,2\b\u0010/\u001a\u0004\u0018\u00010.2\u0006\u00101\u001a\u0002002\b\u00103\u001a\u0004\u0018\u0001022\b\b\u0002\u0010\r\u001a\u00020\fH\u0001¢\u0006\u0004\b4\u00105\u001a)\u0010;\u001a\u00020\u00052\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\b\u0010:\u001a\u0004\u0018\u000102H\u0002¢\u0006\u0004\b;\u0010<¨\u0006="}, m122960d2 = {"Ljj/p;", "Lmd3/c;", "theme", "Lkotlin/Function1;", "Lke/s3;", "", "onLinkClicked", "G", "(Ljj/p;Lmd3/c;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lhj/a$a;", "additionalInfo", "onAdditionalInfoClicked", "", "isInverse", "o", "(Lhj/a$a;Lkotlin/jvm/functions/Function1;ZLandroidx/compose/runtime/a;II)V", "Lge/g4;", "heading", "Landroidx/compose/ui/Modifier;", "headingModifier", "subHeading", "subHeadingModifier", "", "Ljj/m$a;", "description", "onContentLinkClicked", Defaults.ABLY_VERSION_PARAM, "(Lge/g4;Landroidx/compose/ui/Modifier;Lge/g4;Landroidx/compose/ui/Modifier;Ljava/util/List;Lkotlin/jvm/functions/Function1;Lmd3/c;Landroidx/compose/runtime/a;II)V", "", "markResource", "iconResource", MJExtensionShareKt.SHARE_TRIP_ICON_DESCRIPTION, "Lmd0/vh1;", "iconSpotlight", "Lmd0/uh1;", "iconSize", "markDescription", "z", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/vh1;Lmd0/uh1;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "testTag", "", "id", "y", "(Ljava/lang/String;Ljava/lang/String;ILmd0/vh1;Lmd0/uh1;Landroidx/compose/runtime/a;I)V", "Lhj/a$h;", "managedBannerContent", "Lli2/b;", "actionHandler", "Lk8/c;", "windowWidthSizeClass", "Ls72/s;", "managedBannerPageIdentity", "t", "(Lhj/a$h;Lli2/b;Lk8/c;Ls72/s;ZLandroidx/compose/runtime/a;II)V", "Ltz2/v;", "localTracking", "Ljj/f$a;", "bannerCTA", CarConstants.KEY_PAGE_IDENTITY, "J", "(Ltz2/v;Ljj/f$a;Ls72/s;)V", "managed-banners_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ki2.p */
/* loaded from: classes18.dex */
public final class C40525p {

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ki2.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f157738d;

        /* renamed from: e */
        public final /* synthetic */ UiPrimaryButton f157739e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44046b f157740f;

        /* renamed from: g */
        public final /* synthetic */ HttpURI f157741g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f157742h;

        /* renamed from: i */
        public final /* synthetic */ BannerCallToActionsFragment.Item f157743i;

        /* renamed from: j */
        public final /* synthetic */ UISPrimePageIdentity f157744j;

        public a(Modifier modifier, UiPrimaryButton uiPrimaryButton, InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f157738d = modifier;
            this.f157739e = uiPrimaryButton;
            this.f157740f = interfaceC44046b;
            this.f157741g = httpURI;
            this.f157742h = interfaceC74590v;
            this.f157743i = item;
            this.f157744j = uISPrimePageIdentity;
        }

        /* renamed from: h */
        public static final Unit m121705h(InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            if (interfaceC44046b != null) {
                interfaceC44046b.onButtonClicked(httpURI != null ? httpURI.getValue() : null);
            }
            C40525p.m121677J(interfaceC74590v, item, uISPrimePageIdentity);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121706g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1485230104, i14, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerCardActionSection.<anonymous>.<anonymous>.<anonymous> (CommonComponents.kt:295)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f157738d, "bannerPrimaryButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, this.f157739e.getPrimary(), false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(-1971256518);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f157740f) | interfaceC3048a.mo12203Q(this.f157741g) | interfaceC3048a.mo12203Q(this.f157742h) | interfaceC3048a.mo12203Q(this.f157743i) | interfaceC3048a.mo12203Q(this.f157744j);
            final InterfaceC44046b interfaceC44046b = this.f157740f;
            final HttpURI httpURI = this.f157741g;
            final InterfaceC74590v interfaceC74590v = this.f157742h;
            final BannerCallToActionsFragment.Item item = this.f157743i;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f157744j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ki2.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40525p.a.m121705h(interfaceC44046b, httpURI, interfaceC74590v, item, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121706g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ki2.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f157745d;

        /* renamed from: e */
        public final /* synthetic */ UITertiaryButton f157746e;

        /* renamed from: f */
        public final /* synthetic */ boolean f157747f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC44046b f157748g;

        /* renamed from: h */
        public final /* synthetic */ HttpURI f157749h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f157750i;

        /* renamed from: j */
        public final /* synthetic */ BannerCallToActionsFragment.Item f157751j;

        /* renamed from: k */
        public final /* synthetic */ UISPrimePageIdentity f157752k;

        public b(Modifier modifier, UITertiaryButton uITertiaryButton, boolean z14, InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f157745d = modifier;
            this.f157746e = uITertiaryButton;
            this.f157747f = z14;
            this.f157748g = interfaceC44046b;
            this.f157749h = httpURI;
            this.f157750i = interfaceC74590v;
            this.f157751j = item;
            this.f157752k = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m121708h(InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            if (interfaceC44046b != null) {
                interfaceC44046b.onButtonClicked(httpURI != null ? httpURI.getValue() : null);
            }
            C40525p.m121677J(interfaceC74590v, item, uISPrimePageIdentity);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121709g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1903532435, i14, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerCardActionSection.<anonymous>.<anonymous>.<anonymous> (CommonComponents.kt:313)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f157745d, "bannerTertiaryButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Tertiary(EnumC82438h.f340252f, null, 2, null), null, this.f157746e.getPrimary(), this.f157747f, false, false, null, 114, null);
            interfaceC3048a.mo12271u(-1971227462);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f157748g) | interfaceC3048a.mo12203Q(this.f157749h) | interfaceC3048a.mo12203Q(this.f157750i) | interfaceC3048a.mo12203Q(this.f157751j) | interfaceC3048a.mo12203Q(this.f157752k);
            final InterfaceC44046b interfaceC44046b = this.f157748g;
            final HttpURI httpURI = this.f157749h;
            final InterfaceC74590v interfaceC74590v = this.f157750i;
            final BannerCallToActionsFragment.Item item = this.f157751j;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f157752k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ki2.q
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40525p.b.m121708h(interfaceC44046b, httpURI, interfaceC74590v, item, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121709g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ki2.p$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Modifier f157753d;

        /* renamed from: e */
        public final /* synthetic */ UiSecondaryButton f157754e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44046b f157755f;

        /* renamed from: g */
        public final /* synthetic */ HttpURI f157756g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f157757h;

        /* renamed from: i */
        public final /* synthetic */ BannerCallToActionsFragment.Item f157758i;

        /* renamed from: j */
        public final /* synthetic */ UISPrimePageIdentity f157759j;

        public c(Modifier modifier, UiSecondaryButton uiSecondaryButton, InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f157753d = modifier;
            this.f157754e = uiSecondaryButton;
            this.f157755f = interfaceC44046b;
            this.f157756g = httpURI;
            this.f157757h = interfaceC74590v;
            this.f157758i = item;
            this.f157759j = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m121711h(InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            if (interfaceC44046b != null) {
                interfaceC44046b.onButtonClicked(httpURI != null ? httpURI.getValue() : null);
            }
            C40525p.m121677J(interfaceC74590v, item, uISPrimePageIdentity);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121712g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1424979182, i14, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerCardActionSection.<anonymous>.<anonymous>.<anonymous> (CommonComponents.kt:332)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(this.f157753d, "bannerSecondButton");
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, this.f157754e.getPrimary(), false, false, false, null, 122, null);
            interfaceC3048a.mo12271u(-1971199782);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f157755f) | interfaceC3048a.mo12203Q(this.f157756g) | interfaceC3048a.mo12203Q(this.f157757h) | interfaceC3048a.mo12203Q(this.f157758i) | interfaceC3048a.mo12203Q(this.f157759j);
            final InterfaceC44046b interfaceC44046b = this.f157755f;
            final HttpURI httpURI = this.f157756g;
            final InterfaceC74590v interfaceC74590v = this.f157757h;
            final BannerCallToActionsFragment.Item item = this.f157758i;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f157759j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ki2.r
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40525p.c.m121711h(interfaceC44046b, httpURI, interfaceC74590v, item, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121712g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CommonComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ki2.p$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EgdsStandardLink f157760d;

        /* renamed from: e */
        public final /* synthetic */ boolean f157761e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44046b f157762f;

        /* renamed from: g */
        public final /* synthetic */ HttpURI f157763g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f157764h;

        /* renamed from: i */
        public final /* synthetic */ BannerCallToActionsFragment.Item f157765i;

        /* renamed from: j */
        public final /* synthetic */ UISPrimePageIdentity f157766j;

        public d(EgdsStandardLink egdsStandardLink, boolean z14, InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f157760d = egdsStandardLink;
            this.f157761e = z14;
            this.f157762f = interfaceC44046b;
            this.f157763g = httpURI;
            this.f157764h = interfaceC74590v;
            this.f157765i = item;
            this.f157766j = uISPrimePageIdentity;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m121714h(InterfaceC44046b interfaceC44046b, HttpURI httpURI, InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
            if (interfaceC44046b != null) {
                interfaceC44046b.onLinkClicked(httpURI != null ? httpURI.getValue() : null);
            }
            C40525p.m121677J(interfaceC74590v, item, uISPrimePageIdentity);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m121715g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-832022559, i14, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerCardActionSection.<anonymous>.<anonymous>.<anonymous> (CommonComponents.kt:350)");
            }
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "bannerLink");
            AbstractC72106j.c cVar = new AbstractC72106j.c(this.f157760d.getText(), EnumC72105i.valueOf(this.f157760d.getLinkTextSize().getRawValue()), this.f157761e, false, 0.0f, 0, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(-1971171816);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f157762f) | interfaceC3048a.mo12203Q(this.f157763g) | interfaceC3048a.mo12203Q(this.f157764h) | interfaceC3048a.mo12203Q(this.f157765i) | interfaceC3048a.mo12203Q(this.f157766j);
            final InterfaceC44046b interfaceC44046b = this.f157762f;
            final HttpURI httpURI = this.f157763g;
            final InterfaceC74590v interfaceC74590v = this.f157764h;
            final BannerCallToActionsFragment.Item item = this.f157765i;
            final UISPrimePageIdentity uISPrimePageIdentity = this.f157766j;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: ki2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C40525p.d.m121714h(interfaceC44046b, httpURI, interfaceC74590v, item, uISPrimePageIdentity);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            C18409b0.m45711a(cVar, modifierM15206a, (Function0) objMo12199O, false, interfaceC3048a, AbstractC72106j.c.f289105k | 48, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m121715g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m121668A(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m121669B(String str, String str2, String str3, vh1 vh1Var, uh1 uh1Var, String str4, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121703z(str, str2, str3, vh1Var, uh1Var, str4, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m121670C(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m121671D(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241654o0(semantics, C77024i.INSTANCE.m241448d());
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m121672E(String str, String str2, int i14, vh1 vh1Var, uh1 uh1Var, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121702y(str, str2, i14, vh1Var, uh1Var, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m121674G(@NotNull final BannerEGDSUnorderedListFragment bannerEGDSUnorderedListFragment, @NotNull EnumC52075c enumC52075c, @NotNull final Function1<? super UiLinkAction, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        int i15;
        int i16;
        int i17;
        int i18;
        InterfaceC3048a interfaceC3048a3;
        final EnumC52075c theme = enumC52075c;
        Intrinsics.checkNotNullParameter(bannerEGDSUnorderedListFragment, "<this>");
        Intrinsics.checkNotNullParameter(theme, "theme");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1955703524);
        int i19 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(bannerEGDSUnorderedListFragment) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12268t(theme) ? 32 : 16;
        }
        int i24 = 256;
        if ((i14 & 384) == 0) {
            i19 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 256 : 128;
        }
        int i25 = i19;
        if ((i25 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1955703524, i25, -1, "com.eg.shareduicomponents.managedbanners.internal.toUnorderedList (CommonComponents.kt:73)");
            }
            for (BannerEGDSUnorderedListFragment.Item item : bannerEGDSUnorderedListFragment.m109659a()) {
                EgdsPlainTextFragment egdsPlainTextFragment = item.getEgdsListItemTextFragment().getEgdsPlainTextFragment();
                interfaceC3048aMo12172C.mo12271u(-2130335846);
                if (egdsPlainTextFragment == null) {
                    i16 = i24;
                    i15 = i25;
                } else {
                    i15 = i25;
                    InterfaceC3048a interfaceC3048a4 = interfaceC3048aMo12172C;
                    i16 = i24;
                    C18465v0.m46468a(egdsPlainTextFragment.getText(), new AbstractC52073a.c(null, theme, 0, null, 13, null), C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), "BannerDescriptionUnorderedListPlainText"), 0, 0, null, interfaceC3048a4, AbstractC52073a.c.f208127f << 3, 56);
                    interfaceC3048aMo12172C = interfaceC3048a4;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsHeading egdsHeading = item.getEgdsListItemTextFragment().getEgdsHeading();
                interfaceC3048aMo12172C.mo12271u(-2130324524);
                if (egdsHeading == null) {
                    i17 = i16;
                } else {
                    Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "BannerDescriptionUnorderedListHeading");
                    String text = egdsHeading.getText();
                    i17 = i16;
                    i15 = i15;
                    InterfaceC3048a interfaceC3048a5 = interfaceC3048aMo12172C;
                    C18465v0.m46468a(text, new AbstractC52073a.d(EnumC52076d.f208149f, enumC52075c, C33519j.INSTANCE.m99530f(), null, 8, null), modifierM15206a, 0, 0, null, interfaceC3048a5, (AbstractC52073a.d.f208128f << 3) | 384, 56);
                    interfaceC3048aMo12172C = interfaceC3048a5;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsSpannableText egdsSpannableText = item.getEgdsListItemTextFragment().getEgdsSpannableText();
                interfaceC3048aMo12172C.mo12271u(-2130311117);
                if (egdsSpannableText == null) {
                    i18 = i17;
                    theme = enumC52075c;
                } else {
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "BannerDescriptionUnorderedListSpannableText");
                    int i26 = i15;
                    int i27 = i17;
                    theme = enumC52075c;
                    AbstractC52073a.c cVar = new AbstractC52073a.c(null, theme, 0, null, 13, null);
                    interfaceC3048aMo12172C.mo12271u(1205854733);
                    boolean z14 = (i26 & 896) == i27;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ki2.a
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C40525p.m121675H(onLinkClicked, (AbstractC9070a) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    InterfaceC3048a interfaceC3048a6 = interfaceC3048aMo12172C;
                    i18 = i27;
                    i15 = i26;
                    C9098x.m35887w(egdsSpannableText, modifierM15206a2, null, cVar, null, null, (Function1) objMo12199O, interfaceC3048a6, (AbstractC52073a.c.f208127f << 9) | 48, 52);
                    interfaceC3048aMo12172C = interfaceC3048a6;
                }
                interfaceC3048aMo12172C.mo12262r();
                EgdsParagraph egdsParagraph = item.getEgdsListItemTextFragment().getEgdsParagraph();
                interfaceC3048aMo12172C.mo12271u(-2130295166);
                if (egdsParagraph == null) {
                    interfaceC3048a3 = interfaceC3048aMo12172C;
                } else {
                    InterfaceC3048a interfaceC3048a7 = interfaceC3048aMo12172C;
                    C62940u.m195924b(C3519q2.m15206a(Modifier.INSTANCE, "BannerDescriptionUnorderedListParagraph"), null, false, null, null, 0, egdsParagraph, interfaceC3048a7, 6, 62);
                    interfaceC3048a3 = interfaceC3048a7;
                }
                interfaceC3048a3.mo12262r();
                i24 = i18;
                i25 = i15;
                interfaceC3048aMo12172C = interfaceC3048a3;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ki2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40525p.m121676I(bannerEGDSUnorderedListFragment, theme, onLinkClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m121675H(Function1 function1, AbstractC9070a textAction) {
        Intrinsics.checkNotNullParameter(textAction, "textAction");
        if (textAction instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) textAction).getLink());
        }
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final Unit m121676I(BannerEGDSUnorderedListFragment bannerEGDSUnorderedListFragment, EnumC52075c enumC52075c, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m121674G(bannerEGDSUnorderedListFragment, enumC52075c, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: J */
    public static final void m121677J(InterfaceC74590v interfaceC74590v, BannerCallToActionsFragment.Item item, UISPrimePageIdentity uISPrimePageIdentity) {
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics;
        ClientSideAnalytics clientSideAnalytics;
        BannerClickActionsFragment.Action action = item.getBannerClickActionsFragment().getAction();
        if (action == null || (uiLinkAction = action.getUiLinkAction()) == null || (analytics = uiLinkAction.getAnalytics()) == null || (clientSideAnalytics = analytics.getClientSideAnalytics()) == null) {
            return;
        }
        String referrerId = clientSideAnalytics.getReferrerId();
        String linkName = clientSideAnalytics.getLinkName();
        vr0 eventType = clientSideAnalytics.getEventType();
        interfaceC74590v.trackEvent(referrerId, linkName, eventType != null ? eventType.getRawValue() : null, C68042r.m213547j(uISPrimePageIdentity, null, 1, null));
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:94:? A[RETURN, SYNTHETIC] */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121692o(@org.jetbrains.annotations.NotNull final p293hj.ManagedBannerContentQuery.AdditionalInfo r28, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r29, final boolean r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.C40525p.m121692o(hj.a$a, kotlin.jvm.functions.Function1, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m121693p(Function1 function1, AbstractC9070a textAction) {
        Intrinsics.checkNotNullParameter(textAction, "textAction");
        if (textAction instanceof AbstractC9070a.a) {
            function1.invoke(((AbstractC9070a.a) textAction).getLink());
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m121694q(Function1 function1, EgdsStandardLink egdsStandardLink) {
        function1.invoke(egdsStandardLink.getLinkAction().getUiLinkAction());
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m121695r(ManagedBannerContentQuery.AdditionalInfo additionalInfo, Function1 function1, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121692o(additionalInfo, function1, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m121696s(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:147:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x02a7  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f0  */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121697t(@org.jetbrains.annotations.NotNull final p293hj.ManagedBannerContentQuery.ManagedBannerContent r16, final li2.InterfaceC44046b r17, @org.jetbrains.annotations.NotNull final p374k8.C38858c r18, final s72.UISPrimePageIdentity r19, boolean r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 697
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.C40525p.m121697t(hj.a$h, li2.b, k8.c, s72.s, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m121698u(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, C38858c c38858c, UISPrimePageIdentity uISPrimePageIdentity, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121697t(managedBannerContent, interfaceC44046b, c38858c, uISPrimePageIdentity, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0121  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0135  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0241  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00fb  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m121699v(final ge.EgdsHeading r18, androidx.compose.p019ui.Modifier r19, final ge.EgdsHeading r20, androidx.compose.p019ui.Modifier r21, java.util.List<p351jj.BannerDescriptionFragment.Content> r22, kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r23, @org.jetbrains.annotations.NotNull final md3.EnumC52075c r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 592
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ki2.C40525p.m121699v(ge.g4, androidx.compose.ui.Modifier, ge.g4, androidx.compose.ui.Modifier, java.util.List, kotlin.jvm.functions.Function1, md3.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m121700w(UiLinkAction it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m121701x(EgdsHeading egdsHeading, Modifier modifier, EgdsHeading egdsHeading2, Modifier modifier2, List list, Function1 function1, EnumC52075c enumC52075c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m121699v(egdsHeading, modifier, egdsHeading2, modifier2, list, function1, enumC52075c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m121702y(final String str, final String str2, int i14, final vh1 vh1Var, final uh1 uh1Var, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        EnumC59868b enumC59868bValueOf;
        Unit unit;
        int i17;
        String rawValue;
        EnumC59867a enumC59867aValueOf;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1511667793);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12283y(i14) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(vh1Var) ? 2048 : 1024;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(uh1Var) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            i17 = i14;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1511667793, i16, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerIcon (CommonComponents.kt:238)");
            }
            interfaceC3048aMo12172C.mo12271u(-895952208);
            if (vh1Var == null) {
                unit = null;
            } else {
                try {
                    enumC59868bValueOf = EnumC59868b.valueOf(vh1Var.getRawValue());
                } catch (Exception unused) {
                    enumC59868bValueOf = EnumC59868b.f237984f;
                }
                EGDSIconSpotlightAttributes eGDSIconSpotlightAttributes = new EGDSIconSpotlightAttributes(i14, true, str == null ? "" : str, enumC59868bValueOf);
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, str2);
                interfaceC3048aMo12172C.mo12271u(-1243683512);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: ki2.k
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40525p.m121670C((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18472z.m46564b(eGDSIconSpotlightAttributes, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), interfaceC3048aMo12172C, 0, 0);
                unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            if (unit == null) {
                if (uh1Var != null) {
                    try {
                        rawValue = uh1Var.getRawValue();
                    } catch (Exception unused2) {
                        enumC59867aValueOf = EnumC59867a.f237979j;
                    }
                } else {
                    rawValue = null;
                }
                if (rawValue == null) {
                    rawValue = "";
                }
                enumC59867aValueOf = EnumC59867a.valueOf(rawValue);
                Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, str2);
                interfaceC3048aMo12172C.mo12271u(-1243671768);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: ki2.l
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C40525p.m121671D((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                i17 = i14;
                C18470y.m46500a(i17, enumC59867aValueOf, C77028m.m241498f(modifierM15206a2, false, (Function1) objMo12199O2, 1, null), str != null ? str : "", null, interfaceC3048aMo12172C, (i16 >> 6) & 14, 16);
            } else {
                i17 = i14;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final int i18 = i17;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ki2.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40525p.m121672E(str, str2, i18, vh1Var, uh1Var, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final void m121703z(final String str, final String str2, final String str3, final vh1 vh1Var, final uh1 uh1Var, final String str4, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(888153728);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str3) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(vh1Var) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(uh1Var) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str4) ? 131072 : 65536;
        }
        int i16 = i15;
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(888153728, i16, -1, "com.eg.shareduicomponents.managedbanners.internal.BannerIcon (CommonComponents.kt:202)");
            }
            interfaceC3048aMo12172C.mo12271u(-895981313);
            if (str != null) {
                Integer numM195972m = C62963h.m195972m(str, CarConstants.KEY_MARK, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(-895979397);
                if (numM195972m != null) {
                    int iIntValue = numM195972m.intValue();
                    Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7587v(Modifier.INSTANCE, C18518c.f60317a.m48354f2(interfaceC3048aMo12172C, C18518c.f60318b)), str);
                    interfaceC3048aMo12172C.mo12271u(1447172175);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: ki2.g
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C40525p.m121668A((InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18430g0.m45932a(iIntValue, C77028m.m241498f(modifierM15206a, false, (Function1) objMo12199O, 1, null), str4, interfaceC3048aMo12172C, (i16 >> 9) & 896, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            if (str2 != null) {
                Integer numM195972m2 = C62963h.m195972m(str2, "icon__", interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12271u(-895965130);
                if (numM195972m2 != null) {
                    m121702y(str3, str2, numM195972m2.intValue(), vh1Var, uh1Var, interfaceC3048aMo12172C, ((i16 >> 6) & 14) | (i16 & 112) | (i16 & 7168) | (57344 & i16));
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ki2.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C40525p.m121669B(str, str2, str3, vh1Var, uh1Var, str4, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
