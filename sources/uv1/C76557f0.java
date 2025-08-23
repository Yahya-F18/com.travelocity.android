package uv1;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.shape.C2329e;
import androidx.compose.material.C2711a4;
import androidx.compose.material.C2774l3;
import androidx.compose.material.C2801r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.viewinterop.C3593e;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.expediagroup.egds.tokens.C18515R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import db3.C21573d;
import du3.C23268a;
import iz2.HttpURI;
import iz2.InterfaceC35840b;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.FontWeight;
import kotlin.InterfaceC53426d3;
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
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import mm.CustomerNotificationQuery;
import om.CustomerNotification;
import om.CustomerNotificationAction;
import om.CustomerNotificationLink;
import om.CustomerNotificationPhrase;
import org.jetbrains.annotations.NotNull;
import p396l2.C42774w;
import p607t1.C71323b;
import p607t1.C71326e;
import p607t1.C71327f;
import p658v0.C76975c;
import rz2.C66903q;
import tc3.AbstractC72104h;
import tc3.EGDSLinkAttributes;
import tc3.EnumC72105i;
import tz2.AbstractC74587s;
import tz2.C74588t;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import xv3.InterfaceC84103o0;

/* compiled from: CustomerNotification.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a=\u0010\t\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0018\b\u0002\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001aE\u0010\u0011\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u000f\u0010\u0013\u001a\u00020\u0006H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\u0015\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0018\u0010\u0017\u001a5\u0010\u0019\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0003¢\u0006\u0004\b\u0019\u0010\u001a\u001a/\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001b\u001a\u00020\u000f2\u0016\u0010\b\u001a\u0012\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u0002`\u0007H\u0003¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u001d\u0010!\u001a\u00020\u0006*\u00020\u001e2\b\u0010 \u001a\u0004\u0018\u00010\u001fH\u0002¢\u0006\u0004\b!\u0010\"\"\u001a\u0010'\u001a\u00020\u000b8\u0006X\u0086D¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&*\"\u0010(\"\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004¨\u0006)"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lmm/b$c;", "state", "Lkotlin/Function1;", "Liz2/b;", "", "Lcom/eg/shareduicomponents/customer/notifications/OnCustomerNotificationLinkClick;", "onLinkClicked", "l", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "", "notificationTitle", "notificationText", "", "Lom/a$d;", OTUXParamsKeys.OT_UX_LINKS, "o", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "s", "(Landroidx/compose/runtime/a;I)V", TextNodeElement.JSON_PROPERTY_TEXT, "B", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "q", "z", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "link", "u", "(Lom/a$d;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Ltz2/v;", "Lom/b;", "action", "J", "(Ltz2/v;Lom/b;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "I", "()Ljava/lang/String;", "name", "OnCustomerNotificationLinkClick", "customer_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: uv1.f0 */
/* loaded from: classes18.dex */
public final class C76557f0 {

    /* renamed from: a */
    @NotNull
    public static final String f310536a = "CustomerNotification";

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customer.notifications.CustomerNotificationKt$CustomerNotification$2$1", m123675f = "CustomerNotification.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uv1.f0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f310537d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC76863d<CustomerNotificationQuery.Data> f310538e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f310539f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC74589u f310540g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC76863d<CustomerNotificationQuery.Data> abstractC76863d, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f310538e = abstractC76863d;
            this.f310539f = interfaceC74590v;
            this.f310540g = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f310538e, this.f310539f, this.f310540g, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CustomerNotification.RevealAction revealAction;
            C23268a.m68194g();
            if (this.f310537d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<CustomerNotification.RevealAction> listM181158e = ((CustomerNotificationQuery.Data) ((AbstractC76863d.Success) this.f310538e).mo240752a()).getCustomer().getNotification().getCustomerNotification().m181158e();
            C76557f0.m239866J(this.f310539f, (listM181158e == null || (revealAction = (CustomerNotification.RevealAction) CollectionsKt.firstOrNull(listM181158e)) == null) ? null : revealAction.getCustomerNotificationAction());
            C74588t.m234663a(this.f310540g, new AbstractC74587s.Visible(C76557f0.m239865I(), null, 2, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.customer.notifications.CustomerNotificationKt$CustomerNotification$3$1", m123675f = "CustomerNotification.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: uv1.f0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f310541d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74589u f310542e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74589u interfaceC74589u, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f310542e = interfaceC74589u;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f310542e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f310541d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C74588t.m234663a(this.f310542e, new AbstractC74587s.Hidden(C76557f0.m239865I(), "body empty", null, 4, null));
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: CustomerNotification.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: uv1.f0$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ String f310543d;

        /* renamed from: e */
        public final /* synthetic */ String f310544e;

        /* renamed from: f */
        public final /* synthetic */ List<CustomerNotification.Link> f310545f;

        /* renamed from: g */
        public final /* synthetic */ Function1<InterfaceC35840b, Unit> f310546g;

        /* JADX WARN: Multi-variable type inference failed */
        public c(String str, String str2, List<CustomerNotification.Link> list, Function1<? super InterfaceC35840b, Unit> function1) {
            this.f310543d = str;
            this.f310544e = str2;
            this.f310545f = list;
            this.f310546g = function1;
        }

        /* renamed from: a */
        public final void m239893a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1554592411, i14, -1, "com.eg.shareduicomponents.customer.notifications.Notification.<anonymous> (CustomerNotification.kt:102)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C1998d1.m7350m(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, C71327f.m223050a(C18515R.dimen.banner__spacing_inner_vert, interfaceC3048a, 0), 1, null), 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.banner__spacing_inner_horiz, interfaceC3048a, 0), 0.0f, 11, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3070c.c cVarM12806i = companion2.m12806i();
            String str = this.f310543d;
            String str2 = this.f310544e;
            List<CustomerNotification.Link> list = this.f310545f;
            Function1<InterfaceC35840b, Unit> function1 = this.f310546g;
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), cVarM12806i, interfaceC3048a, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            C76557f0.m239885s(interfaceC3048a, 0);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, companion);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C76557f0.m239858B(str, interfaceC3048a, 0);
            C76557f0.m239883q(str2, interfaceC3048a, 0);
            C76557f0.m239892z(list, function1, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m239893a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m239857A(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239892z(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m239858B(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1245342135);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1245342135, i15, -1, "com.eg.shareduicomponents.customer.notifications.NotificationTitle (CustomerNotification.kt:147)");
            }
            if (str.length() > 0) {
                long jM223039a = C71323b.m223039a(C18515R.color.banner__heading__text_color, interfaceC3048aMo12172C, 0);
                long jM134875e = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.banner__heading__font_size, interfaceC3048aMo12172C, 0));
                long jM134875e2 = C42774w.m134875e(C71327f.m223050a(C18515R.dimen.banner__heading__font_leading, interfaceC3048aMo12172C, 0));
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C2711a4.m10603b(str, C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C71327f.m223050a(C18515R.dimen.banner__body__spacing_outer_top, interfaceC3048aMo12172C, 0), 7, null), jM223039a, jM134875e, null, new FontWeight(C71327f.m223052c(C18515R.integer.banner__heading__font_weight, interfaceC3048aMo12172C, 0)), C21573d.m63398a(), 0L, null, null, jM134875e2, 0, false, 0, 0, null, null, interfaceC3048a2, i15 & 14, 0, 129936);
            } else {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.b0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239859C(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m239859C(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239858B(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: I */
    public static final String m239865I() {
        return f310536a;
    }

    /* renamed from: J */
    public static final void m239866J(InterfaceC74590v interfaceC74590v, CustomerNotificationAction customerNotificationAction) {
        CustomerNotificationAction.OnCustomerNotificationAnalytics onCustomerNotificationAnalytics;
        if (customerNotificationAction == null || (onCustomerNotificationAnalytics = customerNotificationAction.getOnCustomerNotificationAnalytics()) == null) {
            return;
        }
        InterfaceC74590v.a.m234672f(interfaceC74590v, onCustomerNotificationAnalytics.getReferrerId(), onCustomerNotificationAnalytics.getDescription(), null, null, 12, null);
    }

    /* renamed from: l */
    public static final void m239878l(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<CustomerNotificationQuery.Data>> state, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        CustomerNotificationPhrase customerNotificationPhrase;
        CustomerNotification.Body body;
        CustomerNotificationPhrase customerNotificationPhrase2;
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-774015388);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                interfaceC3048aMo12172C.mo12271u(-1657975071);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: uv1.u
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C76557f0.m239879m((InterfaceC35840b) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                function1 = (Function1) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
            }
            Function1<? super InterfaceC35840b, Unit> function12 = function1;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-774015388, i16, -1, "com.eg.shareduicomponents.customer.notifications.CustomerNotification (CustomerNotification.kt:58)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            InterfaceC74589u interfaceC74589u = (InterfaceC74589u) interfaceC3048aMo12172C.mo12231e(C66903q.m209721T());
            AbstractC76863d<CustomerNotificationQuery.Data> value = state.getValue();
            if (value instanceof AbstractC76863d.Success) {
                AbstractC76863d.Success success = (AbstractC76863d.Success) value;
                List<CustomerNotification.Body> listM181154a = ((CustomerNotificationQuery.Data) success.mo240752a()).getCustomer().getNotification().getCustomerNotification().m181154a();
                String completeText = null;
                String completeText2 = (listM181154a == null || (body = (CustomerNotification.Body) CollectionsKt.firstOrNull(listM181154a)) == null || (customerNotificationPhrase2 = body.getCustomerNotificationPhrase()) == null) ? null : customerNotificationPhrase2.getCompleteText();
                if (completeText2 == null || completeText2.length() == 0) {
                    interfaceC3048aMo12172C.mo12271u(143467957);
                    Boolean bool = Boolean.TRUE;
                    interfaceC3048aMo12172C.mo12271u(-1657938912);
                    boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                    Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O2 = new b(interfaceC74589u, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(bool, (Function2) objMo12199O2, interfaceC3048aMo12172C, 6);
                    interfaceC3048aMo12172C.mo12262r();
                } else {
                    interfaceC3048aMo12172C.mo12271u(142771449);
                    Boolean bool2 = Boolean.TRUE;
                    interfaceC3048aMo12172C.mo12271u(-1657961758);
                    boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(value) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC74589u);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O3 = new a(value, tracking, interfaceC74589u, null);
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90423g0.m167427g(bool2, (Function2) objMo12199O3, interfaceC3048aMo12172C, 6);
                    CustomerNotification.Title title = ((CustomerNotificationQuery.Data) success.mo240752a()).getCustomer().getNotification().getCustomerNotification().getTitle();
                    if (title != null && (customerNotificationPhrase = title.getCustomerNotificationPhrase()) != null) {
                        completeText = customerNotificationPhrase.getCompleteText();
                    }
                    if (completeText == null) {
                        completeText = "";
                    }
                    String str = completeText;
                    List<CustomerNotification.Link> listM181157d = ((CustomerNotificationQuery.Data) success.mo240752a()).getCustomer().getNotification().getCustomerNotification().m181157d();
                    if (listM181157d == null) {
                        listM181157d = C41063f.m123527n();
                    }
                    m239881o(str, completeText2, listM181157d, function12, interfaceC3048aMo12172C, (i16 << 6) & 7168);
                    interfaceC3048aMo12172C.mo12262r();
                }
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function1 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239880n(state, function1, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final Unit m239879m(InterfaceC35840b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m239880n(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m239878l(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m239881o(@NotNull final String notificationTitle, @NotNull final String notificationText, @NotNull final List<CustomerNotification.Link> links, @NotNull final Function1<? super InterfaceC35840b, Unit> onLinkClicked, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(notificationTitle, "notificationTitle");
        Intrinsics.checkNotNullParameter(notificationText, "notificationText");
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(onLinkClicked, "onLinkClicked");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1945972649);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(notificationTitle) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(notificationText) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(links) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onLinkClicked) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1945972649, i15, -1, "com.eg.shareduicomponents.customer.notifications.Notification (CustomerNotification.kt:94)");
            }
            C2774l3.m10993a(C2043r1.m7573h(C3519q2.m15206a(Modifier.INSTANCE, "CUSTOMER_NOTIFICATION_MAIN"), 0.0f, 1, null), C2329e.m8720d(C71327f.m223050a(C18515R.dimen.banner__corner_radius, interfaceC3048aMo12172C, 0)), C71323b.m223039a(C18515R.color.banner__background_color, interfaceC3048aMo12172C, 0), 0L, null, 0.0f, C76975c.m241308e(1554592411, true, new c(notificationTitle, notificationText, links, onLinkClicked), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 1572870, 56);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239882p(notificationTitle, notificationText, links, onLinkClicked, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m239882p(String str, String str2, List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239881o(str, str2, list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m239883q(final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(214144339);
        if ((i14 & 6) == 0) {
            i15 = i14 | (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2);
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(214144339, i15, -1, "com.eg.shareduicomponents.customer.notifications.NotificationBody (CustomerNotification.kt:168)");
            }
            interfaceC3048a2 = interfaceC3048aMo12172C;
            C2711a4.m10603b(str, null, C71323b.m223039a(C18515R.color.banner__text_color, interfaceC3048aMo12172C, 0), C42774w.m134875e(C71327f.m223050a(C18515R.dimen.banner__body__font_size, interfaceC3048aMo12172C, 0)), null, new FontWeight(C71327f.m223052c(C18515R.integer.banner__body__font_weight, interfaceC3048aMo12172C, 0)), C21573d.m63398a(), 0L, null, null, C42774w.m134875e(C71327f.m223050a(C18515R.dimen.banner__body__font_leading, interfaceC3048aMo12172C, 0)), 0, false, 0, 0, null, null, interfaceC3048a2, i15 & 14, 0, 129938);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239884r(str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m239884r(String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239883q(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m239885s(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1289631557);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1289631557, i14, -1, "com.eg.shareduicomponents.customer.notifications.NotificationIcon (CustomerNotification.kt:124)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(companion, C71327f.m223050a(C18515R.dimen.banner__icon__spacing_inner_left, interfaceC3048aMo12172C, 0), 0.0f, C71327f.m223050a(C18515R.dimen.banner__icon__spacing_inner_right, interfaceC3048aMo12172C, 0), 0.0f, 10, null);
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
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
            C2801r1.m11139a(C71326e.m223049c(C18515R.drawable.icon__warning, interfaceC3048aMo12172C, 0), null, C2043r1.m7587v(companion, C71327f.m223050a(C18515R.dimen.banner__icon__sizing, interfaceC3048aMo12172C, 0)), C71323b.m223039a(C18515R.color.banner__icon__fill_color, interfaceC3048aMo12172C, 0), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239886t(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m239886t(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239885s(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m239887u(final CustomerNotification.Link link, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1763235339);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(link) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1763235339, i15, -1, "com.eg.shareduicomponents.customer.notifications.NotificationLink (CustomerNotification.kt:200)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, C71327f.m223050a(C18515R.dimen.banner__link__spacing_outer_top, interfaceC3048aMo12172C, 0), C71327f.m223050a(C18515R.dimen.banner__link__spacing_outer_left, interfaceC3048aMo12172C, 0), 0.0f, 9, null);
            interfaceC3048aMo12172C.mo12271u(518298238);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(link) | interfaceC3048aMo12172C.mo12203Q(tracking) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: uv1.c0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76557f0.m239888v(link, function1, tracking, (Context) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function1 function12 = (Function1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(518337670);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(link);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: uv1.d0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C76557f0.m239890x(link, (EGDSLink) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C3593e.m15452a(function12, modifierM7352o, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.e0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239891y(link, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: v */
    public static final EGDSLink m239888v(final CustomerNotification.Link link, Function1 function1, final InterfaceC74590v interfaceC74590v, Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "context");
        EGDSLink eGDSLink = new EGDSLink(context, null, 2, null);
        eGDSLink.m46637G(new EGDSLinkAttributes(eGDSLink.getText(), EnumC72105i.f289076g, AbstractC72104h.c.f289072c, false, true, false, 40, null));
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        final String url = link.getCustomerNotificationLink().getUrl();
        if (url != null) {
            eGDSLink.setOnClickListener(new View.OnClickListener() { // from class: uv1.v
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    C76557f0.m239889w(objectRef, interfaceC74590v, link, url, view);
                }
            });
        }
        objectRef.f160328d = function1;
        return eGDSLink;
    }

    /* renamed from: w */
    public static final void m239889w(Ref.ObjectRef objectRef, InterfaceC74590v interfaceC74590v, CustomerNotification.Link link, String str, View view) {
        CustomerNotificationLink.Action action;
        Function1 function1 = (Function1) objectRef.f160328d;
        if (function1 != null) {
            List<CustomerNotificationLink.Action> listM181215a = link.getCustomerNotificationLink().m181215a();
            m239866J(interfaceC74590v, (listM181215a == null || (action = (CustomerNotificationLink.Action) CollectionsKt.firstOrNull(listM181215a)) == null) ? null : action.getCustomerNotificationAction());
            function1.invoke(InterfaceC35840b.Companion.m107155b(InterfaceC35840b.INSTANCE, new HttpURI(str), null, 2, null));
        }
    }

    /* renamed from: x */
    public static final Unit m239890x(CustomerNotification.Link link, EGDSLink it) {
        Intrinsics.checkNotNullParameter(it, "it");
        it.setText(link.getText());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m239891y(CustomerNotification.Link link, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m239887u(link, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final void m239892z(final List<CustomerNotification.Link> list, final Function1<? super InterfaceC35840b, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2138930814);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2138930814, i15, -1, "com.eg.shareduicomponents.customer.notifications.NotificationLinks (CustomerNotification.kt:188)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12809l(), interfaceC3048aMo12172C, 0);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(2107790913);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                m239887u((CustomerNotification.Link) it.next(), function1, interfaceC3048aMo12172C, i15 & 112);
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: uv1.y
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C76557f0.m239857A(list, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
