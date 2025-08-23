package kotlin;

import android.content.Context;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.ParcelFileDescriptor;
import android.webkit.MimeTypeMap;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p222ey.DimensionsFragment;
import p222ey.UIBannerFragment;
import p222ey.UniversalProfileAvatarChangeComponentFragment;
import p222ey.UniversalProfileErrorSummaryFragment;

/* compiled from: ImageHelper.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a+\u0010\n\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a%\u0010\u000e\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f\u001a%\u0010\u0010\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u0010\u0010\u000f\u001a'\u0010\u0015\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u0017\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f¢\u0006\u0004\b\u0017\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001f\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u001dH\u0000¢\u0006\u0004\b\u001f\u0010 \u001a/\u0010#\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\"\u001a\u00020!2\u0006\u0010\u0019\u001a\u00020\u0018H\u0000¢\u0006\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "", "b", "(Landroid/content/Context;Landroid/net/Uri;)Ljava/lang/String;", "", "acceptedFileFormats", "", PhoneLaunchActivity.TAG, "(Landroid/content/Context;Landroid/net/Uri;Ljava/util/List;)Z", "", "limitInMB", "d", "(Landroid/content/Context;Landroid/net/Uri;D)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/io/InputStream;", "inputStream", OTUXParamsKeys.OT_UX_HEIGHT, OTUXParamsKeys.OT_UX_WIDTH, "h", "(Ljava/io/InputStream;DD)Z", "g", "Ley/s;", "changeSection", "Lpw1/e1;", "i", "(Landroid/content/Context;Landroid/net/Uri;Ley/s;)Lpw1/e1;", "Ley/q3;", "errorSummary", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ley/q3;)Lpw1/e1;", "Lpw1/k;", "viewModel", "e", "(Landroid/net/Uri;Landroid/content/Context;Lpw1/k;Ley/s;)Z", "customer-profile_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw1.t2 */
/* loaded from: classes18.dex */
public final class C61310t2 {
    @NotNull
    /* renamed from: a */
    public static final AvatarValidationState m191422a(@NotNull UniversalProfileErrorSummaryFragment errorSummary) {
        String token;
        Icon icon;
        Intrinsics.checkNotNullParameter(errorSummary, "errorSummary");
        UIBannerFragment uIBannerFragment = errorSummary.getSummary().getUIBannerFragment();
        String message = uIBannerFragment.getMessage();
        UIBannerFragment.Icon icon2 = uIBannerFragment.getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null || (token = icon.getToken()) == null) {
            token = "icon__warning";
        }
        return new AvatarValidationState(message, true, token, null, 8, null);
    }

    /* renamed from: b */
    public static final String m191423b(@NotNull Context context, @NotNull Uri uri) {
        String fileExtensionFromUrl;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        if (Intrinsics.m123810e(uri.getScheme(), "content")) {
            fileExtensionFromUrl = MimeTypeMap.getSingleton().getExtensionFromMimeType(context.getContentResolver().getType(uri));
        } else {
            String path = uri.getPath();
            fileExtensionFromUrl = MimeTypeMap.getFileExtensionFromUrl(Uri.fromFile(path != null ? new File(path) : null).toString());
        }
        System.out.println((Object) ("File type: " + fileExtensionFromUrl));
        return fileExtensionFromUrl;
    }

    /* renamed from: c */
    public static final boolean m191424c(@NotNull Context context, @NotNull Uri uri, double d14) throws IOException {
        Double dValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            dValueOf = (parcelFileDescriptorOpenFileDescriptor != null ? Long.valueOf(parcelFileDescriptorOpenFileDescriptor.getStatSize()) : null) != null ? Double.valueOf(r1.longValue() / 1048576.0d) : null;
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
            }
        } catch (FileNotFoundException unused) {
        }
        return dValueOf != null && dValueOf.doubleValue() < d14;
    }

    /* renamed from: d */
    public static final boolean m191425d(@NotNull Context context, @NotNull Uri uri, double d14) throws IOException {
        Double dValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = context.getContentResolver().openFileDescriptor(uri, "r");
            dValueOf = (parcelFileDescriptorOpenFileDescriptor != null ? Long.valueOf(parcelFileDescriptorOpenFileDescriptor.getStatSize()) : null) != null ? Double.valueOf(r1.longValue() / 1048576.0d) : null;
            if (parcelFileDescriptorOpenFileDescriptor != null) {
                parcelFileDescriptorOpenFileDescriptor.close();
            }
        } catch (FileNotFoundException unused) {
        }
        return dValueOf != null && dValueOf.doubleValue() > d14;
    }

    /* renamed from: e */
    public static final boolean m191426e(@NotNull Uri uri, @NotNull Context context, @NotNull C61262k viewModel, @NotNull UniversalProfileAvatarChangeComponentFragment changeSection) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(changeSection, "changeSection");
        AvatarValidationState avatarValidationStateM191430i = m191430i(context, uri, changeSection);
        if (!avatarValidationStateM191430i.getIsShowErrorBanner()) {
            return true;
        }
        viewModel.m191283b4(avatarValidationStateM191430i);
        return false;
    }

    /* renamed from: f */
    public static final boolean m191427f(@NotNull Context context, @NotNull Uri uri, @NotNull List<String> acceptedFileFormats) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(acceptedFileFormats, "acceptedFileFormats");
        return CollectionsKt.m123339k0(acceptedFileFormats, m191423b(context, uri));
    }

    /* renamed from: g */
    public static final boolean m191428g(InputStream inputStream, double d14, double d15) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeStream(inputStream, null, options);
            return ((double) options.outHeight) >= d14 && ((double) options.outWidth) >= d15;
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    /* renamed from: h */
    public static final boolean m191429h(InputStream inputStream, double d14, double d15) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        try {
            BitmapFactory.decodeStream(inputStream, null, options);
            return ((double) options.outHeight) <= d14 && ((double) options.outWidth) <= d15;
        } catch (IllegalArgumentException unused) {
            return true;
        }
    }

    @NotNull
    /* renamed from: i */
    public static final AvatarValidationState m191430i(@NotNull Context context, @NotNull Uri uri, @NotNull UniversalProfileAvatarChangeComponentFragment changeSection) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(changeSection, "changeSection");
        try {
            InputStream inputStreamOpenInputStream = context.getContentResolver().openInputStream(uri);
            UniversalProfileAvatarChangeComponentFragment.AcceptedFileFormatsValidation acceptedFileFormatsValidation = changeSection.getAcceptedFileFormatsValidation();
            UniversalProfileAvatarChangeComponentFragment.MinImageDimensionsValidation minImageDimensionsValidation = changeSection.getMinImageDimensionsValidation();
            DimensionsFragment dimensionsFragment = minImageDimensionsValidation.getImageDimensions().getDimensionsFragment();
            UniversalProfileAvatarChangeComponentFragment.MinFileSizeValidation minFileSizeValidation = changeSection.getMinFileSizeValidation();
            return !m191427f(context, uri, acceptedFileFormatsValidation.m77260b()) ? m191422a(acceptedFileFormatsValidation.getErrorSummary().getUniversalProfileErrorSummaryFragment()) : (minFileSizeValidation == null || m191425d(context, uri, minFileSizeValidation.getSizeInMb())) ? m191429h(inputStreamOpenInputStream, dimensionsFragment.getHeight(), dimensionsFragment.getWidth()) ? m191422a(minImageDimensionsValidation.getErrorSummary().getUniversalProfileErrorSummaryFragment()) : new AvatarValidationState(null, false, null, null, 15, null) : m191422a(minFileSizeValidation.getErrorSummary().getUniversalProfileErrorSummaryFragment());
        } catch (FileNotFoundException unused) {
            return new AvatarValidationState(null, false, null, null, 15, null);
        }
    }
}
