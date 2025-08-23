package c02;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18518c;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import md0.nh0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryCardContentSizeConfig.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8CX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lc02/i;", "Lc02/b;", "Lmd0/nh0;", "discoveryCardContentSize", "<init>", "(Lmd0/nh0;)V", "Lc02/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)Lc02/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/nh0;", "Landroidx/compose/ui/Modifier;", "b", "(Landroidx/compose/runtime/a;I)Landroidx/compose/ui/Modifier;", "abbreviatedAndUberAbbreviatedCardPadding", "discovery_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c02.i */
/* loaded from: classes19.dex */
public final class C7308i extends AbstractC7301b {

    /* renamed from: b */
    public static final int f37933b = 0;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final nh0 discoveryCardContentSize;

    /* compiled from: DiscoveryCardContentSizeConfig.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c02.i$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f37935a;

        static {
            int[] iArr = new int[nh0.values().length];
            try {
                iArr[nh0.f196381o.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[nh0.f196383q.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[nh0.f196382p.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[nh0.f196373g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f37935a = iArr;
        }
    }

    public C7308i(@NotNull nh0 discoveryCardContentSize) {
        Intrinsics.checkNotNullParameter(discoveryCardContentSize, "discoveryCardContentSize");
        this.discoveryCardContentSize = discoveryCardContentSize;
    }

    @JvmName
    /* renamed from: b */
    public final Modifier m30819b(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(412654171);
        if (C3049b.m12463J()) {
            C3049b.m12472S(412654171, i14, -1, "com.eg.shareduicomponents.discovery.common.DiscoveryCardContentSizeConfig.<get-abbreviatedAndUberAbbreviatedCardPadding> (DiscoveryCardContentSizeConfig.kt:53)");
        }
        Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
        C18518c c18518c = C18518c.f60317a;
        int i15 = C18518c.f60318b;
        Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, c18518c.m48517z5(interfaceC3048a, i15), 0.0f, c18518c.m48517z5(interfaceC3048a, i15), c18518c.m48112A5(interfaceC3048a, i15), 2, null), "Abbreviated Uber Abbreviated Card Padding");
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifierM15206a;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0363  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public c02.ContentSizeConfig m30820c(androidx.compose.runtime.InterfaceC3048a r27, int r28) {
        /*
            Method dump skipped, instructions count: 874
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c02.C7308i.m30820c(androidx.compose.runtime.a, int):c02.f");
    }
}
