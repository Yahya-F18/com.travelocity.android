package ei2;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2039q;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2799q3;
import androidx.compose.material.C2803r3;
import androidx.compose.material.C2809s0;
import androidx.compose.material.TabPosition;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.eg.sharedui.NoTestCoverageGenerated;
import com.expediagroup.egds.components.core.C18376R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import db3.C21573d;
import du3.C23268a;
import ge.EgdsBulletedList;
import ge.EgdsTextIconsList;
import ge.EgdsTextList;
import ge.EgdsUnorderedList;
import io.ably.lib.transport.Defaults;
import java.util.Iterator;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.FontWeight;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.qq0;
import md3.EnumC52076d;
import ob3.C57259a;
import org.jetbrains.annotations.NotNull;
import p307i2.C33519j;
import p396l2.C42774w;
import p497oy.LodgingCard;
import p497oy.ProductCardSheetTabListContent;
import p497oy.ProductCardSheetTabularContent;
import p497oy.ShoppingProductCardSheetPriceAndButtonFooter;
import p497oy.ShoppingTab;
import p658v0.C76975c;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: ShoppingScalingTabListContainer.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a'\u0010\u0006\u001a\u00020\u00052\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a/\u0010\r\u001a\u00020\u00052\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0014\b\u0002\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a)\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000b2\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0014\u0010\u0015\u001a!\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\b\b\u0002\u0010\u0013\u001a\u00020\u0012H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001aU\u0010\"\u001a\u00020\u00052\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020 \u0018\u00010\u00002\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0003¢\u0006\u0004\b\"\u0010#\u001aM\u0010&\u001a\u00020\u00052\u0006\u0010$\u001a\u00020 2\u0006\u0010%\u001a\u00020\u001c2\u0018\u0010\u001d\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u001c0\u001b0\u001a2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u00050\nH\u0007¢\u0006\u0004\b&\u0010'\u001aC\u0010.\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u000b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00050)2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010,\u001a\u00020+2\b\b\u0002\u0010-\u001a\u00020+H\u0003¢\u0006\u0004\b.\u0010/\u001a\u000f\u00100\u001a\u00020\u0005H\u0003¢\u0006\u0004\b0\u00101\u001a\u0017\u00104\u001a\u00020\u00052\u0006\u00103\u001a\u000202H\u0003¢\u0006\u0004\b4\u00105\u001a\u0017\u00108\u001a\u0002072\u0006\u00106\u001a\u00020+H\u0003¢\u0006\u0004\b8\u00109\u001a\u0017\u0010=\u001a\u00020<2\u0006\u0010;\u001a\u00020:H\u0002¢\u0006\u0004\b=\u0010>¨\u0006?²\u0006\u000e\u0010\u0011\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Loy/c1$l;", "contents", "Loy/nb;", "cardSheetTabularContent", "", "y", "(Ljava/util/List;Loy/nb;Landroidx/compose/runtime/a;I)V", "Loy/nb$a;", "cardSheetTabularBody", "Lkotlin/Function1;", "", "onSelectedTab", "I", "(Loy/nb$a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Loy/ue;", "cardSheetTabFooterContent", "selectedTabID", "Landroidx/compose/ui/Modifier;", "modifier", Defaults.ABLY_VERSION_PARAM, "(Loy/ue;Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Loy/ib;", "cardSheetTabListContent", "G", "(Loy/ib;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ln0/i1;", "Lkotlin/Pair;", "", "selectedTabIndex", "Landroidx/compose/ui/graphics/Color;", "backgroundColor", "Loy/nb$d;", "tabs", "Q", "(Ln0/i1;JLjava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "tab", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "s", "(Loy/nb$d;ILn0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "Lkotlin/Function0;", "onClick", "", "enabled", "selected", "O", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;ZZLandroidx/compose/runtime/a;II)V", "R", "(Landroidx/compose/runtime/a;I)V", "Landroidx/compose/material/p3;", "tabPosition", "M", "(Landroidx/compose/material/p3;Landroidx/compose/runtime/a;I)V", "isEnabled", "", "X", "(ZLandroidx/compose/runtime/a;I)F", "Loy/ib$a;", "bodyItem", "Lge/ha;", "Y", "(Loy/ib$a;)Lge/ha;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ei2.m0 */
/* loaded from: classes19.dex */
public final class C24845m0 {

    /* compiled from: ShoppingScalingTabListContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingScalingTabListContainerKt$ShoppingScalingTabularContents$3$1$1", m123675f = "ShoppingScalingTabListContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ei2.m0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f89078d;

        /* renamed from: e */
        public final /* synthetic */ Function1<String, Unit> f89079e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Pair<String, Integer>> f89080f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(Function1<? super String, Unit> function1, InterfaceC53449i1<Pair<String, Integer>> interfaceC53449i1, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f89079e = function1;
            this.f89080f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f89079e, this.f89080f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f89078d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f89079e.invoke(this.f89080f.getValue().m122970e());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ShoppingScalingTabListContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ei2.m0$b */
    public static final class b implements Function3<InterfaceC2039q, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f89081d;

        /* renamed from: e */
        public final /* synthetic */ boolean f89082e;

        /* renamed from: f */
        public final /* synthetic */ String f89083f;

        public b(boolean z14, boolean z15, String str) {
            this.f89081d = z14;
            this.f89082e = z15;
            this.f89083f = str;
        }

        /* renamed from: a */
        public final void m73685a(InterfaceC2039q Tab, InterfaceC3048a interfaceC3048a, int i14) {
            long jM13120n;
            Intrinsics.checkNotNullParameter(Tab, "$this$Tab");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1808956081, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.TabItem.<anonymous> (ShoppingScalingTabListContainer.kt:250)");
            }
            AbstractC7402n abstractC7402nM63398a = C21573d.m63398a();
            if (this.f89081d) {
                interfaceC3048a.mo12271u(-262757732);
                jM13120n = C18516a.f60310a.m48095zo(interfaceC3048a, C18516a.f60311b);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(-262683301);
                jM13120n = Color.m13120n(C18516a.f60310a.m48043xo(interfaceC3048a, C18516a.f60311b), C24845m0.m73657X(this.f89082e, interfaceC3048a, 0), 0.0f, 0.0f, 0.0f, 14, null);
                interfaceC3048a.mo12262r();
            }
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            long jM134875e = C42774w.m134875e(c18518c.m48486v6(interfaceC3048a, i15));
            long jM134875e2 = C42774w.m134875e(c18518c.m48478u6(interfaceC3048a, i15));
            FontWeight fontWeight = EnumC52076d.f208149f.getCom.expediagroup.ui.platform.mojo.protocol.model.TextElement.JSON_PROPERTY_WEIGHT java.lang.String();
            int iM99525a = C33519j.INSTANCE.m99525a();
            C2711a4.m10603b(this.f89083f, C1998d1.m7350m(Modifier.INSTANCE, 0.0f, c18518c.m48112A5(interfaceC3048a, i15), 1, null), jM13120n, jM134875e, null, fontWeight, abstractC7402nM63398a, 0L, null, C33519j.m99518h(iM99525a), jM134875e2, 0, false, 0, 0, null, null, interfaceC3048a, 0, 0, 129424);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2039q interfaceC2039q, InterfaceC3048a interfaceC3048a, Integer num) {
            m73685a(interfaceC2039q, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingScalingTabListContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ei2.m0$c */
    public static final class c implements Function3<List<? extends TabPosition>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53449i1<Pair<String, Integer>> f89084d;

        public c(InterfaceC53449i1<Pair<String, Integer>> interfaceC53449i1) {
            this.f89084d = interfaceC53449i1;
        }

        /* renamed from: a */
        public final void m73686a(List<TabPosition> tabPositions, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(tabPositions, "tabPositions");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-215805423, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.Tabs.<anonymous> (ShoppingScalingTabListContainer.kt:199)");
            }
            C24845m0.m73646M(tabPositions.get(this.f89084d.getValue().m122971f().intValue()), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(List<? extends TabPosition> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m73686a(list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ShoppingScalingTabListContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ei2.m0$d */
    public static final class d implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ProductCardSheetTabularContent.Tab> f89085d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Pair<String, Integer>> f89086e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f89087f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<ProductCardSheetTabularContent.Tab> list, InterfaceC53449i1<Pair<String, Integer>> interfaceC53449i1, Function1<? super String, Unit> function1) {
            this.f89085d = list;
            this.f89086e = interfaceC53449i1;
            this.f89087f = function1;
        }

        /* renamed from: a */
        public final void m73687a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-346962927, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.Tabs.<anonymous> (ShoppingScalingTabListContainer.kt:205)");
            }
            List<ProductCardSheetTabularContent.Tab> list = this.f89085d;
            InterfaceC53449i1<Pair<String, Integer>> interfaceC53449i1 = this.f89086e;
            Function1<String, Unit> function1 = this.f89087f;
            int i15 = 0;
            for (Object obj : list) {
                int i16 = i15 + 1;
                if (i15 < 0) {
                    C41063f.m123537x();
                }
                C24845m0.m73677s((ProductCardSheetTabularContent.Tab) obj, i15, interfaceC53449i1, function1, interfaceC3048a, 0);
                i15 = i16;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m73687a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m73634A(InterfaceC53449i1 interfaceC53449i1, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m73639F(interfaceC53449i1, it);
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final Unit m73635B(List list, ProductCardSheetTabularContent productCardSheetTabularContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73683y(list, productCardSheetTabularContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final Unit m73636C(List list, ProductCardSheetTabularContent productCardSheetTabularContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73683y(list, productCardSheetTabularContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m73637D(List list, ProductCardSheetTabularContent productCardSheetTabularContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73683y(list, productCardSheetTabularContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m73638E(List list, ProductCardSheetTabularContent productCardSheetTabularContent, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73683y(list, productCardSheetTabularContent, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m73639F(InterfaceC53449i1<String> interfaceC53449i1, String str) {
        interfaceC53449i1.setValue(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:64:? A[RETURN, SYNTHETIC] */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73640G(final p497oy.ProductCardSheetTabListContent r25, androidx.compose.p019ui.Modifier r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24845m0.m73640G(oy.ib, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: H */
    public static final Unit m73641H(ProductCardSheetTabListContent productCardSheetTabListContent, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73640G(productCardSheetTabListContent, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73642I(final p497oy.ProductCardSheetTabularContent.CardSheetTabularBody r20, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24845m0.m73642I(oy.nb$a, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: J */
    public static final Unit m73643J(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final Unit m73644K(ProductCardSheetTabularContent.CardSheetTabularBody cardSheetTabularBody, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73642I(cardSheetTabularBody, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m73645L(ProductCardSheetTabularContent.CardSheetTabularBody cardSheetTabularBody, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73642I(cardSheetTabularBody, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: M */
    public static final void m73646M(final TabPosition tabPosition, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(138918548);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(tabPosition) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(138918548, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.TabIndicator (ShoppingScalingTabListContainer.kt:281)");
            }
            Modifier modifierM11125e = C2799q3.f15321a.m11125e(Modifier.INSTANCE, tabPosition);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            BoxKt.m7200a(C1882e.m6778d(C1998d1.m7350m(C3080h.m12843a(C2043r1.m7574i(modifierM11125e, c18518c.m48518z6(interfaceC3048aMo12172C, i16)), C2329e.m8720d(c18518c.m48510y6(interfaceC3048aMo12172C, i16))), c18518c.m48461s5(interfaceC3048aMo12172C, i16), 0.0f, 2, null), C18516a.f60310a.m48069yo(interfaceC3048aMo12172C, C18516a.f60311b), null, 2, null), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24845m0.m73647N(tabPosition, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final Unit m73647N(TabPosition tabPosition, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73646M(tabPosition, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x010c  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:82:? A[RETURN, SYNTHETIC] */
    @com.eg.sharedui.NoTestCoverageGenerated
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73648O(final java.lang.String r20, final kotlin.jvm.functions.Function0<kotlin.Unit> r21, androidx.compose.p019ui.Modifier r22, boolean r23, boolean r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24845m0.m73648O(java.lang.String, kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, boolean, boolean, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m73649P(String str, Function0 function0, Modifier modifier, boolean z14, boolean z15, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73648O(str, function0, modifier, z14, z15, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: Q */
    public static final void m73650Q(final InterfaceC53449i1<Pair<String, Integer>> interfaceC53449i1, final long j14, final List<ProductCardSheetTabularContent.Tab> list, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final long j15;
        List<ProductCardSheetTabularContent.Tab> list2;
        Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(955569273);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            j15 = j14;
            i15 |= interfaceC3048aMo12172C.mo12286z(j15) ? 32 : 16;
        } else {
            j15 = j14;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            list2 = list;
            function12 = function1;
        } else {
            int i16 = -1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(955569273, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.Tabs (ShoppingScalingTabListContainer.kt:189)");
            }
            if (list == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.x
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24845m0.m73653T(interfaceC53449i1, j15, list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            list2 = list;
            function12 = function1;
            Iterator<ProductCardSheetTabularContent.Tab> it = list2.iterator();
            int i17 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                if (Intrinsics.m123810e(it.next().getShoppingTab().getTabId(), interfaceC53449i1.getValue().m122970e())) {
                    i16 = i17;
                    break;
                }
                i17++;
            }
            Integer numValueOf = Integer.valueOf(i16);
            if (numValueOf.intValue() < 0) {
                numValueOf = null;
            }
            C2803r3.m11146b(numValueOf != null ? numValueOf.intValue() : 0, C2043r1.m7561E(C3519q2.m15206a(Modifier.INSTANCE, "ShoppingScalingTabListContentsTabs"), null, false, 3, null), j14, 0L, C76975c.m241308e(-215805423, true, new c(interfaceC53449i1), interfaceC3048aMo12172C, 54), C24820a.f88978a.m73632a(), C76975c.m241308e(-346962927, true, new d(list2, interfaceC53449i1, function12), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i15 << 3) & 896) | 1794096, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final List<ProductCardSheetTabularContent.Tab> list3 = list2;
            final Function1<? super String, Unit> function13 = function12;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ei2.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24845m0.m73654U(interfaceC53449i1, j14, list3, function13, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NoTestCoverageGenerated
    /* renamed from: R */
    public static final void m73651R(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1004890231);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1004890231, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.TabsDivider (ShoppingScalingTabListContainer.kt:269)");
            }
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), "ShoppingScalingTabListContentsTabsDivider"), C18516a.f60310a.m47965uo(interfaceC3048aMo12172C, C18516a.f60311b), C18518c.f60317a.m48438p6(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, interfaceC3048aMo12172C, 6, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24845m0.m73652S(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: S */
    public static final Unit m73652S(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73651R(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final Unit m73653T(InterfaceC53449i1 interfaceC53449i1, long j14, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73650Q(interfaceC53449i1, j14, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: U */
    public static final Unit m73654U(InterfaceC53449i1 interfaceC53449i1, long j14, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m73650Q(interfaceC53449i1, j14, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NoTestCoverageGenerated
    /* renamed from: X */
    public static final float m73657X(boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-791663775);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-791663775, i14, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.colorAlpha (ShoppingScalingTabListContainer.kt:294)");
        }
        float fM178522c = z14 ? 1.0f : C57259a.m178522c(C18376R.fraction.switch__disabled__opacity, interfaceC3048a, 0);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM178522c;
    }

    /* renamed from: Y */
    public static final EgdsTextList m73658Y(ProductCardSheetTabListContent.Content content) {
        EgdsTextList egdsTextList = content.getOnShoppingProductCardSheetListBodySection().getItems().getEgdsTextList();
        EgdsUnorderedList egdsUnorderedList = content.getOnShoppingProductCardSheetListBodySection().getItems().getEgdsTextList().getEgdsUnorderedList();
        EgdsUnorderedList egdsUnorderedListM88381b = egdsUnorderedList != null ? EgdsUnorderedList.m88381b(egdsUnorderedList, qq0.f198549h, null, null, 6, null) : null;
        EgdsBulletedList egdsBulletedList = content.getOnShoppingProductCardSheetListBodySection().getItems().getEgdsTextList().getEgdsBulletedList();
        EgdsBulletedList egdsBulletedListM87752b = egdsBulletedList != null ? EgdsBulletedList.m87752b(egdsBulletedList, null, qq0.f198549h, null, null, 13, null) : null;
        EgdsTextIconsList egdsTextIconsList = content.getOnShoppingProductCardSheetListBodySection().getItems().getEgdsTextList().getEgdsTextIconsList();
        return EgdsTextList.m87679b(egdsTextList, null, egdsUnorderedListM88381b, egdsBulletedListM87752b, egdsTextIconsList != null ? EgdsTextIconsList.m88516b(egdsTextIconsList, null, qq0.f198549h, null, 5, null) : null, 1, null);
    }

    /* renamed from: s */
    public static final void m73677s(@NotNull final ProductCardSheetTabularContent.Tab tab, final int i14, @NotNull final InterfaceC53449i1<Pair<String, Integer>> selectedTabIndex, @NotNull final Function1<? super String, Unit> onSelectedTab, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        final int i17;
        final ShoppingTab shoppingTab;
        Intrinsics.checkNotNullParameter(tab, "tab");
        Intrinsics.checkNotNullParameter(selectedTabIndex, "selectedTabIndex");
        Intrinsics.checkNotNullParameter(onSelectedTab, "onSelectedTab");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-828902269);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tab) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i17 = i14;
            i16 |= interfaceC3048aMo12172C.mo12283y(i17) ? 32 : 16;
        } else {
            i17 = i14;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(selectedTabIndex) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onSelectedTab) ? 2048 : 1024;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-828902269, i16, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.GenerateTabItem (ShoppingScalingTabListContainer.kt:217)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            ShoppingTab shoppingTab2 = tab.getShoppingTab();
            String label = shoppingTab2.getLabel();
            interfaceC3048aMo12172C.mo12271u(697679125);
            boolean zMo12203Q = ((i16 & 112) == 32) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(shoppingTab2) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                shoppingTab = shoppingTab2;
                Function0 function0 = new Function0() { // from class: ei2.a0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C24845m0.m73678t(selectedTabIndex, shoppingTab, i17, onSelectedTab, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            } else {
                shoppingTab = shoppingTab2;
            }
            interfaceC3048aMo12172C.mo12262r();
            m73648O(label, (Function0) objMo12199O, null, true, Intrinsics.m123810e(selectedTabIndex.getValue().m122970e(), shoppingTab.getTabId()), interfaceC3048aMo12172C, 3072, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24845m0.m73679u(tab, i14, selectedTabIndex, onSelectedTab, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m73678t(InterfaceC53449i1 interfaceC53449i1, ShoppingTab shoppingTab, int i14, Function1 function1, InterfaceC74590v interfaceC74590v) {
        interfaceC53449i1.setValue(new Pair(shoppingTab.getTabId(), Integer.valueOf(i14)));
        function1.invoke(shoppingTab.getTabId());
        C68042r.m213549l(interfaceC74590v, shoppingTab.getClickAnalytics().getClientSideAnalytics());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m73679u(ProductCardSheetTabularContent.Tab tab, int i14, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73677s(tab, i14, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:? A[RETURN, SYNTHETIC] */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m73680v(final p497oy.ShoppingProductCardSheetPriceAndButtonFooter r25, final java.lang.String r26, androidx.compose.p019ui.Modifier r27, androidx.compose.runtime.InterfaceC3048a r28, final int r29, final int r30) {
        /*
            Method dump skipped, instructions count: 426
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ei2.C24845m0.m73680v(oy.ue, java.lang.String, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final Unit m73681w(ShoppingProductCardSheetPriceAndButtonFooter shoppingProductCardSheetPriceAndButtonFooter, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73680v(shoppingProductCardSheetPriceAndButtonFooter, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m73682x(ShoppingProductCardSheetPriceAndButtonFooter shoppingProductCardSheetPriceAndButtonFooter, String str, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m73680v(shoppingProductCardSheetPriceAndButtonFooter, str, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m73683y(@NotNull final List<LodgingCard.Content> contents, final ProductCardSheetTabularContent productCardSheetTabularContent, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Object next;
        ProductCardSheetTabularContent.Footer footer;
        ShoppingProductCardSheetPriceAndButtonFooter shoppingProductCardSheetPriceAndButtonFooter;
        Intrinsics.checkNotNullParameter(contents, "contents");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1294329137);
        int iMo12223a = interfaceC3048aMo12172C.mo12223a();
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(contents) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(productCardSheetTabularContent) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1294329137, i15, -1, "com.eg.shareduicomponents.lodgingProductCard.summary.action.ShoppingScalingTabListContainer (ShoppingScalingTabListContainer.kt:64)");
            }
            interfaceC3048aMo12172C.mo12271u(943169863);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM7571f = C2043r1.m7571f(C3519q2.m15206a(Modifier.INSTANCE, "ShoppingScalingTabListContentsRoot"), 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(C18518c.f60317a.m48517z5(interfaceC3048aMo12172C, C18518c.f60318b)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            interfaceC3048aMo12172C.mo12271u(2120393649);
            ProductCardSheetTabularContent.CardSheetTabularBody cardSheetTabularBody = productCardSheetTabularContent != null ? productCardSheetTabularContent.getCardSheetTabularBody() : null;
            interfaceC3048aMo12172C.mo12271u(-1039975919);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: ei2.u
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C24845m0.m73634A(interfaceC53449i1, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m73642I(cardSheetTabularBody, (Function1) objMo12199O2, interfaceC3048aMo12172C, 48, 0);
            Iterator<T> it = contents.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it.next();
                    if (Intrinsics.m123810e(((LodgingCard.Content) next).getProductCardContent().getContentId(), m73684z(interfaceC53449i1))) {
                        break;
                    }
                }
            }
            LodgingCard.Content content = (LodgingCard.Content) (m73684z(interfaceC53449i1).length() > 0 ? next : null);
            if (content == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F != null) {
                    interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: ei2.d0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24845m0.m73635B(contents, productCardSheetTabularContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            ProductCardSheetTabListContent productCardSheetTabListContent = content.getProductCardContent().getContent().getProductCardSheetTabListContent();
            if (productCardSheetTabListContent == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F2 != null) {
                    interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: ei2.e0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24845m0.m73636C(contents, productCardSheetTabularContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m73640G(productCardSheetTabListContent, InterfaceC2039q.m7546b(c2044s, Modifier.INSTANCE, 1.0f, false, 2, null), interfaceC3048aMo12172C, 0, 0);
            if (productCardSheetTabularContent == null || (footer = productCardSheetTabularContent.getFooter()) == null || (shoppingProductCardSheetPriceAndButtonFooter = footer.getShoppingProductCardSheetPriceAndButtonFooter()) == null) {
                interfaceC3048aMo12172C.mo12237h(iMo12223a);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
                InterfaceC53450i2 interfaceC53450i2Mo12181F3 = interfaceC3048aMo12172C.mo12181F();
                if (interfaceC53450i2Mo12181F3 != null) {
                    interfaceC53450i2Mo12181F3.mo12535a(new Function2() { // from class: ei2.f0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return C24845m0.m73637D(contents, productCardSheetTabularContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                        }
                    });
                    return;
                }
                return;
            }
            m73680v(shoppingProductCardSheetPriceAndButtonFooter, m73684z(interfaceC53449i1), null, interfaceC3048aMo12172C, 0, 4);
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F4 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F4 != null) {
            interfaceC53450i2Mo12181F4.mo12535a(new Function2() { // from class: ei2.g0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C24845m0.m73638E(contents, productCardSheetTabularContent, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final String m73684z(InterfaceC53449i1<String> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }
}
