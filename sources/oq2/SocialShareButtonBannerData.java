package oq2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.sk3;
import org.jetbrains.annotations.NotNull;
import sq2.SocialShareActionArgument;

/* compiled from: ShareBannerData.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0013\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001c\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b\u0015\u0010 ¨\u0006!"}, m122960d2 = {"Loq2/u;", "", "Lma/w0;", "", "pageId", "Lmd0/sk3;", "strategy", "Lsq2/d;", "socialShareActionArgument", "", "controlLoadingWithSpinner", "<init>", "(Lma/w0;Lmd0/sk3;Lsq2/d;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "b", "()Lma/w0;", "Lmd0/sk3;", "d", "()Lmd0/sk3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsq2/d;", "()Lsq2/d;", "Z", "()Z", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oq2.u, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SocialShareButtonBannerData {

    /* renamed from: e */
    public static final int f231712e = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> pageId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final sk3 strategy;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final SocialShareActionArgument socialShareActionArgument;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean controlLoadingWithSpinner;

    public SocialShareButtonBannerData(@NotNull AbstractC46506w0<String> pageId, @NotNull sk3 strategy, @NotNull SocialShareActionArgument socialShareActionArgument, boolean z14) {
        Intrinsics.checkNotNullParameter(pageId, "pageId");
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        Intrinsics.checkNotNullParameter(socialShareActionArgument, "socialShareActionArgument");
        this.pageId = pageId;
        this.strategy = strategy;
        this.socialShareActionArgument = socialShareActionArgument;
        this.controlLoadingWithSpinner = z14;
    }

    /* renamed from: a, reason: from getter */
    public final boolean getControlLoadingWithSpinner() {
        return this.controlLoadingWithSpinner;
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<String> m182208b() {
        return this.pageId;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final SocialShareActionArgument getSocialShareActionArgument() {
        return this.socialShareActionArgument;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final sk3 getStrategy() {
        return this.strategy;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SocialShareButtonBannerData)) {
            return false;
        }
        SocialShareButtonBannerData socialShareButtonBannerData = (SocialShareButtonBannerData) other;
        return Intrinsics.m123810e(this.pageId, socialShareButtonBannerData.pageId) && this.strategy == socialShareButtonBannerData.strategy && Intrinsics.m123810e(this.socialShareActionArgument, socialShareButtonBannerData.socialShareActionArgument) && this.controlLoadingWithSpinner == socialShareButtonBannerData.controlLoadingWithSpinner;
    }

    public int hashCode() {
        return (((((this.pageId.hashCode() * 31) + this.strategy.hashCode()) * 31) + this.socialShareActionArgument.hashCode()) * 31) + Boolean.hashCode(this.controlLoadingWithSpinner);
    }

    @NotNull
    public String toString() {
        return "SocialShareButtonBannerData(pageId=" + this.pageId + ", strategy=" + this.strategy + ", socialShareActionArgument=" + this.socialShareActionArgument + ", controlLoadingWithSpinner=" + this.controlLoadingWithSpinner + ")";
    }

    public /* synthetic */ SocialShareButtonBannerData(AbstractC46506w0 abstractC46506w0, sk3 sk3Var, SocialShareActionArgument socialShareActionArgument, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, sk3Var, socialShareActionArgument, (i14 & 8) != 0 ? true : z14);
    }
}
