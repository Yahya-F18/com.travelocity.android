package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: IdentityAddPhoneFormRequestInput.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0002\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u0018R\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u0018R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0017\u001a\u0004\b\u001b\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Lmd0/gi1;", "", "Lma/w0;", "Lmd0/ak1;", "flowType", "Lmd0/hk1;", "loginType", "", "optionalClientContext", "Lmd0/mk1;", "pageName", "<init>", "(Lma/w0;Lma/w0;Lma/w0;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gi1, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class IdentityAddPhoneFormRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<ak1> flowType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<hk1> loginType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> optionalClientContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<mk1> pageName;

    public IdentityAddPhoneFormRequestInput() {
        this(null, null, null, null, 15, null);
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<ak1> m150534a() {
        return this.flowType;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<hk1> m150535b() {
        return this.loginType;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m150536c() {
        return this.optionalClientContext;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<mk1> m150537d() {
        return this.pageName;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IdentityAddPhoneFormRequestInput)) {
            return false;
        }
        IdentityAddPhoneFormRequestInput identityAddPhoneFormRequestInput = (IdentityAddPhoneFormRequestInput) other;
        return Intrinsics.m123810e(this.flowType, identityAddPhoneFormRequestInput.flowType) && Intrinsics.m123810e(this.loginType, identityAddPhoneFormRequestInput.loginType) && Intrinsics.m123810e(this.optionalClientContext, identityAddPhoneFormRequestInput.optionalClientContext) && Intrinsics.m123810e(this.pageName, identityAddPhoneFormRequestInput.pageName);
    }

    public int hashCode() {
        return (((((this.flowType.hashCode() * 31) + this.loginType.hashCode()) * 31) + this.optionalClientContext.hashCode()) * 31) + this.pageName.hashCode();
    }

    @NotNull
    public String toString() {
        return "IdentityAddPhoneFormRequestInput(flowType=" + this.flowType + ", loginType=" + this.loginType + ", optionalClientContext=" + this.optionalClientContext + ", pageName=" + this.pageName + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public IdentityAddPhoneFormRequestInput(@NotNull AbstractC46506w0<? extends ak1> flowType, @NotNull AbstractC46506w0<? extends hk1> loginType, @NotNull AbstractC46506w0<String> optionalClientContext, @NotNull AbstractC46506w0<? extends mk1> pageName) {
        Intrinsics.checkNotNullParameter(flowType, "flowType");
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(optionalClientContext, "optionalClientContext");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.flowType = flowType;
        this.loginType = loginType;
        this.optionalClientContext = optionalClientContext;
        this.pageName = pageName;
    }

    public /* synthetic */ IdentityAddPhoneFormRequestInput(AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, AbstractC46506w0 abstractC46506w03, AbstractC46506w0 abstractC46506w04, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w03, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w04);
    }
}
