package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC47236cr;
import md0.EnumC48067gs;
import md0.EnumC50544sr;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingStrategyType.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R \u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u0012\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lre/yd;", "Lma/m0;", "Lmd0/cr;", CancelUrlParams.flow, "Lmd0/gs;", "path", "Lmd0/sr;", CancelUrlParams.intent, "<init>", "(Lmd0/cr;Lmd0/gs;Lmd0/sr;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/cr;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmd0/cr;", "e", "Lmd0/gs;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/gs;", "getPath$annotations", "()V", PhoneLaunchActivity.TAG, "Lmd0/sr;", "b", "()Lmd0/sr;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.yd, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingStrategyType implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC47236cr flow;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC48067gs path;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final EnumC50544sr intent;

    public BookingServicingStrategyType(@NotNull EnumC47236cr flow, @NotNull EnumC48067gs path, EnumC50544sr enumC50544sr) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(path, "path");
        this.flow = flow;
        this.path = path;
        this.intent = enumC50544sr;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC47236cr getFlow() {
        return this.flow;
    }

    /* renamed from: b, reason: from getter */
    public final EnumC50544sr getIntent() {
        return this.intent;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EnumC48067gs getPath() {
        return this.path;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingStrategyType)) {
            return false;
        }
        BookingServicingStrategyType bookingServicingStrategyType = (BookingServicingStrategyType) other;
        return this.flow == bookingServicingStrategyType.flow && this.path == bookingServicingStrategyType.path && this.intent == bookingServicingStrategyType.intent;
    }

    public int hashCode() {
        int iHashCode = ((this.flow.hashCode() * 31) + this.path.hashCode()) * 31;
        EnumC50544sr enumC50544sr = this.intent;
        return iHashCode + (enumC50544sr == null ? 0 : enumC50544sr.hashCode());
    }

    @NotNull
    public String toString() {
        return "BookingServicingStrategyType(flow=" + this.flow + ", path=" + this.path + ", intent=" + this.intent + ")";
    }
}
