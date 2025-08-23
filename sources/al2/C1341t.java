package al2;

import al2.C1341t;
import androidx.compose.foundation.text.C2578n;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4089e1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import aw3.InterfaceC5625s0;
import bl2.AffirmMessagingData;
import bl2.C6702d;
import bl2.InterfaceC6700b;
import com.affirm.android.Affirm;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.FontWeight;
import kotlin.Function;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41405k;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import p002a0.InterfaceC0005a;
import p692w4.AbstractC78835a;
import p692w4.C78837c;
import p724x1.C81400d;
import p724x1.SpanStyle;
import p727x4.C81550a;
import p727x4.C81552c;
import uz2.AbstractC76863d;
import xv3.C84086k;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84103o0;

/* compiled from: PriceAffirmMessagingViewModel.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0001\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0018\u0010\u0012\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R \u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R#\u0010\u001e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u00140\u00198\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m122960d2 = {"Lal2/t;", "Landroidx/lifecycle/d1;", "Lbl2/b;", "affirmMessagingRepo", "<init>", "(Lbl2/b;)V", "Lcom/affirm/android/Affirm$PromoRequestData;", "requestData", "", "affirmApiKey", "", "r3", "(Lcom/affirm/android/Affirm$PromoRequestData;Ljava/lang/String;)V", "d", "Lbl2/b;", "Lxv3/b2;", "e", "Lxv3/b2;", "_fetchingJob", "Law3/e0;", "Luz2/d;", "Lal2/f;", PhoneLaunchActivity.TAG, "Law3/e0;", "_affirmState", "Law3/s0;", "g", "Law3/s0;", "q3", "()Law3/s0;", "affirmState", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: al2.t */
/* loaded from: classes2.dex */
public final class C1341t extends AbstractC4086d1 {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f6716i = 8;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6700b affirmMessagingRepo;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC84046b2 _fetchingJob;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<PriceAffirmMessagingData>> _affirmState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<PriceAffirmMessagingData>> affirmState;

    /* compiled from: PriceAffirmMessagingViewModel.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\b\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0001¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\n\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0001¢\u0006\u0004\b\n\u0010\tJ\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0001¢\u0006\u0004\b\u000b\u0010\tJ\u0015\u0010\f\u001a\u0004\u0018\u00010\u0004*\u00020\u0004H\u0001¢\u0006\u0004\b\f\u0010\tJ\u0013\u0010\r\u001a\u00020\u0004*\u00020\u0004H\u0001¢\u0006\u0004\b\r\u0010\tJ\u001b\u0010\u000f\u001a\u00020\u0004*\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004H\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0012\u001a\u00020\u0011H\u0007¢\u0006\u0004\b\u0014\u0010\u0015J?\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00010\u0018\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\u0017*\b\u0012\u0004\u0012\u00028\u00000\u00182\u0012\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lal2/t$a;", "", "<init>", "()V", "", "Lx1/d;", "l", "(Ljava/lang/String;)Lx1/d;", "e", "(Ljava/lang/String;)Ljava/lang/String;", "j", PhoneLaunchActivity.TAG, "g", "i", "tagName", "k", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "inDebugMode", "Lal2/t;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroidx/compose/runtime/a;I)Lal2/t;", "T", "R", "Luz2/d;", "Lkotlin/Function1;", "mapFn", "h", "(Luz2/d;Lkotlin/jvm/functions/Function1;)Luz2/d;", "pricing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: al2.t$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: d */
        public static final C1341t m4300d(boolean z14, AbstractC78835a initializer) {
            Intrinsics.checkNotNullParameter(initializer, "$this$initializer");
            return new C1341t(new C6702d(z14));
        }

        @NotNull
        /* renamed from: c */
        public final C1341t m4301c(final boolean z14, InterfaceC3048a interfaceC3048a, int i14) {
            interfaceC3048a.mo12271u(1248365805);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1248365805, i14, -1, "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessagingViewModel.Companion.affirmMessagingViewModel (PriceAffirmMessagingViewModel.kt:209)");
            }
            String strMo123794y = Reflection.m123839c(C1341t.class).mo123794y();
            interfaceC3048a.mo12271u(-1391719819);
            C78837c c78837c = new C78837c();
            interfaceC3048a.mo12271u(-1990312809);
            boolean z15 = (((i14 & 14) ^ 6) > 4 && interfaceC3048a.mo12274v(z14)) || (i14 & 6) == 4;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z15 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: al2.s
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C1341t.Companion.m4300d(z14, (AbstractC78835a) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            c78837c.m247559a(Reflection.m123839c(C1341t.class), (Function1) objMo12199O);
            C4095g1.c cVarM247560b = c78837c.m247560b();
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12197N(1729797275);
            InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
            if (interfaceC4101i1M258235a == null) {
                throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
            }
            AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C1341t.class), interfaceC4101i1M258235a, strMo123794y, cVarM247560b, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
            interfaceC3048a.mo12221Z();
            C1341t c1341t = (C1341t) abstractC4086d1M258242e;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return c1341t;
        }

        /* renamed from: e */
        public final String m4302e(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Matcher matcher = Pattern.compile("(.*?)<span class='([^']*?)affirm-logo(.*?)'>(.*?)</span>[.]").matcher(str);
            if (matcher.find()) {
                return matcher.group();
            }
            return null;
        }

        /* renamed from: f */
        public final String m4303f(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Matcher matcher = Pattern.compile("<span class='([^']*?)price(.*?)'>(.*?)</span>").matcher(str);
            if (!matcher.find()) {
                return null;
            }
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            return m4306i(strGroup);
        }

        /* renamed from: g */
        public final String m4304g(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Matcher matcher = Pattern.compile("<a class='([^']*?)modal-trigger(.*?)'>(.*?)</a>").matcher(str);
            if (!matcher.find()) {
                return null;
            }
            String strGroup = matcher.group();
            Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
            return m4306i(strGroup);
        }

        /* renamed from: h */
        public final <T, R> AbstractC76863d<R> m4305h(AbstractC76863d<? extends T> abstractC76863d, Function1<? super T, ? extends R> function1) {
            if (abstractC76863d instanceof AbstractC76863d.Success) {
                AbstractC76863d.Success success = (AbstractC76863d.Success) abstractC76863d;
                return new AbstractC76863d.Success(function1.invoke((Object) success.mo240752a()), success.getCached(), success.m240760e(), null, 8, null);
            }
            if (abstractC76863d instanceof AbstractC76863d.Error) {
                AbstractC76863d.Error error = (AbstractC76863d.Error) abstractC76863d;
                InterfaceC0005a.c cVar = (Object) error.mo240752a();
                return new AbstractC76863d.Error(cVar != null ? function1.invoke(cVar) : null, error.getThrowable(), error.m240754c(), null, 8, null);
            }
            if (!(abstractC76863d instanceof AbstractC76863d.Loading)) {
                throw new NoWhenBranchMatchedException();
            }
            InterfaceC0005a.c cVar2 = (Object) ((AbstractC76863d.Loading) abstractC76863d).mo240752a();
            return new AbstractC76863d.Loading(cVar2 != null ? function1.invoke(cVar2) : null, null, 2, null);
        }

        @NotNull
        /* renamed from: i */
        public final String m4306i(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            return new Regex("<(.*?)>").replace(str, "");
        }

        /* renamed from: j */
        public final String m4307j(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Matcher matcher = Pattern.compile("<span class='([^']*?)affirm-logo(.*?)'>(.*?)</span>[.]").matcher(str);
            if (!matcher.find()) {
                return null;
            }
            String strGroup = matcher.group();
            Intrinsics.m123812g(strGroup);
            return C41405k.m130407J(str, strGroup, "", false, 4, null);
        }

        @NotNull
        /* renamed from: k */
        public final String m4308k(@NotNull String str, @NotNull String tagName) {
            Intrinsics.checkNotNullParameter(str, "<this>");
            Intrinsics.checkNotNullParameter(tagName, "tagName");
            return new Regex("<(/?)" + tagName + "(.*?)>").replace(str, "");
        }

        @NotNull
        /* renamed from: l */
        public final C81400d m4309l(@NotNull String str) {
            String strM4307j;
            Intrinsics.checkNotNullParameter(str, "<this>");
            String strM4302e = m4302e(str);
            if (strM4302e == null || (strM4307j = m4307j(strM4302e)) == null) {
                return new C81400d("", null, null, 6, null);
            }
            String strM4308k = m4308k(strM4307j, "span");
            int i14 = 0;
            C81400d.a aVar = new C81400d.a(0, 1, null);
            Matcher matcher = Pattern.compile("<b>(.*?)</b>").matcher(strM4308k);
            while (matcher.find()) {
                Companion companion = C1341t.INSTANCE;
                String strGroup = matcher.group();
                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                String strM4306i = companion.m4306i(strGroup);
                int iStart = matcher.start();
                int iEnd = matcher.end();
                String strSubstring = strM4308k.substring(i14, iStart);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                aVar.m257448g(strSubstring);
                int iM257456o = aVar.m257456o(new SpanStyle(0L, 0L, FontWeight.INSTANCE.m31075a(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, null, 65531, null));
                try {
                    aVar.m257448g(strM4306i);
                    Unit unit = Unit.f159932a;
                    aVar.m257453l(iM257456o);
                    i14 = iEnd;
                } catch (Throwable th4) {
                    aVar.m257453l(iM257456o);
                    throw th4;
                }
            }
            String strSubstring2 = strM4308k.substring(i14);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            aVar.m257448g(strSubstring2);
            C2578n.m9869a(aVar, "affirmLogo", "Affirm");
            return aVar.m257458q();
        }

        public Companion() {
        }
    }

    /* compiled from: PriceAffirmMessagingViewModel.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessagingViewModel$requestAffirmData$1", m123675f = "PriceAffirmMessagingViewModel.kt", m123676l = {46, 58}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: al2.t$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f6721d;

        /* renamed from: f */
        public final /* synthetic */ Affirm.PromoRequestData f6723f;

        /* renamed from: g */
        public final /* synthetic */ String f6724g;

        /* compiled from: PriceAffirmMessagingViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: al2.t$b$a */
        public static final class a implements Function1<AffirmMessagingData, PriceAffirmMessagingData> {

            /* renamed from: d */
            public static final a f6725d = new a();

            @Override // kotlin.jvm.functions.Function1
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final PriceAffirmMessagingData invoke(AffirmMessagingData affirmData) {
                Intrinsics.checkNotNullParameter(affirmData, "affirmData");
                Companion companion = C1341t.INSTANCE;
                return new PriceAffirmMessagingData(companion.m4309l(affirmData.getAffirmString()), companion.m4304g(affirmData.getAffirmString()), affirmData.getShowPrequal(), companion.m4303f(affirmData.getAffirmString()));
            }
        }

        /* compiled from: PriceAffirmMessagingViewModel.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: al2.t$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C89056b implements InterfaceC5606j, FunctionAdapter {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5597e0<AbstractC76863d<PriceAffirmMessagingData>> f6726d;

            public C89056b(InterfaceC5597e0<AbstractC76863d<PriceAffirmMessagingData>> interfaceC5597e0) {
                this.f6726d = interfaceC5597e0;
            }

            @Override // aw3.InterfaceC5606j
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(AbstractC76863d<PriceAffirmMessagingData> abstractC76863d, Continuation<? super Unit> continuation) {
                Object objEmit = this.f6726d.emit(abstractC76863d, continuation);
                return objEmit == C23268a.m68194g() ? objEmit : Unit.f159932a;
            }

            public final boolean equals(Object obj) {
                if ((obj instanceof InterfaceC5606j) && (obj instanceof FunctionAdapter)) {
                    return Intrinsics.m123810e(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
                }
                return false;
            }

            @Override // kotlin.jvm.internal.FunctionAdapter
            public final Function<?> getFunctionDelegate() {
                return new FunctionReferenceImpl(2, this.f6726d, InterfaceC5597e0.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
            }

            public final int hashCode() {
                return getFunctionDelegate().hashCode();
            }
        }

        /* compiled from: SafeCollector.common.kt */
        @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"kotlinx/coroutines/flow/internal/SafeCollector_commonKt$unsafeFlow$1", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: al2.t$b$c */
        public static final class c implements InterfaceC5604i<AbstractC76863d<? extends PriceAffirmMessagingData>> {

            /* renamed from: d */
            public final /* synthetic */ InterfaceC5604i f6727d;

            /* compiled from: Emitters.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            @SourceDebugExtension
            /* renamed from: al2.t$b$c$a */
            public static final class a<T> implements InterfaceC5606j {

                /* renamed from: d */
                public final /* synthetic */ InterfaceC5606j f6728d;

                @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                @DebugMetadata(m123674c = "com.eg.shareduicomponents.priceaffirm.PriceAffirmMessagingViewModel$requestAffirmData$1$invokeSuspend$$inlined$map$1$2", m123675f = "PriceAffirmMessagingViewModel.kt", m123676l = {50}, m123677m = "emit")
                /* renamed from: al2.t$b$c$a$a, reason: collision with other inner class name */
                public static final class C89057a extends ContinuationImpl {

                    /* renamed from: d */
                    public /* synthetic */ Object f6729d;

                    /* renamed from: e */
                    public int f6730e;

                    public C89057a(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object obj) {
                        this.f6729d = obj;
                        this.f6730e |= Integer.MIN_VALUE;
                        return a.this.emit(null, this);
                    }
                }

                public a(InterfaceC5606j interfaceC5606j) {
                    this.f6728d = interfaceC5606j;
                }

                /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                @Override // aw3.InterfaceC5606j
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof al2.C1341t.b.c.a.C89057a
                        if (r0 == 0) goto L13
                        r0 = r6
                        al2.t$b$c$a$a r0 = (al2.C1341t.b.c.a.C89057a) r0
                        int r1 = r0.f6730e
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.f6730e = r1
                        goto L18
                    L13:
                        al2.t$b$c$a$a r0 = new al2.t$b$c$a$a
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.f6729d
                        java.lang.Object r1 = du3.C23268a.m68194g()
                        int r2 = r0.f6730e
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.ResultKt.m122984b(r6)
                        goto L49
                    L29:
                        java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                        java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                        r4.<init>(r5)
                        throw r4
                    L31:
                        kotlin.ResultKt.m122984b(r6)
                        aw3.j r4 = r4.f6728d
                        uz2.d r5 = (uz2.AbstractC76863d) r5
                        al2.t$a r6 = al2.C1341t.INSTANCE
                        al2.t$b$a r2 = al2.C1341t.b.a.f6725d
                        uz2.d r5 = al2.C1341t.Companion.m4299b(r6, r5, r2)
                        r0.f6730e = r3
                        java.lang.Object r4 = r4.emit(r5, r0)
                        if (r4 != r1) goto L49
                        return r1
                    L49:
                        kotlin.Unit r4 = kotlin.Unit.f159932a
                        return r4
                    */
                    throw new UnsupportedOperationException("Method not decompiled: al2.C1341t.b.c.a.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            public c(InterfaceC5604i interfaceC5604i) {
                this.f6727d = interfaceC5604i;
            }

            @Override // aw3.InterfaceC5604i
            public Object collect(InterfaceC5606j<? super AbstractC76863d<? extends PriceAffirmMessagingData>> interfaceC5606j, Continuation continuation) {
                Object objCollect = this.f6727d.collect(new a(interfaceC5606j), continuation);
                return objCollect == C23268a.m68194g() ? objCollect : Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Affirm.PromoRequestData promoRequestData, String str, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f6723f = promoRequestData;
            this.f6724g = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return C1341t.this.new b(this.f6723f, this.f6724g, continuation);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0050, code lost:
        
            if (r1.collect(r3, r5) == r0) goto L15;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = du3.C23268a.m68194g()
                int r1 = r5.f6721d
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L1e
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.ResultKt.m122984b(r6)
                goto L53
            L12:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L1a:
                kotlin.ResultKt.m122984b(r6)
                goto L34
            L1e:
                kotlin.ResultKt.m122984b(r6)
                al2.t r6 = al2.C1341t.this
                bl2.b r6 = al2.C1341t.m4294o3(r6)
                com.affirm.android.Affirm$PromoRequestData r1 = r5.f6723f
                java.lang.String r4 = r5.f6724g
                r5.f6721d = r3
                java.lang.Object r6 = r6.mo29039a(r1, r4, r5)
                if (r6 != r0) goto L34
                goto L52
            L34:
                aw3.i r6 = (aw3.InterfaceC5604i) r6
                aw3.i r6 = aw3.C5608k.m25686f(r6)
                al2.t$b$c r1 = new al2.t$b$c
                r1.<init>(r6)
                al2.t r6 = al2.C1341t.this
                aw3.e0 r6 = al2.C1341t.m4295p3(r6)
                al2.t$b$b r3 = new al2.t$b$b
                r3.<init>(r6)
                r5.f6721d = r2
                java.lang.Object r5 = r1.collect(r3, r5)
                if (r5 != r0) goto L53
            L52:
                return r0
            L53:
                kotlin.Unit r5 = kotlin.Unit.f159932a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: al2.C1341t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C1341t(@NotNull InterfaceC6700b affirmMessagingRepo) {
        Intrinsics.checkNotNullParameter(affirmMessagingRepo, "affirmMessagingRepo");
        this.affirmMessagingRepo = affirmMessagingRepo;
        InterfaceC5597e0<AbstractC76863d<PriceAffirmMessagingData>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this._affirmState = interfaceC5597e0M25784a;
        this.affirmState = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: q3 */
    public final InterfaceC5625s0<AbstractC76863d<PriceAffirmMessagingData>> m4296q3() {
        return this.affirmState;
    }

    /* renamed from: r3 */
    public final void m4297r3(@NotNull Affirm.PromoRequestData requestData, @NotNull String affirmApiKey) {
        Intrinsics.checkNotNullParameter(requestData, "requestData");
        Intrinsics.checkNotNullParameter(affirmApiKey, "affirmApiKey");
        InterfaceC84046b2 interfaceC84046b2 = this._fetchingJob;
        if (interfaceC84046b2 != null) {
            InterfaceC84046b2.a.m264439a(interfaceC84046b2, null, 1, null);
        }
        this._affirmState.setValue(new AbstractC76863d.Loading(null, null, 2, null));
        this._fetchingJob = C84086k.m264625d(C4089e1.m18680a(this), null, null, new b(requestData, affirmApiKey, null), 3, null);
    }
}
