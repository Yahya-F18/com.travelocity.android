package ag0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: TLVBlock.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\u0012B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lag0/a;", "", "Lag0/c;", "type", "", "data", "Lbf0/a;", "internalLogger", "<init>", "(Lag0/c;[BLbf0/a;)V", "", "maxEntrySize", "d", "(I)[B", "entrySize", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(II)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lag0/c;", "b", "()Lag0/c;", "[B", "()[B", "Lbf0/a;", "getInternalLogger", "()Lbf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: ag0.a */
/* loaded from: classes17.dex */
public final class C0813a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final EnumC0815c type;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final byte[] data;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: TLVBlock.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: ag0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ int f4018d;

        /* renamed from: e */
        public final /* synthetic */ int f4019e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i14, int i15) {
            super(0);
            this.f4018d = i14;
            this.f4019e = i15;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            String str = String.format(Locale.US, "DataBlock length exceeds limit of %s bytes, was %s", Arrays.copyOf(new Object[]{Integer.valueOf(this.f4018d), Integer.valueOf(this.f4019e)}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            return str;
        }
    }

    public C0813a(@NotNull EnumC0815c type, @NotNull byte[] data, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.type = type;
        this.data = data;
        this.internalLogger = internalLogger;
    }

    /* renamed from: e */
    public static /* synthetic */ byte[] m2642e(C0813a c0813a, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = 10485760;
        }
        return c0813a.m2646d(i14);
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final byte[] getData() {
        return this.data;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EnumC0815c getType() {
        return this.type;
    }

    /* renamed from: c */
    public final void m2645c(int entrySize, int maxEntrySize) {
        InterfaceC6448a.b.m28025a(this.internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, new b(maxEntrySize, entrySize), null, false, null, 56, null);
    }

    /* renamed from: d */
    public final byte[] m2646d(int maxEntrySize) {
        byte[] bArr = this.data;
        if (bArr.length == 0) {
            return null;
        }
        int length = bArr.length;
        int i14 = 6 + length;
        if (i14 > maxEntrySize) {
            m2645c(i14, maxEntrySize);
            return null;
        }
        return ByteBuffer.allocate(i14).putShort(this.type.getRawValue()).putInt(length).put(this.data).array();
    }
}
