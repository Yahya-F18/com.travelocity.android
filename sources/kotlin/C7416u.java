package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import java.util.List;
import kotlin.InterfaceC7421w0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p227f2.C26277o;
import xv3.C84086k;
import xv3.C84107p0;
import xv3.C84137w2;
import xv3.EnumC84111q0;
import xv3.InterfaceC84046b2;
import xv3.InterfaceC84091l0;
import xv3.InterfaceC84103o0;

/* compiled from: FontListFontFamilyTypefaceAdapter.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00192\u00020\u0001:\u0001\u0012B\u001b\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007JI\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u000e0\f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0014R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u001a"}, m122960d2 = {"Lc2/u;", "", "Lc2/j;", "asyncTypefaceCache", "Lkotlin/coroutines/CoroutineContext;", "injectedContext", "<init>", "(Lc2/j;Lkotlin/coroutines/CoroutineContext;)V", "Lc2/u0;", "typefaceRequest", "Lc2/k0;", "platformFontLoader", "Lkotlin/Function1;", "Lc2/w0$b;", "", "onAsyncCompletion", "createDefaultTypeface", "Lc2/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc2/u0;Lc2/k0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lc2/w0;", "Lc2/j;", "Lxv3/o0;", "b", "Lxv3/o0;", "asyncLoadScope", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: c2.u */
/* loaded from: classes.dex */
public final class C7416u {

    /* renamed from: d */
    public static final int f38338d = 8;

    /* renamed from: e */
    @NotNull
    public static final C7422x f38339e = new C7422x();

    /* renamed from: f */
    @NotNull
    public static final InterfaceC84091l0 f38340f = new c(InterfaceC84091l0.INSTANCE);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C7394j asyncTypefaceCache;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public InterfaceC84103o0 asyncLoadScope;

    /* compiled from: FontListFontFamilyTypefaceAdapter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @DebugMetadata(m123674c = "androidx.compose.ui.text.font.FontListFontFamilyTypefaceAdapter$resolve$1", m123675f = "FontListFontFamilyTypefaceAdapter.kt", m123676l = {153}, m123677m = "invokeSuspend")
    /* renamed from: c2.u$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f38343d;

        /* renamed from: e */
        public final /* synthetic */ C7392i f38344e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C7392i c7392i, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f38344e = c7392i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<Unit> create(Object obj, @NotNull Continuation<?> continuation) {
            return new b(this.f38344e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(@NotNull Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f38343d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C7392i c7392i = this.f38344e;
                this.f38343d = 1;
                if (c7392i.m31096s(this) == objM68194g) {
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
        public final Object invoke(@NotNull InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    public C7416u(@NotNull C7394j c7394j, @NotNull CoroutineContext coroutineContext) {
        this.asyncTypefaceCache = c7394j;
        this.asyncLoadScope = C84107p0.m264714a(f38340f.plus(C26277o.m78019a()).plus(coroutineContext).plus(C84137w2.m264751a((InterfaceC84046b2) coroutineContext.get(InterfaceC84046b2.INSTANCE))));
    }

    /* renamed from: a */
    public InterfaceC7421w0 m31159a(@NotNull TypefaceRequest typefaceRequest, @NotNull InterfaceC7397k0 platformFontLoader, @NotNull Function1<? super InterfaceC7421w0.b, Unit> onAsyncCompletion, @NotNull Function1<? super TypefaceRequest, ? extends Object> createDefaultTypeface) {
        if (!(typefaceRequest.getFontFamily() instanceof FontListFontFamily)) {
            return null;
        }
        Pair pairM31167b = C7418v.m31167b(f38339e.m31183a(((FontListFontFamily) typefaceRequest.getFontFamily()).m31154q(), typefaceRequest.getFontWeight(), typefaceRequest.getFontStyle()), typefaceRequest, this.asyncTypefaceCache, platformFontLoader, createDefaultTypeface);
        List list = (List) pairM31167b.m122967a();
        Object objM122968b = pairM31167b.m122968b();
        if (list == null) {
            return new InterfaceC7421w0.b(objM122968b, false, 2, null);
        }
        C7392i c7392i = new C7392i(list, objM122968b, typefaceRequest, this.asyncTypefaceCache, onAsyncCompletion, platformFontLoader);
        C84086k.m264625d(this.asyncLoadScope, null, EnumC84111q0.f346806g, new b(c7392i, null), 1, null);
        return new InterfaceC7421w0.a(c7392i);
    }

    public /* synthetic */ C7416u(C7394j c7394j, CoroutineContext coroutineContext, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? new C7394j() : c7394j, (i14 & 2) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext);
    }

    /* compiled from: CoroutineExceptionHandler.kt */
    @Metadata(m122959d1 = {"\u0000!\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u00012\u00020\u0002J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"c2/u$c", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lxv3/l0;", "Lkotlin/coroutines/CoroutineContext;", "context", "", "exception", "", "handleException", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Throwable;)V", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: c2.u$c */
    public static final class c extends AbstractCoroutineContextElement implements InterfaceC84091l0 {
        public c(InterfaceC84091l0.Companion companion) {
            super(companion);
        }

        @Override // xv3.InterfaceC84091l0
        public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        }
    }
}
