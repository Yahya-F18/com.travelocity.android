package lf3;

import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p200e5.C24023t;

/* compiled from: EGDSTeamSingleMediaItemConfig.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0019\u0010\r¨\u0006\u001a"}, m122960d2 = {"Llf3/p;", "", "", "languageCode", "languageName", "mimeType", "url", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Le5/t$k;", "e", "()Le5/t$k;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lf3.p, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class EGDSTeamSubtitleConfig {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String languageCode;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String languageName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mimeType;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String url;

    public EGDSTeamSubtitleConfig(@NotNull String languageCode, @NotNull String languageName, @NotNull String mimeType, @NotNull String url) {
        Intrinsics.checkNotNullParameter(languageCode, "languageCode");
        Intrinsics.checkNotNullParameter(languageName, "languageName");
        Intrinsics.checkNotNullParameter(mimeType, "mimeType");
        Intrinsics.checkNotNullParameter(url, "url");
        this.languageCode = languageCode;
        this.languageName = languageName;
        this.mimeType = mimeType;
        this.url = url;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getLanguageCode() {
        return this.languageCode;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getLanguageName() {
        return this.languageName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMimeType() {
        return this.mimeType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getUrl() {
        return this.url;
    }

    @NotNull
    /* renamed from: e */
    public final C24023t.k m137719e() {
        C24023t.k kVarM70742i = new C24023t.k.a(Uri.parse(this.url)).m70745l(this.mimeType).m70744k(this.languageCode).m70746m(1).m70742i();
        Intrinsics.checkNotNullExpressionValue(kVarM70742i, "build(...)");
        return kVarM70742i;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSTeamSubtitleConfig)) {
            return false;
        }
        EGDSTeamSubtitleConfig eGDSTeamSubtitleConfig = (EGDSTeamSubtitleConfig) other;
        return Intrinsics.m123810e(this.languageCode, eGDSTeamSubtitleConfig.languageCode) && Intrinsics.m123810e(this.languageName, eGDSTeamSubtitleConfig.languageName) && Intrinsics.m123810e(this.mimeType, eGDSTeamSubtitleConfig.mimeType) && Intrinsics.m123810e(this.url, eGDSTeamSubtitleConfig.url);
    }

    public int hashCode() {
        return (((((this.languageCode.hashCode() * 31) + this.languageName.hashCode()) * 31) + this.mimeType.hashCode()) * 31) + this.url.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGDSTeamSubtitleConfig(languageCode=" + this.languageCode + ", languageName=" + this.languageName + ", mimeType=" + this.mimeType + ", url=" + this.url + ")";
    }
}
