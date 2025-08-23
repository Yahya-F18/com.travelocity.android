package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ke.ClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsStandardSwitch.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0086\b\u0018\u00002\u00020\u0001:\u0002#(Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00042\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001d\u001a\u0004\b\u001f\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001d\u001a\u0004\b%\u0010\u0014R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001d\u001a\u0004\b\u001c\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010\u001d\u001a\u0004\b'\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b(\u0010\u0014R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b$\u0010\u0014R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b&\u00100¨\u00061"}, m122960d2 = {"Lge/u8;", "Lma/m0;", "", "id", "", "enabled", "checked", "checkedLabel", "uncheckedLabel", "checkedDescription", "uncheckedDescription", "checkedAccessibilityLabel", "uncheckedAccessibilityLabel", "Lge/u8$a;", "checkedAnalytics", "Lge/u8$b;", "uncheckedAnalytics", "<init>", "(Ljava/lang/String;ZZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lge/u8$a;Lge/u8$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Z", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "h", "k", "i", "j", "b", "l", "m", "Lge/u8$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/u8$a;", "n", "Lge/u8$b;", "()Lge/u8$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.u8, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsStandardSwitch implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String id;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean checked;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String checkedLabel;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String uncheckedLabel;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String checkedDescription;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String uncheckedDescription;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String checkedAccessibilityLabel;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final String uncheckedAccessibilityLabel;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final CheckedAnalytics checkedAnalytics;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final UncheckedAnalytics uncheckedAnalytics;

    /* compiled from: EgdsStandardSwitch.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/u8$a;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.u8$a, reason: from toString */
    public static final /* data */ class CheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public CheckedAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheckedAnalytics)) {
                return false;
            }
            CheckedAnalytics checkedAnalytics = (CheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, checkedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, checkedAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: EgdsStandardSwitch.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/u8$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.u8$b, reason: from toString */
    public static final /* data */ class UncheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public UncheckedAnalytics(@NotNull String __typename, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UncheckedAnalytics)) {
                return false;
            }
            UncheckedAnalytics uncheckedAnalytics = (UncheckedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, uncheckedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, uncheckedAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    public EgdsStandardSwitch(String str, boolean z14, boolean z15, @NotNull String checkedLabel, @NotNull String uncheckedLabel, String str2, String str3, String str4, String str5, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(checkedLabel, "checkedLabel");
        Intrinsics.checkNotNullParameter(uncheckedLabel, "uncheckedLabel");
        this.id = str;
        this.enabled = z14;
        this.checked = z15;
        this.checkedLabel = checkedLabel;
        this.uncheckedLabel = uncheckedLabel;
        this.checkedDescription = str2;
        this.uncheckedDescription = str3;
        this.checkedAccessibilityLabel = str4;
        this.uncheckedAccessibilityLabel = str5;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getChecked() {
        return this.checked;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckedAccessibilityLabel() {
        return this.checkedAccessibilityLabel;
    }

    /* renamed from: c, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getCheckedDescription() {
        return this.checkedDescription;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getCheckedLabel() {
        return this.checkedLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsStandardSwitch)) {
            return false;
        }
        EgdsStandardSwitch egdsStandardSwitch = (EgdsStandardSwitch) other;
        return Intrinsics.m123810e(this.id, egdsStandardSwitch.id) && this.enabled == egdsStandardSwitch.enabled && this.checked == egdsStandardSwitch.checked && Intrinsics.m123810e(this.checkedLabel, egdsStandardSwitch.checkedLabel) && Intrinsics.m123810e(this.uncheckedLabel, egdsStandardSwitch.uncheckedLabel) && Intrinsics.m123810e(this.checkedDescription, egdsStandardSwitch.checkedDescription) && Intrinsics.m123810e(this.uncheckedDescription, egdsStandardSwitch.uncheckedDescription) && Intrinsics.m123810e(this.checkedAccessibilityLabel, egdsStandardSwitch.checkedAccessibilityLabel) && Intrinsics.m123810e(this.uncheckedAccessibilityLabel, egdsStandardSwitch.uncheckedAccessibilityLabel) && Intrinsics.m123810e(this.checkedAnalytics, egdsStandardSwitch.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, egdsStandardSwitch.uncheckedAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: g, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: h, reason: from getter */
    public final String getUncheckedAccessibilityLabel() {
        return this.uncheckedAccessibilityLabel;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.checked)) * 31) + this.checkedLabel.hashCode()) * 31) + this.uncheckedLabel.hashCode()) * 31;
        String str2 = this.checkedDescription;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.uncheckedDescription;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.checkedAccessibilityLabel;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.uncheckedAccessibilityLabel;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        CheckedAnalytics checkedAnalytics = this.checkedAnalytics;
        int iHashCode6 = (iHashCode5 + (checkedAnalytics == null ? 0 : checkedAnalytics.hashCode())) * 31;
        UncheckedAnalytics uncheckedAnalytics = this.uncheckedAnalytics;
        return iHashCode6 + (uncheckedAnalytics != null ? uncheckedAnalytics.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    /* renamed from: j, reason: from getter */
    public final String getUncheckedDescription() {
        return this.uncheckedDescription;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getUncheckedLabel() {
        return this.uncheckedLabel;
    }

    @NotNull
    public String toString() {
        return "EgdsStandardSwitch(id=" + this.id + ", enabled=" + this.enabled + ", checked=" + this.checked + ", checkedLabel=" + this.checkedLabel + ", uncheckedLabel=" + this.uncheckedLabel + ", checkedDescription=" + this.checkedDescription + ", uncheckedDescription=" + this.uncheckedDescription + ", checkedAccessibilityLabel=" + this.checkedAccessibilityLabel + ", uncheckedAccessibilityLabel=" + this.uncheckedAccessibilityLabel + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ")";
    }
}
