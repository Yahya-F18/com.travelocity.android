package b82;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import md0.ol1;
import org.jetbrains.annotations.NotNull;

/* compiled from: SocialButtonProvider.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J&\u0010\b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0011\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lb82/s0;", "", "Lmd0/ol1;", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "", "shouldShowLoading", "<init>", "(Lmd0/ol1;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/ol1;Z)Lb82/s0;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lmd0/ol1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ol1;", "b", "Z", "d", "()Z", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: b82.s0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class SocialButtonState {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final ol1 identifier;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final boolean shouldShowLoading;

    /* JADX WARN: Multi-variable type inference failed */
    public SocialButtonState() {
        this(null, false, 3, 0 == true ? 1 : 0);
    }

    /* renamed from: b */
    public static /* synthetic */ SocialButtonState m27430b(SocialButtonState socialButtonState, ol1 ol1Var, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            ol1Var = socialButtonState.identifier;
        }
        if ((i14 & 2) != 0) {
            z14 = socialButtonState.shouldShowLoading;
        }
        return socialButtonState.m27431a(ol1Var, z14);
    }

    @NotNull
    /* renamed from: a */
    public final SocialButtonState m27431a(ol1 identifier, boolean shouldShowLoading) {
        return new SocialButtonState(identifier, shouldShowLoading);
    }

    /* renamed from: c, reason: from getter */
    public final ol1 getIdentifier() {
        return this.identifier;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getShouldShowLoading() {
        return this.shouldShowLoading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialButtonState)) {
            return false;
        }
        SocialButtonState socialButtonState = (SocialButtonState) other;
        return this.identifier == socialButtonState.identifier && this.shouldShowLoading == socialButtonState.shouldShowLoading;
    }

    public int hashCode() {
        ol1 ol1Var = this.identifier;
        return ((ol1Var == null ? 0 : ol1Var.hashCode()) * 31) + Boolean.hashCode(this.shouldShowLoading);
    }

    @NotNull
    public String toString() {
        return "SocialButtonState(identifier=" + this.identifier + ", shouldShowLoading=" + this.shouldShowLoading + ")";
    }

    public SocialButtonState(ol1 ol1Var, boolean z14) {
        this.identifier = ol1Var;
        this.shouldShowLoading = z14;
    }

    public /* synthetic */ SocialButtonState(ol1 ol1Var, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : ol1Var, (i14 & 2) != 0 ? false : z14);
    }
}
