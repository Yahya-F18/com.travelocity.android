package o03;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PasswordInput.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0001%B[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b \u0010\u0011R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u0019\u0010#R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b%\u0010\u0011R\u001f\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001e\u0010(¨\u0006)"}, m122960d2 = {"Lo03/v7;", "Lma/m0;", "", "egdsElementId", "placeholder", "stringLabel", "instructions", "value", "", "passwordVisible", "autofill", "", "Lo03/v7$a;", "validations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PhoneLaunchActivity.TAG, "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", "i", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "k", "Ljava/util/List;", "()Ljava/util/List;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.v7, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class PasswordInput implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String placeholder;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String stringLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String instructions;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String value;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean passwordVisible;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String autofill;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: PasswordInput.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo03/v7$a;", "", "", "__typename", "Lo03/ab;", "validations", "<init>", "(Ljava/lang/String;Lo03/ab;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lo03/ab;", "()Lo03/ab;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: o03.v7$a, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Validations validations;

        public Validation(@NotNull String __typename, @NotNull Validations validations) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(validations, "validations");
            this.__typename = __typename;
            this.validations = validations;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Validations getValidations() {
            return this.validations;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.validations, validation.validations);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.validations.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", validations=" + this.validations + ")";
        }
    }

    public PasswordInput(String str, String str2, @NotNull String stringLabel, String str3, String str4, Boolean bool, String str5, List<Validation> list) {
        Intrinsics.checkNotNullParameter(stringLabel, "stringLabel");
        this.egdsElementId = str;
        this.placeholder = str2;
        this.stringLabel = stringLabel;
        this.instructions = str3;
        this.value = str4;
        this.passwordVisible = bool;
        this.autofill = str5;
        this.validations = list;
    }

    /* renamed from: a, reason: from getter */
    public final String getAutofill() {
        return this.autofill;
    }

    /* renamed from: b, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: c, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getPasswordVisible() {
        return this.passwordVisible;
    }

    /* renamed from: e, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PasswordInput)) {
            return false;
        }
        PasswordInput passwordInput = (PasswordInput) other;
        return Intrinsics.m123810e(this.egdsElementId, passwordInput.egdsElementId) && Intrinsics.m123810e(this.placeholder, passwordInput.placeholder) && Intrinsics.m123810e(this.stringLabel, passwordInput.stringLabel) && Intrinsics.m123810e(this.instructions, passwordInput.instructions) && Intrinsics.m123810e(this.value, passwordInput.value) && Intrinsics.m123810e(this.passwordVisible, passwordInput.passwordVisible) && Intrinsics.m123810e(this.autofill, passwordInput.autofill) && Intrinsics.m123810e(this.validations, passwordInput.validations);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getStringLabel() {
        return this.stringLabel;
    }

    /* renamed from: g */
    public final List<Validation> m177003g() {
        return this.validations;
    }

    /* renamed from: h, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        String str = this.egdsElementId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.placeholder;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.stringLabel.hashCode()) * 31;
        String str3 = this.instructions;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.value;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.passwordVisible;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.autofill;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<Validation> list = this.validations;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PasswordInput(egdsElementId=" + this.egdsElementId + ", placeholder=" + this.placeholder + ", stringLabel=" + this.stringLabel + ", instructions=" + this.instructions + ", value=" + this.value + ", passwordVisible=" + this.passwordVisible + ", autofill=" + this.autofill + ", validations=" + this.validations + ")";
    }
}
