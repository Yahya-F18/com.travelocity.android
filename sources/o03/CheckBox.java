package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81339p;

/* compiled from: CheckBox.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001:\u0003,\u001d(BO\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0012\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00072\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0013R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001e\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b\u001b\u0010$R\u0017\u0010\t\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b%\u0010#\u001a\u0004\b\u001f\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b%\u00100¨\u00061"}, m122960d2 = {"Lo03/i;", "Lma/m0;", "", "egdsElementId", "name", "Lx03/p;", "state", "", "enabled", "required", "Lo03/i$b;", "egdsTextLabel", "Lo03/i$a;", "checkedAnalytics", "Lo03/i$c;", "uncheckedAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lx03/p;ZZLo03/i$b;Lo03/i$a;Lo03/i$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PhoneLaunchActivity.TAG, "Lx03/p;", "g", "()Lx03/p;", "Z", "()Z", "h", "i", "Lo03/i$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lo03/i$b;", "j", "Lo03/i$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo03/i$a;", "k", "Lo03/i$c;", "()Lo03/i$c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.i, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class CheckBox implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC81339p state;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final boolean required;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsTextLabel egdsTextLabel;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final CheckedAnalytics checkedAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final UncheckedAnalytics uncheckedAnalytics;

    /* compiled from: CheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/i$a;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.i$a, reason: from toString */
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

    /* compiled from: CheckBox.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lo03/i$b;", "", "", "__typename", "Lo03/e8;", "plainText", "Lo03/l9;", "spannableText", "<init>", "(Ljava/lang/String;Lo03/e8;Lo03/l9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lo03/e8;", "()Lo03/e8;", "Lo03/l9;", "()Lo03/l9;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.i$b, reason: from toString */
    public static final /* data */ class EgdsTextLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PlainText plainText;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final SpannableText spannableText;

        public EgdsTextLabel(@NotNull String __typename, PlainText plainText, SpannableText spannableText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.plainText = plainText;
            this.spannableText = spannableText;
        }

        /* renamed from: a, reason: from getter */
        public final PlainText getPlainText() {
            return this.plainText;
        }

        /* renamed from: b, reason: from getter */
        public final SpannableText getSpannableText() {
            return this.spannableText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EgdsTextLabel)) {
                return false;
            }
            EgdsTextLabel egdsTextLabel = (EgdsTextLabel) other;
            return Intrinsics.m123810e(this.__typename, egdsTextLabel.__typename) && Intrinsics.m123810e(this.plainText, egdsTextLabel.plainText) && Intrinsics.m123810e(this.spannableText, egdsTextLabel.spannableText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PlainText plainText = this.plainText;
            int iHashCode2 = (iHashCode + (plainText == null ? 0 : plainText.hashCode())) * 31;
            SpannableText spannableText = this.spannableText;
            return iHashCode2 + (spannableText != null ? spannableText.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EgdsTextLabel(__typename=" + this.__typename + ", plainText=" + this.plainText + ", spannableText=" + this.spannableText + ")";
        }
    }

    /* compiled from: CheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/i$c;", "", "", "__typename", "Lo03/q;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lo03/q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/q;", "()Lo03/q;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.i$c, reason: from toString */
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

    public CheckBox(String str, String str2, @NotNull EnumC81339p state, boolean z14, boolean z15, @NotNull EgdsTextLabel egdsTextLabel, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(egdsTextLabel, "egdsTextLabel");
        this.egdsElementId = str;
        this.name = str2;
        this.state = state;
        this.enabled = z14;
        this.required = z15;
        this.egdsTextLabel = egdsTextLabel;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
    }

    /* renamed from: a, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EgdsTextLabel getEgdsTextLabel() {
        return this.egdsTextLabel;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: e, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckBox)) {
            return false;
        }
        CheckBox checkBox = (CheckBox) other;
        return Intrinsics.m123810e(this.egdsElementId, checkBox.egdsElementId) && Intrinsics.m123810e(this.name, checkBox.name) && this.state == checkBox.state && this.enabled == checkBox.enabled && this.required == checkBox.required && Intrinsics.m123810e(this.egdsTextLabel, checkBox.egdsTextLabel) && Intrinsics.m123810e(this.checkedAnalytics, checkBox.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, checkBox.uncheckedAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final EnumC81339p getState() {
        return this.state;
    }

    /* renamed from: h, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.name;
        int iHashCode2 = (((((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + Boolean.hashCode(this.required)) * 31) + this.egdsTextLabel.hashCode()) * 31;
        CheckedAnalytics checkedAnalytics = this.checkedAnalytics;
        int iHashCode3 = (iHashCode2 + (checkedAnalytics == null ? 0 : checkedAnalytics.hashCode())) * 31;
        UncheckedAnalytics uncheckedAnalytics = this.uncheckedAnalytics;
        return iHashCode3 + (uncheckedAnalytics != null ? uncheckedAnalytics.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckBox(egdsElementId=" + this.egdsElementId + ", name=" + this.name + ", state=" + this.state + ", enabled=" + this.enabled + ", required=" + this.required + ", egdsTextLabel=" + this.egdsTextLabel + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ")";
    }
}
