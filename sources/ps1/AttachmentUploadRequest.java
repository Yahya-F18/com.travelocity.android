package ps1;

import android.content.ContentResolver;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.util.UUID;
import k22.C38627f;
import k22.InterfaceC38625d;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;

/* compiled from: AttachmentUploadRequest.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0019B1\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0096\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0017\u0010\u0018R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001c\u0010\u000eR\u001a\u0010\u0006\u001a\u00020\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001a\u0010\b\u001a\u00020\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\u0019\u0010\"R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b$\u0010%R\u001a\u0010)\u001a\u00020&8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b$\u0010'\u001a\u0004\b \u0010(¨\u0006*"}, m122960d2 = {"Lps1/d;", "Lps1/a;", "", "fileName", "fileType", "", "fileSize", "Ljava/util/UUID;", "attachmentId", "Lokhttp3/RequestBody;", "requestBody", "<init>", "(Ljava/lang/String;Ljava/lang/String;JLjava/util/UUID;Lokhttp3/RequestBody;)V", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "", "hashCode", "()I", "g", "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "()J", "d", "Ljava/util/UUID;", "()Ljava/util/UUID;", "Lokhttp3/RequestBody;", PhoneLaunchActivity.TAG, "()Lokhttp3/RequestBody;", "Lps1/c;", "Lps1/c;", "()Lps1/c;", "status", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ps1.d, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class AttachmentUploadRequest extends AbstractC60917a {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: h */
    public static final int f242489h = 8;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String fileName;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fileType;

    /* renamed from: c, reason: from kotlin metadata */
    public final long fileSize;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final UUID attachmentId;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final RequestBody requestBody;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final EnumC60919c status;

    /* compiled from: AttachmentUploadRequest.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lps1/d$a;", "", "<init>", "()V", "Landroid/content/ContentResolver;", "contentResolver", "Landroid/net/Uri;", "uri", "Lps1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/ContentResolver;Landroid/net/Uri;)Lps1/d;", "", "b", "()Ljava/lang/String;", "fileName", "mimeType", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "MAX_FILE_SIZE", "I", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ps1.d$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final AttachmentUploadRequest m190304a(@NotNull ContentResolver contentResolver, @NotNull Uri uri) throws FileNotFoundException {
            Intrinsics.checkNotNullParameter(contentResolver, "contentResolver");
            Intrinsics.checkNotNullParameter(uri, "uri");
            C38627f c38627fM115508a = C38627f.INSTANCE.m115508a(uri, contentResolver);
            Companion companion = AttachmentUploadRequest.INSTANCE;
            String strM115501a = InterfaceC38625d.INSTANCE.m115501a(uri, contentResolver);
            if (strM115501a == null) {
                strM115501a = companion.m190305b();
            }
            String strM190306c = companion.m190306c(strM115501a, String.valueOf(c38627fM115508a.getContentType()));
            String strValueOf = String.valueOf(c38627fM115508a.getContentType());
            UUID uuidRandomUUID = UUID.randomUUID();
            Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            return new AttachmentUploadRequest(strM190306c, strValueOf, c38627fM115508a.getContentLength(), uuidRandomUUID, c38627fM115508a);
        }

        @NotNull
        /* renamed from: b */
        public final String m190305b() {
            String str = LocalDateTime.now().format(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }

        /* renamed from: c */
        public final String m190306c(String fileName, String mimeType) {
            String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(mimeType);
            if (extensionFromMimeType == null) {
                extensionFromMimeType = "";
            }
            String str = TypeaheadConstants.DOT_VALUE + extensionFromMimeType;
            String str2 = (C41405k.m130420y(fileName, str, true) || Intrinsics.m123810e(str, TypeaheadConstants.DOT_VALUE)) ? fileName : null;
            if (str2 != null) {
                return str2;
            }
            return C41405k.m130406I(fileName, '.', '-', false, 4, null) + str;
        }

        public Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AttachmentUploadRequest(@NotNull String fileName, @NotNull String fileType, long j14, @NotNull UUID attachmentId, @NotNull RequestBody requestBody) {
        super(null);
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(fileType, "fileType");
        Intrinsics.checkNotNullParameter(attachmentId, "attachmentId");
        Intrinsics.checkNotNullParameter(requestBody, "requestBody");
        this.fileName = fileName;
        this.fileType = fileType;
        this.fileSize = j14;
        this.attachmentId = attachmentId;
        this.requestBody = requestBody;
        this.status = EnumC60919c.f242485f;
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    /* renamed from: a, reason: from getter */
    public UUID getAttachmentId() {
        return this.attachmentId;
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    /* renamed from: b, reason: from getter */
    public String getFileName() {
        return this.fileName;
    }

    @Override // ps1.AbstractC60917a
    /* renamed from: c, reason: from getter */
    public long getFileSize() {
        return this.fileSize;
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    /* renamed from: d, reason: from getter */
    public EnumC60919c getStatus() {
        return this.status;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getFileType() {
        return this.fileType;
    }

    @Override // ps1.AbstractC60917a
    public boolean equals(Object other) {
        return super.equals(other);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final RequestBody getRequestBody() {
        return this.requestBody;
    }

    /* renamed from: g */
    public final boolean m190303g() {
        return getFileSize() <= 10485760;
    }

    @Override // ps1.AbstractC60917a
    public int hashCode() {
        return super.hashCode();
    }

    @Override // ps1.AbstractC60917a
    @NotNull
    public String toString() {
        return "AttachmentUploadRequest(" + super.toString() + ", fileType='" + this.fileType + "')";
    }
}
