package ct2;

import a40.TravelContentTextQuery;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import bt2.InterfaceC7003a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import ge.EgdsSpannableText;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;
import ld3.EnumC43634c;
import md0.um0;
import md3.AbstractC52077e;

/* compiled from: TravelContentTextColumns.kt */
@Metadata(m122959d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\u001aS\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\nH\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\f0\n2\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a[\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\u0017\u001a\u00020\u00162\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\f0\u0018H\u0003¢\u0006\u0004\b\u001a\u0010\u001b\u001a\u001f\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u001d\u001a\u00020\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a;\u0010$\u001a \u0012\u001c\u0012\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0#0\"2\f\u0010\u0001\u001a\b\u0012\u0004\u0012\u00020!0 H\u0003¢\u0006\u0004\b$\u0010%\u001a\u0013\u0010'\u001a\u00020&*\u00020!H\u0002¢\u0006\u0004\b'\u0010(\u001a\u0015\u0010*\u001a\u00020)*\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b*\u0010+\u001a\u0015\u0010,\u001a\u00020)*\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b,\u0010+\u001a\u0015\u0010-\u001a\u00020)*\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b-\u0010+\u001a\u0015\u0010.\u001a\u00020)*\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b.\u0010+¨\u00060²\u0006$\u0010/\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 \u0012\n\u0012\b\u0012\u0004\u0012\u00020!0 0#8\nX\u008a\u0084\u0002"}, m122960d2 = {"La40/a$o;", "data", "Landroidx/compose/ui/Modifier;", "modifier", "Lmd3/e;", "subHeaderStyle", "Landroidx/compose/ui/c$b;", "horizontalAlignment", "Li2/j;", "textAlign", "Lkotlin/Function1;", "Lbt2/a;", "", "onAction", "h", "(La40/a$o;Landroidx/compose/ui/Modifier;Lmd3/e;Landroidx/compose/ui/c$b;ILkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "j", "(La40/a$o;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "La40/a$h;", "header", "La40/a$n;", "subHeader", "Lmd0/um0;", "headerStyle", "Lkotlin/Function0;", "descriptionContent", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;La40/a$h;La40/a$n;Lmd3/e;ILandroidx/compose/ui/c$b;Lmd0/um0;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Lge/g4;", "firstHeading", "s", "(La40/a$o;Lge/g4;Landroidx/compose/runtime/a;I)La40/a$o;", "", "La40/a$f;", "Ln0/d3;", "Lkotlin/Pair;", "t", "(Ljava/util/List;Landroidx/compose/runtime/a;I)Ln0/d3;", "", "n", "(La40/a$f;)Ljava/lang/String;", "", "p", "(La40/a$f;)Z", "r", "o", "q", "splitDescription", "travel-content_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ct2.m */
/* loaded from: classes2.dex */
public final class C20643m {

    /* compiled from: TravelContentTextColumns.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ct2.m$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TravelContentTextQuery.TextComponents f71242d;

        /* renamed from: e */
        public final /* synthetic */ int f71243e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC3070c.b f71244f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC7003a, Unit> f71245g;

        /* JADX WARN: Multi-variable type inference failed */
        public a(TravelContentTextQuery.TextComponents textComponents, int i14, InterfaceC3070c.b bVar, Function1<? super InterfaceC7003a, Unit> function1) {
            this.f71242d = textComponents;
            this.f71243e = i14;
            this.f71244f = bVar;
            this.f71245g = function1;
        }

        /* renamed from: a */
        public final void m60532a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(862326105, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.TravelContentTextOneColumn.<anonymous> (TravelContentTextColumns.kt:41)");
            }
            C20646p.m60536c(this.f71242d.m665c(), null, this.f71243e, this.f71244f, this.f71245g, interfaceC3048a, 0, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m60532a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelContentTextColumns.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ct2.m$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC7003a, Unit> f71246d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53426d3<Pair<List<TravelContentTextQuery.Description>, List<TravelContentTextQuery.Description>>> f71247e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super InterfaceC7003a, Unit> function1, InterfaceC53426d3<? extends Pair<? extends List<TravelContentTextQuery.Description>, ? extends List<TravelContentTextQuery.Description>>> interfaceC53426d3) {
            this.f71246d = function1;
            this.f71247e = interfaceC53426d3;
        }

        /* renamed from: a */
        public final void m60533a(InterfaceC3048a interfaceC3048a, int i14) {
            InterfaceC3048a interfaceC3048a2 = interfaceC3048a;
            if ((i14 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                interfaceC3048a2.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(239673414, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.TravelContentTextTwoColumns.<anonymous> (TravelContentTextColumns.kt:83)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(C18518c.f60317a.m48112A5(interfaceC3048a2, C18518c.f60318b));
            Function1<InterfaceC7003a, Unit> function1 = this.f71246d;
            InterfaceC53426d3<Pair<List<TravelContentTextQuery.Description>, List<TravelContentTextQuery.Description>>> interfaceC53426d3 = this.f71247e;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(fVarM7434o, InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048a2, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a2, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a2, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048a2.mo12271u(899026096);
            int i15 = 0;
            while (i15 < 2) {
                Pair pairM60520k = C20643m.m60520k(interfaceC53426d3);
                C20646p.m60536c((List) (i15 == 0 ? pairM60520k.m122970e() : pairM60520k.m122971f()), InterfaceC2035o1.m7538e(c2038p1, Modifier.INSTANCE, 1.0f, false, 2, null), 0, null, function1, interfaceC3048a2, 0, 12);
                i15++;
                interfaceC3048a2 = interfaceC3048a;
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m60533a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TravelContentTextColumns.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ct2.m$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f71248a;

        static {
            int[] iArr = new int[EnumC43634c.values().length];
            try {
                iArr[EnumC43634c.f174738d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43634c.f174739e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43634c.f174740f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC43634c.f174741g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[EnumC43634c.f174742h.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f71248a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:122:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0102  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60515f(final androidx.compose.p019ui.Modifier r18, final a40.TravelContentTextQuery.Header r19, final a40.TravelContentTextQuery.SubHeader r20, final md3.AbstractC52077e r21, final int r22, final androidx.compose.p019ui.InterfaceC3070c.b r23, md0.um0 r24, final kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 506
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20643m.m60515f(androidx.compose.ui.Modifier, a40.a$h, a40.a$n, md3.e, int, androidx.compose.ui.c$b, md0.um0, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m60516g(Modifier modifier, TravelContentTextQuery.Header header, TravelContentTextQuery.SubHeader subHeader, AbstractC52077e abstractC52077e, int i14, InterfaceC3070c.b bVar, um0 um0Var, Function2 function2, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60515f(modifier, header, subHeader, abstractC52077e, i14, bVar, um0Var, function2, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0123  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60517h(@org.jetbrains.annotations.NotNull final a40.TravelContentTextQuery.TextComponents r19, androidx.compose.p019ui.Modifier r20, md3.AbstractC52077e r21, androidx.compose.p019ui.InterfaceC3070c.b r22, int r23, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super bt2.InterfaceC7003a, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20643m.m60517h(a40.a$o, androidx.compose.ui.Modifier, md3.e, androidx.compose.ui.c$b, int, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m60518i(TravelContentTextQuery.TextComponents textComponents, Modifier modifier, AbstractC52077e abstractC52077e, InterfaceC3070c.b bVar, int i14, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m60517h(textComponents, modifier, abstractC52077e, bVar, i14, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:123:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0084  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60519j(@org.jetbrains.annotations.NotNull final a40.TravelContentTextQuery.TextComponents r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super bt2.InterfaceC7003a, kotlin.Unit> r22, androidx.compose.p019ui.Modifier r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 487
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ct2.C20643m.m60519j(a40.a$o, kotlin.jvm.functions.Function1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Pair<List<TravelContentTextQuery.Description>, List<TravelContentTextQuery.Description>> m60520k(InterfaceC53426d3<? extends Pair<? extends List<TravelContentTextQuery.Description>, ? extends List<TravelContentTextQuery.Description>>> interfaceC53426d3) {
        return (Pair) interfaceC53426d3.getValue();
    }

    /* renamed from: l */
    public static final Unit m60521l(TravelContentTextQuery.TextComponents textComponents, Function1 function1, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m60519j(textComponents, function1, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final String m60523n(TravelContentTextQuery.Description description) {
        String text;
        EgdsHeading egdsHeading = description.getEgdsHeading();
        if (egdsHeading != null && (text = egdsHeading.getText()) != null) {
            return text;
        }
        EgdsSpannableText egdsSpannableText = description.getEgdsSpannableText();
        String text2 = egdsSpannableText != null ? egdsSpannableText.getText() : null;
        return text2 == null ? "" : text2;
    }

    /* renamed from: o */
    public static final boolean m60524o(TravelContentTextQuery.Description description) {
        EgdsSpannableText egdsSpannableText;
        List<EgdsSpannableText.InlineContent> listM87961d;
        EgdsSpannableText egdsSpannableText2;
        List<EgdsSpannableText.Content> listM87960c;
        if (description != null && (egdsSpannableText2 = description.getEgdsSpannableText()) != null && (listM87960c = egdsSpannableText2.m87960c()) != null) {
            List<EgdsSpannableText.Content> list = listM87960c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((EgdsSpannableText.Content) it.next()).getEgdsInlineLink() != null) {
                        return true;
                    }
                }
            }
        }
        if (description == null || (egdsSpannableText = description.getEgdsSpannableText()) == null || (listM87961d = egdsSpannableText.m87961d()) == null) {
            return false;
        }
        List<EgdsSpannableText.InlineContent> list2 = listM87961d;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            if (((EgdsSpannableText.InlineContent) it4.next()).getEgdsInlineLink() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: p */
    public static final boolean m60525p(TravelContentTextQuery.Description description) {
        EgdsSpannableText egdsSpannableText;
        List<EgdsSpannableText.InlineContent> listM87961d;
        EgdsSpannableText egdsSpannableText2;
        List<EgdsSpannableText.Content> listM87960c;
        if (description != null && (egdsSpannableText2 = description.getEgdsSpannableText()) != null && (listM87960c = egdsSpannableText2.m87960c()) != null) {
            List<EgdsSpannableText.Content> list = listM87960c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((EgdsSpannableText.Content) it.next()).getEgdsPlainText() != null) {
                        return true;
                    }
                }
            }
        }
        if (description == null || (egdsSpannableText = description.getEgdsSpannableText()) == null || (listM87961d = egdsSpannableText.m87961d()) == null) {
            return false;
        }
        List<EgdsSpannableText.InlineContent> list2 = listM87961d;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            if (((EgdsSpannableText.InlineContent) it4.next()).getEgdsPlainText() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: q */
    public static final boolean m60526q(TravelContentTextQuery.Description description) {
        return m60525p(description) || m60527r(description) || m60524o(description);
    }

    /* renamed from: r */
    public static final boolean m60527r(TravelContentTextQuery.Description description) {
        EgdsSpannableText egdsSpannableText;
        List<EgdsSpannableText.InlineContent> listM87961d;
        EgdsSpannableText egdsSpannableText2;
        List<EgdsSpannableText.Content> listM87960c;
        if (description != null && (egdsSpannableText2 = description.getEgdsSpannableText()) != null && (listM87960c = egdsSpannableText2.m87960c()) != null) {
            List<EgdsSpannableText.Content> list = listM87960c;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    if (((EgdsSpannableText.Content) it.next()).getEgdsStylizedText() != null) {
                        return true;
                    }
                }
            }
        }
        if (description == null || (egdsSpannableText = description.getEgdsSpannableText()) == null || (listM87961d = egdsSpannableText.m87961d()) == null) {
            return false;
        }
        List<EgdsSpannableText.InlineContent> list2 = listM87961d;
        if ((list2 instanceof Collection) && list2.isEmpty()) {
            return false;
        }
        Iterator<T> it4 = list2.iterator();
        while (it4.hasNext()) {
            if (((EgdsSpannableText.InlineContent) it4.next()).getEgdsStylizedText() != null) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: s */
    public static final TravelContentTextQuery.TextComponents m60528s(TravelContentTextQuery.TextComponents textComponents, EgdsHeading egdsHeading, InterfaceC3048a interfaceC3048a, int i14) {
        Object obj;
        Object next;
        EgdsSpannableText.InlineContent inlineContent;
        List<EgdsSpannableText.InlineContent> listM87961d;
        Object next2;
        interfaceC3048a.mo12271u(1047904116);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1047904116, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.moveHeaderOutOfDescription (TravelContentTextColumns.kt:133)");
        }
        if (textComponents.getHeader() == null) {
            List listT1 = CollectionsKt.m123358t1(textComponents.m665c());
            List list = listT1;
            List list2 = listT1;
            Iterator it = list2.iterator();
            while (true) {
                obj = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                EgdsSpannableText egdsSpannableText = ((TravelContentTextQuery.Description) next).getEgdsSpannableText();
                if (egdsSpannableText == null || (listM87961d = egdsSpannableText.m87961d()) == null) {
                    inlineContent = null;
                } else {
                    Iterator<T> it4 = listM87961d.iterator();
                    while (true) {
                        if (!it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                        if (Intrinsics.m123810e(((EgdsSpannableText.InlineContent) next2).getEgdsHeading(), egdsHeading)) {
                            break;
                        }
                    }
                    inlineContent = (EgdsSpannableText.InlineContent) next2;
                }
                if (inlineContent != null) {
                    break;
                }
            }
            if (!TypeIntrinsics.m123872a(list).remove(next)) {
                Iterator it5 = list2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Object next3 = it5.next();
                    if (Intrinsics.m123810e(((TravelContentTextQuery.Description) next3).getEgdsHeading(), egdsHeading)) {
                        obj = next3;
                        break;
                    }
                }
                TypeIntrinsics.m123872a(list).remove(obj);
            }
            textComponents = TravelContentTextQuery.TextComponents.m663b(textComponents, new TravelContentTextQuery.Header("Header", egdsHeading), null, listT1, null, 10, null);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return textComponents;
    }

    /* renamed from: t */
    public static final InterfaceC53426d3<Pair<List<TravelContentTextQuery.Description>, List<TravelContentTextQuery.Description>>> m60529t(final List<TravelContentTextQuery.Description> list, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1451244022);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1451244022, i14, -1, "com.eg.shareduicomponents.travelcontent.editorial.text.components.splitDescriptionByCharacters (TravelContentTextColumns.kt:168)");
        }
        interfaceC3048a.mo12271u(-1138859981);
        boolean zMo12268t = interfaceC3048a.mo12268t(list);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = C53493s2.m167617d(new Function0() { // from class: ct2.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C20643m.m60530u(list);
                }
            });
            interfaceC3048a.mo12187I(objMo12199O);
        }
        InterfaceC53426d3<Pair<List<TravelContentTextQuery.Description>, List<TravelContentTextQuery.Description>>> interfaceC53426d3 = (InterfaceC53426d3) objMo12199O;
        interfaceC3048a.mo12262r();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC53426d3;
    }

    /* renamed from: u */
    public static final Pair m60530u(List list) {
        String strE0 = CollectionsKt.m123302E0(list, " ", null, null, 0, null, new Function1() { // from class: ct2.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C20643m.m60531v((TravelContentTextQuery.Description) obj);
            }
        }, 30, null);
        int length = strE0.length() / 2;
        int i14 = length;
        while (i14 < StringsKt.m130323f0(strE0) && strE0.charAt(i14) != ' ') {
            i14++;
        }
        if (i14 != StringsKt.m130323f0(strE0)) {
            length = i14;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator it = list.iterator();
        int length2 = 0;
        boolean z14 = false;
        while (it.hasNext()) {
            TravelContentTextQuery.Description description = (TravelContentTextQuery.Description) it.next();
            String strM60523n = m60523n(description);
            if (length2 < length) {
                arrayList.add(description);
            } else if (length2 >= length) {
                if (length2 >= length - strM60523n.length()) {
                    z14 = true;
                }
                if (z14 || !m60526q(description)) {
                    arrayList2.add(description);
                } else {
                    arrayList.add(description);
                }
                if (m60526q(description)) {
                    z14 = true;
                }
            }
            length2 += strM60523n.length() + 1;
        }
        return TuplesKt.m122991a(arrayList, arrayList2);
    }

    /* renamed from: v */
    public static final CharSequence m60531v(TravelContentTextQuery.Description it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return m60523n(it);
    }
}
