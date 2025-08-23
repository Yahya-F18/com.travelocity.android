package kotlin;

import android.content.ContentResolver;
import android.content.Context;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.ThumbnailUtils;
import android.net.Uri;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import k22.C38627f;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.p385io.CloseableKt;
import okhttp3.MediaType;
import okhttp3.RequestBody;
import org.jetbrains.annotations.NotNull;
import p378kc.AffiliatesFileFormatValidation;
import p378kc.AffiliatesFileSizeValidation;
import p378kc.AffiliatesFileUploadValidationBannerFragment;
import p378kc.AffiliatesMultiValidationFailureErrorFragment;
import p378kc.AffiliatesVideoAspectRatioValidation;
import p378kc.AffiliatesVideoDimensionsValidation;
import p378kc.AffiliatesVideoLengthValidation;
import p378kc.AffiliatesVideoUploadHomeScreenFragment;

/* compiled from: AffiliateUploadVideoUtils.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0019\u0010\t\u001a\u00020\b*\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\u0013\u001a\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u00102\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0013\u0010\u0014\u001a1\u0010\u0016\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0012\u0018\u00010\u000b2\u0006\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0016\u0010\u0017\u001a)\u0010\u001a\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0012\u0006\u0012\u0004\u0018\u00010\u00110\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Landroid/content/Context;", "context", "Landroid/net/Uri;", "uri", "Landroid/graphics/Bitmap;", "b", "(Landroid/content/Context;Landroid/net/Uri;)Landroid/graphics/Bitmap;", "Landroid/content/ContentResolver;", "Lokhttp3/RequestBody;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/content/ContentResolver;Landroid/net/Uri;)Lokhttp3/RequestBody;", "", "Lkc/yv$c;", "fileValidations", "Lkc/yv$e;", "multiValidationFailureErrorFragment", "", "", "", "d", "(Landroid/net/Uri;Landroid/content/Context;Ljava/util/List;Lkc/yv$e;)Ljava/util/Map;", "fileValidation", "e", "(Lkc/yv$c;Landroid/content/Context;Landroid/net/Uri;)Ljava/util/List;", "fragment", "Lkotlin/Pair;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)Lkotlin/Pair;", "affiliate_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rj1.s1 */
/* loaded from: classes18.dex */
public final class C65578s1 {
    /* renamed from: a */
    public static final Pair<String, String> m205116a(Object obj) {
        if (obj instanceof AffiliatesFileSizeValidation) {
            AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment = ((AffiliatesFileSizeValidation) obj).getBanner().getAffiliatesFileUploadValidationBannerFragment();
            return TuplesKt.m122991a(affiliatesFileUploadValidationBannerFragment.getHeading(), affiliatesFileUploadValidationBannerFragment.getMessage());
        }
        if (obj instanceof AffiliatesFileFormatValidation) {
            AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment2 = ((AffiliatesFileFormatValidation) obj).getBanner().getAffiliatesFileUploadValidationBannerFragment();
            return TuplesKt.m122991a(affiliatesFileUploadValidationBannerFragment2.getHeading(), affiliatesFileUploadValidationBannerFragment2.getMessage());
        }
        if (obj instanceof AffiliatesVideoLengthValidation) {
            AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment3 = ((AffiliatesVideoLengthValidation) obj).getBanner().getAffiliatesFileUploadValidationBannerFragment();
            return TuplesKt.m122991a(affiliatesFileUploadValidationBannerFragment3.getHeading(), affiliatesFileUploadValidationBannerFragment3.getMessage());
        }
        if (obj instanceof AffiliatesVideoDimensionsValidation) {
            AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment4 = ((AffiliatesVideoDimensionsValidation) obj).getBanner().getAffiliatesFileUploadValidationBannerFragment();
            return TuplesKt.m122991a(affiliatesFileUploadValidationBannerFragment4.getHeading(), affiliatesFileUploadValidationBannerFragment4.getMessage());
        }
        if (!(obj instanceof AffiliatesVideoAspectRatioValidation)) {
            return TuplesKt.m122991a(null, null);
        }
        AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment5 = ((AffiliatesVideoAspectRatioValidation) obj).getBanner().getAffiliatesFileUploadValidationBannerFragment();
        return TuplesKt.m122991a(affiliatesFileUploadValidationBannerFragment5.getHeading(), affiliatesFileUploadValidationBannerFragment5.getMessage());
    }

    /* renamed from: b */
    public static final Bitmap m205117b(@NotNull Context context, @NotNull Uri uri) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String[] strArr = {"_data"};
        Cursor cursorQuery = context.getContentResolver().query(uri, strArr, null, null, null);
        if (cursorQuery != null) {
            cursorQuery.moveToFirst();
        }
        Integer numValueOf = cursorQuery != null ? Integer.valueOf(cursorQuery.getColumnIndex(strArr[0])) : null;
        String string = numValueOf != null ? cursorQuery.getString(numValueOf.intValue()) : null;
        if (cursorQuery != null) {
            cursorQuery.close();
        }
        if (string != null) {
            return ThumbnailUtils.createVideoThumbnail(string, 2);
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public static final RequestBody m205118c(@NotNull ContentResolver contentResolver, @NotNull Uri uri) {
        long j14;
        Intrinsics.checkNotNullParameter(contentResolver, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String type = contentResolver.getType(uri);
        MediaType mediaType = type != null ? MediaType.INSTANCE.parse(type) : null;
        Cursor cursorQuery = contentResolver.query(uri, null, null, null, null);
        if (cursorQuery != null) {
            try {
                int columnIndex = cursorQuery.getColumnIndex("_size");
                cursorQuery.moveToFirst();
                j14 = cursorQuery.getLong(columnIndex);
                CloseableKt.m123703a(cursorQuery, null);
            } finally {
            }
        } else {
            j14 = -1;
        }
        return new C38627f(mediaType, contentResolver, uri, j14);
    }

    @NotNull
    /* renamed from: d */
    public static final Map<String, Object> m205119d(@NotNull Uri uri, @NotNull Context context, List<AffiliatesVideoUploadHomeScreenFragment.FileValidation> list, AffiliatesVideoUploadHomeScreenFragment.MultiValidationFailureError multiValidationFailureError) {
        AffiliatesMultiValidationFailureErrorFragment affiliatesMultiValidationFailureErrorFragment;
        AffiliatesMultiValidationFailureErrorFragment.Banner banner;
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(context, "context");
        AffiliatesFileUploadValidationBannerFragment affiliatesFileUploadValidationBannerFragment = (multiValidationFailureError == null || (affiliatesMultiValidationFailureErrorFragment = multiValidationFailureError.getAffiliatesMultiValidationFailureErrorFragment()) == null || (banner = affiliatesMultiValidationFailureErrorFragment.getBanner()) == null) ? null : banner.getAffiliatesFileUploadValidationBannerFragment();
        String message = affiliatesFileUploadValidationBannerFragment != null ? affiliatesFileUploadValidationBannerFragment.getMessage() : null;
        String heading = affiliatesFileUploadValidationBannerFragment != null ? affiliatesFileUploadValidationBannerFragment.getHeading() : null;
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                List<Object> listM205120e = m205120e((AffiliatesVideoUploadHomeScreenFragment.FileValidation) it.next(), context, uri);
                if (listM205120e != null) {
                    arrayList.addAll(listM205120e);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return C41077t.m123590j();
        }
        Object obj = multiValidationFailureError;
        if (arrayList.size() < 2 || message == null) {
            Object objFirstOrNull = CollectionsKt.firstOrNull(arrayList);
            Pair<String, String> pairM205116a = m205116a(objFirstOrNull);
            String strM122967a = pairM205116a.m122967a();
            String strM122968b = pairM205116a.m122968b();
            heading = strM122967a == null ? "" : strM122967a;
            if (strM122968b == null) {
                message = "";
                obj = objFirstOrNull;
            } else {
                message = strM122968b;
                obj = objFirstOrNull;
            }
        } else if (heading == null) {
            heading = "";
            obj = multiValidationFailureError;
        }
        return C41077t.m123594n(TuplesKt.m122991a("heading", heading), TuplesKt.m122991a("errors", message), TuplesKt.m122991a("fragments", obj));
    }

    /* renamed from: e */
    public static final List<Object> m205120e(AffiliatesVideoUploadHomeScreenFragment.FileValidation fileValidation, Context context, Uri uri) {
        Context context2;
        Uri uri2;
        ArrayList arrayList = new ArrayList();
        AffiliatesFileSizeValidation affiliatesFileSizeValidation = fileValidation.getAffiliatesFileUploadValidationFragment().getAffiliatesFileSizeValidation();
        if (affiliatesFileSizeValidation != null && !C65520f3.m204992i(affiliatesFileSizeValidation, context, uri)) {
            arrayList.add(affiliatesFileSizeValidation);
        }
        AffiliatesFileFormatValidation affiliatesFileFormatValidation = fileValidation.getAffiliatesFileUploadValidationFragment().getAffiliatesFileFormatValidation();
        if (affiliatesFileFormatValidation != null && !C65520f3.m204993j(affiliatesFileFormatValidation, context, uri)) {
            arrayList.add(affiliatesFileFormatValidation);
        }
        AffiliatesVideoLengthValidation affiliatesVideoLengthValidation = fileValidation.getAffiliatesFileUploadValidationFragment().getAffiliatesVideoLengthValidation();
        if (affiliatesVideoLengthValidation != null) {
            uri2 = uri;
            context2 = context;
            if (!C65520f3.m204991h(affiliatesVideoLengthValidation, context, uri, null, 8, null)) {
                arrayList.add(affiliatesVideoLengthValidation);
            }
        } else {
            context2 = context;
            uri2 = uri;
        }
        AffiliatesVideoDimensionsValidation affiliatesVideoDimensionsValidation = fileValidation.getAffiliatesFileUploadValidationFragment().getAffiliatesVideoDimensionsValidation();
        if (affiliatesVideoDimensionsValidation != null && !C65520f3.m204985b(affiliatesVideoDimensionsValidation, context2, uri2, null, 8, null)) {
            arrayList.add(affiliatesVideoDimensionsValidation);
        }
        AffiliatesVideoAspectRatioValidation affiliatesVideoAspectRatioValidation = fileValidation.getAffiliatesFileUploadValidationFragment().getAffiliatesVideoAspectRatioValidation();
        if (affiliatesVideoAspectRatioValidation != null && !C65520f3.m204995l(affiliatesVideoAspectRatioValidation, context2, uri2, null, 8, null)) {
            arrayList.add(affiliatesVideoAspectRatioValidation);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return arrayList;
    }
}
