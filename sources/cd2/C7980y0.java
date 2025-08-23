package cd2;

import ae2.C0709j1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.IdentityInput;
import md0.PrimaryCarCriteriaInput;
import md0.PrimaryCruiseCriteriaInput;
import md0.PrimaryProductShoppingCriteriaInput;
import md0.xx1;
import org.jetbrains.annotations.NotNull;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66903q;
import tj0.InterfaceC72640c0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.InterfaceC76873n;
import vj0.InterfaceC77835d;
import w12.EnumC78671a;

/* compiled from: LodgingPropertyViewModel.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0085\u0001\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0017\u0010\u001d\u001a\u00020\u00002\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001e\u001a\u0011\u0010 \u001a\u00020\u001f*\u00020\u0004¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lae2/j1;", "mapViewModel", "Ltz2/o;", "experimentProvider", "Lmd0/ck1;", "identityInput", "", "", "cachedShortlist", "Lcd2/q;", "config", "Ltz2/v;", "tracking", "loadingMessage", "Lvj0/d;", "signalProvider", "Luz2/n;", "sharedUIRepo", "Ltj0/c0;", "rumTrackable", "Ltz2/u;", "telemetryProvider", "Lcd2/x0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lmd0/xx1;Lae2/j1;Ltz2/o;Lmd0/ck1;Ljava/util/Set;Lcd2/q;Ltz2/v;Ljava/lang/String;Lvj0/d;Luz2/n;Ltj0/c0;Ltz2/u;Landroidx/compose/runtime/a;III)Lcd2/x0;", "Lmd0/jw2;", "criteria", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/jw2;)Lmd0/xx1;", "", "b", "(Ltz2/o;)Z", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cd2.y0 */
/* loaded from: classes19.dex */
public final class C7980y0 {

    /* compiled from: LodgingPropertyViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J'\u0010\u0006\u001a\u00028\u0000\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0016¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"cd2/y0$a", "Landroidx/lifecycle/g1$c;", "Landroidx/lifecycle/d1;", "T", "Ljava/lang/Class;", "modelClass", "create", "(Ljava/lang/Class;)Landroidx/lifecycle/d1;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cd2.y0$a */
    public static final class a implements C4095g1.c {

        /* renamed from: b */
        public final /* synthetic */ xx1 f40980b;

        /* renamed from: c */
        public final /* synthetic */ C0709j1 f40981c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC74583o f40982d;

        /* renamed from: e */
        public final /* synthetic */ IdentityInput f40983e;

        /* renamed from: f */
        public final /* synthetic */ Set<String> f40984f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC7947q f40985g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f40986h;

        /* renamed from: i */
        public final /* synthetic */ String f40987i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC77835d f40988j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC76873n f40989k;

        /* renamed from: l */
        public final /* synthetic */ InterfaceC72640c0 f40990l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC74589u f40991m;

        public a(xx1 xx1Var, C0709j1 c0709j1, AbstractC74583o abstractC74583o, IdentityInput identityInput, Set<String> set, InterfaceC7947q interfaceC7947q, InterfaceC74590v interfaceC74590v, String str, InterfaceC77835d interfaceC77835d, InterfaceC76873n interfaceC76873n, InterfaceC72640c0 interfaceC72640c0, InterfaceC74589u interfaceC74589u) {
            this.f40980b = xx1Var;
            this.f40981c = c0709j1;
            this.f40982d = abstractC74583o;
            this.f40983e = identityInput;
            this.f40984f = set;
            this.f40985g = interfaceC7947q;
            this.f40986h = interfaceC74590v;
            this.f40987i = str;
            this.f40988j = interfaceC77835d;
            this.f40989k = interfaceC76873n;
            this.f40990l = interfaceC72640c0;
            this.f40991m = interfaceC74589u;
        }

        @Override // androidx.view.C4095g1.c
        public <T extends AbstractC4086d1> T create(Class<T> modelClass) {
            Intrinsics.checkNotNullParameter(modelClass, "modelClass");
            return new C7976x0(this.f40980b, this.f40981c, this.f40982d, this.f40983e, this.f40984f, this.f40985g, this.f40986h, this.f40987i, this.f40988j, this.f40989k, this.f40990l, this.f40991m);
        }
    }

    @NotNull
    /* renamed from: a */
    public static final xx1 m32911a(PrimaryProductShoppingCriteriaInput primaryProductShoppingCriteriaInput) {
        AbstractC46506w0<PrimaryCruiseCriteriaInput> abstractC46506w0M152376b;
        AbstractC46506w0<PrimaryCarCriteriaInput> abstractC46506w0M152375a;
        PrimaryCruiseCriteriaInput primaryCruiseCriteriaInputM146515a = null;
        if (((primaryProductShoppingCriteriaInput == null || (abstractC46506w0M152375a = primaryProductShoppingCriteriaInput.m152375a()) == null) ? null : abstractC46506w0M152375a.m146515a()) != null) {
            return xx1.f206404h;
        }
        if (primaryProductShoppingCriteriaInput != null && (abstractC46506w0M152376b = primaryProductShoppingCriteriaInput.m152376b()) != null) {
            primaryCruiseCriteriaInputM146515a = abstractC46506w0M152376b.m146515a();
        }
        return primaryCruiseCriteriaInputM146515a != null ? xx1.f206405i : xx1.f206408l;
    }

    /* renamed from: b */
    public static final boolean m32912b(@NotNull AbstractC74583o abstractC74583o) {
        Intrinsics.checkNotNullParameter(abstractC74583o, "<this>");
        return abstractC74583o.resolveExperiment(EnumC78671a.f322376D.getId()).isVariant1();
    }

    @NotNull
    /* renamed from: c */
    public static final C7976x0 m32913c(@NotNull xx1 lineOfBusiness, @NotNull C0709j1 mapViewModel, AbstractC74583o abstractC74583o, IdentityInput identityInput, Set<String> set, InterfaceC7947q interfaceC7947q, @NotNull InterfaceC74590v tracking, @NotNull String loadingMessage, @NotNull InterfaceC77835d signalProvider, InterfaceC76873n interfaceC76873n, InterfaceC72640c0 interfaceC72640c0, InterfaceC74589u interfaceC74589u, InterfaceC3048a interfaceC3048a, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(mapViewModel, "mapViewModel");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(loadingMessage, "loadingMessage");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        interfaceC3048a.mo12271u(2090842348);
        AbstractC74583o abstractC74583o2 = (i16 & 4) != 0 ? (AbstractC74583o) interfaceC3048a.mo12231e(C66903q.m209714M()) : abstractC74583o;
        Set<String> setM123629e = (i16 & 16) != 0 ? C41081x.m123629e() : set;
        InterfaceC76873n interfaceC76873n2 = (i16 & 512) != 0 ? null : interfaceC76873n;
        InterfaceC72640c0 interfaceC72640c02 = (i16 & 1024) != 0 ? (InterfaceC72640c0) interfaceC3048a.mo12231e(C66903q.m209718Q()) : interfaceC72640c0;
        InterfaceC74589u interfaceC74589u2 = (i16 & 2048) != 0 ? (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T()) : interfaceC74589u;
        if (C3049b.m12463J()) {
            C3049b.m12472S(2090842348, i14, i15, "com.eg.shareduicomponents.lodging.propertyListing.lodgingPropertyViewModel (LodgingPropertyViewModel.kt:88)");
        }
        a aVar = new a(lineOfBusiness, mapViewModel, abstractC74583o2, identityInput, setM123629e, interfaceC7947q, tracking, loadingMessage, signalProvider, interfaceC76873n2, interfaceC72640c02, interfaceC74589u2);
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C7976x0.class), interfaceC4101i1M258235a, "LodgingPropertyViewModelV2", aVar, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 384, 0);
        interfaceC3048a.mo12221Z();
        C7976x0 c7976x0 = (C7976x0) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c7976x0;
    }
}
