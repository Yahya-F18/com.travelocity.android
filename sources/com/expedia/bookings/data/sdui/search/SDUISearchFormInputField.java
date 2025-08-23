package com.expedia.bookings.data.sdui.search;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUISearchFormAction;
import com.expedia.bookings.data.sdui.element.SDUIInputField;
import com.expedia.bookings.data.sdui.form.SDUIValidation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUISearchFormElement.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003Bc\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\t\u0010!\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000f\u0010)\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0003Jw\u0010*\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\u000e\b\u0002\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010HÆ\u0001J\u0013\u0010+\u001a\u00020,2\b\u0010-\u001a\u0004\u0018\u00010.HÖ\u0003J\t\u0010/\u001a\u000200HÖ\u0001J\t\u00101\u001a\u00020\u0005HÖ\u0001R\u0014\u0010\u0004\u001a\u00020\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0015R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\n\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0015R\u0016\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0015R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 ¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/search/SDUISearchFormInputField;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormElement;", "Lcom/expedia/bookings/data/sdui/element/SDUIInputField;", "Lcom/expedia/bookings/data/sdui/search/SDUISearchFormActionable;", "id", "", PillElement.JSON_PROPERTY_LABEL, "placeholder", "leftIcon", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "rightIcon", "errorMessage", "instructions", "action", "Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "validations", "", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "getLabel", "getPlaceholder", "getLeftIcon", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getRightIcon", "getErrorMessage", "getInstructions", "getAction", "()Lcom/expedia/bookings/data/sdui/SDUISearchFormAction;", "getValidations", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class SDUISearchFormInputField extends SDUISearchFormElement implements SDUIInputField, SDUISearchFormActionable {
    private final SDUISearchFormAction action;
    private final String errorMessage;

    @NotNull
    private final String id;
    private final String instructions;
    private final String label;
    private final SDUIIcon leftIcon;
    private final String placeholder;
    private final SDUIIcon rightIcon;

    @NotNull
    private final List<SDUIValidation> validations;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public SDUISearchFormInputField(@NotNull String id4, String str, String str2, SDUIIcon sDUIIcon, SDUIIcon sDUIIcon2, String str3, String str4, SDUISearchFormAction sDUISearchFormAction, @NotNull List<? extends SDUIValidation> validations) {
        super(null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(validations, "validations");
        this.id = id4;
        this.label = str;
        this.placeholder = str2;
        this.leftIcon = sDUIIcon;
        this.rightIcon = sDUIIcon2;
        this.errorMessage = str3;
        this.instructions = str4;
        this.action = sDUISearchFormAction;
        this.validations = validations;
    }

    public static /* synthetic */ SDUISearchFormInputField copy$default(SDUISearchFormInputField sDUISearchFormInputField, String str, String str2, String str3, SDUIIcon sDUIIcon, SDUIIcon sDUIIcon2, String str4, String str5, SDUISearchFormAction sDUISearchFormAction, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUISearchFormInputField.id;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUISearchFormInputField.label;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUISearchFormInputField.placeholder;
        }
        if ((i14 & 8) != 0) {
            sDUIIcon = sDUISearchFormInputField.leftIcon;
        }
        if ((i14 & 16) != 0) {
            sDUIIcon2 = sDUISearchFormInputField.rightIcon;
        }
        if ((i14 & 32) != 0) {
            str4 = sDUISearchFormInputField.errorMessage;
        }
        if ((i14 & 64) != 0) {
            str5 = sDUISearchFormInputField.instructions;
        }
        if ((i14 & 128) != 0) {
            sDUISearchFormAction = sDUISearchFormInputField.action;
        }
        if ((i14 & 256) != 0) {
            list = sDUISearchFormInputField.validations;
        }
        SDUISearchFormAction sDUISearchFormAction2 = sDUISearchFormAction;
        List list2 = list;
        String str6 = str4;
        String str7 = str5;
        SDUIIcon sDUIIcon3 = sDUIIcon2;
        String str8 = str3;
        return sDUISearchFormInputField.copy(str, str2, str8, sDUIIcon, sDUIIcon3, str6, str7, sDUISearchFormAction2, list2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUIIcon getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: component6, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component7, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* renamed from: component8, reason: from getter */
    public final SDUISearchFormAction getAction() {
        return this.action;
    }

    @NotNull
    public final List<SDUIValidation> component9() {
        return this.validations;
    }

    @NotNull
    public final SDUISearchFormInputField copy(@NotNull String id4, String label, String placeholder, SDUIIcon leftIcon, SDUIIcon rightIcon, String errorMessage, String instructions, SDUISearchFormAction action, @NotNull List<? extends SDUIValidation> validations) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(validations, "validations");
        return new SDUISearchFormInputField(id4, label, placeholder, leftIcon, rightIcon, errorMessage, instructions, action, validations);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUISearchFormInputField)) {
            return false;
        }
        SDUISearchFormInputField sDUISearchFormInputField = (SDUISearchFormInputField) other;
        return Intrinsics.m123810e(this.id, sDUISearchFormInputField.id) && Intrinsics.m123810e(this.label, sDUISearchFormInputField.label) && Intrinsics.m123810e(this.placeholder, sDUISearchFormInputField.placeholder) && Intrinsics.m123810e(this.leftIcon, sDUISearchFormInputField.leftIcon) && Intrinsics.m123810e(this.rightIcon, sDUISearchFormInputField.rightIcon) && Intrinsics.m123810e(this.errorMessage, sDUISearchFormInputField.errorMessage) && Intrinsics.m123810e(this.instructions, sDUISearchFormInputField.instructions) && Intrinsics.m123810e(this.action, sDUISearchFormInputField.action) && Intrinsics.m123810e(this.validations, sDUISearchFormInputField.validations);
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchFormActionable
    public SDUISearchFormAction getAction() {
        return this.action;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public String getErrorMessage() {
        return this.errorMessage;
    }

    @Override // com.expedia.bookings.data.sdui.search.SDUISearchFormElement
    @NotNull
    public String getId() {
        return this.id;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public String getInstructions() {
        return this.instructions;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public String getLabel() {
        return this.label;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public SDUIIcon getLeftIcon() {
        return this.leftIcon;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public String getPlaceholder() {
        return this.placeholder;
    }

    @Override // com.expedia.bookings.data.sdui.element.SDUIInputField
    public SDUIIcon getRightIcon() {
        return this.rightIcon;
    }

    @NotNull
    public final List<SDUIValidation> getValidations() {
        return this.validations;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        String str = this.label;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.placeholder;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUIIcon sDUIIcon = this.leftIcon;
        int iHashCode4 = (iHashCode3 + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        SDUIIcon sDUIIcon2 = this.rightIcon;
        int iHashCode5 = (iHashCode4 + (sDUIIcon2 == null ? 0 : sDUIIcon2.hashCode())) * 31;
        String str3 = this.errorMessage;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.instructions;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        SDUISearchFormAction sDUISearchFormAction = this.action;
        return ((iHashCode7 + (sDUISearchFormAction != null ? sDUISearchFormAction.hashCode() : 0)) * 31) + this.validations.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUISearchFormInputField(id=" + this.id + ", label=" + this.label + ", placeholder=" + this.placeholder + ", leftIcon=" + this.leftIcon + ", rightIcon=" + this.rightIcon + ", errorMessage=" + this.errorMessage + ", instructions=" + this.instructions + ", action=" + this.action + ", validations=" + this.validations + ")";
    }
}
