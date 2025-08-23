package gg0;

import bf0.InterfaceC6448a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.nio.ByteBuffer;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ByteArrayExt.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0010\u001e\n\u0002\u0010\u0012\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\n\n\u0002\b\u0007\u001a=\u0010\u0007\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a;\u0010\u000f\u001a\u00020\u000e*\u00020\u00012\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0013\u0010\u0011\u001a\u00020\t*\u00020\u0001H\u0000¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u0013\u0010\u0014\u001a\u00020\u0013*\u00020\u0001H\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a#\u0010\u0018\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0016\u001a\u00020\t2\u0006\u0010\u0017\u001a\u00020\tH\u0000¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"", "", "separator", "prefix", "suffix", "Lbf0/a;", "internalLogger", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/Collection;[B[B[BLbf0/a;)[B", "", "srcPos", "dest", "destPos", "length", "", "b", "([BI[BIILbf0/a;)Z", "e", "([B)I", "", PhoneLaunchActivity.TAG, "([B)S", "fromIndex", "toIndex", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([BII)[B", "dd-sdk-android-core_release"}, m122961k = 2, m122962mv = {1, 7, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gg0.a */
/* loaded from: classes17.dex */
public final class C29923a {

    /* compiled from: ByteArrayExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.a$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final a f111645d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot copy ByteArray, dest doesn't have enough space";
        }
    }

    /* compiled from: ByteArrayExt.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: gg0.a$b */
    public static final class b extends Lambda implements Function0<String> {

        /* renamed from: d */
        public static final b f111646d = new b();

        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Cannot copy ByteArray, src doesn't have enough data";
        }
    }

    @NotNull
    /* renamed from: a */
    public static final byte[] m89282a(@NotNull byte[] bArr, int i14, int i15) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        try {
            return ArraysKt___ArraysJvmKt.m123159q(bArr, i14, i15);
        } catch (IllegalArgumentException unused) {
            return new byte[0];
        } catch (IndexOutOfBoundsException unused2) {
            return new byte[0];
        }
    }

    /* renamed from: b */
    public static final boolean m89283b(@NotNull byte[] bArr, int i14, @NotNull byte[] dest, int i15, int i16, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        if (i15 + i16 > dest.length) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, a.f111645d, null, false, null, 56, null);
            return false;
        }
        if (i14 + i16 > bArr.length) {
            InterfaceC6448a.b.m28025a(internalLogger, InterfaceC6448a.c.WARN, InterfaceC6448a.d.MAINTAINER, b.f111646d, null, false, null, 56, null);
            return false;
        }
        System.arraycopy(bArr, i14, dest, i15, i16);
        return true;
    }

    @NotNull
    /* renamed from: c */
    public static final byte[] m89284c(@NotNull Collection<byte[]> collection, @NotNull byte[] separator, @NotNull byte[] prefix, @NotNull byte[] suffix, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(collection, "<this>");
        Intrinsics.checkNotNullParameter(separator, "separator");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Iterator<T> it = collection.iterator();
        int length = 0;
        while (it.hasNext()) {
            length += ((byte[]) it.next()).length;
        }
        byte[] bArr = new byte[prefix.length + length + (collection.isEmpty() ? 0 : (collection.size() - 1) * separator.length) + suffix.length];
        m89283b(prefix, 0, bArr, 0, prefix.length, internalLogger);
        int length2 = prefix.length;
        for (IndexedValue indexedValue : CollectionsKt.m123297A1(collection)) {
            m89283b((byte[]) indexedValue.m123385d(), 0, bArr, length2, ((byte[]) indexedValue.m123385d()).length, internalLogger);
            length2 += ((byte[]) indexedValue.m123385d()).length;
            if (indexedValue.m123384c() != collection.size() - 1) {
                byte[] bArr2 = separator;
                m89283b(bArr2, 0, bArr, length2, separator.length, internalLogger);
                length2 += bArr2.length;
                separator = bArr2;
            }
        }
        m89283b(suffix, 0, bArr, length2, suffix.length, internalLogger);
        return bArr;
    }

    /* renamed from: d */
    public static /* synthetic */ byte[] m89285d(Collection collection, byte[] bArr, byte[] bArr2, byte[] bArr3, InterfaceC6448a interfaceC6448a, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            bArr2 = new byte[0];
        }
        if ((i14 & 4) != 0) {
            bArr3 = new byte[0];
        }
        return m89284c(collection, bArr, bArr2, bArr3, interfaceC6448a);
    }

    /* renamed from: e */
    public static final int m89286e(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ByteBuffer.wrap(bArr).getInt();
    }

    /* renamed from: f */
    public static final short m89287f(@NotNull byte[] bArr) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        return ByteBuffer.wrap(bArr).getShort();
    }
}
