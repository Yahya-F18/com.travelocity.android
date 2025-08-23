package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTextAreaViewModel.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0000\n\u0002\b$\b\u0087\b\u0018\u00002\u00020\u0001Bi\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u0006¢\u0006\u0004\b\u000f\u0010\u0010Jt\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\"\u0010\u0003\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0014\"\u0004\b\u001e\u0010\u001fR$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u001fR$\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\"\u0010\u001c\u001a\u0004\b\u001b\u0010\u0014\"\u0004\b#\u0010\u001fR\"\u0010\u0007\u001a\u00020\u00068\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b\"\u0010&\"\u0004\b'\u0010(R\"\u0010\b\u001a\u00020\u00028\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010\u0014\"\u0004\b+\u0010\u001fR$\u0010\n\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R$\u0010\u000b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b'\u0010-\u001a\u0004\b2\u0010/\"\u0004\b3\u00101R$\u0010\r\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u0017\u0010\u000e\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b+\u0010%\u001a\u0004\b:\u0010&¨\u0006;"}, m122960d2 = {"Lsb3/o;", "Lsb3/i;", "", PillElement.JSON_PROPERTY_LABEL, "value", "placeholder", "", "isEditable", "errorMessage", "", "minRows", "maxRows", "Lsb3/n;", "validation", "isRequired", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lsb3/n;Z)V", "q", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Lsb3/n;Z)Lsb3/o;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "m", "(Ljava/lang/String;)V", "e", "p", PhoneLaunchActivity.TAG, "n", "g", "Z", "()Z", "j", "(Z)V", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "l", "i", "Ljava/lang/Integer;", "getMinRows", "()Ljava/lang/Integer;", "setMinRows", "(Ljava/lang/Integer;)V", "s", "setMaxRows", "k", "Lsb3/n;", "t", "()Lsb3/n;", Defaults.ABLY_VERSION_PARAM, "(Lsb3/n;)V", "u", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.o, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTextAreaViewModel extends AbstractC68184i {

    /* renamed from: m */
    public static final int f272806m = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public String label;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String value;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public String placeholder;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public boolean isEditable;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public String errorMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public Integer minRows;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public Integer maxRows;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public EGDSTextAreaValidation validation;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final boolean isRequired;

    public /* synthetic */ EGDSTextAreaViewModel(String str, String str2, String str3, boolean z14, String str4, Integer num, Integer num2, EGDSTextAreaValidation eGDSTextAreaValidation, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? true : z14, (i14 & 16) != 0 ? "" : str4, (i14 & 32) != 0 ? null : num, (i14 & 64) != 0 ? null : num2, (i14 & 128) != 0 ? null : eGDSTextAreaValidation, (i14 & 256) != 0 ? false : z15);
    }

    /* renamed from: r */
    public static /* synthetic */ EGDSTextAreaViewModel m213976r(EGDSTextAreaViewModel eGDSTextAreaViewModel, String str, String str2, String str3, boolean z14, String str4, Integer num, Integer num2, EGDSTextAreaValidation eGDSTextAreaValidation, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGDSTextAreaViewModel.label;
        }
        if ((i14 & 2) != 0) {
            str2 = eGDSTextAreaViewModel.value;
        }
        if ((i14 & 4) != 0) {
            str3 = eGDSTextAreaViewModel.placeholder;
        }
        if ((i14 & 8) != 0) {
            z14 = eGDSTextAreaViewModel.isEditable;
        }
        if ((i14 & 16) != 0) {
            str4 = eGDSTextAreaViewModel.errorMessage;
        }
        if ((i14 & 32) != 0) {
            num = eGDSTextAreaViewModel.minRows;
        }
        if ((i14 & 64) != 0) {
            num2 = eGDSTextAreaViewModel.maxRows;
        }
        if ((i14 & 128) != 0) {
            eGDSTextAreaValidation = eGDSTextAreaViewModel.validation;
        }
        if ((i14 & 256) != 0) {
            z15 = eGDSTextAreaViewModel.isRequired;
        }
        EGDSTextAreaValidation eGDSTextAreaValidation2 = eGDSTextAreaValidation;
        boolean z16 = z15;
        Integer num3 = num;
        Integer num4 = num2;
        String str5 = str4;
        String str6 = str3;
        return eGDSTextAreaViewModel.m213977q(str, str2, str6, z14, str5, num3, num4, eGDSTextAreaValidation2, z16);
    }

    @Override // sb3.AbstractC68184i
    @NotNull
    /* renamed from: a, reason: from getter */
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // sb3.AbstractC68184i
    @NotNull
    /* renamed from: c, reason: from getter */
    public String getLabel() {
        return this.label;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: d, reason: from getter */
    public String getPlaceholder() {
        return this.placeholder;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: e, reason: from getter */
    public String getValue() {
        return this.value;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTextAreaViewModel)) {
            return false;
        }
        EGDSTextAreaViewModel eGDSTextAreaViewModel = (EGDSTextAreaViewModel) other;
        return Intrinsics.m123810e(this.label, eGDSTextAreaViewModel.label) && Intrinsics.m123810e(this.value, eGDSTextAreaViewModel.value) && Intrinsics.m123810e(this.placeholder, eGDSTextAreaViewModel.placeholder) && this.isEditable == eGDSTextAreaViewModel.isEditable && Intrinsics.m123810e(this.errorMessage, eGDSTextAreaViewModel.errorMessage) && Intrinsics.m123810e(this.minRows, eGDSTextAreaViewModel.minRows) && Intrinsics.m123810e(this.maxRows, eGDSTextAreaViewModel.maxRows) && Intrinsics.m123810e(this.validation, eGDSTextAreaViewModel.validation) && this.isRequired == eGDSTextAreaViewModel.isRequired;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: f, reason: from getter */
    public boolean getIsEditable() {
        return this.isEditable;
    }

    public int hashCode() {
        int iHashCode = this.label.hashCode() * 31;
        String str = this.value;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode3 = (((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Boolean.hashCode(this.isEditable)) * 31) + this.errorMessage.hashCode()) * 31;
        Integer num = this.minRows;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.maxRows;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        EGDSTextAreaValidation eGDSTextAreaValidation = this.validation;
        return ((iHashCode5 + (eGDSTextAreaValidation != null ? eGDSTextAreaValidation.hashCode() : 0)) * 31) + Boolean.hashCode(this.isRequired);
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: j */
    public void mo213941j(boolean z14) {
        this.isEditable = z14;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: l */
    public void mo213943l(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.errorMessage = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: m */
    public void mo213944m(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.label = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: n */
    public void mo213945n(String str) {
        this.placeholder = str;
    }

    @Override // sb3.AbstractC68184i
    /* renamed from: p */
    public void mo213947p(String str) {
        this.value = str;
    }

    @NotNull
    /* renamed from: q */
    public final EGDSTextAreaViewModel m213977q(@NotNull String label, String value, String placeholder, boolean isEditable, @NotNull String errorMessage, Integer minRows, Integer maxRows, EGDSTextAreaValidation validation, boolean isRequired) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new EGDSTextAreaViewModel(label, value, placeholder, isEditable, errorMessage, minRows, maxRows, validation, isRequired);
    }

    /* renamed from: s, reason: from getter */
    public final Integer getMaxRows() {
        return this.maxRows;
    }

    /* renamed from: t, reason: from getter */
    public final EGDSTextAreaValidation getValidation() {
        return this.validation;
    }

    @NotNull
    public String toString() {
        return "EGDSTextAreaViewModel(label=" + this.label + ", value=" + this.value + ", placeholder=" + this.placeholder + ", isEditable=" + this.isEditable + ", errorMessage=" + this.errorMessage + ", minRows=" + this.minRows + ", maxRows=" + this.maxRows + ", validation=" + this.validation + ", isRequired=" + this.isRequired + ")";
    }

    /* renamed from: u, reason: from getter */
    public final boolean getIsRequired() {
        return this.isRequired;
    }

    /* renamed from: v */
    public final void m213981v(EGDSTextAreaValidation eGDSTextAreaValidation) {
        this.validation = eGDSTextAreaValidation;
    }

    public EGDSTextAreaViewModel(@NotNull String label, String str, String str2, boolean z14, @NotNull String errorMessage, Integer num, Integer num2, EGDSTextAreaValidation eGDSTextAreaValidation, boolean z15) {
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.label = label;
        this.value = str;
        this.placeholder = str2;
        this.isEditable = z14;
        this.errorMessage = errorMessage;
        this.minRows = num;
        this.maxRows = num2;
        this.validation = eGDSTextAreaValidation;
        this.isRequired = z15;
    }
}
