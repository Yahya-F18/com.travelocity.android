package kotlin;

import android.content.res.Resources;
import androidx.compose.animation.C1802b;
import androidx.compose.animation.C1827n;
import androidx.compose.animation.C1836s;
import androidx.compose.animation.InterfaceC1804c;
import androidx.compose.animation.InterfaceC1809e;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.lazy.C2080b;
import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.foundation.lazy.InterfaceC2252x;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3244y0;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.components.core.composables.C18400a1;
import com.expediagroup.egds.components.core.composables.C18439k0;
import com.expediagroup.egds.components.core.composables.EGDSTypographyAttributes;
import com.expediagroup.egds.tokens.C18518c;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import du3.C23268a;
import io.ably.lib.transport.Defaults;
import iz2.InterfaceC35841c;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.C53423d0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53473n2;
import kotlin.C53493s2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.C90423g0;
import kotlin.C90430q0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import ly1.C45611a1;
import ly1.C45616c0;
import ly1.C45622e0;
import ly1.C45670z0;
import ly1.LoginResultHandler;
import md3.AbstractC52077e;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42769r;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p692w4.AbstractC78835a;
import p709wm.AddDestinationToWishlistMutation;
import p709wm.DeleteDestinationFromWishlistMutation;
import p709wm.DestinationsGalleryQuery;
import p709wm.ExploreGuidesByFiltersQuery;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vq1.C78233p;
import vq1.ComposableSize;
import xv3.InterfaceC84103o0;

/* compiled from: DestinationGalleryFiltersContainer.kt */
@Metadata(m122959d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a©\u0001\u0010\u0014\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u00052\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\b\b\u0002\u0010\f\u001a\u00020\u000b2!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b\u0014\u0010\u0015\u001a£\u0001\u0010\u001c\u001a\u00020\u00022\u0006\u0010\u0016\u001a\u00020\t2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00172\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002!\u0010\u0013\u001a\u001d\u0012\u0013\u0012\u00110\u0001¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0012\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a¶\u0001\u0010'\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010\u001f\u001a\u00020\u001e2\b\u0010!\u001a\u0004\u0018\u00010 2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\"0\u00072\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0016\b\u0002\u0010&\u001a\u0010\u0012\u0004\u0012\u00020\u0018\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b'\u0010(\u001aC\u0010.\u001a\u00020\u00022\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001a2\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u00172\u000e\u0010-\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)H\u0003¢\u0006\u0004\b.\u0010/\u001a\u008c\u0001\u00102\u001a\u00020\u00022\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020*0)0\u00172\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\"0\u00072\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u00101\u001a\u0002002!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b2\u00103\u001a\u0086\u0001\u00107\u001a\u00020\u00022\f\u00104\u001a\b\u0012\u0004\u0012\u00020*0)2\u0018\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00180\"0\u00072\u0006\u0010%\u001a\u00020$2\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u00106\u001a\u0002052!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\r¢\u0006\f\b\u000e\u0012\b\b\u000f\u0012\u0004\b\b(\u0010\u0012\u0004\u0012\u00020\u00020\u00002\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b7\u00108\u001a1\u0010<\u001a\u00020\u00022\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090)2\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0007¢\u0006\u0004\b<\u0010=\u001a\u0017\u0010?\u001a\u00020\u00022\u0006\u0010>\u001a\u00020\u0001H\u0003¢\u0006\u0004\b?\u0010@\u001aG\u0010D\u001a\u00020\u00022\u0006\u0010B\u001a\u00020A2\f\u0010:\u001a\b\u0012\u0004\u0012\u0002090)2\f\u0010C\u001a\b\u0012\u0004\u0012\u00020A0\u00172\u0012\u0010;\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\u0003¢\u0006\u0004\bD\u0010E\u001a/\u0010H\u001a\b\u0012\u0004\u0012\u00020*0)2\u000e\u0010F\u001a\n\u0012\u0004\u0012\u00020,\u0018\u00010)2\b\u0010G\u001a\u0004\u0018\u00010\u0001H\u0002¢\u0006\u0004\bH\u0010I¨\u0006Q²\u0006\u0016\u0010K\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010J\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\u0016\u0010M\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010L\u0018\u00010\b8\nX\u008a\u0084\u0002²\u0006\f\u0010N\u001a\u00020\u00188\nX\u008a\u0084\u0002²\u0006\f\u00101\u001a\u0002008\nX\u008a\u0084\u0002²\u0006\u000e\u0010O\u001a\u00020A8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010P\u001a\u00020A8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function1;", "", "", "onCategoryClick", "onTravelGuideClick", "Lkotlin/Function0;", "onToolbarClick", "Ln0/d3;", "Luz2/d;", "Lwm/m$e;", "state", "Liz2/c;", "forceRefresh", "Lly1/l0;", "Lkotlin/ParameterName;", "name", "onLoginResult", "onLoginFlow", "deeplink", "onToastAction", "O", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Ln0/d3;Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "data", "Ln0/i1;", "", "isHeadingVisible", "Ltz2/v;", "tracking", "T", "(Lwm/m$e;Ln0/i1;Liz2/c;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwm/m$g;", "exploreAllGuides", "Lwm/m$f;", "discoverDestinations", "", "savedDestinations", "Lly1/z0;", "wishlistViewModel", "onHeadingVisibilityChanged", "B", "(Ltz2/v;Lwm/m$g;Lwm/m$f;Ln0/d3;Lly1/z0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "", "Lwm/k$e;", "dataList", "Lwm/m$i;", "guides", "C", "(Lwm/m$g;Ltz2/v;Ln0/i1;Ljava/util/List;Landroidx/compose/runtime/a;I)V", "", "alpha", "c0", "(Ln0/i1;Ln0/d3;Lly1/z0;Lkotlin/jvm/functions/Function1;FLkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;I)V", "cards", "Landroidx/compose/ui/Modifier;", "modifier", "Z", "(Ljava/util/List;Ln0/d3;Lly1/z0;Lkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;I)V", "Lwm/m$h;", "pillsList", "onFilterList", "y", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "heading", "f0", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "position", "selected", Defaults.ABLY_VERSION_PARAM, "(ILjava/util/List;Ln0/i1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "list", "filterId", "k0", "(Ljava/util/List;Ljava/lang/String;)Ljava/util/List;", "Lwm/b$b;", "deleteMutationState", "Lwm/a$c;", "addMutationState", "enabled", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: oy1.q0, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C90430q0 {

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.q0$a */
    public static final class a implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ List<ExploreGuidesByFiltersQuery.Filter> f234637d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53434f1 f234638e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f234639f;

        /* JADX WARN: Multi-variable type inference failed */
        public a(List<ExploreGuidesByFiltersQuery.Filter> list, InterfaceC53434f1 interfaceC53434f1, Function1<? super String, Unit> function1) {
            this.f234637d = list;
            this.f234638e = interfaceC53434f1;
            this.f234639f = function1;
        }

        /* renamed from: a */
        public final void m184760a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 48) == 0) {
                i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
            }
            if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(495193253, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFilterPills.<anonymous>.<anonymous>.<anonymous> (DestinationGalleryFiltersContainer.kt:405)");
            }
            C90430q0.m184755v(i14, this.f234637d, this.f234638e, this.f234639f, interfaceC3048a, ((i15 >> 3) & 14) | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m184760a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFiltersContainerKt$DestinationGalleryFiltersContainer$1$1", m123675f = "DestinationGalleryFiltersContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: oy1.q0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234640d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC35841c f234641e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC35841c interfaceC35841c, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f234641e = interfaceC35841c;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f234641e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234640d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f234641e.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFiltersContainerKt$DestinationGalleryFiltersContent$1$1", m123675f = "DestinationGalleryFiltersContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: oy1.q0$c */
    public static final class c extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f234642d;

        /* renamed from: e */
        public final /* synthetic */ List<ExploreGuidesByFiltersQuery.Guide> f234643e;

        /* renamed from: f */
        public final /* synthetic */ C45670z0 f234644f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List<ExploreGuidesByFiltersQuery.Guide> list, C45670z0 c45670z0, Continuation<? super c> continuation) {
            super(2, continuation);
            this.f234643e = list;
            this.f234644f = c45670z0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new c(this.f234643e, this.f234644f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f234642d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<ExploreGuidesByFiltersQuery.Guide> list = this.f234643e;
            if (list != null) {
                this.f234644f.m143914d4(list);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((c) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.q0$d */
    public static final class d implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f234645d;

        /* renamed from: e */
        public final /* synthetic */ ExploreGuidesByFiltersQuery.ExploreGuides f234646e;

        /* renamed from: f */
        public final /* synthetic */ ExploreGuidesByFiltersQuery.DiscoverDestinations f234647f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f234648g;

        /* renamed from: h */
        public final /* synthetic */ C45670z0 f234649h;

        /* renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f234650i;

        /* renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f234651j;

        /* renamed from: k */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f234652k;

        /* renamed from: l */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f234653l;

        /* renamed from: m */
        public final /* synthetic */ InterfaceC35841c f234654m;

        /* JADX WARN: Multi-variable type inference failed */
        public d(InterfaceC74590v interfaceC74590v, ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides, ExploreGuidesByFiltersQuery.DiscoverDestinations discoverDestinations, InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, C45670z0 c45670z0, Function1<? super String, Unit> function1, Function1<? super String, Unit> function12, InterfaceC53449i1<Boolean> interfaceC53449i1, Function1<? super LoginResultHandler, Unit> function13, InterfaceC35841c interfaceC35841c) {
            this.f234645d = interfaceC74590v;
            this.f234646e = exploreGuides;
            this.f234647f = discoverDestinations;
            this.f234648g = interfaceC53426d3;
            this.f234649h = c45670z0;
            this.f234650i = function1;
            this.f234651j = function12;
            this.f234652k = interfaceC53449i1;
            this.f234653l = function13;
            this.f234654m = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m184762h(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            interfaceC53449i1.setValue(Boolean.valueOf(z14));
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184763g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(556408356, i14, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFiltersContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationGalleryFiltersContainer.kt:212)");
            }
            InterfaceC74590v interfaceC74590v = this.f234645d;
            ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides = this.f234646e;
            ExploreGuidesByFiltersQuery.DiscoverDestinations discoverDestinations = this.f234647f;
            InterfaceC53426d3<Map<String, Boolean>> interfaceC53426d3 = this.f234648g;
            C45670z0 c45670z0 = this.f234649h;
            Function1<String, Unit> function1 = this.f234650i;
            Function1<String, Unit> function12 = this.f234651j;
            interfaceC3048a.mo12271u(878706753);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.f234652k);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f234652k;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.r0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.d.m184762h(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90430q0.m184698B(interfaceC74590v, exploreGuides, discoverDestinations, interfaceC53426d3, c45670z0, function1, function12, (Function1) objMo12199O, this.f234653l, this.f234654m, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m184763g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.q0$e */
    public static final class e implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC35841c f234655d;

        public e(InterfaceC35841c interfaceC35841c) {
            this.f234655d = interfaceC35841c;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m184765h(InterfaceC35841c interfaceC35841c) {
            interfaceC35841c.invoke();
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m184766g(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 6) == 0) {
                i14 |= interfaceC3048a.mo12268t(item) ? 4 : 2;
            }
            if ((i14 & 19) == 18 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(303442669, i14, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFiltersContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (DestinationGalleryFiltersContainer.kt:229)");
            }
            Modifier modifierMo7754j = item.mo7754j(Modifier.INSTANCE, 1.0f);
            InterfaceC3070c interfaceC3070cM12799b = InterfaceC3070c.INSTANCE.m12799b();
            final InterfaceC35841c interfaceC35841c = this.f234655d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12799b, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierMo7754j);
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
            interfaceC3048a.mo12271u(-1177072206);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(interfaceC35841c);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: oy1.s0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90430q0.e.m184765h(interfaceC35841c);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C90431u.m184812d((Function0) objMo12199O, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m184766g(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"oy1/q0$f", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: oy1.q0$f */
    public static final class f implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ C45670z0 f234656a;

        public f(C45670z0 c45670z0) {
            this.f234656a = c45670z0;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f234656a.m143910Z3();
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.q0$g */
    public static final class g implements Function4<InterfaceC1804c, List<? extends DestinationsGalleryQuery.Card1>, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<Map<String, Boolean>> f234657d;

        /* renamed from: e */
        public final /* synthetic */ C45670z0 f234658e;

        /* renamed from: f */
        public final /* synthetic */ Function1<String, Unit> f234659f;

        /* renamed from: g */
        public final /* synthetic */ float f234660g;

        /* renamed from: h */
        public final /* synthetic */ Function1<LoginResultHandler, Unit> f234661h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC35841c f234662i;

        /* JADX WARN: Multi-variable type inference failed */
        public g(InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, C45670z0 c45670z0, Function1<? super String, Unit> function1, float f14, Function1<? super LoginResultHandler, Unit> function12, InterfaceC35841c interfaceC35841c) {
            this.f234657d = interfaceC53426d3;
            this.f234658e = c45670z0;
            this.f234659f = function1;
            this.f234660g = f14;
            this.f234661h = function12;
            this.f234662i = interfaceC35841c;
        }

        /* renamed from: a */
        public final void m184767a(InterfaceC1804c AnimatedContent, List<DestinationsGalleryQuery.Card1> it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-972721698, i14, -1, "com.eg.shareduicomponents.destination.gallery.ExploreCategoryPageFiltersCards.<anonymous> (DestinationGalleryFiltersContainer.kt:344)");
            }
            C90430q0.m184722Z(it, this.f234657d, this.f234658e, this.f234659f, C1998d1.m7350m(C3244y0.m13760c(Modifier.INSTANCE, 0.0f, 0.0f, this.f234660g, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0L, null, false, null, 0L, 0L, 0, 131067, null), C18518c.f60317a.m48144E5(interfaceC3048a, C18518c.f60318b), 0.0f, 2, null), this.f234661h, this.f234662i, interfaceC3048a, (i14 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1804c interfaceC1804c, List<? extends DestinationsGalleryQuery.Card1> list, InterfaceC3048a interfaceC3048a, Integer num) {
            m184767a(interfaceC1804c, list, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m184697A(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184758y(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0140  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01aa  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x01ad  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010b  */
    /* renamed from: B */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184698B(final tz2.InterfaceC74590v r19, final p709wm.ExploreGuidesByFiltersQuery.ExploreGuides r20, p709wm.ExploreGuidesByFiltersQuery.DiscoverDestinations r21, final kotlin.InterfaceC53426d3<? extends java.util.Map<java.lang.String, java.lang.Boolean>> r22, final ly1.C45670z0 r23, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r24, final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r25, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r26, final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r27, final iz2.InterfaceC35841c r28, androidx.compose.runtime.InterfaceC3048a r29, final int r30, final int r31) {
        /*
            Method dump skipped, instructions count: 582
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90430q0.m184698B(tz2.v, wm.m$g, wm.m$f, n0.d3, ly1.z0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: C */
    public static final void m184699C(final ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides, final InterfaceC74590v interfaceC74590v, final InterfaceC53449i1<List<DestinationsGalleryQuery.Card1>> interfaceC53449i1, final List<ExploreGuidesByFiltersQuery.Guide> list, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1643203687);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(exploreGuides) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(list) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1643203687, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFilters (DestinationGalleryFiltersContainer.kt:294)");
            }
            interfaceC3048aMo12172C.mo12271u(1430202457);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1430204025);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(0, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i13 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12271u(1430207499);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: oy1.o0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184707K(interfaceC53449i13, interfaceC53449i12, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(companion2, (Function1) objMo12199O3);
            String referrerId = C45622e0.m143742q0(exploreGuides).getReferrerId();
            ComposableSize composableSize = new ComposableSize(m184705I(interfaceC53449i13), m184703G(interfaceC53449i12));
            interfaceC3048aMo12172C.mo12271u(1430218004);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12203Q(exploreGuides);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: oy1.p0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90430q0.m184708L(interfaceC74590v, exploreGuides);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C78233p.m245735z(modifierM14150a, referrerId, composableSize, false, false, false, null, (Function0) objMo12199O4, 60, null), "DestinationGalleryFilterPillsContainer");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            m184734f0(C45622e0.m143674Q0(exploreGuides), interfaceC3048aMo12172C, 0);
            List<ExploreGuidesByFiltersQuery.Filter> listM143679T = C45622e0.m143679T(exploreGuides);
            if (listM143679T == null) {
                listM143679T = C41063f.m123527n();
            }
            interfaceC3048aMo12172C.mo12271u(-823680103);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(list);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function1() { // from class: oy1.w
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184709M(interfaceC53449i1, list, (String) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            m184758y(listM143679T, (Function1) objMo12199O5, interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90430q0.m184710N(exploreGuides, interfaceC74590v, interfaceC53449i1, list, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final boolean m184700D(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: E */
    public static final float m184701E(InterfaceC53426d3<Float> interfaceC53426d3) {
        return interfaceC53426d3.getValue().floatValue();
    }

    /* renamed from: F */
    public static final Unit m184702F(InterfaceC74590v interfaceC74590v, ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides, ExploreGuidesByFiltersQuery.DiscoverDestinations discoverDestinations, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, Function1 function12, Function1 function13, Function1 function14, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184698B(interfaceC74590v, exploreGuides, discoverDestinations, interfaceC53426d3, c45670z0, function1, function12, function13, function14, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final int m184703G(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: H */
    public static final void m184704H(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: I */
    public static final int m184705I(InterfaceC53449i1<Integer> interfaceC53449i1) {
        return interfaceC53449i1.getValue().intValue();
    }

    /* renamed from: J */
    public static final void m184706J(InterfaceC53449i1<Integer> interfaceC53449i1, int i14) {
        interfaceC53449i1.setValue(Integer.valueOf(i14));
    }

    /* renamed from: K */
    public static final Unit m184707K(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, InterfaceC3348w layoutCoordinates) {
        Intrinsics.checkNotNullParameter(layoutCoordinates, "layoutCoordinates");
        m184706J(interfaceC53449i1, C42769r.m134845f(layoutCoordinates.mo14052b()));
        m184704H(interfaceC53449i12, C42769r.m134846g(layoutCoordinates.mo14052b()));
        return Unit.f159932a;
    }

    /* renamed from: L */
    public static final Unit m184708L(InterfaceC74590v interfaceC74590v, ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides) {
        C68042r.m213549l(interfaceC74590v, C45622e0.m143742q0(exploreGuides));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final Unit m184709M(InterfaceC53449i1 interfaceC53449i1, List list, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(m184744k0(list, it));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final Unit m184710N(ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides, InterfaceC74590v interfaceC74590v, InterfaceC53449i1 interfaceC53449i1, List list, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184699C(exploreGuides, interfaceC74590v, interfaceC53449i1, list, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01bf  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0295  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02b1  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:183:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ff  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x014e  */
    /* renamed from: O */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m184711O(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r32, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r34, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p709wm.ExploreGuidesByFiltersQuery.Data>> r35, iz2.InterfaceC35841c r36, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ly1.LoginResultHandler, kotlin.Unit> r37, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r38, androidx.compose.runtime.InterfaceC3048a r39, final int r40, final int r41) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 1108
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90430q0.m184711O(kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, n0.d3, iz2.c, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: P */
    public static final Unit m184712P(Function0 function0, InterfaceC74590v interfaceC74590v) {
        function0.invoke();
        InterfaceC74590v.a.m234672f(interfaceC74590v, "App.TravelGuideGallery.back.interaction", "back button click", MJExtensionShareKt.SHARE_TRIP_EVENT_CLICK, null, 8, null);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m184713Q(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m184714R(boolean z14, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        if (z14) {
            C58976b c58976b = C58976b.f234412a;
            InterfaceC2252x.m8447f(LazyColumn, null, null, c58976b.m184595a(), 3, null);
            InterfaceC2252x.m8446e(LazyColumn, 7, null, null, c58976b.m184596b(), 6, null);
        } else {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C58976b.f234412a.m184597c(), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m184715S(Function1 function1, Function1 function12, Function0 function0, InterfaceC53426d3 interfaceC53426d3, InterfaceC35841c interfaceC35841c, Function1 function13, Function1 function14, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m184711O(function1, function12, function0, interfaceC53426d3, interfaceC35841c, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m184716T(final ExploreGuidesByFiltersQuery.Data data, final InterfaceC53449i1<Boolean> interfaceC53449i1, final InterfaceC35841c interfaceC35841c, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, final Function1<? super String, Unit> function12, final Function1<? super LoginResultHandler, Unit> function13, final Function1<? super String, Unit> function14, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Function1<? super String, Unit> function15;
        int i16;
        final C45670z0 c45670z0;
        boolean z14;
        InterfaceC3048a interfaceC3048a2;
        ExploreGuidesByFiltersQuery.GuidesResponse guidesResponse;
        ExploreGuidesByFiltersQuery.OnExploreGuidesByFilter onExploreGuidesByFilter;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(276820527);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            function15 = function1;
            i15 |= interfaceC3048aMo12172C.mo12203Q(function15) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        } else {
            function15 = function1;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 8388608 : 4194304;
        }
        if ((i15 & 4793491) == 4793490 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(276820527, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFiltersContent (DestinationGalleryFiltersContainer.kt:182)");
            }
            ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides = data.getExploreGuides();
            List<ExploreGuidesByFiltersQuery.Guide> listM252784b = (exploreGuides == null || (guidesResponse = exploreGuides.getGuidesResponse()) == null || (onExploreGuidesByFilter = guidesResponse.getOnExploreGuidesByFilter()) == null) ? null : onExploreGuidesByFilter.m252784b();
            C45611a1 c45611a1 = new C45611a1(C66892f0.m209693r(interfaceC3048aMo12172C, 0), C66892f0.m209693r(interfaceC3048aMo12172C, 0));
            interfaceC3048aMo12172C.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048aMo12172C, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C45670z0.class), interfaceC4101i1M258235a, null, c45611a1, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12221Z();
            final C45670z0 c45670z02 = (C45670z0) abstractC4086d1M258242e;
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-442702715);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(listM252784b) | interfaceC3048aMo12172C.mo12203Q(c45670z02);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new c(listM252784b, c45670z02, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            final InterfaceC53426d3 interfaceC53426d3M167615b = C53493s2.m167615b(c45670z02.m143901J3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b2 = C53493s2.m167615b(c45670z02.m143899F3(), null, interfaceC3048aMo12172C, 0, 1);
            InterfaceC53426d3 interfaceC53426d3M167615b3 = C53493s2.m167615b(c45670z02.m143898E3(), null, interfaceC3048aMo12172C, 0, 1);
            interfaceC3048aMo12172C.mo12271u(-442690057);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c45670z02);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oy1.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184719W(c45670z02, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(unit, (Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM15206a = C3519q2.m15206a(companion, "DestinationCategoryLazyColumn");
            interfaceC3048aMo12172C.mo12271u(1851514902);
            boolean zMo12203Q3 = interfaceC3048aMo12172C.mo12203Q(data) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | interfaceC3048aMo12172C.mo12268t(interfaceC53426d3M167615b) | interfaceC3048aMo12172C.mo12203Q(c45670z02) | ((57344 & i15) == 16384) | ((458752 & i15) == 131072) | ((i15 & 112) == 32) | ((3670016 & i15) == 1048576) | interfaceC3048aMo12172C.mo12203Q(interfaceC35841c);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                i16 = i15;
                final Function1<? super String, Unit> function16 = function15;
                c45670z0 = c45670z02;
                z14 = false;
                Object obj = new Function1() { // from class: oy1.l0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return C90430q0.m184720X(data, interfaceC74590v, interfaceC53426d3M167615b, c45670z0, function16, function12, interfaceC53449i1, function13, interfaceC35841c, (InterfaceC2252x) obj2);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(obj);
                objMo12199O3 = obj;
            } else {
                i16 = i15;
                c45670z0 = c45670z02;
                z14 = false;
            }
            interfaceC3048aMo12172C.mo12262r();
            boolean z15 = z14;
            C2080b.m7739a(modifierM15206a, null, null, false, null, null, null, false, (Function1) objMo12199O3, interfaceC3048aMo12172C, 6, 254);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            Modifier modifierMo7508d = c2024l.mo7508d(companion, companion2.m12799b());
            InterfaceC3321k0 interfaceC3321k0M7207h2 = BoxKt.m7207h(companion2.m12812o(), z15);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a2, z15 ? 1 : 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a2.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a2, modifierMo7508d);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a2.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a2.mo12250n();
            if (interfaceC3048a2.getInserting()) {
                interfaceC3048a2.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a2.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a2);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7207h2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> abstractC76863dM184717U = m184717U(interfaceC53426d3M167615b2);
            AbstractC76863d<AddDestinationToWishlistMutation.Data> abstractC76863dM184718V = m184718V(interfaceC53426d3M167615b3);
            Function0<Unit> function0M143900G3 = c45670z0.m143900G3();
            int i17 = AbstractC76863d.f311893d;
            C45616c0.m143623i(interfaceC74590v, abstractC76863dM184717U, abstractC76863dM184718V, function14, function0M143900G3, interfaceC3048a2, ((i16 >> 9) & 14) | (i17 << 3) | (i17 << 6) | ((i16 >> 12) & 7168), 0);
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C90430q0.m184721Y(data, interfaceC53449i1, interfaceC35841c, interfaceC74590v, function1, function12, function13, function14, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final AbstractC76863d<DeleteDestinationFromWishlistMutation.Data> m184717U(InterfaceC53426d3<? extends AbstractC76863d<DeleteDestinationFromWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: V */
    public static final AbstractC76863d<AddDestinationToWishlistMutation.Data> m184718V(InterfaceC53426d3<? extends AbstractC76863d<AddDestinationToWishlistMutation.Data>> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: W */
    public static final InterfaceC53418c0 m184719W(C45670z0 c45670z0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        return new f(c45670z0);
    }

    /* renamed from: X */
    public static final Unit m184720X(ExploreGuidesByFiltersQuery.Data data, InterfaceC74590v interfaceC74590v, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, Function1 function12, InterfaceC53449i1 interfaceC53449i1, Function1 function13, InterfaceC35841c interfaceC35841c, InterfaceC2252x LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        ExploreGuidesByFiltersQuery.DiscoverDestinations discoverDestinations = data.getDiscoverDestinations();
        ExploreGuidesByFiltersQuery.ExploreGuides exploreGuides = data.getExploreGuides();
        if (discoverDestinations == null || exploreGuides == null) {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(303442669, true, new e(interfaceC35841c)), 3, null);
        } else {
            InterfaceC2252x.m8447f(LazyColumn, null, null, C76975c.m241306c(556408356, true, new d(interfaceC74590v, exploreGuides, discoverDestinations, interfaceC53426d3, c45670z0, function1, function12, interfaceC53449i1, function13, interfaceC35841c)), 3, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m184721Y(ExploreGuidesByFiltersQuery.Data data, InterfaceC53449i1 interfaceC53449i1, InterfaceC35841c interfaceC35841c, InterfaceC74590v interfaceC74590v, Function1 function1, Function1 function12, Function1 function13, Function1 function14, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184716T(data, interfaceC53449i1, interfaceC35841c, interfaceC74590v, function1, function12, function13, function14, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final void m184722Z(final List<DestinationsGalleryQuery.Card1> list, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final C45670z0 c45670z0, final Function1<? super String, Unit> function1, final Modifier modifier, final Function1<? super LoginResultHandler, Unit> function12, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1608283498);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d32 = interfaceC53426d3;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d32) ? 32 : 16;
        }
        C45670z0 c45670z02 = c45670z0;
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z02) ? 256 : 128;
        }
        Function1<? super String, Unit> function13 = function1;
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function13) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        Function1<? super LoginResultHandler, Unit> function14 = function12;
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function14) ? 131072 : 65536;
        }
        InterfaceC35841c interfaceC35841c2 = interfaceC35841c;
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c2) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1608283498, i15, -1, "com.eg.shareduicomponents.destination.gallery.ExploreAllGuidesColumn (DestinationGalleryFiltersContainer.kt:367)");
            }
            interfaceC3048aMo12172C.mo12271u(-1905825234);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.a0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184724a0((InterfaceC77038w) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            Modifier modifierM241498f = C77028m.m241498f(modifier, false, (Function1) objMo12199O, 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM241498f);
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
            boolean z14 = true;
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            interfaceC3048aMo12172C.mo12271u(1313275147);
            int i16 = 0;
            for (Object obj : list) {
                int i17 = i16 + 1;
                if (i16 < 0) {
                    C41063f.m123537x();
                }
                DestinationsGalleryQuery.Card1 card1 = (DestinationsGalleryQuery.Card1) obj;
                boolean z15 = i16 == list.size() + (-1) ? z14 : false;
                int i18 = i15 << 6;
                int i19 = (i18 & 7168) | 48 | (57344 & i18) | ((i15 >> 3) & 458752) | ((i15 << 9) & 3670016) | (i18 & 29360128);
                boolean z16 = z14;
                InterfaceC3048a interfaceC3048a3 = interfaceC3048aMo12172C;
                C59047s2.m184784k(card1, null, z15, interfaceC53426d32, c45670z02, interfaceC35841c2, function13, function14, interfaceC3048a3, i19, 0);
                z14 = z16;
                interfaceC3048aMo12172C = interfaceC3048a3;
                interfaceC53426d32 = interfaceC53426d3;
                c45670z02 = c45670z0;
                function13 = function1;
                function14 = function12;
                interfaceC35841c2 = interfaceC35841c;
                i16 = i17;
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12262r();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C90430q0.m184726b0(list, interfaceC53426d3, c45670z0, function1, modifier, function12, interfaceC35841c, i14, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: a0 */
    public static final Unit m184724a0(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241598D0(semantics, true);
        return Unit.f159932a;
    }

    /* renamed from: b0 */
    public static final Unit m184726b0(List list, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, Modifier modifier, Function1 function12, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184722Z(list, interfaceC53426d3, c45670z0, function1, modifier, function12, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final void m184728c0(InterfaceC53449i1<List<DestinationsGalleryQuery.Card1>> interfaceC53449i1, final InterfaceC53426d3<? extends Map<String, Boolean>> interfaceC53426d3, final C45670z0 c45670z0, final Function1<? super String, Unit> function1, final float f14, final Function1<? super LoginResultHandler, Unit> function12, final InterfaceC35841c interfaceC35841c, InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC53449i1<List<DestinationsGalleryQuery.Card1>> interfaceC53449i12;
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1549097163);
        if ((i14 & 6) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 4 : 2) | i14;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(c45670z0) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12277w(f14) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((599187 & i15) == 599186 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1549097163, i15, -1, "com.eg.shareduicomponents.destination.gallery.ExploreCategoryPageFiltersCards (DestinationGalleryFiltersContainer.kt:330)");
            }
            List<DestinationsGalleryQuery.Card1> value = interfaceC53449i12.getValue();
            interfaceC3048aMo12172C.mo12271u(-1724789853);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: oy1.y
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184730d0((InterfaceC1809e) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C1802b.m6341a(value, null, (Function1) objMo12199O, null, "", null, C76975c.m241308e(-972721698, true, new g(interfaceC53426d3, c45670z0, function1, f14, function12, interfaceC35841c), interfaceC3048aMo12172C, 54), interfaceC3048a2, 1597824, 42);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53449i1<List<DestinationsGalleryQuery.Card1>> interfaceC53449i13 = interfaceC53449i12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90430q0.m184732e0(interfaceC53449i13, interfaceC53426d3, c45670z0, function1, f14, function12, interfaceC35841c, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: d0 */
    public static final C1827n m184730d0(InterfaceC1809e AnimatedContent) {
        Intrinsics.checkNotNullParameter(AnimatedContent, "$this$AnimatedContent");
        return new C1827n(C1836s.m6522o(C76914j.m240974n(TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 0, null, 6, null), 0.0f, 2, null), C1836s.m6524q(C76914j.m240974n(200, 0, null, 6, null), 0.0f, 2, null), 0.0f, null, 12, null);
    }

    /* renamed from: e0 */
    public static final Unit m184732e0(InterfaceC53449i1 interfaceC53449i1, InterfaceC53426d3 interfaceC53426d3, C45670z0 c45670z0, Function1 function1, float f14, Function1 function12, InterfaceC35841c interfaceC35841c, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184728c0(interfaceC53449i1, interfaceC53426d3, c45670z0, function1, f14, function12, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f0 */
    public static final void m184734f0(String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final String str2;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(483181610);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(483181610, i15, -1, "com.eg.shareduicomponents.destination.gallery.GalleryFiltersHeading (DestinationGalleryFiltersContainer.kt:412)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            str2 = str;
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18400a1.m45685a(C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48144E5(interfaceC3048aMo12172C, i16), c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, 0.0f, 12, null), "DiscoverDestinationPillsHeading"), new EGDSTypographyAttributes(str, null, true, null, null, 0, 58, null), AbstractC52077e.g.f208213b, interfaceC3048a2, (EGDSTypographyAttributes.f58720g << 3) | (AbstractC52077e.g.f208222k << 6), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90430q0.m184736g0(str2, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g0 */
    public static final Unit m184736g0(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m184734f0(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: k0 */
    public static final List<DestinationsGalleryQuery.Card1> m184744k0(List<ExploreGuidesByFiltersQuery.Guide> list, String str) {
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            for (ExploreGuidesByFiltersQuery.Guide guide : list) {
                if (guide.m252759b().contains(str == null ? "0" : str)) {
                    arrayList.add(C45622e0.m143746r1(guide.getCard()));
                }
            }
        }
        return arrayList;
    }

    /* renamed from: v */
    public static final void m184755v(final int i14, final List<ExploreGuidesByFiltersQuery.Filter> list, final InterfaceC53449i1<Integer> interfaceC53449i1, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i15) {
        int i16;
        InterfaceC53449i1<Integer> interfaceC53449i12;
        Function1<? super String, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(219793018);
        if ((i15 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12283y(i14) ? 4 : 2) | i15;
        } else {
            i16 = i15;
        }
        if ((i15 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(list) ? 32 : 16;
        }
        if ((i15 & 384) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 256 : 128;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i15 & 3072) == 0) {
            function12 = function1;
            i16 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 2048 : 1024;
        } else {
            function12 = function1;
        }
        if ((i16 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(219793018, i16, -1, "com.eg.shareduicomponents.destination.gallery.CategoryFilterPill (DestinationGalleryFiltersContainer.kt:431)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48112A5(interfaceC3048aMo12172C, i17), 0.0f, 9, null), "DiscoverDestinationPills" + i14);
            String strM143754u0 = C45622e0.m143754u0(list.get(i14));
            boolean z14 = i14 == interfaceC53449i12.getValue().intValue();
            interfaceC3048aMo12172C.mo12271u(1247657132);
            boolean zMo12203Q = ((i16 & 14) == 4) | ((i16 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(list) | ((i16 & 7168) == 2048) | interfaceC3048aMo12172C.mo12203Q(tracking);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                final Function1<? super String, Unit> function13 = function12;
                Function0 function0 = new Function0() { // from class: oy1.f0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90430q0.m184756w(i14, interfaceC53449i1, list, function13, tracking);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(function0);
                objMo12199O = function0;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C18439k0.m46044c(strM143754u0, z14, modifierM15206a, null, null, false, null, false, null, (Function0) objMo12199O, interfaceC3048a2, 0, 504);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.h0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90430q0.m184757x(i14, list, interfaceC53449i1, function1, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: w */
    public static final Unit m184756w(int i14, InterfaceC53449i1 interfaceC53449i1, List list, Function1 function1, InterfaceC74590v interfaceC74590v) {
        String strM143724k0;
        String strM143724k02;
        if (i14 == ((Number) interfaceC53449i1.getValue()).intValue()) {
            ExploreGuidesByFiltersQuery.Filter filter = (ExploreGuidesByFiltersQuery.Filter) CollectionsKt.firstOrNull(list);
            if (filter == null || (strM143724k02 = C45622e0.m143724k0(filter)) == null || ((Number) interfaceC53449i1.getValue()).intValue() != Integer.parseInt(strM143724k02)) {
                ExploreGuidesByFiltersQuery.Filter filter2 = (ExploreGuidesByFiltersQuery.Filter) CollectionsKt.firstOrNull(list);
                interfaceC53449i1.setValue(Integer.valueOf((filter2 == null || (strM143724k0 = C45622e0.m143724k0(filter2)) == null) ? 0 : Integer.parseInt(strM143724k0)));
                ExploreGuidesByFiltersQuery.Filter filter3 = (ExploreGuidesByFiltersQuery.Filter) CollectionsKt.firstOrNull(list);
                String strM143724k03 = filter3 != null ? C45622e0.m143724k0(filter3) : null;
                function1.invoke(strM143724k03 != null ? strM143724k03 : "");
                ExploreGuidesByFiltersQuery.Filter filter4 = (ExploreGuidesByFiltersQuery.Filter) CollectionsKt.firstOrNull(list);
                C68042r.m213549l(interfaceC74590v, filter4 != null ? C45622e0.m143652F0(filter4) : null);
                C68042r.m213549l(interfaceC74590v, C45622e0.m143667N((ExploreGuidesByFiltersQuery.Filter) list.get(i14)));
            }
        } else {
            C68042r.m213549l(interfaceC74590v, C45622e0.m143667N((ExploreGuidesByFiltersQuery.Filter) list.get(((Number) interfaceC53449i1.getValue()).intValue())));
            interfaceC53449i1.setValue(Integer.valueOf(i14));
            String strM143724k04 = C45622e0.m143724k0((ExploreGuidesByFiltersQuery.Filter) list.get(i14));
            function1.invoke(strM143724k04 != null ? strM143724k04 : "");
            C68042r.m213549l(interfaceC74590v, C45622e0.m143652F0((ExploreGuidesByFiltersQuery.Filter) list.get(i14)));
        }
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m184757x(int i14, List list, InterfaceC53449i1 interfaceC53449i1, Function1 function1, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m184755v(i14, list, interfaceC53449i1, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final void m184758y(@NotNull final List<ExploreGuidesByFiltersQuery.Filter> pillsList, @NotNull final Function1<? super String, Unit> onFilterList, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(pillsList, "pillsList");
        Intrinsics.checkNotNullParameter(onFilterList, "onFilterList");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1732092575);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(pillsList) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onFilterList) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1732092575, i15, -1, "com.eg.shareduicomponents.destination.gallery.DestinationGalleryFilterPills (DestinationGalleryFiltersContainer.kt:393)");
            }
            interfaceC3048aMo12172C.mo12271u(-597093277);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53473n2.m167575a(0);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53434f1 interfaceC53434f1 = (InterfaceC53434f1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            Modifier.Companion companion2 = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i16 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion2, 0.0f, 0.0f, 0.0f, c18518c.m48517z5(interfaceC3048aMo12172C, i16), 7, null), "DiscoverDestinationPillsCarousel");
            InterfaceC2006f1 interfaceC2006f1M7342e = C1998d1.m7342e(c18518c.m48144E5(interfaceC3048aMo12172C, i16), 0.0f, c18518c.m48128C5(interfaceC3048aMo12172C, i16), 0.0f, 10, null);
            interfaceC3048aMo12172C.mo12271u(-597083193);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(pillsList) | ((i15 & 112) == 32);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: oy1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90430q0.m184759z(pillsList, interfaceC53434f1, onFilterList, (InterfaceC2252x) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C2080b.m7740b(modifierM15206a, null, interfaceC2006f1M7342e, false, null, null, null, false, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, Constants.SWIPE_THRESHOLD_VELOCITY);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: oy1.d0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C90430q0.m184697A(pillsList, onFilterList, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m184759z(List list, InterfaceC53434f1 interfaceC53434f1, Function1 function1, InterfaceC2252x LazyRow) {
        Intrinsics.checkNotNullParameter(LazyRow, "$this$LazyRow");
        if (!list.isEmpty()) {
            InterfaceC2252x.m8446e(LazyRow, list.size(), null, null, C76975c.m241306c(495193253, true, new a(list, interfaceC53434f1, function1)), 6, null);
        }
        return Unit.f159932a;
    }
}
