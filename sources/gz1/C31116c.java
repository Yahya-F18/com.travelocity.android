package gz1;

import android.content.res.Configuration;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: WishlistComponents.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\"\n\u0002\u0010\u0007\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0019\u0010\u0006\u001a\u00020\u0003*\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0017\u0010\t\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u0003H\u0007¢\u0006\u0004\b\t\u0010\n\"\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lgz1/b;", "b", "(Landroidx/compose/runtime/a;I)Lgz1/b;", "", "", "maxCharsPerWord", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;I)Ljava/lang/String;", "title", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Landroidx/compose/runtime/a;I)Ljava/lang/String;", "", "", "Ljava/util/Set;", "invalidFontScaleForSmallPhone", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: gz1.c */
/* loaded from: classes18.dex */
public final class C31116c {

    /* renamed from: a */
    @NotNull
    public static final Set<Float> f116555a = C41081x.m123634j(Float.valueOf(0.85f), Float.valueOf(1.8f), Float.valueOf(2.0f));

    /* compiled from: WishlistComponents.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gz1.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f116556a;

        static {
            int[] iArr = new int[EnumC31115b.values().length];
            try {
                iArr[EnumC31115b.f116550d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC31115b.f116552f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f116556a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final String m92783a(@NotNull String str, int i14) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        StringBuilder sb4 = new StringBuilder();
        for (String str2 : StringsKt.split$default(str, new String[]{" "}, false, 0, 6, null)) {
            if (str2.length() > i14) {
                int i15 = 0;
                for (Object obj : C41407m.m130433z1(str2, i14 - 1)) {
                    int i16 = i15 + 1;
                    if (i15 < 0) {
                        C41063f.m123537x();
                    }
                    sb4.append((String) obj);
                    if (i15 < C41407m.m130433z1(str2, r3).size() - 1) {
                        sb4.append(FlightsConstants.MINUS_OPERATOR);
                    }
                    i15 = i16;
                }
            } else {
                sb4.append(str2);
            }
            sb4.append(" ");
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return StringsKt.m130356v1(string).toString();
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC31115b m92784b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1474329718);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1474329718, i14, -1, "com.eg.shareduicomponents.destination.wishlist.util.getDeviceType (WishlistComponents.kt:15)");
        }
        int i15 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp;
        EnumC31115b enumC31115b = i15 > 600 ? EnumC31115b.f116551e : i15 <= 360 ? EnumC31115b.f116552f : EnumC31115b.f116550d;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return enumC31115b;
    }

    @NotNull
    /* renamed from: c */
    public static final String m92785c(@NotNull String title, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(title, "title");
        interfaceC3048a.mo12271u(-355739333);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-355739333, i14, -1, "com.eg.shareduicomponents.destination.wishlist.util.getTruncatedText (WishlistComponents.kt:45)");
        }
        float f14 = ((Configuration) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).fontScale;
        int i15 = a.f116556a[m92784b(interfaceC3048a, 0).ordinal()];
        if (i15 != 1) {
            if (i15 == 2 && !f116555a.contains(Float.valueOf(f14))) {
                title = m92783a(title, 16);
            }
        } else if (f14 == 1.8f) {
            title = m92783a(title, 16);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return title;
    }
}
