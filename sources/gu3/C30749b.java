package gu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: FilePathComponents.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\"\u0015\u0010\b\u001a\u00020\u0005*\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, m122960d2 = {"", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)I", "Ljava/io/File;", "", "b", "(Ljava/io/File;)Z", "isRooted", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/FilesKt")
@SourceDebugExtension
/* renamed from: gu3.b */
/* loaded from: classes11.dex */
public class C30749b {
    /* renamed from: a */
    public static final int m91789a(String str) {
        int iK0;
        char c14 = File.separatorChar;
        int iK02 = StringsKt.m130333k0(str, c14, 0, false, 4, null);
        if (iK02 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c14 || (iK0 = StringsKt.m130333k0(str, c14, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iK03 = StringsKt.m130333k0(str, c14, iK0 + 1, false, 4, null);
            return iK03 >= 0 ? iK03 + 1 : str.length();
        }
        if (iK02 > 0 && str.charAt(iK02 - 1) == ':') {
            return iK02 + 1;
        }
        if (iK02 == -1 && StringsKt.m130311Z(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    /* renamed from: b */
    public static final boolean m91790b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        String path = file.getPath();
        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
        return m91789a(path) > 0;
    }
}
