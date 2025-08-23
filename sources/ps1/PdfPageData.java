package ps1;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.DisplayMetrics;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdfPageData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB)\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\b\u0010\u000fB\u0019\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\b\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001e\u0010\u0014R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010 \u001a\u0004\b\u001b\u0010!¨\u0006\""}, m122960d2 = {"Lps1/f;", "", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "fileUri", "", ImageElement.JSON_PROPERTY_ASPECT_RATIO, "<init>", "(ILjava/lang/String;F)V", "Landroid/graphics/Bitmap;", "bitmap", "fileName", "Landroid/content/Context;", "context", "(ILandroid/graphics/Bitmap;Ljava/lang/String;Landroid/content/Context;)V", "Landroid/util/DisplayMetrics;", "displayMetrics", "(ILandroid/util/DisplayMetrics;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/lang/String;", "F", "()F", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ps1.f, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PdfPageData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int index;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String fileUri;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final float aspectRatio;

    public PdfPageData(int i14, String str, float f14) {
        this.index = i14;
        this.fileUri = str;
        this.aspectRatio = f14;
    }

    /* renamed from: a, reason: from getter */
    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    /* renamed from: b, reason: from getter */
    public final String getFileUri() {
        return this.fileUri;
    }

    /* renamed from: c, reason: from getter */
    public final int getIndex() {
        return this.index;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PdfPageData)) {
            return false;
        }
        PdfPageData pdfPageData = (PdfPageData) other;
        return this.index == pdfPageData.index && Intrinsics.m123810e(this.fileUri, pdfPageData.fileUri) && Float.compare(this.aspectRatio, pdfPageData.aspectRatio) == 0;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.index) * 31;
        String str = this.fileUri;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + Float.hashCode(this.aspectRatio);
    }

    @NotNull
    public String toString() {
        return "PdfPageData(index=" + this.index + ", fileUri=" + this.fileUri + ", aspectRatio=" + this.aspectRatio + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PdfPageData(int i14, @NotNull Bitmap bitmap, @NotNull String fileName, @NotNull Context context) throws IOException {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        Intrinsics.checkNotNullParameter(context, "context");
        File fileCreateTempFile = File.createTempFile(fileName, ".png", context.getExternalCacheDir());
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.PNG;
        Intrinsics.m123812g(fileCreateTempFile);
        bitmap.compress(compressFormat, 100, new FileOutputStream(fileCreateTempFile));
        Unit unit = Unit.f159932a;
        Intrinsics.checkNotNullExpressionValue(fileCreateTempFile, "apply(...)");
        this(i14, Uri.fromFile(fileCreateTempFile).toString(), bitmap.getWidth() / bitmap.getHeight());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public PdfPageData(int i14, @NotNull DisplayMetrics displayMetrics) {
        Intrinsics.checkNotNullParameter(displayMetrics, "displayMetrics");
        int i15 = displayMetrics.widthPixels;
        this(i14, null, i15 / (i15 * ((float) Math.sqrt(2.0f))));
    }
}
