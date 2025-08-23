package bu3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.ExperimentalUnsignedTypes;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.UByteArray;
import kotlin.UIntArray;
import kotlin.ULongArray;
import kotlin.UShortArray;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: _UArrays.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u00020\u0001*\u0004\u0018\u00010\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u00020\u0001*\u0004\u0018\u00010\u0004H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0015\u0010\b\u001a\u00020\u0001*\u0004\u0018\u00010\u0007H\u0007¢\u0006\u0004\b\b\u0010\t\u001a\u0015\u0010\u000b\u001a\u00020\u0001*\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkotlin/UIntArray;", "", "b", "([I)Ljava/lang/String;", "Lkotlin/ULongArray;", "d", "([J)Ljava/lang/String;", "Lkotlin/UByteArray;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "([B)Ljava/lang/String;", "Lkotlin/UShortArray;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "([S)Ljava/lang/String;", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/collections/unsigned/UArraysKt")
@SourceDebugExtension
/* renamed from: bu3.b */
/* loaded from: classes11.dex */
public class C7027b extends C7026a {
    @SinceKotlin
    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: a */
    public static String m30039a(byte[] bArr) {
        String strE0;
        return (bArr == null || (strE0 = CollectionsKt.m123302E0(UByteArray.m123000b(bArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    @SinceKotlin
    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: b */
    public static String m30040b(int[] iArr) {
        String strE0;
        return (iArr == null || (strE0 = CollectionsKt.m123302E0(UIntArray.m123023b(iArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    @SinceKotlin
    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: c */
    public static String m30041c(short[] sArr) {
        String strE0;
        return (sArr == null || (strE0 = CollectionsKt.m123302E0(UShortArray.m123070b(sArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strE0;
    }

    @SinceKotlin
    @ExperimentalUnsignedTypes
    @NotNull
    /* renamed from: d */
    public static String m30042d(long[] jArr) {
        String strE0;
        return (jArr == null || (strE0 = CollectionsKt.m123302E0(ULongArray.m123047b(jArr), ", ", "[", "]", 0, null, null, 56, null)) == null) ? "null" : strE0;
    }
}
