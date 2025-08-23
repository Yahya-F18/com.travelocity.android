package l62;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsSplitTicketMessaging.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0014\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Ll62/i;", "", "Lge/g4;", "heading", "Lge/n7;", "spannableText", "Ll62/l1;", "actionContent", "<init>", "(Lge/g4;Lge/n7;Ll62/l1;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lge/g4;", "b", "()Lge/g4;", "Lge/n7;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lge/n7;", "Ll62/l1;", "()Ll62/l1;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l62.i, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsSplitTicketMessageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsHeading heading;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsSpannableText spannableText;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SheetContent actionContent;

    public FlightsSplitTicketMessageData(@NotNull EgdsHeading heading, @NotNull EgdsSpannableText spannableText, @NotNull SheetContent actionContent) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(spannableText, "spannableText");
        Intrinsics.checkNotNullParameter(actionContent, "actionContent");
        this.heading = heading;
        this.spannableText = spannableText;
        this.actionContent = actionContent;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final SheetContent getActionContent() {
        return this.actionContent;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsHeading getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final EgdsSpannableText getSpannableText() {
        return this.spannableText;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsSplitTicketMessageData)) {
            return false;
        }
        FlightsSplitTicketMessageData flightsSplitTicketMessageData = (FlightsSplitTicketMessageData) other;
        return Intrinsics.m123810e(this.heading, flightsSplitTicketMessageData.heading) && Intrinsics.m123810e(this.spannableText, flightsSplitTicketMessageData.spannableText) && Intrinsics.m123810e(this.actionContent, flightsSplitTicketMessageData.actionContent);
    }

    public int hashCode() {
        return (((this.heading.hashCode() * 31) + this.spannableText.hashCode()) * 31) + this.actionContent.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsSplitTicketMessageData(heading=" + this.heading + ", spannableText=" + this.spannableText + ", actionContent=" + this.actionContent + ")";
    }
}
