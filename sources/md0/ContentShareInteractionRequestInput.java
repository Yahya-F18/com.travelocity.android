package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ContentShareInteractionRequestInput.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0013\u001a\u0004\b\u0017\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lmd0/r40;", "", "", "postId", "Lmd0/ek3;", "postType", "postUrl", "<init>", "(Ljava/lang/String;Lmd0/ek3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/ek3;", "()Lmd0/ek3;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.r40, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class ContentShareInteractionRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String postId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ek3 postType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String postUrl;

    public ContentShareInteractionRequestInput(@NotNull String postId, @NotNull ek3 postType, @NotNull String postUrl) {
        Intrinsics.checkNotNullParameter(postId, "postId");
        Intrinsics.checkNotNullParameter(postType, "postType");
        Intrinsics.checkNotNullParameter(postUrl, "postUrl");
        this.postId = postId;
        this.postType = postType;
        this.postUrl = postUrl;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getPostId() {
        return this.postId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ek3 getPostType() {
        return this.postType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getPostUrl() {
        return this.postUrl;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ContentShareInteractionRequestInput)) {
            return false;
        }
        ContentShareInteractionRequestInput contentShareInteractionRequestInput = (ContentShareInteractionRequestInput) other;
        return Intrinsics.m123810e(this.postId, contentShareInteractionRequestInput.postId) && this.postType == contentShareInteractionRequestInput.postType && Intrinsics.m123810e(this.postUrl, contentShareInteractionRequestInput.postUrl);
    }

    public int hashCode() {
        return (((this.postId.hashCode() * 31) + this.postType.hashCode()) * 31) + this.postUrl.hashCode();
    }

    @NotNull
    public String toString() {
        return "ContentShareInteractionRequestInput(postId=" + this.postId + ", postType=" + this.postType + ", postUrl=" + this.postUrl + ")";
    }
}
