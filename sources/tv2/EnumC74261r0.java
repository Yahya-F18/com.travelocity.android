package tv2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: TripsSignalTopic.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b,\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,¨\u0006-"}, m122960d2 = {"Ltv2/r0;", "", "<init>", "(Ljava/lang/String;I)V", "d", "e", PhoneLaunchActivity.TAG, "g", "h", "i", "j", "k", "l", "m", "n", "o", "p", "q", "r", "s", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "x", "y", "z", "A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tv2.r0 */
/* loaded from: classes2.dex */
public final class EnumC74261r0 {

    /* renamed from: S */
    public static final /* synthetic */ EnumC74261r0[] f300076S;

    /* renamed from: T */
    public static final /* synthetic */ EnumEntries f300077T;

    /* renamed from: d */
    public static final EnumC74261r0 f300078d = new EnumC74261r0("TRIP_HEADER_CHANGED", 0);

    /* renamed from: e */
    public static final EnumC74261r0 f300079e = new EnumC74261r0("TRIP_PARTICIPANTS_CHANGED", 1);

    /* renamed from: f */
    public static final EnumC74261r0 f300080f = new EnumC74261r0("TRIP_ITEM_COUNT_CHANGED", 2);

    /* renamed from: g */
    public static final EnumC74261r0 f300081g = new EnumC74261r0("TRIP_ITEM_REMOVED", 3);

    /* renamed from: h */
    public static final EnumC74261r0 f300082h = new EnumC74261r0("TRIP_UPDATE_ITEM_DATE", 4);

    /* renamed from: i */
    public static final EnumC74261r0 f300083i = new EnumC74261r0("SHOW_TRIPS_TOAST", 5);

    /* renamed from: j */
    public static final EnumC74261r0 f300084j = new EnumC74261r0("TRIP_MUTATION_STATUS", 6);

    /* renamed from: k */
    public static final EnumC74261r0 f300085k = new EnumC74261r0("TRIP_ITEM_PRICE_ALERTS_CHANGED", 7);

    /* renamed from: l */
    public static final EnumC74261r0 f300086l = new EnumC74261r0("TRIP_SYSTEM_NOTIFICATION_PERMISSION_REQUEST", 8);

    /* renamed from: m */
    public static final EnumC74261r0 f300087m = new EnumC74261r0("TRIP_SAVE_ITEM_COMMENT_RESPONSE", 9);

    /* renamed from: n */
    public static final EnumC74261r0 f300088n = new EnumC74261r0("TRIP_ITEM_COMMENT_DELETE", 10);

    /* renamed from: o */
    public static final EnumC74261r0 f300089o = new EnumC74261r0("TRIP_OVERVIEW_REFRESH", 11);

    /* renamed from: p */
    public static final EnumC74261r0 f300090p = new EnumC74261r0("REFRESH_ITIN_DETAILS", 12);

    /* renamed from: q */
    public static final EnumC74261r0 f300091q = new EnumC74261r0("REFRESH_ITINERARY_ITEM", 13);

    /* renamed from: r */
    public static final EnumC74261r0 f300092r = new EnumC74261r0("REMOVE_ITINERARY_ITEM", 14);

    /* renamed from: s */
    public static final EnumC74261r0 f300093s = new EnumC74261r0("CHANGE_ITINERARY_ITEM", 15);

    /* renamed from: t */
    public static final EnumC74261r0 f300094t = new EnumC74261r0("CHANGED_ITINERARY_TEMPLATE", 16);

    /* renamed from: u */
    public static final EnumC74261r0 f300095u = new EnumC74261r0("ITINERARY_TEMPLATE_CHANGE_FAILED", 17);

    /* renamed from: v */
    public static final EnumC74261r0 f300096v = new EnumC74261r0("TOGGLE_BOOKABLE_ITINERARY_ITEM", 18);

    /* renamed from: w */
    public static final EnumC74261r0 f300097w = new EnumC74261r0("TRIP_ITINERARY_TOAST", 19);

    /* renamed from: x */
    public static final EnumC74261r0 f300098x = new EnumC74261r0("TRIP_SHOW_ITINERARY_DIALOG", 20);

    /* renamed from: y */
    public static final EnumC74261r0 f300099y = new EnumC74261r0("TRIP_ASSIST_GOAL_MESSAGE_CARD_CLICK", 21);

    /* renamed from: z */
    public static final EnumC74261r0 f300100z = new EnumC74261r0("TRIP_SAVE_ITEM_REFETCH", 22);

    /* renamed from: A */
    public static final EnumC74261r0 f300058A = new EnumC74261r0("TRIP_CHANGE_SAVE_ITEM_STATE", 23);

    /* renamed from: B */
    public static final EnumC74261r0 f300059B = new EnumC74261r0("TRIP_SAVE_BOTTOM_SHEET", 24);

    /* renamed from: C */
    public static final EnumC74261r0 f300060C = new EnumC74261r0("TRIP_ITEM_ANCHOR_PRICE", 25);

    /* renamed from: D */
    public static final EnumC74261r0 f300061D = new EnumC74261r0("TRIP_SAVE_BUTTON_ACTION", 26);

    /* renamed from: E */
    public static final EnumC74261r0 f300062E = new EnumC74261r0("TRIP_GO_TO_CHECKOUT", 27);

    /* renamed from: F */
    public static final EnumC74261r0 f300063F = new EnumC74261r0("TRIP_VIEW_TRIP", 28);

    /* renamed from: G */
    public static final EnumC74261r0 f300064G = new EnumC74261r0("TRIP_MOVE_ITEM", 29);

    /* renamed from: H */
    public static final EnumC74261r0 f300065H = new EnumC74261r0("TRIP_CONTINUE_BROWSING", 30);

    /* renamed from: I */
    public static final EnumC74261r0 f300066I = new EnumC74261r0("TRIP_CLOSE_BUTTON", 31);

    /* renamed from: J */
    public static final EnumC74261r0 f300067J = new EnumC74261r0("TRIP_DISPLAY_CALENDAR", 32);

    /* renamed from: K */
    public static final EnumC74261r0 f300068K = new EnumC74261r0("TRIP_MANAGE_PARTICIPANTS_REMOVE", 33);

    /* renamed from: L */
    public static final EnumC74261r0 f300069L = new EnumC74261r0("TRIP_MANAGE_PARTICIPANTS_LEAVE", 34);

    /* renamed from: M */
    public static final EnumC74261r0 f300070M = new EnumC74261r0("TRIP_LIST_REFRESH_SIGNAL", 35);

    /* renamed from: N */
    public static final EnumC74261r0 f300071N = new EnumC74261r0("TRIP_NAVIGATE_TO_TAB", 36);

    /* renamed from: O */
    public static final EnumC74261r0 f300072O = new EnumC74261r0("TRIP_OPEN_NOTE_SHEET", 37);

    /* renamed from: P */
    public static final EnumC74261r0 f300073P = new EnumC74261r0("TRIP_OPEN_DELETE_NOTE_DIALOG", 38);

    /* renamed from: Q */
    public static final EnumC74261r0 f300074Q = new EnumC74261r0("TRIP_OVERVIEW_FILTER_SELECTED", 39);

    /* renamed from: R */
    public static final EnumC74261r0 f300075R = new EnumC74261r0("TRIP_RIDE_SHARE_LOCATION_UPDATED", 40);

    static {
        EnumC74261r0[] enumC74261r0ArrM234019a = m234019a();
        f300076S = enumC74261r0ArrM234019a;
        f300077T = EnumEntriesKt.m123683a(enumC74261r0ArrM234019a);
    }

    public EnumC74261r0(String str, int i14) {
    }

    /* renamed from: a */
    public static final /* synthetic */ EnumC74261r0[] m234019a() {
        return new EnumC74261r0[]{f300078d, f300079e, f300080f, f300081g, f300082h, f300083i, f300084j, f300085k, f300086l, f300087m, f300088n, f300089o, f300090p, f300091q, f300092r, f300093s, f300094t, f300095u, f300096v, f300097w, f300098x, f300099y, f300100z, f300058A, f300059B, f300060C, f300061D, f300062E, f300063F, f300064G, f300065H, f300066I, f300067J, f300068K, f300069L, f300070M, f300071N, f300072O, f300073P, f300074Q, f300075R};
    }

    public static EnumC74261r0 valueOf(String str) {
        return (EnumC74261r0) Enum.valueOf(EnumC74261r0.class, str);
    }

    public static EnumC74261r0[] values() {
        return (EnumC74261r0[]) f300076S.clone();
    }
}
