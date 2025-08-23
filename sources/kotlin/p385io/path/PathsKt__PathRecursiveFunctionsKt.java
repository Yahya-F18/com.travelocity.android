package kotlin.p385io.path;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import iu3.C35643c;
import iu3.C35644d;
import java.nio.file.Path;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: PathRecursiveFunctions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ljava/nio/file/Path;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/nio/file/Path;)V", "kotlin-stdlib-jdk7"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/io/path/PathsKt")
@SourceDebugExtension
/* loaded from: classes11.dex */
public class PathsKt__PathRecursiveFunctionsKt extends C35643c {

    /* compiled from: PathRecursiveFunctions.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160297a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f160298b;

        static {
            int[] iArr = new int[CopyActionResult.values().length];
            try {
                iArr[CopyActionResult.f160260d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CopyActionResult.f160262f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CopyActionResult.f160261e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f160297a = iArr;
            int[] iArr2 = new int[OnErrorResult.values().length];
            try {
                iArr2[OnErrorResult.f160271e.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[OnErrorResult.f160270d.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            f160298b = iArr2;
        }
    }

    /* renamed from: a */
    public static final void m123759a(@NotNull Path path) throws IllegalFileNameException {
        Intrinsics.checkNotNullParameter(path, "<this>");
        String strM106453b = C35644d.m106453b(path);
        int iHashCode = strM106453b.hashCode();
        if (iHashCode != 46) {
            if (iHashCode != 1518) {
                if (iHashCode != 45679) {
                    if (iHashCode != 45724) {
                        if (iHashCode != 1472) {
                            if (iHashCode != 1473 || !strM106453b.equals("./")) {
                                return;
                            }
                        } else if (!strM106453b.equals(TypeaheadConstants.TWO_DOT_VALUE)) {
                            return;
                        }
                    } else if (!strM106453b.equals("..\\")) {
                        return;
                    }
                } else if (!strM106453b.equals("../")) {
                    return;
                }
            } else if (!strM106453b.equals(".\\")) {
                return;
            }
        } else if (!strM106453b.equals(TypeaheadConstants.DOT_VALUE)) {
            return;
        }
        throw new IllegalFileNameException(path);
    }
}
