package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISignalPayloadSharedInput.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR%\u0010\u0007\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\f¨\u0006\u001a"}, m122960d2 = {"Lmd0/fr4;", "", "", "publisherModule", "Lma/w0;", "", "Lmd0/jr4;", "signalDetails", "signalUrn", "<init>", "(Ljava/lang/String;Lma/w0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.fr4, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class UISignalPayloadSharedInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String publisherModule;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<UISignalSummaryInput>> signalDetails;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String signalUrn;

    /* JADX WARN: Multi-variable type inference failed */
    public UISignalPayloadSharedInput(@NotNull String publisherModule, @NotNull AbstractC46506w0<? extends List<UISignalSummaryInput>> signalDetails, @NotNull String signalUrn) {
        Intrinsics.checkNotNullParameter(publisherModule, "publisherModule");
        Intrinsics.checkNotNullParameter(signalDetails, "signalDetails");
        Intrinsics.checkNotNullParameter(signalUrn, "signalUrn");
        this.publisherModule = publisherModule;
        this.signalDetails = signalDetails;
        this.signalUrn = signalUrn;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPublisherModule() {
        return this.publisherModule;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<List<UISignalSummaryInput>> m150135b() {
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
        if (!(other instanceof UISignalPayloadSharedInput)) {
            return false;
        }
        UISignalPayloadSharedInput uISignalPayloadSharedInput = (UISignalPayloadSharedInput) other;
        return Intrinsics.m123810e(this.publisherModule, uISignalPayloadSharedInput.publisherModule) && Intrinsics.m123810e(this.signalDetails, uISignalPayloadSharedInput.signalDetails) && Intrinsics.m123810e(this.signalUrn, uISignalPayloadSharedInput.signalUrn);
    }

    public int hashCode() {
        return (((this.publisherModule.hashCode() * 31) + this.signalDetails.hashCode()) * 31) + this.signalUrn.hashCode();
    }

    @NotNull
    public String toString() {
        return "UISignalPayloadSharedInput(publisherModule=" + this.publisherModule + ", signalDetails=" + this.signalDetails + ", signalUrn=" + this.signalUrn + ")";
    }
}
