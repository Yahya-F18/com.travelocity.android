package fa2;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import i92.C33921a;
import i92.C33925e;
import java.util.Iterator;
import java.util.List;
import ke.ClientSideAnalytics;
import ke.HttpURI;
import ke.UiLinkAction;
import ke.Uri;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import l92.C43319j;
import md0.ResidencyDetailsInput;
import md0.m53;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import p390ku.InsurtechActionFragment;
import p390ku.InsurtechButtonFragment;
import p390ku.InsurtechGenericAction;
import p390ku.InsurtechResourceLinkActionFragment;
import p716wu.InsurtechPageMessagingCard;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;
import y82.C85068u;

/* compiled from: PostPurchaseErrorScreen.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aO\u0010\f\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\f\u0010\r\u001a'\u0010\u000e\u001a\u00020\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0002\u0010\u0005\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000e\u0010\u000f\u001aS\u0010\u0016\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\tH\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001aI\u0010\u0018\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00122\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00070\t2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0003¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Luu/a$d;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function0;", "", "onPageReload", "Lkotlin/Function1;", "", "navigateToTrips", "l", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "r", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lwu/n;", "data", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetryProvider", "n", "(Lwu/n;Ltz2/v;Ltz2/u;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "i", "(Lwu/n;Ltz2/u;Ltz2/v;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "insurtech_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fa2.k */
/* loaded from: classes19.dex */
public final class C26671k {

    /* compiled from: PostPurchaseErrorScreen.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.insurtech.postPurchase.PostPurchaseErrorScreenKt$PostPurchaseErrorScreenBody$1$1", m123675f = "PostPurchaseErrorScreen.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: fa2.k$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f97321d;

        /* renamed from: e */
        public final /* synthetic */ InsurtechPageMessagingCard f97322e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f97323f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InsurtechPageMessagingCard insurtechPageMessagingCard, InterfaceC74590v interfaceC74590v, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f97322e = insurtechPageMessagingCard;
            this.f97323f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f97322e, this.f97323f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            InsurtechPageMessagingCard.DisplayAnalytic displayAnalytic;
            ClientSideAnalytics clientSideAnalytics;
            C23268a.m68194g();
            if (this.f97321d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<InsurtechPageMessagingCard.DisplayAnalytic> listM255977c = this.f97322e.m255977c();
            if (listM255977c != null && (displayAnalytic = (InsurtechPageMessagingCard.DisplayAnalytic) CollectionsKt.firstOrNull(listM255977c)) != null && (clientSideAnalytics = displayAnalytic.getClientSideAnalytics()) != null) {
                C43319j.m136618b(clientSideAnalytics, this.f97323f, null);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: i */
    public static final void m79045i(InsurtechPageMessagingCard insurtechPageMessagingCard, final InterfaceC74589u interfaceC74589u, final InterfaceC74590v interfaceC74590v, final Function1<? super String, Unit> function1, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        final InsurtechPageMessagingCard insurtechPageMessagingCard2;
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(458696004);
        if ((i14 & 6) == 0) {
            insurtechPageMessagingCard2 = insurtechPageMessagingCard;
            i15 = (interfaceC3048aMo12172C.mo12203Q(insurtechPageMessagingCard2) ? 4 : 2) | i14;
        } else {
            insurtechPageMessagingCard2 = insurtechPageMessagingCard;
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 2048 : 1024;
        }
        int i16 = i14 & 24576;
        int i17 = Http2.INITIAL_MAX_FRAME_SIZE;
        if (i16 == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 16384 : Segment.SIZE;
        }
        if ((i15 & 9363) == 9362 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(458696004, i15, -1, "com.eg.shareduicomponents.insurtech.postPurchase.ErrorScreenButtons (PostPurchaseErrorScreen.kt:242)");
            }
            Iterator<T> it = insurtechPageMessagingCard2.m255975a().iterator();
            while (it.hasNext()) {
                InsurtechButtonFragment insurtechButtonFragment = ((InsurtechPageMessagingCard.Button) it.next()).getInsurtechButtonFragment();
                Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(C3519q2.m15206a(Modifier.INSTANCE, "InsurtechButton"), 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null), 0.0f, 1, null);
                interfaceC3048aMo12172C.mo12271u(1453196990);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 7168) == 2048) | ((57344 & i15) == i17);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: fa2.i
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C26671k.m79046j(interfaceC74589u, interfaceC74590v, function0, function1, (InsurtechActionFragment) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                C85068u.m267484g(insurtechButtonFragment, modifierM7573h, false, false, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 12);
                i17 = i17;
                i15 = i15;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: fa2.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C26671k.m79047k(insurtechPageMessagingCard2, interfaceC74589u, interfaceC74590v, function1, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: j */
    public static final Unit m79046j(InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, Function0 function0, Function1 function1, InsurtechActionFragment action) {
        InsurtechGenericAction.Analytics analytics;
        InsurtechResourceLinkActionFragment.Link link;
        UiLinkAction uiLinkAction;
        UiLinkAction.Analytics analytics2;
        InsurtechResourceLinkActionFragment.Link link2;
        UiLinkAction uiLinkAction2;
        UiLinkAction.Resource resource;
        Uri uri;
        HttpURI httpURI;
        Intrinsics.checkNotNullParameter(action, "action");
        if (action.getInsurtechResourceLinkActionFragment() != null) {
            InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragment = action.getInsurtechResourceLinkActionFragment();
            String value = (insurtechResourceLinkActionFragment == null || (link2 = insurtechResourceLinkActionFragment.getLink()) == null || (uiLinkAction2 = link2.getUiLinkAction()) == null || (resource = uiLinkAction2.getResource()) == null || (uri = resource.getUri()) == null || (httpURI = uri.getHttpURI()) == null) ? null : httpURI.getValue();
            C33925e.f128563a.m100893d(interfaceC74589u, new C33921a("POST_PURCHASE", "page_level_error", "insurtech_post_purchase_shopping_full_page_error_cta_trip_details", C41076s.m123584f(TuplesKt.m122991a("url", value == null ? "" : value))));
            InsurtechResourceLinkActionFragment insurtechResourceLinkActionFragment2 = action.getInsurtechResourceLinkActionFragment();
            C43319j.m136618b((insurtechResourceLinkActionFragment2 == null || (link = insurtechResourceLinkActionFragment2.getLink()) == null || (uiLinkAction = link.getUiLinkAction()) == null || (analytics2 = uiLinkAction.getAnalytics()) == null) ? null : analytics2.getClientSideAnalytics(), interfaceC74590v, null);
            if (value != null) {
                function1.invoke(value);
            }
        } else if (action.getInsurtechGenericAction() != null) {
            InsurtechGenericAction insurtechGenericAction = action.getInsurtechGenericAction();
            C43319j.m136618b((insurtechGenericAction == null || (analytics = insurtechGenericAction.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics(), interfaceC74590v, null);
            C33925e.f128563a.m100893d(interfaceC74589u, new C33921a("POST_PURCHASE", "page_level_error", "insurtech_post_purchase_shopping_full_page_error_cta_reload_page", null, 8, null));
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m79047k(InsurtechPageMessagingCard insurtechPageMessagingCard, InterfaceC74589u interfaceC74589u, InterfaceC74590v interfaceC74590v, Function1 function1, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m79045i(insurtechPageMessagingCard, interfaceC74589u, interfaceC74590v, function1, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x025e  */
    /* JADX WARN: Removed duplicated region for block: B:116:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0056  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0171  */
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79048l(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p653uu.InsurtechPageLevelErrorQuery.Data>> r23, androidx.compose.p019ui.Modifier r24, @org.jetbrains.annotations.NotNull kotlin.jvm.functions.Function0<kotlin.Unit> r25, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r26, androidx.compose.runtime.InterfaceC3048a r27, final int r28, final int r29) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26671k.m79048l(n0.d3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: m */
    public static final Unit m79049m(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m79048l(interfaceC53426d3, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x01c9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:118:0x02af  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x02e5  */
    /* JADX WARN: Removed duplicated region for block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01bf  */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79050n(@org.jetbrains.annotations.NotNull final p716wu.InsurtechPageMessagingCard r26, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74590v r27, @org.jetbrains.annotations.NotNull final tz2.InterfaceC74589u r28, androidx.compose.p019ui.Modifier r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r30, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 762
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26671k.m79050n(wu.n, tz2.v, tz2.u, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m79051o(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m79052p(ResidencyDetailsInput residencyDetailsInput, m53 m53Var, List list) {
        Intrinsics.checkNotNullParameter(residencyDetailsInput, "<unused var>");
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m79053q(InsurtechPageMessagingCard insurtechPageMessagingCard, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Modifier modifier, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m79050n(insurtechPageMessagingCard, interfaceC74590v, interfaceC74589u, modifier, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01fd  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* renamed from: r */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m79054r(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r28, androidx.compose.p019ui.Modifier r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 577
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: fa2.C26671k.m79054r(kotlin.jvm.functions.Function0, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: s */
    public static final Unit m79055s(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final Unit m79056t(Function0 function0, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m79054r(function0, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
