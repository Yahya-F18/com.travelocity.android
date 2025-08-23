package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import md3.AbstractC52077e;
import o03.Heading;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import x03.EnumC81354s;

/* compiled from: Heading.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u001e\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0011\u0010\b\u001a\u00020\u0007*\u00020\u0006¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\n"}, m122960d2 = {"Lo03/z0;", "Li2/j;", "textAlign", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/z0;ILandroidx/compose/runtime/a;I)V", "Lx03/s;", "Lmd3/e;", "b", "(Lx03/s;)Lmd3/e;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: m13.i */
/* loaded from: classes3.dex */
public final class C45957i {

    /* compiled from: Heading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.i$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Heading f184570d;

        /* renamed from: e */
        public final /* synthetic */ int f184571e;

        /* renamed from: f */
        public final /* synthetic */ int f184572f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Heading heading, int i14, int i15) {
            super(2);
            this.f184570d = heading;
            this.f184571e = i14;
            this.f184572f = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C45957i.m144729a(this.f184570d, this.f184571e, interfaceC3048a, C53512x1.m167679a(this.f184572f | 1));
        }
    }

    /* compiled from: Heading.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: m13.i$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f184573a;

        static {
            int[] iArr = new int[EnumC81354s.values().length];
            try {
                iArr[EnumC81354s.f336028g.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC81354s.f336029h.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC81354s.f336030i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC81354s.f336031j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC81354s.f336032k.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[EnumC81354s.f336033l.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[EnumC81354s.f336034m.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f184573a = iArr;
        }
    }

    /* renamed from: a */
    public static final void m144729a(@NotNull Heading ToEGDSTypography, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        AbstractC52077e abstractC52077eM144730b;
        Intrinsics.checkNotNullParameter(ToEGDSTypography, "$this$ToEGDSTypography");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1107954912);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1107954912, i15, -1, "com.eg.universal_login.ui.common.component.creation.ToEGDSTypography (Heading.kt:13)");
        }
        EnumC81354s headingType = ToEGDSTypography.getHeadingType();
        if (headingType == null || (abstractC52077eM144730b = m144730b(headingType)) == null) {
            abstractC52077eM144730b = AbstractC52077e.c.f208175b;
        }
        C18400a1.m45685a(null, new EGDSTypographyAttributes(ToEGDSTypography.getText(), null, true, null, C33519j.m99518h(i14), i14, 10, null), abstractC52077eM144730b, interfaceC3048aMo12172C, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.f208154a << 6), 1);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(ToEGDSTypography, i14, i15));
        }
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC52077e m144730b(@NotNull EnumC81354s enumC81354s) {
        Intrinsics.checkNotNullParameter(enumC81354s, "<this>");
        switch (b.f184573a[enumC81354s.ordinal()]) {
            case 1:
                return AbstractC52077e.c.f208175b;
            case 2:
                return AbstractC52077e.d.f208184b;
            case 3:
                return AbstractC52077e.e.f208193b;
            case 4:
                return AbstractC52077e.f.f208203b;
            case 5:
                return AbstractC52077e.g.f208213b;
            case 6:
                return AbstractC52077e.h.f208223b;
            case 7:
                return AbstractC52077e.i.f208233b;
            default:
                return AbstractC52077e.j.f208243b;
        }
    }
}
