package vv1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.productdetails.presentation.ProductDetailsIdentifiers;
import com.expediagroup.egds.components.core.composables.C18432h;
import du3.C23268a;
import java.util.List;
import ke.ClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p699wb.SduiInlineNotificationQuery;
import qr1.C62963h;
import re.SduiInlineNotification;
import re.SduiNotificationAction;
import re.SduiNotificationIcon;
import re.SduiNotificationPhrase;
import s72.C68042r;
import tc3.EnumC72099c;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import wb3.AbstractC79138a;
import wb3.AbstractC79142e;
import wb3.EGDSBannerLink;
import wb3.EnumC79139b;
import wb3.EnumC79141d;
import xv3.InterfaceC84103o0;

/* compiled from: InlineNotificationBanner.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aJ\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0007¢\u0006\u0004\b\f\u0010\r\u001aX\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001aD\u0010\u0017\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u0005H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aL\u0010\u001c\u001a\u00020\n2!\u0010\u000b\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00052\u0006\u0010\u0019\u001a\u00020\u00062\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "Luz2/d;", "Lwb/c1$b;", "result", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "url", "", "onLinkClick", "e", "(Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "g", "(Ltz2/v;Ltz2/u;Landroidx/compose/ui/Modifier;Luz2/d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lre/kc0;", "sduiInlineNotification", "Lwb3/a;", "j", "(Lre/kc0;Ltz2/v;Lkotlin/jvm/functions/Function1;)Lwb3/a;", "uri", "Lre/gd0$a;", "asAnalytics", "l", "(Lkotlin/jvm/functions/Function1;Ljava/lang/String;Lre/gd0$a;Ltz2/v;)V", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: vv1.f */
/* loaded from: classes18.dex */
public final class C78436f {

    /* compiled from: InlineNotificationBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customer.notifications.inline.InlineNotificationBannerKt$InlineNotificationBannerUI$1$1", m123675f = "InlineNotificationBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vv1.f$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f321302d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f321303e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74589u interfaceC74589u, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f321303e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f321303e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f321302d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C74588t.m234663a(this.f321303e, new AbstractC74587s.Hidden(ProductDetailsIdentifiers.TEST_TAG_INLINE_NOTIFICATION_BANNER, "body and text empty", null, 4, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: InlineNotificationBanner.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customer.notifications.inline.InlineNotificationBannerKt$InlineNotificationBannerUI$3$1", m123675f = "InlineNotificationBanner.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: vv1.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f321304d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f321305e;

        /* renamed from: f */
        public final /* synthetic */ SduiNotificationAction.OnNotificationAnalytics f321306f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f321307g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, SduiNotificationAction.OnNotificationAnalytics onNotificationAnalytics, InterfaceC74589u interfaceC74589u, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f321305e = interfaceC74590v;
            this.f321306f = onNotificationAnalytics;
            this.f321307g = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f321305e, this.f321306f, this.f321307g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f321304d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v.a.m234672f(this.f321305e, this.f321306f.getReferrerId(), this.f321306f.getDescription(), null, null, 12, null);
            C74588t.m234663a(this.f321307g, new AbstractC74587s.Visible(ProductDetailsIdentifiers.TEST_TAG_INLINE_NOTIFICATION_BANNER, null, 2, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x00e8  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m246296e(androidx.compose.p019ui.Modifier r9, @org.jetbrains.annotations.NotNull final uz2.AbstractC76863d<p699wb.SduiInlineNotificationQuery.Data> r10, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r11, androidx.compose.runtime.InterfaceC3048a r12, final int r13, final int r14) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: vv1.C78436f.m246296e(androidx.compose.ui.Modifier, uz2.d, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m246297f(Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m246296e(modifier, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final void m246298g(final InterfaceC74590v interfaceC74590v, final InterfaceC74589u interfaceC74589u, final Modifier modifier, final AbstractC76863d<SduiInlineNotificationQuery.Data> abstractC76863d, final Function1<? super String, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC74590v interfaceC74590v2;
        List<SduiInlineNotification.RevealAction> listM201222i;
        SduiInlineNotification.RevealAction revealAction;
        SduiNotificationAction sduiNotificationAction;
        SduiInlineNotification.Icon1 icon;
        List<SduiInlineNotification.Body> listM201215b;
        SduiInlineNotification.Body body;
        SduiNotificationPhrase sduiNotificationPhrase;
        List<SduiNotificationPhrase.Item> listM202080e;
        SduiNotificationPhrase.Item item;
        SduiInlineNotification.Title title;
        SduiNotificationPhrase sduiNotificationPhrase2;
        List<SduiNotificationPhrase.Item> listM202080e2;
        SduiNotificationPhrase.Item item2;
        SduiInlineNotificationQuery.Notification notification;
        SduiInlineNotificationQuery.InlineNotification inlineNotification;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(981715097);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= (i14 & 4096) == 0 ? interfaceC3048aMo12172C.mo12268t(abstractC76863d) : interfaceC3048aMo12172C.mo12203Q(abstractC76863d) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC74590v2 = interfaceC74590v;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(981715097, i15, -1, "com.eg.shareduicomponents.customer.notifications.inline.InlineNotificationBannerUI (InlineNotificationBanner.kt:66)");
            }
            SduiInlineNotificationQuery.Data dataMo240752a = abstractC76863d.mo240752a();
            SduiInlineNotification sduiInlineNotification = (dataMo240752a == null || (notification = dataMo240752a.getNotification()) == null || (inlineNotification = notification.getInlineNotification()) == null) ? null : inlineNotification.getSduiInlineNotification();
            String text = (sduiInlineNotification == null || (title = sduiInlineNotification.getTitle()) == null || (sduiNotificationPhrase2 = title.getSduiNotificationPhrase()) == null || (listM202080e2 = sduiNotificationPhrase2.m202080e()) == null || (item2 = (SduiNotificationPhrase.Item) CollectionsKt.firstOrNull(listM202080e2)) == null) ? null : item2.getText();
            String text2 = (sduiInlineNotification == null || (listM201215b = sduiInlineNotification.m201215b()) == null || (body = (SduiInlineNotification.Body) CollectionsKt.firstOrNull(listM201215b)) == null || (sduiNotificationPhrase = body.getSduiNotificationPhrase()) == null || (listM202080e = sduiNotificationPhrase.m202080e()) == null || (item = (SduiNotificationPhrase.Item) CollectionsKt.firstOrNull(listM202080e)) == null) ? null : item.getText();
            SduiNotificationIcon sduiNotificationIcon = (sduiInlineNotification == null || (icon = sduiInlineNotification.getIcon()) == null) ? null : icon.getSduiNotificationIcon();
            SduiNotificationAction.OnNotificationAnalytics onNotificationAnalytics = (sduiInlineNotification == null || (listM201222i = sduiInlineNotification.m201222i()) == null || (revealAction = (SduiInlineNotification.RevealAction) CollectionsKt.firstOrNull(listM201222i)) == null || (sduiNotificationAction = revealAction.getSduiNotificationAction()) == null) ? null : sduiNotificationAction.getOnNotificationAnalytics();
            interfaceC3048aMo12172C.mo12271u(1408524750);
            if (text2 == null || StringsKt.m130339n0(text2)) {
                if (text == null || StringsKt.m130339n0(text)) {
                    Boolean bool = Boolean.TRUE;
                    interfaceC3048aMo12172C.mo12271u(1408528976);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                    Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new a(interfaceC74589u, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(bool, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                    InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
                    if (interfaceC53450i2Mo12181F != null) {
                        interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: vv1.c
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return C78436f.m246299h(interfaceC74590v, interfaceC74589u, modifier, abstractC76863d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
            }
            interfaceC74590v2 = interfaceC74590v;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1408539441);
            if (onNotificationAnalytics != null) {
                String referrerId = onNotificationAnalytics.getReferrerId();
                interfaceC3048aMo12172C.mo12271u(1408542008);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v2) | interfaceC3048aMo12172C.mo12268t(onNotificationAnalytics) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new b(interfaceC74590v2, onNotificationAnalytics, interfaceC74589u, null);
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                C90423g0.m167427g(referrerId, (Function2) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            if (text2 == null) {
                text2 = "";
            }
            String str = text2;
            String token = sduiNotificationIcon != null ? sduiNotificationIcon.getToken() : null;
            interfaceC3048aMo12172C.mo12271u(1408551313);
            Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
            interfaceC3048aMo12172C.mo12262r();
            C18432h.m45947j(modifier.then(C3519q2.m15206a(Modifier.INSTANCE, ProductDetailsIdentifiers.TEST_TAG_INLINE_NOTIFICATION_BANNER)), new AbstractC79142e.b(EnumC79139b.f325966e), text, str, numM195972m, m246301j(sduiInlineNotification, interfaceC74590v2, function1), EnumC79141d.f325972e, interfaceC3048aMo12172C, (AbstractC79142e.b.f325980c << 3) | 1572864, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F2 = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F2 != null) {
            final InterfaceC74590v interfaceC74590v3 = interfaceC74590v2;
            interfaceC53450i2Mo12181F2.mo12535a(new Function2() { // from class: vv1.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C78436f.m246300i(interfaceC74590v3, interfaceC74589u, modifier, abstractC76863d, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m246299h(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246298g(interfaceC74590v, interfaceC74589u, modifier, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m246300i(InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Modifier modifier, AbstractC76863d abstractC76863d, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m246298g(interfaceC74590v, interfaceC74589u, modifier, abstractC76863d, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final AbstractC79138a m246301j(SduiInlineNotification sduiInlineNotification, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1) {
        List<SduiInlineNotification.Action1> listM201249b;
        SduiInlineNotification.Action1 action1;
        SduiNotificationAction sduiNotificationAction;
        SduiInlineNotification.Link link;
        SduiInlineNotification.Uri1 uri;
        SduiInlineNotification.Link link2;
        List<SduiInlineNotification.Link> listM201220g = sduiInlineNotification.m201220g();
        final SduiNotificationAction.OnNotificationAnalytics onNotificationAnalytics = null;
        String text = (listM201220g == null || (link2 = (SduiInlineNotification.Link) CollectionsKt.firstOrNull(listM201220g)) == null) ? null : link2.getText();
        List<SduiInlineNotification.Link> listM201220g2 = sduiInlineNotification.m201220g();
        final String value = (listM201220g2 == null || (link = (SduiInlineNotification.Link) CollectionsKt.firstOrNull(listM201220g2)) == null || (uri = link.getUri()) == null) ? null : uri.getValue();
        if (text == null || text.length() == 0 || value == null || value.length() == 0) {
            return null;
        }
        SduiInlineNotification.Link link3 = (SduiInlineNotification.Link) CollectionsKt.firstOrNull(sduiInlineNotification.m201220g());
        if (link3 != null && (listM201249b = link3.m201249b()) != null && (action1 = (SduiInlineNotification.Action1) CollectionsKt.firstOrNull(listM201249b)) != null && (sduiNotificationAction = action1.getSduiNotificationAction()) != null) {
            onNotificationAnalytics = sduiNotificationAction.getOnNotificationAnalytics();
        }
        return new AbstractC79138a.Link(new EGDSBannerLink(text, EnumC72099c.f289050d, new Function0() { // from class: vv1.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C78436f.m246302k(function1, value, onNotificationAnalytics, interfaceC74590v);
            }
        }));
    }

    /* renamed from: k */
    public static final Unit m246302k(Function1 function1, String str, SduiNotificationAction.OnNotificationAnalytics onNotificationAnalytics, InterfaceC74590v interfaceC74590v) {
        m246303l(function1, str, onNotificationAnalytics, interfaceC74590v);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m246303l(Function1<? super String, Unit> function1, String str, SduiNotificationAction.OnNotificationAnalytics onNotificationAnalytics, InterfaceC74590v interfaceC74590v) {
        String description;
        if (onNotificationAnalytics != null && (description = onNotificationAnalytics.getDescription()) != null) {
            C68042r.m213549l(interfaceC74590v, new ClientSideAnalytics(description, onNotificationAnalytics.getReferrerId(), null));
        }
        function1.invoke(str);
    }
}
