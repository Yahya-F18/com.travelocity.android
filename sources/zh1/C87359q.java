package zh1;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsMediaCarouselItem;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.vr0;
import okhttp3.internal.p482ws.WebSocketProtocol;
import tz2.InterfaceC74590v;
import yh1.ButtonDialogTrigger;
import yh1.CarousalItem;
import yh1.ThumbnailDialog;
import zh1.C87359q;

/* compiled from: ActivityImageGalleryFullScreen.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0083\u0001\u0010\u0010\u001a\u00020\f2\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\t\u001a\u0004\u0018\u00010\u00072(\u0010\r\u001a$\u0012\u0004\u0012\u00020\u000b\u0012\u0004\u0012\u00020\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0012\u0004\u0012\u00020\f0\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\f0\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, m122960d2 = {"", "Lyh1/b;", "carouselData", "", "startIndex", "Lyh1/i;", "thumbnail", "Lke/l;", "leftAnalytics", "rightAnalytics", "Lkotlin/Function4;", "Ltz2/v;", "", "trackOnSwipe", "Lkotlin/Function1;", "updateCurrentIndex", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/util/List;ILyh1/i;Lke/l;Lke/l;Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zh1.q */
/* loaded from: classes18.dex */
public final class C87359q {

    /* compiled from: ActivityImageGalleryFullScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zh1.q$a */
    public static final class a implements Function5<CarousalItem, CarousalItem, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC74590v f361677d;

        /* renamed from: e */
        public final /* synthetic */ List<CarousalItem> f361678e;

        public a(InterfaceC74590v interfaceC74590v, List<CarousalItem> list) {
            this.f361677d = interfaceC74590v;
            this.f361678e = list;
        }

        /* renamed from: h */
        public static final Unit m274389h(List list, InterfaceC74590v interfaceC74590v) {
            InterfaceC74590v interfaceC74590v2;
            EgdsMediaCarouselItem.ThumbnailClickAnalytics thumbnailClickAnalytics;
            ClientSideAnalytics clientSideAnalytics;
            Iterator it = list.iterator();
            while (it.hasNext()) {
                EgdsMediaCarouselItem.OnImage media = ((CarousalItem) it.next()).getMedia();
                if (media == null || (thumbnailClickAnalytics = media.getThumbnailClickAnalytics()) == null || (clientSideAnalytics = thumbnailClickAnalytics.getClientSideAnalytics()) == null) {
                    interfaceC74590v2 = interfaceC74590v;
                } else {
                    String referrerId = clientSideAnalytics.getReferrerId();
                    vr0 eventType = clientSideAnalytics.getEventType();
                    String strName = eventType != null ? eventType.name() : null;
                    interfaceC74590v2 = interfaceC74590v;
                    InterfaceC74590v.a.m234672f(interfaceC74590v2, referrerId, clientSideAnalytics.getLinkName(), strName, null, 8, null);
                }
                interfaceC74590v = interfaceC74590v2;
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m274390g(CarousalItem item, CarousalItem carousalItem, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(item, "item");
            if (C3049b.m12463J()) {
                C3049b.m12472S(500806042, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryFullScreen.<anonymous> (ActivityImageGalleryFullScreen.kt:35)");
            }
            InterfaceC74590v interfaceC74590v = this.f361677d;
            interfaceC3048a.mo12271u(-648084961);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f361678e) | interfaceC3048a.mo12203Q(this.f361677d);
            final List<CarousalItem> list = this.f361678e;
            final InterfaceC74590v interfaceC74590v2 = this.f361677d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: zh1.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C87359q.a.m274389h(list, interfaceC74590v2);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C87354l.m274364s(item, interfaceC74590v, (Function0) objMo12199O, interfaceC3048a, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function5
        public /* bridge */ /* synthetic */ Unit invoke(CarousalItem carousalItem, CarousalItem carousalItem2, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m274390g(carousalItem, carousalItem2, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: ActivityImageGalleryFullScreen.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: zh1.q$b */
    public static final class b implements Function6<InterfaceC2021k, Integer, Integer, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function4<InterfaceC74590v, Integer, ClientSideAnalytics, ClientSideAnalytics, Unit> f361679d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f361680e;

        /* renamed from: f */
        public final /* synthetic */ ClientSideAnalytics f361681f;

        /* renamed from: g */
        public final /* synthetic */ ClientSideAnalytics f361682g;

        /* renamed from: h */
        public final /* synthetic */ ButtonDialogTrigger f361683h;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function4<? super InterfaceC74590v, ? super Integer, ? super ClientSideAnalytics, ? super ClientSideAnalytics, Unit> function4, InterfaceC74590v interfaceC74590v, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, ButtonDialogTrigger buttonDialogTrigger) {
            this.f361679d = function4;
            this.f361680e = interfaceC74590v;
            this.f361681f = clientSideAnalytics;
            this.f361682g = clientSideAnalytics2;
            this.f361683h = buttonDialogTrigger;
        }

        /* renamed from: a */
        public final void m274391a(InterfaceC2021k EgdsCarouselWithCustomOverlay, int i14, int i15, Integer num, InterfaceC3048a interfaceC3048a, int i16) {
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
            if ((i17 & 8337) == 8336 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2125855507, i17, -1, "com.eg.shareduicomponents.activities.lx.pdp.imageGallery.presentation.ActivityImageGalleryFullScreen.<anonymous> (ActivityImageGalleryFullScreen.kt:51)");
            }
            this.f361679d.invoke(this.f361680e, Integer.valueOf(i14), this.f361681f, this.f361682g);
            C87354l.m274358m(i14, i15, this.f361683h, interfaceC3048a, (i17 >> 3) & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function6
        /* renamed from: p */
        public /* bridge */ /* synthetic */ Unit mo10115p(InterfaceC2021k interfaceC2021k, Integer num, Integer num2, Integer num3, InterfaceC3048a interfaceC3048a, Integer num4) {
            m274391a(interfaceC2021k, num.intValue(), num2.intValue(), num3, interfaceC3048a, num4.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:105:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0118  */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m274385c(final java.util.List<yh1.CarousalItem> r16, int r17, @org.jetbrains.annotations.NotNull final yh1.ThumbnailDialog r18, final ke.ClientSideAnalytics r19, final ke.ClientSideAnalytics r20, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function4<? super tz2.InterfaceC74590v, ? super java.lang.Integer, ? super ke.ClientSideAnalytics, ? super ke.ClientSideAnalytics, kotlin.Unit> r21, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zh1.C87359q.m274385c(java.util.List, int, yh1.i, ke.l, ke.l, kotlin.jvm.functions.Function4, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: d */
    public static final Unit m274386d(List list, int i14, ThumbnailDialog thumbnailDialog, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, Function4 function4, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274385c(list, i14, thumbnailDialog, clientSideAnalytics, clientSideAnalytics2, function4, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }

    /* renamed from: e */
    public static final Unit m274387e(List list, int i14, ThumbnailDialog thumbnailDialog, ClientSideAnalytics clientSideAnalytics, ClientSideAnalytics clientSideAnalytics2, Function4 function4, Function1 function1, int i15, int i16, InterfaceC3048a interfaceC3048a, int i17) {
        m274385c(list, i14, thumbnailDialog, clientSideAnalytics, clientSideAnalytics2, function4, function1, interfaceC3048a, C53512x1.m167679a(i15 | 1), i16);
        return Unit.f159932a;
    }
}
