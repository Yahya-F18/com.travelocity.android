package p049c0;

import androidx.compose.foundation.text.C2371c0;
import androidx.compose.foundation.text.input.internal.EnumC2445g2;
import androidx.compose.foundation.text.input.internal.EnumC2486o3;
import androidx.compose.foundation.text.input.internal.SelectionWedgeAffinity;
import androidx.compose.foundation.text.input.internal.TransformedTextFieldState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p724x1.C81433t0;

/* compiled from: TextPreparedSelection.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\b\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"", "transformedText", "", "cursor", "", "forward", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "state", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;IZLandroidx/compose/foundation/text/input/internal/TransformedTextFieldState;)I", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c0.g */
/* loaded from: classes.dex */
public final class C7296g {

    /* compiled from: TextPreparedSelection.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: c0.g$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37883a;

        static {
            int[] iArr = new int[EnumC2445g2.values().length];
            try {
                iArr[EnumC2445g2.Untransformed.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC2445g2.Deletion.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC2445g2.Replacement.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC2445g2.Insertion.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f37883a = iArr;
        }
    }

    /* renamed from: a */
    public static final int m30767a(@NotNull String str, int i14, boolean z14, @NotNull TransformedTextFieldState transformedTextFieldState) {
        int iM8938a = z14 ? C2371c0.m8938a(str, i14) : C2371c0.m8939b(str, i14);
        if (iM8938a == -1) {
            return i14;
        }
        long jM9145n = transformedTextFieldState.m9145n(iM8938a);
        long jM9147p = transformedTextFieldState.m9147p(jM9145n);
        int i15 = a.f37883a[((C81433t0.m257761h(jM9145n) && C81433t0.m257761h(jM9147p)) ? EnumC2445g2.Untransformed : (C81433t0.m257761h(jM9145n) || C81433t0.m257761h(jM9147p)) ? (!C81433t0.m257761h(jM9145n) || C81433t0.m257761h(jM9147p)) ? EnumC2445g2.Deletion : EnumC2445g2.Insertion : EnumC2445g2.Replacement).ordinal()];
        if (i15 == 1 || i15 == 2) {
            return iM8938a;
        }
        if (i15 == 3) {
            return z14 ? C81433t0.m257762i(jM9147p) : C81433t0.m257767n(jM9147p);
        }
        if (i15 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (z14) {
            if (iM8938a == C81433t0.m257767n(jM9147p)) {
                transformedTextFieldState.m9133A(new SelectionWedgeAffinity(EnumC2486o3.Start));
                return iM8938a;
            }
            transformedTextFieldState.m9133A(new SelectionWedgeAffinity(EnumC2486o3.End));
            return i14;
        }
        if (iM8938a == C81433t0.m257762i(jM9147p)) {
            transformedTextFieldState.m9133A(new SelectionWedgeAffinity(EnumC2486o3.End));
            return iM8938a;
        }
        transformedTextFieldState.m9133A(new SelectionWedgeAffinity(EnumC2486o3.Start));
        return i14;
    }
}
