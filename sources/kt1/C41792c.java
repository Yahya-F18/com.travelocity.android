package kt1;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringExtensions.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\f\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001b\u0010\u0002\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001b\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0013\u0010\t\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\n\u001a\u00020\u0006*\u00020\u0005H\u0000¢\u0006\u0004\b\n\u0010\b\u001a+\u0010\u0010\u001a\u00020\u000f*\u00060\u000bj\u0002`\f2\u0006\u0010\r\u001a\u00020\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "mask", PhoneLaunchActivity.TAG, "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "g", "", "", "e", "(C)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "char", "maskChar", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/StringBuilder;CLjava/lang/Character;)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: kt1.c */
/* loaded from: classes18.dex */
public final class C41792c {
    /* renamed from: a */
    public static final void m131609a(StringBuilder sb4, char c14, Character ch4) {
        if (ch4 != null && m131613e(ch4.charValue())) {
            c14 = ch4.charValue();
        }
        sb4.append(c14);
    }

    /* renamed from: b */
    public static /* synthetic */ void m131610b(StringBuilder sb4, char c14, Character ch4, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            ch4 = null;
        }
        m131609a(sb4, c14, ch4);
    }

    /* renamed from: c */
    public static final boolean m131611c(char c14) {
        return c14 == '#';
    }

    /* renamed from: d */
    public static final boolean m131612d(char c14) {
        return m131613e(c14) || m131611c(c14);
    }

    /* renamed from: e */
    public static final boolean m131613e(char c14) {
        return c14 == '*';
    }

    @NotNull
    /* renamed from: f */
    public static final String m131614f(@NotNull String str, @NotNull String mask) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(mask, "mask");
        IntRange intRangeE0 = StringsKt.m130321e0(mask);
        ArrayList arrayList = new ArrayList();
        for (Integer num : intRangeE0) {
            if (!m131612d(mask.charAt(num.intValue()))) {
                arrayList.add(num);
            }
        }
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        for (int i15 = 0; i15 < str.length(); i15++) {
            char cCharAt = str.charAt(i15);
            while (arrayList.contains(Integer.valueOf(i14))) {
                sb4.append(mask.charAt(i14));
                i14++;
            }
            mask.charAt(i14);
            m131610b(sb4, cCharAt, null, 2, null);
            i14++;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: g */
    public static final String m131615g(@NotNull String str, @NotNull String mask) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Intrinsics.checkNotNullParameter(mask, "mask");
        IntRange intRangeE0 = StringsKt.m130321e0(mask);
        ArrayList arrayList = new ArrayList();
        for (Integer num : intRangeE0) {
            if (!m131612d(mask.charAt(num.intValue()))) {
                arrayList.add(num);
            }
        }
        StringBuilder sb4 = new StringBuilder();
        int i14 = 0;
        for (int i15 = 0; i15 < str.length(); i15++) {
            char cCharAt = str.charAt(i15);
            while (arrayList.contains(Integer.valueOf(i14))) {
                sb4.append(mask.charAt(i14));
                i14++;
            }
            m131609a(sb4, cCharAt, Character.valueOf(mask.charAt(i14)));
            i14++;
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
