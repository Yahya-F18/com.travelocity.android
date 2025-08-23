package p308i3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Bundle.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "Lkotlin/Pair;", "", "", "pairs", "Landroid/os/Bundle;", "b", "([Lkotlin/Pair;)Landroid/os/Bundle;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroid/os/Bundle;", "core-ktx_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: i3.c */
/* loaded from: classes.dex */
public final class C33545c {
    @NotNull
    /* renamed from: a */
    public static final Bundle m99647a() {
        return new Bundle(0);
    }

    @NotNull
    /* renamed from: b */
    public static final Bundle m99648b(@NotNull Pair<String, ? extends Object>... pairArr) {
        Bundle bundle = new Bundle(pairArr.length);
        for (Pair<String, ? extends Object> pair : pairArr) {
            String strM122967a = pair.m122967a();
            Object objM122968b = pair.m122968b();
            if (objM122968b == null) {
                bundle.putString(strM122967a, null);
            } else if (objM122968b instanceof Boolean) {
                bundle.putBoolean(strM122967a, ((Boolean) objM122968b).booleanValue());
            } else if (objM122968b instanceof Byte) {
                bundle.putByte(strM122967a, ((Number) objM122968b).byteValue());
            } else if (objM122968b instanceof Character) {
                bundle.putChar(strM122967a, ((Character) objM122968b).charValue());
            } else if (objM122968b instanceof Double) {
                bundle.putDouble(strM122967a, ((Number) objM122968b).doubleValue());
            } else if (objM122968b instanceof Float) {
                bundle.putFloat(strM122967a, ((Number) objM122968b).floatValue());
            } else if (objM122968b instanceof Integer) {
                bundle.putInt(strM122967a, ((Number) objM122968b).intValue());
            } else if (objM122968b instanceof Long) {
                bundle.putLong(strM122967a, ((Number) objM122968b).longValue());
            } else if (objM122968b instanceof Short) {
                bundle.putShort(strM122967a, ((Number) objM122968b).shortValue());
            } else if (objM122968b instanceof Bundle) {
                bundle.putBundle(strM122967a, (Bundle) objM122968b);
            } else if (objM122968b instanceof CharSequence) {
                bundle.putCharSequence(strM122967a, (CharSequence) objM122968b);
            } else if (objM122968b instanceof Parcelable) {
                bundle.putParcelable(strM122967a, (Parcelable) objM122968b);
            } else if (objM122968b instanceof boolean[]) {
                bundle.putBooleanArray(strM122967a, (boolean[]) objM122968b);
            } else if (objM122968b instanceof byte[]) {
                bundle.putByteArray(strM122967a, (byte[]) objM122968b);
            } else if (objM122968b instanceof char[]) {
                bundle.putCharArray(strM122967a, (char[]) objM122968b);
            } else if (objM122968b instanceof double[]) {
                bundle.putDoubleArray(strM122967a, (double[]) objM122968b);
            } else if (objM122968b instanceof float[]) {
                bundle.putFloatArray(strM122967a, (float[]) objM122968b);
            } else if (objM122968b instanceof int[]) {
                bundle.putIntArray(strM122967a, (int[]) objM122968b);
            } else if (objM122968b instanceof long[]) {
                bundle.putLongArray(strM122967a, (long[]) objM122968b);
            } else if (objM122968b instanceof short[]) {
                bundle.putShortArray(strM122967a, (short[]) objM122968b);
            } else if (objM122968b instanceof Object[]) {
                Class<?> componentType = objM122968b.getClass().getComponentType();
                Intrinsics.m123812g(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.m123813h(objM122968b, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(strM122967a, (Parcelable[]) objM122968b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.m123813h(objM122968b, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(strM122967a, (String[]) objM122968b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.m123813h(objM122968b, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(strM122967a, (CharSequence[]) objM122968b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strM122967a + '\"');
                    }
                    bundle.putSerializable(strM122967a, (Serializable) objM122968b);
                }
            } else if (objM122968b instanceof Serializable) {
                bundle.putSerializable(strM122967a, (Serializable) objM122968b);
            } else if (objM122968b instanceof IBinder) {
                bundle.putBinder(strM122967a, (IBinder) objM122968b);
            } else if (objM122968b instanceof Size) {
                C33544b.m99645a(bundle, strM122967a, (Size) objM122968b);
            } else {
                if (!(objM122968b instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM122968b.getClass().getCanonicalName() + " for key \"" + strM122967a + '\"');
                }
                C33544b.m99646b(bundle, strM122967a, (SizeF) objM122968b);
            }
        }
        return bundle;
    }
}
