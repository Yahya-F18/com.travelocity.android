package tz2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TelemetryComponentState.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0005\u000e\u0012\u000f\n\fB;\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u001a\u0010\u0004\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000e\u0010\u000b\u001a\u0004\b\u000e\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\rR&\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00068\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\f\u0010\u0010\u001a\u0004\b\n\u0010\u0011\u0082\u0001\u0005\u0013\u0014\u0015\u0016\u0017¨\u0006\u0018"}, m122960d2 = {"Ltz2/s;", "", "", "stateName", "componentName", "extraMessage", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "()Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/Map;", "()Ljava/util/Map;", "e", "Ltz2/s$a;", "Ltz2/s$b;", "Ltz2/s$c;", "Ltz2/s$d;", "Ltz2/s$e;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tz2.s */
/* loaded from: classes2.dex */
public abstract class AbstractC74587s {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String stateName;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String componentName;

    /* renamed from: c, reason: from kotlin metadata */
    public final String extraMessage;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> additionalData;

    public /* synthetic */ AbstractC74587s(String str, String str2, String str3, Map map, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, map);
    }

    @NotNull
    /* renamed from: a */
    public abstract Map<String, String> mo234659a();

    @NotNull
    /* renamed from: b */
    public abstract String getComponentName();

    /* renamed from: c, reason: from getter */
    public String getExtraMessage() {
        return this.extraMessage;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public String getStateName() {
        return this.stateName;
    }

    /* compiled from: TelemetryComponentState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltz2/s$a;", "Ltz2/s;", "", "componentName", "errorMessage", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "getErrorMessage", "g", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.s$a, reason: from toString */
    public static final /* data */ class Error extends AbstractC74587s {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String errorMessage;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, String> additionalData;

        public /* synthetic */ Error(String str, String str2, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? C41077t.m123590j() : map);
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: a */
        public Map<String, String> mo234659a() {
            return this.additionalData;
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getComponentName() {
            return this.componentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Error)) {
                return false;
            }
            Error error = (Error) other;
            return Intrinsics.m123810e(this.componentName, error.componentName) && Intrinsics.m123810e(this.errorMessage, error.errorMessage) && Intrinsics.m123810e(this.additionalData, error.additionalData);
        }

        public int hashCode() {
            return (((this.componentName.hashCode() * 31) + this.errorMessage.hashCode()) * 31) + this.additionalData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Error(componentName=" + this.componentName + ", errorMessage=" + this.errorMessage + ", additionalData=" + this.additionalData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Error(@NotNull String componentName, @NotNull String errorMessage, @NotNull Map<String, String> additionalData) {
            super("Error", componentName, errorMessage, additionalData, null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            this.componentName = componentName;
            this.errorMessage = errorMessage;
            this.additionalData = additionalData;
        }
    }

    /* compiled from: TelemetryComponentState.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\nR&\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Ltz2/s$b;", "Ltz2/s;", "", "componentName", "reason", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "getReason", "g", "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.s$b, reason: from toString */
    public static final /* data */ class Hidden extends AbstractC74587s {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String reason;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, String> additionalData;

        public /* synthetic */ Hidden(String str, String str2, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, str2, (i14 & 4) != 0 ? C41077t.m123590j() : map);
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: a */
        public Map<String, String> mo234659a() {
            return this.additionalData;
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getComponentName() {
            return this.componentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Hidden)) {
                return false;
            }
            Hidden hidden = (Hidden) other;
            return Intrinsics.m123810e(this.componentName, hidden.componentName) && Intrinsics.m123810e(this.reason, hidden.reason) && Intrinsics.m123810e(this.additionalData, hidden.additionalData);
        }

        public int hashCode() {
            return (((this.componentName.hashCode() * 31) + this.reason.hashCode()) * 31) + this.additionalData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Hidden(componentName=" + this.componentName + ", reason=" + this.reason + ", additionalData=" + this.additionalData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Hidden(@NotNull String componentName, @NotNull String reason, @NotNull Map<String, String> additionalData) {
            super("Hidden", componentName, reason, additionalData, null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(reason, "reason");
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            this.componentName = componentName;
            this.reason = reason;
            this.additionalData = additionalData;
        }
    }

    /* compiled from: TelemetryComponentState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltz2/s$c;", "Ltz2/s;", "", "componentName", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.s$c, reason: from toString */
    public static final /* data */ class Loading extends AbstractC74587s {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, String> additionalData;

        public /* synthetic */ Loading(String str, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? C41077t.m123590j() : map);
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: a */
        public Map<String, String> mo234659a() {
            return this.additionalData;
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getComponentName() {
            return this.componentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Loading)) {
                return false;
            }
            Loading loading = (Loading) other;
            return Intrinsics.m123810e(this.componentName, loading.componentName) && Intrinsics.m123810e(this.additionalData, loading.additionalData);
        }

        public int hashCode() {
            return (this.componentName.hashCode() * 31) + this.additionalData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Loading(componentName=" + this.componentName + ", additionalData=" + this.additionalData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Loading(@NotNull String componentName, @NotNull Map<String, String> additionalData) {
            super("Loading", componentName, null, additionalData, 4, null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            this.componentName = componentName;
            this.additionalData = additionalData;
        }
    }

    /* compiled from: TelemetryComponentState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltz2/s$d;", "Ltz2/s;", "", "componentName", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.s$d, reason: from toString */
    public static final /* data */ class Success extends AbstractC74587s {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, String> additionalData;

        public /* synthetic */ Success(String str, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? C41077t.m123590j() : map);
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: a */
        public Map<String, String> mo234659a() {
            return this.additionalData;
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getComponentName() {
            return this.componentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Success)) {
                return false;
            }
            Success success = (Success) other;
            return Intrinsics.m123810e(this.componentName, success.componentName) && Intrinsics.m123810e(this.additionalData, success.additionalData);
        }

        public int hashCode() {
            return (this.componentName.hashCode() * 31) + this.additionalData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Success(componentName=" + this.componentName + ", additionalData=" + this.additionalData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Success(@NotNull String componentName, @NotNull Map<String, String> additionalData) {
            super("Success", componentName, null, additionalData, 4, null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            this.componentName = componentName;
            this.additionalData = additionalData;
        }
    }

    /* compiled from: TelemetryComponentState.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\tR&\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ltz2/s$e;", "Ltz2/s;", "", "componentName", "", "additionalData", "<init>", "(Ljava/lang/String;Ljava/util/Map;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, "Ljava/util/Map;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/Map;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: tz2.s$e, reason: from toString */
    public static final /* data */ class Visible extends AbstractC74587s {

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String componentName;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final Map<String, String> additionalData;

        public /* synthetic */ Visible(String str, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(str, (i14 & 2) != 0 ? C41077t.m123590j() : map);
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: a */
        public Map<String, String> mo234659a() {
            return this.additionalData;
        }

        @Override // tz2.AbstractC74587s
        @NotNull
        /* renamed from: b, reason: from getter */
        public String getComponentName() {
            return this.componentName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Visible)) {
                return false;
            }
            Visible visible = (Visible) other;
            return Intrinsics.m123810e(this.componentName, visible.componentName) && Intrinsics.m123810e(this.additionalData, visible.additionalData);
        }

        public int hashCode() {
            return (this.componentName.hashCode() * 31) + this.additionalData.hashCode();
        }

        @NotNull
        public String toString() {
            return "Visible(componentName=" + this.componentName + ", additionalData=" + this.additionalData + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Visible(@NotNull String componentName, @NotNull Map<String, String> additionalData) {
            super("Visible", componentName, null, additionalData, 4, null);
            Intrinsics.checkNotNullParameter(componentName, "componentName");
            Intrinsics.checkNotNullParameter(additionalData, "additionalData");
            this.componentName = componentName;
            this.additionalData = additionalData;
        }
    }

    public AbstractC74587s(String str, String str2, String str3, Map<String, String> map) {
        this.stateName = str;
        this.componentName = str2;
        this.extraMessage = str3;
        this.additionalData = map;
    }

    public /* synthetic */ AbstractC74587s(String str, String str2, String str3, Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? C41077t.m123590j() : map, null);
    }
}
