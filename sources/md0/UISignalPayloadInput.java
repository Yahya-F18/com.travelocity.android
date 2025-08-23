package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalPayloadInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\f\u0010\u0004R%\u0010\u0015\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00100\u000f8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0017\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\r\u001a\u0004\b\u0016\u0010\u0004¨\u0006\u0018"}, m122960d2 = {"Lmd0/er4;", "", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "publisherModule", "Lma/w0;", "", "Lmd0/cr4;", "b", "Lma/w0;", "()Lma/w0;", "signalDetails", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "signalUrn", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.er4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UISignalPayloadInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String publisherModule;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UISignalDetailsInput>> signalDetails;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalUrn;

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPublisherModule() {
        return this.publisherModule;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<UISignalDetailsInput>> m149565b() {
        return this.signalDetails;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getSignalUrn() {
        return this.signalUrn;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UISignalPayloadInput)) {
            return false;
        }
        UISignalPayloadInput uISignalPayloadInput = (UISignalPayloadInput) other;
        return Intrinsics.m123810e(this.publisherModule, uISignalPayloadInput.publisherModule) && Intrinsics.m123810e(this.signalDetails, uISignalPayloadInput.signalDetails) && Intrinsics.m123810e(this.signalUrn, uISignalPayloadInput.signalUrn);
    }

    public int hashCode() {
        return (((this.publisherModule.hashCode() * 31) + this.signalDetails.hashCode()) * 31) + this.signalUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalPayloadInput(publisherModule=" + this.publisherModule + ", signalDetails=" + this.signalDetails + ", signalUrn=" + this.signalUrn + ")";
    }
}
