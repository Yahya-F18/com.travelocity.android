package k22;

import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentData.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\n\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0014\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0017\u001a\u0004\b\u001a\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\n\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\u001b\u001a\u0004\b!\u0010\u001dR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u0017\u001a\u0004\b\u0016\u0010\u000f¨\u0006\""}, m122960d2 = {"Lk22/a;", "", "", "name", "mediaType", C20312i.a.f69502e, "", "relativePath", "Landroid/net/Uri;", "uri", "storePubDir", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLandroid/net/Uri;ZLjava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Z", "e", "()Z", "Landroid/net/Uri;", "g", "()Landroid/net/Uri;", PhoneLaunchActivity.TAG, "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: k22.a, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class AttachmentData {

    /* renamed from: h */
    public static final int f149371h = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String name;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mediaType;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String mediaUrl;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final boolean relativePath;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Uri uri;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final boolean storePubDir;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityLabel;

    public AttachmentData(@NotNull String name, @NotNull String mediaType, @NotNull String mediaUrl, boolean z14, Uri uri, boolean z15, @NotNull String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(mediaUrl, "mediaUrl");
        Intrinsics.checkNotNullParameter(accessibilityLabel, "accessibilityLabel");
        this.name = name;
        this.mediaType = mediaType;
        this.mediaUrl = mediaUrl;
        this.relativePath = z14;
        this.uri = uri;
        this.storePubDir = z15;
        this.accessibilityLabel = accessibilityLabel;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getMediaType() {
        return this.mediaType;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMediaUrl() {
        return this.mediaUrl;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: e, reason: from getter */
    public final boolean getRelativePath() {
        return this.relativePath;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AttachmentData)) {
            return false;
        }
        AttachmentData attachmentData = (AttachmentData) other;
        return Intrinsics.m123810e(this.name, attachmentData.name) && Intrinsics.m123810e(this.mediaType, attachmentData.mediaType) && Intrinsics.m123810e(this.mediaUrl, attachmentData.mediaUrl) && this.relativePath == attachmentData.relativePath && Intrinsics.m123810e(this.uri, attachmentData.uri) && this.storePubDir == attachmentData.storePubDir && Intrinsics.m123810e(this.accessibilityLabel, attachmentData.accessibilityLabel);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getStorePubDir() {
        return this.storePubDir;
    }

    /* renamed from: g, reason: from getter */
    public final Uri getUri() {
        return this.uri;
    }

    public int hashCode() {
        int iHashCode = ((((((this.name.hashCode() * 31) + this.mediaType.hashCode()) * 31) + this.mediaUrl.hashCode()) * 31) + Boolean.hashCode(this.relativePath)) * 31;
        Uri uri = this.uri;
        return ((((iHashCode + (uri == null ? 0 : uri.hashCode())) * 31) + Boolean.hashCode(this.storePubDir)) * 31) + this.accessibilityLabel.hashCode();
    }

    @NotNull
    public String toString() {
        return "AttachmentData(name=" + this.name + ", mediaType=" + this.mediaType + ", mediaUrl=" + this.mediaUrl + ", relativePath=" + this.relativePath + ", uri=" + this.uri + ", storePubDir=" + this.storePubDir + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }

    public /* synthetic */ AttachmentData(String str, String str2, String str3, boolean z14, Uri uri, boolean z15, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, z14, (i14 & 16) != 0 ? null : uri, (i14 & 32) != 0 ? false : z15, (i14 & 64) != 0 ? "" : str4);
    }
}
