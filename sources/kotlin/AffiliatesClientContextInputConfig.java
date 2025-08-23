package kotlin;

import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.AffiliatesDeviceContextInput;
import md0.AffiliatesPartnerContextInput;
import md0.EnumC49396n7;
import md0.xx1;
import md0.zl2;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesClientContextInputProvider.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001e\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001f\u0010!R\u001f\u0010\f\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u0019\u001a\u0004\b\"\u0010\u001a¨\u0006#"}, m122960d2 = {"Ljj1/c4;", "", "Lma/w0;", "Lmd0/gb;", "deviceContext", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "", "pageId", "Lmd0/zl2;", "pageLocation", "Lmd0/se;", "partnerContext", "<init>", "(Lma/w0;Lmd0/xx1;Lma/w0;Lmd0/zl2;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", "Lmd0/xx1;", "()Lmd0/xx1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/zl2;", "()Lmd0/zl2;", "e", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jj1.c4, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AffiliatesClientContextInputConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesDeviceContextInput> deviceContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final xx1 lineOfBusiness;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final zl2 pageLocation;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<AffiliatesPartnerContextInput> partnerContext;

    public AffiliatesClientContextInputConfig() {
        this(null, null, null, null, null, 31, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<AffiliatesDeviceContextInput> m109948a() {
        return this.deviceContext;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m109950c() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<AffiliatesPartnerContextInput> m109952e() {
        return this.partnerContext;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesClientContextInputConfig)) {
            return false;
        }
        AffiliatesClientContextInputConfig affiliatesClientContextInputConfig = (AffiliatesClientContextInputConfig) other;
        return Intrinsics.m123810e(this.deviceContext, affiliatesClientContextInputConfig.deviceContext) && this.lineOfBusiness == affiliatesClientContextInputConfig.lineOfBusiness && Intrinsics.m123810e(this.pageId, affiliatesClientContextInputConfig.pageId) && this.pageLocation == affiliatesClientContextInputConfig.pageLocation && Intrinsics.m123810e(this.partnerContext, affiliatesClientContextInputConfig.partnerContext);
    }

    public int hashCode() {
        return (((((((this.deviceContext.hashCode() * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageId.hashCode()) * 31) + this.pageLocation.hashCode()) * 31) + this.partnerContext.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesClientContextInputConfig(deviceContext=" + this.deviceContext + ", lineOfBusiness=" + this.lineOfBusiness + ", pageId=" + this.pageId + ", pageLocation=" + this.pageLocation + ", partnerContext=" + this.partnerContext + ")";
    }

    public AffiliatesClientContextInputConfig(@NotNull AbstractC46506w0<AffiliatesDeviceContextInput> deviceContext, @NotNull xx1 lineOfBusiness, @NotNull AbstractC46506w0<String> pageId, @NotNull zl2 pageLocation, @NotNull AbstractC46506w0<AffiliatesPartnerContextInput> partnerContext) {
        Intrinsics.checkNotNullParameter(deviceContext, "deviceContext");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        Intrinsics.checkNotNullParameter(partnerContext, "partnerContext");
        this.deviceContext = deviceContext;
        this.lineOfBusiness = lineOfBusiness;
        this.pageId = pageId;
        this.pageLocation = pageLocation;
        this.partnerContext = partnerContext;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ AffiliatesClientContextInputConfig(AbstractC46506w0 abstractC46506w0, xx1 xx1Var, AbstractC46506w0 abstractC46506w02, zl2 zl2Var, AbstractC46506w0 abstractC46506w03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        if ((i14 & 1) != 0) {
            AbstractC46506w0.Companion companion = AbstractC46506w0.INSTANCE;
            abstractC46506w0 = companion.m146518b(new AffiliatesDeviceContextInput(null, companion.m146518b(EnumC49396n7.f196220g), 1, null));
        }
        xx1Var = (i14 & 2) != 0 ? xx1.f206408l : xx1Var;
        abstractC46506w02 = (i14 & 4) != 0 ? AbstractC46506w0.INSTANCE.m146518b(MJExtensionShareKt.SHARE_PAGE_ID) : abstractC46506w02;
        zl2Var = (i14 & 8) != 0 ? zl2.f207715k : zl2Var;
        if ((i14 & 16) != 0) {
            AbstractC46506w0.Companion companion2 = AbstractC46506w0.INSTANCE;
            abstractC46506w03 = companion2.m146518b(new AffiliatesPartnerContextInput(companion2.m146518b("2ad9d5770429c8e94467a534540adfe0:34774af673aa25f3158df8ce044a459f641aa68126617baa2736b5200ef26fae0728fd9b2488b71131eb348a673fabb85ad99a33f708efe211b07492cfad2e7b")));
        }
        this(abstractC46506w0, xx1Var, abstractC46506w02, zl2Var, abstractC46506w03);
    }
}
