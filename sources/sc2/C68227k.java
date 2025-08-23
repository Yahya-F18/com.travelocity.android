package sc2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2012h;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.lazy.grid.C2099c;
import androidx.compose.foundation.lazy.grid.C2108g0;
import androidx.compose.foundation.lazy.grid.InterfaceC2100c0;
import androidx.compose.foundation.lazy.grid.InterfaceC2119o;
import androidx.compose.foundation.lazy.grid.InterfaceC2121q;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import dd3.EnumC21639b;
import du3.C23268a;
import ed2.LodgingBadgeData;
import java.util.List;
import js2.AbstractC37959g;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import os2.C58326j;
import p658v0.C76975c;
import pq1.C60875j;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import s72.C68042r;
import sc2.AbstractC68228l;
import sc2.C68227k;
import tz2.InterfaceC74590v;
import uc2.C75448c;
import vc2.PropertyGalleryAnalyticsData;
import vq1.C78226i;
import xv3.InterfaceC84103o0;
import z20.AdTransparencyTrigger;
import z20.SponsoredContentAdBadge;

/* compiled from: MosaicGallery.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aø\u0001\u0010\u001f\u001a\u00020\u00102\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000f2#\b\u0002\u0010\u0016\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0004\u0012\u00020\u00100\u00122<\b\u0002\u0010\u001c\u001a6\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0018\u0012\u0013\u0012\u00110\u0019¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u001a\u0012\u0004\u0012\u00020\u00100\u0017j\u0002`\u001b2\u001a\b\u0002\u0010\u001d\u001a\u0014\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00100\u00172\u000e\b\u0002\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0001¢\u0006\u0004\b\u001f\u0010 \u001a\u001f\u0010#\u001a\u00020\r2\u0006\u0010!\u001a\u00020\u00042\u0006\u0010\"\u001a\u00020\u0004H\u0000¢\u0006\u0004\b#\u0010$\u001a+\u0010(\u001a\u00020'2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010&\u001a\u00020\u0004¢\u0006\u0004\b(\u0010)\u001a3\u0010,\u001a\u00020+2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010*\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b,\u0010-¨\u0006."}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "propertyId", "", "searchResultsIndex", "", "Lsc2/l;", "items", "Lsc2/l$c;", "video", "Lsc2/n;", "mosaicStyle", "", "isLoading", "Lkotlin/Function0;", "", "bottomSpacer", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "onImageClick", "Lkotlin/Function2;", "imageIndex", "Lvc2/b$a;", "galleryInteractionType", "Lcom/eg/shareduicomponents/lodging/gallery/propertygallery/GalleryListImpressionCallback;", "galleryListImpression", "onButtonPropertiesChange", "onVideoSurfaceClick", "i", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;ILjava/util/List;Lsc2/l$c;Lsc2/n;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;III)V", "offset", "imageListSize", "t", "(II)Z", "imageDataList", "maxLineSpan", "Landroidx/compose/foundation/lazy/grid/c;", "s", "(Ljava/util/List;II)J", "item", "Lqc3/a;", "r", "(Ljava/util/List;ILsc2/l;Lsc2/n;)Lqc3/a;", "lodging_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sc2.k */
/* loaded from: classes19.dex */
public final class C68227k {

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.lodging.gallery.MosaicGalleryKt$MosaicGallery$5$1", m123675f = "MosaicGallery.kt", m123676l = {68}, m123677m = "invokeSuspend")
    /* renamed from: sc2.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f272990d;

        /* renamed from: e */
        public final /* synthetic */ LazyGridState f272991e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f272992f;

        /* renamed from: g */
        public final /* synthetic */ List<AbstractC68228l> f272993g;

        /* renamed from: h */
        public final /* synthetic */ Function2<Boolean, Boolean, Unit> f272994h;

        /* compiled from: MosaicGallery.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: sc2.k$a$a, reason: collision with other inner class name */
        public static final class C90125a<T> implements InterfaceC5606j {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC53449i1<Boolean> f272995d;

            /* renamed from: e */
            public final /* synthetic */ List<AbstractC68228l> f272996e;

            /* renamed from: f */
            public final /* synthetic */ Function2<Boolean, Boolean, Unit> f272997f;

            /* JADX WARN: Multi-variable type inference failed */
            public C90125a(InterfaceC53449i1<Boolean> interfaceC53449i1, List<? extends AbstractC68228l> list, Function2<? super Boolean, ? super Boolean, Unit> function2) {
                this.f272995d = interfaceC53449i1;
                this.f272996e = list;
                this.f272997f = function2;
            }

            /* renamed from: a */
            public final Object m214104a(int i14, Continuation<? super Unit> continuation) {
                if (!this.f272995d.getValue().booleanValue()) {
                    this.f272995d.setValue(Boxing.m123669a(C68227k.m214101t(i14, this.f272996e.size())));
                    this.f272997f.invoke(this.f272995d.getValue(), Boxing.m123669a(true));
                }
                return Unit.f159932a;
            }

            @Override // aw3.InterfaceC5606j
            public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
                return m214104a(((Number) obj).intValue(), continuation);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public a(LazyGridState lazyGridState, InterfaceC53449i1<Boolean> interfaceC53449i1, List<? extends AbstractC68228l> list, Function2<? super Boolean, ? super Boolean, Unit> function2, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f272991e = lazyGridState;
            this.f272992f = interfaceC53449i1;
            this.f272993g = list;
            this.f272994h = function2;
        }

        /* renamed from: n */
        public static final int m214103n(LazyGridState lazyGridState) {
            return lazyGridState.m7789m();
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f272991e, this.f272992f, this.f272993g, this.f272994h, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f272990d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                final LazyGridState lazyGridState = this.f272991e;
                InterfaceC5604i interfaceC5604iM167632s = C53493s2.m167632s(new Function0() { // from class: sc2.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Integer.valueOf(C68227k.a.m214103n(lazyGridState));
                    }
                });
                C90125a c90125a = new C90125a(this.f272992f, this.f272993g, this.f272994h);
                this.f272990d = 1;
                if (interfaceC5604iM167632s.collect(c90125a, this) == objM68194g) {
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
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$b */
    public static final class b implements Function3<InterfaceC2119o, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC68228l.a f272998d;

        public b(AbstractC68228l.a aVar) {
            this.f272998d = aVar;
        }

        /* renamed from: a */
        public final void m214105a(InterfaceC2119o item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-708161531, i14, -1, "com.eg.shareduicomponents.lodging.gallery.MosaicGallery.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MosaicGallery.kt:108)");
            }
            Modifier modifierM7350m = C1998d1.m7350m(Modifier.INSTANCE, C18518c.f60317a.m48120B5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null);
            String header = this.f272998d.getHeader();
            if (header == null) {
                header = "";
            }
            C75448c.m236605c(header, modifierM7350m, 0.0f, interfaceC3048a, 0, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, InterfaceC3048a interfaceC3048a, Integer num) {
            m214105a(interfaceC2119o, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$c */
    public static final class c implements Function1<AbstractC37959g, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f272999d;

        public c(Function0<Unit> function0) {
            this.f272999d = function0;
        }

        /* renamed from: a */
        public final void m214106a(AbstractC37959g it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.f272999d.invoke();
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC37959g abstractC37959g) {
            m214106a(abstractC37959g);
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$d */
    public static final class d implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f273000d;

        /* renamed from: e */
        public final /* synthetic */ int f273001e;

        public d(InterfaceC74590v interfaceC74590v, int i14) {
            this.f273000d = interfaceC74590v;
            this.f273001e = i14;
        }

        /* renamed from: a */
        public final void m214107a() {
            C68042r.m213549l(this.f273000d, new ClientSideAnalytics("Impression in preview", "HOT.SR.Preview.Image.Impression." + this.f273001e, vr0.f205001h));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m214107a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$e */
    public static final class e implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f273002d;

        /* renamed from: e */
        public final /* synthetic */ int f273003e;

        /* JADX WARN: Multi-variable type inference failed */
        public e(Function1<? super Integer, Unit> function1, int i14) {
            this.f273002d = function1;
            this.f273003e = i14;
        }

        /* renamed from: a */
        public final void m214108a() {
            this.f273002d.invoke(Integer.valueOf(this.f273003e));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m214108a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$f */
    public static final class f implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<Integer, PropertyGalleryAnalyticsData.a, Unit> f273004d;

        /* renamed from: e */
        public final /* synthetic */ int f273005e;

        /* JADX WARN: Multi-variable type inference failed */
        public f(Function2<? super Integer, ? super PropertyGalleryAnalyticsData.a, Unit> function2, int i14) {
            this.f273004d = function2;
            this.f273005e = i14;
        }

        /* renamed from: a */
        public final void m214109a() {
            this.f273004d.invoke(Integer.valueOf(this.f273005e), PropertyGalleryAnalyticsData.a.f316612n);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m214109a();
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$g */
    public static final class g implements Function0<Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function1<Integer, Unit> f273006d;

        /* renamed from: e */
        public final /* synthetic */ int f273007e;

        /* JADX WARN: Multi-variable type inference failed */
        public g(Function1<? super Integer, Unit> function1, int i14) {
            this.f273006d = function1;
            this.f273007e = i14;
        }

        /* renamed from: a */
        public final void m214110a() {
            this.f273006d.invoke(Integer.valueOf(this.f273007e));
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            m214110a();
            return Unit.f159932a;
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/q;", "", "it", "Landroidx/compose/foundation/lazy/grid/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/q;I)J"}, m122961k = 3, m122962mv = {2, 0, 0})
    /* renamed from: sc2.k$h */
    public static final class h extends Lambda implements Function2<InterfaceC2121q, Integer, C2099c> {

        /* renamed from: d */
        public final /* synthetic */ Function3 f273008d;

        /* renamed from: e */
        public final /* synthetic */ List f273009e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Function3 function3, List list) {
            super(2);
            this.f273008d = function3;
            this.f273009e = list;
        }

        /* renamed from: a */
        public final long m214111a(@NotNull InterfaceC2121q interfaceC2121q, int i14) {
            return ((C2099c) this.f273008d.invoke(interfaceC2121q, Integer.valueOf(i14), this.f273009e.get(i14))).getPackedValue();
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ C2099c invoke(InterfaceC2121q interfaceC2121q, Integer num) {
            return C2099c.m7817a(m214111a(interfaceC2121q, num.intValue()));
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"T", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "invoke", "(I)Ljava/lang/Object;", "<anonymous>"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: sc2.k$i */
    public static final class i extends Lambda implements Function1<Integer, Object> {

        /* renamed from: d */
        public final /* synthetic */ List f273010d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(List list) {
            super(1);
            this.f273010d = list;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Object invoke(Integer num) {
            return invoke(num.intValue());
        }

        public final Object invoke(int i14) {
            return ((AbstractC68228l) this.f273010d.get(i14)).getType();
        }
    }

    /* compiled from: LazyGridDsl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\u000b¢\u0006\u0004\b\u0005\u0010\u0006"}, m122960d2 = {"T", "Landroidx/compose/foundation/lazy/grid/o;", "", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/foundation/lazy/grid/o;ILandroidx/compose/runtime/a;I)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @SourceDebugExtension
    /* renamed from: sc2.k$j */
    public static final class j extends Lambda implements Function4<InterfaceC2119o, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List f273011d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC68228l.c f273012e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f273013f;

        /* renamed from: g */
        public final /* synthetic */ Function1 f273014g;

        /* renamed from: h */
        public final /* synthetic */ Function2 f273015h;

        /* renamed from: i */
        public final /* synthetic */ List f273016i;

        /* renamed from: j */
        public final /* synthetic */ EnumC68230n f273017j;

        /* renamed from: k */
        public final /* synthetic */ Function2 f273018k;

        /* renamed from: l */
        public final /* synthetic */ String f273019l;

        /* renamed from: m */
        public final /* synthetic */ int f273020m;

        /* renamed from: n */
        public final /* synthetic */ Function0 f273021n;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(List list, AbstractC68228l.c cVar, InterfaceC74590v interfaceC74590v, Function1 function1, Function2 function2, List list2, EnumC68230n enumC68230n, Function2 function22, String str, int i14, Function0 function0) {
            super(4);
            this.f273011d = list;
            this.f273012e = cVar;
            this.f273013f = interfaceC74590v;
            this.f273014g = function1;
            this.f273015h = function2;
            this.f273016i = list2;
            this.f273017j = enumC68230n;
            this.f273018k = function22;
            this.f273019l = str;
            this.f273020m = i14;
            this.f273021n = function0;
        }

        /* renamed from: a */
        public final void m214112a(@NotNull InterfaceC2119o interfaceC2119o, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
            int i16;
            String str;
            String strM0;
            String strW1;
            if ((i15 & 6) == 0) {
                i16 = i15 | (interfaceC3048a.mo12268t(interfaceC2119o) ? 4 : 2);
            } else {
                i16 = i15;
            }
            if ((i15 & 48) == 0) {
                i16 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i16 & 147) == 146 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1229287273, i16, -1, "androidx.compose.foundation.lazy.grid.itemsIndexed.<anonymous> (LazyGridDsl.kt:498)");
            }
            AbstractC68228l abstractC68228l = (AbstractC68228l) this.f273011d.get(i14);
            interfaceC3048a.mo12271u(-1224881207);
            int i17 = k.f273023b[abstractC68228l.getType().ordinal()];
            if (i17 == 1) {
                interfaceC3048a.mo12271u(-1224941658);
                AbstractC68228l.c cVar = this.f273012e;
                if (cVar != null) {
                    Modifier modifierM15206a = C3519q2.m15206a(C2012h.m7455b(C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null), 1.7777778f, false, 2, null), "QuickPreviewVideoContainer");
                    InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
                    int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                    InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                    Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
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
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
                    C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
                    Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
                    if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                        interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                        interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                    }
                    C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
                    C2024l c2024l = C2024l.f10204a;
                    LodgingBadgeData adBadge = cVar.getAdBadge();
                    SponsoredContentAdBadge sponsoredContentAdBadge = adBadge != null ? new SponsoredContentAdBadge(adBadge.getText(), adBadge.getTheme(), adBadge.getAccessibility()) : null;
                    String str2 = this.f273019l;
                    int i18 = this.f273020m;
                    String url = cVar.getUrl();
                    AdTransparencyTrigger adTransparencyTrigger = cVar.getAdTransparencyTrigger();
                    String contentDescription = cVar.getContentDescription();
                    interfaceC3048a.mo12271u(592995886);
                    boolean zMo12268t = interfaceC3048a.mo12268t(this.f273021n);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new c(this.f273021n);
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C58326j.m182524j(null, str2, i18, url, adTransparencyTrigger, sponsoredContentAdBadge, contentDescription, (Function1) objMo12199O, interfaceC3048a, 0, 1);
                    interfaceC3048a.mo12244l();
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else if (i17 == 2) {
                interfaceC3048a.mo12271u(-1223375042);
                str = "";
                if (abstractC68228l instanceof AbstractC68228l.b) {
                    interfaceC3048a.mo12271u(-1223319304);
                    Modifier modifierM15206a2 = C3519q2.m15206a(Modifier.INSTANCE, "QuickPreviewMosaicGalleryImage");
                    String str3 = "QuickPreviewGalleryImageIndex " + i14;
                    interfaceC3048a.mo12271u(-1009286128);
                    int i19 = (i16 & 112) ^ 48;
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f273013f) | ((i19 > 32 && interfaceC3048a.mo12283y(i14)) || (i16 & 48) == 32);
                    Object objMo12199O2 = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new d(this.f273013f, i14);
                        interfaceC3048a.mo12187I(objMo12199O2);
                    }
                    interfaceC3048a.mo12262r();
                    Modifier modifierM245677h = C78226i.m245677h(modifierM15206a2, str3, false, false, (Function0) objMo12199O2, 6, null);
                    AbstractC62206h.Remote remote = new AbstractC62206h.Remote(abstractC68228l.getUrl(), false, ((AbstractC68228l.b) abstractC68228l).getPlaceholderUrl(), false, 10, null);
                    String contentDescription2 = abstractC68228l.getContentDescription();
                    if (contentDescription2 != null && (strM0 = StringsKt.m130289M0(contentDescription2, ",", "", null, 4, null)) != null && (strW1 = StringsKt.m130358w1(strM0, ',')) != null) {
                        str = strW1;
                    }
                    AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                    int i24 = i16;
                    String str4 = str;
                    EnumC62199a enumC62199a = EnumC62199a.f247569f;
                    EnumC62201c enumC62201c = EnumC62201c.f247587e;
                    interfaceC3048a.mo12271u(-1009243826);
                    boolean zMo12268t2 = interfaceC3048a.mo12268t(this.f273014g) | ((i19 > 32 && interfaceC3048a.mo12283y(i14)) || (i24 & 48) == 32);
                    Object objMo12199O3 = interfaceC3048a.mo12199O();
                    if (zMo12268t2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new e(this.f273014g, i14);
                        interfaceC3048a.mo12187I(objMo12199O3);
                    }
                    interfaceC3048a.mo12262r();
                    C18399a0.m45666b(remote, modifierM245677h, str4, fillMaxWidth, enumC62199a, null, enumC62201c, 0, false, (Function0) objMo12199O3, null, null, null, interfaceC3048a, 1597440, 0, 7584);
                    interfaceC3048a.mo12262r();
                } else {
                    int i25 = i16;
                    if (abstractC68228l instanceof AbstractC68228l.a) {
                        interfaceC3048a.mo12271u(-1221597006);
                        Modifier modifierM15206a3 = C3519q2.m15206a(Modifier.INSTANCE, "MosaicGalleryImage");
                        String imageId = ((AbstractC68228l.a) abstractC68228l).getImageId();
                        String str5 = imageId == null ? "" : imageId;
                        interfaceC3048a.mo12271u(-1009230738);
                        int i26 = (i25 & 112) ^ 48;
                        boolean zMo12268t3 = interfaceC3048a.mo12268t(this.f273015h) | ((i26 > 32 && interfaceC3048a.mo12283y(i14)) || (i25 & 48) == 32);
                        Object objMo12199O4 = interfaceC3048a.mo12199O();
                        if (zMo12268t3 || objMo12199O4 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O4 = new f(this.f273015h, i14);
                            interfaceC3048a.mo12187I(objMo12199O4);
                        }
                        interfaceC3048a.mo12262r();
                        Modifier modifierM245677h2 = C78226i.m245677h(modifierM15206a3, str5, false, false, (Function0) objMo12199O4, 6, null);
                        String url2 = abstractC68228l.getUrl();
                        AbstractC62206h.Remote remote2 = new AbstractC62206h.Remote(url2 == null ? "" : url2, false, null, false, 14, null);
                        String contentDescription3 = abstractC68228l.getContentDescription();
                        str = contentDescription3 != null ? contentDescription3 : "";
                        AbstractC62205g.FillMaxWidth fillMaxWidth2 = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
                        EnumC62199a enumC62199aM214099r = C68227k.m214099r(this.f273016i, i14, abstractC68228l, this.f273017j);
                        EnumC62201c enumC62201c2 = EnumC62201c.f247587e;
                        interfaceC3048a.mo12271u(-1009198002);
                        boolean zMo12268t4 = interfaceC3048a.mo12268t(this.f273014g) | ((i26 > 32 && interfaceC3048a.mo12283y(i14)) || (i25 & 48) == 32);
                        Object objMo12199O5 = interfaceC3048a.mo12199O();
                        if (zMo12268t4 || objMo12199O5 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O5 = new g(this.f273014g, i14);
                            interfaceC3048a.mo12187I(objMo12199O5);
                        }
                        interfaceC3048a.mo12262r();
                        C18399a0.m45666b(remote2, modifierM245677h2, str, fillMaxWidth2, enumC62199aM214099r, null, enumC62201c2, 0, false, (Function0) objMo12199O5, null, null, null, interfaceC3048a, 1572864, 0, 7584);
                        interfaceC3048a.mo12262r();
                    } else {
                        interfaceC3048a.mo12271u(-1220244631);
                        interfaceC3048a.mo12262r();
                    }
                }
                interfaceC3048a.mo12262r();
                Unit unit2 = Unit.f159932a;
            } else if (i17 == 3) {
                interfaceC3048a.mo12271u(-1220147291);
                Function2 function2 = this.f273018k;
                if (function2 != null) {
                    function2.invoke(interfaceC3048a, 0);
                    Unit unit3 = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                if (i17 != 4) {
                    interfaceC3048a.mo12271u(-1009343622);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1220021028);
                C60875j.m190233i(C2043r1.m7573h(C2012h.m7455b(Modifier.INSTANCE, 1.7777778f, false, 2, null), 0.0f, 1, null), EnumC21639b.f74830d, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048a, 1572918, 188);
                interfaceC3048a.mo12262r();
                Unit unit4 = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2119o interfaceC2119o, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) throws Resources.NotFoundException {
            m214112a(interfaceC2119o, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: MosaicGallery.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sc2.k$k */
    public /* synthetic */ class k {

        /* renamed from: a */
        public static final /* synthetic */ int[] f273022a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f273023b;

        static {
            int[] iArr = new int[EnumC68230n.values().length];
            try {
                iArr[EnumC68230n.f273038d.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68230n.f273039e.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f273022a = iArr;
            int[] iArr2 = new int[EnumC68229m.values().length];
            try {
                iArr2[EnumC68229m.f273035g.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[EnumC68229m.f273032d.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[EnumC68229m.f273033e.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[EnumC68229m.f273034f.ordinal()] = 4;
            } catch (NoSuchFieldError unused6) {
            }
            f273023b = iArr2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0145  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x01c2  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01ca  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x01cd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0214  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0239  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x023d  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0267  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0272  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x029e  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x02ac  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x02cb  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x02ce  */
    /* JADX WARN: Removed duplicated region for block: B:191:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x030a  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x033d A[LOOP:0: B:200:0x033b->B:201:0x033d, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x03d4  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x03e7  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x03ef  */
    /* JADX WARN: Removed duplicated region for block: B:222:0x03f2  */
    /* JADX WARN: Removed duplicated region for block: B:225:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x03fd  */
    /* JADX WARN: Removed duplicated region for block: B:229:0x040b  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x040e  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0417  */
    /* JADX WARN: Removed duplicated region for block: B:234:0x041a  */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0423  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0426  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:248:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x049d  */
    /* JADX WARN: Removed duplicated region for block: B:255:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0086  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0100  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0105  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0125  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m214090i(androidx.compose.p019ui.Modifier r40, @org.jetbrains.annotations.NotNull final java.lang.String r41, final int r42, @org.jetbrains.annotations.NotNull final java.util.List<? extends sc2.AbstractC68228l> r43, sc2.AbstractC68228l.c r44, sc2.EnumC68230n r45, boolean r46, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r47, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r48, kotlin.jvm.functions.Function2<? super java.lang.Integer, ? super vc2.PropertyGalleryAnalyticsData.a, kotlin.Unit> r49, kotlin.jvm.functions.Function2<? super java.lang.Boolean, ? super java.lang.Boolean, kotlin.Unit> r50, kotlin.jvm.functions.Function0<kotlin.Unit> r51, androidx.compose.runtime.InterfaceC3048a r52, final int r53, final int r54, final int r55) {
        /*
            Method dump skipped, instructions count: 1203
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: sc2.C68227k.m214090i(androidx.compose.ui.Modifier, java.lang.String, int, java.util.List, sc2.l$c, sc2.n, boolean, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int, int):void");
    }

    /* renamed from: j */
    public static final Unit m214091j(int i14) {
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m214092k(final List list, List list2, final EnumC68230n enumC68230n, AbstractC68228l.c cVar, InterfaceC74590v interfaceC74590v, Function1 function1, Function2 function2, Function2 function22, String str, int i14, Function0 function0, InterfaceC2100c0 LazyVerticalGrid) {
        Intrinsics.checkNotNullParameter(LazyVerticalGrid, "$this$LazyVerticalGrid");
        Object objFirstOrNull = CollectionsKt.firstOrNull(list);
        AbstractC68228l.a aVar = objFirstOrNull instanceof AbstractC68228l.a ? (AbstractC68228l.a) objFirstOrNull : null;
        if (aVar != null) {
            InterfaceC2100c0.m7824c(LazyVerticalGrid, aVar.getHeader() + "MosaicHeader", new Function1() { // from class: sc2.h
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C68227k.m214093l((InterfaceC2121q) obj);
                }
            }, null, C76975c.m241306c(-708161531, true, new b(aVar)), 4, null);
        }
        LazyVerticalGrid.mo7827i(list2.size(), null, new h(new Function3() { // from class: sc2.i
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return C68227k.m214094m(list, enumC68230n, (InterfaceC2121q) obj, ((Integer) obj2).intValue(), (AbstractC68228l) obj3);
            }
        }, list2), new i(list2), C76975c.m241306c(1229287273, true, new j(list2, cVar, interfaceC74590v, function1, function2, list, enumC68230n, function22, str, i14, function0)));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final C2099c m214093l(InterfaceC2121q item) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        return C2099c.m7817a(C2108g0.m7849a(item.mo7866a()));
    }

    /* renamed from: m */
    public static final C2099c m214094m(List list, EnumC68230n enumC68230n, InterfaceC2121q itemsIndexed, int i14, AbstractC68228l item) {
        long jM214100s;
        Intrinsics.checkNotNullParameter(itemsIndexed, "$this$itemsIndexed");
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getType() != EnumC68229m.f273033e && list.size() >= 3) {
            int i15 = k.f273022a[enumC68230n.ordinal()];
            if (i15 == 1) {
                jM214100s = m214100s(list, i14, itemsIndexed.mo7866a());
            } else {
                if (i15 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                jM214100s = i14 == 0 ? C2108g0.m7849a(itemsIndexed.mo7866a()) : C2108g0.m7849a(1);
            }
        } else {
            jM214100s = C2108g0.m7849a(itemsIndexed.mo7866a());
        }
        return C2099c.m7817a(jM214100s);
    }

    /* renamed from: n */
    public static final Unit m214095n(Modifier modifier, String str, int i14, List list, AbstractC68228l.c cVar, EnumC68230n enumC68230n, boolean z14, Function2 function2, Function1 function1, Function2 function22, Function2 function23, Function0 function0, int i15, int i16, int i17, InterfaceC3048a interfaceC3048a, int i18) {
        m214090i(modifier, str, i14, list, cVar, enumC68230n, z14, function2, function1, function22, function23, function0, interfaceC3048a, C53512x1.m167679a(i15 | 1), C53512x1.m167679a(i16), i17);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m214096o(int i14, PropertyGalleryAnalyticsData.a aVar) {
        Intrinsics.checkNotNullParameter(aVar, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m214097p(boolean z14, boolean z15) {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m214098q() {
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: r */
    public static final EnumC62199a m214099r(@NotNull List<? extends AbstractC68228l> imageDataList, int i14, @NotNull AbstractC68228l item, @NotNull EnumC68230n mosaicStyle) {
        Intrinsics.checkNotNullParameter(imageDataList, "imageDataList");
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(mosaicStyle, "mosaicStyle");
        if (item.getType() == EnumC68229m.f273033e || imageDataList.size() < 3) {
            return EnumC62199a.f247569f;
        }
        if (mosaicStyle == EnumC68230n.f273038d) {
            return imageDataList.size() % 3 != 2 ? i14 % 3 == 0 ? EnumC62199a.f247569f : EnumC62199a.f247570g : i14 >= imageDataList.size() - 2 ? EnumC62199a.f247570g : i14 % 3 == 0 ? EnumC62199a.f247569f : EnumC62199a.f247570g;
        }
        if (mosaicStyle != EnumC68230n.f273039e) {
            return EnumC62199a.f247569f;
        }
        if (i14 == 0) {
            EnumC62199a enumC62199a = EnumC62199a.f247568e;
        }
        return EnumC62199a.f247570g;
    }

    /* renamed from: s */
    public static final long m214100s(@NotNull List<? extends AbstractC68228l> imageDataList, int i14, int i15) {
        Intrinsics.checkNotNullParameter(imageDataList, "imageDataList");
        if (imageDataList.size() % 3 == 2 && (i14 == imageDataList.size() - 2 || i14 == imageDataList.size() - 1)) {
            return C2108g0.m7849a(1);
        }
        int i16 = i14 + 1;
        return (i16 % 3 == 1 || (i16 == imageDataList.size() && imageDataList.size() % 3 == 2)) ? C2108g0.m7849a(i15) : C2108g0.m7849a(1);
    }

    /* renamed from: t */
    public static final boolean m214101t(int i14, int i15) {
        return i14 > 10 || i15 < 3;
    }
}
