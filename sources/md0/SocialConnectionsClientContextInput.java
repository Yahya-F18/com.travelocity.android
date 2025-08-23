package md0;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialConnectionsClientContextInput.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lmd0/zh3;", "", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "Lma/w0;", "", "pageId", "Lmd0/zl2;", "pageLocation", "<init>", "(Lmd0/xx1;Lma/w0;Lmd0/zl2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/xx1;", "()Lmd0/xx1;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/zl2;", "()Lmd0/zl2;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.zh3, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class SocialConnectionsClientContextInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    public SocialConnectionsClientContextInput(@NotNull xx1 lineOfBusiness, @NotNull AbstractC46506w0<String> pageId, @NotNull zl2 pageLocation) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.lineOfBusiness = lineOfBusiness;
        this.pageId = pageId;
        this.pageLocation = pageLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m163400b() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialConnectionsClientContextInput)) {
            return false;
        }
        SocialConnectionsClientContextInput socialConnectionsClientContextInput = (SocialConnectionsClientContextInput) other;
        return this.lineOfBusiness == socialConnectionsClientContextInput.lineOfBusiness && Intrinsics.m123810e(this.pageId, socialConnectionsClientContextInput.pageId) && this.pageLocation == socialConnectionsClientContextInput.pageLocation;
    }

    public int hashCode() {
        return (((this.lineOfBusiness.hashCode() * 31) + this.pageId.hashCode()) * 31) + this.pageLocation.hashCode();
    }

    @NotNull
    public String toString() {
        return "SocialConnectionsClientContextInput(lineOfBusiness=" + this.lineOfBusiness + ", pageId=" + this.pageId + ", pageLocation=" + this.pageLocation + ")";
    }

    public /* synthetic */ SocialConnectionsClientContextInput(xx1 xx1Var, AbstractC46506w0 abstractC46506w0, zl2 zl2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(xx1Var, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, zl2Var);
    }
}
