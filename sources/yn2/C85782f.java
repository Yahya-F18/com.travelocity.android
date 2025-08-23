package yn2;

import androidx.view.AbstractC4086d1;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.p063eg.clickstream.serde.Key;
import du3.C23268a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p681vt.ShoppingAdaptExCampaignEvents;
import p681vt.ShoppingAdaptExEvent;
import pn2.C60629a;
import tz2.InterfaceC74590v;
import ul2.InterfaceC75958b;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;
import yn2.C85782f;

/* compiled from: ProductHighlightsViewModel.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\b\u0007\u0018\u0000 /2\u00020\u0001:\u00010B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\r\u0010\u0013\u001a\u00020\f¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u000eJ#\u0010\u0018\u001a\u00020\f2\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\f0\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u001a\u0010\u0012J\u0017\u0010\u001c\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010'\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b%\u0010&R\u0016\u0010+\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010.\u001a\u00020\n8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b,\u0010-¨\u00061"}, m122960d2 = {"Lyn2/f;", "Landroidx/lifecycle/d1;", "Lul2/b;", "productAnalytics", "Lvj0/d;", "signalProvider", "Ltz2/v;", "tracking", "<init>", "(Lul2/b;Lvj0/d;Ltz2/v;)V", "Lvt/f;", Key.EVENTS, "", "v3", "(Lvt/f;)V", "Lpn2/a;", "signal", "x3", "(Lpn2/a;)V", "onClear", "()V", "s3", "Lkotlin/Function1;", "handler", "w3", "(Lkotlin/jvm/functions/Function1;)V", "z3", "Lvt/j;", "y3", "(Lvt/j;)V", "d", "Lul2/b;", "e", "Lvj0/d;", PhoneLaunchActivity.TAG, "Ltz2/v;", "Lxv3/b2;", "g", "Lxv3/b2;", "job", "", "h", "Ljava/lang/String;", "campaignId", "i", "Lvt/f;", "adaptExEvents", "j", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yn2.f */
/* loaded from: classes2.dex */
public final class C85782f extends AbstractC4086d1 {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: k */
    public static final int f353801k = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC75958b productAnalytics;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC77835d signalProvider;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC74590v tracking;

    /* renamed from: g, reason: from kotlin metadata */
    public InterfaceC84046b2 job;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public String campaignId;

    /* renamed from: i, reason: from kotlin metadata */
    public ShoppingAdaptExCampaignEvents adaptExEvents;

    /* compiled from: ProductHighlightsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J3\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\n\u001a\u00020\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lyn2/f$a;", "", "<init>", "()V", "", "campaignId", "Lvj0/d;", "signalProvider", "componentTarget", "Lpn2/a$a;", "adaptExEvent", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lvj0/d;Ljava/lang/String;Lpn2/a$a;)V", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: yn2.f$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public static /* synthetic */ void m269359b(Companion companion, String str, InterfaceC77835d interfaceC77835d, String str2, C60629a.a aVar, int i14, Object obj) {
            if ((i14 & 4) != 0) {
                str2 = null;
            }
            if ((i14 & 8) != 0) {
                aVar = C60629a.a.f241022d;
            }
            companion.m269360a(str, interfaceC77835d, str2, aVar);
        }

        /* renamed from: a */
        public final void m269360a(@NotNull String campaignId, @NotNull InterfaceC77835d signalProvider, String componentTarget, @NotNull C60629a.a adaptExEvent) {
            Intrinsics.checkNotNullParameter(campaignId, "campaignId");
            Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
            Intrinsics.checkNotNullParameter(adaptExEvent, "adaptExEvent");
            signalProvider.publish(new C60629a(campaignId, componentTarget, adaptExEvent));
        }

        public Companion() {
        }
    }

    /* compiled from: ProductHighlightsViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.product.viewmodel.ProductHighlightsViewModel$subscribeToSignal$1$1", m123675f = "ProductHighlightsViewModel.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: yn2.f$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f353808d;

        /* renamed from: e */
        public /* synthetic */ Object f353809e;

        /* renamed from: g */
        public final /* synthetic */ Function1<C60629a, Unit> f353811g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super C60629a, Unit> function1, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f353811g = function1;
        }

        /* renamed from: n */
        public static final Unit m269362n(Function1 function1, C60629a c60629a) {
            function1.invoke(c60629a);
            return Unit.f159932a;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = C85782f.this.new b(this.f353811g, continuation);
            bVar.f353809e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f353808d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f353809e;
            C85782f c85782f = C85782f.this;
            InterfaceC77835d interfaceC77835d = c85782f.signalProvider;
            KClass kClassM123839c = Reflection.m123839c(C60629a.class);
            final Function1<C60629a, Unit> function1 = this.f353811g;
            c85782f.job = InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, interfaceC84103o0, null, null, new Function1() { // from class: yn2.g
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return C85782f.b.m269362n(function1, (C60629a) obj2);
                }
            }, 12, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C85782f(@NotNull InterfaceC75958b productAnalytics, @NotNull InterfaceC77835d signalProvider, @NotNull InterfaceC74590v tracking) {
        Intrinsics.checkNotNullParameter(productAnalytics, "productAnalytics");
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.productAnalytics = productAnalytics;
        this.signalProvider = signalProvider;
        this.tracking = tracking;
        this.campaignId = "";
    }

    /* renamed from: t3 */
    public static final Unit m269351t3(C85782f c85782f, C60629a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c85782f.m269356x3(it);
        return Unit.f159932a;
    }

    /* renamed from: u3 */
    public static final Unit m269352u3(C85782f c85782f, C60629a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        c85782f.m269358z3(it);
        return Unit.f159932a;
    }

    public final void onClear() {
        InterfaceC84046b2 interfaceC84046b2 = this.job;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
    }

    /* renamed from: s3 */
    public final void m269353s3(ShoppingAdaptExCampaignEvents events) {
        this.adaptExEvents = events;
        List<ShoppingAdaptExCampaignEvents.AdaptExAttemptEvent> listM246002c = events.m246002c();
        if (listM246002c != null && !listM246002c.isEmpty()) {
            m269355w3(new Function1() { // from class: yn2.d
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return C85782f.m269351t3(this.f353798d, (C60629a) obj);
                }
            });
        }
        List<ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent> listM246003d = events.m246003d();
        if (listM246003d == null || listM246003d.isEmpty()) {
            return;
        }
        m269355w3(new Function1() { // from class: yn2.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C85782f.m269352u3(this.f353799d, (C60629a) obj);
            }
        });
    }

    /* renamed from: v3 */
    public final void m269354v3(@NotNull ShoppingAdaptExCampaignEvents events) {
        Intrinsics.checkNotNullParameter(events, "events");
        this.campaignId = events.getCampaignId();
        m269353s3(events);
    }

    /* renamed from: w3 */
    public final void m269355w3(Function1<? super C60629a, Unit> handler) {
        C84086k.m264625d(C84107p0.m264714a(C84060e1.m264495b()), null, null, new b(handler, null), 3, null);
    }

    /* renamed from: x3 */
    public final void m269356x3(@NotNull C60629a signal) {
        ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents;
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (Intrinsics.m123810e(signal.getTopic(), this.campaignId) && signal.getAdaptExEvent() == C60629a.a.f241022d) {
            ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents2 = this.adaptExEvents;
            if (shoppingAdaptExCampaignEvents2 == null) {
                Intrinsics.m123828w("adaptExEvents");
                shoppingAdaptExCampaignEvents2 = null;
            }
            List<ShoppingAdaptExCampaignEvents.AdaptExAttemptEvent> listM246002c = shoppingAdaptExCampaignEvents2.m246002c();
            if (listM246002c != null) {
                List<ShoppingAdaptExCampaignEvents.AdaptExAttemptEvent> list = listM246002c;
                ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    m269357y3(((ShoppingAdaptExCampaignEvents.AdaptExAttemptEvent) it.next()).getShoppingAdaptExEvent());
                    arrayList.add(Unit.f159932a);
                }
            }
            ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents3 = this.adaptExEvents;
            if (shoppingAdaptExCampaignEvents3 == null) {
                Intrinsics.m123828w("adaptExEvents");
                shoppingAdaptExCampaignEvents = null;
            } else {
                shoppingAdaptExCampaignEvents = shoppingAdaptExCampaignEvents3;
            }
            this.adaptExEvents = ShoppingAdaptExCampaignEvents.m246000b(shoppingAdaptExCampaignEvents, null, null, null, 5, null);
        }
    }

    /* renamed from: y3 */
    public final void m269357y3(ShoppingAdaptExEvent events) {
        this.productAnalytics.mo237980c(this.tracking, this.campaignId, C41062e.m123518e(events));
    }

    /* renamed from: z3 */
    public final void m269358z3(C60629a signal) {
        ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents;
        if (Intrinsics.m123810e(signal.getTopic(), this.campaignId) && signal.getAdaptExEvent() == C60629a.a.f241023e) {
            ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents2 = this.adaptExEvents;
            ArrayList arrayList = null;
            if (shoppingAdaptExCampaignEvents2 == null) {
                Intrinsics.m123828w("adaptExEvents");
                shoppingAdaptExCampaignEvents2 = null;
            }
            List<ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent> listM246003d = shoppingAdaptExCampaignEvents2.m246003d();
            if (listM246003d != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listM246003d) {
                    if (Intrinsics.m123810e(((ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent) obj).getShoppingAdaptExEvent().getEventTarget(), signal.getComponentTarget())) {
                        arrayList2.add(obj);
                    }
                }
                ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    m269357y3(((ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent) it.next()).getShoppingAdaptExEvent());
                    arrayList3.add(Unit.f159932a);
                }
            }
            ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents3 = this.adaptExEvents;
            if (shoppingAdaptExCampaignEvents3 == null) {
                Intrinsics.m123828w("adaptExEvents");
                shoppingAdaptExCampaignEvents = null;
            } else {
                shoppingAdaptExCampaignEvents = shoppingAdaptExCampaignEvents3;
            }
            ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents4 = this.adaptExEvents;
            if (shoppingAdaptExCampaignEvents4 == null) {
                Intrinsics.m123828w("adaptExEvents");
                shoppingAdaptExCampaignEvents4 = null;
            }
            List<ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent> listM246003d2 = shoppingAdaptExCampaignEvents4.m246003d();
            if (listM246003d2 != null) {
                arrayList = new ArrayList();
                for (Object obj2 : listM246003d2) {
                    if (!Intrinsics.m123810e(((ShoppingAdaptExCampaignEvents.AdaptExSuccessEvent) obj2).getShoppingAdaptExEvent().getEventTarget(), signal.getComponentTarget())) {
                        arrayList.add(obj2);
                    }
                }
            }
            this.adaptExEvents = ShoppingAdaptExCampaignEvents.m246000b(shoppingAdaptExCampaignEvents, null, null, arrayList, 3, null);
        }
    }
}
