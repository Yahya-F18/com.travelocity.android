package y82;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18452r;
import com.expediagroup.egds.tokens.C18518c;
import ge.EgdsHeading;
import gu.UpfunnelInsurtechShoppingQuery;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.um0;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechIconListItem;
import nu.InsurtechTextList;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechDialog;
import p390ku.InsurtechPageLevelInfoFragment;
import p92.C59781c;
import q92.C62137j;
import qq1.C62931l;
import uz2.EnumC76865f;
import wz2.EnumC81214a;

/* compiled from: InsurtechBenefitSection.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\u001au\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\f\u001a\u00020\b2\u001c\b\u0002\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0019\u0010\u0016\u001a\u00020\u00112\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010\u001e\u001a\u00020\u00112\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00182\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u001b\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\b2\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00110\u001cH\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001a[\u0010%\u001a\u00020\u00112\b\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\"\u001a\u0004\u0018\u00010\u00022\b\u0010#\u001a\u0004\u0018\u00010\u00142\b\u0010$\u001a\u0004\u0018\u00010\n2\u001a\u0010\u0010\u001a\u0016\u0012\u0004\u0012\u00020\u000e\u0018\u00010\rj\n\u0012\u0004\u0012\u00020\u000e\u0018\u0001`\u000fH\u0003¢\u0006\u0004\b%\u0010&\u001a-\u0010)\u001a\u0004\u0018\u00010\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010'\u001a\u0004\u0018\u00010\n2\u0006\u0010(\u001a\u00020\u0014H\u0007¢\u0006\u0004\b)\u0010*\u001a\u0017\u0010,\u001a\u00020\u00112\u0006\u0010+\u001a\u00020\bH\u0007¢\u0006\u0004\b,\u0010-¨\u0006/²\u0006\u0010\u0010.\u001a\u0004\u0018\u00010\u00148\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Lku/u0;", "insurtechBenefitSectionFragmentSelections", "Lgu/f$e;", "pageLevelInfo", "", "shouldShowDivider", "Lku/h1;", "insurtechDialogData", "isBold", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "", "j", "(Landroidx/compose/ui/Modifier;Lp92/c;Lku/u0;Lgu/f$e;ZLku/h1;ZLjava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "", "heading", "p", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "Lnu/j3$a;", "items", "isCompact", "Lkotlin/Function1;", "showWebView", PhoneLaunchActivity.TAG, "(Ljava/util/List;ZZZLkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lku/u0$a;", "trigger", "viewModel", "token", "dialog", "h", "(Lku/u0$a;Landroidx/compose/ui/Modifier;Lp92/c;Ljava/lang/String;Lku/h1;Ljava/util/ArrayList;Landroidx/compose/runtime/a;I)V", "insurtechDialog", "dialogName", Defaults.ABLY_VERSION_PARAM, "(Lgu/f$e;Lku/h1;Ljava/lang/String;Landroidx/compose/runtime/a;I)Lku/h1;", "showDivider", "r", "(ZLandroidx/compose/runtime/a;I)V", "webViewUrl", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: y82.q */
/* loaded from: classes19.dex */
public final class C85052q {

    /* compiled from: InsurtechBenefitSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.q$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<String, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350183d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC53449i1<String> interfaceC53449i1) {
            super(1, Intrinsics.Kotlin.class, "openWebView", "InsurtechBenefitSection$openWebView(Landroidx/compose/runtime/MutableState;Ljava/lang/String;)V", 0);
            this.f350183d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            C85052q.m267453o(this.f350183d, p04);
        }
    }

    /* compiled from: InsurtechBenefitSection.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y82.q$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<String> f350184d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC53449i1<String> interfaceC53449i1) {
            super(0, Intrinsics.Kotlin.class, "closeWebView", "InsurtechBenefitSection$closeWebView(Landroidx/compose/runtime/MutableState;)V", 0);
            this.f350184d = interfaceC53449i1;
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            C85052q.m267449k(this.f350184d);
        }
    }

    /* renamed from: f */
    public static final void m267444f(final List<InsurtechTextList.Item> list, final boolean z14, final boolean z15, final boolean z16, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Iterator it;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(164861896);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z15) ? 256 : 128;
        }
        boolean z17 = z16;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12274v(z17) ? 2048 : 1024;
        }
        Function1<? super String, Unit> function12 = function1;
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(164861896, i15, -1, "com.eg.shareduicomponents.insurtech.attach.BenefitListSection (InsurtechBenefitSection.kt:134)");
            }
            interfaceC3048aMo12172C.mo12271u(1912082679);
            Modifier modifierM7352o = z15 ? C1998d1.m7352o(Modifier.INSTANCE, C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null) : Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12262r();
            Iterator it4 = list.iterator();
            int i16 = 0;
            while (it4.hasNext()) {
                Object next = it4.next();
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                InsurtechIconListItem insurtechIconListItem = ((InsurtechTextList.Item) next).getInsurtechIconListItem();
                interfaceC3048aMo12172C.mo12271u(1912087998);
                if (insurtechIconListItem == null) {
                    it = it4;
                } else {
                    boolean z18 = z14 && i16 < list.size() - 1;
                    it = it4;
                    C84996d.m267292d(insurtechIconListItem, modifierM7352o, z17, function12, list.size() - 1, i16, interfaceC3048aMo12172C, (i15 >> 3) & 8064, 0);
                    m267456r(z18, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                z17 = z16;
                function12 = function1;
                it4 = it;
                i16 = i17;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85052q.m267445g(list, z14, z15, z16, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m267445g(List list, boolean z14, boolean z15, boolean z16, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267444f(list, z14, z15, z16, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m267446h(final InsurtechBenefitSection.DialogTrigger dialogTrigger, final Modifier modifier, final C59781c c59781c, final String str, final InsurtechDialog insurtechDialog, final ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(119257875);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialogTrigger) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c59781c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(arrayList) ? 131072 : 65536;
        }
        if ((74899 & i15) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(119257875, i15, -1, "com.eg.shareduicomponents.insurtech.attach.DialogTriggerSection (InsurtechBenefitSection.kt:162)");
            }
            if (dialogTrigger == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                int i16 = i15 >> 6;
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C62137j.m193553m(c59781c, str, C3519q2.m15206a(modifier, "InsurtechBenefitSectionInsurtechBenefitDialogTrigger"), dialogTrigger.getInsurtechExperienceDialogTrigger(), insurtechDialog, EnumC81214a.f335354d, EnumC76865f.f311913e, null, null, null, null, null, null, false, arrayList, interfaceC3048a2, (i16 & 112) | (i16 & 14) | 1769472 | (i15 & 57344), (i15 >> 3) & 57344, 16256);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85052q.m267447i(dialogTrigger, modifier, c59781c, str, insurtechDialog, arrayList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m267447i(InsurtechBenefitSection.DialogTrigger dialogTrigger, Modifier modifier, C59781c c59781c, String str, InsurtechDialog insurtechDialog, ArrayList arrayList, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267446h(dialogTrigger, modifier, c59781c, str, insurtechDialog, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0253  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0286  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02c6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0302  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x031d  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x031f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x034f  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0353  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0380  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x03a9  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x03d5  */
    /* JADX WARN: Removed duplicated region for block: B:177:0x0407  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x011f  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m267448j(androidx.compose.p019ui.Modifier r27, p92.C59781c r28, @org.jetbrains.annotations.NotNull final p390ku.InsurtechBenefitSection r29, gu.UpfunnelInsurtechShoppingQuery.PageLevelInfo r30, final boolean r31, p390ku.InsurtechDialog r32, boolean r33, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r34, androidx.compose.runtime.InterfaceC3048a r35, final int r36, final int r37) {
        /*
            Method dump skipped, instructions count: 1062
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: y82.C85052q.m267448j(androidx.compose.ui.Modifier, p92.c, ku.u0, gu.f$e, boolean, ku.h1, boolean, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final void m267449k(InterfaceC53449i1<String> interfaceC53449i1) {
        m267452n(interfaceC53449i1, null);
    }

    /* renamed from: l */
    public static final String m267450l(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final Unit m267451m(Modifier modifier, C59781c c59781c, InsurtechBenefitSection insurtechBenefitSection, UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, boolean z14, InsurtechDialog insurtechDialog, boolean z15, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m267448j(modifier, c59781c, insurtechBenefitSection, pageLevelInfo, z14, insurtechDialog, z15, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m267452n(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* renamed from: o */
    public static final void m267453o(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        m267452n(interfaceC53449i1, str);
    }

    /* renamed from: p */
    public static final void m267454p(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-562262014);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-562262014, i15, -1, "com.eg.shareduicomponents.insurtech.attach.InsurtechHeadingSection (InsurtechBenefitSection.kt:112)");
            }
            String str2 = null;
            if (str != null && !StringsKt.m130339n0(str)) {
                str2 = str;
            }
            if (str2 != null) {
                um0 um0Var = um0.f202306m;
                C62931l.m195906b(C3519q2.m15206a(C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), "Heading"), new EgdsHeading(str2, um0Var), null, um0Var, 0, interfaceC3048aMo12172C, 3072, 20);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85052q.m267455q(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: q */
    public static final Unit m267455q(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267454p(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m267456r(final boolean z14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1353555001);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12274v(z14) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1353555001, i15, -1, "com.eg.shareduicomponents.insurtech.attach.ShowInsurtechBenefitListDivider (InsurtechBenefitSection.kt:201)");
            }
            if (z14) {
                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "InsurtechBenefitSectionDivider");
                C18518c c18518c = C18518c.f60317a;
                int i16 = C18518c.f60318b;
                C18452r.m46347a(C1998d1.m7351n(modifierM15206a, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16), c18518c.m48112A5(interfaceC3048aMo12172C, i16), c18518c.m48128C5(interfaceC3048aMo12172C, i16)), interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: y82.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C85052q.m267457s(z14, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m267457s(boolean z14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m267456r(z14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final InsurtechDialog m267460v(UpfunnelInsurtechShoppingQuery.PageLevelInfo pageLevelInfo, InsurtechDialog insurtechDialog, @NotNull String dialogName, InterfaceC3048a interfaceC3048a, int i14) {
        List<InsurtechPageLevelInfoFragment.Dialog> listM132489b;
        Intrinsics.checkNotNullParameter(dialogName, "dialogName");
        interfaceC3048a.mo12271u(-415841828);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-415841828, i14, -1, "com.eg.shareduicomponents.insurtech.attach.setInsurtechDialog (InsurtechBenefitSection.kt:183)");
        }
        if (pageLevelInfo != null && (listM132489b = pageLevelInfo.getInsurtechPageLevelInfoFragment().m132489b()) != null && !listM132489b.isEmpty()) {
            for (InsurtechPageLevelInfoFragment.Dialog dialog : listM132489b) {
                if (Intrinsics.m123810e(dialog.get__typename(), "InsurtechDialog") && Intrinsics.m123810e(dialog.getInsurtechDialog().getDialog().get__typename(), dialogName)) {
                    insurtechDialog = dialog.getInsurtechDialog();
                }
            }
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return insurtechDialog;
    }
}
