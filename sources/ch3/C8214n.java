package ch3;

import androidx.compose.animation.AbstractC1840u;
import androidx.compose.animation.AbstractC1844w;
import androidx.compose.animation.C1811f;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.material.C2821u2;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bh3.MerchandisingScreenState;
import ch3.C8214n;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.action.StorefrontAction;
import com.expedia.bookings.androidcommon.dialog.DialogFactory;
import com.expedia.bookings.androidcommon.template.block.composer.BlockComposer;
import com.expedia.bookings.androidcommon.uilistitem.SearchEntryLobItem;
import com.expedia.bookings.platformfeatures.result.EGResult;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.SpacingElement;
import dh3.C21856c;
import dh3.C21857c0;
import dh3.C21860e;
import dh3.C21863f0;
import dh3.C21867j;
import dh3.C21871n;
import dh3.C21873p;
import dh3.C21876s;
import dh3.C21880w;
import dh3.C21883z;
import dh3.CollectionLodgingListPaddings;
import gb3.C29279h;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C76969y1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52073a;
import md3.EnumC52076d;
import nd3.AbstractC54976y;
import nd3.EnumC54971t;
import nd3.EnumC54973v;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42759h;
import p607t1.C71330i;
import p658v0.C76975c;
import rz2.C66903q;
import sb3.AbstractC68185j;
import t02.C71274b0;
import tz2.AbstractC74583o;
import ug3.InterfaceC75622c;
import uz2.AbstractC76863d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import yg3.InterfaceC85419a;

/* compiled from: MerchandisingScreen.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0005\u001aA\u0010\n\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001aG\u0010\u0012\u001a\u00020\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u001d\u0010\u0015\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001d\u0010\u0017\u001a\u00020\u00052\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u001d\u0010\u0018\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0003¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u0017\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u001a\u001a\u00020\u0019H\u0003¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001e²\u0006\u000e\u0010\u001d\u001a\u00020\u00198\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lbh3/a;", "state", "Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;", "blockComposer", "Lkotlin/Function0;", "", "onBackPressed", "Lkotlin/Function1;", "Lug3/c;", "onAction", Defaults.ABLY_VERSION_PARAM, "(Lbh3/a;Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/foundation/layout/f1;", SpacingElement.JSON_PROPERTY_PADDING, "Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;", "", "Lyg3/a;", "componentsResult", "j", "(Landroidx/compose/foundation/layout/f1;Lcom/expedia/bookings/androidcommon/template/block/composer/BlockComposer;Lcom/expedia/bookings/platformfeatures/result/EGResult$Success;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "onRetry", "m", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "q", "x", "", "isVisible", "o", "(ZLandroidx/compose/runtime/a;I)V", "isNoInternedDialogVisible", "merchandising_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ch3.n */
/* loaded from: classes6.dex */
public final class C8214n {

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42076d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42077e;

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42076d = interfaceC85419a;
            this.f42077e = function1;
        }

        /* renamed from: a */
        public final void m33599a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(238207912, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:297)");
            }
            C21880w.m64215d((InterfaceC85419a.SignInButton) this.f42076d, this.f42077e, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48477u5(interfaceC3048a, C18518c.f60318b), 7, null), "SignInButton"), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33599a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$b */
    public static final class b implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EGResult.Success<List<InterfaceC85419a>> f42078d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC85419a f42079e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42080f;

        /* JADX WARN: Multi-variable type inference failed */
        public b(EGResult.Success<? extends List<? extends InterfaceC85419a>> success, InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42078d = success;
            this.f42079e = interfaceC85419a;
            this.f42080f = function1;
        }

        /* renamed from: a */
        public final void m33600a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1390230591, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:146)");
            }
            C21856c.m64172c(this.f42078d.getData().indexOf(this.f42079e), ((InterfaceC85419a.CollectionLodgingCarousel) this.f42079e).getPageName(), ((InterfaceC85419a.CollectionLodgingCarousel) this.f42079e).m268391d(), this.f42080f, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), "CollectionLodgingCarousel"), interfaceC3048a, AbstractC76863d.f311893d << 6, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33600a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42081d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42082e;

        /* JADX WARN: Multi-variable type inference failed */
        public c(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42081d = interfaceC85419a;
            this.f42082e = function1;
        }

        /* renamed from: a */
        public final void m33601a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1260302265, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:181)");
            }
            C21867j.m64193d(((InterfaceC85419a.DiscoveryFlightModule) this.f42081d).getPageName(), ((InterfaceC85419a.DiscoveryFlightModule) this.f42081d).m268399d(), this.f42082e, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), "DiscoveryFlightModule"), interfaceC3048a, AbstractC76863d.f311893d << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33601a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42083d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42084e;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42083d = interfaceC85419a;
            this.f42084e = function1;
        }

        /* renamed from: a */
        public final void m33602a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(405571430, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:194)");
            }
            C21871n.m64200d(((InterfaceC85419a.DiscoveryPackageModule) this.f42083d).getPageName(), ((InterfaceC85419a.DiscoveryPackageModule) this.f42083d).m268403d(), this.f42084e, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), "DiscoveryPackageModule"), interfaceC3048a, AbstractC76863d.f311893d << 3, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33602a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42085d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42086e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42085d = interfaceC85419a;
            this.f42086e = function1;
        }

        /* renamed from: a */
        public final void m33603a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2071445125, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:207)");
            }
            C21857c0.m64177c((InterfaceC85419a.TravelContentHeroBanner) this.f42085d, C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), "TravelContentHeroBanner"), this.f42086e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33603a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$f */
    public static final class f implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42087d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42088e;

        /* JADX WARN: Multi-variable type inference failed */
        public f(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42087d = interfaceC85419a;
            this.f42088e = function1;
        }

        /* renamed from: a */
        public final void m33604a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-557648476, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:219)");
            }
            InterfaceC85419a.TravelContentExperienceCard travelContentExperienceCard = (InterfaceC85419a.TravelContentExperienceCard) this.f42087d;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C21883z.m64223c(travelContentExperienceCard, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), "TravelContentExperienceCard"), this.f42088e, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33604a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$g */
    public static final class g implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42089d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42090e;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42089d = interfaceC85419a;
            this.f42090e = function1;
        }

        /* renamed from: a */
        public final void m33605a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1108225219, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:235)");
            }
            C21876s.m64209c((InterfaceC85419a.ProductSearchForm) this.f42089d, this.f42090e, C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "ProductSearchForm"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 7, null), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33605a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ch3.n$h */
    public static final class h implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ BlockComposer f42091d;

        /* renamed from: e */
        public final /* synthetic */ SearchEntryLobItem f42092e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42093f;

        /* JADX WARN: Multi-variable type inference failed */
        public h(BlockComposer blockComposer, SearchEntryLobItem searchEntryLobItem, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42091d = blockComposer;
            this.f42092e = searchEntryLobItem;
            this.f42093f = function1;
        }

        /* renamed from: h */
        public static final Unit m33607h(Function1 function1, Object action) {
            Intrinsics.checkNotNullParameter(action, "action");
            if (action instanceof StorefrontAction) {
                function1.invoke(new InterfaceC75622c.LobSelectorAction((StorefrontAction) action));
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m33608g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1103722393, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:248)");
            }
            BlockComposer blockComposer = this.f42091d;
            SearchEntryLobItem searchEntryLobItem = this.f42092e;
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048a, C18518c.f60318b), 7, null);
            Map<String, ? extends Object> mapM123590j = C41077t.m123590j();
            interfaceC3048a.mo12271u(1691825462);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f42093f);
            final Function1<InterfaceC75622c, Unit> function1 = this.f42093f;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: ch3.o
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8214n.h.m33607h(function1, obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            blockComposer.BlockContent(searchEntryLobItem, modifierM7352o, mapM123590j, (Function1) objMo12199O, interfaceC3048a, 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33608g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$i */
    public static final class i implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42094d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42095e;

        /* JADX WARN: Multi-variable type inference failed */
        public i(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42094d = interfaceC85419a;
            this.f42095e = function1;
        }

        /* renamed from: a */
        public final void m33609a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(145005313, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:265)");
            }
            InterfaceC85419a.TravelContentText travelContentText = (InterfaceC85419a.TravelContentText) this.f42094d;
            Function1<InterfaceC75622c, Unit> function1 = this.f42095e;
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TravelContentText");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C21863f0.m64187c(travelContentText, function1, C1998d1.m7352o(modifierM15206a, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33609a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$j */
    public static final class j implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC85419a f42096d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42097e;

        /* JADX WARN: Multi-variable type inference failed */
        public j(InterfaceC85419a interfaceC85419a, Function1<? super InterfaceC75622c, Unit> function1) {
            this.f42096d = interfaceC85419a;
            this.f42097e = function1;
        }

        /* renamed from: a */
        public final void m33610a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1810879008, i14, -1, "com.experiences.merchandising.ui.MerchandisingContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:281)");
            }
            InterfaceC85419a.ManagedBanner managedBanner = (InterfaceC85419a.ManagedBanner) this.f42096d;
            Function1<InterfaceC75622c, Unit> function1 = this.f42097e;
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C21873p.m64205b(managedBanner, function1, C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, c18518c.m48144E5(interfaceC3048a, i15), c18518c.m48144E5(interfaceC3048a, i15), 2, null), "ManagedBanner"), interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m33610a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ch3.n$k */
    public static final class k implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f42098d;

        /* compiled from: MerchandisingScreen.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ch3.n$k$a */
        public static final class a implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC2021k f42099d;

            public a(InterfaceC2021k interfaceC2021k) {
                this.f42099d = interfaceC2021k;
            }

            /* renamed from: a */
            public final void m33616a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-1974207488, i14, -1, "com.experiences.merchandising.ui.MerchandisingLoadingOverlay.<anonymous>.<anonymous>.<anonymous> (MerchandisingScreen.kt:390)");
                }
                C18422e0.m45866b(AbstractC68185j.c.f272777i, this.f42099d.mo7508d(Modifier.INSTANCE, InterfaceC3070c.INSTANCE.m12802e()), null, interfaceC3048a, AbstractC68185j.c.f272778j, 4);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
                m33616a(interfaceC1813g, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public k(boolean z14) {
            this.f42098d = z14;
        }

        /* renamed from: i */
        public static final int m33613i(int i14) {
            return i14 / 2;
        }

        /* renamed from: k */
        public static final int m33614k(int i14) {
            return i14 / 2;
        }

        /* renamed from: h */
        public final void m33615h(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1468644318, i14, -1, "com.experiences.merchandising.ui.MerchandisingLoadingOverlay.<anonymous> (MerchandisingScreen.kt:377)");
            }
            boolean z14 = this.f42098d;
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12802e());
            C76969y1 c76969y1M240974n = C76914j.m240974n(100, 0, null, 6, null);
            interfaceC3048a.mo12271u(1505621858);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new Function1() { // from class: ch3.p
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C8214n.k.m33613i(((Integer) obj).intValue()));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            AbstractC1840u abstractC1840uM6492F = C1836s.m6492F(c76969y1M240974n, (Function1) objMo12199O);
            C76969y1 c76969y1M240974n2 = C76914j.m240974n(400, 0, null, 6, null);
            interfaceC3048a.mo12271u(1505627458);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ch3.q
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return Integer.valueOf(C8214n.k.m33614k(((Integer) obj).intValue()));
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C1811f.m6367g(z14, modifierMo7508d, abstractC1840uM6492F, C1836s.m6498L(c76969y1M240974n2, (Function1) objMo12199O2), null, C76975c.m241308e(-1974207488, true, new a(c2024l), interfaceC3048a, 54), interfaceC3048a, 200064, 16);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m33615h(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ch3.n$l */
    public static final class l implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f42100d;

        public l(Function0<Unit> function0) {
            this.f42100d = function0;
        }

        /* renamed from: a */
        public final void m33617a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-272671096, i14, -1, "com.experiences.merchandising.ui.MerchandisingScreen.<anonymous> (MerchandisingScreen.kt:93)");
            }
            C8214n.m33596x(this.f42100d, interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m33617a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MerchandisingScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ch3.n$m */
    public static final class m implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f42101d;

        /* renamed from: e */
        public final /* synthetic */ Function1<InterfaceC75622c, Unit> f42102e;

        /* renamed from: f */
        public final /* synthetic */ EGResult<List<InterfaceC85419a>> f42103f;

        /* renamed from: g */
        public final /* synthetic */ BlockComposer f42104g;

        /* renamed from: h */
        public final /* synthetic */ boolean f42105h;

        /* JADX WARN: Multi-variable type inference failed */
        public m(boolean z14, Function1<? super InterfaceC75622c, Unit> function1, EGResult<? extends List<? extends InterfaceC85419a>> eGResult, BlockComposer blockComposer, boolean z15) {
            this.f42101d = z14;
            this.f42102e = function1;
            this.f42103f = eGResult;
            this.f42104g = blockComposer;
            this.f42105h = z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m33620i(Function1 function1) {
            function1.invoke(InterfaceC75622c.j.f306331a);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m33621k(Function1 function1) {
            function1.invoke(InterfaceC75622c.j.f306331a);
            return Unit.f159932a;
        }

        /* JADX WARN: Removed duplicated region for block: B:42:0x00de  */
        /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
        /* renamed from: h */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void m33622h(androidx.compose.foundation.layout.InterfaceC2006f1 r9, androidx.compose.runtime.InterfaceC3048a r10, int r11) {
            /*
                r8 = this;
                java.lang.String r0 = "padding"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                r0 = r11 & 6
                if (r0 != 0) goto L13
                boolean r0 = r10.mo12268t(r9)
                if (r0 == 0) goto L11
                r0 = 4
                goto L12
            L11:
                r0 = 2
            L12:
                r11 = r11 | r0
            L13:
                r0 = r11 & 19
                r1 = 18
                if (r0 != r1) goto L24
                boolean r0 = r10.mo12229d()
                if (r0 != 0) goto L20
                goto L24
            L20:
                r10.mo12256p()
                return
            L24:
                boolean r0 = androidx.compose.runtime.C3049b.m12463J()
                if (r0 == 0) goto L33
                r0 = -1
                java.lang.String r1 = "com.experiences.merchandising.ui.MerchandisingScreen.<anonymous> (MerchandisingScreen.kt:97)"
                r2 = 473416815(0x1c37c46f, float:6.0803505E-22)
                androidx.compose.runtime.C3049b.m12472S(r2, r11, r0, r1)
            L33:
                boolean r0 = r8.f42101d
                r1 = 0
                if (r0 != 0) goto L6f
                r9 = -1404293841(0xffffffffac4c2d2f, float:-2.9015226E-12)
                r10.mo12271u(r9)
                r9 = 370343978(0x1613002a, float:1.1874617E-25)
                r10.mo12271u(r9)
                kotlin.jvm.functions.Function1<ug3.c, kotlin.Unit> r9 = r8.f42102e
                boolean r9 = r10.mo12268t(r9)
                kotlin.jvm.functions.Function1<ug3.c, kotlin.Unit> r11 = r8.f42102e
                java.lang.Object r0 = r10.mo12199O()
                if (r9 != 0) goto L5a
                androidx.compose.runtime.a$a r9 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                java.lang.Object r9 = r9.m12453a()
                if (r0 != r9) goto L62
            L5a:
                ch3.r r0 = new ch3.r
                r0.<init>()
                r10.mo12187I(r0)
            L62:
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                r10.mo12262r()
                ch3.C8214n.m33571C(r0, r10, r1)
                r10.mo12262r()
            L6d:
                r6 = r10
                goto Ld3
            L6f:
                com.expedia.bookings.platformfeatures.result.EGResult<java.util.List<yg3.a>> r0 = r8.f42103f
                boolean r2 = r0 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Error
                if (r2 == 0) goto Lab
                r9 = -1404155085(0xffffffffac4e4b33, float:-2.9316105E-12)
                r10.mo12271u(r9)
                r9 = 370348330(0x1613112a, float:1.1879981E-25)
                r10.mo12271u(r9)
                kotlin.jvm.functions.Function1<ug3.c, kotlin.Unit> r9 = r8.f42102e
                boolean r9 = r10.mo12268t(r9)
                kotlin.jvm.functions.Function1<ug3.c, kotlin.Unit> r11 = r8.f42102e
                java.lang.Object r0 = r10.mo12199O()
                if (r9 != 0) goto L97
                androidx.compose.runtime.a$a r9 = androidx.compose.runtime.InterfaceC3048a.INSTANCE
                java.lang.Object r9 = r9.m12453a()
                if (r0 != r9) goto L9f
            L97:
                ch3.s r0 = new ch3.s
                r0.<init>()
                r10.mo12187I(r0)
            L9f:
                kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
                r10.mo12262r()
                ch3.C8214n.m33569A(r0, r10, r1)
                r10.mo12262r()
                goto L6d
            Lab:
                boolean r0 = r0 instanceof com.expedia.bookings.platformfeatures.result.EGResult.Success
                if (r0 == 0) goto Lc9
                r0 = -1404013415(0xffffffffac507499, float:-2.9623303E-12)
                r10.mo12271u(r0)
                com.expedia.bookings.androidcommon.template.block.composer.BlockComposer r3 = r8.f42104g
                com.expedia.bookings.platformfeatures.result.EGResult<java.util.List<yg3.a>> r0 = r8.f42103f
                r4 = r0
                com.expedia.bookings.platformfeatures.result.EGResult$Success r4 = (com.expedia.bookings.platformfeatures.result.EGResult.Success) r4
                kotlin.jvm.functions.Function1<ug3.c, kotlin.Unit> r5 = r8.f42102e
                r7 = r11 & 14
                r2 = r9
                r6 = r10
                ch3.C8214n.m33598z(r2, r3, r4, r5, r6, r7)
                r6.mo12262r()
                goto Ld3
            Lc9:
                r6 = r10
                r9 = -1403765167(0xffffffffac543e51, float:-3.0161605E-12)
                r6.mo12271u(r9)
                r6.mo12262r()
            Ld3:
                boolean r8 = r8.f42105h
                ch3.C8214n.m33570B(r8, r6, r1)
                boolean r8 = androidx.compose.runtime.C3049b.m12463J()
                if (r8 == 0) goto Le1
                androidx.compose.runtime.C3049b.m12471R()
            Le1:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: ch3.C8214n.m.m33622h(androidx.compose.foundation.layout.f1, androidx.compose.runtime.a, int):void");
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m33622h(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: j */
    public static final void m33582j(final InterfaceC2006f1 interfaceC2006f1, final BlockComposer blockComposer, final EGResult.Success<? extends List<? extends InterfaceC85419a>> success, final Function1<? super InterfaceC75622c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1127814437);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC2006f1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(blockComposer) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(success) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1127814437, i15, -1, "com.experiences.merchandising.ui.MerchandisingContent (MerchandisingScreen.kt:127)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            final float fM48144E5 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
            final float fM48144E52 = c18518c.m48144E5(interfaceC3048aMo12172C, i16);
            final boolean zM222936a = C71274b0.m222936a((AbstractC74583o) interfaceC3048aMo12172C.mo12231e(C66903q.m209714M()));
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7347j = C1998d1.m7347j(C2043r1.m7573h(C3519q2.m15206a(companion, "MerchandisingContent"), 0.0f, 1, null), interfaceC2006f1);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7347j);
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
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(0.0f, 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 7, null);
            Modifier modifierM15206a = C3519q2.m15206a(companion, "MerchandisingContentLazyColumn");
            interfaceC3048aMo12172C.mo12271u(-771997013);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(success) | ((i15 & 7168) == 2048) | interfaceC3048aMo12172C.mo12277w(fM48144E5) | interfaceC3048aMo12172C.mo12277w(fM48144E52) | interfaceC3048aMo12172C.mo12274v(zM222936a) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function1 function12 = new Function1() { // from class: ch3.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C8214n.m33583k(success, fM48144E5, fM48144E52, function1, zM222936a, blockComposer, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function12);
                objMo12199O = function12;
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7739a(modifierM15206a, null, interfaceC2006f1M7342e, false, null, null, null, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 6, Constants.SWIPE_THRESHOLD_VELOCITY);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33584l(interfaceC2006f1, blockComposer, success, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m33583k(EGResult.Success success, float f14, float f15, Function1 function1, boolean z14, BlockComposer blockComposer, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        for (InterfaceC85419a interfaceC85419a : (Iterable) success.getData()) {
            if (interfaceC85419a instanceof InterfaceC85419a.CollectionLodgingCarousel) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1390230591, true, new b(success, interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.CollectionLodgingList) {
                InterfaceC85419a.CollectionLodgingList collectionLodgingList = (InterfaceC85419a.CollectionLodgingList) interfaceC85419a;
                C21860e.m64181b(LazyColumn, ((List) success.getData()).indexOf(interfaceC85419a), collectionLodgingList.getPageName(), collectionLodgingList.m268395d(), function1, new CollectionLodgingListPaddings(C42759h.m134760k(f14), C42759h.m134760k(f15), null), z14);
                InterfaceC2252x.m8447f(LazyColumn, null, null, C8201a.f42045a.m33564a(), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.DiscoveryFlightModule) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-1260302265, true, new c(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.DiscoveryPackageModule) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(405571430, true, new d(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentHeroBanner) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(2071445125, true, new e(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentExperienceCard) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(-557648476, true, new f(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.ProductSearchForm) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1108225219, true, new g(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.LobSelector) {
                SearchEntryLobItem searchEntryLobItem = ((InterfaceC85419a.LobSelector) interfaceC85419a).getSearchEntryLobItem();
                if (searchEntryLobItem != null) {
                    InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1103722393, true, new h(blockComposer, searchEntryLobItem, function1)), 3, null);
                }
            } else if (interfaceC85419a instanceof InterfaceC85419a.TravelContentText) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(145005313, true, new i(interfaceC85419a, function1)), 3, null);
            } else if (interfaceC85419a instanceof InterfaceC85419a.ManagedBanner) {
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(1810879008, true, new j(interfaceC85419a, function1)), 3, null);
            } else {
                if (!(interfaceC85419a instanceof InterfaceC85419a.SignInButton)) {
                    throw new NoWhenBranchMatchedException();
                }
                InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(238207912, true, new a(interfaceC85419a, function1)), 3, null);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m33584l(InterfaceC2006f1 interfaceC2006f1, BlockComposer blockComposer, EGResult.Success success, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33582j(interfaceC2006f1, blockComposer, success, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m33585m(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-415588521);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-415588521, i15, -1, "com.experiences.merchandising.ui.MerchandisingErrorContent (MerchandisingScreen.kt:313)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7348k(modifierM7571f, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), "MerchandisingErrorContent");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7421b(), InterfaceC3070c.INSTANCE.m12804g(), interfaceC3048aMo12172C, 54);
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
            C18465v0.m46468a(C71330i.m223057b(C10001R.string.default_results_screen_error_heading, interfaceC3048aMo12172C, 0), new AbstractC52073a.d(EnumC52076d.f208150g, null, C33519j.INSTANCE.m99525a(), null, 10, null), null, 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.d.f208128f << 3, 60);
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            EGDSButtonKt.m45617f(new EGDSButtonAttributes(AbstractC82441k.d.f340283b, null, C71330i.m223057b(C10001R.string.retry, interfaceC3048aMo12172C, 0), false, false, false, null, 122, null), function0, C3519q2.m15206a(companion, "MerchandisingRetryButton"), null, interfaceC3048aMo12172C, ((i15 << 3) & 112) | 384, 8);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33586n(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m33586n(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33585m(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m33587o(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-100121782);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-100121782, i15, -1, "com.experiences.merchandising.ui.MerchandisingLoadingOverlay (MerchandisingScreen.kt:367)");
            }
            C1811f.m6367g(z14, C3519q2.m15206a(C1882e.m6778d(C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null), ColorKt.Color(2147483648L), null, 2, null), "MerchandisingLoadingOverlay"), C1836s.m6522o(C76914j.m240974n(300, 0, null, 6, null), 0.0f, 2, null), AbstractC1844w.INSTANCE.m6616a(), null, C76975c.m241308e(-1468644318, true, new k(z14), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 197040 | (i15 & 14), 16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33588p(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m33588p(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33587o(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m33589q(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-204240112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-204240112, i15, -1, "com.experiences.merchandising.ui.MerchandisingNoInternetDialog (MerchandisingScreen.kt:342)");
            }
            interfaceC3048aMo12172C.mo12271u(321968017);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.TRUE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            DialogFactory.Companion companion2 = DialogFactory.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(321970869);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: ch3.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8214n.m33591s(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            Function0<Unit> function02 = (Function0) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(321972735);
            boolean z14 = (i15 & 14) == 4;
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function0() { // from class: ch3.k
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C8214n.m33592t(function0, interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            companion2.NoInternetRetryDialog(function02, (Function0) objMo12199O3, interfaceC3048aMo12172C, 390);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33593u(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final void m33590r(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: s */
    public static final Unit m33591s(InterfaceC53449i1 interfaceC53449i1) {
        m33590r(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m33592t(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
        m33590r(interfaceC53449i1, false);
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m33593u(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33589q(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final void m33594v(@NotNull final MerchandisingScreenState state, @NotNull final BlockComposer blockComposer, @NotNull final Function0<Unit> onBackPressed, @NotNull final Function1<? super InterfaceC75622c, Unit> onAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(blockComposer, "blockComposer");
        Intrinsics.checkNotNullParameter(onBackPressed, "onBackPressed");
        Intrinsics.checkNotNullParameter(onAction, "onAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-22688019);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(blockComposer) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onBackPressed) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onAction) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-22688019, i15, -1, "com.experiences.merchandising.ui.MerchandisingScreen (MerchandisingScreen.kt:85)");
            }
            EGResult<List<InterfaceC85419a>> eGResultM28565c = state.m28565c();
            boolean isOnline = state.getIsOnline();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2821u2.m11207a(C3519q2.m15206a(Modifier.INSTANCE, "MerchandisingScreen"), null, C76975c.m241308e(-272671096, true, new l(onBackPressed), interfaceC3048aMo12172C, 54), null, null, null, 0, false, null, false, null, 0.0f, 0L, 0L, 0L, 0L, 0L, C76975c.m241308e(473416815, true, new m(isOnline, onAction, eGResultM28565c, blockComposer, (eGResultM28565c instanceof EGResult.Loading) && isOnline), interfaceC3048aMo12172C, 54), interfaceC3048a2, 390, 12582912, 131066);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.e
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33595w(state, blockComposer, onBackPressed, onAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m33595w(MerchandisingScreenState merchandisingScreenState, BlockComposer blockComposer, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33594v(merchandisingScreenState, blockComposer, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m33596x(final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1004670045);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12203Q(function0) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1004670045, i15, -1, "com.experiences.merchandising.ui.MerchandisingToolbar (MerchandisingScreen.kt:357)");
            }
            C29279h.m87161b(new AbstractC54976y.a(EnumC54973v.f217488e), EnumC54971t.f217475e, function0, C3519q2.m15206a(Modifier.INSTANCE, "MerchandisingToolbar"), null, null, null, false, null, null, null, null, null, interfaceC3048aMo12172C, AbstractC54976y.a.f217507d | 3120 | ((i15 << 6) & 896), 0, 8176);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ch3.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C8214n.m33597y(function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m33597y(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m33596x(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
