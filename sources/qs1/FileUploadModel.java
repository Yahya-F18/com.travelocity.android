package qs1;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import androidx.core.content.FileProvider;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.shareduicomponents.communicationcenter.C9130R;
import io.ably.lib.transport.Defaults;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import ke.ClientSideAnalytics;
import ke.ClientSideImpressionEventAnalytics;
import ke.UiSecondaryButton;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import p699wb.CommunicationCenterConversationViewQuery;
import qr1.C62963h;
import qs1.FileUploadModel;
import re.FileUploadSection;
import re.FileUploadValidation;
import s72.C68042r;
import tz2.InterfaceC74590v;

/* compiled from: FileUploadModel.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b!\b\u0081\b\u0018\u0000 )2\u00020\u0001:\u00012B\u0093\u0001\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\b\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u0006\u0010\r\u001a\u00020\u0004\u0012\u0006\u0010\u000e\u001a\u00020\u0004\u0012\u0006\u0010\u000f\u001a\u00020\u0004\u0012\u0006\u0010\u0010\u001a\u00020\u0004\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\u0016B\u0019\b\u0016\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u0015\u0010\u001bBU\b\u0012\u0012\u0006\u0010\u0018\u001a\u00020\u0017\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u001e\u0012\f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\b\u0012\u000e\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b¢\u0006\u0004\b\u0015\u0010\"J\u0011\u0010#\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b#\u0010$J\u0015\u0010'\u001a\u0004\u0018\u00010&*\u00020%H\u0000¢\u0006\u0004\b'\u0010(J\u0015\u0010)\u001a\u0004\u0018\u00010&*\u00020%H\u0000¢\u0006\u0004\b)\u0010(J\u0011\u0010*\u001a\u0004\u0018\u00010\u0013H\u0000¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010-\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00062\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u0010.R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010,R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b#\u00108\u001a\u0004\b9\u0010:R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b;\u0010=R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b>\u0010<\u001a\u0004\b>\u0010=R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\b8\u0006¢\u0006\f\n\u0004\b?\u0010<\u001a\u0004\b?\u0010=R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b@\u0010.R\u0017\u0010\r\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b9\u00106\u001a\u0004\bA\u0010,R\u0017\u0010\u000e\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bA\u00106\u001a\u0004\bB\u0010,R\u0017\u0010\u000f\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\bC\u00106\u001a\u0004\bC\u0010,R\u0017\u0010\u0010\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\bD\u0010,R\u001f\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bD\u0010<\u001a\u0004\bE\u0010=R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b*\u0010<\u001a\u0004\bF\u0010=¨\u0006G"}, m122960d2 = {"Lqs1/r;", "", "", "buttonIconResource", "", "iconContentDescription", "", "enabled", "", "allowedFileMimeTypes", "allowedImageMimeTypes", "allowedVideoMimeTypes", "maxFileSize", "fileCountExceededMessage", "fileTypeUnsupportedMessage", "genericErrorMessage", "networkErrorMessage", "Lke/n;", "impressionAnalytics", "Lke/l;", "clickAnalytics", "<init>", "(ILjava/lang/String;ZLjava/util/List;Ljava/util/List;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "Landroid/content/Context;", "context", "Lwb/h$i;", "fileUploadSection", "(Landroid/content/Context;Lwb/h$i;)V", "Lke/c4;", "uploadButton", "", "allowedMimeTypes", "Lre/gv;", "validations", "(Landroid/content/Context;Lke/c4;Ljava/util/Set;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/l;", "Ltz2/v;", "", "o", "(Ltz2/v;)Lkotlin/Unit;", "n", "m", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "g", "b", "Ljava/lang/String;", "k", "Z", "h", "()Z", "d", "Ljava/util/List;", "()Ljava/util/List;", "e", PhoneLaunchActivity.TAG, "getMaxFileSize", "i", "getFileTypeUnsupportedMessage", "j", "l", "getImpressionAnalytics", "getClickAnalytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qs1.r, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class FileUploadModel {

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: o */
    public static final int f251373o = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int buttonIconResource;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String iconContentDescription;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final boolean enabled;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> allowedFileMimeTypes;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> allowedImageMimeTypes;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> allowedVideoMimeTypes;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int maxFileSize;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fileCountExceededMessage;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final String fileTypeUnsupportedMessage;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String genericErrorMessage;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final String networkErrorMessage;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<ClientSideImpressionEventAnalytics> impressionAnalytics;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final List<ClientSideAnalytics> clickAnalytics;

    /* compiled from: FileUploadModel.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u001eB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0007\u0010\bJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0011\u0010\bJ\u001d\u0010\u0016\u001a\u00020\u00152\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0012H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u0019\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0018\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001b\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001d\u001a\u00020\u00158\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001d\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lqs1/r$a;", "", "<init>", "()V", "", "mimeType", "", PhoneLaunchActivity.TAG, "(Ljava/lang/String;)Z", "Landroid/content/Context;", "context", "Ljava/io/File;", "file", "fileName", "Landroid/net/Uri;", "h", "(Landroid/content/Context;Ljava/io/File;Ljava/lang/String;)Landroid/net/Uri;", "g", "", "Lre/gv;", "validations", "", "e", "(Ljava/util/List;)I", "fileType", "d", "(Ljava/lang/String;)Ljava/lang/String;", "MAX_ALLOWED_ATTACHMENTS", "I", "MAX_FILE_SIZE", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qs1.r$a, reason: from kotlin metadata */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: FileUploadModel.kt */
        @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B*\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0017\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\b\u0006¢\u0006\u0004\b\b\u0010\tJ9\u0010\u000f\u001a\u00020\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\r\u001a\u00020\u00052\u0014\b\u0002\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R%\u0010\u0007\u001a\u0013\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0002\b\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001a¨\u0006\u001b"}, m122960d2 = {"Lqs1/r$a$a;", "", "", "typeName", "Lkotlin/Function1;", "Landroid/content/Context;", "Lkotlin/ExtensionFunctionType;", "getDefaultErrorMessage", "<init>", "(Ljava/lang/String;ILjava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", "Lre/gv;", "validations", "context", "replacement", Defaults.ABLY_VERSION_PARAM, "(Ljava/util/List;Landroid/content/Context;Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "d", "Ljava/lang/String;", "u", "()Ljava/lang/String;", "e", "Lkotlin/jvm/functions/Function1;", PhoneLaunchActivity.TAG, "g", "h", "i", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: qs1.r$a$a, reason: collision with other inner class name */
        public static final class EnumC90090a {

            /* renamed from: f */
            public static final EnumC90090a f251387f = new EnumC90090a("FILE_SIZE", 0, "MAX_SIZE", new Function1() { // from class: qs1.n
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileUploadModel.Companion.EnumC90090a.m196117q((Context) obj);
                }
            });

            /* renamed from: g */
            public static final EnumC90090a f251388g = new EnumC90090a("FILE_COUNT", 1, "MAX_TOTAL_FILE", new Function1() { // from class: qs1.o
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileUploadModel.Companion.EnumC90090a.m196118r((Context) obj);
                }
            });

            /* renamed from: h */
            public static final EnumC90090a f251389h = new EnumC90090a("FILE_TYPE", 2, "FILE_TYPE_UNSUPPORTED", new Function1() { // from class: qs1.p
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileUploadModel.Companion.EnumC90090a.m196119s((Context) obj);
                }
            });

            /* renamed from: i */
            public static final EnumC90090a f251390i = new EnumC90090a("GENERIC", 3, "GENERIC_ERROR", new Function1() { // from class: qs1.q
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return FileUploadModel.Companion.EnumC90090a.m196120t((Context) obj);
                }
            });

            /* renamed from: j */
            public static final /* synthetic */ EnumC90090a[] f251391j;

            /* renamed from: k */
            public static final /* synthetic */ EnumEntries f251392k;

            /* renamed from: d, reason: from kotlin metadata */
            @NotNull
            public final String typeName;

            /* renamed from: e, reason: from kotlin metadata */
            @NotNull
            public final Function1<Context, String> getDefaultErrorMessage;

            static {
                EnumC90090a[] enumC90090aArrM196116p = m196116p();
                f251391j = enumC90090aArrM196116p;
                f251392k = EnumEntriesKt.m123683a(enumC90090aArrM196116p);
            }

            public EnumC90090a(String str, int i14, String str2, Function1 function1) {
                this.typeName = str2;
                this.getDefaultErrorMessage = function1;
            }

            /* renamed from: p */
            public static final /* synthetic */ EnumC90090a[] m196116p() {
                return new EnumC90090a[]{f251387f, f251388g, f251389h, f251390i};
            }

            /* renamed from: q */
            public static final String m196117q(Context context) {
                Intrinsics.checkNotNullParameter(context, "<this>");
                String string = context.getString(C9130R.string.conversation_attachment_file_size_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            /* renamed from: r */
            public static final String m196118r(Context context) throws Resources.NotFoundException {
                Intrinsics.checkNotNullParameter(context, "<this>");
                String quantityString = context.getResources().getQuantityString(C9130R.plurals.conversation_attachment_file_count_error, 10, 10);
                Intrinsics.checkNotNullExpressionValue(quantityString, "getQuantityString(...)");
                return quantityString;
            }

            /* renamed from: s */
            public static final String m196119s(Context context) {
                Intrinsics.checkNotNullParameter(context, "<this>");
                String string = context.getString(C9130R.string.conversation_attachment_file_type_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            /* renamed from: t */
            public static final String m196120t(Context context) {
                Intrinsics.checkNotNullParameter(context, "<this>");
                String string = context.getString(C9130R.string.conversation_attachment_generic_upload_error);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }

            public static EnumC90090a valueOf(String str) {
                return (EnumC90090a) Enum.valueOf(EnumC90090a.class, str);
            }

            public static EnumC90090a[] values() {
                return (EnumC90090a[]) f251391j.clone();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* renamed from: w */
            public static /* synthetic */ String m196121w(EnumC90090a enumC90090a, List list, Context context, Function1 function1, int i14, Object obj) {
                if (obj != null) {
                    throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: resolveErrorMessage");
                }
                if ((i14 & 4) != 0) {
                    function1 = new Function1() { // from class: qs1.m
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return FileUploadModel.Companion.EnumC90090a.m196122x((String) obj2);
                        }
                    };
                }
                return enumC90090a.m196124v(list, context, function1);
            }

            /* renamed from: x */
            public static final String m196122x(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it;
            }

            @NotNull
            /* renamed from: u, reason: from getter */
            public final String getTypeName() {
                return this.typeName;
            }

            @NotNull
            /* renamed from: v */
            public final String m196124v(@NotNull List<FileUploadValidation> validations, @NotNull Context context, @NotNull Function1<? super String, String> replacement) {
                Object next;
                String errorHeader;
                String strInvoke;
                Intrinsics.checkNotNullParameter(validations, "validations");
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(replacement, "replacement");
                Iterator<T> it = validations.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (Intrinsics.m123810e(((FileUploadValidation) next).getType(), this.typeName)) {
                        break;
                    }
                }
                FileUploadValidation fileUploadValidation = (FileUploadValidation) next;
                return (fileUploadValidation == null || (errorHeader = fileUploadValidation.getErrorHeader()) == null || (strInvoke = replacement.invoke(errorHeader)) == null) ? this.getDefaultErrorMessage.invoke(context) : strInvoke;
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public final String m196106d(String fileType) {
            return !StringsKt.m130299T(fileType, '/', false, 2, null) ? MimeTypeMap.getSingleton().getMimeTypeFromExtension(fileType) : fileType;
        }

        /* renamed from: e */
        public final int m196107e(List<FileUploadValidation> validations) {
            Object next;
            Object next2;
            Integer maxSize;
            List<FileUploadValidation> list = validations;
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (Intrinsics.m123810e(((FileUploadValidation) next).getType(), EnumC90090a.f251387f.getTypeName())) {
                    break;
                }
            }
            FileUploadValidation fileUploadValidation = (FileUploadValidation) next;
            if (fileUploadValidation != null && (maxSize = fileUploadValidation.getMaxSize()) != null) {
                return maxSize.intValue();
            }
            Iterator<T> it4 = list.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                if (Intrinsics.m123810e(((FileUploadValidation) next2).getType(), EnumC90090a.f251388g.getTypeName())) {
                    break;
                }
            }
            FileUploadValidation fileUploadValidation2 = (FileUploadValidation) next2;
            Integer maxSize2 = fileUploadValidation2 != null ? fileUploadValidation2.getMaxSize() : null;
            if (maxSize2 != null) {
                return maxSize2.intValue();
            }
            return 10485760;
        }

        /* renamed from: f */
        public final boolean m196108f(@NotNull String mimeType) {
            Intrinsics.checkNotNullParameter(mimeType, "mimeType");
            return C41405k.m130413P(mimeType, "image/", false, 2, null);
        }

        /* renamed from: g */
        public final boolean m196109g(String mimeType) {
            return C41405k.m130413P(mimeType, "video/", false, 2, null);
        }

        @NotNull
        /* renamed from: h */
        public final Uri m196110h(@NotNull Context context, @NotNull File file, @NotNull String fileName) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(file, "file");
            Intrinsics.checkNotNullParameter(fileName, "fileName");
            try {
                return FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file, fileName);
            } catch (IllegalArgumentException unused) {
                return FileProvider.getUriForFile(context, context.getPackageName() + ".provider", file, fileName);
            }
        }

        public Companion() {
        }
    }

    public FileUploadModel(int i14, @NotNull String iconContentDescription, boolean z14, @NotNull List<String> allowedFileMimeTypes, @NotNull List<String> allowedImageMimeTypes, @NotNull List<String> allowedVideoMimeTypes, int i15, @NotNull String fileCountExceededMessage, @NotNull String fileTypeUnsupportedMessage, @NotNull String genericErrorMessage, @NotNull String networkErrorMessage, List<ClientSideImpressionEventAnalytics> list, List<ClientSideAnalytics> list2) {
        Intrinsics.checkNotNullParameter(iconContentDescription, "iconContentDescription");
        Intrinsics.checkNotNullParameter(allowedFileMimeTypes, "allowedFileMimeTypes");
        Intrinsics.checkNotNullParameter(allowedImageMimeTypes, "allowedImageMimeTypes");
        Intrinsics.checkNotNullParameter(allowedVideoMimeTypes, "allowedVideoMimeTypes");
        Intrinsics.checkNotNullParameter(fileCountExceededMessage, "fileCountExceededMessage");
        Intrinsics.checkNotNullParameter(fileTypeUnsupportedMessage, "fileTypeUnsupportedMessage");
        Intrinsics.checkNotNullParameter(genericErrorMessage, "genericErrorMessage");
        Intrinsics.checkNotNullParameter(networkErrorMessage, "networkErrorMessage");
        this.buttonIconResource = i14;
        this.iconContentDescription = iconContentDescription;
        this.enabled = z14;
        this.allowedFileMimeTypes = allowedFileMimeTypes;
        this.allowedImageMimeTypes = allowedImageMimeTypes;
        this.allowedVideoMimeTypes = allowedVideoMimeTypes;
        this.maxFileSize = i15;
        this.fileCountExceededMessage = fileCountExceededMessage;
        this.fileTypeUnsupportedMessage = fileTypeUnsupportedMessage;
        this.genericErrorMessage = genericErrorMessage;
        this.networkErrorMessage = networkErrorMessage;
        this.impressionAnalytics = list;
        this.clickAnalytics = list2;
    }

    /* renamed from: b */
    public static final String m196089b(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return C41405k.m130407J(it, "100", "10", false, 4, null);
    }

    /* renamed from: c */
    public final ClientSideAnalytics m196090c() {
        List<ClientSideAnalytics> list = this.clickAnalytics;
        if (list != null) {
            return (ClientSideAnalytics) CollectionsKt.firstOrNull(list);
        }
        return null;
    }

    @NotNull
    /* renamed from: d */
    public final List<String> m196091d() {
        return this.allowedFileMimeTypes;
    }

    @NotNull
    /* renamed from: e */
    public final List<String> m196092e() {
        return this.allowedImageMimeTypes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FileUploadModel)) {
            return false;
        }
        FileUploadModel fileUploadModel = (FileUploadModel) other;
        return this.buttonIconResource == fileUploadModel.buttonIconResource && Intrinsics.m123810e(this.iconContentDescription, fileUploadModel.iconContentDescription) && this.enabled == fileUploadModel.enabled && Intrinsics.m123810e(this.allowedFileMimeTypes, fileUploadModel.allowedFileMimeTypes) && Intrinsics.m123810e(this.allowedImageMimeTypes, fileUploadModel.allowedImageMimeTypes) && Intrinsics.m123810e(this.allowedVideoMimeTypes, fileUploadModel.allowedVideoMimeTypes) && this.maxFileSize == fileUploadModel.maxFileSize && Intrinsics.m123810e(this.fileCountExceededMessage, fileUploadModel.fileCountExceededMessage) && Intrinsics.m123810e(this.fileTypeUnsupportedMessage, fileUploadModel.fileTypeUnsupportedMessage) && Intrinsics.m123810e(this.genericErrorMessage, fileUploadModel.genericErrorMessage) && Intrinsics.m123810e(this.networkErrorMessage, fileUploadModel.networkErrorMessage) && Intrinsics.m123810e(this.impressionAnalytics, fileUploadModel.impressionAnalytics) && Intrinsics.m123810e(this.clickAnalytics, fileUploadModel.clickAnalytics);
    }

    @NotNull
    /* renamed from: f */
    public final List<String> m196093f() {
        return this.allowedVideoMimeTypes;
    }

    /* renamed from: g, reason: from getter */
    public final int getButtonIconResource() {
        return this.buttonIconResource;
    }

    /* renamed from: h, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((Integer.hashCode(this.buttonIconResource) * 31) + this.iconContentDescription.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31) + this.allowedFileMimeTypes.hashCode()) * 31) + this.allowedImageMimeTypes.hashCode()) * 31) + this.allowedVideoMimeTypes.hashCode()) * 31) + Integer.hashCode(this.maxFileSize)) * 31) + this.fileCountExceededMessage.hashCode()) * 31) + this.fileTypeUnsupportedMessage.hashCode()) * 31) + this.genericErrorMessage.hashCode()) * 31) + this.networkErrorMessage.hashCode()) * 31;
        List<ClientSideImpressionEventAnalytics> list = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<ClientSideAnalytics> list2 = this.clickAnalytics;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getFileCountExceededMessage() {
        return this.fileCountExceededMessage;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getGenericErrorMessage() {
        return this.genericErrorMessage;
    }

    @NotNull
    /* renamed from: k, reason: from getter */
    public final String getIconContentDescription() {
        return this.iconContentDescription;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final String getNetworkErrorMessage() {
        return this.networkErrorMessage;
    }

    /* renamed from: m */
    public final ClientSideAnalytics m196100m() {
        List<ClientSideAnalytics> list = this.clickAnalytics;
        if (list != null) {
            return (ClientSideAnalytics) CollectionsKt.m123365x0(list, 1);
        }
        return null;
    }

    /* renamed from: n */
    public final Unit m196101n(@NotNull InterfaceC74590v interfaceC74590v) {
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        ClientSideAnalytics clientSideAnalyticsM196090c = m196090c();
        if (clientSideAnalyticsM196090c == null) {
            return null;
        }
        C68042r.m213549l(interfaceC74590v, clientSideAnalyticsM196090c);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public final Unit m196102o(@NotNull InterfaceC74590v interfaceC74590v) {
        ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;
        Intrinsics.checkNotNullParameter(interfaceC74590v, "<this>");
        List<ClientSideImpressionEventAnalytics> list = this.impressionAnalytics;
        if (list == null || (clientSideImpressionEventAnalytics = (ClientSideImpressionEventAnalytics) CollectionsKt.firstOrNull(list)) == null) {
            return null;
        }
        C68042r.m213551n(interfaceC74590v, clientSideImpressionEventAnalytics);
        return Unit.f159932a;
    }

    @NotNull
    public String toString() {
        return "FileUploadModel(buttonIconResource=" + this.buttonIconResource + ", iconContentDescription=" + this.iconContentDescription + ", enabled=" + this.enabled + ", allowedFileMimeTypes=" + this.allowedFileMimeTypes + ", allowedImageMimeTypes=" + this.allowedImageMimeTypes + ", allowedVideoMimeTypes=" + this.allowedVideoMimeTypes + ", maxFileSize=" + this.maxFileSize + ", fileCountExceededMessage=" + this.fileCountExceededMessage + ", fileTypeUnsupportedMessage=" + this.fileTypeUnsupportedMessage + ", genericErrorMessage=" + this.genericErrorMessage + ", networkErrorMessage=" + this.networkErrorMessage + ", impressionAnalytics=" + this.impressionAnalytics + ", clickAnalytics=" + this.clickAnalytics + ")";
    }

    public FileUploadModel(@NotNull Context context, @NotNull CommunicationCenterConversationViewQuery.FileUploadSection fileUploadSection) {
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileUploadSection, "fileUploadSection");
        UiSecondaryButton uiSecondaryButton = fileUploadSection.getFileUploadSection().getUploadButton().getUiSecondaryButton();
        List<String> listM199384b = fileUploadSection.getFileUploadSection().m199384b();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<T> it = listM199384b.iterator();
        while (it.hasNext()) {
            String strM196106d = INSTANCE.m196106d((String) it.next());
            if (strM196106d != null) {
                linkedHashSet.add(strM196106d);
            }
        }
        List<FileUploadSection.Validation> listM199388f = fileUploadSection.getFileUploadSection().m199388f();
        List<FileUploadSection.Validation> listM123527n = listM199388f == null ? C41063f.m123527n() : listM199388f;
        ArrayList arrayList2 = new ArrayList(C41064g.m123540y(listM123527n, 10));
        Iterator<T> it4 = listM123527n.iterator();
        while (it4.hasNext()) {
            arrayList2.add(((FileUploadSection.Validation) it4.next()).getFileUploadValidation());
        }
        List<FileUploadSection.ImpressionAnalytic> listM199385c = fileUploadSection.getFileUploadSection().m199385c();
        ArrayList arrayList3 = null;
        if (listM199385c != null) {
            List<FileUploadSection.ImpressionAnalytic> list = listM199385c;
            arrayList = new ArrayList(C41064g.m123540y(list, 10));
            Iterator<T> it5 = list.iterator();
            while (it5.hasNext()) {
                arrayList.add(((FileUploadSection.ImpressionAnalytic) it5.next()).getClientSideImpressionEventAnalytics());
            }
        } else {
            arrayList = null;
        }
        List<FileUploadSection.ClickAnalytic> listM199383a = fileUploadSection.getFileUploadSection().m199383a();
        if (listM199383a != null) {
            List<FileUploadSection.ClickAnalytic> list2 = listM199383a;
            arrayList3 = new ArrayList(C41064g.m123540y(list2, 10));
            Iterator<T> it6 = list2.iterator();
            while (it6.hasNext()) {
                arrayList3.add(((FileUploadSection.ClickAnalytic) it6.next()).getClientSideAnalytics());
            }
        }
        this(context, uiSecondaryButton, linkedHashSet, arrayList2, arrayList, arrayList3);
    }

    public FileUploadModel(Context context, UiSecondaryButton uiSecondaryButton, Set<String> set, List<FileUploadValidation> list, List<ClientSideImpressionEventAnalytics> list2, List<ClientSideAnalytics> list3) {
        String str;
        Icon icon;
        Icon icon2;
        String token;
        Integer numM195973n;
        UiSecondaryButton.Icon icon3 = uiSecondaryButton.getIcon();
        String description = null;
        int iIntValue = (icon3 == null || (icon2 = icon3.getIcon()) == null || (token = icon2.getToken()) == null || (numM195973n = C62963h.m195973n(token, context, null, 2, null)) == null) ? C18515R.drawable.icon__add : numM195973n.intValue();
        String accessibility = uiSecondaryButton.getAccessibility();
        if (accessibility != null) {
            str = accessibility;
        } else {
            UiSecondaryButton.Icon icon4 = uiSecondaryButton.getIcon();
            if (icon4 != null && (icon = icon4.getIcon()) != null) {
                description = icon.getDescription();
            }
            if (description == null) {
                accessibility = context.getString(C9130R.string.conversation_add_attachment_description);
                Intrinsics.checkNotNullExpressionValue(accessibility, "getString(...)");
                str = accessibility;
            } else {
                str = description;
            }
        }
        boolean z14 = !uiSecondaryButton.getDisabled();
        Set<String> set2 = set;
        String str2 = str;
        ArrayList arrayList = new ArrayList();
        for (Object obj : set2) {
            String str3 = (String) obj;
            Companion companion = INSTANCE;
            if (!companion.m196108f(str3) && !companion.m196109g(str3)) {
                arrayList.add(obj);
            }
        }
        Companion companion2 = INSTANCE;
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : set2) {
            if (companion2.m196108f((String) obj2)) {
                arrayList2.add(obj2);
            }
        }
        Companion companion3 = INSTANCE;
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : set2) {
            if (companion3.m196109g((String) obj3)) {
                arrayList3.add(obj3);
            }
        }
        int iM196107e = INSTANCE.m196107e(list);
        String strM196124v = Companion.EnumC90090a.f251388g.m196124v(list, context, new Function1() { // from class: qs1.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj4) {
                return FileUploadModel.m196089b((String) obj4);
            }
        });
        String strM196121w = Companion.EnumC90090a.m196121w(Companion.EnumC90090a.f251389h, list, context, null, 4, null);
        String strM196121w2 = Companion.EnumC90090a.m196121w(Companion.EnumC90090a.f251390i, list, context, null, 4, null);
        String string = context.getString(C9130R.string.offline_error_title_and_message);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this(iIntValue, str2, z14, arrayList, arrayList2, arrayList3, iM196107e, strM196124v, strM196121w, strM196121w2, string, list2, list3);
    }
}
