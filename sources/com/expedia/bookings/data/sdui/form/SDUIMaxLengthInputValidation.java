package com.expedia.bookings.data.sdui.form;

import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66281s2;

/* compiled from: SDUIValidation.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 &2\u00020\u0001:\u0002'&B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B-\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J$\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0016J\u0010\u0010\u001c\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u0018J\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\"\u001a\u0004\b#\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010$\u001a\u0004\b%\u0010\u0018¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation;", "Lcom/expedia/bookings/data/sdui/form/SDUIValidation;", "", "errorMessage", "", "maxLength", "<init>", "(Ljava/lang/String;I)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;ILrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()I", "copy", "(Ljava/lang/String;I)Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getErrorMessage", "I", "getMaxLength", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIMaxLengthInputValidation extends SDUIValidation {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final String errorMessage;
    private final int maxLength;

    /* compiled from: SDUIValidation.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/form/SDUIMaxLengthInputValidation;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIMaxLengthInputValidation> serializer() {
            return SDUIMaxLengthInputValidation$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUIMaxLengthInputValidation(int i14, String str, int i15, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUIMaxLengthInputValidation$$serializer.INSTANCE.getDescriptor());
        }
        this.errorMessage = str;
        this.maxLength = i15;
    }

    public static /* synthetic */ SDUIMaxLengthInputValidation copy$default(SDUIMaxLengthInputValidation sDUIMaxLengthInputValidation, String str, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = sDUIMaxLengthInputValidation.errorMessage;
        }
        if ((i15 & 2) != 0) {
            i14 = sDUIMaxLengthInputValidation.maxLength;
        }
        return sDUIMaxLengthInputValidation.copy(str, i14);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIMaxLengthInputValidation self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUIValidation.write$Self(self, output, serialDesc);
        output.mo196984w(serialDesc, 0, self.getErrorMessage());
        output.mo196971j(serialDesc, 1, self.maxLength);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    /* renamed from: component2, reason: from getter */
    public final int getMaxLength() {
        return this.maxLength;
    }

    @NotNull
    public final SDUIMaxLengthInputValidation copy(@NotNull String errorMessage, int maxLength) {
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        return new SDUIMaxLengthInputValidation(errorMessage, maxLength);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIMaxLengthInputValidation)) {
            return false;
        }
        SDUIMaxLengthInputValidation sDUIMaxLengthInputValidation = (SDUIMaxLengthInputValidation) other;
        return Intrinsics.m123810e(this.errorMessage, sDUIMaxLengthInputValidation.errorMessage) && this.maxLength == sDUIMaxLengthInputValidation.maxLength;
    }

    @Override // com.expedia.bookings.data.sdui.form.SDUIValidation
    @NotNull
    public String getErrorMessage() {
        return this.errorMessage;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public int hashCode() {
        return (this.errorMessage.hashCode() * 31) + Integer.hashCode(this.maxLength);
    }

    @NotNull
    public String toString() {
        return "SDUIMaxLengthInputValidation(errorMessage=" + this.errorMessage + ", maxLength=" + this.maxLength + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUIMaxLengthInputValidation(@NotNull String errorMessage, int i14) {
        super(null);
        Intrinsics.checkNotNullParameter(errorMessage, "errorMessage");
        this.errorMessage = errorMessage;
        this.maxLength = i14;
    }
}
