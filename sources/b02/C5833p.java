package b02;

import a02.C0047d;
import a02.C0052f0;
import android.content.res.Configuration;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.data.SuggestionResultType;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.CarouselElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53498u;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import na3.AbstractC53901a;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionHeroTile;
import p189du.CollectionTileContent;
import p189du.TermsAndConditionsDialog;
import p396l2.C42759h;
import p658v0.C76975c;
import p760y0.SnapshotStateMap;
import v02.C76988e;
import vz1.C78616c;
import w02.C78659d;
import xv3.C84086k;
import xv3.InterfaceC84103o0;

/* compiled from: DiscoveryCollectionTabCarouselContainer.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001aé\u0003\u0010\u001d\u001a\u00020\r\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u000426\u0010\u000e\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r0\b2B\u0010\u0010\u001a>\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00020\u00040\b28\u0010\u0012\u001a4\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0003\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00110\b2>\u0010\u0014\u001a:\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u00130\b2\u0006\u0010\u0016\u001a\u00020\u00152f\u0010\u001b\u001ab\u0012\u0013\u0012\u00118\u0002¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0019\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00020\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\r0\u00172<\u0010\u001c\u001a8\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u0005\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\r0\bH\u0007¢\u0006\u0004\b\u001d\u0010\u001e\u001a9\u0010$\u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00132\b\u0010 \u001a\u0004\u0018\u00010\u00112\u0006\u0010\"\u001a\u00020!2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0#H\u0003¢\u0006\u0004\b$\u0010%\u001a/\u0010(\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\b\u0010\u001f\u001a\u0004\u0018\u00010\u00132\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\r0#H\u0003¢\u0006\u0004\b(\u0010)\u001a!\u0010*\u001a\u00020\r2\u0006\u0010'\u001a\u00020&2\b\u0010 \u001a\u0004\u0018\u00010\u0011H\u0003¢\u0006\u0004\b*\u0010+\u001aZ\u00106\u001a\u00020\r2\u0006\u0010,\u001a\u00020\u000b2\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012!\u0010\u001b\u001a\u001d\u0012\u0013\u0012\u00110\u000b¢\u0006\f\b\t\u0012\b\b\n\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\r032\u0006\u00105\u001a\u000204H\u0003¢\u0006\u0004\b6\u00107¨\u00069²\u0006\u000e\u00108\u001a\u00020\u000b8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Data", "TabInfo", "Item", "data", "", "contentHolders", "Ldu/x0;", "tabs", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "onSelectedTab", "tabIndex", "getCarouselItems", "Ldu/b;", "getTermsAndConditionsDialog", "Ldu/c$a;", "getCtaButton", "Lb02/g;", "uiConfiguration", "Lkotlin/Function4;", "item", "carouselIndex", "carouselItems", "getCarouselContent", "onCTAButtonClick", "n", "(Ljava/lang/Object;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lb02/g;Lkotlin/jvm/functions/Function6;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "ctaButton", "termsAndConditionsDialog", "Ll2/h;", CarouselElement.JSON_PROPERTY_HORIZONTAL_PADDING, "Lkotlin/Function0;", "h", "(Ldu/c$a;Ldu/b;FLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "j", "(Landroidx/compose/ui/Modifier;Ldu/c$a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "t", "(Landroidx/compose/ui/Modifier;Ldu/b;Landroidx/compose/runtime/a;I)V", "itemCount", "", "useLazyCarousel", "Landroidx/compose/foundation/lazy/LazyListState;", "lazyListState", "Landroidx/compose/foundation/ScrollState;", "scrollState", "Lkotlin/Function1;", "Lna3/a;", "innerPaddingStyle", "l", "(IZLandroidx/compose/foundation/lazy/LazyListState;Landroidx/compose/foundation/ScrollState;Lkotlin/jvm/functions/Function3;Lna3/a;Landroidx/compose/runtime/a;I)V", "selectedTabIndex", "discovery_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: b02.p */
/* loaded from: classes19.dex */
public final class C5833p {

    /* compiled from: DiscoveryCollectionTabCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.p$a */
    public static final class a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f30846d;

        /* JADX WARN: Multi-variable type inference failed */
        public a(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f30846d = function3;
        }

        /* renamed from: a */
        public final void m26363a(InterfaceC2021k CollectionCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(CollectionCarousel, "$this$CollectionCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1834599142, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.Carousel.<anonymous> (DiscoveryCollectionTabCarouselContainer.kt:206)");
            }
            this.f30846d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m26363a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCollectionTabCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.p$b */
    public static final class b implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function3<Integer, InterfaceC3048a, Integer, Unit> f30847d;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3) {
            this.f30847d = function3;
        }

        /* renamed from: a */
        public final void m26364a(InterfaceC2021k DynamicHeightCollectionCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(DynamicHeightCollectionCarousel, "$this$DynamicHeightCollectionCarousel");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1273403314, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.Carousel.<anonymous> (DiscoveryCollectionTabCarouselContainer.kt:216)");
            }
            this.f30847d.invoke(Integer.valueOf(i14), interfaceC3048a, Integer.valueOf((i15 >> 3) & 14));
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m26364a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DiscoveryCollectionTabCarouselContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.DiscoveryCollectionTabCarouselContainerKt$DiscoveryCollectionTabCarouselContainer$1$1$1$1", m123675f = "DiscoveryCollectionTabCarouselContainer.kt", m123676l = {88, SuggestionResultType.FLIGHT}, m123677m = "invokeSuspend")
    /* renamed from: b02.p$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f30848d;

        /* renamed from: e */
        public final /* synthetic */ CollectionTabCarouselUIConfiguration f30849e;

        /* renamed from: f */
        public final /* synthetic */ SnapshotStateMap<Integer, LazyScrollState> f30850f;

        /* renamed from: g */
        public final /* synthetic */ LazyListState f30851g;

        /* renamed from: h */
        public final /* synthetic */ int f30852h;

        /* renamed from: i */
        public final /* synthetic */ SnapshotStateMap<Integer, Integer> f30853i;

        /* renamed from: j */
        public final /* synthetic */ ScrollState f30854j;

        /* renamed from: k */
        public final /* synthetic */ Function2<Data, Integer, Unit> f30855k;

        /* renamed from: l */
        public final /* synthetic */ Data f30856l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC53434f1 f30857m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public c(CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, SnapshotStateMap<Integer, LazyScrollState> snapshotStateMap, LazyListState lazyListState, int i14, SnapshotStateMap<Integer, Integer> snapshotStateMap2, ScrollState scrollState, Function2<? super Data, ? super Integer, Unit> function2, Data data, InterfaceC53434f1 interfaceC53434f1, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f30849e = collectionTabCarouselUIConfiguration;
            this.f30850f = snapshotStateMap;
            this.f30851g = lazyListState;
            this.f30852h = i14;
            this.f30853i = snapshotStateMap2;
            this.f30854j = scrollState;
            this.f30855k = function2;
            this.f30856l = data;
            this.f30857m = interfaceC53434f1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f30849e, this.f30850f, this.f30851g, this.f30852h, this.f30853i, this.f30854j, this.f30855k, this.f30856l, this.f30857m, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:19:0x0076, code lost:
        
            if (r2.m7701G(r4, r1, r7) == r0) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00b8, code lost:
        
            if (r3.m6679k(r1, r7) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r7.f30848d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1f
                if (r1 == r3) goto L1b
                if (r1 != r2) goto L13
                kotlin.ResultKt.m122984b(r8)
                goto Lbb
            L13:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r8)
                throw r7
            L1b:
                kotlin.ResultKt.m122984b(r8)
                goto L79
            L1f:
                kotlin.ResultKt.m122984b(r8)
                b02.g r8 = r7.f30849e
                boolean r8 = r8.getUseLazyCarousel()
                r1 = 0
                if (r8 == 0) goto L7c
                y0.x<java.lang.Integer, b02.q> r8 = r7.f30850f
                n0.f1 r2 = r7.f30857m
                int r2 = b02.C5833p.m26361v(r2)
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r2)
                b02.q r4 = new b02.q
                androidx.compose.foundation.lazy.LazyListState r5 = r7.f30851g
                int r5 = r5.m7712n()
                androidx.compose.foundation.lazy.LazyListState r6 = r7.f30851g
                int r6 = r6.m7713o()
                r4.<init>(r5, r6)
                r8.put(r2, r4)
                n0.f1 r8 = r7.f30857m
                int r2 = r7.f30852h
                b02.C5833p.m26362w(r8, r2)
                y0.x<java.lang.Integer, b02.q> r8 = r7.f30850f
                int r2 = r7.f30852h
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r2)
                java.lang.Object r8 = r8.get(r2)
                b02.q r8 = (b02.LazyScrollState) r8
                androidx.compose.foundation.lazy.LazyListState r2 = r7.f30851g
                if (r8 == 0) goto L69
                int r4 = r8.getFirstVisibleItemIndex()
                goto L6a
            L69:
                r4 = r1
            L6a:
                if (r8 == 0) goto L70
                int r1 = r8.getFirstVisibleItemScrollOffset()
            L70:
                r7.f30848d = r3
                java.lang.Object r8 = r2.m7701G(r4, r1, r7)
                if (r8 != r0) goto L79
                goto Lba
            L79:
                kotlin.Unit r8 = kotlin.Unit.f159932a
                goto Lbb
            L7c:
                y0.x<java.lang.Integer, java.lang.Integer> r8 = r7.f30853i
                n0.f1 r3 = r7.f30857m
                int r3 = b02.C5833p.m26361v(r3)
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r3)
                androidx.compose.foundation.ScrollState r4 = r7.f30854j
                int r4 = r4.m6678j()
                java.lang.Integer r4 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r4)
                r8.put(r3, r4)
                n0.f1 r8 = r7.f30857m
                int r3 = r7.f30852h
                b02.C5833p.m26362w(r8, r3)
                y0.x<java.lang.Integer, java.lang.Integer> r8 = r7.f30853i
                int r3 = r7.f30852h
                java.lang.Integer r3 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r3)
                java.lang.Object r8 = r8.get(r3)
                java.lang.Integer r8 = (java.lang.Integer) r8
                androidx.compose.foundation.ScrollState r3 = r7.f30854j
                if (r8 == 0) goto Lb2
                int r1 = r8.intValue()
            Lb2:
                r7.f30848d = r2
                java.lang.Object r8 = r3.m6679k(r1, r7)
                if (r8 != r0) goto Lbb
            Lba:
                return r0
            Lbb:
                kotlin.jvm.functions.Function2<Data, java.lang.Integer, kotlin.Unit> r8 = r7.f30855k
                Data r0 = r7.f30856l
                int r7 = r7.f30852h
                java.lang.Integer r7 = kotlin.coroutines.jvm.internal.Boxing.m123672d(r7)
                r8.invoke(r0, r7)
                kotlin.Unit r7 = kotlin.Unit.f159932a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: b02.C5833p.c.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DiscoveryCollectionTabCarouselContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: b02.p$d */
    public static final class d implements Function3<Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<Item> f30858d;

        /* renamed from: e */
        public final /* synthetic */ Function6<Item, Integer, Integer, List<? extends Item>, InterfaceC3048a, Integer, Unit> f30859e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53434f1 f30860f;

        /* JADX WARN: Multi-variable type inference failed */
        public d(List<? extends Item> list, Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> function6, InterfaceC53434f1 interfaceC53434f1) {
            this.f30858d = list;
            this.f30859e = function6;
            this.f30860f = interfaceC53434f1;
        }

        /* renamed from: a */
        public final void m26365a(int i14, InterfaceC3048a interfaceC3048a, int i15) {
            if ((i15 & 6) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 4 : 2;
            }
            if ((i15 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1382855650, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.DiscoveryCollectionTabCarouselContainer.<anonymous>.<anonymous> (DiscoveryCollectionTabCarouselContainer.kt:110)");
            }
            Object objX0 = CollectionsKt.m123365x0(this.f30858d, i14);
            if (objX0 == null) {
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            } else {
                this.f30859e.mo10115p(objX0, Integer.valueOf(C5833p.m26354o(this.f30860f)), Integer.valueOf(i14), this.f30858d, interfaceC3048a, Integer.valueOf((i15 << 6) & 896));
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m26365a(num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: h */
    public static final void m26347h(final CollectionHeroTile.CarouselCTAButton carouselCTAButton, final TermsAndConditionsDialog termsAndConditionsDialog, final float f14, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-834642881);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(termsAndConditionsDialog) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-834642881, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.Buttons (DiscoveryCollectionTabCarouselContainer.kt:130)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7350m = C1998d1.m7350m(companion, f14, 0.0f, 2, null);
            C2008g.m mVarM7427h = C2008g.f10113a.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7350m);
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
            float fM134762p = C42759h.m134762p(((Configuration) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14819f())).screenWidthDp);
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            if (C42759h.m134761m(fM134762p, c18518c.m48234Q(interfaceC3048aMo12172C, i16)) <= 0) {
                interfaceC3048aMo12172C.mo12271u(-1750901128);
                m26359t(C1998d1.m7352o(companion, 0.0f, c18518c.m48120B5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), termsAndConditionsDialog, interfaceC3048aMo12172C, i15 & 112);
                m26349j(C1998d1.m7352o(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null), carouselCTAButton, function0, interfaceC3048aMo12172C, ((i15 >> 3) & 896) | ((i15 << 3) & 112));
                interfaceC3048aMo12172C.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-1750489634);
                Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 13, null);
                InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
                int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
                if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                    interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                    interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
                }
                C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
                C2024l c2024l = C2024l.f10204a;
                m26349j(c2024l.mo7508d(companion, companion2.m12805h()), carouselCTAButton, function0, interfaceC3048aMo12172C, ((i15 << 3) & 112) | ((i15 >> 3) & 896));
                m26359t(C1998d1.m7352o(c2024l.mo7508d(companion, companion2.m12803f()), 0.0f, 0.0f, c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 11, null), termsAndConditionsDialog, interfaceC3048aMo12172C, i15 & 112);
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12262r();
            }
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b02.l
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5833p.m26348i(carouselCTAButton, termsAndConditionsDialog, f14, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m26348i(CollectionHeroTile.CarouselCTAButton carouselCTAButton, TermsAndConditionsDialog termsAndConditionsDialog, float f14, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26347h(carouselCTAButton, termsAndConditionsDialog, f14, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m26349j(Modifier modifier, CollectionHeroTile.CarouselCTAButton carouselCTAButton, Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Modifier modifier2;
        final CollectionHeroTile.CarouselCTAButton carouselCTAButton2;
        final Function0<Unit> function02;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-155629225);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(carouselCTAButton) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            modifier2 = modifier;
            carouselCTAButton2 = carouselCTAButton;
            function02 = function0;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-155629225, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.CTAButton (DiscoveryCollectionTabCarouselContainer.kt:169)");
            }
            if (carouselCTAButton == null) {
                modifier2 = modifier;
                carouselCTAButton2 = carouselCTAButton;
                function02 = function0;
            } else {
                modifier2 = modifier;
                carouselCTAButton2 = carouselCTAButton;
                function02 = function0;
                C78616c.m246904c(modifier2, carouselCTAButton2, null, false, function02, interfaceC3048aMo12172C, (i15 & 14) | ((i15 << 6) & 57344), 12);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b02.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5833p.m26350k(modifier2, carouselCTAButton2, function02, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m26350k(Modifier modifier, CollectionHeroTile.CarouselCTAButton carouselCTAButton, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26349j(modifier, carouselCTAButton, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m26351l(final int i14, final boolean z14, final LazyListState lazyListState, final ScrollState scrollState, final Function3<? super Integer, ? super InterfaceC3048a, ? super Integer, Unit> function3, final AbstractC53901a abstractC53901a, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        ScrollState scrollState2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1653644681);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12274v(z14) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(lazyListState) ? 256 : 128;
        }
        if ((i15 & 3072) == 0) {
            scrollState2 = scrollState;
            i16 |= interfaceC3048aMo12172C.mo12268t(scrollState2) ? 2048 : 1024;
        } else {
            scrollState2 = scrollState;
        }
        if ((i15 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function3) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i15) == 0) {
            i16 |= (262144 & i15) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC53901a) : interfaceC3048aMo12172C.mo12203Q(abstractC53901a) ? 131072 : 65536;
        }
        if ((74899 & i16) == 74898 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1653644681, i16, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.Carousel (DiscoveryCollectionTabCarouselContainer.kt:200)");
            }
            if (z14) {
                interfaceC3048aMo12172C.mo12271u(-802944290);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C0047d.m124d(C3519q2.m15206a(Modifier.INSTANCE, "Discovery Module - Tabbed Collection carousel"), i14, lazyListState, abstractC53901a, null, null, false, C76975c.m241308e(-1834599142, true, new a(function3), interfaceC3048aMo12172C, 54), interfaceC3048a2, ((i16 << 3) & 112) | 12582918 | (i16 & 896) | (AbstractC53901a.f216053a << 9) | ((i16 >> 6) & 7168), 112);
                interfaceC3048a2.mo12262r();
            } else {
                interfaceC3048aMo12172C.mo12271u(-802590859);
                C0052f0.m143c(C3519q2.m15206a(Modifier.INSTANCE, "Discovery Module - Tabbed Collection carousel"), i14, scrollState2, abstractC53901a, C76975c.m241308e(-1273403314, true, new b(function3), interfaceC3048aMo12172C, 54), null, interfaceC3048aMo12172C, ((i16 << 3) & 112) | 24582 | ((i16 >> 3) & 896) | (AbstractC53901a.f216053a << 9) | ((i16 >> 6) & 7168), 32);
                interfaceC3048a2 = interfaceC3048aMo12172C;
                interfaceC3048a2.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b02.m
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5833p.m26352m(i14, z14, lazyListState, scrollState, function3, abstractC53901a, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m26352m(int i14, boolean z14, LazyListState lazyListState, ScrollState scrollState, Function3 function3, AbstractC53901a abstractC53901a, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m26351l(i14, z14, lazyListState, scrollState, function3, abstractC53901a, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final <Data, TabInfo, Item> void m26353n(final Data data, @NotNull final List<? extends TabInfo> contentHolders, @NotNull final List<CollectionTileContent> tabs, @NotNull final Function2<? super Data, ? super Integer, Unit> onSelectedTab, @NotNull final Function2<? super List<? extends TabInfo>, ? super Integer, ? extends List<? extends Item>> getCarouselItems, @NotNull final Function2<? super Data, ? super Integer, TermsAndConditionsDialog> getTermsAndConditionsDialog, @NotNull final Function2<? super List<? extends TabInfo>, ? super Integer, CollectionHeroTile.CarouselCTAButton> getCtaButton, @NotNull final CollectionTabCarouselUIConfiguration uiConfiguration, @NotNull Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> getCarouselContent, @NotNull Function2<? super List<? extends TabInfo>, ? super Integer, Unit> onCTAButtonClick, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        int i16;
        ScrollState scrollState;
        final Function2<? super List<? extends TabInfo>, ? super Integer, Unit> function2;
        LazyListState lazyListState;
        ScrollState scrollState2;
        int i17;
        Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> function6;
        int i18;
        float f14;
        Modifier.Companion companion;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(contentHolders, "contentHolders");
        Intrinsics.checkNotNullParameter(tabs, "tabs");
        Intrinsics.checkNotNullParameter(onSelectedTab, "onSelectedTab");
        Intrinsics.checkNotNullParameter(getCarouselItems, "getCarouselItems");
        Intrinsics.checkNotNullParameter(getTermsAndConditionsDialog, "getTermsAndConditionsDialog");
        Intrinsics.checkNotNullParameter(getCtaButton, "getCtaButton");
        Intrinsics.checkNotNullParameter(uiConfiguration, "uiConfiguration");
        Intrinsics.checkNotNullParameter(getCarouselContent, "getCarouselContent");
        Intrinsics.checkNotNullParameter(onCTAButtonClick, "onCTAButtonClick");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-614580460);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(data) : interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(contentHolders) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tabs) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onSelectedTab) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getCarouselItems) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getTermsAndConditionsDialog) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getCtaButton) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= (i14 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 0 ? interfaceC3048aMo12172C.mo12268t(uiConfiguration) : interfaceC3048aMo12172C.mo12203Q(uiConfiguration) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(getCarouselContent) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onCTAButtonClick) ? 536870912 : 268435456;
        }
        if ((306783379 & i15) == 306783378 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function6 = getCarouselContent;
            function2 = onCTAButtonClick;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-614580460, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.DiscoveryCollectionTabCarouselContainer (DiscoveryCollectionTabCarouselContainer.kt:55)");
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                C53498u c53498u = new C53498u(C90423g0.m167431k(EmptyCoroutineContext.f160155d, interfaceC3048aMo12172C));
                interfaceC3048aMo12172C.mo12187I(c53498u);
                objMo12199O = c53498u;
            }
            final InterfaceC84103o0 coroutineScope = ((C53498u) objMo12199O).getCoroutineScope();
            interfaceC3048aMo12172C.mo12271u(-1667338917);
            int i19 = i15 & 14;
            boolean z14 = i19 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data));
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1667336636);
            boolean z15 = i19 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data));
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = C53493s2.m167621h();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            final SnapshotStateMap snapshotStateMap = (SnapshotStateMap) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1667333796);
            boolean z16 = i19 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data));
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (z16 || objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = C53493s2.m167621h();
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            final SnapshotStateMap snapshotStateMap2 = (SnapshotStateMap) objMo12199O4;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1667330699);
            boolean z17 = i19 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data));
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (z17 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new ScrollState(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            ScrollState scrollState3 = (ScrollState) objMo12199O5;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1667328842);
            boolean z18 = i19 == 4 || ((i15 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data));
            Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
            if (z18 || objMo12199O6 == companion2.m12453a()) {
                i16 = i15;
                scrollState = scrollState3;
                objMo12199O6 = new LazyListState(0, 0, 3, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O6);
            } else {
                scrollState = scrollState3;
                i16 = i15;
            }
            final LazyListState lazyListState2 = (LazyListState) objMo12199O6;
            interfaceC3048aMo12172C.mo12262r();
            int iM26354o = m26354o(interfaceC53434f1);
            interfaceC3048aMo12172C.mo12271u(-1667327117);
            boolean zMo12283y = interfaceC3048aMo12172C.mo12283y(iM26354o) | interfaceC3048aMo12172C.mo12268t(contentHolders) | ((i16 & 57344) == 16384);
            Object objMo12199O7 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y || objMo12199O7 == companion2.m12453a()) {
                objMo12199O7 = (List) getCarouselItems.invoke(contentHolders, Integer.valueOf(m26354o(interfaceC53434f1)));
                interfaceC3048aMo12172C.mo12187I(objMo12199O7);
            }
            List list = (List) objMo12199O7;
            interfaceC3048aMo12172C.mo12262r();
            int iM26354o2 = m26354o(interfaceC53434f1);
            interfaceC3048aMo12172C.mo12271u(-1667321899);
            boolean zMo12283y2 = interfaceC3048aMo12172C.mo12283y(iM26354o2) | (i19 == 4 || ((i16 & 8) != 0 && interfaceC3048aMo12172C.mo12268t(data))) | ((i16 & 458752) == 131072);
            TermsAndConditionsDialog termsAndConditionsDialogMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y2 || termsAndConditionsDialogMo12199O == companion2.m12453a()) {
                termsAndConditionsDialogMo12199O = getTermsAndConditionsDialog.invoke(data, Integer.valueOf(m26354o(interfaceC53434f1)));
                interfaceC3048aMo12172C.mo12187I(termsAndConditionsDialogMo12199O);
            }
            TermsAndConditionsDialog termsAndConditionsDialog = (TermsAndConditionsDialog) termsAndConditionsDialogMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            int iM26354o3 = m26354o(interfaceC53434f1);
            interfaceC3048aMo12172C.mo12271u(-1667317109);
            boolean zMo12283y3 = interfaceC3048aMo12172C.mo12283y(iM26354o3) | interfaceC3048aMo12172C.mo12268t(contentHolders) | ((i16 & 3670016) == 1048576);
            CollectionHeroTile.CarouselCTAButton carouselCTAButtonMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12283y3 || carouselCTAButtonMo12199O == companion2.m12453a()) {
                carouselCTAButtonMo12199O = getCtaButton.invoke(contentHolders, Integer.valueOf(m26354o(interfaceC53434f1)));
                interfaceC3048aMo12172C.mo12187I(carouselCTAButtonMo12199O);
            }
            CollectionHeroTile.CarouselCTAButton carouselCTAButton = (CollectionHeroTile.CarouselCTAButton) carouselCTAButtonMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion3 = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion3);
            InterfaceC3377c.Companion companion4 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion4.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion4.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion4.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion4.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion4.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(-706408983);
            if (tabs.size() > 1) {
                int iM26354o4 = m26354o(interfaceC53434f1);
                float tabsPadding = uiConfiguration.getTabsPadding();
                interfaceC3048aMo12172C.mo12271u(-706404113);
                final ScrollState scrollState4 = scrollState;
                int i24 = i16;
                boolean zMo12203Q = ((i24 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(coroutineScope) | ((i16 & 29360128) == 8388608 || ((i16 & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 0 && interfaceC3048aMo12172C.mo12203Q(uiConfiguration))) | interfaceC3048aMo12172C.mo12268t(snapshotStateMap2) | interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) | interfaceC3048aMo12172C.mo12268t(lazyListState2) | interfaceC3048aMo12172C.mo12268t(snapshotStateMap) | interfaceC3048aMo12172C.mo12268t(scrollState4) | (i19 == 4 || ((i24 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(data)));
                Object objMo12199O8 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O8 == companion2.m12453a()) {
                    i18 = iM26354o4;
                    f14 = tabsPadding;
                    i16 = i24;
                    companion = companion3;
                    i17 = 0;
                    function2 = onCTAButtonClick;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                    Function1 function1 = new Function1() { // from class: b02.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C5833p.m26355p(coroutineScope, uiConfiguration, snapshotStateMap2, lazyListState2, snapshotStateMap, scrollState4, onSelectedTab, data, interfaceC53434f1, ((Integer) obj).intValue());
                        }
                    };
                    lazyListState = lazyListState2;
                    scrollState2 = scrollState4;
                    interfaceC3048a2.mo12187I(function1);
                    objMo12199O8 = function1;
                } else {
                    lazyListState = lazyListState2;
                    i18 = iM26354o4;
                    f14 = tabsPadding;
                    i16 = i24;
                    companion = companion3;
                    i17 = 0;
                    function2 = onCTAButtonClick;
                    scrollState2 = scrollState4;
                    interfaceC3048a2 = interfaceC3048aMo12172C;
                }
                interfaceC3048a2.mo12262r();
                interfaceC3048aMo12172C = interfaceC3048a2;
                C76988e.m241348h(null, tabs, i18, f14, (Function1) objMo12199O8, interfaceC3048aMo12172C, (i16 >> 3) & 112, 1);
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, i17);
            } else {
                function2 = onCTAButtonClick;
                lazyListState = lazyListState2;
                scrollState2 = scrollState;
                i17 = 0;
            }
            interfaceC3048aMo12172C.mo12262r();
            function6 = getCarouselContent;
            m26351l(list.size(), uiConfiguration.getUseLazyCarousel(), lazyListState, scrollState2, C76975c.m241308e(1382855650, true, new d(list, function6, interfaceC53434f1), interfaceC3048aMo12172C, 54), uiConfiguration.getCarouselInnerPaddingStyle(), interfaceC3048aMo12172C, (AbstractC53901a.f216053a << 15) | 24576);
            float nonCarouselHorizontalPadding = uiConfiguration.getNonCarouselHorizontalPadding();
            interfaceC3048aMo12172C.mo12271u(-706340887);
            int i25 = (interfaceC3048aMo12172C.mo12203Q(contentHolders) ? 1 : 0) | ((i16 & 1879048192) != 536870912 ? i17 : 1) | (interfaceC3048aMo12172C.mo12268t(interfaceC53434f1) ? 1 : 0);
            Object objMo12199O9 = interfaceC3048aMo12172C.mo12199O();
            if (i25 != 0 || objMo12199O9 == companion2.m12453a()) {
                objMo12199O9 = new Function0() { // from class: b02.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C5833p.m26356q(function2, contentHolders, interfaceC53434f1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O9);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
            m26347h(carouselCTAButton, termsAndConditionsDialog, nonCarouselHorizontalPadding, (Function0) objMo12199O9, interfaceC3048a3, 0);
            interfaceC3048aMo12172C = interfaceC3048a3;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final Function6<? super Item, ? super Integer, ? super Integer, ? super List<? extends Item>, ? super InterfaceC3048a, ? super Integer, Unit> function62 = function6;
            final Function2<? super List<? extends TabInfo>, ? super Integer, Unit> function22 = function2;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b02.k
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5833p.m26357r(data, contentHolders, tabs, onSelectedTab, getCarouselItems, getTermsAndConditionsDialog, getCtaButton, uiConfiguration, function62, function22, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: o */
    public static final int m26354o(InterfaceC53434f1 interfaceC53434f1) {
        return interfaceC53434f1.getIntValue();
    }

    /* renamed from: p */
    public static final Unit m26355p(InterfaceC84103o0 interfaceC84103o0, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, SnapshotStateMap snapshotStateMap, LazyListState lazyListState, SnapshotStateMap snapshotStateMap2, ScrollState scrollState, Function2 function2, Object obj, InterfaceC53434f1 interfaceC53434f1, int i14) {
        C84086k.m264625d(interfaceC84103o0, null, null, new c(collectionTabCarouselUIConfiguration, snapshotStateMap, lazyListState, i14, snapshotStateMap2, scrollState, function2, obj, interfaceC53434f1, null), 3, null);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m26356q(Function2 function2, List list, InterfaceC53434f1 interfaceC53434f1) {
        function2.invoke(list, Integer.valueOf(m26354o(interfaceC53434f1)));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m26357r(Object obj, List list, List list2, Function2 function2, Function2 function22, Function2 function23, Function2 function24, CollectionTabCarouselUIConfiguration collectionTabCarouselUIConfiguration, Function6 function6, Function2 function25, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26353n(obj, list, list2, function2, function22, function23, function24, collectionTabCarouselUIConfiguration, function6, function25, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m26358s(InterfaceC53434f1 interfaceC53434f1, int i14) {
        interfaceC53434f1.setIntValue(i14);
    }

    /* renamed from: t */
    public static final void m26359t(final Modifier modifier, final TermsAndConditionsDialog termsAndConditionsDialog, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-579832835);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(termsAndConditionsDialog) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-579832835, i15, -1, "com.eg.shareduicomponents.discovery.collectiontabcarouselcontainer.TermsAndConditions (DiscoveryCollectionTabCarouselContainer.kt:183)");
            }
            if (termsAndConditionsDialog != null) {
                C78659d.m247007d(modifier, termsAndConditionsDialog, interfaceC3048aMo12172C, i15 & 14, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: b02.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C5833p.m26360u(modifier, termsAndConditionsDialog, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final Unit m26360u(Modifier modifier, TermsAndConditionsDialog termsAndConditionsDialog, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m26359t(modifier, termsAndConditionsDialog, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
