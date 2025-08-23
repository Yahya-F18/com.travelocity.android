package kotlin;

import android.content.Context;
import android.media.MediaMetadataRetriever;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.p125lx.common.MapConstants;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.ranges.IntRange;
import kotlin.text.C41404j;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesFileFormatValidation;
import p378kc.AffiliatesFileSizeValidation;
import p378kc.AffiliatesVideoAspectRatioValidation;
import p378kc.AffiliatesVideoDimensionsValidation;
import p378kc.AffiliatesVideoLengthValidation;

/* compiled from: AffliateVideoValidationHelper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0005\u001a%\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f\u001a1\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012\u001a+\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0014\u0010\u0015\u001a1\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0018\u0010\u0019\u001a1\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u001f\u0010 \u001a\u001d\u0010!\u001a\u00020\u00132\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Lkc/sc;", "videoValidSizeValidationFragment", "Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "i", "(Lkc/sc;Landroid/content/Context;Landroid/net/Uri;)Z", "Lkc/oc;", "videoValidFormatValidationFragment", "j", "(Lkc/oc;Landroid/content/Context;Landroid/net/Uri;)Z", "Lkc/hv;", "videoValidDimensionsValidationFragment", "Landroid/media/MediaMetadataRetriever;", "retriever", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkc/hv;Landroid/content/Context;Landroid/net/Uri;Landroid/media/MediaMetadataRetriever;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/Context;Landroid/net/Uri;Landroid/media/MediaMetadataRetriever;)Ljava/lang/String;", "Lkc/mv;", "videoValidDurationValidationFragment", "g", "(Lkc/mv;Landroid/content/Context;Landroid/net/Uri;Landroid/media/MediaMetadataRetriever;)Z", "Lkc/zu;", "aspectRatioValidation", "k", "(Lkc/zu;Landroid/content/Context;Landroid/net/Uri;Landroid/media/MediaMetadataRetriever;)Z", "", PhoneLaunchActivity.TAG, "(Landroid/content/Context;Landroid/net/Uri;)D", "e", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.f3 */
/* loaded from: classes18.dex */
public final class C65520f3 {
    /* renamed from: a */
    public static final boolean m204984a(@NotNull AffiliatesVideoDimensionsValidation videoValidDimensionsValidationFragment, @NotNull Context context, @NotNull Uri uri, MediaMetadataRetriever mediaMetadataRetriever) throws SecurityException, IOException, IllegalArgumentException {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(videoValidDimensionsValidationFragment, "videoValidDimensionsValidationFragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (mediaMetadataRetriever == null) {
            mediaMetadataRetriever = new MediaMetadataRetriever();
        }
        mediaMetadataRetriever.setDataSource(context, uri);
        double height = videoValidDimensionsValidationFragment.getDimensions().getHeight();
        double width = videoValidDimensionsValidationFragment.getDimensions().getWidth();
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
        Integer intOrNull2 = strExtractMetadata != null ? StringsKt.toIntOrNull(strExtractMetadata) : null;
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        Integer intOrNull3 = strExtractMetadata2 != null ? StringsKt.toIntOrNull(strExtractMetadata2) : null;
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        int iIntValue = (strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue();
        mediaMetadataRetriever.release();
        Integer num = (iIntValue == 90 || iIntValue == 270) ? intOrNull3 : intOrNull2;
        if (iIntValue != 90 && iIntValue != 270) {
            intOrNull2 = intOrNull3;
        }
        return num != null && intOrNull2 != null && ((double) intOrNull2.intValue()) >= height && ((double) num.intValue()) >= width;
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m204985b(AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation, Context context, Uri uri, MediaMetadataRetriever mediaMetadataRetriever, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            mediaMetadataRetriever = null;
        }
        return m204984a(affiliatesVideoDimensionsValidation, context, uri, mediaMetadataRetriever);
    }

    /* renamed from: c */
    public static final String m204986c(@NotNull Context context, @NotNull Uri uri, MediaMetadataRetriever mediaMetadataRetriever) throws IOException {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (mediaMetadataRetriever == null) {
            mediaMetadataRetriever = new MediaMetadataRetriever();
        }
        String str = null;
        try {
            mediaMetadataRetriever.setDataSource(context, uri);
            String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
            Integer intOrNull2 = strExtractMetadata != null ? StringsKt.toIntOrNull(strExtractMetadata) : null;
            String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
            Integer intOrNull3 = strExtractMetadata2 != null ? StringsKt.toIntOrNull(strExtractMetadata2) : null;
            String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
            int iIntValue = (strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue();
            Integer num = (iIntValue == 90 || iIntValue == 270) ? intOrNull3 : intOrNull2;
            if (iIntValue != 90 && iIntValue != 270) {
                intOrNull2 = intOrNull3;
            }
            if (num != null && intOrNull2 != null) {
                str = num + " x " + intOrNull2;
            }
            mediaMetadataRetriever.release();
            return str;
        } catch (Exception unused) {
            mediaMetadataRetriever.release();
            return null;
        } catch (Throwable th4) {
            mediaMetadataRetriever.release();
            throw th4;
        }
    }

    /* renamed from: d */
    public static /* synthetic */ String m204987d(Context context, Uri uri, MediaMetadataRetriever mediaMetadataRetriever, int i14, Object obj) {
        if ((i14 & 4) != 0) {
            mediaMetadataRetriever = null;
        }
        return m204986c(context, uri, mediaMetadataRetriever);
    }

    @NotNull
    /* renamed from: e */
    public static final String m204988e(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String extensionFromMimeType = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        if (extensionFromMimeType != null) {
            String lowerCase = extensionFromMimeType.toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (lowerCase != null) {
                return lowerCase;
            }
        }
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        String lowerCase2 = StringsKt.m130324f1(string, '.', "").toLowerCase(Locale.ROOT);
        Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
        return lowerCase2;
    }

    /* renamed from: f */
    public static final double m204989f(@NotNull Context context, @NotNull Uri uri) throws IOException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
        if (parcelFileDescriptorOpenFileDescriptor == null) {
            return MapConstants.DEFAULT_COORDINATE;
        }
        long statSize = parcelFileDescriptorOpenFileDescriptor.getStatSize();
        parcelFileDescriptorOpenFileDescriptor.close();
        return statSize / 1048576.0d;
    }

    /* renamed from: g */
    public static final boolean m204990g(@NotNull AffiliatesVideoLengthValidation videoValidDurationValidationFragment, @NotNull Context context, @NotNull Uri uri, MediaMetadataRetriever mediaMetadataRetriever) throws SecurityException, IOException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(videoValidDurationValidationFragment, "videoValidDurationValidationFragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (mediaMetadataRetriever == null) {
            mediaMetadataRetriever = new MediaMetadataRetriever();
        }
        mediaMetadataRetriever.setDataSource(context, uri);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
        Long lQ = strExtractMetadata != null ? StringsKt.m130275q(strExtractMetadata) : null;
        mediaMetadataRetriever.release();
        Long lValueOf = lQ != null ? Long.valueOf(lQ.longValue() / 1000) : null;
        int maxLengthInSeconds = videoValidDurationValidationFragment.getMaxLengthInSeconds();
        int minLengthInSeconds = videoValidDurationValidationFragment.getMinLengthInSeconds();
        if (lValueOf != null) {
            return C41123b.m123987y(new IntRange(minLengthInSeconds, maxLengthInSeconds), lValueOf.longValue());
        }
        return false;
    }

    /* renamed from: h */
    public static /* synthetic */ boolean m204991h(AffiliatesVideoLengthValidation affiliatesVideoLengthValidation, Context context, Uri uri, MediaMetadataRetriever mediaMetadataRetriever, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            mediaMetadataRetriever = null;
        }
        return m204990g(affiliatesVideoLengthValidation, context, uri, mediaMetadataRetriever);
    }

    /* renamed from: i */
    public static final boolean m204992i(@NotNull AffiliatesFileSizeValidation videoValidSizeValidationFragment, @NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(videoValidSizeValidationFragment, "videoValidSizeValidationFragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return m204989f(context, uri) <= ((double) videoValidSizeValidationFragment.getSizeInMb());
    }

    /* renamed from: j */
    public static final boolean m204993j(@NotNull AffiliatesFileFormatValidation videoValidFormatValidationFragment, @NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(videoValidFormatValidationFragment, "videoValidFormatValidationFragment");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strM204988e = m204988e(context, uri);
        List<String> listM118751a = videoValidFormatValidationFragment.m118751a();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM118751a, 10));
        Iterator<T> it = listM118751a.iterator();
        while (it.hasNext()) {
            String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            arrayList.add(lowerCase);
        }
        return arrayList.contains(strM204988e);
    }

    /* renamed from: k */
    public static final boolean m204994k(@NotNull AffiliatesVideoAspectRatioValidation aspectRatioValidation, @NotNull Context context, @NotNull Uri uri, MediaMetadataRetriever mediaMetadataRetriever) throws SecurityException, IOException, IllegalArgumentException {
        Integer intOrNull;
        Intrinsics.checkNotNullParameter(aspectRatioValidation, "aspectRatioValidation");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (mediaMetadataRetriever == null) {
            mediaMetadataRetriever = new MediaMetadataRetriever();
        }
        mediaMetadataRetriever.setDataSource(context, uri);
        String strExtractMetadata = mediaMetadataRetriever.extractMetadata(18);
        Float fValueOf = null;
        Float fM130397n = strExtractMetadata != null ? C41404j.m130397n(strExtractMetadata) : null;
        String strExtractMetadata2 = mediaMetadataRetriever.extractMetadata(19);
        Float fM130397n2 = strExtractMetadata2 != null ? C41404j.m130397n(strExtractMetadata2) : null;
        String strExtractMetadata3 = mediaMetadataRetriever.extractMetadata(24);
        int iIntValue = (strExtractMetadata3 == null || (intOrNull = StringsKt.toIntOrNull(strExtractMetadata3)) == null) ? 0 : intOrNull.intValue();
        Float f14 = (iIntValue == 90 || iIntValue == 270) ? fM130397n2 : fM130397n;
        if (iIntValue != 90 && iIntValue != 270) {
            fM130397n = fM130397n2;
        }
        mediaMetadataRetriever.release();
        float aspectRatio = (float) aspectRatioValidation.getAspectRatio();
        if (f14 != null) {
            fValueOf = Float.valueOf(f14.floatValue() / (fM130397n != null ? fM130397n.floatValue() : 1.0f));
        }
        return Intrinsics.m123808c(fValueOf, aspectRatio);
    }

    /* renamed from: l */
    public static /* synthetic */ boolean m204995l(AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation, Context context, Uri uri, MediaMetadataRetriever mediaMetadataRetriever, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            mediaMetadataRetriever = null;
        }
        return m204994k(affiliatesVideoAspectRatioValidation, context, uri, mediaMetadataRetriever);
    }
}
