package mi2;

import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2027m;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2030n;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import java.util.List;
import ke.UiLinkAction;
import ki2.C40525p;
import ki2.C40533x;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import li2.InterfaceC44046b;
import md0.el0;
import md0.uh1;
import md0.vh1;
import md0.vr0;
import mi2.C52301f;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p293hj.ManagedBannerContentQuery;
import p331j0.C35855b;
import p351jj.BannerAnalyticsFragment;
import p351jj.BannerDescriptionFragment;
import p374k8.C38858c;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import s72.UISPrimePageIdentity;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vq1.C78226i;

/* compiled from: ConfigurableThemeBanner.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\u001a9\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\t\u0010\n\u001a_\u0010\u0011\u001a\u00020\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u000bH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001aK\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a;\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lhj/a$h;", "managedBannerContent", "Lli2/b;", "actionHandler", "Ls72/s;", "managedBannerPageIdentity", "", "i", "(Landroidx/compose/ui/Modifier;Lhj/a$h;Lli2/b;Ls72/s;Landroidx/compose/runtime/a;II)V", "Lkotlin/Function0;", "bannerIcon", "bannerContent", "additionalInfo", "bannerRightActions", "bannerBottomActions", PhoneLaunchActivity.TAG, "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lk8/c;", "windowWidthSizeClass", "", "showBottomAction", "showRightAction", "hasNoBackground", "e", "(Lhj/a$h;Lk8/c;Lli2/b;ZZZLs72/s;Landroidx/compose/runtime/a;I)V", "k", "(Lhj/a$h;Lli2/b;ZLk8/c;Ls72/s;Landroidx/compose/runtime/a;I)V", "managed-banners_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mi2.f */
/* loaded from: classes18.dex */
public final class C52301f {

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mi2.f$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209391d;

        public a(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent) {
            this.f209391d = managedBannerContent;
        }

        /* renamed from: a */
        public final void m164469a(InterfaceC3048a interfaceC3048a, int i14) {
            ManagedBannerContentQuery.OnMark onMark;
            ManagedBannerContentQuery.OnIcon onIcon;
            Icon icon;
            ManagedBannerContentQuery.OnIcon onIcon2;
            Icon icon2;
            ManagedBannerContentQuery.OnIcon onIcon3;
            Icon icon3;
            ManagedBannerContentQuery.OnIcon onIcon4;
            Icon icon4;
            ManagedBannerContentQuery.OnMark onMark2;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-62111112, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent.<anonymous> (ConfigurableThemeBanner.kt:153)");
            }
            if (C40533x.m121724h(this.f209391d)) {
                ManagedBannerContentQuery.Graphic graphic = this.f209391d.getGraphic();
                String description = null;
                String id4 = (graphic == null || (onMark2 = graphic.getOnMark()) == null) ? null : onMark2.getId();
                ManagedBannerContentQuery.Graphic graphic2 = this.f209391d.getGraphic();
                String id5 = (graphic2 == null || (onIcon4 = graphic2.getOnIcon()) == null || (icon4 = onIcon4.getIcon()) == null) ? null : icon4.getId();
                ManagedBannerContentQuery.Graphic graphic3 = this.f209391d.getGraphic();
                String description2 = (graphic3 == null || (onIcon3 = graphic3.getOnIcon()) == null || (icon3 = onIcon3.getIcon()) == null) ? null : icon3.getDescription();
                ManagedBannerContentQuery.Graphic graphic4 = this.f209391d.getGraphic();
                vh1 spotLight = (graphic4 == null || (onIcon2 = graphic4.getOnIcon()) == null || (icon2 = onIcon2.getIcon()) == null) ? null : icon2.getSpotLight();
                ManagedBannerContentQuery.Graphic graphic5 = this.f209391d.getGraphic();
                uh1 size = (graphic5 == null || (onIcon = graphic5.getOnIcon()) == null || (icon = onIcon.getIcon()) == null) ? null : icon.getSize();
                ManagedBannerContentQuery.Graphic graphic6 = this.f209391d.getGraphic();
                if (graphic6 != null && (onMark = graphic6.getOnMark()) != null) {
                    description = onMark.getDescription();
                }
                C40525p.m121703z(id4, id5, description2, spotLight, size, description, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164469a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mi2.f$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209392d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC44046b f209393e;

        public b(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b) {
            this.f209392d = managedBannerContent;
            this.f209393e = interfaceC44046b;
        }

        /* renamed from: h */
        public static final Unit m164471h(InterfaceC44046b interfaceC44046b, UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (interfaceC44046b != null) {
                interfaceC44046b.onLinkClicked(it.getResource().getUri().getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m164472g(InterfaceC3048a interfaceC3048a, int i14) {
            BannerDescriptionFragment bannerDescriptionFragment;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2018258025, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent.<anonymous> (ConfigurableThemeBanner.kt:164)");
            }
            ManagedBannerContentQuery.Header header = this.f209392d.getHeader();
            List<BannerDescriptionFragment.Content> listM109649a = null;
            EgdsHeading egdsHeading = header != null ? header.getEgdsHeading() : null;
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "ManagedBannerHeading");
            ManagedBannerContentQuery.SubHeader subHeader = this.f209392d.getSubHeader();
            EgdsHeading egdsHeading2 = subHeader != null ? subHeader.getEgdsHeading() : null;
            Modifier modifierM15206a2 = C3519q2.m15206a(companion, "ManagedBannerSubheading");
            ManagedBannerContentQuery.Description description = this.f209392d.getDescription();
            if (description != null && (bannerDescriptionFragment = description.getBannerDescriptionFragment()) != null) {
                listM109649a = bannerDescriptionFragment.m109649a();
            }
            List<BannerDescriptionFragment.Content> list = listM109649a;
            interfaceC3048a.mo12271u(894863449);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f209393e);
            final InterfaceC44046b interfaceC44046b = this.f209393e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: mi2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C52301f.b.m164471h(interfaceC44046b, (UiLinkAction) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C40525p.m121699v(egdsHeading, modifierM15206a, egdsHeading2, modifierM15206a2, list, (Function1) objMo12199O, C40533x.m121739w(C40533x.m121734r(this.f209392d)), interfaceC3048a, 3120, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164472g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mi2.f$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209394d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC44046b f209395e;

        /* renamed from: f */
        public final /* synthetic */ boolean f209396f;

        public c(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, boolean z14) {
            this.f209394d = managedBannerContent;
            this.f209395e = interfaceC44046b;
            this.f209396f = z14;
        }

        /* renamed from: h */
        public static final Unit m164474h(InterfaceC44046b interfaceC44046b, UiLinkAction it) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (interfaceC44046b != null) {
                interfaceC44046b.onLinkClicked(it.getResource().getUri().getValue());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m164475g(InterfaceC3048a interfaceC3048a, int i14) {
            ManagedBannerContentQuery.AdditionalInfo additionalInfo;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(320562358, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent.<anonymous> (ConfigurableThemeBanner.kt:179)");
            }
            if (C40533x.m121723g(this.f209394d) && (additionalInfo = this.f209394d.getAdditionalInfo()) != null) {
                final InterfaceC44046b interfaceC44046b = this.f209395e;
                boolean z14 = this.f209396f;
                interfaceC3048a.mo12271u(-167138136);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC44046b);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: mi2.h
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C52301f.c.m164474h(interfaceC44046b, (UiLinkAction) obj);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C40525p.m121692o(additionalInfo, (Function1) objMo12199O, !z14, interfaceC3048a, 0, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164475g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mi2.f$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f209397d;

        /* renamed from: e */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209398e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44046b f209399f;

        /* renamed from: g */
        public final /* synthetic */ boolean f209400g;

        /* renamed from: h */
        public final /* synthetic */ C38858c f209401h;

        /* renamed from: i */
        public final /* synthetic */ UISPrimePageIdentity f209402i;

        public d(boolean z14, ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, boolean z15, C38858c c38858c, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f209397d = z14;
            this.f209398e = managedBannerContent;
            this.f209399f = interfaceC44046b;
            this.f209400g = z15;
            this.f209401h = c38858c;
            this.f209402i = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m164476a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1635584555, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent.<anonymous> (ConfigurableThemeBanner.kt:192)");
            }
            if (this.f209397d) {
                C52301f.m164467k(this.f209398e, this.f209399f, this.f209400g, this.f209401h, this.f209402i, interfaceC3048a, UISPrimePageIdentity.f272094d << 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164476a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mi2.f$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f209403d;

        /* renamed from: e */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209404e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC44046b f209405f;

        /* renamed from: g */
        public final /* synthetic */ boolean f209406g;

        /* renamed from: h */
        public final /* synthetic */ C38858c f209407h;

        /* renamed from: i */
        public final /* synthetic */ UISPrimePageIdentity f209408i;

        public e(boolean z14, ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, boolean z15, C38858c c38858c, UISPrimePageIdentity uISPrimePageIdentity) {
            this.f209403d = z14;
            this.f209404e = managedBannerContent;
            this.f209405f = interfaceC44046b;
            this.f209406g = z15;
            this.f209407h = c38858c;
            this.f209408i = uISPrimePageIdentity;
        }

        /* renamed from: a */
        public final void m164477a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(703235828, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent.<anonymous> (ConfigurableThemeBanner.kt:202)");
            }
            if (this.f209403d) {
                C52301f.m164467k(this.f209404e, this.f209405f, this.f209406g, this.f209407h, this.f209408i, interfaceC3048a, UISPrimePageIdentity.f272094d << 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m164477a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ConfigurableThemeBanner.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: mi2.f$f */
    public static final class f implements Function3<InterfaceC2030n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209409d;

        /* renamed from: e */
        public final /* synthetic */ String f209410e;

        /* renamed from: f */
        public final /* synthetic */ String f209411f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f209412g;

        /* renamed from: h */
        public final /* synthetic */ UISPrimePageIdentity f209413h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC44046b f209414i;

        /* compiled from: ConfigurableThemeBanner.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: mi2.f$f$a */
        public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ ManagedBannerContentQuery.ManagedBannerContent f209415d;

            /* renamed from: e */
            public final /* synthetic */ C38858c f209416e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC44046b f209417f;

            /* renamed from: g */
            public final /* synthetic */ boolean f209418g;

            /* renamed from: h */
            public final /* synthetic */ boolean f209419h;

            /* renamed from: i */
            public final /* synthetic */ boolean f209420i;

            /* renamed from: j */
            public final /* synthetic */ UISPrimePageIdentity f209421j;

            public a(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, C38858c c38858c, InterfaceC44046b interfaceC44046b, boolean z14, boolean z15, boolean z16, UISPrimePageIdentity uISPrimePageIdentity) {
                this.f209415d = managedBannerContent;
                this.f209416e = c38858c;
                this.f209417f = interfaceC44046b;
                this.f209418g = z14;
                this.f209419h = z15;
                this.f209420i = z16;
                this.f209421j = uISPrimePageIdentity;
            }

            /* renamed from: a */
            public final void m164481a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(it, "it");
                if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1762502320, i14, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.ConfigurableThemeBanner.<anonymous>.<anonymous> (ConfigurableThemeBanner.kt:85)");
                }
                C52301f.m164461e(this.f209415d, this.f209416e, this.f209417f, this.f209418g, this.f209419h, this.f209420i, this.f209421j, interfaceC3048a, UISPrimePageIdentity.f272094d << 18);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
                m164481a(interfaceC2006f1, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public f(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, String str, String str2, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC44046b interfaceC44046b) {
            this.f209409d = managedBannerContent;
            this.f209410e = str;
            this.f209411f = str2;
            this.f209412g = interfaceC74590v;
            this.f209413h = uISPrimePageIdentity;
            this.f209414i = interfaceC44046b;
        }

        /* renamed from: h */
        public static final Unit m164479h(String str, InterfaceC74590v interfaceC74590v, UISPrimePageIdentity uISPrimePageIdentity) {
            if (str != null) {
                interfaceC74590v.trackEvent(str, str, vr0.f205001h.getRawValue(), C68042r.m213547j(uISPrimePageIdentity, null, 1, null));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m164480g(InterfaceC2030n BoxWithConstraints, InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            Intrinsics.checkNotNullParameter(BoxWithConstraints, "$this$BoxWithConstraints");
            if ((i14 & 6) == 0) {
                i15 = i14 | (interfaceC3048a.mo12268t(BoxWithConstraints) ? 4 : 2);
            } else {
                i15 = i14;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(397725043, i15, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.ConfigurableThemeBanner.<anonymous> (ConfigurableThemeBanner.kt:56)");
            }
            BoxWithConstraints.mo7530f();
            el0 el0VarM121734r = C40533x.m121734r(this.f209409d);
            boolean z14 = el0VarM121734r == null;
            C38858c windowWidthSizeClass = C35855b.m107215b(interfaceC3048a, 0).getWindowSizeClass().getWindowWidthSizeClass();
            C38858c c38858c = C38858c.f150331e;
            boolean z15 = !Intrinsics.m123810e(windowWidthSizeClass, c38858c) && C40533x.m121722f(this.f209409d);
            boolean z16 = Intrinsics.m123810e(windowWidthSizeClass, c38858c) && C40533x.m121722f(this.f209409d);
            if (C40533x.m121725i(this.f209409d) || C40533x.m121723g(this.f209409d)) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ConfigurableThemeBannerCard");
                String str = this.f209410e;
                interfaceC3048a.mo12271u(7896974);
                boolean zMo12268t = interfaceC3048a.mo12268t(this.f209411f) | interfaceC3048a.mo12203Q(this.f209412g) | interfaceC3048a.mo12203Q(this.f209413h);
                final String str2 = this.f209411f;
                final InterfaceC74590v interfaceC74590v = this.f209412g;
                final UISPrimePageIdentity uISPrimePageIdentity = this.f209413h;
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: mi2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C52301f.f.m164479h(str2, interfaceC74590v, uISPrimePageIdentity);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C18436j.m46020j(true, C2043r1.m7573h(C78226i.m245677h(modifierM15206a, str, false, false, (Function0) objMo12199O, 6, null), 0.0f, 1, null), null, C40533x.m121721e(el0VarM121734r), EnumC68178c.f272728e, false, false, false, null, null, C76975c.m241308e(-1762502320, true, new a(this.f209409d, windowWidthSizeClass, this.f209414i, z15, z16, z14, this.f209413h), interfaceC3048a, 54), interfaceC3048a, 24582, 6, 996);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2030n interfaceC2030n, InterfaceC3048a interfaceC3048a, Integer num) {
            m164480g(interfaceC2030n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: e */
    public static final void m164461e(@NotNull final ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, @NotNull final C38858c windowWidthSizeClass, final InterfaceC44046b interfaceC44046b, final boolean z14, final boolean z15, final boolean z16, final UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        boolean z17;
        boolean z18;
        Intrinsics.checkNotNullParameter(managedBannerContent, "managedBannerContent");
        Intrinsics.checkNotNullParameter(windowWidthSizeClass, "windowWidthSizeClass");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(71198374);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(managedBannerContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(windowWidthSizeClass) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC44046b) : interfaceC3048aMo12172C.mo12203Q(interfaceC44046b) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            z17 = z14;
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? 2048 : 1024;
        } else {
            z17 = z14;
        }
        if ((i14 & 24576) == 0) {
            z18 = z15;
            i15 |= interfaceC3048aMo12172C.mo12274v(z18) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            z18 = z15;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z16) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= (2097152 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(71198374, i15, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.BannerCardContent (ConfigurableThemeBanner.kt:150)");
            }
            m164462f(C76975c.m241308e(-62111112, true, new a(managedBannerContent), interfaceC3048aMo12172C, 54), C76975c.m241308e(-2018258025, true, new b(managedBannerContent, interfaceC44046b), interfaceC3048aMo12172C, 54), C76975c.m241308e(320562358, true, new c(managedBannerContent, interfaceC44046b, z16), interfaceC3048aMo12172C, 54), C76975c.m241308e(-1635584555, true, new d(z18, managedBannerContent, interfaceC44046b, z16, windowWidthSizeClass, uISPrimePageIdentity), interfaceC3048aMo12172C, 54), C76975c.m241308e(703235828, true, new e(z17, managedBannerContent, interfaceC44046b, z16, windowWidthSizeClass, uISPrimePageIdentity), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 28086, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi2.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52301f.m164464h(managedBannerContent, windowWidthSizeClass, interfaceC44046b, z14, z15, z16, uISPrimePageIdentity, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x027a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x02d3  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02d7  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0304  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:134:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01bf  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m164462f(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r19, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r20, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r21, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r22, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 882
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: mi2.C52301f.m164462f(kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m164463g(Function2 function2, Function2 function22, Function2 function23, Function2 function24, Function2 function25, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164462f(function2, function22, function23, function24, function25, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m164464h(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, C38858c c38858c, InterfaceC44046b interfaceC44046b, boolean z14, boolean z15, boolean z16, UISPrimePageIdentity uISPrimePageIdentity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164461e(managedBannerContent, c38858c, interfaceC44046b, z14, z15, z16, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final void m164465i(Modifier modifier, @NotNull final ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        final UISPrimePageIdentity uISPrimePageIdentity2;
        final InterfaceC44046b interfaceC44046b2;
        final Modifier modifier2;
        BannerAnalyticsFragment bannerAnalyticsFragment;
        Intrinsics.checkNotNullParameter(managedBannerContent, "managedBannerContent");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(130164125);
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
            i16 |= interfaceC3048aMo12172C.mo12203Q(managedBannerContent) ? 32 : 16;
        }
        int i18 = i15 & 4;
        if (i18 != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= (i14 & 512) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC44046b) : interfaceC3048aMo12172C.mo12203Q(interfaceC44046b) ? 256 : 128;
        }
        int i19 = i15 & 8;
        if (i19 != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? 2048 : 1024;
        }
        int i24 = i16;
        if ((i24 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            interfaceC44046b2 = interfaceC44046b;
            uISPrimePageIdentity2 = uISPrimePageIdentity;
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            String analyticsPayload = null;
            InterfaceC44046b interfaceC44046b3 = i18 != 0 ? null : interfaceC44046b;
            UISPrimePageIdentity uISPrimePageIdentity3 = i19 != 0 ? null : uISPrimePageIdentity;
            if (C3049b.m12463J()) {
                C3049b.m12472S(130164125, i24, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.ConfigurableThemeBanner (ConfigurableThemeBanner.kt:48)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            ManagedBannerContentQuery.RevealActions revealActions = managedBannerContent.getRevealActions();
            if (revealActions != null && (bannerAnalyticsFragment = revealActions.getBannerAnalyticsFragment()) != null) {
                analyticsPayload = bannerAnalyticsFragment.getAnalyticsPayload();
            }
            String str = analyticsPayload;
            String str2 = str == null ? "ManagedBannerConfigurableThemeBanner" : str;
            Modifier modifier3 = modifier;
            C2027m.m7517a(modifier3, null, false, C76975c.m241308e(397725043, true, new f(managedBannerContent, str2 + System.currentTimeMillis(), str, tracking, uISPrimePageIdentity3, interfaceC44046b3), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, (i24 & 14) | 3072, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            uISPrimePageIdentity2 = uISPrimePageIdentity3;
            interfaceC44046b2 = interfaceC44046b3;
            modifier2 = modifier3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi2.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52301f.m164466j(modifier2, managedBannerContent, interfaceC44046b2, uISPrimePageIdentity2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m164466j(Modifier modifier, ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, UISPrimePageIdentity uISPrimePageIdentity, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m164465i(modifier, managedBannerContent, interfaceC44046b, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m164467k(@NotNull ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, final boolean z14, @NotNull C38858c windowWidthSizeClass, UISPrimePageIdentity uISPrimePageIdentity, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final ManagedBannerContentQuery.ManagedBannerContent managedBannerContent2;
        C38858c c38858c;
        UISPrimePageIdentity uISPrimePageIdentity2;
        InterfaceC44046b interfaceC44046b2;
        Intrinsics.checkNotNullParameter(managedBannerContent, "managedBannerContent");
        Intrinsics.checkNotNullParameter(windowWidthSizeClass, "windowWidthSizeClass");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-349154723);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(managedBannerContent) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(interfaceC44046b) : interfaceC3048aMo12172C.mo12203Q(interfaceC44046b) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(windowWidthSizeClass) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= (32768 & i14) == 0 ? interfaceC3048aMo12172C.mo12268t(uISPrimePageIdentity) : interfaceC3048aMo12172C.mo12203Q(uISPrimePageIdentity) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC44046b2 = interfaceC44046b;
            c38858c = windowWidthSizeClass;
            uISPrimePageIdentity2 = uISPrimePageIdentity;
            managedBannerContent2 = managedBannerContent;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-349154723, i15, -1, "com.eg.shareduicomponents.managedbanners.managedbanner.templates.ShowBannerActions (ConfigurableThemeBanner.kt:221)");
            }
            interfaceC3048aMo12172C.mo12271u(-601926063);
            if (!Intrinsics.m123810e(windowWidthSizeClass, C38858c.f150331e)) {
                C2049t1.m7612a(C2043r1.m7574i(Modifier.INSTANCE, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (Intrinsics.m123810e(windowWidthSizeClass, C38858c.f150329c)) {
                interfaceC3048aMo12172C.mo12271u(-1479642103);
                InterfaceC3070c.b bVarM12804g = InterfaceC3070c.INSTANCE.m12804g();
                C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, bVarM12804g, interfaceC3048aMo12172C, 48);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                int i16 = i15 & WebSocketProtocol.PAYLOAD_SHORT;
                int i17 = i15 >> 3;
                interfaceC44046b2 = interfaceC44046b;
                c38858c = windowWidthSizeClass;
                uISPrimePageIdentity2 = uISPrimePageIdentity;
                C40525p.m121697t(managedBannerContent, interfaceC44046b2, c38858c, uISPrimePageIdentity2, !z14, interfaceC3048aMo12172C, i16 | (i17 & 896) | (UISPrimePageIdentity.f272094d << 9) | (i17 & 7168), 0);
                managedBannerContent2 = managedBannerContent;
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            } else {
                managedBannerContent2 = managedBannerContent;
                c38858c = windowWidthSizeClass;
                uISPrimePageIdentity2 = uISPrimePageIdentity;
                interfaceC3048aMo12172C.mo12271u(-1479157170);
                InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
                C2008g.f fVarM7434o2 = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b));
                Modifier.Companion companion3 = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o2, cVarM12806i, interfaceC3048aMo12172C, 48);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
                InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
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
                int i18 = i15 >> 3;
                interfaceC44046b2 = interfaceC44046b;
                C40525p.m121697t(managedBannerContent2, interfaceC44046b2, c38858c, uISPrimePageIdentity2, !z14, interfaceC3048aMo12172C, (i15 & WebSocketProtocol.PAYLOAD_SHORT) | (i18 & 896) | (UISPrimePageIdentity.f272094d << 9) | (i18 & 7168), 0);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC44046b interfaceC44046b3 = interfaceC44046b2;
            final C38858c c38858c2 = c38858c;
            final UISPrimePageIdentity uISPrimePageIdentity3 = uISPrimePageIdentity2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: mi2.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C52301f.m164468l(managedBannerContent2, interfaceC44046b3, z14, c38858c2, uISPrimePageIdentity3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m164468l(ManagedBannerContentQuery.ManagedBannerContent managedBannerContent, InterfaceC44046b interfaceC44046b, boolean z14, C38858c c38858c, UISPrimePageIdentity uISPrimePageIdentity, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m164467k(managedBannerContent, interfaceC44046b, z14, c38858c, uISPrimePageIdentity, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
