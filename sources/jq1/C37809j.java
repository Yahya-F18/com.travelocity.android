package jq1;

import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.AbstractC18438k;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import du3.C23268a;
import ik3.PagerState;
import java.util.List;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.SourceDebugExtension;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: EgdsCarouselWithCustomOverlay.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a¶\u0002\u0010#\u001a\u00020\u0010\"\b\b\u0000\u0010\u0001*\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2M\u0010\u0011\u001aI\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r\u0012\u0015\u0012\u0013\u0018\u00018\u0000¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000e\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u00100\n2\b\b\u0002\u0010\u0013\u001a\u00020\u00122\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0016\u001a\u00020\u00142X\u0010\u001c\u001aT\u0012\u0004\u0012\u00020\u0018\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u0019\u0012\u0015\u0012\u0013\u0018\u00010\u0006¢\u0006\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00100\u0017¢\u0006\u0002\b\u001b2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001f2\u0014\b\u0002\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100!H\u0007¢\u0006\u0004\b#\u0010$\u001a'\u0010(\u001a\u00020\u00102\u0006\u0010%\u001a\u00020\u00122\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)¨\u0006,²\u0006\u0010\u0010*\u001a\u0004\u0018\u00010\u00068\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010+\u001a\u00020\u00068\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "ItemType", "Landroidx/compose/ui/Modifier;", "modifier", "", "items", "", "launchAtIndex", "Lcom/expediagroup/egds/components/core/composables/k;", DialogElement.JSON_PROPERTY_ANIMATION, "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "item", "nextItem", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "itemContent", "Ljq1/k;", "imageSwipe", "", "hasNavButtons", "isCustomBoxScopeOverlayVisible", "Lkotlin/Function4;", "Landroidx/compose/foundation/layout/k;", "pageCount", "previous", "Lkotlin/ExtensionFunctionType;", "customBoxScopeOverlay", "Landroidx/compose/ui/c;", "customBoxScopeOverlayAlignment", "Lik3/f;", "pagerState", "Lkotlin/Function1;", "onPageChanged", "h", "(Landroidx/compose/ui/Modifier;Ljava/util/List;ILcom/expediagroup/egds/components/core/composables/k;Lkotlin/jvm/functions/Function5;Ljq1/k;ZZLkotlin/jvm/functions/Function6;Landroidx/compose/ui/c;Lik3/f;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;III)V", LayoutFlexElement.JSON_PROPERTY_DIRECTION, "Lxv3/o0;", "scope", "u", "(Ljq1/k;Lik3/f;Lxv3/o0;)V", "previousPage", "currentIndex", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jq1.j */
/* loaded from: classes18.dex */
public final class C37809j {

    /* compiled from: EgdsCarouselWithCustomOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.EgdsCarouselWithCustomOverlayKt$EgdsCarouselWithCustomOverlay$2$1$1", m123675f = "EgdsCarouselWithCustomOverlay.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: jq1.j$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145248d;

        /* renamed from: e */
        public final /* synthetic */ EnumC37810k f145249e;

        /* renamed from: f */
        public final /* synthetic */ PagerState f145250f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC84103o0 f145251g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC37810k enumC37810k, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f145249e = enumC37810k;
            this.f145250f = pagerState;
            this.f145251g = interfaceC84103o0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f145249e, this.f145250f, this.f145251g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f145248d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C37809j.m113216u(this.f145249e, this.f145250f, this.f145251g);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EgdsCarouselWithCustomOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jq1.j$b */
    public static final class b implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function5<ItemType, ItemType, Integer, InterfaceC3048a, Integer, Unit> f145252d;

        /* renamed from: e */
        public final /* synthetic */ List<ItemType> f145253e;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function5<? super ItemType, ? super ItemType, ? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function5, List<? extends ItemType> list) {
            this.f145252d = function5;
            this.f145253e = list;
        }

        /* renamed from: a */
        public final void m113217a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-199648657, i15, -1, "com.eg.shareduicomponents.common.composable.egds.carousel.EgdsCarouselWithCustomOverlay.<anonymous>.<anonymous> (EgdsCarouselWithCustomOverlay.kt:88)");
            }
            this.f145252d.invoke(this.f145253e.get(i14), CollectionsKt.m123365x0(this.f145253e, i14 + 1), Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 << 6) & 896));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m113217a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: EgdsCarouselWithCustomOverlay.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jq1.j$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f145254a;

        static {
            int[] iArr = new int[EnumC37810k.values().length];
            try {
                iArr[EnumC37810k.f145259d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC37810k.f145261f.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC37810k.f145260e.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[EnumC37810k.f145262g.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f145254a = iArr;
        }
    }

    /* compiled from: EgdsCarouselWithCustomOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.EgdsCarouselWithCustomOverlayKt$onCarouselNav$1", m123675f = "EgdsCarouselWithCustomOverlay.kt", m123676l = {146}, m123677m = "invokeSuspend")
    /* renamed from: jq1.j$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145255d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f145256e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(PagerState pagerState, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f145256e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f145256e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145255d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f145256e;
                int iM104309f = pagerState.m104309f() + 1;
                this.f145255d = 1;
                if (PagerState.m104306e(pagerState, iM104309f, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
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
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: EgdsCarouselWithCustomOverlay.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.common.composable.egds.carousel.EgdsCarouselWithCustomOverlayKt$onCarouselNav$2", m123675f = "EgdsCarouselWithCustomOverlay.kt", m123676l = {154}, m123677m = "invokeSuspend")
    /* renamed from: jq1.j$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f145257d;

        /* renamed from: e */
        public final /* synthetic */ PagerState f145258e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(PagerState pagerState, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f145258e = pagerState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f145258e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f145257d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                PagerState pagerState = this.f145258e;
                int iM104309f = pagerState.m104309f() - 1;
                this.f145257d = 1;
                if (PagerState.m104306e(pagerState, iM104309f, 0.0f, this, 2, null) == objM68194g) {
                    return objM68194g;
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
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0158  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01dc  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01df  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01e2  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x01f9  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0204  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x020a  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x0216  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x0263  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:193:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:196:0x0317  */
    /* JADX WARN: Removed duplicated region for block: B:199:0x0323  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0327  */
    /* JADX WARN: Removed duplicated region for block: B:205:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0378  */
    /* JADX WARN: Removed duplicated region for block: B:211:0x039a  */
    /* JADX WARN: Removed duplicated region for block: B:212:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:219:0x03b0  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03b8  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03c5  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x03cb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x03ff  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0401  */
    /* JADX WARN: Removed duplicated region for block: B:236:0x0418  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x045a  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x05ba  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x05c9  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x05e2  */
    /* JADX WARN: Removed duplicated region for block: B:285:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0122  */
    @kotlin.Deprecated
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <ItemType> void m113203h(androidx.compose.p019ui.Modifier r43, @org.jetbrains.annotations.NotNull final java.util.List<? extends ItemType> r44, int r45, com.expediagroup.egds.components.core.composables.AbstractC18438k r46, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function5<? super ItemType, ? super ItemType, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, jq1.EnumC37810k r48, boolean r49, boolean r50, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function6<? super androidx.compose.foundation.layout.InterfaceC2021k, ? super java.lang.Integer, ? super java.lang.Integer, ? super java.lang.Integer, ? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r51, androidx.compose.p019ui.InterfaceC3070c r52, ik3.PagerState r53, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r54, androidx.compose.runtime.InterfaceC3048a r55, final int r56, final int r57, final int r58) {
        /*
            Method dump skipped, instructions count: 1528
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: jq1.C37809j.m113203h(androidx.compose.ui.Modifier, java.util.List, int, com.expediagroup.egds.components.core.composables.k, kotlin.jvm.functions.Function5, jq1.k, boolean, boolean, kotlin.jvm.functions.Function6, androidx.compose.ui.c, ik3.f, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m113204i(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m113205j(Function1 function1, InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, int i14) {
        function1.invoke(Integer.valueOf(i14));
        if (m113213r(interfaceC53449i1) != i14) {
            m113211p(interfaceC53449i12, Integer.valueOf(m113213r(interfaceC53449i1)));
        }
        m113214s(interfaceC53449i1, i14);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m113206k(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        m113216u(EnumC37810k.f145262g, pagerState, interfaceC84103o0);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m113207l(PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        m113216u(EnumC37810k.f145261f, pagerState, interfaceC84103o0);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m113208m(Modifier modifier, List list, int i14, AbstractC18438k abstractC18438k, Function5 function5, EnumC37810k enumC37810k, boolean z14, boolean z15, Function6 function6, InterfaceC3070c interfaceC3070c, PagerState pagerState, Function1 function1, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m113203h(modifier, list, i14, abstractC18438k, function5, enumC37810k, z14, z15, function6, interfaceC3070c, pagerState, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final InterfaceC53449i1 m113209n() {
        return C53513x2.m167685f(null, null, 2, null);
    }

    /* renamed from: o */
    public static final Integer m113210o(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: p */
    public static final void m113211p(InterfaceC53449i1<Integer> interfaceC53449i1, Integer num) {
        interfaceC53449i1.setValue(num);
    }

    /* renamed from: q */
    public static final InterfaceC53449i1 m113212q(int i14) {
        return C53513x2.m167685f(Integer.valueOf(i14), null, 2, null);
    }

    /* renamed from: r */
    public static final int m113213r(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: s */
    public static final void m113214s(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: u */
    public static final void m113216u(EnumC37810k enumC37810k, PagerState pagerState, InterfaceC84103o0 interfaceC84103o0) {
        int i14 = c.f145254a[enumC37810k.ordinal()];
        if (i14 == 1 || i14 == 2) {
            if (pagerState.m104309f() < pagerState.m104316m() - 1) {
                C84086k.m264625d(interfaceC84103o0, null, null, new d(pagerState, null), 3, null);
            }
        } else if ((i14 == 3 || i14 == 4) && pagerState.m104309f() > 0) {
            C84086k.m264625d(interfaceC84103o0, null, null, new e(pagerState, null), 3, null);
        }
    }
}
