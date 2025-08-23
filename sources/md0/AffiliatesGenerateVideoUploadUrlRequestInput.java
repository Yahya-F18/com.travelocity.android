package md0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesGenerateVideoUploadUrlRequestInput.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lmd0/gc;", "", "", "contentType", "fileName", "Lma/w0;", "thumbnailContentType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lma/w0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: md0.gc, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class AffiliatesGenerateVideoUploadUrlRequestInput {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String contentType;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fileName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> thumbnailContentType;

    public AffiliatesGenerateVideoUploadUrlRequestInput(@NotNull String contentType, @NotNull String fileName, @NotNull AbstractC46506w0<String> thumbnailContentType) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(thumbnailContentType, "thumbnailContentType");
        this.contentType = contentType;
        this.fileName = fileName;
        this.thumbnailContentType = thumbnailContentType;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getContentType() {
        return this.contentType;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<String> m150445c() {
        return this.thumbnailContentType;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesGenerateVideoUploadUrlRequestInput)) {
            return false;
        }
        AffiliatesGenerateVideoUploadUrlRequestInput affiliatesGenerateVideoUploadUrlRequestInput = (AffiliatesGenerateVideoUploadUrlRequestInput) other;
        return Intrinsics.m123810e(this.contentType, affiliatesGenerateVideoUploadUrlRequestInput.contentType) && Intrinsics.m123810e(this.fileName, affiliatesGenerateVideoUploadUrlRequestInput.fileName) && Intrinsics.m123810e(this.thumbnailContentType, affiliatesGenerateVideoUploadUrlRequestInput.thumbnailContentType);
    }

    public int hashCode() {
        return (((this.contentType.hashCode() * 31) + this.fileName.hashCode()) * 31) + this.thumbnailContentType.hashCode();
    }

    @NotNull
    public String toString() {
        return "AffiliatesGenerateVideoUploadUrlRequestInput(contentType=" + this.contentType + ", fileName=" + this.fileName + ", thumbnailContentType=" + this.thumbnailContentType + ")";
    }
}
