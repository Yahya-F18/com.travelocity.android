package p804z9;

import android.net.Uri;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LottieCompositionSpec.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0006\u0002\u0003\u0004\u0005\u0006\u0007\u0082\u0001\u0006\b\t\n\u000b\f\r¨\u0006\u000e"}, m122960d2 = {"Lz9/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "Lz9/k$e;", "Lz9/k$f;", "Lz9/k$c;", "Lz9/k$a;", "Lz9/k$d;", "Lz9/k$b;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: z9.k */
/* loaded from: classes12.dex */
public interface InterfaceC86942k {

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lz9/k$a;", "Lz9/k;", "", "assetName", "b", "(Ljava/lang/String;)Ljava/lang/String;", "e", "", "d", "(Ljava/lang/String;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAssetName", "()Ljava/lang/String;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$a */
    public static final class a implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String assetName;

        public /* synthetic */ a(String str) {
            this.assetName = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ a m272854a(String str) {
            return new a(str);
        }

        @NotNull
        /* renamed from: b */
        public static String m272855b(@NotNull String assetName) {
            Intrinsics.checkNotNullParameter(assetName, "assetName");
            return assetName;
        }

        /* renamed from: c */
        public static boolean m272856c(String str, Object obj) {
            return (obj instanceof a) && Intrinsics.m123810e(str, ((a) obj).getAssetName());
        }

        /* renamed from: d */
        public static int m272857d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m272858e(String str) {
            return "Asset(assetName=" + str + ')';
        }

        public boolean equals(Object obj) {
            return m272856c(this.assetName, obj);
        }

        /* renamed from: f, reason: from getter */
        public final /* synthetic */ String getAssetName() {
            return this.assetName;
        }

        public int hashCode() {
            return m272857d(this.assetName);
        }

        public String toString() {
            return m272858e(this.assetName);
        }
    }

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0011\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u000b\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\u0088\u0001\u0011\u0092\u0001\u00020\rø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0012"}, m122960d2 = {"Lz9/k$b;", "Lz9/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/net/Uri;)Ljava/lang/String;", "", "b", "(Landroid/net/Uri;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/net/Uri;Ljava/lang/Object;)Z", "Landroid/net/Uri;", "Landroid/net/Uri;", "getUri", "()Landroid/net/Uri;", "uri", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$b */
    public static final class b implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final Uri uri;

        /* renamed from: a */
        public static boolean m272860a(Uri uri, Object obj) {
            return (obj instanceof b) && Intrinsics.m123810e(uri, ((b) obj).getUri());
        }

        /* renamed from: b */
        public static int m272861b(Uri uri) {
            return uri.hashCode();
        }

        /* renamed from: c */
        public static String m272862c(Uri uri) {
            return "ContentProvider(uri=" + uri + ')';
        }

        /* renamed from: d, reason: from getter */
        public final /* synthetic */ Uri getUri() {
            return this.uri;
        }

        public boolean equals(Object obj) {
            return m272860a(this.uri, obj);
        }

        public int hashCode() {
            return m272861b(this.uri);
        }

        public String toString() {
            return m272862c(this.uri);
        }
    }

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0088\u0001\u0010\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m122960d2 = {"Lz9/k$c;", "Lz9/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/lang/String;", "getFileName", "()Ljava/lang/String;", "fileName", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$c */
    public static final class c implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String fileName;

        /* renamed from: a */
        public static boolean m272864a(String str, Object obj) {
            return (obj instanceof c) && Intrinsics.m123810e(str, ((c) obj).getFileName());
        }

        /* renamed from: b */
        public static int m272865b(String str) {
            return str.hashCode();
        }

        /* renamed from: c */
        public static String m272866c(String str) {
            return "File(fileName=" + str + ')';
        }

        /* renamed from: d, reason: from getter */
        public final /* synthetic */ String getFileName() {
            return this.fileName;
        }

        public boolean equals(Object obj) {
            return m272864a(this.fileName, obj);
        }

        public int hashCode() {
            return m272865b(this.fileName);
        }

        public String toString() {
            return m272866c(this.fileName);
        }
    }

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001J\u0010\u0010\u0003\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bHÖ\u0003¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0010\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\u000e\u0010\u000f\u0088\u0001\u0010\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, m122960d2 = {"Lz9/k$d;", "Lz9/k;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;)Ljava/lang/String;", "", "b", "(Ljava/lang/String;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJsonString", "()Ljava/lang/String;", "jsonString", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$d */
    public static final class d implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String jsonString;

        /* renamed from: a */
        public static boolean m272868a(String str, Object obj) {
            return (obj instanceof d) && Intrinsics.m123810e(str, ((d) obj).getJsonString());
        }

        /* renamed from: b */
        public static int m272869b(String str) {
            return str.hashCode();
        }

        /* renamed from: c */
        public static String m272870c(String str) {
            return "JsonString(jsonString=" + str + ')';
        }

        /* renamed from: d, reason: from getter */
        public final /* synthetic */ String getJsonString() {
            return this.jsonString;
        }

        public boolean equals(Object obj) {
            return m272868a(this.jsonString, obj);
        }

        public int hashCode() {
            return m272869b(this.jsonString);
        }

        public String toString() {
            return m272870c(this.jsonString);
        }
    }

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0012\u0012\u0006\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0005J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lz9/k$f;", "Lz9/k;", "", "url", "b", "(Ljava/lang/String;)Ljava/lang/String;", "e", "", "d", "(Ljava/lang/String;)I", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getUrl", "()Ljava/lang/String;", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$f */
    public static final class f implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String url;

        public /* synthetic */ f(String str) {
            this.url = str;
        }

        /* renamed from: a */
        public static final /* synthetic */ f m272878a(String str) {
            return new f(str);
        }

        @NotNull
        /* renamed from: b */
        public static String m272879b(@NotNull String url) {
            Intrinsics.checkNotNullParameter(url, "url");
            return url;
        }

        /* renamed from: c */
        public static boolean m272880c(String str, Object obj) {
            return (obj instanceof f) && Intrinsics.m123810e(str, ((f) obj).getUrl());
        }

        /* renamed from: d */
        public static int m272881d(String str) {
            return str.hashCode();
        }

        /* renamed from: e */
        public static String m272882e(String str) {
            return "Url(url=" + str + ')';
        }

        public boolean equals(Object obj) {
            return m272880c(this.url, obj);
        }

        /* renamed from: f, reason: from getter */
        public final /* synthetic */ String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return m272881d(this.url);
        }

        public String toString() {
            return m272882e(this.url);
        }
    }

    /* compiled from: LottieCompositionSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087@\u0018\u00002\u00020\u0001B\u0014\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\u0005J\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\u0088\u0001\u0003\u0092\u0001\u00020\u0002ø\u0001\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0013"}, m122960d2 = {"Lz9/k$e;", "Lz9/k;", "", "resId", "b", "(I)I", "", "e", "(I)Ljava/lang/String;", "d", "", "other", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILjava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getResId", "()I", "lottie-compose_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    @JvmInline
    /* renamed from: z9.k$e */
    public static final class e implements InterfaceC86942k {

        /* renamed from: a, reason: from kotlin metadata */
        public final int resId;

        public /* synthetic */ e(int i14) {
            this.resId = i14;
        }

        /* renamed from: a */
        public static final /* synthetic */ e m272872a(int i14) {
            return new e(i14);
        }

        /* renamed from: c */
        public static boolean m272874c(int i14, Object obj) {
            return (obj instanceof e) && i14 == ((e) obj).getResId();
        }

        /* renamed from: d */
        public static int m272875d(int i14) {
            return Integer.hashCode(i14);
        }

        /* renamed from: e */
        public static String m272876e(int i14) {
            return "RawRes(resId=" + i14 + ')';
        }

        public boolean equals(Object obj) {
            return m272874c(this.resId, obj);
        }

        /* renamed from: f, reason: from getter */
        public final /* synthetic */ int getResId() {
            return this.resId;
        }

        public int hashCode() {
            return m272875d(this.resId);
        }

        public String toString() {
            return m272876e(this.resId);
        }

        /* renamed from: b */
        public static int m272873b(int i14) {
            return i14;
        }
    }
}
