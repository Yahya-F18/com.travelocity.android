package sb3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTextAreaViewModel.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0013\u0010\u0016\"\u0004\b\u001a\u0010\u0018R$\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u001a\u0004\b\u001c\u0010\f\"\u0004\b\u001d\u0010\u001eR$\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001b\u001a\u0004\b\u0019\u0010\f\"\u0004\b\u001f\u0010\u001eR$\u0010\b\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b \u0010\f\"\u0004\b!\u0010\u001e¨\u0006\""}, m122960d2 = {"Lsb3/n;", "", "", "minChars", "maxChars", "", "minCharsErrorMessage", "maxCharsErrorMessage", "rightCounterMessage", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/Integer;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Integer;", "h", "(Ljava/lang/Integer;)V", "b", PhoneLaunchActivity.TAG, "Ljava/lang/String;", "d", "i", "(Ljava/lang/String;)V", "g", "e", "setRightCounterMessage", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: sb3.n, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class EGDSTextAreaValidation {

    /* renamed from: f */
    public static final int f272800f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public Integer minChars;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public Integer maxChars;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public String minCharsErrorMessage;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public String maxCharsErrorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public String rightCounterMessage;

    public EGDSTextAreaValidation() {
        this(null, null, null, null, null, 31, null);
    }

    /* renamed from: a, reason: from getter */
    public final Integer getMaxChars() {
        return this.maxChars;
    }

    /* renamed from: b, reason: from getter */
    public final String getMaxCharsErrorMessage() {
        return this.maxCharsErrorMessage;
    }

    /* renamed from: c, reason: from getter */
    public final Integer getMinChars() {
        return this.minChars;
    }

    /* renamed from: d, reason: from getter */
    public final String getMinCharsErrorMessage() {
        return this.minCharsErrorMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getRightCounterMessage() {
        return this.rightCounterMessage;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTextAreaValidation)) {
            return false;
        }
        EGDSTextAreaValidation eGDSTextAreaValidation = (EGDSTextAreaValidation) other;
        return Intrinsics.m123810e(this.minChars, eGDSTextAreaValidation.minChars) && Intrinsics.m123810e(this.maxChars, eGDSTextAreaValidation.maxChars) && Intrinsics.m123810e(this.minCharsErrorMessage, eGDSTextAreaValidation.minCharsErrorMessage) && Intrinsics.m123810e(this.maxCharsErrorMessage, eGDSTextAreaValidation.maxCharsErrorMessage) && Intrinsics.m123810e(this.rightCounterMessage, eGDSTextAreaValidation.rightCounterMessage);
    }

    /* renamed from: f */
    public final void m213972f(Integer num) {
        this.maxChars = num;
    }

    /* renamed from: g */
    public final void m213973g(String str) {
        this.maxCharsErrorMessage = str;
    }

    /* renamed from: h */
    public final void m213974h(Integer num) {
        this.minChars = num;
    }

    public int hashCode() {
        Integer num = this.minChars;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.maxChars;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.minCharsErrorMessage;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.maxCharsErrorMessage;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.rightCounterMessage;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    /* renamed from: i */
    public final void m213975i(String str) {
        this.minCharsErrorMessage = str;
    }

    @NotNull
    public String toString() {
        return "EGDSTextAreaValidation(minChars=" + this.minChars + ", maxChars=" + this.maxChars + ", minCharsErrorMessage=" + this.minCharsErrorMessage + ", maxCharsErrorMessage=" + this.maxCharsErrorMessage + ", rightCounterMessage=" + this.rightCounterMessage + ")";
    }

    public EGDSTextAreaValidation(Integer num, Integer num2, String str, String str2, String str3) {
        this.minChars = num;
        this.maxChars = num2;
        this.minCharsErrorMessage = str;
        this.maxCharsErrorMessage = str2;
        this.rightCounterMessage = str3;
    }

    public /* synthetic */ EGDSTextAreaValidation(Integer num, Integer num2, String str, String str2, String str3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : num, (i14 & 2) != 0 ? null : num2, (i14 & 4) != 0 ? null : str, (i14 & 8) != 0 ? null : str2, (i14 & 16) != 0 ? null : str3);
    }
}
