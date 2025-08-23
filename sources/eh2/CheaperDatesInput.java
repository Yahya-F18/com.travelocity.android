package eh2;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheaperDatesInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 \u001d2\u00020\u0001:\u0001\u0014B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001a\u0010\rR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u000f¨\u0006\u001e"}, m122960d2 = {"Leh2/a;", "", "", "leadPrice", "", "minLabel", "maxLabel", "pinLabel", "", "pinPos", "<init>", "(DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "D", "()D", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "I", PhoneLaunchActivity.TAG, "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: eh2.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class CheaperDatesInput {

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final double leadPrice;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String minLabel;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String maxLabel;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pinLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final int pinPos;

    /* compiled from: CheaperDatesInput.kt */
    @Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Leh2/a$a;", "", "<init>", "()V", "", "Lsy/k8$g;", "tnlFields", "Leh2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;)Leh2/a;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eh2.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:14:0x002f  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
        /* JADX WARN: Removed duplicated region for block: B:38:0x008d  */
        /* JADX WARN: Removed duplicated region for block: B:50:0x00bb  */
        /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final eh2.CheaperDatesInput m73465a(java.util.List<sy.LodgingPriceInsight.TnlField> r9) {
            /*
                Method dump skipped, instructions count: 258
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: eh2.CheaperDatesInput.Companion.m73465a(java.util.List):eh2.a");
        }

        public Companion() {
        }
    }

    public CheaperDatesInput(double d14, @NotNull String minLabel, @NotNull String maxLabel, @NotNull String pinLabel, int i14) {
        Intrinsics.checkNotNullParameter(minLabel, "minLabel");
        Intrinsics.checkNotNullParameter(maxLabel, "maxLabel");
        Intrinsics.checkNotNullParameter(pinLabel, "pinLabel");
        this.leadPrice = d14;
        this.minLabel = minLabel;
        this.maxLabel = maxLabel;
        this.pinLabel = pinLabel;
        this.pinPos = i14;
    }

    /* renamed from: a, reason: from getter */
    public final double getLeadPrice() {
        return this.leadPrice;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMaxLabel() {
        return this.maxLabel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMinLabel() {
        return this.minLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPinLabel() {
        return this.pinLabel;
    }

    /* renamed from: e, reason: from getter */
    public final int getPinPos() {
        return this.pinPos;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheaperDatesInput)) {
            return false;
        }
        CheaperDatesInput cheaperDatesInput = (CheaperDatesInput) other;
        return Double.compare(this.leadPrice, cheaperDatesInput.leadPrice) == 0 && Intrinsics.m123810e(this.minLabel, cheaperDatesInput.minLabel) && Intrinsics.m123810e(this.maxLabel, cheaperDatesInput.maxLabel) && Intrinsics.m123810e(this.pinLabel, cheaperDatesInput.pinLabel) && this.pinPos == cheaperDatesInput.pinPos;
    }

    public int hashCode() {
        return (((((((Double.hashCode(this.leadPrice) * 31) + this.minLabel.hashCode()) * 31) + this.maxLabel.hashCode()) * 31) + this.pinLabel.hashCode()) * 31) + Integer.hashCode(this.pinPos);
    }

    @NotNull
    public String toString() {
        return "CheaperDatesInput(leadPrice=" + this.leadPrice + ", minLabel=" + this.minLabel + ", maxLabel=" + this.maxLabel + ", pinLabel=" + this.pinLabel + ", pinPos=" + this.pinPos + ")";
    }
}
