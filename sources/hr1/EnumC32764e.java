package hr1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ProximityUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b)\b\u0082\u0081\u0002\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\bj\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*¨\u0006+"}, m122960d2 = {"Lhr1/e;", "", "", Element.JSON_PROPERTY_KEY, "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "d", "Ljava/lang/String;", "i", "()Ljava/lang/String;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "g", "h", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hr1.e */
/* loaded from: classes18.dex */
public final class EnumC32764e {

    /* renamed from: L */
    public static final /* synthetic */ EnumC32764e[] f123344L;

    /* renamed from: M */
    public static final /* synthetic */ EnumEntries f123345M;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final String key;

    /* renamed from: f */
    public static final EnumC32764e f123347f = new EnumC32764e("WALK_POLYGON_SHOWN_ANNOUNCEMENT", 0, "egtnl60577_mode0Announce");

    /* renamed from: g */
    public static final EnumC32764e f123348g = new EnumC32764e("DRIVE_POLYGON_SHOWN_ANNOUNCEMENT", 1, "egtnl60577_mode1Announce");

    /* renamed from: h */
    public static final EnumC32764e f123349h = new EnumC32764e("COLLAPSED_WALK_TIME_LABEL", 2, "egtnl60577_mode0EstimatedLabel");

    /* renamed from: i */
    public static final EnumC32764e f123350i = new EnumC32764e("COLLAPSED_DRIVE_TIME_LABEL", 3, "egtnl60577_mode1EstimatedLabel");

    /* renamed from: j */
    public static final EnumC32764e f123351j = new EnumC32764e("TOGGLE_TITLE", 4, "egtnl60577_showSwitchLabel");

    /* renamed from: k */
    public static final EnumC32764e f123352k = new EnumC32764e("TOGGLE_DESCRIPTION", 5, "egtnl60577_showSwitchSublabel");

    /* renamed from: l */
    public static final EnumC32764e f123353l = new EnumC32764e("TRAVEL_TIME_TOGGLE_ENABLED_CONTENT_DESCRIPTION", 6, "egtnl60577_enableTravelTimeSR");

    /* renamed from: m */
    public static final EnumC32764e f123354m = new EnumC32764e("TRAVEL_TIME_TOGGLE_DISABLED_CONTENT_DESCRIPTION", 7, "egtnl60577_disableTravelTimeSR");

    /* renamed from: n */
    public static final EnumC32764e f123355n = new EnumC32764e("WALK_BUTTON_TITLE", 8, "egtnl60577_mode0ButtonLabel");

    /* renamed from: o */
    public static final EnumC32764e f123356o = new EnumC32764e("WALK_BUTTON_CONTENT_DESCRIPTION", 9, "egtnl60577_mode0ButtonSR");

    /* renamed from: p */
    public static final EnumC32764e f123357p = new EnumC32764e("DRIVE_BUTTON_TITLE", 10, "egtnl60577_mode1ButtonLabel");

    /* renamed from: q */
    public static final EnumC32764e f123358q = new EnumC32764e("DRIVE_BUTTON_CONTENT_DESCRIPTION", 11, "egtnl60577_mode1ButtonSR");

    /* renamed from: r */
    public static final EnumC32764e f123359r = new EnumC32764e("EDIT_BUTTON_TITLE", 12, "egtnl60577_editButtonLabel");

    /* renamed from: s */
    public static final EnumC32764e f123360s = new EnumC32764e("EDIT_BUTTON_CONTENT_DESCRIPTION", 13, "egtnl60577_editButtonSR");

    /* renamed from: t */
    public static final EnumC32764e f123361t = new EnumC32764e("OFF_LABEL", 14, "egtnl60577_transitTimeOffLabel");

    /* renamed from: u */
    public static final EnumC32764e f123362u = new EnumC32764e("TRANSIT_TIME_LABEL", 15, "egtnl60577_transitTimeSelectLabel");

    /* renamed from: v */
    public static final EnumC32764e f123363v = new EnumC32764e("TRANSIT_TIME_CONTENT_DESCRIPTION", 16, "egtnl60577_transitTimeSelectSR");

    /* renamed from: w */
    public static final EnumC32764e f123364w = new EnumC32764e("WALK_DURATION_0_LABEL", 17, "egtnl60577_mode0Duration0Label");

    /* renamed from: x */
    public static final EnumC32764e f123365x = new EnumC32764e("WALK_DURATION_1_LABEL", 18, "egtnl60577_mode0Duration1Label");

    /* renamed from: y */
    public static final EnumC32764e f123366y = new EnumC32764e("WALK_DURATION_2_LABEL", 19, "egtnl60577_mode0Duration2Label");

    /* renamed from: z */
    public static final EnumC32764e f123367z = new EnumC32764e("DRIVE_DURATION_0_LABEL", 20, "egtnl60577_mode1Duration0Label");

    /* renamed from: A */
    public static final EnumC32764e f123333A = new EnumC32764e("DRIVE_DURATION_1_LABEL", 21, "egtnl60577_mode1Duration1Label");

    /* renamed from: B */
    public static final EnumC32764e f123334B = new EnumC32764e("DRIVE_DURATION_2_LABEL", 22, "egtnl60577_mode1Duration2Label");

    /* renamed from: C */
    public static final EnumC32764e f123335C = new EnumC32764e("DEFAULT_MODE", 23, "egtnl60577_defaultMode");

    /* renamed from: D */
    public static final EnumC32764e f123336D = new EnumC32764e("WALK_DEFAULT_DURATION", 24, "egtnl60577_mode0defaultDuration");

    /* renamed from: E */
    public static final EnumC32764e f123337E = new EnumC32764e("DRIVE_DEFAULT_DURATION", 25, "egtnl60577_mode1defaultDuration");

    /* renamed from: F */
    public static final EnumC32764e f123338F = new EnumC32764e("WALK_POLYGON_0", 26, "egtnl60577_mode0Polygon0");

    /* renamed from: G */
    public static final EnumC32764e f123339G = new EnumC32764e("WALK_POLYGON_1", 27, "egtnl60577_mode0Polygon1");

    /* renamed from: H */
    public static final EnumC32764e f123340H = new EnumC32764e("WALK_POLYGON_2", 28, "egtnl60577_mode0Polygon2");

    /* renamed from: I */
    public static final EnumC32764e f123341I = new EnumC32764e("DRIVE_POLYGON_0", 29, "egtnl60577_mode1Polygon0");

    /* renamed from: J */
    public static final EnumC32764e f123342J = new EnumC32764e("DRIVE_POLYGON_1", 30, "egtnl60577_mode1Polygon1");

    /* renamed from: K */
    public static final EnumC32764e f123343K = new EnumC32764e("DRIVE_POLYGON_2", 31, "egtnl60577_mode1Polygon2");

    /* compiled from: ProximityUtils.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lhr1/e$a;", "", "<init>", "()V", "", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: hr1.e$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final List<String> m97246a() {
            EnumEntries<EnumC32764e> enumEntriesM97244b = EnumC32764e.m97244b();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(enumEntriesM97244b, 10));
            Iterator<EnumC32764e> it = enumEntriesM97244b.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().getKey());
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    static {
        EnumC32764e[] enumC32764eArrM97243a = m97243a();
        f123344L = enumC32764eArrM97243a;
        f123345M = EnumEntriesKt.m123683a(enumC32764eArrM97243a);
        INSTANCE = new Companion(null);
    }

    public EnumC32764e(String str, int i14, String str2) {
        this.key = str2;
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC32764e[] m97243a() {
        return new EnumC32764e[]{f123347f, f123348g, f123349h, f123350i, f123351j, f123352k, f123353l, f123354m, f123355n, f123356o, f123357p, f123358q, f123359r, f123360s, f123361t, f123362u, f123363v, f123364w, f123365x, f123366y, f123367z, f123333A, f123334B, f123335C, f123336D, f123337E, f123338F, f123339G, f123340H, f123341I, f123342J, f123343K};
    }

    @NotNull
    /* renamed from: b */
    public static EnumEntries<EnumC32764e> m97244b() {
        return f123345M;
    }

    public static EnumC32764e valueOf(String str) {
        return (EnumC32764e) Enum.valueOf(EnumC32764e.class, str);
    }

    public static EnumC32764e[] values() {
        return (EnumC32764e[]) f123344L.clone();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getKey() {
        return this.key;
    }
}
