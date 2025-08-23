package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.form.SDUIValidation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsValidatedInput.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\u0000\n\u0002\b\u0015\b\u0087\b\u0018\u0000 I2\u00020\u0001:\u0002JIBm\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0012\u0010\u0013B\u0083\u0001\b\u0010\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0012\u0010\u0018J'\u0010!\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001d\u001a\u00020\u001cH\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b$\u0010#J\u0012\u0010%\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b%\u0010#J\u0012\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b&\u0010'J\u0012\u0010(\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b(\u0010#J\u0010\u0010)\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b)\u0010*J\u0012\u0010+\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b+\u0010'J\u0012\u0010,\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b,\u0010-J\u0018\u0010.\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b.\u0010/J\u0012\u00100\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b0\u0010#J\u008a\u0001\u00101\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b1\u00102J\u0010\u00103\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b3\u0010#J\u0010\u00104\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b4\u00105J\u001a\u00108\u001a\u00020\t2\b\u00107\u001a\u0004\u0018\u000106HÖ\u0003¢\u0006\u0004\b8\u00109R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010:\u001a\u0004\b;\u0010#R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010:\u001a\u0004\b<\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010:\u001a\u0004\b=\u0010#R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010>\u001a\u0004\b?\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010:\u001a\u0004\b@\u0010#R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010A\u001a\u0004\bB\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010>\u001a\u0004\bC\u0010'R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u0010D\u001a\u0004\bE\u0010-R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006¢\u0006\f\n\u0004\b\u0010\u0010F\u001a\u0004\bG\u0010/R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010:\u001a\u0004\bH\u0010#¨\u0006K"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "", "egdsElementId", "instructions", PillElement.JSON_PROPERTY_LABEL, "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "leftIcon", "placeholder", "", "required", "rightIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;", "inputType", "", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "validations", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;Ljava/util/List;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component5", "component6", "()Z", "component7", "component8", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;", "component9", "()Ljava/util/List;", "component10", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getEgdsElementId", "getInstructions", "getLabel", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getLeftIcon", "getPlaceholder", "Z", "getRequired", "getRightIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsInputType;", "getInputType", "Ljava/util/List;", "getValidations", "getValue", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsValidatedInput implements SDUITripsComposableElement {

    @NotNull
    private final String egdsElementId;
    private final SDUITripsInputType inputType;
    private final String instructions;
    private final String label;
    private final SDUIIcon leftIcon;
    private final String placeholder;
    private final boolean required;
    private final SDUIIcon rightIcon;
    private final List<SDUIValidation> validations;
    private final String value;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, null, null, null, null, SDUITripsInputType.INSTANCE.serializer(), new C66213f(SDUIValidation.INSTANCE.serializer()), null};

    /* compiled from: SDUITripsValidatedInput.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsValidatedInput;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsValidatedInput> serializer() {
            return SDUITripsValidatedInput$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsValidatedInput(int i14, String str, String str2, String str3, SDUIIcon sDUIIcon, String str4, boolean z14, SDUIIcon sDUIIcon2, SDUITripsInputType sDUITripsInputType, List list, String str5, C66281s2 c66281s2) {
        if (1023 != (i14 & 1023)) {
            C66206d2.m207664a(i14, 1023, SDUITripsValidatedInput$$serializer.INSTANCE.getDescriptor());
        }
        this.egdsElementId = str;
        this.instructions = str2;
        this.label = str3;
        this.leftIcon = sDUIIcon;
        this.placeholder = str4;
        this.required = z14;
        this.rightIcon = sDUIIcon2;
        this.inputType = sDUITripsInputType;
        this.validations = list;
        this.value = str5;
    }

    public static /* synthetic */ SDUITripsValidatedInput copy$default(SDUITripsValidatedInput sDUITripsValidatedInput, String str, String str2, String str3, SDUIIcon sDUIIcon, String str4, boolean z14, SDUIIcon sDUIIcon2, SDUITripsInputType sDUITripsInputType, List list, String str5, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsValidatedInput.egdsElementId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsValidatedInput.instructions;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUITripsValidatedInput.label;
        }
        if ((i14 & 8) != 0) {
            sDUIIcon = sDUITripsValidatedInput.leftIcon;
        }
        if ((i14 & 16) != 0) {
            str4 = sDUITripsValidatedInput.placeholder;
        }
        if ((i14 & 32) != 0) {
            z14 = sDUITripsValidatedInput.required;
        }
        if ((i14 & 64) != 0) {
            sDUIIcon2 = sDUITripsValidatedInput.rightIcon;
        }
        if ((i14 & 128) != 0) {
            sDUITripsInputType = sDUITripsValidatedInput.inputType;
        }
        if ((i14 & 256) != 0) {
            list = sDUITripsValidatedInput.validations;
        }
        if ((i14 & 512) != 0) {
            str5 = sDUITripsValidatedInput.value;
        }
        List list2 = list;
        String str6 = str5;
        SDUIIcon sDUIIcon3 = sDUIIcon2;
        SDUITripsInputType sDUITripsInputType2 = sDUITripsInputType;
        String str7 = str4;
        boolean z15 = z14;
        return sDUITripsValidatedInput.copy(str, str2, str3, sDUIIcon, str7, z15, sDUIIcon3, sDUITripsInputType2, list2, str6);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsValidatedInput self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.egdsElementId);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 1, c66302x2, self.instructions);
        output.mo196987z(serialDesc, 2, c66302x2, self.label);
        SDUIIcon$$serializer sDUIIcon$$serializer = SDUIIcon$$serializer.INSTANCE;
        output.mo196987z(serialDesc, 3, sDUIIcon$$serializer, self.leftIcon);
        output.mo196987z(serialDesc, 4, c66302x2, self.placeholder);
        output.mo196970i(serialDesc, 5, self.required);
        output.mo196987z(serialDesc, 6, sDUIIcon$$serializer, self.rightIcon);
        output.mo196987z(serialDesc, 7, interfaceC56343dArr[7], self.inputType);
        output.mo196987z(serialDesc, 8, interfaceC56343dArr[8], self.validations);
        output.mo196987z(serialDesc, 9, c66302x2, self.value);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: component10, reason: from getter */
    public final String getValue() {
        return this.value;
    }

    /* renamed from: component2, reason: from getter */
    public final String getInstructions() {
        return this.instructions;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIIcon getLeftIcon() {
        return this.leftIcon;
    }

    /* renamed from: component5, reason: from getter */
    public final String getPlaceholder() {
        return this.placeholder;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getRequired() {
        return this.required;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUIIcon getRightIcon() {
        return this.rightIcon;
    }

    /* renamed from: component8, reason: from getter */
    public final SDUITripsInputType getInputType() {
        return this.inputType;
    }

    public final List<SDUIValidation> component9() {
        return this.validations;
    }

    @NotNull
    public final SDUITripsValidatedInput copy(@NotNull String egdsElementId, String instructions, String label, SDUIIcon leftIcon, String placeholder, boolean required, SDUIIcon rightIcon, SDUITripsInputType inputType, List<? extends SDUIValidation> validations, String value) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        return new SDUITripsValidatedInput(egdsElementId, instructions, label, leftIcon, placeholder, required, rightIcon, inputType, validations, value);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsValidatedInput)) {
            return false;
        }
        SDUITripsValidatedInput sDUITripsValidatedInput = (SDUITripsValidatedInput) other;
        return Intrinsics.m123810e(this.egdsElementId, sDUITripsValidatedInput.egdsElementId) && Intrinsics.m123810e(this.instructions, sDUITripsValidatedInput.instructions) && Intrinsics.m123810e(this.label, sDUITripsValidatedInput.label) && Intrinsics.m123810e(this.leftIcon, sDUITripsValidatedInput.leftIcon) && Intrinsics.m123810e(this.placeholder, sDUITripsValidatedInput.placeholder) && this.required == sDUITripsValidatedInput.required && Intrinsics.m123810e(this.rightIcon, sDUITripsValidatedInput.rightIcon) && this.inputType == sDUITripsValidatedInput.inputType && Intrinsics.m123810e(this.validations, sDUITripsValidatedInput.validations) && Intrinsics.m123810e(this.value, sDUITripsValidatedInput.value);
    }

    @NotNull
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    public final SDUITripsInputType getInputType() {
        return this.inputType;
    }

    public final String getInstructions() {
        return this.instructions;
    }

    public final String getLabel() {
        return this.label;
    }

    public final SDUIIcon getLeftIcon() {
        return this.leftIcon;
    }

    public final String getPlaceholder() {
        return this.placeholder;
    }

    public final boolean getRequired() {
        return this.required;
    }

    public final SDUIIcon getRightIcon() {
        return this.rightIcon;
    }

    public final List<SDUIValidation> getValidations() {
        return this.validations;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int iHashCode = this.egdsElementId.hashCode() * 31;
        String str = this.instructions;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.label;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUIIcon sDUIIcon = this.leftIcon;
        int iHashCode4 = (iHashCode3 + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        String str3 = this.placeholder;
        int iHashCode5 = (((iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31) + Boolean.hashCode(this.required)) * 31;
        SDUIIcon sDUIIcon2 = this.rightIcon;
        int iHashCode6 = (iHashCode5 + (sDUIIcon2 == null ? 0 : sDUIIcon2.hashCode())) * 31;
        SDUITripsInputType sDUITripsInputType = this.inputType;
        int iHashCode7 = (iHashCode6 + (sDUITripsInputType == null ? 0 : sDUITripsInputType.hashCode())) * 31;
        List<SDUIValidation> list = this.validations;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.value;
        return iHashCode8 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsValidatedInput(egdsElementId=" + this.egdsElementId + ", instructions=" + this.instructions + ", label=" + this.label + ", leftIcon=" + this.leftIcon + ", placeholder=" + this.placeholder + ", required=" + this.required + ", rightIcon=" + this.rightIcon + ", inputType=" + this.inputType + ", validations=" + this.validations + ", value=" + this.value + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUITripsValidatedInput(@NotNull String egdsElementId, String str, String str2, SDUIIcon sDUIIcon, String str3, boolean z14, SDUIIcon sDUIIcon2, SDUITripsInputType sDUITripsInputType, List<? extends SDUIValidation> list, String str4) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        this.egdsElementId = egdsElementId;
        this.instructions = str;
        this.label = str2;
        this.leftIcon = sDUIIcon;
        this.placeholder = str3;
        this.required = z14;
        this.rightIcon = sDUIIcon2;
        this.inputType = sDUITripsInputType;
        this.validations = list;
        this.value = str4;
    }
}
