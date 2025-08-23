package gu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileReadWrite.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\t\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lgu3/a;", "Ljava/io/ByteArrayOutputStream;", "", "size", "<init>", "(I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()[B", "buffer", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: gu3.a */
/* loaded from: classes11.dex */
public final class C30748a extends ByteArrayOutputStream {
    public C30748a(int i14) {
        super(i14);
    }

    @NotNull
    /* renamed from: a */
    public final byte[] m91788a() {
        byte[] buf = ((ByteArrayOutputStream) this).buf;
        Intrinsics.checkNotNullExpressionValue(buf, "buf");
        return buf;
    }
}
