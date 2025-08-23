package zh1;

import android.content.Context;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2774l3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3080h;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18399a0;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import db3.C21585p;
import du3.C23268a;
import ge.EgdsMediaCarouselItem;
import gq1.C30568m;
import io.ably.lib.transport.Defaults;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C20520z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.FullScreenDialogData;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.ContextInput;
import md0.vr0;
import md3.AbstractC52073a;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p265g9.C29135a;
import p265g9.InterfaceC29139e;
import p469o9.C57178i;
import p607t1.C71323b;
import p607t1.C71327f;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p724x1.C81400d;
import p724x1.SpanStyle;
import pc3.EnumC59867a;
import pq1.C60875j;
import qc3.AbstractC62205g;
import qc3.AbstractC62206h;
import qc3.EnumC62199a;
import qc3.EnumC62201c;
import re.EgdsButtonFragment;
import re.IconFragment;
import rz2.C66903q;
import s72.C68036l;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;
import yh1.ButtonDialogTrigger;
import yh1.CarousalItem;
import yh1.DialogToolbar;
import yh1.LXGalleryDataHelper;
import yh1.LXGalleryDataModel;
import yh1.ThumbnailDialog;
import zh1.C87354l;

/* compiled from: ActivityImageGalleryComponent.kt */
@Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\u001a)\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a]\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2(\u0010\u0010\u001a$\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00060\f2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u0011H\u0007¢\u0006\u0004\b\u0013\u0010\u0014\u001aa\u0010\u0017\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\b\u0002\u0010\u0016\u001a\u00020\u000e2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00112(\u0010\u0010\u001a$\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0012\u0004\u0012\u00020\u00060\fH\u0007¢\u0006\u0004\b\u0017\u0010\u0018\u001a)\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u000eH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a-\u0010#\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00060!H\u0001¢\u0006\u0004\b#\u0010$\u001a'\u0010'\u001a\u00020\u00062\u0006\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000e2\u0006\u0010&\u001a\u00020%H\u0001¢\u0006\u0004\b'\u0010(\u001a\u001f\u0010+\u001a\u00020*2\u0006\u0010)\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u000eH\u0001¢\u0006\u0004\b+\u0010,\u001a\u000f\u0010-\u001a\u00020\u0006H\u0001¢\u0006\u0004\b-\u0010.¨\u0006/²\u0006\u0014\u0010\u000b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Lyh1/e;", "pdpDataHelper", "Lmd0/u40;", "contextInput", "Lzh1/s;", "lxGalleryViewModelFactory", "", Defaults.ABLY_VERSION_PARAM, "(Lyh1/e;Lmd0/u40;Lzh1/s;Landroidx/compose/runtime/a;II)V", "Luz2/d;", "Lyh1/f;", "loadedData", "Lkotlin/Function4;", "Ltz2/v;", "", "Lke/l;", "trackOnSwipe", "Lkotlin/Function1;", "updateCurrentIndex", "o", "(Luz2/d;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "data", "startIndex", "j", "(Lyh1/f;ILkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function4;Landroidx/compose/runtime/a;II)V", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "pageCount", "prev", "y", "(IILjava/lang/Integer;Landroidx/compose/runtime/a;I)V", "Lyh1/b;", "item", "tracking", "Lkotlin/Function0;", "onGalleryAction", "s", "(Lyh1/b;Ltz2/v;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lyh1/a;", "trigger", "m", "(IILyh1/a;Landroidx/compose/runtime/a;I)V", "currentIndex", "", "A", "(IILandroidx/compose/runtime/a;I)Ljava/lang/String;", "q", "(Landroidx/compose/runtime/a;I)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh1.l */
/* loaded from: classes18.dex */
public final class C87354l {

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zh1.l$a */
    public static final class a implements Function5<CarousalItem, CarousalItem, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f361622d;

        /* renamed from: e */
        public final /* synthetic */ C20520z f361623e;

        /* renamed from: f */
        public final /* synthetic */ DialogToolbar f361624f;

        /* renamed from: g */
        public final /* synthetic */ List<CarousalItem> f361625g;

        /* renamed from: h */
        public final /* synthetic */ ThumbnailDialog f361626h;

        /* renamed from: i */
        public final /* synthetic */ ClientSideAnalytics f361627i;

        /* renamed from: j */
        public final /* synthetic */ ClientSideAnalytics f361628j;

        /* renamed from: k */
        public final /* synthetic */ Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> f361629k;

        /* renamed from: l */
        public final /* synthetic */ Function1<Integer, Unit> f361630l;

        /* compiled from: ActivityImageGalleryComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: zh1.l$a$a, reason: collision with other inner class name */
        public static final class C90379a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ List<CarousalItem> f361631d;

            /* renamed from: e */
            public final /* synthetic */ int f361632e;

            /* renamed from: f */
            public final /* synthetic */ ThumbnailDialog f361633f;

            /* renamed from: g */
            public final /* synthetic */ ClientSideAnalytics f361634g;

            /* renamed from: h */
            public final /* synthetic */ ClientSideAnalytics f361635h;

            /* renamed from: i */
            public final /* synthetic */ Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> f361636i;

            /* renamed from: j */
            public final /* synthetic */ Function1<Integer, Unit> f361637j;

            /* JADX WARN: Multi-variable type inference failed */
            public C90379a(List<CarousalItem> list, int i14, ThumbnailDialog thumbnailDialog, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, Function4<? super InterfaceC74590v, ? super Integer, ? super ClientSideAnalytics, ? super ClientSideAnalytics, Unit> function4, Function1<? super Integer, Unit> function1) {
                this.f361631d = list;
                this.f361632e = i14;
                this.f361633f = thumbnailDialog;
                this.f361634g = clientSideAnalytics;
                this.f361635h = clientSideAnalytics2;
                this.f361636i = function4;
                this.f361637j = function1;
            }

            /* renamed from: a */
            public final void m274377a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1480942741, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ActivityImageGalleryComponent.kt:144)");
                }
                C87359q.m274385c(this.f361631d, this.f361632e, this.f361633f, this.f361634g, this.f361635h, this.f361636i, this.f361637j, interfaceC3048a, 0, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m274377a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC74590v interfaceC74590v, C20520z c20520z, DialogToolbar dialogToolbar, List<CarousalItem> list, ThumbnailDialog thumbnailDialog, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, Function4<? super InterfaceC74590v, ? super Integer, ? super ClientSideAnalytics, ? super ClientSideAnalytics, Unit> function4, Function1<? super Integer, Unit> function1) {
            this.f361622d = interfaceC74590v;
            this.f361623e = c20520z;
            this.f361624f = dialogToolbar;
            this.f361625g = list;
            this.f361626h = thumbnailDialog;
            this.f361627i = clientSideAnalytics;
            this.f361628j = clientSideAnalytics2;
            this.f361629k = function4;
            this.f361630l = function1;
        }

        /* renamed from: i */
        public static final Unit m274374i(C20520z c20520z, DialogToolbar dialogToolbar, List list, int i14, ThumbnailDialog thumbnailDialog, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, Function4 function4, Function1 function1) {
            c20520z.m59848h(new FullScreenDialogData(dialogToolbar.getTitle(), null, null, null, null, new Function0() { // from class: zh1.k
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C87354l.a.m274375k();
                }
            }, C76975c.m241306c(1480942741, true, new C90379a(list, i14, thumbnailDialog, clientSideAnalytics, clientSideAnalytics2, function4, function1)), 0, dialogToolbar.getCloseText(), 158, null));
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m274375k() {
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final void m274376h(CarousalItem item, CarousalItem carousalItem, final int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1358863004, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryScreen.<anonymous>.<anonymous> (ActivityImageGalleryComponent.kt:137)");
            }
            InterfaceC74590v interfaceC74590v = this.f361622d;
            interfaceC3048a.mo12271u(-15786867);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f361623e) | interfaceC3048a.mo12268t(this.f361624f) | interfaceC3048a.mo12203Q(this.f361625g) | ((((i15 & 896) ^ 384) > 256 && interfaceC3048a.mo12283y(i14)) || (i15 & 384) == 256) | interfaceC3048a.mo12203Q(this.f361626h) | interfaceC3048a.mo12203Q(this.f361627i) | interfaceC3048a.mo12203Q(this.f361628j) | interfaceC3048a.mo12268t(this.f361629k) | interfaceC3048a.mo12268t(this.f361630l);
            final C20520z c20520z = this.f361623e;
            final DialogToolbar dialogToolbar = this.f361624f;
            final List<CarousalItem> list = this.f361625g;
            final ThumbnailDialog thumbnailDialog = this.f361626h;
            final ClientSideAnalytics clientSideAnalytics = this.f361627i;
            final ClientSideAnalytics clientSideAnalytics2 = this.f361628j;
            final Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> function4 = this.f361629k;
            final Function1<Integer, Unit> function1 = this.f361630l;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                Function0 function0 = new Function0() { // from class: zh1.j
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87354l.a.m274374i(c20520z, dialogToolbar, list, i14, thumbnailDialog, clientSideAnalytics, clientSideAnalytics2, function4, function1);
                    }
                };
                interfaceC3048a.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048a.mo12262r();
            C87354l.m274364s(item, interfaceC74590v, (Function0) objMo12199O, interfaceC3048a, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(CarousalItem carousalItem, CarousalItem carousalItem2, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m274376h(carousalItem, carousalItem2, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh1.l$b */
    public static final class b implements Function6<InterfaceC2021k, Integer, Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> f361638d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361639e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f361640f;

        /* renamed from: g */
        public final /* synthetic */ ClientSideAnalytics f361641g;

        /* renamed from: h */
        public final /* synthetic */ List<CarousalItem> f361642h;

        /* renamed from: i */
        public final /* synthetic */ ButtonDialogTrigger f361643i;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function4<? super InterfaceC74590v, ? super Integer, ? super ClientSideAnalytics, ? super ClientSideAnalytics, Unit> function4, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, List<CarousalItem> list, ButtonDialogTrigger buttonDialogTrigger) {
            this.f361638d = function4;
            this.f361639e = interfaceC74590v;
            this.f361640f = clientSideAnalytics;
            this.f361641g = clientSideAnalytics2;
            this.f361642h = list;
            this.f361643i = buttonDialogTrigger;
        }

        /* renamed from: a */
        public final void m274378a(InterfaceC2021k EgdsCarouselWithCustomOverlay, int i14, int i15, Integer num, InterfaceC3048a interfaceC3048a, int i16) {
            int i17;
            Intrinsics.checkNotNullParameter(EgdsCarouselWithCustomOverlay, "$this$EgdsCarouselWithCustomOverlay");
            if ((i16 & 48) == 0) {
                i17 = (interfaceC3048a.mo12283y(i14) ? 32 : 16) | i16;
            } else {
                i17 = i16;
            }
            if ((i16 & 384) == 0) {
                i17 |= interfaceC3048a.mo12283y(i15) ? 256 : 128;
            }
            if ((i16 & 3072) == 0) {
                i17 |= interfaceC3048a.mo12268t(num) ? 2048 : 1024;
            }
            if ((i17 & 9361) == 9360 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(605297931, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryScreen.<anonymous>.<anonymous> (ActivityImageGalleryComponent.kt:162)");
            }
            this.f361638d.invoke(this.f361639e, Integer.valueOf(i14), this.f361640f, this.f361641g);
            interfaceC3048a.mo12271u(-15751059);
            if (this.f361642h.size() > 1) {
                C87354l.m274370y(i14, i15, num, interfaceC3048a, (i17 >> 3) & 1022);
            }
            interfaceC3048a.mo12262r();
            C87354l.m274358m(i14, i15, this.f361643i, interfaceC3048a, (i17 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(InterfaceC2021k interfaceC2021k, Integer num, Integer num2, Integer num3, InterfaceC3048a interfaceC3048a, Integer num4) {
            m274378a(interfaceC2021k, num.intValue(), num2.intValue(), num3, interfaceC3048a, num4.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zh1.l$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ ButtonDialogTrigger f361644d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361645e;

        /* renamed from: f */
        public final /* synthetic */ IconFragment f361646f;

        /* renamed from: g */
        public final /* synthetic */ int f361647g;

        /* renamed from: h */
        public final /* synthetic */ int f361648h;

        public c(ButtonDialogTrigger buttonDialogTrigger, InterfaceC74590v interfaceC74590v, IconFragment iconFragment, int i14, int i15) {
            this.f361644d = buttonDialogTrigger;
            this.f361645e = interfaceC74590v;
            this.f361646f = iconFragment;
            this.f361647g = i14;
            this.f361648h = i15;
        }

        /* renamed from: h */
        public static final Unit m274380h(ButtonDialogTrigger buttonDialogTrigger, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C77035t.m241632d0(semantics, buttonDialogTrigger.getAccessibility());
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m274381g(InterfaceC3048a interfaceC3048a, int i14) {
            int i15;
            int i16;
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-51202938, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.BoxScopeOverlay.<anonymous>.<anonymous> (ActivityImageGalleryComponent.kt:248)");
            }
            InterfaceC3070c.c cVarM12806i = InterfaceC3070c.INSTANCE.m12806i();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-523948249);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f361644d);
            final ButtonDialogTrigger buttonDialogTrigger = this.f361644d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: zh1.m
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C87354l.c.m274380h(buttonDialogTrigger, (InterfaceC77038w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null);
            ButtonDialogTrigger buttonDialogTrigger2 = this.f361644d;
            InterfaceC74590v interfaceC74590v = this.f361645e;
            IconFragment iconFragment = this.f361646f;
            int i17 = this.f361647g;
            int i18 = this.f361648h;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM241498f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            String referrerId = buttonDialogTrigger2.getAnalytics().getReferrerId();
            vr0 eventType = buttonDialogTrigger2.getAnalytics().getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, buttonDialogTrigger2.getAnalytics().getLinkName(), eventType != null ? eventType.name() : null, null, 8, null);
            interfaceC3048a.mo12271u(-1160488424);
            if (iconFragment == null) {
                i16 = i18;
                i15 = i17;
            } else {
                i15 = i17;
                i16 = i18;
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragment.getToken()), EnumC59867a.f237975f, C3519q2.m15206a(C1998d1.m7352o(C2043r1.m7587v(companion, C71327f.m223050a(C18515R.dimen.badge__large__sizing, interfaceC3048a, 0)), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0), C71327f.m223050a(C18515R.dimen.spacing__0x__half, interfaceC3048a, 0), 0.0f, 0.0f, 12, null), "GalleryIcon"), iconFragment.getDescription(), Integer.valueOf(C18515R.color.neutral__white), interfaceC3048a, 48, 0);
            }
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-1160459556);
            C81400d.a aVar = new C81400d.a(0, 1, null);
            interfaceC3048a.mo12271u(-1160458121);
            int iM257456o = aVar.m257456o(new SpanStyle(C18516a.f60310a.m47433am(interfaceC3048a, C18516a.f60311b), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65534, null));
            try {
                aVar.m257448g(C87354l.m274345A(i15, i16, interfaceC3048a, 0));
                Unit unit = Unit.f159932a;
                aVar.m257453l(iM257456o);
                interfaceC3048a.mo12262r();
                C81400d c81400dM257458q = aVar.m257458q();
                interfaceC3048a.mo12262r();
                C18465v0.m46469b(c81400dM257458q, new AbstractC52073a.c(null, null, 0, null, 15, null), C1998d1.m7349l(companion, C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0), C71327f.m223050a(C18515R.dimen.spacing__2x, interfaceC3048a, 0)), 0, 0, null, interfaceC3048a, AbstractC52073a.c.f208127f << 3, 56);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            } catch (Throwable th4) {
                aVar.m257453l(iM257456o);
                throw th4;
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m274381g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryComponentKt$ItemContent$1$1", m123675f = "ActivityImageGalleryComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zh1.l$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361649d;

        /* renamed from: e */
        public final /* synthetic */ EgdsMediaCarouselItem.OnImage f361650e;

        /* renamed from: f */
        public final /* synthetic */ Context f361651f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC29139e f361652g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(EgdsMediaCarouselItem.OnImage onImage, Context context, InterfaceC29139e interfaceC29139e, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f361650e = onImage;
            this.f361651f = context;
            this.f361652g = interfaceC29139e;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f361650e, this.f361651f, this.f361652g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            String url;
            C23268a.m68194g();
            if (this.f361649d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            EgdsMediaCarouselItem.OnImage onImage = this.f361650e;
            if (onImage != null && (url = onImage.getUrl()) != null) {
                Context context = this.f361651f;
                InterfaceC29139e interfaceC29139e = this.f361652g;
                C57178i c57178iM178252a = new C57178i.a(context).m178255d(url).m178252a();
                if (interfaceC29139e == null || interfaceC29139e.mo86755b(c57178iM178252a) == null) {
                    C29135a.m86713a(context).mo86755b(c57178iM178252a);
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryComponentKt$PDPImageGalleryComponent$2$1", m123675f = "ActivityImageGalleryComponent.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: zh1.l$e */
    public static final class e extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f361653d;

        /* renamed from: e */
        public final /* synthetic */ C87360r f361654e;

        /* renamed from: f */
        public final /* synthetic */ ContextInput f361655f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(C87360r c87360r, ContextInput contextInput, Continuation<? super e> continuation) {
            super(2, continuation);
            this.f361654e = c87360r;
            this.f361655f = contextInput;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new e(this.f361654e, this.f361655f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f361653d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f361654e.m274396s3(this.f361655f);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((e) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh1.l$f */
    public /* synthetic */ class f extends FunctionReferenceImpl implements Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> {
        public f(Object obj) {
            super(4, obj, C87360r.class, "trackIndexChange", "trackIndexChange(Lcom/eg/shareduicore/providers/Tracking;ILcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;Lcom/bex/graphqlmodels/egds/fragment/ClientSideAnalytics;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC74590v interfaceC74590v, Integer num, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
            m274382r(interfaceC74590v, num.intValue(), clientSideAnalytics, clientSideAnalytics2);
            return Unit.f159932a;
        }

        /* renamed from: r */
        public final void m274382r(InterfaceC74590v p04, int i14, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            ((C87360r) this.receiver).m274399v3(p04, i14, clientSideAnalytics, clientSideAnalytics2);
        }
    }

    /* compiled from: ActivityImageGalleryComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh1.l$g */
    public /* synthetic */ class g extends FunctionReferenceImpl implements Function1<Integer, Unit> {
        public g(Object obj) {
            super(1, obj, C87360r.class, "updateCurrentIndex", "updateCurrentIndex(I)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            invoke(num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(int i14) {
            ((C87360r) this.receiver).m274400w3(i14);
        }
    }

    @NotNull
    /* renamed from: A */
    public static final String m274345A(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-2096297622);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-2096297622, i16, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.getImageCounterText (ActivityImageGalleryComponent.kt:296)");
        }
        String str = (i14 + 1) + AgentHeaderCreator.AGENT_DIVIDER + i15;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:93:? A[RETURN, SYNTHETIC] */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274355j(final yh1.LXGalleryDataModel r18, int r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super tz2.InterfaceC74590v, ? super java.lang.Integer, ? super ke.ClientSideAnalytics, ? super ke.ClientSideAnalytics, kotlin.Unit> r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 414
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh1.C87354l.m274355j(yh1.f, int, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function4, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final Unit m274356k(LXGalleryDataModel lXGalleryDataModel, int i14, Function1 function1, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274355j(lXGalleryDataModel, i14, function1, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m274357l(LXGalleryDataModel lXGalleryDataModel, int i14, Function1 function1, Function4 function4, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274355j(lXGalleryDataModel, i14, function1, function4, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final void m274358m(final int i14, final int i15, @NotNull final ButtonDialogTrigger trigger, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048a2;
        EgdsButtonFragment.Icon icon;
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1958692360);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12203Q(trigger) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1958692360, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.BoxScopeOverlay (ActivityImageGalleryComponent.kt:234)");
            }
            EgdsButtonFragment button = trigger.getButton();
            IconFragment iconFragment = (button == null || (icon = button.getIcon()) == null) ? null : icon.getIconFragment();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            long jM223039a = C71323b.m223039a(C18515R.color.gradient__6, interfaceC3048aMo12172C, 0);
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2774l3.m10993a(C3519q2.m15206a(C3080h.m12843a(C1998d1.m7348k(companion, c18518c.m48120B5(interfaceC3048aMo12172C, i18)), C2329e.m8720d(c18518c.m48329c1(interfaceC3048aMo12172C, i18))), "ImageCounter"), null, jM223039a, 0L, null, 0.0f, C76975c.m241308e(-51202938, true, new c(trigger, tracking, iconFragment, i14, i15), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1572864, 58);
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zh1.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87354l.m274359n(i14, i15, trigger, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: n */
    public static final Unit m274359n(int i14, int i15, ButtonDialogTrigger buttonDialogTrigger, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274358m(i14, i15, buttonDialogTrigger, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00c3  */
    /* renamed from: o */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274360o(@org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<yh1.LXGalleryDataModel> r8, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function4<? super tz2.InterfaceC74590v, ? super java.lang.Integer, ? super ke.ClientSideAnalytics, ? super ke.ClientSideAnalytics, kotlin.Unit> r9, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r10, androidx.compose.runtime.InterfaceC3048a r11, final int r12) {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh1.C87354l.m274360o(uz2.d, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int):void");
    }

    /* renamed from: p */
    public static final Unit m274361p(AbstractC76863d abstractC76863d, Function4 function4, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274360o(abstractC76863d, function4, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m274362q(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-405606959);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-405606959, i14, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ImageLoadingSkeleton (ActivityImageGalleryComponent.kt:299)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            C60875j.m190233i(C2043r1.m7573h(C2043r1.m7574i(C3519q2.m15206a(C1998d1.m7350m(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i15), 1, null), "ImageGalleryLoading"), c18518c.m48255S4(interfaceC3048aMo12172C, i15)), 0.0f, 1, null), null, 0.0f, 0.0f, 0.0f, null, true, null, interfaceC3048aMo12172C, 1572864, 190);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zh1.c
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87354l.m274363r(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m274363r(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274362q(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m274364s(@NotNull final CarousalItem item, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onGalleryAction, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onGalleryAction, "onGalleryAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-459151627);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(item) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onGalleryAction) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-459151627, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ItemContent (ActivityImageGalleryComponent.kt:197)");
            }
            final EgdsMediaCarouselItem.OnImage media = item.getMedia();
            Context context = (Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g());
            InterfaceC29139e interfaceC29139e = (InterfaceC29139e) interfaceC3048aMo12172C.mo12231e(C21585p.m63429j());
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(1329545250);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(media) | interfaceC3048aMo12172C.mo12203Q(context) | interfaceC3048aMo12172C.mo12203Q(interfaceC29139e);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new d(media, context, interfaceC29139e, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            AbstractC62205g.FillMaxWidth fillMaxWidth = new AbstractC62205g.FillMaxWidth(0.0f, 1, null);
            String url = media != null ? media.getUrl() : null;
            AbstractC62206h.Remote remote = new AbstractC62206h.Remote(url == null ? "" : url, false, null, false, 14, null);
            String description = media != null ? media.getDescription() : null;
            String str = description != null ? description : "";
            EnumC62199a enumC62199a = EnumC62199a.f247569f;
            String str2 = str;
            EnumC62201c enumC62201c = EnumC62201c.f247587e;
            interfaceC3048aMo12172C.mo12271u(1329562941);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(media) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 896) == 256);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: zh1.h
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87354l.m274365t(media, onGalleryAction, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18399a0.m45666b(remote, null, str2, fillMaxWidth, enumC62199a, null, enumC62201c, 0, false, (Function0) objMo12199O2, null, null, null, interfaceC3048a2, 1597440, 0, 7586);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zh1.i
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87354l.m274366u(item, tracking, onGalleryAction, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m274365t(EgdsMediaCarouselItem.OnImage onImage, Function0 function0, InterfaceC74590v interfaceC74590v) {
        EgdsMediaCarouselItem.ThumbnailClickAnalytics thumbnailClickAnalytics;
        ClientSideAnalytics clientSideAnalytics;
        if (onImage != null && (thumbnailClickAnalytics = onImage.getThumbnailClickAnalytics()) != null && (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) != null) {
            String referrerId = clientSideAnalytics.getReferrerId();
            vr0 eventType = clientSideAnalytics.getEventType();
            InterfaceC74590v.a.m234672f(interfaceC74590v, referrerId, clientSideAnalytics.getLinkName(), eventType != null ? eventType.name() : null, null, 8, null);
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final Unit m274366u(CarousalItem carousalItem, InterfaceC74590v interfaceC74590v, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m274364s(carousalItem, interfaceC74590v, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0192  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274367v(@org.jetbrains.annotations.NotNull final yh1.LXGalleryDataHelper r10, md0.ContextInput r11, @org.jetbrains.annotations.NotNull zh1.C87361s r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 410
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh1.C87354l.m274367v(yh1.e, md0.u40, zh1.s, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: w */
    public static final AbstractC76863d<LXGalleryDataModel> m274368w(InterfaceC53426d3<? extends AbstractC76863d<LXGalleryDataModel>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: x */
    public static final Unit m274369x(LXGalleryDataHelper lXGalleryDataHelper, ContextInput contextInput, C87361s c87361s, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m274367v(lXGalleryDataHelper, contextInput, c87361s, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m274370y(final int i14, final int i15, final Integer num, InterfaceC3048a interfaceC3048a, final int i16) {
        int i17;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(51286770);
        if ((i16 & 6) == 0) {
            i17 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i16;
        } else {
            i17 = i16;
        }
        if ((i16 & 48) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12283y(i15) ? 32 : 16;
        }
        if ((i16 & 384) == 0) {
            i17 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(51286770, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.PagerDotsComponent (ActivityImageGalleryComponent.kt:178)");
            }
            Modifier modifierM7573h = C2043r1.m7573h(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12802e(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7573h);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C30568m.m91230m(i14, num, i15, null, 0, 0L, 0L, interfaceC3048aMo12172C, (i17 & 14) | ((i17 >> 3) & 112) | ((i17 << 3) & 896), Constants.SWIPE_MIN_DISTANCE);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: zh1.g
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C87354l.m274371z(i14, i15, num, i16, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m274371z(int i14, int i15, Integer num, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274370y(i14, i15, num, interfaceC3048a, C53512x1.m167679a(i16 | 1));
        return Unit.f159932a;
    }
}
