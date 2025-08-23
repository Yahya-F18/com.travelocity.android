package md0;

import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingStrategyInput.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR(\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u0019\u0012\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001b\u0010\u001a¨\u0006\u001e"}, m122960d2 = {"Lmd0/nt;", "", "Lmd0/cr;", CancelUrlParams.flow, "Lma/w0;", "Lmd0/sr;", CancelUrlParams.intent, "Lmd0/gs;", "path", "<init>", "(Lmd0/cr;Lma/w0;Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/cr;", "()Lmd0/cr;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getPath$annotations", "()V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.nt, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class BookingServicingStrategyInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EnumC47236cr flow;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC50544sr> intent;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<EnumC48067gs> path;

    /* JADX WARN: Multi-variable type inference failed */
    public BookingServicingStrategyInput(@NotNull EnumC47236cr flow, @NotNull AbstractC46506w0<? extends EnumC50544sr> intent, @NotNull AbstractC46506w0<? extends EnumC48067gs> path) {
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(intent, "intent");
        Intrinsics.checkNotNullParameter(path, "path");
        this.flow = flow;
        this.intent = intent;
        this.path = path;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final EnumC47236cr getFlow() {
        return this.flow;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<EnumC50544sr> m154661b() {
        return this.intent;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<EnumC48067gs> m154662c() {
        return this.path;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingStrategyInput)) {
            return false;
        }
        BookingServicingStrategyInput bookingServicingStrategyInput = (BookingServicingStrategyInput) other;
        return this.flow == bookingServicingStrategyInput.flow && Intrinsics.m123810e(this.intent, bookingServicingStrategyInput.intent) && Intrinsics.m123810e(this.path, bookingServicingStrategyInput.path);
    }

    public int hashCode() {
        return (((this.flow.hashCode() * 31) + this.intent.hashCode()) * 31) + this.path.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingStrategyInput(flow=" + this.flow + ", intent=" + this.intent + ", path=" + this.path + ")";
    }

    public /* synthetic */ BookingServicingStrategyInput(EnumC47236cr enumC47236cr, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(enumC47236cr, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
