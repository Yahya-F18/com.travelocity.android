package ya3;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatButtonModifierExtension.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lya3/d;", "", "", MJExtensionShareKt.SHARE_TRIP_BUTTON_TEXT, "Lya3/e;", "seatContentType", "<init>", "(Ljava/lang/String;Lya3/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lya3/e;", "()Lya3/e;", "core_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: ya3.d, reason: from toString */
/* loaded from: classes7.dex */
public final /* data */ class SeatContent {

    /* renamed from: c */
    public static final int f350628c = 0;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String buttonText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC85177e seatContentType;

    public SeatContent(String str, @NotNull EnumC85177e seatContentType) {
        Intrinsics.checkNotNullParameter(seatContentType, "seatContentType");
        this.buttonText = str;
        this.seatContentType = seatContentType;
    }

    /* renamed from: a, reason: from getter */
    public final String getButtonText() {
        return this.buttonText;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC85177e getSeatContentType() {
        return this.seatContentType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SeatContent)) {
            return false;
        }
        SeatContent seatContent = (SeatContent) other;
        return Intrinsics.m123810e(this.buttonText, seatContent.buttonText) && this.seatContentType == seatContent.seatContentType;
    }

    public int hashCode() {
        String str = this.buttonText;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.seatContentType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SeatContent(buttonText=" + this.buttonText + ", seatContentType=" + this.seatContentType + ")";
    }
}
