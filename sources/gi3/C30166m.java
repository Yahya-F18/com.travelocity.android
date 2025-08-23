package gi3;

import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SessionInfo.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u0000 %2\u00020\u0001:\u0001\rB'\b\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u000bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010\"\u0004\b\u0013\u0010\u0014R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR$\u0010\u001f\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001b8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0017\u0010\u001d\u001a\u0004\b\u0015\u0010\u001eR$\u0010!\u001a\u0004\u0018\u00010\u00028F@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\u0011\u0010\u0010\"\u0004\b \u0010\u0014R$\u0010)\u001a\u0004\u0018\u00010\"8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\u0011\u0010+\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b#\u0010*¨\u0006,"}, m122960d2 = {"Lgi3/m;", "", "", "sessionStartTime", "sessionLastEventTime", "Ljava/util/UUID;", "sessionId", "<init>", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/util/UUID;)V", "", "h", "()V", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Long;", "getSessionStartTime", "()Ljava/lang/Long;", "b", "e", "k", "(Ljava/lang/Long;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/UUID;", "d", "()Ljava/util/UUID;", "j", "(Ljava/util/UUID;)V", "", "<set-?>", "I", "()I", "interruptionCount", "i", "diskRestoreTime", "Lgi3/o;", PhoneLaunchActivity.TAG, "Lgi3/o;", "g", "()Lgi3/o;", "l", "(Lgi3/o;)V", "sourceApplicationInfo", "()J", "sessionLength", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: gi3.m */
/* loaded from: classes7.dex */
public final class C30166m {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    public final Long sessionStartTime;

    /* renamed from: b, reason: from kotlin metadata */
    public Long sessionLastEventTime;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public UUID sessionId;

    /* renamed from: d, reason: from kotlin metadata */
    public int interruptionCount;

    /* renamed from: e, reason: from kotlin metadata */
    public Long diskRestoreTime;

    /* renamed from: f, reason: from kotlin metadata */
    public C30168o sourceApplicationInfo;

    /* compiled from: SessionInfo.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\b\u0010\u0003R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000b¨\u0006\u000f"}, m122960d2 = {"Lgi3/m$a;", "", "<init>", "()V", "Lgi3/m;", "b", "()Lgi3/m;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "", "INTERRUPTION_COUNT_KEY", "Ljava/lang/String;", "LAST_SESSION_INFO_END_KEY", "LAST_SESSION_INFO_START_KEY", "SESSION_ID_KEY", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: gi3.m$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        /* renamed from: a */
        public final void m90048a() {
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C18749v.m49442l()).edit();
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionStartTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionEndTime");
            editorEdit.remove("com.facebook.appevents.SessionInfo.interruptionCount");
            editorEdit.remove("com.facebook.appevents.SessionInfo.sessionId");
            editorEdit.apply();
            C30168o.INSTANCE.m90056a();
        }

        @JvmStatic
        /* renamed from: b */
        public final C30166m m90049b() {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(C18749v.m49442l());
            long j14 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionStartTime", 0L);
            long j15 = defaultSharedPreferences.getLong("com.facebook.appevents.SessionInfo.sessionEndTime", 0L);
            String string = defaultSharedPreferences.getString("com.facebook.appevents.SessionInfo.sessionId", null);
            if (j14 == 0 || j15 == 0 || string == null) {
                return null;
            }
            C30166m c30166m = new C30166m(Long.valueOf(j14), Long.valueOf(j15), null, 4, null);
            c30166m.interruptionCount = defaultSharedPreferences.getInt("com.facebook.appevents.SessionInfo.interruptionCount", 0);
            c30166m.m90046l(C30168o.INSTANCE.m90057b());
            c30166m.m90043i(Long.valueOf(System.currentTimeMillis()));
            UUID uuidFromString = UUID.fromString(string);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(sessionIDStr)");
            c30166m.m90044j(uuidFromString);
            return c30166m;
        }

        public Companion() {
        }
    }

    @JvmOverloads
    public C30166m(Long l14, Long l15, @NotNull UUID sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.sessionStartTime = l14;
        this.sessionLastEventTime = l15;
        this.sessionId = sessionId;
    }

    /* renamed from: b */
    public final Long m90036b() {
        Long l14 = this.diskRestoreTime;
        if (l14 == null) {
            return 0L;
        }
        return l14;
    }

    /* renamed from: c, reason: from getter */
    public final int getInterruptionCount() {
        return this.interruptionCount;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final UUID getSessionId() {
        return this.sessionId;
    }

    /* renamed from: e, reason: from getter */
    public final Long getSessionLastEventTime() {
        return this.sessionLastEventTime;
    }

    /* renamed from: f */
    public final long m90040f() {
        Long l14;
        if (this.sessionStartTime == null || (l14 = this.sessionLastEventTime) == null) {
            return 0L;
        }
        if (l14 != null) {
            return l14.longValue() - this.sessionStartTime.longValue();
        }
        throw new IllegalStateException("Required value was null.");
    }

    /* renamed from: g, reason: from getter */
    public final C30168o getSourceApplicationInfo() {
        return this.sourceApplicationInfo;
    }

    /* renamed from: h */
    public final void m90042h() {
        this.interruptionCount++;
    }

    /* renamed from: i */
    public final void m90043i(Long l14) {
        this.diskRestoreTime = l14;
    }

    /* renamed from: j */
    public final void m90044j(@NotNull UUID uuid) {
        Intrinsics.checkNotNullParameter(uuid, "<set-?>");
        this.sessionId = uuid;
    }

    /* renamed from: k */
    public final void m90045k(Long l14) {
        this.sessionLastEventTime = l14;
    }

    /* renamed from: l */
    public final void m90046l(C30168o c30168o) {
        this.sourceApplicationInfo = c30168o;
    }

    /* renamed from: m */
    public final void m90047m() {
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(C18749v.m49442l()).edit();
        Long l14 = this.sessionStartTime;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionStartTime", l14 == null ? 0L : l14.longValue());
        Long l15 = this.sessionLastEventTime;
        editorEdit.putLong("com.facebook.appevents.SessionInfo.sessionEndTime", l15 != null ? l15.longValue() : 0L);
        editorEdit.putInt("com.facebook.appevents.SessionInfo.interruptionCount", this.interruptionCount);
        editorEdit.putString("com.facebook.appevents.SessionInfo.sessionId", this.sessionId.toString());
        editorEdit.apply();
        C30168o c30168o = this.sourceApplicationInfo;
        if (c30168o == null || c30168o == null) {
            return;
        }
        c30168o.m90055a();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C30166m(Long l14, Long l15, UUID uuid, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 4) != 0) {
            uuid = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "randomUUID()");
        }
        this(l14, l15, uuid);
    }
}
