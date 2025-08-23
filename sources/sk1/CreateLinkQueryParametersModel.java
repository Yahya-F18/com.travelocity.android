package sk1;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.AffiliatesClientContextInput;
import md0.AffiliatesCreateLinkRequestInput;
import md0.ContextInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreateLinkQueryParametersModel.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsk1/b;", "", "Lmd0/s7;", "clientContext", "Lmd0/u40;", "context", "Lmd0/v9;", ReqResponseLog.KEY_REQUEST, "<init>", "(Lmd0/s7;Lmd0/u40;Lmd0/v9;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/s7;", "()Lmd0/s7;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/v9;", "()Lmd0/v9;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sk1.b, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CreateLinkQueryParametersModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final AffiliatesClientContextInput clientContext;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AffiliatesCreateLinkRequestInput request;

    public CreateLinkQueryParametersModel() {
        this(null, null, null, 7, null);
    }

    /* renamed from: a, reason: from getter */
    public final AffiliatesClientContextInput getClientContext() {
        return this.clientContext;
    }

    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    /* renamed from: c, reason: from getter */
    public final AffiliatesCreateLinkRequestInput getRequest() {
        return this.request;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CreateLinkQueryParametersModel)) {
            return false;
        }
        CreateLinkQueryParametersModel createLinkQueryParametersModel = (CreateLinkQueryParametersModel) other;
        return Intrinsics.m123810e(this.clientContext, createLinkQueryParametersModel.clientContext) && Intrinsics.m123810e(this.context, createLinkQueryParametersModel.context) && Intrinsics.m123810e(this.request, createLinkQueryParametersModel.request);
    }

    public int hashCode() {
        AffiliatesClientContextInput affiliatesClientContextInput = this.clientContext;
        int iHashCode = (affiliatesClientContextInput == null ? 0 : affiliatesClientContextInput.hashCode()) * 31;
        ContextInput contextInput = this.context;
        int iHashCode2 = (iHashCode + (contextInput == null ? 0 : contextInput.hashCode())) * 31;
        AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput = this.request;
        return iHashCode2 + (affiliatesCreateLinkRequestInput != null ? affiliatesCreateLinkRequestInput.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CreateLinkQueryParametersModel(clientContext=" + this.clientContext + ", context=" + this.context + ", request=" + this.request + ")";
    }

    public CreateLinkQueryParametersModel(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput) {
        this.clientContext = affiliatesClientContextInput;
        this.context = contextInput;
        this.request = affiliatesCreateLinkRequestInput;
    }

    public /* synthetic */ CreateLinkQueryParametersModel(AffiliatesClientContextInput affiliatesClientContextInput, ContextInput contextInput, AffiliatesCreateLinkRequestInput affiliatesCreateLinkRequestInput, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : affiliatesClientContextInput, (i14 & 2) != 0 ? null : contextInput, (i14 & 4) != 0 ? null : affiliatesCreateLinkRequestInput);
    }
}
