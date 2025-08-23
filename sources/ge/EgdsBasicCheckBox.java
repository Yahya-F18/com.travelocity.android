package ge;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ke.ClientSideIncludeURLsAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.kl0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsBasicCheckBox.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\u0003#/2Bm\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u000e\u001a\u00020\n\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u001a\u0010\u001c\u001a\u00020\n2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aHÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001f\u001a\u0004\b!\u0010\u0016R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010\u001f\u001a\u0004\b\u001e\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b \u0010'\u001a\u0004\b(\u0010)R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b(\u0010*\u001a\u0004\b%\u0010+R\u0019\u0010\f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001f\u001a\u0004\b&\u0010\u0016R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001f\u001a\u0004\b-\u0010\u0016R\u0017\u0010\u000e\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b/\u0010+R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b,\u00106¨\u00067"}, m122960d2 = {"Lge/u;", "Lma/m0;", "", "name", "Lge/u$a;", "checkboxLabel", "egdsElementId", "description", "Lmd0/kl0;", "state", "", "enabled", "errorMessage", "value", "checkboxRequired", "Lge/u$b;", "checkedAnalytics", "Lge/u$c;", "uncheckedAnalytics", "<init>", "(Ljava/lang/String;Lge/u$a;Ljava/lang/String;Ljava/lang/String;Lmd0/kl0;ZLjava/lang/String;Ljava/lang/String;ZLge/u$b;Lge/u$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "h", "e", "Lge/u$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lge/u$a;", PhoneLaunchActivity.TAG, "g", "Lmd0/kl0;", "i", "()Lmd0/kl0;", "Z", "()Z", "j", "k", "l", "b", "m", "Lge/u$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/u$b;", "n", "Lge/u$c;", "()Lge/u$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ge.u, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsBasicCheckBox implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final CheckboxLabel checkboxLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final kl0 state;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean checkboxRequired;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final CheckedAnalytics checkedAnalytics;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final UncheckedAnalytics uncheckedAnalytics;

    /* compiled from: EgdsBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lge/u$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.u$a, reason: from toString */
    public static final /* data */ class CheckboxLabel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public CheckboxLabel(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheckboxLabel) && Intrinsics.m123810e(this.text, ((CheckboxLabel) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckboxLabel(text=" + this.text + ")";
        }
    }

    /* compiled from: EgdsBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/u$b;", "", "", "__typename", "Lke/s;", "clientSideIncludeURLsAnalytics", "<init>", "(Ljava/lang/String;Lke/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s;", "()Lke/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.u$b, reason: from toString */
    public static final /* data */ class CheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;

        public CheckedAnalytics(@NotNull String __typename, @NotNull ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeURLsAnalytics, "clientSideIncludeURLsAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeURLsAnalytics = clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeURLsAnalytics getClientSideIncludeURLsAnalytics() {
            return this.clientSideIncludeURLsAnalytics;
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
            return Intrinsics.m123810e(this.__typename, checkedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeURLsAnalytics, checkedAnalytics.clientSideIncludeURLsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeURLsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheckedAnalytics(__typename=" + this.__typename + ", clientSideIncludeURLsAnalytics=" + this.clientSideIncludeURLsAnalytics + ")";
        }
    }

    /* compiled from: EgdsBasicCheckBox.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lge/u$c;", "", "", "__typename", "Lke/s;", "clientSideIncludeURLsAnalytics", "<init>", "(Ljava/lang/String;Lke/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/s;", "()Lke/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ge.u$c, reason: from toString */
    public static final /* data */ class UncheckedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics;

        public UncheckedAnalytics(@NotNull String __typename, @NotNull ClientSideIncludeURLsAnalytics clientSideIncludeURLsAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideIncludeURLsAnalytics, "clientSideIncludeURLsAnalytics");
            this.__typename = __typename;
            this.clientSideIncludeURLsAnalytics = clientSideIncludeURLsAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideIncludeURLsAnalytics getClientSideIncludeURLsAnalytics() {
            return this.clientSideIncludeURLsAnalytics;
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
            return Intrinsics.m123810e(this.__typename, uncheckedAnalytics.__typename) && Intrinsics.m123810e(this.clientSideIncludeURLsAnalytics, uncheckedAnalytics.clientSideIncludeURLsAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideIncludeURLsAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "UncheckedAnalytics(__typename=" + this.__typename + ", clientSideIncludeURLsAnalytics=" + this.clientSideIncludeURLsAnalytics + ")";
        }
    }

    public EgdsBasicCheckBox(String str, @NotNull CheckboxLabel checkboxLabel, String str2, String str3, @NotNull kl0 state, boolean z14, String str4, String str5, boolean z15, CheckedAnalytics checkedAnalytics, UncheckedAnalytics uncheckedAnalytics) {
        Intrinsics.checkNotNullParameter(checkboxLabel, "checkboxLabel");
        Intrinsics.checkNotNullParameter(state, "state");
        this.name = str;
        this.checkboxLabel = checkboxLabel;
        this.egdsElementId = str2;
        this.description = str3;
        this.state = state;
        this.enabled = z14;
        this.errorMessage = str4;
        this.value = str5;
        this.checkboxRequired = z15;
        this.checkedAnalytics = checkedAnalytics;
        this.uncheckedAnalytics = uncheckedAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final CheckboxLabel getCheckboxLabel() {
        return this.checkboxLabel;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getCheckboxRequired() {
        return this.checkboxRequired;
    }

    /* renamed from: c, reason: from getter */
    public final CheckedAnalytics getCheckedAnalytics() {
        return this.checkedAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: e, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsBasicCheckBox)) {
            return false;
        }
        EgdsBasicCheckBox egdsBasicCheckBox = (EgdsBasicCheckBox) other;
        return Intrinsics.m123810e(this.name, egdsBasicCheckBox.name) && Intrinsics.m123810e(this.checkboxLabel, egdsBasicCheckBox.checkboxLabel) && Intrinsics.m123810e(this.egdsElementId, egdsBasicCheckBox.egdsElementId) && Intrinsics.m123810e(this.description, egdsBasicCheckBox.description) && this.state == egdsBasicCheckBox.state && this.enabled == egdsBasicCheckBox.enabled && Intrinsics.m123810e(this.errorMessage, egdsBasicCheckBox.errorMessage) && Intrinsics.m123810e(this.value, egdsBasicCheckBox.value) && this.checkboxRequired == egdsBasicCheckBox.checkboxRequired && Intrinsics.m123810e(this.checkedAnalytics, egdsBasicCheckBox.checkedAnalytics) && Intrinsics.m123810e(this.uncheckedAnalytics, egdsBasicCheckBox.uncheckedAnalytics);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: g, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: h, reason: from getter */
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String str = this.name;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.checkboxLabel.hashCode()) * 31;
        String str2 = this.egdsElementId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.description;
        int iHashCode3 = (((((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.state.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        String str4 = this.errorMessage;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.value;
        int iHashCode5 = (((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + Boolean.hashCode(this.checkboxRequired)) * 31;
        CheckedAnalytics checkedAnalytics = this.checkedAnalytics;
        int iHashCode6 = (iHashCode5 + (checkedAnalytics == null ? 0 : checkedAnalytics.hashCode())) * 31;
        UncheckedAnalytics uncheckedAnalytics = this.uncheckedAnalytics;
        return iHashCode6 + (uncheckedAnalytics != null ? uncheckedAnalytics.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final kl0 getState() {
        return this.state;
    }

    /* renamed from: j, reason: from getter */
    public final UncheckedAnalytics getUncheckedAnalytics() {
        return this.uncheckedAnalytics;
    }

    /* renamed from: k, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    @NotNull
    public String toString() {
        return "EgdsBasicCheckBox(name=" + this.name + ", checkboxLabel=" + this.checkboxLabel + ", egdsElementId=" + this.egdsElementId + ", description=" + this.description + ", state=" + this.state + ", enabled=" + this.enabled + ", errorMessage=" + this.errorMessage + ", value=" + this.value + ", checkboxRequired=" + this.checkboxRequired + ", checkedAnalytics=" + this.checkedAnalytics + ", uncheckedAnalytics=" + this.uncheckedAnalytics + ")";
    }
}
