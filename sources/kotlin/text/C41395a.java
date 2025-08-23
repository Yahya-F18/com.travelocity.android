package kotlin.text;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.SinceKotlin;
import kotlin.WasExperimental;
import kotlin.jvm.internal.SourceDebugExtension;

/* compiled from: Char.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0010\f\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0007¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\u0007\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u00002\b\b\u0002\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"", "", "e", "(C)I", "other", "", "ignoreCase", PhoneLaunchActivity.TAG, "(CCZ)Z", "kotlin-stdlib"}, m122961k = 5, m122962mv = {1, 9, 0}, m122964xi = 49, m122965xs = "kotlin/text/CharsKt")
@SourceDebugExtension
/* renamed from: kotlin.text.a */
/* loaded from: classes11.dex */
public class C41395a extends CharsKt__CharJVMKt {
    @SinceKotlin
    @WasExperimental
    /* renamed from: e */
    public static int m130380e(char c14) {
        int iM130182a = CharsKt__CharJVMKt.m130182a(c14, 10);
        if (iM130182a >= 0) {
            return iM130182a;
        }
        throw new IllegalArgumentException("Char " + c14 + " is not a decimal digit");
    }

    /* renamed from: f */
    public static final boolean m130381f(char c14, char c15, boolean z14) {
        if (c14 == c15) {
            return true;
        }
        if (!z14) {
            return false;
        }
        char upperCase = Character.toUpperCase(c14);
        char upperCase2 = Character.toUpperCase(c15);
        return upperCase == upperCase2 || Character.toLowerCase(upperCase) == Character.toLowerCase(upperCase2);
    }
}
