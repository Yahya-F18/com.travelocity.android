package dh0;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import fh0.C27269i;
import fh0.EnumC27274n;
import java.util.Map;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumContext.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\"\b\u0080\b\u0018\u0000 \u001a2\u00020\u0001:\u0001&B©\u0001\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0005¢\u0006\u0004\b\u0017\u0010\u0018J\u001b\u0010\u001a\u001a\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0019¢\u0006\u0004\b\u001a\u0010\u001bJ²\u0001\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u00132\b\b\u0002\u0010\u0016\u001a\u00020\u0005HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010!\u001a\u00020 HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010$\u001a\u00020\u00052\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010\u001fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010'\u001a\u0004\b)\u0010\u001fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010'\u001a\u0004\b/\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b(\u0010'\u001a\u0004\b0\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010'\u001a\u0004\b1\u0010\u001fR\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b2\u0010'\u001a\u0004\b.\u0010\u001fR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b3\u00105R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b2\u00108R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010<R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b/\u0010'\u001a\u0004\b9\u0010\u001fR\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b0\u0010'\u001a\u0004\b6\u0010\u001fR\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b;\u0010=\u001a\u0004\b>\u0010?R\u0017\u0010\u0015\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b@\u0010?R\u0017\u0010\u0016\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010+\u001a\u0004\bA\u0010-¨\u0006B"}, m122960d2 = {"Ldh0/b;", "", "", "applicationId", "sessionId", "", "isSessionActive", "viewId", "viewName", "viewUrl", "actionId", "Lfh0/i$d;", "sessionState", "Lfh0/i$c;", "sessionStartReason", "Lfh0/n;", "viewType", "syntheticsTestId", "syntheticsResultId", "", "viewTimestamp", "viewTimestampOffset", "hasReplay", "<init>", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh0/i$d;Lfh0/i$c;Lfh0/n;Ljava/lang/String;Ljava/lang/String;JJZ)V", "", "p", "()Ljava/util/Map;", "b", "(Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lfh0/i$d;Lfh0/i$c;Lfh0/n;Ljava/lang/String;Ljava/lang/String;JJZ)Ldh0/b;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "o", "()Z", "d", "k", "l", "n", "g", "h", "Lfh0/i$d;", "()Lfh0/i$d;", "i", "Lfh0/i$c;", "()Lfh0/i$c;", "j", "Lfh0/n;", "m", "()Lfh0/n;", "J", "getViewTimestamp", "()J", "getViewTimestampOffset", "getHasReplay", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: dh0.b, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RumContext {

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: q */
    @NotNull
    public static final String f75489q;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String applicationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean isSessionActive;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String viewId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String viewName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String viewUrl;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String actionId;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final C27269i.d sessionState;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final C27269i.c sessionStartReason;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC27274n viewType;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String syntheticsTestId;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String syntheticsResultId;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final long viewTimestamp;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final long viewTimestampOffset;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final boolean hasReplay;

    /* compiled from: RumContext.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u00072\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0014\u0010\u000e\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000bR\u0014\u0010\u0013\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0013\u0010\u000bR\u0014\u0010\u0014\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0014\u0010\u000bR\u0014\u0010\u0015\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u000bR\u0014\u0010\u0016\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0016\u0010\u000bR\u0014\u0010\u0017\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0017\u0010\u000bR\u0014\u0010\u0018\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0018\u0010\u000bR\u0014\u0010\u0019\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0019\u0010\u000bR\u0014\u0010\u001a\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u000bR\u0014\u0010\u001b\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001b\u0010\u000bR\u0014\u0010\u001c\u001a\u00020\u00058\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Ldh0/b$a;", "", "<init>", "()V", "", "", "featureContext", "Ldh0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/Map;)Ldh0/b;", "NULL_UUID", "Ljava/lang/String;", "b", "()Ljava/lang/String;", "ACTION_ID", "APPLICATION_ID", "HAS_REPLAY", "SESSION_ACTIVE", "SESSION_ID", "SESSION_START_REASON", "SESSION_STATE", "SYNTHETICS_RESULT_ID", "SYNTHETICS_TEST_ID", "VIEW_ID", "VIEW_NAME", "VIEW_TIMESTAMP", "VIEW_TIMESTAMP_OFFSET", "VIEW_TYPE", "VIEW_URL", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: dh0.b$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final RumContext m64078a(@NotNull Map<String, ? extends Object> featureContext) {
            Intrinsics.checkNotNullParameter(featureContext, "featureContext");
            Object obj = featureContext.get("application_id");
            String strM64079b = obj instanceof String ? (String) obj : null;
            Object obj2 = featureContext.get("session_id");
            String strM64079b2 = obj2 instanceof String ? (String) obj2 : null;
            Object obj3 = featureContext.get("session_active");
            Boolean bool = obj3 instanceof Boolean ? (Boolean) obj3 : null;
            C27269i.d.a aVar = C27269i.d.f100088e;
            Object obj4 = featureContext.get("session_state");
            C27269i.d dVarM80998a = aVar.m80998a(obj4 instanceof String ? (String) obj4 : null);
            C27269i.c.a aVar2 = C27269i.c.f100078e;
            Object obj5 = featureContext.get("session_start_reason");
            C27269i.c cVarM80995a = aVar2.m80995a(obj5 instanceof String ? (String) obj5 : null);
            Object obj6 = featureContext.get("view_id");
            String str = obj6 instanceof String ? (String) obj6 : null;
            Object obj7 = featureContext.get("view_name");
            String str2 = obj7 instanceof String ? (String) obj7 : null;
            Object obj8 = featureContext.get("view_url");
            String str3 = obj8 instanceof String ? (String) obj8 : null;
            EnumC27274n.Companion companion = EnumC27274n.INSTANCE;
            Object obj9 = featureContext.get("view_type");
            EnumC27274n enumC27274nM81099a = companion.m81099a(obj9 instanceof String ? (String) obj9 : null);
            Object obj10 = featureContext.get("action_id");
            String str4 = obj10 instanceof String ? (String) obj10 : null;
            Object obj11 = featureContext.get("synthetics_test_id");
            String str5 = obj11 instanceof String ? (String) obj11 : null;
            Object obj12 = featureContext.get("synthetics_result_id");
            String str6 = obj12 instanceof String ? (String) obj12 : null;
            Object obj13 = featureContext.get("view_has_replay");
            Boolean bool2 = obj13 instanceof Boolean ? (Boolean) obj13 : null;
            boolean zBooleanValue = bool2 != null ? bool2.booleanValue() : false;
            Object obj14 = featureContext.get("view_timestamp");
            Long l14 = obj14 instanceof Long ? (Long) obj14 : null;
            long jLongValue = l14 != null ? l14.longValue() : 0L;
            Object obj15 = featureContext.get("view_timestamp_offset");
            Long l15 = obj15 instanceof Long ? (Long) obj15 : null;
            long jLongValue2 = l15 != null ? l15.longValue() : 0L;
            if (strM64079b == null) {
                strM64079b = m64079b();
            }
            if (strM64079b2 == null) {
                strM64079b2 = m64079b();
            }
            String str7 = strM64079b2;
            boolean zBooleanValue2 = bool != null ? bool.booleanValue() : false;
            if (dVarM80998a == null) {
                dVarM80998a = C27269i.d.f100089f;
            }
            C27269i.d dVar = dVarM80998a;
            if (cVarM80995a == null) {
                cVarM80995a = C27269i.c.f100079f;
            }
            C27269i.c cVar = cVarM80995a;
            if (enumC27274nM81099a == null) {
                enumC27274nM81099a = EnumC27274n.NONE;
            }
            return new RumContext(strM64079b, str7, zBooleanValue2, str, str2, str3, str4, dVar, cVar, enumC27274nM81099a, str5, str6, jLongValue, jLongValue2, zBooleanValue);
        }

        @NotNull
        /* renamed from: b */
        public final String m64079b() {
            return RumContext.f75489q;
        }

        public Companion() {
        }
    }

    static {
        String string = new UUID(0L, 0L).toString();
        Intrinsics.checkNotNullExpressionValue(string, "UUID(0, 0).toString()");
        f75489q = string;
    }

    public RumContext() {
        this(null, null, false, null, null, null, null, null, null, null, null, null, 0L, 0L, false, 32767, null);
    }

    @NotNull
    /* renamed from: b */
    public final RumContext m64064b(@NotNull String applicationId, @NotNull String sessionId, boolean isSessionActive, String viewId, String viewName, String viewUrl, String actionId, @NotNull C27269i.d sessionState, @NotNull C27269i.c sessionStartReason, @NotNull EnumC27274n viewType, String syntheticsTestId, String syntheticsResultId, long viewTimestamp, long viewTimestampOffset, boolean hasReplay) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(sessionStartReason, "sessionStartReason");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        return new RumContext(applicationId, sessionId, isSessionActive, viewId, viewName, viewUrl, actionId, sessionState, sessionStartReason, viewType, syntheticsTestId, syntheticsResultId, viewTimestamp, viewTimestampOffset, hasReplay);
    }

    /* renamed from: d, reason: from getter */
    public final String getActionId() {
        return this.actionId;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RumContext)) {
            return false;
        }
        RumContext rumContext = (RumContext) other;
        return Intrinsics.m123810e(this.applicationId, rumContext.applicationId) && Intrinsics.m123810e(this.sessionId, rumContext.sessionId) && this.isSessionActive == rumContext.isSessionActive && Intrinsics.m123810e(this.viewId, rumContext.viewId) && Intrinsics.m123810e(this.viewName, rumContext.viewName) && Intrinsics.m123810e(this.viewUrl, rumContext.viewUrl) && Intrinsics.m123810e(this.actionId, rumContext.actionId) && this.sessionState == rumContext.sessionState && this.sessionStartReason == rumContext.sessionStartReason && this.viewType == rumContext.viewType && Intrinsics.m123810e(this.syntheticsTestId, rumContext.syntheticsTestId) && Intrinsics.m123810e(this.syntheticsResultId, rumContext.syntheticsResultId) && this.viewTimestamp == rumContext.viewTimestamp && this.viewTimestampOffset == rumContext.viewTimestampOffset && this.hasReplay == rumContext.hasReplay;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final C27269i.c getSessionStartReason() {
        return this.sessionStartReason;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final C27269i.d getSessionState() {
        return this.sessionState;
    }

    public int hashCode() {
        int iHashCode = ((((this.applicationId.hashCode() * 31) + this.sessionId.hashCode()) * 31) + Boolean.hashCode(this.isSessionActive)) * 31;
        String str = this.viewId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.viewName;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.viewUrl;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.actionId;
        int iHashCode5 = (((((((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.sessionState.hashCode()) * 31) + this.sessionStartReason.hashCode()) * 31) + this.viewType.hashCode()) * 31;
        String str5 = this.syntheticsTestId;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.syntheticsResultId;
        return ((((((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + Long.hashCode(this.viewTimestamp)) * 31) + Long.hashCode(this.viewTimestampOffset)) * 31) + Boolean.hashCode(this.hasReplay);
    }

    /* renamed from: i, reason: from getter */
    public final String getSyntheticsResultId() {
        return this.syntheticsResultId;
    }

    /* renamed from: j, reason: from getter */
    public final String getSyntheticsTestId() {
        return this.syntheticsTestId;
    }

    /* renamed from: k, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* renamed from: l, reason: from getter */
    public final String getViewName() {
        return this.viewName;
    }

    @NotNull
    /* renamed from: m, reason: from getter */
    public final EnumC27274n getViewType() {
        return this.viewType;
    }

    /* renamed from: n, reason: from getter */
    public final String getViewUrl() {
        return this.viewUrl;
    }

    /* renamed from: o, reason: from getter */
    public final boolean getIsSessionActive() {
        return this.isSessionActive;
    }

    @NotNull
    /* renamed from: p */
    public final Map<String, Object> m64077p() {
        return C41077t.m123594n(TuplesKt.m122991a("application_id", this.applicationId), TuplesKt.m122991a("session_id", this.sessionId), TuplesKt.m122991a("session_active", Boolean.valueOf(this.isSessionActive)), TuplesKt.m122991a("session_state", this.sessionState.m80997b()), TuplesKt.m122991a("session_start_reason", this.sessionStartReason.m80994b()), TuplesKt.m122991a("view_id", this.viewId), TuplesKt.m122991a("view_name", this.viewName), TuplesKt.m122991a("view_url", this.viewUrl), TuplesKt.m122991a("view_type", this.viewType.getAsString()), TuplesKt.m122991a("action_id", this.actionId), TuplesKt.m122991a("synthetics_test_id", this.syntheticsTestId), TuplesKt.m122991a("synthetics_result_id", this.syntheticsResultId), TuplesKt.m122991a("view_timestamp", Long.valueOf(this.viewTimestamp)), TuplesKt.m122991a("view_has_replay", Boolean.valueOf(this.hasReplay)), TuplesKt.m122991a("view_timestamp_offset", Long.valueOf(this.viewTimestampOffset)));
    }

    @NotNull
    public String toString() {
        return "RumContext(applicationId=" + this.applicationId + ", sessionId=" + this.sessionId + ", isSessionActive=" + this.isSessionActive + ", viewId=" + this.viewId + ", viewName=" + this.viewName + ", viewUrl=" + this.viewUrl + ", actionId=" + this.actionId + ", sessionState=" + this.sessionState + ", sessionStartReason=" + this.sessionStartReason + ", viewType=" + this.viewType + ", syntheticsTestId=" + this.syntheticsTestId + ", syntheticsResultId=" + this.syntheticsResultId + ", viewTimestamp=" + this.viewTimestamp + ", viewTimestampOffset=" + this.viewTimestampOffset + ", hasReplay=" + this.hasReplay + ")";
    }

    public RumContext(@NotNull String applicationId, @NotNull String sessionId, boolean z14, String str, String str2, String str3, String str4, @NotNull C27269i.d sessionState, @NotNull C27269i.c sessionStartReason, @NotNull EnumC27274n viewType, String str5, String str6, long j14, long j15, boolean z15) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(sessionState, "sessionState");
        Intrinsics.checkNotNullParameter(sessionStartReason, "sessionStartReason");
        Intrinsics.checkNotNullParameter(viewType, "viewType");
        this.applicationId = applicationId;
        this.sessionId = sessionId;
        this.isSessionActive = z14;
        this.viewId = str;
        this.viewName = str2;
        this.viewUrl = str3;
        this.actionId = str4;
        this.sessionState = sessionState;
        this.sessionStartReason = sessionStartReason;
        this.viewType = viewType;
        this.syntheticsTestId = str5;
        this.syntheticsResultId = str6;
        this.viewTimestamp = j14;
        this.viewTimestampOffset = j15;
        this.hasReplay = z15;
    }

    public /* synthetic */ RumContext(String str, String str2, boolean z14, String str3, String str4, String str5, String str6, C27269i.d dVar, C27269i.c cVar, EnumC27274n enumC27274n, String str7, String str8, long j14, long j15, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? f75489q : str, (i14 & 2) != 0 ? f75489q : str2, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? null : str6, (i14 & 128) != 0 ? C27269i.d.f100089f : dVar, (i14 & 256) != 0 ? C27269i.c.f100079f : cVar, (i14 & 512) != 0 ? EnumC27274n.NONE : enumC27274n, (i14 & 1024) != 0 ? null : str7, (i14 & 2048) == 0 ? str8 : null, (i14 & 4096) != 0 ? 0L : j14, (i14 & Segment.SIZE) == 0 ? j15 : 0L, (i14 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? false : z15);
    }
}
