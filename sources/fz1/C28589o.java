package fz1;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ca3.C7810a;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import db3.C21571b;
import db3.C21575f;
import db3.C21584o;
import db3.EGDSColorTheme;
import ez1.DestinationWishList;
import ez1.InfoWishListHeading;
import ez1.WishListButton;
import ez1.WishlistBadge;
import fz1.C28589o;
import gz1.C31116c;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53512x1;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45622e0;
import ly1.ExternalDestinationAnalyticsData;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import org.jetbrains.annotations.NotNull;
import p183dn.DestinationRecommendationAnalytics;
import p396l2.C42759h;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import rz2.C66903q;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vb3.AbstractC77610d;
import vb3.EnumC77608b;
import vb3.EnumC77615i;
import vq1.C78233p;
import vq1.ComposableSize;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: WishListEmptyEntryPoint.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aD\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001aL\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004H\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0017\u0010\u0014\u001a\u00020\t2\u0006\u0010\u0013\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u001f\u0010\u0018\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u0017\u0010\u001a\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\u0005H\u0003¢\u0006\u0004\b\u001a\u0010\u0015\u001a%\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u001cH\u0003¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0017\u0010 \u001a\u00020\t2\u0006\u0010\u001f\u001a\u00020\u0005H\u0003¢\u0006\u0004\b \u0010\u0015¨\u0006!"}, m122960d2 = {"Lez1/b;", "data", "Lly1/f0;", "externalAnalyticsData", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "deeplink", "", "onClick", "m", "(Lez1/b;Lly1/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lez1/c;", "details", "Ltz2/v;", "tracking", "C", "(Lez1/c;Ltz2/v;Lly1/f0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "badgeText", "o", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "titleText", "subTitleText", "z", "(Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "w", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lkotlin/Function0;", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "imageUrl", "t", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fz1.o */
/* loaded from: classes18.dex */
public final class C28589o {

    /* compiled from: WishListEmptyEntryPoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.o$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ DestinationWishList f106120d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f106121e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f106122f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f106123g;

        /* renamed from: h */
        public final /* synthetic */ ExternalDestinationAnalyticsData f106124h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f106125i;

        /* compiled from: WishListEmptyEntryPoint.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: fz1.o$a$a, reason: collision with other inner class name */
        public static final class C89709a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ DestinationWishList f106126d;

            /* renamed from: e */
            public final /* synthetic */ InterfaceC74590v f106127e;

            /* renamed from: f */
            public final /* synthetic */ ExternalDestinationAnalyticsData f106128f;

            /* renamed from: g */
            public final /* synthetic */ Function1<String, Unit> f106129g;

            /* JADX WARN: Multi-variable type inference failed */
            public C89709a(DestinationWishList destinationWishList, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1<? super String, Unit> function1) {
                this.f106126d = destinationWishList;
                this.f106127e = interfaceC74590v;
                this.f106128f = externalDestinationAnalyticsData;
                this.f106129g = function1;
            }

            /* renamed from: a */
            public final void m85174a(InterfaceC3048a interfaceC3048a, int i14) {
                InterfaceC3048a interfaceC3048a2;
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(976530415, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPoint.<anonymous>.<anonymous> (WishListEmptyEntryPoint.kt:93)");
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                Modifier modifierM7561E = C2043r1.m7561E(C2043r1.m7573h(companion, 0.0f, 1, null), null, false, 3, null);
                DestinationWishList destinationWishList = this.f106126d;
                InterfaceC74590v interfaceC74590v = this.f106127e;
                ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f106128f;
                Function1<String, Unit> function1 = this.f106129g;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7561E);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                InfoWishListHeading infoWishlist = destinationWishList.getWishlistHeading().getInfoWishlist();
                interfaceC3048a.mo12271u(1917688042);
                if (infoWishlist == null) {
                    interfaceC3048a2 = interfaceC3048a;
                } else {
                    interfaceC3048a2 = interfaceC3048a;
                    C28589o.m85138C(infoWishlist, interfaceC74590v, externalDestinationAnalyticsData, function1, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                String imageUrl = destinationWishList.getWishlistContent().getImageUrl();
                interfaceC3048a2.mo12271u(1917694436);
                if (imageUrl != null) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048a2, C18518c.f60318b)), interfaceC3048a2, 0);
                    C28589o.m85162t(imageUrl, interfaceC3048a2, 0);
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048a2.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m85174a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(DestinationWishList destinationWishList, InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1<? super String, Unit> function1) {
            this.f106120d = destinationWishList;
            this.f106121e = interfaceC53434f1;
            this.f106122f = interfaceC53434f12;
            this.f106123g = interfaceC74590v;
            this.f106124h = externalDestinationAnalyticsData;
            this.f106125i = function1;
        }

        /* renamed from: i */
        public static final Unit m85171i(InterfaceC53434f1 interfaceC53434f1, InterfaceC53434f1 interfaceC53434f12, InterfaceC3348w it) {
            Intrinsics.checkNotNullParameter(it, "it");
            interfaceC53434f1.setIntValue(C42769r.m134845f(it.mo14052b()));
            interfaceC53434f12.setIntValue(C42769r.m134846g(it.mo14052b()));
            return Unit.f159932a;
        }

        /* renamed from: k */
        public static final Unit m85172k(DestinationWishList destinationWishList, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
            DestinationRecommendationAnalytics analytics = destinationWishList.getAnalytics();
            if (analytics != null) {
                C45622e0.m143640A1(interfaceC74590v, analytics, externalDestinationAnalyticsData);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m85173h(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1632609312, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPoint.<anonymous> (WishListEmptyEntryPoint.kt:66)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(912888391);
            final InterfaceC53434f1 interfaceC53434f1 = this.f106121e;
            final InterfaceC53434f1 interfaceC53434f12 = this.f106122f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.a.m85171i(interfaceC53434f1, interfaceC53434f12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion, (Function1) objMo12199O);
            DestinationRecommendationAnalytics analytics = this.f106120d.getAnalytics();
            String referrerId = analytics != null ? analytics.getReferrerId() : null;
            if (referrerId == null) {
                referrerId = "";
            }
            String str = referrerId;
            ComposableSize composableSize = new ComposableSize(this.f106121e.getIntValue(), this.f106122f.getIntValue());
            interfaceC3048a.mo12271u(912903987);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f106120d) | interfaceC3048a.mo12203Q(this.f106123g) | interfaceC3048a.mo12268t(this.f106124h);
            final DestinationWishList destinationWishList = this.f106120d;
            final InterfaceC74590v interfaceC74590v = this.f106123g;
            final ExternalDestinationAnalyticsData externalDestinationAnalyticsData = this.f106124h;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function0() { // from class: fz1.n
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C28589o.a.m85172k(destinationWishList, interfaceC74590v, externalDestinationAnalyticsData);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM245735z = C78233p.m245735z(modifierM14150a, str, composableSize, false, false, true, null, (Function0) objMo12199O2, 44, null);
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(976530415, true, new C89709a(this.f106120d, this.f106123g, this.f106124h, this.f106125i), interfaceC3048a, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272728e, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7574i(modifierM245735z, C42759h.m134762p(c18518c.m48302Y4(interfaceC3048a, i15) + c18518c.m48183J4(interfaceC3048a, i15))), 0.0f, 1, null), "WishListEmptyEntryPointCard"), null, interfaceC3048a, EGDSCardAttributes.f272704i, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85173h(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: WishListEmptyEntryPoint.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: fz1.o$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f106130d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f106131e;

        public b(String str, Function0<Unit> function0) {
            this.f106130d = str;
            this.f106131e = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m85176h(String str, InterfaceC77038w clearAndSetSemantics) {
            Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
            C77035t.m241632d0(clearAndSetSemantics, str);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m85177g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1770783160, i14, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointButton.<anonymous> (WishListEmptyEntryPoint.kt:193)");
            }
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340252f), null, this.f106130d, false, false, false, null, 122, null);
            Function0<Unit> function0 = this.f106131e;
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "EmptyEntryPointButton"), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048a.mo12271u(1732176311);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f106130d);
            final String str = this.f106130d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.b.m85176h(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, function0, C77028m.m241495c(modifierM7350m, (Function1) objMo12199O), null, interfaceC3048a, 0, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m85177g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m85136A(String str, String str2, InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        C77035t.m241632d0(clearAndSetSemantics, str + " " + str2);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m85137B(String str, String str2, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85168z(str, str2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m85138C(final InfoWishListHeading infoWishListHeading, final InterfaceC74590v interfaceC74590v, final ExternalDestinationAnalyticsData externalDestinationAnalyticsData, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(177149678);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(infoWishListHeading) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(177149678, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishlistEmptyContent (WishListEmptyEntryPoint.kt:118)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            WishlistBadge badgeContent = infoWishListHeading.getBadgeContent();
            String text = badgeContent != null ? badgeContent.getText() : null;
            interfaceC3048aMo12172C.mo12271u(-526880520);
            if (text != null) {
                m85157o(text, interfaceC3048aMo12172C, 0);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            m85168z(infoWishListHeading.getTitle(), infoWishListHeading.getSubTitle(), interfaceC3048aMo12172C, 0);
            m85165w(infoWishListHeading.getSubTitle(), interfaceC3048aMo12172C, 0);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            final WishListButton buttonContent = infoWishListHeading.getButtonContent();
            if (buttonContent != null) {
                String text2 = buttonContent.getText();
                if (text2 == null) {
                    text2 = "";
                }
                interfaceC3048aMo12172C.mo12271u(1605172824);
                boolean zMo12203Q = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(buttonContent) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 7168) == 2048);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: fz1.d
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C28589o.m85139D(buttonContent, function1, interfaceC74590v, externalDestinationAnalyticsData);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                m85160r(text2, (Function0) objMo12199O, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85140E(infoWishListHeading, interfaceC74590v, externalDestinationAnalyticsData, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m85139D(WishListButton wishListButton, Function1 function1, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData) {
        DestinationRecommendationAnalytics analytics = wishListButton.getAnalytics();
        if (analytics != null) {
            C45622e0.m143640A1(interfaceC74590v, analytics, externalDestinationAnalyticsData);
        }
        String deeplinkAction = wishListButton.getDeeplinkAction();
        if (deeplinkAction == null) {
            deeplinkAction = "";
        }
        function1.invoke(deeplinkAction);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m85140E(InfoWishListHeading infoWishListHeading, InterfaceC74590v interfaceC74590v, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85138C(infoWishListHeading, interfaceC74590v, externalDestinationAnalyticsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m85155m(@NotNull DestinationWishList data, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, @NotNull Function1<? super String, Unit> onClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        EGDSColorTheme eGDSColorThemeM63419a;
        final DestinationWishList destinationWishList;
        final ExternalDestinationAnalyticsData externalDestinationAnalyticsData2;
        final Function1<? super String, Unit> function1;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(435010388);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(externalDestinationAnalyticsData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onClick) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            destinationWishList = data;
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            function1 = onClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(435010388, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPoint (WishListEmptyEntryPoint.kt:60)");
            }
            if (C2654u.m10476a(interfaceC3048aMo12172C, 0)) {
                interfaceC3048aMo12172C.mo12271u(1985096592);
                eGDSColorThemeM63419a = C21571b.m63344a(interfaceC3048aMo12172C, 0);
            } else {
                interfaceC3048aMo12172C.mo12271u(1985097329);
                eGDSColorThemeM63419a = C21584o.m63419a(interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            interfaceC3048aMo12172C.mo12271u(1985100288);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1985102144);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            destinationWishList = data;
            externalDestinationAnalyticsData2 = externalDestinationAnalyticsData;
            function1 = onClick;
            C21575f.m63405d(eGDSColorThemeM63419a, C76975c.m241308e(1632609312, true, new a(destinationWishList, (InterfaceC53434f1) objMo12199O2, interfaceC53434f1, interfaceC74590vM234673a, externalDestinationAnalyticsData2, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.a
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85156n(destinationWishList, externalDestinationAnalyticsData2, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m85156n(DestinationWishList destinationWishList, ExternalDestinationAnalyticsData externalDestinationAnalyticsData, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85155m(destinationWishList, externalDestinationAnalyticsData, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m85157o(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-97283575);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-97283575, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointBadge (WishListEmptyEntryPoint.kt:145)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "EmptyEntryPointBadge"), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(709051366);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.m85158p(str, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            str2 = str;
            C7810a.m32195a(new AbstractC77610d.Standard(EnumC77615i.f316544e, EnumC77608b.f316457k), C77028m.m241498f(modifierM7350m, false, (Function1) objMo12199O, 1, null), str2, null, null, interfaceC3048aMo12172C, AbstractC77610d.Standard.f316509e | ((i15 << 6) & 896), 24);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85159q(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m85158p(String str, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241632d0(semantics, str);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m85159q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85157o(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m85160r(final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1958717060);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1958717060, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointButton (WishListEmptyEntryPoint.kt:191)");
            }
            C21575f.m63405d(C21584o.m63419a(interfaceC3048aMo12172C, 0), C76975c.m241308e(-1770783160, true, new b(str, function0), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 48, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85161s(str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m85161s(String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85160r(str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final void m85162t(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(86587841);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(86587841, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointImage (WishListEmptyEntryPoint.kt:210)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(str, false, null, false, 14, null);
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "WishListEntryPointImage"), 0.0f, 1, null);
            interfaceC3048aMo12172C.mo12271u(436086302);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.f
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.m85163u((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, C77028m.m241495c(modifierM7573h, (Function1) objMo12199O), null, new AbstractC62205g.FillMaxWidth(0.0f, 1, null), EnumC62199a.f247576m, null, EnumC62201c.f247586d, 0, false, null, null, null, null, interfaceC3048a2, 1597440, 0, 8100);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85164v(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m85163u(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m85164v(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85162t(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m85165w(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-841288178);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-841288178, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointSubTitle (WishListEmptyEntryPoint.kt:176)");
            }
            AbstractC52073a.c cVar = new AbstractC52073a.c(EnumC52076d.f208148e, null, 0, null, 14, null);
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "EmptyEntryPointSubTitle"), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-1197666438);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.j
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.m85166x((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, cVar, C77028m.m241495c(modifierM7350m, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.c.f208127f << 3), 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85167y(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m85166x(InterfaceC77038w clearAndSetSemantics) {
        Intrinsics.checkNotNullParameter(clearAndSetSemantics, "$this$clearAndSetSemantics");
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m85167y(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m85165w(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m85168z(final String str, final String str2, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(823199827);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str2) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(823199827, i15, -1, "com.eg.shareduicomponents.destination.wishlist.entrypoint.WishListEmptyEntryPointTitle (WishListEmptyEntryPoint.kt:160)");
            }
            final String strM92785c = C31116c.m92785c(str, interfaceC3048aMo12172C, i15 & 14);
            AbstractC52073a.f fVar = new AbstractC52073a.f(EnumC52076d.f208149f, null, 0, null, 14, null);
            Modifier modifierM7350m = C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "EmptyEntryPointTitle"), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null);
            interfaceC3048aMo12172C.mo12271u(-251772182);
            boolean zMo12268t = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12268t(strM92785c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: fz1.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C28589o.m85136A(strM92785c, str2, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(strM92785c, fVar, C77028m.m241495c(modifierM7350m, (Function1) objMo12199O), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.f.f208130f << 3, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fz1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C28589o.m85137B(str, str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
