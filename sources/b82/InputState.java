package b82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputTextProvider.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ@\u0010\n\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00042\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0014\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0014\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u001a\u0010\r¨\u0006\u001c"}, m122960d2 = {"Lb82/y;", "", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "textInputEnabledState", "textValue", "errorCodeState", "<init>", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;)Lb82/y;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ljava/lang/Boolean;", "e", "()Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.y, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class InputState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final Boolean textInputEnabledState;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final String textValue;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorCodeState;

    public InputState() {
        this(null, null, null, null, 15, null);
    }

    /* renamed from: b */
    public static /* synthetic */ InputState m27444b(InputState inputState, String str, Boolean bool, String str2, String str3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = inputState.identifier;
        }
        if ((i14 & 2) != 0) {
            bool = inputState.textInputEnabledState;
        }
        if ((i14 & 4) != 0) {
            str2 = inputState.textValue;
        }
        if ((i14 & 8) != 0) {
            str3 = inputState.errorCodeState;
        }
        return inputState.m27445a(str, bool, str2, str3);
    }

    @NotNull
    /* renamed from: a */
    public final InputState m27445a(String identifier, Boolean textInputEnabledState, String textValue, String errorCodeState) {
        return new InputState(identifier, textInputEnabledState, textValue, errorCodeState);
    }

    /* renamed from: c, reason: from getter */
    public final String getErrorCodeState() {
        return this.errorCodeState;
    }

    /* renamed from: d, reason: from getter */
    public final String getIdentifier() {
        return this.identifier;
    }

    /* renamed from: e, reason: from getter */
    public final Boolean getTextInputEnabledState() {
        return this.textInputEnabledState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InputState)) {
            return false;
        }
        InputState inputState = (InputState) other;
        return Intrinsics.m123810e(this.identifier, inputState.identifier) && Intrinsics.m123810e(this.textInputEnabledState, inputState.textInputEnabledState) && Intrinsics.m123810e(this.textValue, inputState.textValue) && Intrinsics.m123810e(this.errorCodeState, inputState.errorCodeState);
    }

    /* renamed from: f, reason: from getter */
    public final String getTextValue() {
        return this.textValue;
    }

    public int hashCode() {
        String str = this.identifier;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.textInputEnabledState;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.textValue;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorCodeState;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "InputState(identifier=" + this.identifier + ", textInputEnabledState=" + this.textInputEnabledState + ", textValue=" + this.textValue + ", errorCodeState=" + this.errorCodeState + ")";
    }

    public InputState(String str, Boolean bool, String str2, String str3) {
        this.identifier = str;
        this.textInputEnabledState = bool;
        this.textValue = str2;
        this.errorCodeState = str3;
    }

    public /* synthetic */ InputState(String str, Boolean bool, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : bool, (i14 & 4) != 0 ? "" : str2, (i14 & 8) != 0 ? null : str3);
    }
}
