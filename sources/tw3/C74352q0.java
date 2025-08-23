package tw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringOps.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0010\b\n\u0000\n\u0002\u0010\f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010\u0012\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001f\u0010\n\u001a\u00020\t*\u00060\u0005j\u0002`\u00062\u0006\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0015\u0010\r\u001a\u0004\u0018\u00010\f*\u00020\u0007H\u0000¢\u0006\u0004\b\r\u0010\u000e\"(\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u000f8\u0000X\u0081\u0004¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u001a\u001a\u00020\u00178\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0018\u001a\u0004\b\u0010\u0010\u0019¨\u0006\u001b"}, m122960d2 = {"", "i", "", "e", "(I)C", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/StringBuilder;Ljava/lang/String;)V", "", "d", "(Ljava/lang/String;)Ljava/lang/Boolean;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[Ljava/lang/String;", "b", "()[Ljava/lang/String;", "getESCAPE_STRINGS$annotations", "()V", "ESCAPE_STRINGS", "", "[B", "()[B", "ESCAPE_MARKERS", "kotlinx-serialization-json"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw3.q0 */
/* loaded from: classes11.dex */
public final class C74352q0 {

    /* renamed from: a */
    @NotNull
    public static final String[] f300348a;

    /* renamed from: b */
    @NotNull
    public static final byte[] f300349b;

    static {
        String[] strArr = new String[93];
        for (int i14 = 0; i14 < 32; i14++) {
            strArr[i14] = "\\u" + m234281e(i14 >> 12) + m234281e(i14 >> 8) + m234281e(i14 >> 4) + m234281e(i14);
        }
        strArr[34] = "\\\"";
        strArr[92] = "\\\\";
        strArr[9] = "\\t";
        strArr[8] = "\\b";
        strArr[10] = "\\n";
        strArr[13] = "\\r";
        strArr[12] = "\\f";
        f300348a = strArr;
        byte[] bArr = new byte[93];
        for (int i15 = 0; i15 < 32; i15++) {
            bArr[i15] = 1;
        }
        bArr[34] = 34;
        bArr[92] = 92;
        bArr[9] = 116;
        bArr[8] = 98;
        bArr[10] = 110;
        bArr[13] = 114;
        bArr[12] = 102;
        f300349b = bArr;
    }

    @NotNull
    /* renamed from: a */
    public static final byte[] m234277a() {
        return f300349b;
    }

    @NotNull
    /* renamed from: b */
    public static final String[] m234278b() {
        return f300348a;
    }

    /* renamed from: c */
    public static final void m234279c(@NotNull StringBuilder sb4, @NotNull String value) {
        Intrinsics.checkNotNullParameter(sb4, "<this>");
        Intrinsics.checkNotNullParameter(value, "value");
        sb4.append('\"');
        int length = value.length();
        int i14 = 0;
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = value.charAt(i15);
            String[] strArr = f300348a;
            if (cCharAt < strArr.length && strArr[cCharAt] != null) {
                sb4.append((CharSequence) value, i14, i15);
                sb4.append(strArr[cCharAt]);
                i14 = i15 + 1;
            }
        }
        if (i14 != 0) {
            sb4.append((CharSequence) value, i14, value.length());
        } else {
            sb4.append(value);
        }
        sb4.append('\"');
    }

    /* renamed from: d */
    public static final Boolean m234280d(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (C41405k.m130398A(str, InterfaceC20301b.a.f69438p, true)) {
            return Boolean.TRUE;
        }
        if (C41405k.m130398A(str, "false", true)) {
            return Boolean.FALSE;
        }
        return null;
    }

    /* renamed from: e */
    public static final char m234281e(int i14) {
        int i15 = i14 & 15;
        return (char) (i15 < 10 ? i15 + 48 : i15 + 87);
    }
}
