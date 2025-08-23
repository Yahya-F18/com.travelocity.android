package p615t9;

import android.graphics.Bitmap;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;
import p509p9.AbstractC59710c;
import p509p9.EnumC59715h;

/* compiled from: Utils.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a+\u0010\u0006\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0015\u0010\t\u001a\u00020\b*\u0004\u0018\u00010\bH\u0000¢\u0006\u0004\b\t\u0010\n\u001a\u001b\u0010\u000f\u001a\u00020\u000e*\u00020\u000b2\u0006\u0010\r\u001a\u00020\fH\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0018\u0010\u0014\u001a\u00020\u0011*\u00020\b8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lokio/BufferedSource;", "Lokio/ByteString;", "bytes", "", "fromIndex", "toIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lokio/BufferedSource;Lokio/ByteString;JJ)J", "Landroid/graphics/Bitmap$Config;", "d", "(Landroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap$Config;", "Lp9/c;", "Lp9/h;", "scale", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp9/c;Lp9/h;)F", "", "b", "(Landroid/graphics/Bitmap$Config;)Z", "isHardware", "coil-svg_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@JvmName
@SourceDebugExtension
/* renamed from: t9.l */
/* loaded from: classes12.dex */
public final class C71914l {

    /* compiled from: Utils.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: t9.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f288318a;

        static {
            int[] iArr = new int[EnumC59715h.values().length];
            try {
                iArr[EnumC59715h.FILL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC59715h.FIT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f288318a = iArr;
        }
    }

    /* renamed from: a */
    public static final long m224455a(@NotNull BufferedSource bufferedSource, @NotNull ByteString byteString, long j14, long j15) throws IOException {
        if (byteString.size() <= 0) {
            throw new IllegalArgumentException("bytes is empty");
        }
        byte b14 = byteString.getByte(0);
        long size = j15 - byteString.size();
        long j16 = j14;
        while (j16 < size) {
            BufferedSource bufferedSource2 = bufferedSource;
            long jIndexOf = bufferedSource2.indexOf(b14, j16, size);
            if (jIndexOf == -1 || bufferedSource2.rangeEquals(jIndexOf, byteString)) {
                return jIndexOf;
            }
            j16 = jIndexOf + 1;
            bufferedSource = bufferedSource2;
        }
        return -1L;
    }

    /* renamed from: b */
    public static final boolean m224456b(@NotNull Bitmap.Config config) {
        return config == Bitmap.Config.HARDWARE;
    }

    /* renamed from: c */
    public static final float m224457c(@NotNull AbstractC59710c abstractC59710c, @NotNull EnumC59715h enumC59715h) {
        if (abstractC59710c instanceof AbstractC59710c.a) {
            return ((AbstractC59710c.a) abstractC59710c).px;
        }
        int i14 = a.f288318a[enumC59715h.ordinal()];
        if (i14 == 1) {
            return Float.MIN_VALUE;
        }
        if (i14 == 2) {
            return Float.MAX_VALUE;
        }
        throw new NoWhenBranchMatchedException();
    }

    @NotNull
    /* renamed from: d */
    public static final Bitmap.Config m224458d(Bitmap.Config config) {
        return (config == null || m224456b(config)) ? Bitmap.Config.ARGB_8888 : config;
    }
}
