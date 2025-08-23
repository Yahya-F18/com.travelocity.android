package l22;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18409b0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.egds.tokens.C18522g;
import e32.C23917q;
import java.util.Iterator;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import m22.C46002a;
import md3.AbstractC52073a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.p482ws.WebSocketProtocol;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p275h1.AbstractC31158c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsCategorizedListSection;
import p724x1.C81400d;
import pq1.C60875j;
import q22.AncillaryAction;
import q22.AncillaryCardSection;
import q22.AncillaryCardSectionSectionData;
import q22.AncillaryText;
import q22.C61870h;
import q22.EnumC61864b;
import q22.EnumC61869g;
import q22.EnumC61875m;
import q22.PreLoadAncillaryCardSection;
import ro.AndroidFlightsAncillarySummaryLoadedQuery;
import s72.C68042r;
import tc3.AbstractC72106j;
import tc3.EnumC72105i;
import tz2.InterfaceC74590v;
import xb3.AbstractC82441k;
import xb3.EnumC82438h;

/* compiled from: AncillaryCard.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u001aI\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001aE\u0010\r\u001a\u00020\t2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a1\u0010\u0013\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a;\u0010\u0017\u001a\u00020\t2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u0017\u0010\u0018\u001a\u001b\u0010\u0019\u001a\u00020\t2\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a'\u0010\u001b\u001a\u00020\t2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010\u001e\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u0015H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a!\u0010#\u001a\u00020\t2\u0006\u0010 \u001a\u00020\u00152\b\b\u0002\u0010\"\u001a\u00020!H\u0003¢\u0006\u0004\b#\u0010$\u001a!\u0010)\u001a\u00020\t2\u0006\u0010&\u001a\u00020%2\b\b\u0002\u0010(\u001a\u00020'H\u0003¢\u0006\u0004\b)\u0010*¨\u0006,²\u0006\u000e\u0010+\u001a\u00020!8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lq22/g;", "contentType", "", "inlineErrorMessage", "Lro/a$c;", "data", "Lq22/p;", "preLoadData", "Lkotlin/Function0;", "", "buttonAction", "t", "(Lq22/g;Ljava/lang/String;Lro/a$c;Lq22/p;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "G", "(Lq22/g;Lro/a$c;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lq22/p;Landroidx/compose/runtime/a;II)V", "Lq22/k;", "ancillaryErrorMessage", "Lq22/a;", "ancillaryAction", "z", "(Lq22/k;Lq22/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lq22/j;", "ancillaryCardSectionSectionData", "w", "(Lq22/k;Lq22/j;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "E", "(Lq22/p;Landroidx/compose/runtime/a;II)V", "p", "(Lq22/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "seatData", "N", "(Lq22/j;Landroidx/compose/runtime/a;I)V", "ancillarySectionData", "", "isItemExpando", "I", "(Lq22/j;ZLandroidx/compose/runtime/a;II)V", "Lq22/i;", "ancillarySection", "", "sectionItemTakeSize", "C", "(Lq22/i;ILandroidx/compose/runtime/a;II)V", "expanded", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l22.p */
/* loaded from: classes19.dex */
public final class C42803p {

    /* compiled from: AncillaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l22.p$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AncillaryCardSectionSectionData f170620d;

        /* renamed from: e */
        public final /* synthetic */ boolean f170621e;

        public a(AncillaryCardSectionSectionData ancillaryCardSectionSectionData, boolean z14) {
            this.f170620d = ancillaryCardSectionSectionData;
            this.f170621e = z14;
        }

        /* renamed from: a */
        public final void m135015a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1668091946, i14, -1, "com.eg.shareduicomponents.flights.ancillary.ExpandoContent.<anonymous> (AncillaryCard.kt:294)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            AncillaryCardSectionSectionData ancillaryCardSectionSectionData = this.f170620d;
            boolean z14 = this.f170621e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-304545209);
            for (AncillaryCardSection ancillaryCardSection : CollectionsKt.m123336i1(ancillaryCardSectionSectionData.m193037c(), 2)) {
                C42803p.m134975C(ancillaryCardSection, z14 ? 5 : ancillaryCardSection.m193033b().size(), interfaceC3048a, 0, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m135015a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AncillaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: l22.p$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AncillaryCardSectionSectionData f170622d;

        public b(AncillaryCardSectionSectionData ancillaryCardSectionSectionData) {
            this.f170622d = ancillaryCardSectionSectionData;
        }

        /* renamed from: a */
        public final void m135016a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(969869109, i14, -1, "com.eg.shareduicomponents.flights.ancillary.ExpandoContent.<anonymous> (AncillaryCard.kt:310)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            AncillaryCardSectionSectionData ancillaryCardSectionSectionData = this.f170622d;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048a.mo12271u(-304528444);
            Iterator<T> it = ancillaryCardSectionSectionData.m193037c().iterator();
            while (it.hasNext()) {
                C42803p.m134975C((AncillaryCardSection) it.next(), 0, interfaceC3048a, 0, 2);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m135016a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: AncillaryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l22.p$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f170623a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f170624b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f170625c;

        static {
            int[] iArr = new int[EnumC61869g.values().length];
            try {
                iArr[EnumC61869g.f246019d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC61869g.f246020e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC61869g.f246021f.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f170623a = iArr;
            int[] iArr2 = new int[EnumC61875m.values().length];
            try {
                iArr2[EnumC61875m.f246038d.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC61875m.f246039e.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC61875m.f246040f.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f170624b = iArr2;
            int[] iArr3 = new int[EnumC61864b.values().length];
            try {
                iArr3[EnumC61864b.f246009d.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[EnumC61864b.f246010e.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            f170625c = iArr3;
        }
    }

    /* renamed from: A */
    public static final Unit m134973A(AncillaryText ancillaryText, AncillaryAction ancillaryAction, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135014z(ancillaryText, ancillaryAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m134974B(AncillaryText ancillaryText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityMessage = ancillaryText.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241632d0(semantics, accessibilityMessage);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010f A[LOOP:0: B:56:0x0109->B:58:0x010f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0175  */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* renamed from: C */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134975C(final q22.AncillaryCardSection r24, int r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l22.C42803p.m134975C(q22.i, int, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: D */
    public static final Unit m134976D(AncillaryCardSection ancillaryCardSection, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m134975C(ancillaryCardSection, i14, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final void m134977E(PreLoadAncillaryCardSection preLoadAncillaryCardSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        PreLoadAncillaryCardSection preLoadAncillaryCardSection2;
        int i16;
        final PreLoadAncillaryCardSection preLoadAncillaryCardSection3;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1370691478);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
        } else if ((i14 & 6) == 0) {
            preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
            i16 = (interfaceC3048aMo12172C.mo12203Q(preLoadAncillaryCardSection2) ? 4 : 2) | i14;
        } else {
            preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            preLoadAncillaryCardSection3 = preLoadAncillaryCardSection2;
        } else {
            preLoadAncillaryCardSection3 = i17 != 0 ? null : preLoadAncillaryCardSection2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(1370691478, i16, -1, "com.eg.shareduicomponents.flights.ancillary.AncillaryCardSkeleton (AncillaryCard.kt:192)");
            }
            interfaceC3048aMo12172C.mo12271u(-1112043800);
            if (preLoadAncillaryCardSection3 != null) {
                interfaceC3048aMo12172C.mo12271u(-1112042039);
                Iterator<T> it = preLoadAncillaryCardSection3.m193057a().iterator();
                while (it.hasNext()) {
                    C23917q.m70339r(C61870h.m193028o((FlightsCategorizedListSection) it.next(), preLoadAncillaryCardSection3.m193057a().size() == 1), C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null), false, null, null, interfaceC3048aMo12172C, 0, 28);
                }
                interfaceC3048aMo12172C.mo12262r();
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C60875j.m190242r(C3519q2.m15206a(C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i18), 0.0f, c18518c.m48509y5(interfaceC3048aMo12172C, i18), 5, null), "SkeletonLines"), null, null, null, null, 0.0f, null, interfaceC3048aMo12172C, 0, WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m134978F(preLoadAncillaryCardSection3, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: F */
    public static final Unit m134978F(PreLoadAncillaryCardSection preLoadAncillaryCardSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m134977E(preLoadAncillaryCardSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final void m134979G(@NotNull final EnumC61869g contentType, final AndroidFlightsAncillarySummaryLoadedQuery.Data data, final String str, @NotNull final Function0<Unit> buttonAction, PreLoadAncillaryCardSection preLoadAncillaryCardSection, InterfaceC3048a interfaceC3048a, final int i14, final int i15) throws Resources.NotFoundException {
        int i16;
        final PreLoadAncillaryCardSection preLoadAncillaryCardSection2;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(buttonAction, "buttonAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-238960409);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(contentType) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(data) ? 32 : 16;
        }
        if ((i15 & 4) != 0) {
            i16 |= 384;
        } else if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i15 & 8) != 0) {
            i16 |= 3072;
        } else if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(buttonAction) ? 2048 : 1024;
        }
        int i17 = i15 & 16;
        if (i17 != 0) {
            i16 |= 24576;
        } else if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(preLoadAncillaryCardSection) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i16 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            preLoadAncillaryCardSection2 = preLoadAncillaryCardSection;
        } else {
            PreLoadAncillaryCardSection preLoadAncillaryCardSection3 = i17 != 0 ? null : preLoadAncillaryCardSection;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-238960409, i16, -1, "com.eg.shareduicomponents.flights.ancillary.AncillaryContent (AncillaryCard.kt:89)");
            }
            int i18 = c.f170623a[contentType.ordinal()];
            if (i18 == 1) {
                interfaceC3048aMo12172C.mo12271u(468571146);
                m134977E(preLoadAncillaryCardSection3, interfaceC3048aMo12172C, (i16 >> 12) & 14, 0);
                interfaceC3048aMo12172C.mo12262r();
            } else if (i18 == 2) {
                interfaceC3048aMo12172C.mo12271u(468574159);
                m135011w(data != null ? C61870h.m193016c(data) : null, data != null ? C61870h.m193017d(data) : null, str, buttonAction, interfaceC3048aMo12172C, i16 & 8064);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                if (i18 != 3) {
                    interfaceC3048aMo12172C.mo12271u(468569578);
                    interfaceC3048aMo12172C.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048aMo12172C.mo12271u(468581848);
                m135014z(data != null ? C61870h.m193016c(data) : null, data != null ? C61870h.m193015b(data) : null, buttonAction, interfaceC3048aMo12172C, (i16 >> 3) & 896);
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            preLoadAncillaryCardSection2 = preLoadAncillaryCardSection3;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.h
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m134980H(contentType, data, str, buttonAction, preLoadAncillaryCardSection2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: H */
    public static final Unit m134980H(EnumC61869g enumC61869g, AndroidFlightsAncillarySummaryLoadedQuery.Data data, String str, Function0 function0, PreLoadAncillaryCardSection preLoadAncillaryCardSection, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m134979G(enumC61869g, data, str, function0, preLoadAncillaryCardSection, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0125  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m134981I(final q22.AncillaryCardSectionSectionData r22, boolean r23, androidx.compose.runtime.InterfaceC3048a r24, final int r25, final int r26) {
        /*
            Method dump skipped, instructions count: 302
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l22.C42803p.m134981I(q22.j, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final boolean m134982J(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: K */
    public static final void m134983K(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: L */
    public static final Unit m134984L(AncillaryCardSectionSectionData ancillaryCardSectionSectionData, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m134983K(interfaceC53449i1, z14);
        C68042r.m213549l(interfaceC74590v, ancillaryCardSectionSectionData.getExpandToggle().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m134985M(AncillaryCardSectionSectionData ancillaryCardSectionSectionData, boolean z14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m134981I(ancillaryCardSectionSectionData, z14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m134986N(final AncillaryCardSectionSectionData ancillaryCardSectionSectionData, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1822576112);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(ancillaryCardSectionSectionData) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1822576112, i15, -1, "com.eg.shareduicomponents.flights.ancillary.ShowAllSections (AncillaryCard.kt:258)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48215N4(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-2031356213);
            Iterator<T> it = ancillaryCardSectionSectionData.m193037c().iterator();
            while (it.hasNext()) {
                m134975C((AncillaryCardSection) it.next(), 0, interfaceC3048aMo12172C, 0, 2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m134987O(ancillaryCardSectionSectionData, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: O */
    public static final Unit m134987O(AncillaryCardSectionSectionData ancillaryCardSectionSectionData, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m134986N(ancillaryCardSectionSectionData, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final void m135004p(final AncillaryAction ancillaryAction, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02 = function0;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2122483055);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(ancillaryAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2122483055, i15, -1, "com.eg.shareduicomponents.flights.ancillary.AncillaryAction (AncillaryCard.kt:217)");
            }
            EnumC61864b ancillaryActionType = ancillaryAction != null ? ancillaryAction.getAncillaryActionType() : null;
            int i16 = ancillaryActionType != null ? c.f170625c[ancillaryActionType.ordinal()] : -1;
            if (i16 == 1) {
                interfaceC3048aMo12172C.mo12271u(1083295024);
                String text = ancillaryAction.getText();
                if (text == null || text.length() <= 0) {
                    text = null;
                }
                if (text == null) {
                    function02 = function0;
                } else {
                    AbstractC82441k.Secondary secondary = new AbstractC82441k.Secondary(EnumC82438h.f340253g);
                    Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C18518c.f60317a.m48143E4(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 13, null);
                    interfaceC3048aMo12172C.mo12271u(124227594);
                    boolean z14 = (i15 & 14) == 4;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: l22.o
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C42803p.m135005q(ancillaryAction, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    String str = text;
                    function02 = function0;
                    EGDSButtonKt.m45618g(secondary, function02, C77028m.m241498f(modifierM7352o, false, (Function1) objMo12199O, 1, null), null, str, null, false, false, false, null, interfaceC3048aMo12172C, (i15 & 112) | 6, 1000);
                    interfaceC3048aMo12172C = interfaceC3048aMo12172C;
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            } else if (i16 != 2) {
                interfaceC3048aMo12172C.mo12271u(1084619065);
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(1083993826);
                String text2 = ancillaryAction.getText();
                String str2 = (text2 == null || text2.length() <= 0) ? null : text2;
                if (str2 != null) {
                    AbstractC72106j.c cVar = new AbstractC72106j.c(str2, EnumC72105i.f289076g, false, false, 0.0f, 0, null, 124, null);
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048aMo12172C.mo12271u(124250174);
                    boolean z15 = (i15 & 14) == 4;
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new Function1() { // from class: l22.b
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C42803p.m135006r(ancillaryAction, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C18409b0.m45711a(cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), function02, false, interfaceC3048aMo12172C, AbstractC72106j.c.f289105k | ((i15 << 3) & 896), 8);
                    Unit unit2 = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
                function02 = function0;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m135007s(ancillaryAction, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m135005q(AncillaryAction ancillaryAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityMessage = ancillaryAction.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241591A(semantics, accessibilityMessage, null);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m135006r(AncillaryAction ancillaryAction, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityMessage = ancillaryAction.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241591A(semantics, accessibilityMessage, null);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m135007s(AncillaryAction ancillaryAction, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135004p(ancillaryAction, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:91:? A[RETURN, SYNTHETIC] */
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135008t(@org.jetbrains.annotations.NotNull final q22.EnumC61869g r15, final java.lang.String r16, ro.AndroidFlightsAncillarySummaryLoadedQuery.Data r17, q22.PreLoadAncillaryCardSection r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, androidx.compose.runtime.InterfaceC3048a r20, final int r21, final int r22) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l22.C42803p.m135008t(q22.g, java.lang.String, ro.a$c, q22.p, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: u */
    public static final Unit m135009u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m135010v(EnumC61869g enumC61869g, String str, AndroidFlightsAncillarySummaryLoadedQuery.Data data, PreLoadAncillaryCardSection preLoadAncillaryCardSection, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m135008t(enumC61869g, str, data, preLoadAncillaryCardSection, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m135011w(final AncillaryText ancillaryText, final AncillaryCardSectionSectionData ancillaryCardSectionSectionData, final String str, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        String text;
        AncillaryAction ancillaryAction;
        int i16;
        boolean z14;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2147184333);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(ancillaryText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(ancillaryCardSectionSectionData) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2147184333, i15, -1, "com.eg.shareduicomponents.flights.ancillary.AncillaryCardDetailsAvailable (AncillaryCard.kt:150)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "AncillaryCardSuccess"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i17), 0.0f, 0.0f, 13, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(682579081);
            if (str == null) {
                i16 = i15;
                z14 = true;
                ancillaryAction = null;
            } else {
                if (ancillaryText == null || (text = ancillaryText.getText()) == null || text.length() <= 0) {
                    text = null;
                }
                interfaceC3048aMo12172C.mo12271u(682581396);
                if (text == null) {
                    i16 = i15;
                    z14 = true;
                    ancillaryAction = null;
                } else {
                    C81400d c81400dM144889a = C46002a.m144889a(text, C18516a.f60310a.m47810p(interfaceC3048aMo12172C, C18516a.f60311b), interfaceC3048aMo12172C, 0);
                    AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                    Modifier modifierM7352o2 = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48215N4(interfaceC3048aMo12172C, i17), 7, null);
                    interfaceC3048aMo12172C.mo12271u(273906342);
                    boolean z15 = (i15 & 14) == 4;
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: l22.k
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C42803p.m135012x(ancillaryText, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    ancillaryAction = null;
                    i16 = i15;
                    z14 = true;
                    C18465v0.m46469b(c81400dM144889a, cVar, C3519q2.m15206a(C77028m.m241498f(modifierM7352o2, false, (Function1) objMo12199O, 1, null), "Ancillary Inline Error Text"), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(682600812);
            if (ancillaryCardSectionSectionData != null) {
                int i18 = c.f170624b[C61870h.m193022i(ancillaryCardSectionSectionData).ordinal()];
                if (i18 == z14) {
                    interfaceC3048aMo12172C.mo12271u(-1310926607);
                    m134986N(ancillaryCardSectionSectionData, interfaceC3048aMo12172C, 0);
                    interfaceC3048aMo12172C.mo12262r();
                } else if (i18 == 2) {
                    interfaceC3048aMo12172C.mo12271u(-1310922582);
                    m134981I(ancillaryCardSectionSectionData, false, interfaceC3048aMo12172C, 0, 2);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    if (i18 != 3) {
                        interfaceC3048aMo12172C.mo12271u(-1310929417);
                        interfaceC3048aMo12172C.mo12262r();
                        throw new NoWhenBranchMatchedException();
                    }
                    interfaceC3048aMo12172C.mo12271u(-1310919542);
                    m134981I(ancillaryCardSectionSectionData, z14, interfaceC3048aMo12172C, 48, 0);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            m135004p(ancillaryCardSectionSectionData != null ? ancillaryCardSectionSectionData.getAncillaryAction() : ancillaryAction, function0, interfaceC3048aMo12172C, (i16 >> 6) & 112);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m135013y(ancillaryText, ancillaryCardSectionSectionData, str, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m135012x(AncillaryText ancillaryText, InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        String accessibilityMessage = ancillaryText.getAccessibilityMessage();
        if (accessibilityMessage == null) {
            accessibilityMessage = "";
        }
        C77035t.m241632d0(semantics, accessibilityMessage);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m135013y(AncillaryText ancillaryText, AncillaryCardSectionSectionData ancillaryCardSectionSectionData, String str, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m135011w(ancillaryText, ancillaryCardSectionSectionData, str, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m135014z(final AncillaryText ancillaryText, final AncillaryAction ancillaryAction, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        InterfaceC3048a interfaceC3048a2;
        String text;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-867769211);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(ancillaryText) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(ancillaryAction) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-867769211, i17, -1, "com.eg.shareduicomponents.flights.ancillary.AncillaryCardError (AncillaryCard.kt:111)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7573h = C2043r1.m7573h(C3519q2.m15206a(companion, "AncillaryCardError"), 0.0f, 1, null);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(modifierM7573h, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 0.0f, 0.0f, 13, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            String str = (ancillaryText == null || (text = ancillaryText.getText()) == null || text.length() <= 0) ? null : text;
            interfaceC3048aMo12172C.mo12271u(1423056174);
            if (str == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
                i16 = i17;
            } else {
                InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
                Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a2);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2038p1 c2038p1 = C2038p1.f10238a;
                Modifier modifierM7587v = C2043r1.m7587v(C1998d1.m7352o(companion, 0.0f, 0.0f, c18518c.m48143E4(interfaceC3048aMo12172C, i18), 0.0f, 11, null), c18518c.m48223O4(interfaceC3048aMo12172C, i18));
                AbstractC31158c abstractC31158cM48551T = C18522g.f60324a.m48551T(interfaceC3048aMo12172C, C18522g.f60325b);
                C18516a c18516a = C18516a.f60310a;
                int i19 = C18516a.f60311b;
                i16 = i17;
                C2801r1.m11139a(abstractC31158cM48551T, null, modifierM7587v, c18516a.m47810p(interfaceC3048aMo12172C, i19), interfaceC3048aMo12172C, 48, 0);
                C81400d c81400dM144889a = C46002a.m144889a(str, c18516a.m47810p(interfaceC3048aMo12172C, i19), interfaceC3048aMo12172C, 0);
                AbstractC52073a.c cVar = new AbstractC52073a.c(null, null, 0, null, 15, null);
                interfaceC3048aMo12172C.mo12271u(2072531397);
                boolean z14 = (i16 & 14) == 4;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: l22.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C42803p.m134974B(ancillaryText, (InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C18465v0.m46469b(c81400dM144889a, cVar, C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), 0, 0, null, interfaceC3048aMo12172C, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12244l();
            }
            interfaceC3048a2.mo12262r();
            m135004p(ancillaryAction, function0, interfaceC3048a2, (i16 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l22.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C42803p.m134973A(ancillaryText, ancillaryAction, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
