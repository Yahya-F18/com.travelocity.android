package ie;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsBasicLocalizedText;
import ge.EgdsOption;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: EgdsTravelerChildAgeSelect.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0013\b\u0086\b\u0018\u00002\u00020\u0001:\u0002\u001d\u0019B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001c\u001a\u0004\b\u001f\u0010\u000fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u001b\u0010\"R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u0017\u0010%¨\u0006&"}, m122960d2 = {"Lie/a0;", "Lma/m0;", "", "disabled", "", "errorMessage", PillElement.JSON_PROPERTY_LABEL, "", "Lie/a0$b;", UrlParamsAndKeys.optionsParam, "Lie/a0$a;", "labelTemplate", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;Lie/a0$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "Lie/a0$a;", "()Lie/a0$a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ie.a0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsTravelerChildAgeSelect implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean disabled;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String label;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Option> options;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final LabelTemplate labelTemplate;

    /* compiled from: EgdsTravelerChildAgeSelect.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/a0$a;", "", "", "__typename", "Lge/z;", "egdsBasicLocalizedText", "<init>", "(Ljava/lang/String;Lge/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z;", "()Lge/z;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.a0$a, reason: from toString */
    public static final /* data */ class LabelTemplate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsBasicLocalizedText egdsBasicLocalizedText;

        public LabelTemplate(@NotNull String __typename, EgdsBasicLocalizedText egdsBasicLocalizedText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsBasicLocalizedText = egdsBasicLocalizedText;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsBasicLocalizedText getEgdsBasicLocalizedText() {
            return this.egdsBasicLocalizedText;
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
            if (!(other instanceof LabelTemplate)) {
                return false;
            }
            LabelTemplate labelTemplate = (LabelTemplate) other;
            return Intrinsics.m123810e(this.__typename, labelTemplate.__typename) && Intrinsics.m123810e(this.egdsBasicLocalizedText, labelTemplate.egdsBasicLocalizedText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsBasicLocalizedText egdsBasicLocalizedText = this.egdsBasicLocalizedText;
            return iHashCode + (egdsBasicLocalizedText == null ? 0 : egdsBasicLocalizedText.hashCode());
        }

        @NotNull
        public String toString() {
            return "LabelTemplate(__typename=" + this.__typename + ", egdsBasicLocalizedText=" + this.egdsBasicLocalizedText + ")";
        }
    }

    /* compiled from: EgdsTravelerChildAgeSelect.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lie/a0$b;", "", "", "__typename", "Lge/y5;", "egdsOption", "<init>", "(Ljava/lang/String;Lge/y5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/y5;", "()Lge/y5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ie.a0$b, reason: from toString */
    public static final /* data */ class Option {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsOption egdsOption;

        public Option(@NotNull String __typename, @NotNull EgdsOption egdsOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsOption, "egdsOption");
            this.__typename = __typename;
            this.egdsOption = egdsOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsOption getEgdsOption() {
            return this.egdsOption;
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
            if (!(other instanceof Option)) {
                return false;
            }
            Option option = (Option) other;
            return Intrinsics.m123810e(this.__typename, option.__typename) && Intrinsics.m123810e(this.egdsOption, option.egdsOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "Option(__typename=" + this.__typename + ", egdsOption=" + this.egdsOption + ")";
        }
    }

    public EgdsTravelerChildAgeSelect(boolean z14, String str, @NotNull String label, @NotNull List<Option> options, @NotNull LabelTemplate labelTemplate) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(labelTemplate, "labelTemplate");
        this.disabled = z14;
        this.errorMessage = str;
        this.label = label;
        this.options = options;
        this.labelTemplate = labelTemplate;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getDisabled() {
        return this.disabled;
    }

    /* renamed from: b, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final LabelTemplate getLabelTemplate() {
        return this.labelTemplate;
    }

    @NotNull
    /* renamed from: e */
    public final List<Option> m101562e() {
        return this.options;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsTravelerChildAgeSelect)) {
            return false;
        }
        EgdsTravelerChildAgeSelect egdsTravelerChildAgeSelect = (EgdsTravelerChildAgeSelect) other;
        return this.disabled == egdsTravelerChildAgeSelect.disabled && Intrinsics.m123810e(this.errorMessage, egdsTravelerChildAgeSelect.errorMessage) && Intrinsics.m123810e(this.label, egdsTravelerChildAgeSelect.label) && Intrinsics.m123810e(this.options, egdsTravelerChildAgeSelect.options) && Intrinsics.m123810e(this.labelTemplate, egdsTravelerChildAgeSelect.labelTemplate);
    }

    public int hashCode() {
        int iHashCode = Boolean.hashCode(this.disabled) * 31;
        String str = this.errorMessage;
        return ((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.label.hashCode()) * 31) + this.options.hashCode()) * 31) + this.labelTemplate.hashCode();
    }

    @NotNull
    public String toString() {
        return "EgdsTravelerChildAgeSelect(disabled=" + this.disabled + ", errorMessage=" + this.errorMessage + ", label=" + this.label + ", options=" + this.options + ", labelTemplate=" + this.labelTemplate + ")";
    }
}
