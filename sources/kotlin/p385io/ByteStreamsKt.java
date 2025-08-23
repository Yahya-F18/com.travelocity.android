package kotlin.p385io;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import okio.Segment;
import org.jetbrains.annotations.NotNull;

/* compiled from: IOStreams.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ljava/io/InputStream;", "Ljava/io/OutputStream;", "out", "", "bufferSize", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/io/InputStream;Ljava/io/OutputStream;I)J", "kotlin-stdlib"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class ByteStreamsKt {
    /* renamed from: a */
    public static final long m123700a(@NotNull InputStream inputStream, @NotNull OutputStream out, int i14) throws IOException {
        Intrinsics.checkNotNullParameter(inputStream, "<this>");
        Intrinsics.checkNotNullParameter(out, "out");
        byte[] bArr = new byte[i14];
        int i15 = inputStream.read(bArr);
        long j14 = 0;
        while (i15 >= 0) {
            out.write(bArr, 0, i15);
            j14 += i15;
            i15 = inputStream.read(bArr);
        }
        return j14;
    }

    /* renamed from: b */
    public static /* synthetic */ long m123701b(InputStream inputStream, OutputStream outputStream, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            i14 = Segment.SIZE;
        }
        return m123700a(inputStream, outputStream, i14);
    }
}
