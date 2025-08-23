package m22;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.hn0;
import org.jetbrains.annotations.NotNull;
import p724x1.C81400d;
import p724x1.SpanStyle;
import tc3.EnumC72105i;

/* compiled from: EGDSAncillaryTextWrapper.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lmd0/hn0;", "Ltc3/i;", "b", "(Lmd0/hn0;)Ltc3/i;", "", "it", "Landroidx/compose/ui/graphics/Color;", "color", "Lx1/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;JLandroidx/compose/runtime/a;I)Lx1/d;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: m22.a */
/* loaded from: classes19.dex */
public final class C46002a {

    /* compiled from: EGDSAncillaryTextWrapper.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m22.a$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184904a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f184905b;

        static {
            int[] iArr = new int[EnumC46008g.values().length];
            try {
                iArr[EnumC46008g.f184917d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC46008g.f184918e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f184904a = iArr;
            int[] iArr2 = new int[hn0.values().length];
            try {
                iArr2[hn0.f192391g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[hn0.f192393i.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[hn0.f192392h.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f184905b = iArr2;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final C81400d m144889a(@NotNull String it, long j14, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC3048a.mo12271u(891101567);
        if (C3049b.m12463J()) {
            C3049b.m12472S(891101567, i14, -1, "com.eg.shareduicomponents.flights.ancillary.common.buildAnnotatedText (EGDSAncillaryTextWrapper.kt:136)");
        }
        C81400d.a aVar = new C81400d.a(0, 1, null);
        int iM257456o = aVar.m257456o(new SpanStyle(j14, 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
        try {
            aVar.m257448g(it);
            Unit unit = Unit.f159932a;
            aVar.m257453l(iM257456o);
            C81400d c81400dM257458q = aVar.m257458q();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c81400dM257458q;
        } catch (Throwable th4) {
            aVar.m257453l(iM257456o);
            throw th4;
        }
    }

    @NotNull
    /* renamed from: b */
    public static final EnumC72105i m144890b(@NotNull hn0 hn0Var) {
        Intrinsics.checkNotNullParameter(hn0Var, "<this>");
        int i14 = a.f184905b[hn0Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? EnumC72105i.f289076g : EnumC72105i.f289076g : EnumC72105i.f289075f : EnumC72105i.f289077h;
    }
}
