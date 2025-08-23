package lf3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSTeamSingleMediaItemConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0012\u001a\u0004\b\u0015\u0010\tR\u0011\u0010\u0016\u001a\u00020\u00028F¢\u0006\u0006\u001a\u0004\b\u0011\u0010\t¨\u0006\u0017"}, m122960d2 = {"Llf3/d;", "", "", "fileName", "mimeType", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "getMimeType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "downloadMimeType", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf3.d, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamFileConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String fileName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mimeType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    public EGDSTeamFileConfig(String str, @NotNull String mimeType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(url, "url");
        this.fileName = str;
        this.mimeType = mimeType;
        this.url = url;
    }

    @NotNull
    /* renamed from: a */
    public final String m137673a() {
        String str = this.mimeType;
        return str.length() == 0 ? "text/plain" : str;
    }

    /* renamed from: b, reason: from getter */
    public final String getFileName() {
        return this.fileName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamFileConfig)) {
            return false;
        }
        EGDSTeamFileConfig eGDSTeamFileConfig = (EGDSTeamFileConfig) other;
        return Intrinsics.m123810e(this.fileName, eGDSTeamFileConfig.fileName) && Intrinsics.m123810e(this.mimeType, eGDSTeamFileConfig.mimeType) && Intrinsics.m123810e(this.url, eGDSTeamFileConfig.url);
    }

    public int hashCode() {
        String str = this.fileName;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamFileConfig(fileName=" + this.fileName + ", mimeType=" + this.mimeType + ", url=" + this.url + ")";
    }
}
