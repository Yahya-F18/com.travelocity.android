package p268gk;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsRadioButton;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SmartFormRadioGroup.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0018\u001aB;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0017\u001a\u0004\b\u0019\u0010\rR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0016\u0010 ¨\u0006!"}, m122960d2 = {"Lgk/e1;", "Lma/m0;", "", "errorMessage", "groupName", PillElement.JSON_PROPERTY_LABEL, "selected", "", "Lgk/e1$a;", UrlParamsAndKeys.optionsParam, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "h", "Ljava/util/List;", "()Ljava/util/List;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gk.e1, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class SmartFormRadioGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String groupName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String selected;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* compiled from: SmartFormRadioGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/e1$a;", "", "", "trackingId", "Lgk/e1$b;", "radioButton", "<init>", "(Ljava/lang/String;Lgk/e1$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lgk/e1$b;", "()Lgk/e1$b;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.e1$a, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String trackingId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RadioButton radioButton;

        public Option(String str, @NotNull RadioButton radioButton) {
            Intrinsics.checkNotNullParameter(radioButton, "radioButton");
            this.trackingId = str;
            this.radioButton = radioButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RadioButton getRadioButton() {
            return this.radioButton;
        }

        /* renamed from: b, reason: from getter */
        public final String getTrackingId() {
            return this.trackingId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.trackingId, option.trackingId) && Intrinsics.m123810e(this.radioButton, option.radioButton);
        }

        public int hashCode() {
            String str = this.trackingId;
            return ((str == null ? 0 : str.hashCode()) * 31) + this.radioButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(trackingId=" + this.trackingId + ", radioButton=" + this.radioButton + ")";
        }
    }

    /* compiled from: SmartFormRadioGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lgk/e1$b;", "", "", "__typename", "Lge/t6;", "egdsRadioButton", "<init>", "(Ljava/lang/String;Lge/t6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/t6;", "()Lge/t6;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gk.e1$b, reason: from toString */
    public static final /* data */ class RadioButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsRadioButton egdsRadioButton;

        public RadioButton(@NotNull String __typename, @NotNull EgdsRadioButton egdsRadioButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsRadioButton, "egdsRadioButton");
            this.__typename = __typename;
            this.egdsRadioButton = egdsRadioButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsRadioButton getEgdsRadioButton() {
            return this.egdsRadioButton;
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
            if (!(other instanceof RadioButton)) {
                return false;
            }
            RadioButton radioButton = (RadioButton) other;
            return Intrinsics.m123810e(this.__typename, radioButton.__typename) && Intrinsics.m123810e(this.egdsRadioButton, radioButton.egdsRadioButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsRadioButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "RadioButton(__typename=" + this.__typename + ", egdsRadioButton=" + this.egdsRadioButton + ")";
        }
    }

    public SmartFormRadioGroup(String str, @NotNull String groupName, String str2, String str3, @NotNull List<Option> options) {
        Intrinsics.checkNotNullParameter(groupName, "groupName");
        Intrinsics.checkNotNullParameter(options, "options");
        this.errorMessage = str;
        this.groupName = groupName;
        this.label = str2;
        this.selected = str3;
        this.options = options;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getGroupName() {
        return this.groupName;
    }

    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d */
    public final List<Option> m90274d() {
        return this.options;
    }

    /* renamed from: e, reason: from getter */
    public final String getSelected() {
        return this.selected;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartFormRadioGroup)) {
            return false;
        }
        SmartFormRadioGroup smartFormRadioGroup = (SmartFormRadioGroup) other;
        return Intrinsics.m123810e(this.errorMessage, smartFormRadioGroup.errorMessage) && Intrinsics.m123810e(this.groupName, smartFormRadioGroup.groupName) && Intrinsics.m123810e(this.label, smartFormRadioGroup.label) && Intrinsics.m123810e(this.selected, smartFormRadioGroup.selected) && Intrinsics.m123810e(this.options, smartFormRadioGroup.options);
    }

    public int hashCode() {
        String str = this.errorMessage;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.groupName.hashCode()) * 31;
        String str2 = this.label;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.selected;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.options.hashCode();
    }

    @NotNull
    public String toString() {
        return "SmartFormRadioGroup(errorMessage=" + this.errorMessage + ", groupName=" + this.groupName + ", label=" + this.label + ", selected=" + this.selected + ", options=" + this.options + ")";
    }
}
