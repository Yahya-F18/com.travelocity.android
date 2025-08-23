package ii2;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsStandardLink;
import java.util.List;
import ke.ClickstreamAnalyticsData;
import ke.HttpURI;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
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
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p813zj.LoyaltyAccountBadge;
import re.LoyaltyAccountTraveler;
import re.LoyaltyRewardsValueSection;
import re.LoyaltyViewRewardsLinkSection;
import re.TravelerProfileSummaryResponse;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import wp1.C80145a;

/* compiled from: AccountSummaryComplete.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\u001a\u0083\u0001\u0010\u0016\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\b\b\u0002\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0091\u0001\u0010\u0019\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\r\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\u00102\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\b2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001ac\u0010\u001b\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u001b\u0010\u001c\u001ac\u0010\u001d\u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\b\u0002\u0010\r\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b\u001d\u0010\u001c\u001a_\u0010 \u001a\u00020\n2\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001f\u001a\u00020\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\bH\u0003¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Lre/j10;", "loyaltyRewardsValueSection", "Lzj/n1;", "badge", "Lre/dz;", "traveler", "Lre/n20;", "viewRewardsLinkSection", "Lkotlin/Function1;", "", "", "linkClick", "", "isAccountSummaryLoading", "Ltz2/v;", "tracking", "Lre/wd0;", "travelerProfile", "Lkotlin/Function0;", "onAvatarClick", "Lii2/q0;", "variant", "i", "(Lre/j10;Lzj/n1;Lre/dz;Lre/n20;Lkotlin/jvm/functions/Function1;ZLtz2/v;Lre/wd0;Lkotlin/jvm/functions/Function0;Lii2/q0;Landroidx/compose/runtime/a;II)V", "onClick", "s", "(Lre/j10;Lzj/n1;Lre/dz;Lre/n20;Ltz2/v;ZLre/wd0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lii2/q0;Landroidx/compose/runtime/a;III)V", "q", "(Lre/j10;Lre/n20;Ltz2/v;ZLkotlin/jvm/functions/Function0;Lzj/n1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "o", "showSpacerAboveLink", "rowUIEnabled", "m", "(Lre/j10;Lre/n20;Ltz2/v;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ii2.k */
/* loaded from: classes18.dex */
public final class C34662k {

    /* compiled from: AccountSummaryComplete.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ii2.k$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ EnumC34681q0 f131867d;

        /* renamed from: e */
        public final /* synthetic */ LoyaltyRewardsValueSection f131868e;

        /* renamed from: f */
        public final /* synthetic */ LoyaltyViewRewardsLinkSection f131869f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74590v f131870g;

        /* renamed from: h */
        public final /* synthetic */ boolean f131871h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f131872i;

        /* renamed from: j */
        public final /* synthetic */ LoyaltyAccountBadge f131873j;

        /* renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f131874k;

        /* compiled from: AccountSummaryComplete.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: ii2.k$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89802a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f131875a;

            static {
                int[] iArr = new int[EnumC34681q0.values().length];
                try {
                    iArr[EnumC34681q0.f131936d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC34681q0.f131937e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f131875a = iArr;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(EnumC34681q0 enumC34681q0, LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, InterfaceC74590v interfaceC74590v, boolean z14, Function0<Unit> function0, LoyaltyAccountBadge loyaltyAccountBadge, Function1<? super String, Unit> function1) {
            this.f131867d = enumC34681q0;
            this.f131868e = loyaltyRewardsValueSection;
            this.f131869f = loyaltyViewRewardsLinkSection;
            this.f131870g = interfaceC74590v;
            this.f131871h = z14;
            this.f131872i = function0;
            this.f131873j = loyaltyAccountBadge;
            this.f131874k = function1;
        }

        /* renamed from: a */
        public final void m103327a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2112477397, i14, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.InfoCardWidget.<anonymous>.<anonymous> (AccountSummaryComplete.kt:119)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7352o = C1998d1.m7352o(companion, c18518c.m48215N4(interfaceC3048a, i15), c18518c.m48215N4(interfaceC3048a, i15), c18518c.m48215N4(interfaceC3048a, i15), 0.0f, 8, null);
            C2008g.f fVarM7434o = C2008g.f10113a.m7434o(c18518c.m48144E5(interfaceC3048a, i15));
            EnumC34681q0 enumC34681q0 = this.f131867d;
            LoyaltyRewardsValueSection loyaltyRewardsValueSection = this.f131868e;
            LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection = this.f131869f;
            InterfaceC74590v interfaceC74590v = this.f131870g;
            boolean z14 = this.f131871h;
            Function0<Unit> function0 = this.f131872i;
            LoyaltyAccountBadge loyaltyAccountBadge = this.f131873j;
            Function1<String, Unit> function1 = this.f131874k;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(fVarM7434o, InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i16 = C89802a.f131875a[enumC34681q0.ordinal()];
            if (i16 == 1) {
                interfaceC3048a.mo12271u(-1554514819);
                C34662k.m103318o(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, function0, loyaltyAccountBadge, function1, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i16 != 2) {
                    interfaceC3048a.mo12271u(-1554517873);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1554492483);
                C34662k.m103320q(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, function0, loyaltyAccountBadge, function1, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m103327a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0173  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01f8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010d  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103312i(final re.LoyaltyRewardsValueSection r18, final p813zj.LoyaltyAccountBadge r19, final re.LoyaltyAccountTraveler r20, final re.LoyaltyViewRewardsLinkSection r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r22, boolean r23, final tz2.InterfaceC74590v r24, final re.TravelerProfileSummaryResponse r25, kotlin.jvm.functions.Function0<kotlin.Unit> r26, ii2.EnumC34681q0 r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34662k.m103312i(re.j10, zj.n1, re.dz, re.n20, kotlin.jvm.functions.Function1, boolean, tz2.v, re.wd0, kotlin.jvm.functions.Function0, ii2.q0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m103313j() {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m103314k(LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, Function1 function1, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u) {
        LoyaltyViewRewardsLinkSection.ContainerLink containerLink;
        if (loyaltyViewRewardsLinkSection != null && (containerLink = loyaltyViewRewardsLinkSection.getContainerLink()) != null) {
            HttpURI httpURI = containerLink.getEgdsInlineLink().getLinkAction().getUiLinkAction().getResource().getUri().getHttpURI();
            String value = httpURI != null ? httpURI.getValue() : null;
            if (value != null) {
                LoyaltyViewRewardsLinkSection.ContainerLinkAnalytics containerLinkAnalytics = loyaltyViewRewardsLinkSection.getContainerLinkAnalytics();
                ClickstreamAnalyticsData clickstreamAnalyticsData = containerLinkAnalytics != null ? containerLinkAnalytics.getClickstreamAnalyticsData() : null;
                if (clickstreamAnalyticsData != null && interfaceC74590v != null) {
                    C80145a.m253206e(C80145a.f331080a, clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, null, 8, null);
                }
                function1.invoke(value);
            }
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m103315l(LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyAccountTraveler loyaltyAccountTraveler, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, Function1 function1, boolean z14, InterfaceC74590v interfaceC74590v, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function0 function0, EnumC34681q0 enumC34681q0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103312i(loyaltyRewardsValueSection, loyaltyAccountBadge, loyaltyAccountTraveler, loyaltyViewRewardsLinkSection, function1, z14, interfaceC74590v, travelerProfileSummaryResponse, function0, enumC34681q0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m103316m(final LoyaltyRewardsValueSection loyaltyRewardsValueSection, final LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, final InterfaceC74590v interfaceC74590v, final boolean z14, final boolean z15, final Function0<Unit> function0, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        Function0<Unit> function02;
        Function1<? super String, Unit> function12;
        LoyaltyRewardsValueSection.SupportingMessage supportingMessage;
        EgdsStandardLink egdsStandardLink;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-283866516);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(loyaltyRewardsValueSection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(loyaltyViewRewardsLinkSection) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            interfaceC74590v2 = interfaceC74590v;
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) ? 256 : 128;
        } else {
            interfaceC74590v2 = interfaceC74590v;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            function02 = function0;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 131072 : 65536;
        } else {
            function02 = function0;
        }
        if ((1572864 & i14) == 0) {
            function12 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        } else {
            function12 = function1;
        }
        int i16 = i15;
        if ((599187 & i16) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-283866516, i16, -1, "com.eg.shareduicomponents.loyaltyaccountsummary.AvailableValueSectionBody (AccountSummaryComplete.kt:235)");
            }
            interfaceC3048aMo12172C.mo12271u(1352348305);
            if (loyaltyRewardsValueSection != null) {
                List<LoyaltyRewardsValueSection.SupportingMessage> listM200995b = loyaltyRewardsValueSection.m200995b();
                String str = "";
                if ((listM200995b != null ? listM200995b.size() : 0) > 0) {
                    String text = (listM200995b == null || (supportingMessage = (LoyaltyRewardsValueSection.SupportingMessage) CollectionsKt.m123365x0(listM200995b, 0)) == null || (egdsStandardLink = supportingMessage.getEgdsStandardLink()) == null) ? null : egdsStandardLink.getText();
                    if (text != null) {
                        str = text;
                    }
                }
                Modifier.Companion companion = Modifier.INSTANCE;
                C34695x0.m103400e(C3519q2.m15206a(companion, "AvailableValueSectionVisibility"), InterfaceC3070c.INSTANCE.m12804g(), loyaltyRewardsValueSection, function12, function02, str, interfaceC74590v2, interfaceC3048aMo12172C, ((i16 << 6) & 896) | 54 | ((i16 >> 9) & 7168) | ((i16 >> 3) & 57344) | ((i16 << 12) & 3670016), 0);
                if (loyaltyViewRewardsLinkSection != null && z14) {
                    C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48128C5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                }
            }
            interfaceC3048aMo12172C.mo12262r();
            if (loyaltyViewRewardsLinkSection != null) {
                C34679p1.m103376e(C3519q2.m15206a(Modifier.INSTANCE, "viewRewardsLinkSectionComposableVisibility"), loyaltyViewRewardsLinkSection, function0, z15, interfaceC3048aMo12172C, (i16 & 112) | 6 | ((i16 >> 9) & 896) | ((i16 >> 3) & 7168), 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ii2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C34662k.m103317n(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, z15, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m103317n(LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, InterfaceC74590v interfaceC74590v, boolean z14, boolean z15, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m103316m(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, z15, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01ed  */
    /* JADX WARN: Removed duplicated region for block: B:113:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103318o(final re.LoyaltyRewardsValueSection r18, final re.LoyaltyViewRewardsLinkSection r19, final tz2.InterfaceC74590v r20, boolean r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, final p813zj.LoyaltyAccountBadge r23, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34662k.m103318o(re.j10, re.n20, tz2.v, boolean, kotlin.jvm.functions.Function0, zj.n1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: p */
    public static final Unit m103319p(LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, InterfaceC74590v interfaceC74590v, boolean z14, Function0 function0, LoyaltyAccountBadge loyaltyAccountBadge, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103318o(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, function0, loyaltyAccountBadge, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:112:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00e2  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0113  */
    /* renamed from: q */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103320q(final re.LoyaltyRewardsValueSection r18, final re.LoyaltyViewRewardsLinkSection r19, final tz2.InterfaceC74590v r20, boolean r21, final kotlin.jvm.functions.Function0<kotlin.Unit> r22, final p813zj.LoyaltyAccountBadge r23, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34662k.m103320q(re.j10, re.n20, tz2.v, boolean, kotlin.jvm.functions.Function0, zj.n1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: r */
    public static final Unit m103321r(LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, InterfaceC74590v interfaceC74590v, boolean z14, Function0 function0, LoyaltyAccountBadge loyaltyAccountBadge, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m103320q(loyaltyRewardsValueSection, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, function0, loyaltyAccountBadge, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0215  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x023f  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x027b A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02fd  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:177:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0106  */
    /* renamed from: s */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m103322s(final re.LoyaltyRewardsValueSection r29, final p813zj.LoyaltyAccountBadge r30, final re.LoyaltyAccountTraveler r31, final re.LoyaltyViewRewardsLinkSection r32, final tz2.InterfaceC74590v r33, boolean r34, final re.TravelerProfileSummaryResponse r35, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r36, kotlin.jvm.functions.Function0<kotlin.Unit> r37, final kotlin.jvm.functions.Function0<kotlin.Unit> r38, ii2.EnumC34681q0 r39, androidx.compose.runtime.InterfaceC3048a r40, final int r41, final int r42, final int r43) {
        /*
            Method dump skipped, instructions count: 805
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ii2.C34662k.m103322s(re.j10, zj.n1, re.dz, re.n20, tz2.v, boolean, re.wd0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, ii2.q0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: t */
    public static final Unit m103323t() {
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m103324u(LoyaltyRewardsValueSection loyaltyRewardsValueSection, LoyaltyAccountBadge loyaltyAccountBadge, LoyaltyAccountTraveler loyaltyAccountTraveler, LoyaltyViewRewardsLinkSection loyaltyViewRewardsLinkSection, InterfaceC74590v interfaceC74590v, boolean z14, TravelerProfileSummaryResponse travelerProfileSummaryResponse, Function1 function1, Function0 function0, Function0 function02, EnumC34681q0 enumC34681q0, int i14, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m103322s(loyaltyRewardsValueSection, loyaltyAccountBadge, loyaltyAccountTraveler, loyaltyViewRewardsLinkSection, interfaceC74590v, z14, travelerProfileSummaryResponse, function1, function0, function02, enumC34681q0, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15), i16);
        return Unit.f159932a;
    }
}
