package p283h9;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41081x;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExifUtils.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u001d\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b\"\u0018\u0010\r\u001a\u00020\u0003*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f\"\u0018\u0010\u000e\u001a\u00020\u0003*\u00020\n8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\f¨\u0006\u000f"}, m122960d2 = {"Lh9/j;", "", "mimeType", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lh9/j;Ljava/lang/String;)Z", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/Set;", "RESPECT_PERFORMANCE_MIME_TYPES", "Lh9/h;", "b", "(Lh9/h;)Z", "isSwapped", "isRotated", "coil-base_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h9.l */
/* loaded from: classes12.dex */
public final class C31561l {

    /* renamed from: a */
    @NotNull
    public static final Set<String> f118542a = C41081x.m123634j("image/jpeg", "image/webp", "image/heic", "image/heif");

    /* compiled from: ExifUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: h9.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f118543a;

        static {
            int[] iArr = new int[EnumC31559j.values().length];
            try {
                iArr[EnumC31559j.RESPECT_PERFORMANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31559j.IGNORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC31559j.RESPECT_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f118543a = iArr;
        }
    }

    /* renamed from: a */
    public static final boolean m93758a(@NotNull C31557h c31557h) {
        return c31557h.getRotationDegrees() > 0;
    }

    /* renamed from: b */
    public static final boolean m93759b(@NotNull C31557h c31557h) {
        return c31557h.getRotationDegrees() == 90 || c31557h.getRotationDegrees() == 270;
    }

    /* renamed from: c */
    public static final boolean m93760c(@NotNull EnumC31559j enumC31559j, String str) {
        int i14 = a.f118543a[enumC31559j.ordinal()];
        if (i14 == 1) {
            return str != null && f118542a.contains(str);
        }
        if (i14 == 2) {
            return false;
        }
        if (i14 == 3) {
            return true;
        }
        throw new NoWhenBranchMatchedException();
    }
}
