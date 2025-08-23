package d52;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import md0.cl0;
import md0.s11;
import md0.u41;
import org.jetbrains.annotations.NotNull;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: UIExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a#\u0010\u0005\u001a\u00020\u00042\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r\u001a\u001b\u0010\u0011\u001a\u00020\u000e*\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lmd0/u41;", "iconPosition", "", "token", "Lxb3/f;", "d", "(Lmd0/u41;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lxb3/f;", "Lmd0/cl0;", "buttonStyle", "Lxb3/h;", "buttonSize", "Lxb3/k;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lmd0/cl0;Lxb3/h;)Lxb3/k;", "Landroidx/compose/ui/Modifier;", "Lmd0/s11;", "flightsButtonWidth", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/Modifier;Lmd0/s11;)Landroidx/compose/ui/Modifier;", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d52.d */
/* loaded from: classes19.dex */
public final class C21273d {

    /* compiled from: UIExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d52.d$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f73324a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f73325b;

        static {
            int[] iArr = new int[u41.values().length];
            try {
                iArr[u41.f202017h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[u41.f202016g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f73324a = iArr;
            int[] iArr2 = new int[cl0.values().length];
            try {
                iArr2[cl0.f189243h.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[cl0.f189244i.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            f73325b = iArr2;
        }
    }

    /* compiled from: UIExtensions.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d52.d$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ s11 f73326d;

        /* compiled from: UIExtensions.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: d52.d$b$a */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f73327a;

            static {
                int[] iArr = new int[s11.values().length];
                try {
                    iArr[s11.f199553h.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[s11.f199552g.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f73327a = iArr;
            }
        }

        public b(s11 s11Var) {
            this.f73326d = s11Var;
        }

        /* renamed from: a */
        public final Modifier m62473a(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(-1282048502);
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1282048502, i14, -1, "com.eg.shareduicomponents.flights.helper.getButtonWidth.<anonymous> (UIExtensions.kt:35)");
            }
            s11 s11Var = this.f73326d;
            int i15 = s11Var != null ? a.f73327a[s11Var.ordinal()] : -1;
            Modifier modifierM7565I = i15 != 1 ? i15 != 2 ? Modifier.INSTANCE : C2043r1.m7565I(composed, null, false, 3, null) : C2043r1.m7573h(composed, 0.0f, 1, null);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM7565I;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m62473a(modifier, interfaceC3048a, num.intValue());
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC82441k m62469a(@NotNull cl0 buttonStyle, @NotNull EnumC82438h buttonSize) {
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(buttonSize, "buttonSize");
        int i14 = a.f73325b[buttonStyle.ordinal()];
        return i14 != 1 ? i14 != 2 ? new AbstractC82441k.Primary(buttonSize) : new AbstractC82441k.Tertiary(buttonSize, null, 2, null) : new AbstractC82441k.Secondary(buttonSize);
    }

    /* renamed from: b */
    public static /* synthetic */ AbstractC82441k m62470b(cl0 cl0Var, EnumC82438h enumC82438h, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            enumC82438h = EnumC82438h.f340254h;
        }
        return m62469a(cl0Var, enumC82438h);
    }

    @NotNull
    /* renamed from: c */
    public static final Modifier m62471c(@NotNull Modifier modifier, s11 s11Var) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        return C3093f.m12880c(modifier, null, new b(s11Var), 1, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004c  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final xb3.AbstractC82436f m62472d(md0.u41 r3, java.lang.String r4, androidx.compose.runtime.InterfaceC3048a r5, int r6) {
        /*
            r0 = -1371510722(0xffffffffae40683e, float:-4.374833E-11)
            r5.mo12271u(r0)
            boolean r1 = androidx.compose.runtime.C3049b.m12463J()
            r2 = -1
            if (r1 == 0) goto L12
            java.lang.String r1 = "com.eg.shareduicomponents.flights.helper.getIconType (UIExtensions.kt:16)"
            androidx.compose.runtime.C3049b.m12472S(r0, r6, r2, r1)
        L12:
            r0 = 1
            r1 = 0
            if (r4 != 0) goto L18
            r4 = r1
            goto L20
        L18:
            int r6 = r6 >> 3
            r6 = r6 & 14
            java.lang.Integer r4 = qr1.C62963h.m195972m(r4, r1, r5, r6, r0)
        L20:
            if (r4 == 0) goto L53
            int r4 = r4.intValue()
            if (r3 != 0) goto L29
            goto L31
        L29:
            int[] r6 = d52.C21273d.a.f73324a
            int r3 = r3.ordinal()
            r2 = r6[r3]
        L31:
            r3 = 2
            if (r2 == r0) goto L40
            if (r2 == r3) goto L39
            xb3.f$d r3 = xb3.AbstractC82436f.d.f340245d
            goto L46
        L39:
            xb3.f$c r6 = new xb3.f$c
            r6.<init>(r4, r1, r3, r1)
        L3e:
            r3 = r6
            goto L46
        L40:
            xb3.f$e r6 = new xb3.f$e
            r6.<init>(r4, r1, r3, r1)
            goto L3e
        L46:
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L4f
            androidx.compose.runtime.C3049b.m12471R()
        L4f:
            r5.mo12262r()
            return r3
        L53:
            xb3.f$d r3 = xb3.AbstractC82436f.d.f340245d
            boolean r4 = androidx.compose.runtime.C3049b.m12463J()
            if (r4 == 0) goto L5e
            androidx.compose.runtime.C3049b.m12471R()
        L5e:
            r5.mo12262r()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: d52.C21273d.m62472d(md0.u41, java.lang.String, androidx.compose.runtime.a, int):xb3.f");
    }
}
