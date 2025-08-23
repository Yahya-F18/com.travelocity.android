package p189du;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionHeader.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ldu/a;", "", "", "linkText", "title", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.a, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class OnTermsAndConditions {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String linkText;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String body;

    public OnTermsAndConditions(@NotNull String linkText, @NotNull String title, @NotNull String body) {
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(body, "body");
        this.linkText = linkText;
        this.title = title;
        this.body = body;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getBody() {
        return this.body;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OnTermsAndConditions)) {
            return false;
        }
        OnTermsAndConditions onTermsAndConditions = (OnTermsAndConditions) other;
        return Intrinsics.m123810e(this.linkText, onTermsAndConditions.linkText) && Intrinsics.m123810e(this.title, onTermsAndConditions.title) && Intrinsics.m123810e(this.body, onTermsAndConditions.body);
    }

    public int hashCode() {
        return (((this.linkText.hashCode() * 31) + this.title.hashCode()) * 31) + this.body.hashCode();
    }

    @NotNull
    public String toString() {
        return "OnTermsAndConditions(linkText=" + this.linkText + ", title=" + this.title + ", body=" + this.body + ")";
    }
}
