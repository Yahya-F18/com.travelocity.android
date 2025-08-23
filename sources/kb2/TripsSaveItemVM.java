package kb2;

import ab2.C0429b;
import android.content.Context;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.Map;
import java.util.Set;
import ke.UisPrimeClientSideAnalytics;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.ContextInput;
import md0.EnumC49272mm;
import md0.IdentityInput;
import md0.TripsPlanInput;
import md0.TripsSaveItemAttributesInput;
import md0.TripsSubscriptionAttributesInput;
import md0.mt0;
import org.jetbrains.annotations.NotNull;
import pz2.EnumC61722i;
import s30.TripsChangeSaveItemState;
import s30.TripsCoachmark;
import s30.TripsSaveActionSheet;
import s30.TripsSaveItem;
import s30.TripsView;
import st2.C69680f0;
import tv2.C74237f0;
import tv2.C74239g0;
import tv2.C74245j0;
import tz2.AbstractC74583o;
import tz2.InterfaceC74590v;
import w12.EnumC78671a;
import wt2.C80866a;
import za2.AbstractC86996p;

/* compiled from: TripsSaveItemVM.kt */
@Metadata(m122959d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b-\b\u0087\b\u0018\u0000 |2\u00020\u0001:\u0002dWB\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b \u0010!J\u0013\u0010#\u001a\u00020\u0007*\u00020\"H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010'\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%H\u0002¢\u0006\u0004\b'\u0010(J\u0013\u0010*\u001a\u00020\u0005*\u00020)H\u0002¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\u0005¢\u0006\u0004\b,\u0010\u001cJ\r\u0010-\u001a\u00020\u0005¢\u0006\u0004\b-\u0010\u001cJ\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u001cJ\r\u0010/\u001a\u00020\u0005¢\u0006\u0004\b/\u0010\u001cJ\r\u00100\u001a\u00020\u001f¢\u0006\u0004\b0\u00101J)\u00107\u001a\u00020\u001f2\u0006\u00103\u001a\u0002022\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000205\u0012\u0004\u0012\u00020\u001f04¢\u0006\u0004\b7\u00108J)\u0010:\u001a\u00020\u001f2\u0006\u00103\u001a\u0002022\u0012\u00106\u001a\u000e\u0012\u0004\u0012\u000209\u0012\u0004\u0012\u00020\u001f04¢\u0006\u0004\b:\u00108J\u001d\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020)2\u0006\u0010&\u001a\u00020%¢\u0006\u0004\b=\u0010>J\u001d\u0010@\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010?\u001a\u00020\u0005¢\u0006\u0004\b@\u0010AJ\u0015\u0010C\u001a\u00020\u001f2\u0006\u0010B\u001a\u000205¢\u0006\u0004\bC\u0010DJ\u001d\u0010G\u001a\u00020\u001f2\u0006\u0010F\u001a\u00020E2\u0006\u0010\u001e\u001a\u00020\u001d¢\u0006\u0004\bG\u0010HJ\u001d\u0010I\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%2\u0006\u0010;\u001a\u00020)¢\u0006\u0004\bI\u0010JJ\r\u0010L\u001a\u00020K¢\u0006\u0004\bL\u0010MJ\u001f\u0010N\u001a\u00020\u001f2\u0006\u0010;\u001a\u00020)2\u0006\u0010&\u001a\u00020%H\u0000¢\u0006\u0004\bN\u0010OJ\u000f\u0010P\u001a\u00020\u0005H\u0000¢\u0006\u0004\bP\u0010\u001cJ\u0015\u0010Q\u001a\u00020\u00052\u0006\u0010&\u001a\u00020%¢\u0006\u0004\bQ\u0010(J\u0015\u0010S\u001a\u00020\u00052\u0006\u0010B\u001a\u00020R¢\u0006\u0004\bS\u0010TJ\u0017\u0010U\u001a\u00020\u001f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\bU\u0010VJ\u0098\u0001\u0010W\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\r\u001a\u00020\f2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00132\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0018\u001a\u00020\u0017HÆ\u0001¢\u0006\u0004\bW\u0010XJ\u0010\u0010Y\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\bY\u0010ZJ\u0010\u0010\\\u001a\u00020[HÖ\u0001¢\u0006\u0004\b\\\u0010]J\u001a\u0010_\u001a\u00020\u00052\b\u0010^\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b_\u0010`R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bW\u0010a\u001a\u0004\bb\u0010cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\bf\u0010gR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\bb\u0010h\u001a\u0004\bi\u0010ZR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\bl\u0010mR\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\bn\u0010k\u001a\u0004\bo\u0010mR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\bf\u0010p\u001a\u0004\bq\u0010rR$\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\bi\u0010s\u001a\u0004\bt\u0010u\"\u0004\bv\u0010VR\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\bw\u0010x\u001a\u0004\bw\u0010yR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b=\u0010h\u001a\u0004\bz\u0010ZR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bl\u0010{\u001a\u0004\b|\u0010}R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bo\u0010~\u001a\u0004\bn\u0010\u007fR\u0015\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\bL\u0010\u0080\u0001R&\u0010\u0084\u0001\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0015\n\u0005\bq\u0010\u0081\u0001\u001a\u0004\bj\u0010\u001c\"\u0006\b\u0082\u0001\u0010\u0083\u0001R(\u0010\u0087\u0001\u001a\u00020\u00052\u0007\u0010\u0085\u0001\u001a\u00020\u00058\u0006@BX\u0086\u000e¢\u0006\u000e\n\u0005\bt\u0010\u0081\u0001\u001a\u0005\b\u0086\u0001\u0010\u001c¨\u0006\u0088\u0001"}, m122960d2 = {"Lkb2/s1;", "", "Lkb2/o1;", C20314k.a.f69536h, "Ln0/i1;", "", "initialChecked", "", "itemId", "Lkb2/r1;", "remove", "save", "Lkb2/w;", "source", "Ls30/zj$e;", "subscriptionAttributes", "Lmd0/mt0;", "lob", "subscriberId", "Lkb2/z1;", "viewType", "Ls30/w4;", "coachMark", "Lwt2/a;", "intentLauncher", "<init>", "(Lkb2/o1;Ln0/i1;Ljava/lang/String;Lkb2/r1;Lkb2/r1;Lkb2/w;Ls30/zj$e;Lmd0/mt0;Ljava/lang/String;Lkb2/z1;Ls30/w4;Lwt2/a;)V", "C", "()Z", "Ltz2/v;", "tracking", "", "I", "(Ltz2/v;)V", "Lke/m4;", "H", "(Lke/m4;)Ljava/lang/String;", "Ltz2/o;", "localExperimentProvider", "y", "(Ltz2/o;)Z", "Lmd0/u40;", "s", "(Lmd0/u40;)Z", "t", "w", "z", "D", "F", "()V", "Ls30/ip$i;", "sideEffect", "Lkotlin/Function1;", "Ltv2/j0;", "publishSignal", "q", "(Ls30/ip$i;Lkotlin/jvm/functions/Function1;)V", "Ltv2/f0;", "p", "contextInput", "Lkb2/s1$b;", "i", "(Lmd0/u40;Ltz2/o;)Lkb2/s1$b;", "swipe", "J", "(Ltz2/v;Z)V", "signal", "r", "(Ltv2/j0;)V", "Landroid/content/Context;", "context", "E", "(Landroid/content/Context;Ltz2/v;)V", "x", "(Ltz2/o;Lmd0/u40;)Z", "Lkb2/a0;", "l", "()Lkb2/a0;", "G", "(Lmd0/u40;Ltz2/o;)V", "A", Defaults.ABLY_VERSION_PARAM, "Ltv2/g0;", "B", "(Ltv2/g0;)Z", "K", "(Ls30/zj$e;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkb2/o1;Ln0/i1;Ljava/lang/String;Lkb2/r1;Lkb2/r1;Lkb2/w;Ls30/zj$e;Lmd0/mt0;Ljava/lang/String;Lkb2/z1;Ls30/w4;Lwt2/a;)Lkb2/s1;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lkb2/o1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkb2/o1;", "b", "Ln0/i1;", PhoneLaunchActivity.TAG, "()Ln0/i1;", "Ljava/lang/String;", "g", "d", "Lkb2/r1;", "j", "()Lkb2/r1;", "e", "k", "Lkb2/w;", "m", "()Lkb2/w;", "Ls30/zj$e;", "n", "()Ls30/zj$e;", "setSubscriptionAttributes", "h", "Lmd0/mt0;", "()Lmd0/mt0;", "getSubscriberId", "Lkb2/z1;", "o", "()Lkb2/z1;", "Ls30/w4;", "()Ls30/w4;", "Lwt2/a;", "Z", "setCanShowCoachMark", "(Z)V", "canShowCoachMark", "value", "u", "isCoachMarkShown", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kb2.s1, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class TripsSaveItemVM {

    /* renamed from: p */
    public static final int f151658p = 8;

    /* renamed from: q */
    @NotNull
    public static final Set<mt0> f151659q = C41081x.m123634j(mt0.f195970l, mt0.f195965g);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AbstractC39099o1 attributes;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC53449i1<Boolean> initialChecked;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String itemId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsSaveItemPropertiesData remove;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripsSaveItemPropertiesData save;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC39121w source;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public TripsSaveItem.SubscriptionAttributes subscriptionAttributes;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final mt0 lob;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String subscriberId;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final AbstractC39132z1 viewType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final TripsCoachmark coachMark;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final C80866a intentLauncher;

    /* renamed from: m, reason: from kotlin metadata */
    public boolean canShowCoachMark;

    /* renamed from: n, reason: from kotlin metadata */
    public boolean isCoachMarkShown;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: TripsSaveItemVM.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lkb2/s1$b;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kb2.s1$b */
    public static final class b {

        /* renamed from: d */
        public static final b f151674d = new b("LAUNCH_SIGN_IN_URL", 0);

        /* renamed from: e */
        public static final b f151675e = new b("NO_CHANGE", 1);

        /* renamed from: f */
        public static final /* synthetic */ b[] f151676f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f151677g;

        static {
            b[] bVarArrM116860a = m116860a();
            f151676f = bVarArrM116860a;
            f151677g = EnumEntriesKt.m123683a(bVarArrM116860a);
        }

        public b(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ b[] m116860a() {
            return new b[]{f151674d, f151675e};
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) f151676f.clone();
        }
    }

    public TripsSaveItemVM(AbstractC39099o1 abstractC39099o1, @NotNull InterfaceC53449i1<Boolean> initialChecked, @NotNull String itemId, @NotNull TripsSaveItemPropertiesData remove, @NotNull TripsSaveItemPropertiesData save, @NotNull EnumC39121w source, TripsSaveItem.SubscriptionAttributes subscriptionAttributes, @NotNull mt0 lob, String str, AbstractC39132z1 abstractC39132z1, TripsCoachmark tripsCoachmark, @NotNull C80866a intentLauncher) {
        Intrinsics.checkNotNullParameter(initialChecked, "initialChecked");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        this.attributes = abstractC39099o1;
        this.initialChecked = initialChecked;
        this.itemId = itemId;
        this.remove = remove;
        this.save = save;
        this.source = source;
        this.subscriptionAttributes = subscriptionAttributes;
        this.lob = lob;
        this.subscriberId = str;
        this.viewType = abstractC39132z1;
        this.coachMark = tripsCoachmark;
        this.intentLauncher = intentLauncher;
        this.canShowCoachMark = tripsCoachmark != null;
    }

    /* renamed from: b */
    public static /* synthetic */ TripsSaveItemVM m116823b(TripsSaveItemVM tripsSaveItemVM, AbstractC39099o1 abstractC39099o1, InterfaceC53449i1 interfaceC53449i1, String str, TripsSaveItemPropertiesData tripsSaveItemPropertiesData, TripsSaveItemPropertiesData tripsSaveItemPropertiesData2, EnumC39121w enumC39121w, TripsSaveItem.SubscriptionAttributes subscriptionAttributes, mt0 mt0Var, String str2, AbstractC39132z1 abstractC39132z1, TripsCoachmark tripsCoachmark, C80866a c80866a, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC39099o1 = tripsSaveItemVM.attributes;
        }
        if ((i14 & 2) != 0) {
            interfaceC53449i1 = tripsSaveItemVM.initialChecked;
        }
        if ((i14 & 4) != 0) {
            str = tripsSaveItemVM.itemId;
        }
        if ((i14 & 8) != 0) {
            tripsSaveItemPropertiesData = tripsSaveItemVM.remove;
        }
        if ((i14 & 16) != 0) {
            tripsSaveItemPropertiesData2 = tripsSaveItemVM.save;
        }
        if ((i14 & 32) != 0) {
            enumC39121w = tripsSaveItemVM.source;
        }
        if ((i14 & 64) != 0) {
            subscriptionAttributes = tripsSaveItemVM.subscriptionAttributes;
        }
        if ((i14 & 128) != 0) {
            mt0Var = tripsSaveItemVM.lob;
        }
        if ((i14 & 256) != 0) {
            str2 = tripsSaveItemVM.subscriberId;
        }
        if ((i14 & 512) != 0) {
            abstractC39132z1 = tripsSaveItemVM.viewType;
        }
        if ((i14 & 1024) != 0) {
            tripsCoachmark = tripsSaveItemVM.coachMark;
        }
        if ((i14 & 2048) != 0) {
            c80866a = tripsSaveItemVM.intentLauncher;
        }
        TripsCoachmark tripsCoachmark2 = tripsCoachmark;
        C80866a c80866a2 = c80866a;
        String str3 = str2;
        AbstractC39132z1 abstractC39132z12 = abstractC39132z1;
        TripsSaveItem.SubscriptionAttributes subscriptionAttributes2 = subscriptionAttributes;
        mt0 mt0Var2 = mt0Var;
        TripsSaveItemPropertiesData tripsSaveItemPropertiesData3 = tripsSaveItemPropertiesData2;
        EnumC39121w enumC39121w2 = enumC39121w;
        return tripsSaveItemVM.m116835a(abstractC39099o1, interfaceC53449i1, str, tripsSaveItemPropertiesData, tripsSaveItemPropertiesData3, enumC39121w2, subscriptionAttributes2, mt0Var2, str3, abstractC39132z12, tripsCoachmark2, c80866a2);
    }

    /* renamed from: A */
    public final boolean m116824A() {
        return Intrinsics.m123810e(C0429b.f2052a.m1237b(), new Pair(this.itemId, this.source));
    }

    /* renamed from: B */
    public final boolean m116825B(@NotNull C74239g0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        return Intrinsics.m123810e(this.subscriberId, signal.getPayload().getSubscriberId()) && Intrinsics.m123810e(this.itemId, signal.getPayload().getItemId());
    }

    /* renamed from: C */
    public final boolean m116826C() {
        return this.source == EnumC39121w.f151715k;
    }

    /* renamed from: D */
    public final boolean m116827D() {
        return this.lob == mt0.f195973o;
    }

    /* renamed from: E */
    public final void m116828E(@NotNull Context context, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        m116832I(tracking);
        C80866a.m255859d(this.intentLauncher, context, new AbstractC86996p.Http("https://www.expedia.com/mobile/deeplink/user/signin?uurl=qscr%253Dreds%2526rurl%253D%252Ftrips", "/mobile/deeplink/user/signin?uurl=qscr%253Dreds%2526rurl%253D%252Ftrips").getValue(), false, false, false, false, 32, null);
    }

    /* renamed from: F */
    public final void m116829F() {
        this.isCoachMarkShown = true;
        this.canShowCoachMark = false;
    }

    /* renamed from: G */
    public final void m116830G(@NotNull ContextInput contextInput, @NotNull AbstractC74583o localExperimentProvider) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        if (m116852s(contextInput) || !localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322526i1.getId()).isVariant1()) {
            return;
        }
        C0429b.f2052a.m1238c(new Pair<>(this.itemId, this.source));
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    /* renamed from: H */
    public final String m116831H(UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
        String referrerId = uisPrimeClientSideAnalytics.getReferrerId();
        switch (referrerId.hashCode()) {
            case -1935857072:
                if (referrerId.equals("LX.LX-IS.SaveTripItem-Save")) {
                    return "App.PDP.LX.SaveTripItem.NAV.SignInOrCreateAccount";
                }
                break;
            case -855300008:
                if (referrerId.equals("HOT.HIS.SaveTripItem-Save")) {
                    return "App.PDP.LX.SaveTripItem.NAV.SignInOrCreateAccount";
                }
                break;
            case -77410151:
                if (referrerId.equals("LX.LX-SRP.SaveTripItem-Save")) {
                    return "App.SRP.LX.SaveTripItem.NAV.SignInOrCreateAccount";
                }
                break;
            case 929389607:
                if (referrerId.equals("HOT.SR.SaveTripItem-Save")) {
                    return "App.HSR.HOT.SaveTripItem.NAV.SignInOrCreateAccount";
                }
                break;
        }
        return uisPrimeClientSideAnalytics.getReferrerId();
    }

    /* renamed from: I */
    public final void m116832I(InterfaceC74590v tracking) {
        UisPrimeClientSideAnalytics analytics = this.save.getAnalytics();
        if (analytics != null) {
            InterfaceC74590v.a.m234672f(tracking, m116831H(analytics), "link", null, null, 12, null);
        }
    }

    /* renamed from: J */
    public final void m116833J(@NotNull InterfaceC74590v tracking, boolean swipe) {
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c;
        List<UisPrimeClientSideAnalytics.UisPrimeMessage> listM120756c2;
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        boolean zBooleanValue = this.initialChecked.getValue().booleanValue();
        Map<String, String> mapM123590j = null;
        if (!zBooleanValue) {
            if (!swipe) {
                UisPrimeClientSideAnalytics analytics = this.save.getAnalytics();
                if (analytics != null) {
                    InterfaceC74590v.a.m234672f(tracking, analytics.getReferrerId(), analytics.getLinkName(), null, C69680f0.m217567D0(analytics.m120756c()), 4, null);
                    return;
                }
                return;
            }
            UisPrimeClientSideAnalytics analytics2 = this.save.getAnalytics();
            if (analytics2 != null && (listM120756c2 = analytics2.m120756c()) != null) {
                mapM123590j = C69680f0.m217567D0(listM120756c2);
            }
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            InterfaceC74590v.a.m234672f(tracking, "HOT.SR.PROPERTY.COMPARISON.Swipe.heart.select", null, null, mapM123590j, 6, null);
            return;
        }
        if (!zBooleanValue) {
            throw new NoWhenBranchMatchedException();
        }
        if (!swipe) {
            UisPrimeClientSideAnalytics analytics3 = this.remove.getAnalytics();
            if (analytics3 != null) {
                InterfaceC74590v.a.m234672f(tracking, analytics3.getReferrerId(), analytics3.getLinkName(), null, C69680f0.m217567D0(analytics3.m120756c()), 4, null);
                return;
            }
            return;
        }
        UisPrimeClientSideAnalytics analytics4 = this.save.getAnalytics();
        if (analytics4 != null && (listM120756c = analytics4.m120756c()) != null) {
            mapM123590j = C69680f0.m217567D0(listM120756c);
        }
        if (mapM123590j == null) {
            mapM123590j = C41077t.m123590j();
        }
        InterfaceC74590v.a.m234672f(tracking, "HOT.SR.PROPERTY.COMPARISON.Swipe.heart.deselect", null, null, mapM123590j, 6, null);
    }

    /* renamed from: K */
    public final void m116834K(TripsSaveItem.SubscriptionAttributes subscriptionAttributes) {
        this.subscriptionAttributes = subscriptionAttributes;
    }

    @NotNull
    /* renamed from: a */
    public final TripsSaveItemVM m116835a(AbstractC39099o1 attributes, @NotNull InterfaceC53449i1<Boolean> initialChecked, @NotNull String itemId, @NotNull TripsSaveItemPropertiesData remove, @NotNull TripsSaveItemPropertiesData save, @NotNull EnumC39121w source, TripsSaveItem.SubscriptionAttributes subscriptionAttributes, @NotNull mt0 lob, String subscriberId, AbstractC39132z1 viewType, TripsCoachmark coachMark, @NotNull C80866a intentLauncher) {
        Intrinsics.checkNotNullParameter(initialChecked, "initialChecked");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(intentLauncher, "intentLauncher");
        return new TripsSaveItemVM(attributes, initialChecked, itemId, remove, save, source, subscriptionAttributes, lob, subscriberId, viewType, coachMark, intentLauncher);
    }

    /* renamed from: c, reason: from getter */
    public final AbstractC39099o1 getAttributes() {
        return this.attributes;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCanShowCoachMark() {
        return this.canShowCoachMark;
    }

    /* renamed from: e, reason: from getter */
    public final TripsCoachmark getCoachMark() {
        return this.coachMark;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSaveItemVM)) {
            return false;
        }
        TripsSaveItemVM tripsSaveItemVM = (TripsSaveItemVM) other;
        return Intrinsics.m123810e(this.attributes, tripsSaveItemVM.attributes) && Intrinsics.m123810e(this.initialChecked, tripsSaveItemVM.initialChecked) && Intrinsics.m123810e(this.itemId, tripsSaveItemVM.itemId) && Intrinsics.m123810e(this.remove, tripsSaveItemVM.remove) && Intrinsics.m123810e(this.save, tripsSaveItemVM.save) && this.source == tripsSaveItemVM.source && Intrinsics.m123810e(this.subscriptionAttributes, tripsSaveItemVM.subscriptionAttributes) && this.lob == tripsSaveItemVM.lob && Intrinsics.m123810e(this.subscriberId, tripsSaveItemVM.subscriberId) && Intrinsics.m123810e(this.viewType, tripsSaveItemVM.viewType) && Intrinsics.m123810e(this.coachMark, tripsSaveItemVM.coachMark) && Intrinsics.m123810e(this.intentLauncher, tripsSaveItemVM.intentLauncher);
    }

    @NotNull
    /* renamed from: f */
    public final InterfaceC53449i1<Boolean> m116839f() {
        return this.initialChecked;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final mt0 getLob() {
        return this.lob;
    }

    public int hashCode() {
        AbstractC39099o1 abstractC39099o1 = this.attributes;
        int iHashCode = (((((((((((abstractC39099o1 == null ? 0 : abstractC39099o1.hashCode()) * 31) + this.initialChecked.hashCode()) * 31) + this.itemId.hashCode()) * 31) + this.remove.hashCode()) * 31) + this.save.hashCode()) * 31) + this.source.hashCode()) * 31;
        TripsSaveItem.SubscriptionAttributes subscriptionAttributes = this.subscriptionAttributes;
        int iHashCode2 = (((iHashCode + (subscriptionAttributes == null ? 0 : subscriptionAttributes.hashCode())) * 31) + this.lob.hashCode()) * 31;
        String str = this.subscriberId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        AbstractC39132z1 abstractC39132z1 = this.viewType;
        int iHashCode4 = (iHashCode3 + (abstractC39132z1 == null ? 0 : abstractC39132z1.hashCode())) * 31;
        TripsCoachmark tripsCoachmark = this.coachMark;
        return ((iHashCode4 + (tripsCoachmark != null ? tripsCoachmark.hashCode() : 0)) * 31) + this.intentLauncher.hashCode();
    }

    @NotNull
    /* renamed from: i */
    public final b m116842i(@NotNull ContextInput contextInput, @NotNull AbstractC74583o localExperimentProvider) {
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        return !m116852s(contextInput) ? localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322517g.getId()).getBucketValue() == EnumC61722i.f245440g ? b.f151674d : b.f151675e : b.f151675e;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final TripsSaveItemPropertiesData getRemove() {
        return this.remove;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final TripsSaveItemPropertiesData getSave() {
        return this.save;
    }

    @NotNull
    /* renamed from: l */
    public final SaveItemToTripInput m116845l() {
        AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
        AbstractC46506w0.a aVarM146517a = companion.m146517a();
        AbstractC46506w0<TripsSaveItemAttributesInput> abstractC46506w0M116803a = C39102p1.m116803a(this.attributes);
        String str = this.itemId;
        AbstractC46506w0 abstractC46506w0M146519c = companion.m146519c(C39124x.m116887b(this.source));
        TripsSaveItem.SubscriptionAttributes subscriptionAttributes = this.subscriptionAttributes;
        return new SaveItemToTripInput(new TripsPlanInput(abstractC46506w0M116803a, str, abstractC46506w0M146519c, null, null, companion.m146519c(new TripsSubscriptionAttributesInput(companion.m146518b(subscriptionAttributes != null ? subscriptionAttributes.getAnchorPrice() : null), null, 2, null)), companion.m146517a(), 24, null), aVarM146517a, companion.m146517a());
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final EnumC39121w getSource() {
        return this.source;
    }

    /* renamed from: n, reason: from getter */
    public final TripsSaveItem.SubscriptionAttributes getSubscriptionAttributes() {
        return this.subscriptionAttributes;
    }

    /* renamed from: o, reason: from getter */
    public final AbstractC39132z1 getViewType() {
        return this.viewType;
    }

    /* renamed from: p */
    public final void m116849p(@NotNull TripsView.TripsSideEffect sideEffect, @NotNull Function1<? super C74237f0, Unit> publishSignal) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        Intrinsics.checkNotNullParameter(publishSignal, "publishSignal");
        TripsSaveActionSheet tripsSaveActionSheet = sideEffect.getTripsSaveActionSheet();
        if (tripsSaveActionSheet != null) {
            publishSignal.invoke(new C74237f0(new C74237f0.Payload(C39096n1.m116779e(tripsSaveActionSheet), this.itemId, this.subscriberId)));
        }
    }

    /* renamed from: q */
    public final void m116850q(@NotNull TripsView.TripsSideEffect sideEffect, @NotNull Function1<? super C74245j0, Unit> publishSignal) {
        Intrinsics.checkNotNullParameter(sideEffect, "sideEffect");
        Intrinsics.checkNotNullParameter(publishSignal, "publishSignal");
        TripsChangeSaveItemState tripsChangeSaveItemState = sideEffect.getTripsChangeSaveItemState();
        if (tripsChangeSaveItemState != null) {
            this.initialChecked.setValue(Boolean.valueOf(tripsChangeSaveItemState.getToggleState()));
            publishSignal.invoke(new C74245j0(new C74245j0.Payload(tripsChangeSaveItemState.getToggleState(), this.itemId)));
        }
    }

    /* renamed from: r */
    public final void m116851r(@NotNull C74245j0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        this.initialChecked.setValue(Boolean.valueOf(signal.getPayload().getToggleState()));
    }

    /* renamed from: s */
    public final boolean m116852s(ContextInput contextInput) {
        IdentityInput identityInputM146515a = contextInput.m158964h().m146515a();
        return identityInputM146515a != null && identityInputM146515a.m148362a().m146515a() == EnumC49272mm.f195810h;
    }

    /* renamed from: t */
    public final boolean m116853t() {
        return this.lob == mt0.f195966h;
    }

    @NotNull
    public String toString() {
        return "TripsSaveItemVM(attributes=" + this.attributes + ", initialChecked=" + this.initialChecked + ", itemId=" + this.itemId + ", remove=" + this.remove + ", save=" + this.save + ", source=" + this.source + ", subscriptionAttributes=" + this.subscriptionAttributes + ", lob=" + this.lob + ", subscriberId=" + this.subscriberId + ", viewType=" + this.viewType + ", coachMark=" + this.coachMark + ", intentLauncher=" + this.intentLauncher + ")";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsCoachMarkShown() {
        return this.isCoachMarkShown;
    }

    /* renamed from: v */
    public final boolean m116855v(@NotNull AbstractC74583o localExperimentProvider) {
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        boolean zIsVariant1 = localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322560q3.getId()).isVariant1();
        return (m116856w() && (localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322362A0.getId()).isVariant1() || zIsVariant1)) || (m116859z() && localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322367B0.getId()).isVariant1()) || m116853t() || (m116827D() && zIsVariant1);
    }

    /* renamed from: w */
    public final boolean m116856w() {
        mt0 mt0Var = this.lob;
        return mt0Var == mt0.f195965g || mt0Var == mt0.f195970l;
    }

    /* renamed from: x */
    public final boolean m116857x(@NotNull AbstractC74583o localExperimentProvider, @NotNull ContextInput contextInput) {
        Intrinsics.checkNotNullParameter(localExperimentProvider, "localExperimentProvider");
        Intrinsics.checkNotNullParameter(contextInput, "contextInput");
        if (this.initialChecked.getValue().booleanValue() || !m116852s(contextInput)) {
            return false;
        }
        return (f151659q.contains(this.lob) && !localExperimentProvider.resolveExperimentAndLog(EnumC78671a.f322377D0.getId()).isControl()) || m116859z() || m116853t() || m116858y(localExperimentProvider);
    }

    /* renamed from: y */
    public final boolean m116858y(AbstractC74583o localExperimentProvider) {
        return m116826C() && localExperimentProvider.resolveExperiment(EnumC78671a.f322428N1.getId()).isVariant1();
    }

    /* renamed from: z */
    public final boolean m116859z() {
        return this.lob == mt0.f195971m;
    }

    public /* synthetic */ TripsSaveItemVM(AbstractC39099o1 abstractC39099o1, InterfaceC53449i1 interfaceC53449i1, String str, TripsSaveItemPropertiesData tripsSaveItemPropertiesData, TripsSaveItemPropertiesData tripsSaveItemPropertiesData2, EnumC39121w enumC39121w, TripsSaveItem.SubscriptionAttributes subscriptionAttributes, mt0 mt0Var, String str2, AbstractC39132z1 abstractC39132z1, TripsCoachmark tripsCoachmark, C80866a c80866a, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC39099o1, interfaceC53449i1, str, tripsSaveItemPropertiesData, tripsSaveItemPropertiesData2, enumC39121w, (i14 & 64) != 0 ? null : subscriptionAttributes, mt0Var, (i14 & 256) != 0 ? null : str2, (i14 & 512) != 0 ? null : abstractC39132z1, tripsCoachmark, (i14 & 2048) != 0 ? C80866a.f334067a : c80866a);
    }
}
