package md0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import ma.C46493q;
import ma.C46500t0;
import org.jetbrains.annotations.NotNull;

/* compiled from: MultiItemSessionMutations.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m122960d2 = {"Lmd0/pd2;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes17.dex */
public final class pd2 {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    @NotNull
    public static final C46493q f197667b = new C46493q.a("activities").m146467a();

    /* renamed from: c */
    @NotNull
    public static final C46493q f197668c = new C46493q.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS).m146467a();

    /* renamed from: d */
    @NotNull
    public static final C46493q f197669d = new C46493q.a("groundTransfers").m146467a();

    /* renamed from: e */
    @NotNull
    public static final C46493q f197670e = new C46493q.a("sessionId").m146467a();

    /* renamed from: f */
    @NotNull
    public static final C46493q f197671f = new C46493q.a("searchCriteria").m146467a();

    /* renamed from: g */
    @NotNull
    public static final C46493q f197672g = new C46493q.a("sessionId").m146467a();

    /* renamed from: h */
    @NotNull
    public static final C46493q f197673h = new C46493q.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS).m146467a();

    /* renamed from: i */
    @NotNull
    public static final C46493q f197674i = new C46493q.a("changeAction").m146467a();

    /* renamed from: j */
    @NotNull
    public static final C46493q f197675j = new C46493q.a("flights").m146467a();

    /* renamed from: k */
    @NotNull
    public static final C46493q f197676k = new C46493q.a("priceToken").m146467a();

    /* renamed from: l */
    @NotNull
    public static final C46493q f197677l = new C46493q.a("properties").m146467a();

    /* renamed from: m */
    @NotNull
    public static final C46493q f197678m = new C46493q.a("sessionId").m146467a();

    /* renamed from: n */
    @NotNull
    public static final C46493q f197679n = new C46493q.a("searchContext").m146467a();

    /* renamed from: o */
    @NotNull
    public static final C46493q f197680o = new C46493q.a("activities").m146467a();

    /* renamed from: p */
    @NotNull
    public static final C46493q f197681p = new C46493q.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS).m146467a();

    /* renamed from: q */
    @NotNull
    public static final C46493q f197682q = new C46493q.a("groundTransfers").m146467a();

    /* renamed from: r */
    @NotNull
    public static final C46493q f197683r = new C46493q.a("sessionId").m146467a();

    /* renamed from: s */
    @NotNull
    public static final C46493q f197684s = new C46493q.a("packageOfferId").m146467a();

    /* renamed from: t */
    @NotNull
    public static final C46493q f197685t = new C46493q.a("sessionId").m146467a();

    /* renamed from: u */
    @NotNull
    public static final C46493q f197686u = new C46493q.a(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS).m146467a();

    /* renamed from: v */
    @NotNull
    public static final C46493q f197687v = new C46493q.a("dealMarker").m146467a();

    /* renamed from: w */
    @NotNull
    public static final C46493q f197688w = new C46493q.a("flights").m146467a();

    /* renamed from: x */
    @NotNull
    public static final C46493q f197689x = new C46493q.a("priceToken").m146467a();

    /* renamed from: y */
    @NotNull
    public static final C46493q f197690y = new C46493q.a("properties").m146467a();

    /* renamed from: z */
    @NotNull
    public static final C46493q f197691z = new C46493q.a("sessionId").m146467a();

    /* renamed from: A */
    @NotNull
    public static final C46493q f197661A = new C46493q.a("activity").m146467a();

    /* renamed from: B */
    @NotNull
    public static final C46493q f197662B = new C46493q.a("flights").m146467a();

    /* renamed from: C */
    @NotNull
    public static final C46493q f197663C = new C46493q.a("priceToken").m146467a();

    /* renamed from: D */
    @NotNull
    public static final C46493q f197664D = new C46493q.a("sessionId").m146467a();

    /* renamed from: E */
    @NotNull
    public static final C46500t0 f197665E = new C46500t0.a("MultiItemSessionMutations").m146488a();

    /* compiled from: MultiItemSessionMutations.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b8\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010\u0006\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u0006\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u0006\u001a\u0004\b\u000e\u0010\bR\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0006\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0011\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0006\u001a\u0004\b\u0012\u0010\bR\u0017\u0010\u0013\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0006\u001a\u0004\b\u0014\u0010\bR\u0017\u0010\u0015\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0006\u001a\u0004\b\u0016\u0010\bR\u0017\u0010\u0017\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0006\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0006\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0006\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0006\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0006\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u0006\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b#\u0010\u0006\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b%\u0010\u0006\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b'\u0010\u0006\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b)\u0010\u0006\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b+\u0010\u0006\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b-\u0010\u0006\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b/\u0010\u0006\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b1\u0010\u0006\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b3\u0010\u0006\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u0010\u0006\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u0010\u0006\u001a\u0004\b8\u0010\bR\u0017\u00109\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u0010\u0006\u001a\u0004\b:\u0010\bR\u0017\u0010;\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b;\u0010\u0006\u001a\u0004\b<\u0010\bR\u0017\u0010>\u001a\u00020=8\u0006¢\u0006\f\n\u0004\b>\u0010?\u001a\u0004\b@\u0010A¨\u0006B"}, m122960d2 = {"Lmd0/pd2$a;", "", "<init>", "()V", "Lma/q;", "__addProducts_activities", "Lma/q;", "b", "()Lma/q;", "__addProducts_cars", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "__addProducts_groundTransfers", "d", "__addProducts_sessionId", "e", "__changeSelectedProduct_cars", PhoneLaunchActivity.TAG, "__changeSelectedProduct_changeAction", "g", "__changeSelectedProduct_flights", "h", "__changeSelectedProduct_priceToken", "i", "__changeSelectedProduct_properties", "j", "__changeSelectedProduct_sessionId", "k", "__initiate_searchContext", "l", "__removeProducts_activities", "m", "__removeProducts_cars", "n", "__removeProducts_groundTransfers", "o", "__removeProducts_sessionId", "p", "__selectPackage_packageOfferId", "q", "__selectPackage_sessionId", "r", "__selectProducts_cars", "s", "__selectProducts_dealMarker", "t", "__selectProducts_flights", "u", "__selectProducts_priceToken", Defaults.ABLY_VERSION_PARAM, "__selectProducts_properties", "w", "__selectProducts_sessionId", "x", "__updateProduct_activity", "y", "__updateProduct_flights", "z", "__updateProduct_priceToken", "A", "__updateProduct_sessionId", "B", "Lma/t0;", "type", "Lma/t0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lma/t0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: md0.pd2$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: A */
        public final C46493q m155568A() {
            return pd2.f197663C;
        }

        @NotNull
        /* renamed from: B */
        public final C46493q m155569B() {
            return pd2.f197664D;
        }

        @NotNull
        /* renamed from: a */
        public final C46500t0 m155570a() {
            return pd2.f197665E;
        }

        @NotNull
        /* renamed from: b */
        public final C46493q m155571b() {
            return pd2.f197667b;
        }

        @NotNull
        /* renamed from: c */
        public final C46493q m155572c() {
            return pd2.f197668c;
        }

        @NotNull
        /* renamed from: d */
        public final C46493q m155573d() {
            return pd2.f197669d;
        }

        @NotNull
        /* renamed from: e */
        public final C46493q m155574e() {
            return pd2.f197670e;
        }

        @NotNull
        /* renamed from: f */
        public final C46493q m155575f() {
            return pd2.f197673h;
        }

        @NotNull
        /* renamed from: g */
        public final C46493q m155576g() {
            return pd2.f197674i;
        }

        @NotNull
        /* renamed from: h */
        public final C46493q m155577h() {
            return pd2.f197675j;
        }

        @NotNull
        /* renamed from: i */
        public final C46493q m155578i() {
            return pd2.f197676k;
        }

        @NotNull
        /* renamed from: j */
        public final C46493q m155579j() {
            return pd2.f197677l;
        }

        @NotNull
        /* renamed from: k */
        public final C46493q m155580k() {
            return pd2.f197678m;
        }

        @NotNull
        /* renamed from: l */
        public final C46493q m155581l() {
            return pd2.f197679n;
        }

        @NotNull
        /* renamed from: m */
        public final C46493q m155582m() {
            return pd2.f197680o;
        }

        @NotNull
        /* renamed from: n */
        public final C46493q m155583n() {
            return pd2.f197681p;
        }

        @NotNull
        /* renamed from: o */
        public final C46493q m155584o() {
            return pd2.f197682q;
        }

        @NotNull
        /* renamed from: p */
        public final C46493q m155585p() {
            return pd2.f197683r;
        }

        @NotNull
        /* renamed from: q */
        public final C46493q m155586q() {
            return pd2.f197684s;
        }

        @NotNull
        /* renamed from: r */
        public final C46493q m155587r() {
            return pd2.f197685t;
        }

        @NotNull
        /* renamed from: s */
        public final C46493q m155588s() {
            return pd2.f197686u;
        }

        @NotNull
        /* renamed from: t */
        public final C46493q m155589t() {
            return pd2.f197687v;
        }

        @NotNull
        /* renamed from: u */
        public final C46493q m155590u() {
            return pd2.f197688w;
        }

        @NotNull
        /* renamed from: v */
        public final C46493q m155591v() {
            return pd2.f197689x;
        }

        @NotNull
        /* renamed from: w */
        public final C46493q m155592w() {
            return pd2.f197690y;
        }

        @NotNull
        /* renamed from: x */
        public final C46493q m155593x() {
            return pd2.f197691z;
        }

        @NotNull
        /* renamed from: y */
        public final C46493q m155594y() {
            return pd2.f197661A;
        }

        @NotNull
        /* renamed from: z */
        public final C46493q m155595z() {
            return pd2.f197662B;
        }

        public Companion() {
        }
    }
}
