package c92;

import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.C5608k;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import du3.C23268a;
import ge.EgdsExpando;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import l92.EnumC43320k;
import nc3.EGDSExpandoListItem;
import nu.InsurtechClickstreamAnalyticsData;
import nu.InsurtechNudgeAcceptanceView;
import org.jetbrains.annotations.NotNull;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechBenefitSection;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechDialog;
import p390ku.InsurtechModuleHeading;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p92.C59779a;
import p92.C59781c;
import t21.InsuranceLinkSelected;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import y82.C85068u;

/* compiled from: InsurtechNudgeAcceptanceView.kt */
@Metadata(m122959d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ai\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0001\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0004\b\u000e\u0010\u000f\u001a'\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u00002\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u008f\u0001\u0010\"\u001a\b\u0012\u0004\u0012\u00020!0\u001c2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u0006\u0010 \u001a\u00020\u001fH\u0003¢\u0006\u0004\b\"\u0010#\u001aE\u0010&\u001a\u00020\f2\u0006\u0010%\u001a\u00020$2\b\u0010\u0016\u001a\u0004\u0018\u00010\u00152\u001a\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\t2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b&\u0010'\u001a'\u0010+\u001a\u00020\f2\u0006\u0010(\u001a\u00020\b2\u0006\u0010*\u001a\u00020)2\u0006\u0010 \u001a\u00020\u001fH\u0002¢\u0006\u0004\b+\u0010,\u001am\u0010-\u001a\u00020\f2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u001c2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007j\n\u0012\u0004\u0012\u00020\b\u0018\u0001`\tH\u0003¢\u0006\u0004\b-\u0010.\u001a3\u00101\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\u0010\u0004\u001a\u0004\u0018\u00010\u00022\u0006\u00100\u001a\u00020/2\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b1\u00102¨\u00065²\u0006\u000e\u00103\u001a\u00020$8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u00104\u001a\u00020$8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lnu/b1;", "insurtechNudgeAcceptanceView", "Lku/h1;", "insuretchDialog", "bottomSheetDialog", "Lp92/c;", "insurtechUpdateProductSelectionViewModel", "Ljava/util/ArrayList;", "Lnu/r;", "Lkotlin/collections/ArrayList;", "clickStream", "Lkotlin/Function0;", "", "onChange", "w", "(Lnu/b1;Lku/h1;Lku/h1;Lp92/c;Ljava/util/ArrayList;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "data", "s", "(Lnu/b1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Lku/x3;", "insurtechModuleHeading", "Lge/y2;", "expandoData", "Lku/u0;", "insurtechBenefitSection", "bootomSheetDialog", "Lcq1/j;", "bottomSheetHelper", "", "Lnu/b1$f;", "footer", "Ltz2/v;", "tracking", "Lnc3/a;", "i", "(Lku/x3;Lge/y2;Lku/u0;Lku/h1;Lku/h1;Lcq1/j;Ljava/util/List;Lp92/c;Ljava/util/ArrayList;Ltz2/v;Landroidx/compose/runtime/a;II)Ljava/util/List;", "", "it", "D", "(ZLge/y2;Ljava/util/ArrayList;Ltz2/v;)V", "item", "", UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "E", "(Lnu/r;Ljava/lang/String;Ltz2/v;)V", "m", "(Lku/u0;Ljava/util/List;Lku/h1;Lku/h1;Lcq1/j;Lp92/c;Ljava/util/ArrayList;Landroidx/compose/runtime/a;II)V", "Lp92/a;", "viewmodel", "o", "(Lp92/c;Lku/h1;Lp92/a;Lcq1/j;Landroidx/compose/runtime/a;I)V", "isExpanded", "isRemove", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c92.u1 */
/* loaded from: classes19.dex */
public final class C7751u1 {

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.u1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechModuleHeading f39801d;

        public a(InsurtechModuleHeading insurtechModuleHeading) {
            this.f39801d = insurtechModuleHeading;
        }

        /* renamed from: a */
        public final void m32132a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1786218137, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.EgdsExpandoListAttributesList.<anonymous> (InsurtechNudgeAcceptanceView.kt:156)");
            }
            InsurtechModuleHeading insurtechModuleHeading = this.f39801d;
            if (insurtechModuleHeading != null) {
                C7696j1.m31899b(insurtechModuleHeading, null, interfaceC3048a, 0, 2);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m32132a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: c92.u1$b */
    public static final class b implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InsurtechBenefitSection f39802d;

        /* renamed from: e */
        public final /* synthetic */ List<InsurtechNudgeAcceptanceView.Footer> f39803e;

        /* renamed from: f */
        public final /* synthetic */ InsurtechDialog f39804f;

        /* renamed from: g */
        public final /* synthetic */ InsurtechDialog f39805g;

        /* renamed from: h */
        public final /* synthetic */ C20475j f39806h;

        /* renamed from: i */
        public final /* synthetic */ C59781c f39807i;

        /* renamed from: j */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f39808j;

        public b(InsurtechBenefitSection insurtechBenefitSection, List<InsurtechNudgeAcceptanceView.Footer> list, InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, C20475j c20475j, C59781c c59781c, ArrayList<InsurtechClickstreamAnalyticsData> arrayList) {
            this.f39802d = insurtechBenefitSection;
            this.f39803e = list;
            this.f39804f = insurtechDialog;
            this.f39805g = insurtechDialog2;
            this.f39806h = c20475j;
            this.f39807i = c59781c;
            this.f39808j = arrayList;
        }

        /* renamed from: a */
        public final void m32133a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-691391704, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.EgdsExpandoListAttributesList.<anonymous> (InsurtechNudgeAcceptanceView.kt:163)");
            }
            C7751u1.m32118m(this.f39802d, this.f39803e, this.f39804f, this.f39805g, this.f39806h, this.f39807i, this.f39808j, interfaceC3048a, C20475j.f70343e << 12, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m32133a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechNudgeAcceptanceViewKt$HandleRemoveCallback$1$1", m123675f = "InsurtechNudgeAcceptanceView.kt", m123676l = {287}, m123677m = "invokeSuspend")
    /* renamed from: c92.u1$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f39809d;

        /* renamed from: e */
        public final /* synthetic */ C59781c f39810e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f39811f;

        /* compiled from: InsurtechNudgeAcceptanceView.kt */
        @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ll92/k;", "click", "", "<anonymous>", "(Ll92/k;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
        @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechNudgeAcceptanceViewKt$HandleRemoveCallback$1$1$1$1", m123675f = "InsurtechNudgeAcceptanceView.kt", m123676l = {}, m123677m = "invokeSuspend")
        /* renamed from: c92.u1$c$a */
        public static final class a extends SuspendLambda implements Function2<EnumC43320k, Continuation<? super Unit>, Object> {

            /* renamed from: d */
            public int f39812d;

            /* renamed from: e */
            public /* synthetic */ Object f39813e;

            /* renamed from: f */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f39814f;

            /* compiled from: InsurtechNudgeAcceptanceView.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: c92.u1$c$a$a, reason: collision with other inner class name */
            public /* synthetic */ class C89352a {

                /* renamed from: a */
                public static final /* synthetic */ int[] f39815a;

                static {
                    int[] iArr = new int[EnumC43320k.values().length];
                    try {
                        iArr[EnumC43320k.f173198d.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[EnumC43320k.f173199e.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    try {
                        iArr[EnumC43320k.f173200f.ordinal()] = 3;
                    } catch (NoSuchFieldError unused3) {
                    }
                    f39815a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super a> continuation) {
                super(2, continuation);
                this.f39814f = interfaceC53449i1;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                a aVar = new a(this.f39814f, continuation);
                aVar.f39813e = obj;
                return aVar;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                C23268a.m68194g();
                if (this.f39812d != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
                EnumC43320k enumC43320k = (EnumC43320k) this.f39813e;
                InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f39814f;
                int i14 = C89352a.f39815a[enumC43320k.ordinal()];
                boolean z14 = true;
                if (i14 != 1) {
                    if (i14 != 2 && i14 != 3) {
                        throw new NoWhenBranchMatchedException();
                    }
                    z14 = false;
                }
                C7751u1.m32122q(interfaceC53449i1, z14);
                return Unit.f159932a;
            }

            @Override // kotlin.jvm.functions.Function2
            /* renamed from: m, reason: merged with bridge method [inline-methods] */
            public final Object invoke(EnumC43320k enumC43320k, Continuation<? super Unit> continuation) {
                return ((a) create(enumC43320k, continuation)).invokeSuspend(Unit.f159932a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C59781c c59781c, InterfaceC53449i1<Boolean> interfaceC53449i1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f39810e = c59781c;
            this.f39811f = interfaceC53449i1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f39810e, this.f39811f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f39809d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C59781c c59781c = this.f39810e;
                if (c59781c != null) {
                    InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f39811f;
                    InterfaceC5625s0<EnumC43320k> interfaceC5625s0M186907y3 = c59781c.m186907y3();
                    a aVar = new a(interfaceC53449i1, null);
                    this.f39809d = 1;
                    if (C5608k.m25696k(interfaceC5625s0M186907y3, aVar, this) == objM68194g) {
                        return objM68194g;
                    }
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InsurtechNudgeAcceptanceView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c92.u1$d */
    public static final class d implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C59781c f39816d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechDialog f39817e;

        /* renamed from: f */
        public final /* synthetic */ C59779a f39818f;

        /* renamed from: g */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f39819g;

        /* renamed from: h */
        public final /* synthetic */ InsurtechNudgeAcceptanceView f39820h;

        /* renamed from: i */
        public final /* synthetic */ boolean f39821i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f39822j;

        /* renamed from: k */
        public final /* synthetic */ ArrayList<InsurtechClickstreamAnalyticsData> f39823k;

        /* renamed from: l */
        public final /* synthetic */ InsurtechDialog f39824l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC74590v f39825m;

        public d(C59781c c59781c, InsurtechDialog insurtechDialog, C59779a c59779a, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView, boolean z14, Function0<Unit> function0, ArrayList<InsurtechClickstreamAnalyticsData> arrayList2, InsurtechDialog insurtechDialog2, InterfaceC74590v interfaceC74590v) {
            this.f39816d = c59781c;
            this.f39817e = insurtechDialog;
            this.f39818f = c59779a;
            this.f39819g = arrayList;
            this.f39820h = insurtechNudgeAcceptanceView;
            this.f39821i = z14;
            this.f39822j = function0;
            this.f39823k = arrayList2;
            this.f39824l = insurtechDialog2;
            this.f39825m = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m32135a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            List<InsurtechNudgeAcceptanceView.EgClickStreamAnalytic> listM174886d;
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-218670275, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechNudgeAcceptanceView.<anonymous> (InsurtechNudgeAcceptanceView.kt:65)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "Checkout nudge yes view"), 0.0f, 1, null), 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 1, null);
            C59781c c59781c = this.f39816d;
            InsurtechDialog insurtechDialog = this.f39817e;
            C59779a c59779a = this.f39818f;
            ArrayList<InsurtechClickstreamAnalyticsData> arrayList = this.f39819g;
            InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView = this.f39820h;
            boolean z14 = this.f39821i;
            Function0<Unit> function0 = this.f39822j;
            InsurtechDialog insurtechDialog2 = this.f39824l;
            InterfaceC74590v interfaceC74590v = this.f39825m;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7350m);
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
            interfaceC3048a.mo12271u(13028549);
            C20475j c20475j = new C20475j();
            int i15 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048a, i15);
            interfaceC3048a.mo12262r();
            C7751u1.m32120o(c59781c, insurtechDialog, c59779a, c20475j, interfaceC3048a, i15 << 9);
            if (arrayList.isEmpty() && (listM174886d = insurtechNudgeAcceptanceView.m174886d()) != null) {
                Iterator<T> it4 = listM174886d.iterator();
                while (it4.hasNext()) {
                    arrayList.add(((InsurtechNudgeAcceptanceView.EgClickStreamAnalytic) it4.next()).getInsurtechClickstreamAnalyticsData());
                }
            }
            if (z14) {
                interfaceC3048a.mo12271u(404637205);
                C7751u1.m32124s(insurtechNudgeAcceptanceView, function0, interfaceC3048a, 0, 0);
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(13058462);
                InsurtechNudgeAcceptanceView.Heading heading = insurtechNudgeAcceptanceView.getHeading();
                InsurtechModuleHeading insurtechModuleHeading = heading != null ? heading.getInsurtechModuleHeading() : null;
                InsurtechNudgeAcceptanceView.Expando expando = insurtechNudgeAcceptanceView.getExpando();
                EgdsExpando egdsExpando = expando != null ? expando.getEgdsExpando() : null;
                InsurtechNudgeAcceptanceView.Benefits benefits = insurtechNudgeAcceptanceView.getBenefits();
                C18460t.m46397a(C7751u1.m32114i(insurtechModuleHeading, egdsExpando, benefits != null ? benefits.getInsurtechBenefitSection() : null, insurtechDialog2, insurtechDialog, c20475j, insurtechNudgeAcceptanceView.m174888f(), c59781c, arrayList, interfaceC74590v, interfaceC3048a, C20475j.f70343e << 15, 0), C1998d1.m7350m(C3519q2.m15206a(Modifier.INSTANCE, "Checkout Expando"), C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), false, false, false, interfaceC3048a, 3456, 16);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m32135a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: D */
    public static final void m32104D(boolean z14, EgdsExpando egdsExpando, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, InterfaceC74590v interfaceC74590v) {
        if (z14) {
            if (egdsExpando == null || arrayList == null) {
                return;
            }
            Iterator<T> it = arrayList.iterator();
            while (it.hasNext()) {
                m32105E((InsurtechClickstreamAnalyticsData) it.next(), "EXPAND_EVENT", interfaceC74590v);
            }
            return;
        }
        if (egdsExpando == null || arrayList == null) {
            return;
        }
        Iterator<T> it4 = arrayList.iterator();
        while (it4.hasNext()) {
            m32105E((InsurtechClickstreamAnalyticsData) it4.next(), "COLLAPSE_EVENT", interfaceC74590v);
        }
    }

    /* renamed from: E */
    public static final void m32105E(InsurtechClickstreamAnalyticsData insurtechClickstreamAnalyticsData, String str, InterfaceC74590v interfaceC74590v) {
        if (Intrinsics.m123810e(insurtechClickstreamAnalyticsData.getReferenceId(), str)) {
            Pair<InsuranceLinkSelected, String> pairM136617a = C43319j.m136617a(insurtechClickstreamAnalyticsData, "Booking Form");
            InsuranceLinkSelected insuranceLinkSelectedM122967a = pairM136617a.m122967a();
            String strM122968b = pairM136617a.m122968b();
            if (insuranceLinkSelectedM122967a == null || strM122968b == null) {
                return;
            }
            interfaceC74590v.track(insuranceLinkSelectedM122967a, strM122968b);
        }
    }

    /* renamed from: i */
    public static final List<EGDSExpandoListItem> m32114i(InsurtechModuleHeading insurtechModuleHeading, final EgdsExpando egdsExpando, InsurtechBenefitSection insurtechBenefitSection, InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, C20475j c20475j, List<InsurtechNudgeAcceptanceView.Footer> list, C59781c c59781c, ArrayList<InsurtechClickstreamAnalyticsData> arrayList, final InterfaceC74590v interfaceC74590v, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        interfaceC3048a.mo12271u(1395027467);
        final ArrayList<InsurtechClickstreamAnalyticsData> arrayList2 = (i15 & 256) != 0 ? null : arrayList;
        if (C3049b.m12463J()) {
            C3049b.m12472S(1395027467, i14, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.EgdsExpandoListAttributesList (InsurtechNudgeAcceptanceView.kt:149)");
        }
        boolean expanded = egdsExpando != null ? egdsExpando.getExpanded() : false;
        interfaceC3048a.mo12271u(-17195326);
        Object objMo12199O = interfaceC3048a.mo12199O();
        InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
        if (objMo12199O == companion.m12453a()) {
            objMo12199O = C53513x2.m167685f(Boolean.valueOf(expanded), null, 2, null);
            interfaceC3048a.mo12187I(objMo12199O);
        }
        final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
        interfaceC3048a.mo12262r();
        boolean zM32115j = m32115j(interfaceC53449i1);
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(-1786218137, true, new a(insurtechModuleHeading), interfaceC3048a, 54);
        InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(-691391704, true, new b(insurtechBenefitSection, list, insurtechDialog, insurtechDialog2, c20475j, c59781c, arrayList2), interfaceC3048a, 54);
        interfaceC3048a.mo12271u(-17168498);
        boolean zMo12203Q = interfaceC3048a.mo12203Q(egdsExpando) | interfaceC3048a.mo12203Q(arrayList2) | interfaceC3048a.mo12203Q(interfaceC74590v);
        Object objMo12199O2 = interfaceC3048a.mo12199O();
        if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
            objMo12199O2 = new Function1() { // from class: c92.o1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C7751u1.m32117l(egdsExpando, arrayList2, interfaceC74590v, interfaceC53449i1, ((Boolean) obj).booleanValue());
                }
            };
            interfaceC3048a.mo12187I(objMo12199O2);
        }
        interfaceC3048a.mo12262r();
        List<EGDSExpandoListItem> listM123518e = C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM32115j, (Function1) objMo12199O2));
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return listM123518e;
    }

    /* renamed from: j */
    public static final boolean m32115j(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: k */
    public static final void m32116k(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: l */
    public static final Unit m32117l(EgdsExpando egdsExpando, ArrayList arrayList, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        m32116k(interfaceC53449i1, z14);
        m32104D(z14, egdsExpando, arrayList, interfaceC74590v);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01f5  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0136  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32118m(final p390ku.InsurtechBenefitSection r31, final java.util.List<nu.InsurtechNudgeAcceptanceView.Footer> r32, final p390ku.InsurtechDialog r33, final p390ku.InsurtechDialog r34, final kotlin.C20475j r35, final p92.C59781c r36, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r37, androidx.compose.runtime.InterfaceC3048a r38, final int r39, final int r40) {
        /*
            Method dump skipped, instructions count: 675
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7751u1.m32118m(ku.u0, java.util.List, ku.h1, ku.h1, cq1.j, p92.c, java.util.ArrayList, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m32119n(InsurtechBenefitSection insurtechBenefitSection, List list, InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, C20475j c20475j, C59781c c59781c, ArrayList arrayList, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32118m(insurtechBenefitSection, list, insurtechDialog, insurtechDialog2, c20475j, c59781c, arrayList, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m32120o(C59781c c59781c, InsurtechDialog insurtechDialog, @NotNull final C59779a viewmodel, @NotNull C20475j bottomSheetHelper, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InsurtechDialog insurtechDialog2;
        final C20475j c20475j;
        final C59781c c59781c2;
        InterfaceC5597e0<EnumC43320k> interfaceC5597e0M186908z3;
        Intrinsics.checkNotNullParameter(viewmodel, "viewmodel");
        Intrinsics.checkNotNullParameter(bottomSheetHelper, "bottomSheetHelper");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1860426237);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(c59781c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(insurtechDialog) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(viewmodel) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetHelper) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            insurtechDialog2 = insurtechDialog;
            c20475j = bottomSheetHelper;
            c59781c2 = c59781c;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1860426237, i15, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.HandleRemoveCallback (InsurtechNudgeAcceptanceView.kt:282)");
            }
            interfaceC3048aMo12172C.mo12271u(409873202);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(409875848);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(c59781c);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new c(c59781c, interfaceC53449i1, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
            if (m32121p(interfaceC53449i1)) {
                viewmodel.m186884q3();
                insurtechDialog2 = insurtechDialog;
                C7683g3.m31887b(bottomSheetHelper, insurtechDialog2, c59781c, interfaceC3048aMo12172C, C20475j.f70343e | ((i15 >> 9) & 14) | (i15 & 112), 0);
                c20475j = bottomSheetHelper;
                c59781c2 = c59781c;
                m32122q(interfaceC53449i1, false);
                if (c59781c2 != null && (interfaceC5597e0M186908z3 = c59781c2.m186908z3()) != null) {
                    interfaceC5597e0M186908z3.mo25601h(EnumC43320k.f173200f);
                }
            } else {
                insurtechDialog2 = insurtechDialog;
                c20475j = bottomSheetHelper;
                c59781c2 = c59781c;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InsurtechDialog insurtechDialog3 = insurtechDialog2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.p1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7751u1.m32123r(c59781c2, insurtechDialog3, viewmodel, c20475j, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final boolean m32121p(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: q */
    public static final void m32122q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final Unit m32123r(C59781c c59781c, InsurtechDialog insurtechDialog, C59779a c59779a, C20475j c20475j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m32120o(c59781c, insurtechDialog, c59779a, c20475j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m32124s(final InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1058271622);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(insurtechNudgeAcceptanceView) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1075931573);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: c92.q1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C7751u1.m32126u();
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function0 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1058271622, i16, -1, "com.eg.shareduicomponents.insurtech.checkout.ui.InsurtechBigBatchAcceptanceNudge (InsurtechNudgeAcceptanceView.kt:117)");
            }
            InsurtechNudgeAcceptanceView.Heading heading = insurtechNudgeAcceptanceView.getHeading();
            InsurtechModuleHeading insurtechModuleHeading = heading != null ? heading.getInsurtechModuleHeading() : null;
            interfaceC3048aMo12172C.mo12271u(-1075929738);
            if (insurtechModuleHeading != null) {
                C7706l1.m31923b(insurtechModuleHeading, C1998d1.m7350m(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), C18518c.f60317a.m48144E5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), null, interfaceC3048aMo12172C, 0, 4);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            C2049t1.m7612a(C2043r1.m7574i(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18)), interfaceC3048aMo12172C, 0);
            InsurtechNudgeAcceptanceView.Action action = insurtechNudgeAcceptanceView.getAction();
            InsurtechButtonFragment insurtechButtonFragment = action != null ? action.getInsurtechButtonFragment() : null;
            if (insurtechButtonFragment != null) {
                Modifier modifierM7350m = C1998d1.m7350m(companion, c18518c.m48112A5(interfaceC3048aMo12172C, i18), 0.0f, 2, null);
                interfaceC3048aMo12172C.mo12271u(236740937);
                boolean z14 = (i16 & 112) == 32;
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: c92.r1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C7751u1.m32127v(function0, (InsurtechActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85068u.m267484g(insurtechButtonFragment, modifierM7350m, false, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 12);
                interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: c92.s1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C7751u1.m32125t(insurtechNudgeAcceptanceView, function0, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m32125t(InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32124s(insurtechNudgeAcceptanceView, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m32126u() {
        return Unit.f159932a;
    }

    /* renamed from: v */
    public static final Unit m32127v(Function0 function0, InsurtechActionFragment it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function0.invoke();
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0124  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m32128w(@org.jetbrains.annotations.NotNull final nu.InsurtechNudgeAcceptanceView r27, p390ku.InsurtechDialog r28, p390ku.InsurtechDialog r29, p92.C59781c r30, java.util.ArrayList<nu.InsurtechClickstreamAnalyticsData> r31, kotlin.jvm.functions.Function0<kotlin.Unit> r32, androidx.compose.runtime.InterfaceC3048a r33, final int r34, final int r35) {
        /*
            Method dump skipped, instructions count: 406
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: c92.C7751u1.m32128w(nu.b1, ku.h1, ku.h1, p92.c, java.util.ArrayList, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: x */
    public static final Unit m32129x() {
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m32130y(InsurtechNudgeAcceptanceView insurtechNudgeAcceptanceView, InsurtechDialog insurtechDialog, InsurtechDialog insurtechDialog2, C59781c c59781c, ArrayList arrayList, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m32128w(insurtechNudgeAcceptanceView, insurtechDialog, insurtechDialog2, c59781c, arrayList, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
